package si.seraph.mod.plugin;

import java.io.File;
import java.nio.file.Files;
import java.nio.file.LinkOption;
import java.nio.file.Path;
import java.nio.file.attribute.FileAttribute;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map.Entry;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.stream.Stream;

import com.google.gson.Gson;
import com.mojang.authlib.GameProfile;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.IntIterator;
import kotlin.collections.MapsKt;
import kotlin.io.path.PathsKt;
import kotlin.jdk7.AutoCloseableKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref.BooleanRef;
import kotlin.jvm.internal.Ref.ObjectRef;
import kotlin.jvm.internal.TypeIntrinsics;
import kotlin.ranges.RangesKt;
import kotlin.sequences.SequencesKt;
import kotlin.text.StringsKt;
import kotlinx.serialization.json.Json;
import kotlinx.serialization.json.JsonElement;
import kotlinx.serialization.json.JsonElementKt;
import kotlinx.serialization.json.JsonObject;
import kotlinx.serialization.json.JsonPrimitive;
import lombok.SneakyThrows;
import net.minecraft.client.entity.EntityPlayerSP;
import net.minecraft.command.CommandHandler;
import net.minecraft.entity.Entity;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.network.Packet;
import net.minecraft.network.play.server.S02PacketChat;
import net.minecraft.network.play.server.S07PacketRespawn;
import net.minecraft.network.play.server.S08PacketPlayerPosLook;
import net.minecraft.network.play.server.S0APacketUseBed;
import net.minecraft.network.play.server.S12PacketEntityVelocity;
import net.minecraft.network.play.server.S19PacketEntityStatus;
import net.minecraft.network.play.server.S22PacketMultiBlockChange;
import net.minecraft.network.play.server.S23PacketBlockChange;
import net.minecraft.network.play.server.S29PacketSoundEffect;
import net.minecraft.network.play.server.S2APacketParticles;
import net.minecraft.network.play.server.S2DPacketOpenWindow;
import net.minecraft.network.play.server.S2EPacketCloseWindow;
import net.minecraft.network.play.server.S38PacketPlayerListItem.Action;
import net.minecraft.network.play.server.S38PacketPlayerListItem.AddPlayerData;
import net.minecraft.network.play.server.S38PacketPlayerListItem;
import net.minecraft.network.play.server.S3BPacketScoreboardObjective;
import net.minecraft.network.play.server.S3FPacketCustomPayload;
import net.minecraft.network.play.server.S45PacketTitle;
import net.minecraft.scoreboard.IScoreObjectiveCriteria.EnumRenderType;
import net.minecraft.util.BlockPos;
import net.minecraft.util.IChatComponent;
import org.apache.logging.log4j.Logger;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.mozilla.javascript.ClassCache;
import org.mozilla.javascript.CompilerEnvirons;
import org.mozilla.javascript.Context;
import org.mozilla.javascript.ContextFactory;
import org.mozilla.javascript.Function;
import org.mozilla.javascript.Parser;
import org.mozilla.javascript.Script;
import org.mozilla.javascript.Scriptable;
import org.mozilla.javascript.ScriptableObject;
import org.mozilla.javascript.ast.AstNode;
import org.mozilla.javascript.ast.AstRoot;
import org.mozilla.javascript.ast.FunctionCall;
import org.mozilla.javascript.ast.Name;

import si.seraph.mod.Seraph;
import si.seraph.mod.SeraphInitializer;
import si.seraph.mod.config.WebsocketConfig;
import si.seraph.mod.config.WebsocketPlugins;
import si.seraph.mod.event.ClientTickEvent;
import si.seraph.mod.event.PacketReceiveEvent;
import si.seraph.mod.event.RenderTickPostEvent;
import si.seraph.mod.event.Subscribe;
import si.seraph.mod.event.WorldUnloadEvent;
import si.seraph.mod.feature.ClientChannelListener;
import si.seraph.mod.plugin.engine.BabelCompiler;
import si.seraph.mod.plugin.engine.MicrotaskPump;
import si.seraph.mod.plugin.engine.PluginModuleLoader;
import si.seraph.mod.plugin.engine.PolyfillInstaller;
import si.seraph.mod.util.ChatUtil;
import si.seraph.mod.util.JsonFileStore;
import si.seraph.mod.util.KotlinDefaults;
import si.seraph.mod.util.KotlinInterop;

public final class PluginManager {
   @NotNull
   public static final PluginManager INSTANCE = new PluginManager();
   @NotNull
   private static final Map<String, CopyOnWriteArrayList<ScriptListener>> listeners = new LinkedHashMap<>();
   @NotNull
   private static final Map<String, PluginMetadata> pluginConfigs = new LinkedHashMap<>();
   @NotNull
   private static final Map<String, PluginStorageApi> storageApis = new LinkedHashMap<>();
   @NotNull
   private static final List<PluginTimerApi> timerApis = new ArrayList<>();
   @NotNull
   private static final List<PluginCommand> registeredCommands = new ArrayList<>();
   @NotNull
   private static final List<LoadedModule> loadedModules = new ArrayList<>();
   @NotNull
   private static final AtomicInteger nextListenerId = new AtomicInteger(1);
   private static CommandHandler commandHandler;

   private PluginManager() {
   }

   @SneakyThrows
   public final void loadAll(@NotNull CommandHandler commandHandler) {
      Path path = JsonFileStore.INSTANCE.getPath().resolve("plugins");
      LinkOption[] linkOptions = new LinkOption[0];
      if (Files.notExists(path, Arrays.copyOf(linkOptions, linkOptions.length))) {
         PluginManager.commandHandler = commandHandler;
         FileAttribute[] fileAttributes = new FileAttribute[0];
         Files.createDirectories(path, Arrays.copyOf(fileAttributes, fileAttributes.length));
         PluginDirectoryWatcher.INSTANCE.start(path);
      } else {
         this.loadFrom(path, commandHandler);

         Object result;
         try {
            PluginDefinitionExporter.exportDefinitions();
            result = KotlinInterop.constructResult(Unit.INSTANCE);
         } catch (Throwable throwable) {
            result = KotlinInterop.constructResult(ResultKt.createFailure(throwable));
         }

         Throwable exportFailure = KotlinInterop.exceptionOrNullResult(result);
         if (exportFailure != null) {
            SeraphInitializer.getLogger().error("Failed to export plugin definitions", exportFailure);
            SeraphInitializer.getLogger().error("Seraph will not be able to load plugins - report this if you require plugins");
         }

         if (KotlinInterop.isSuccessResult(result)) {
            SeraphInitializer.getLogger().info("Exported plugin definitions");
         }

         PluginDirectoryWatcher.INSTANCE.start(path);
      }
   }

   public final void loadFrom(@NotNull Path dir, @NotNull CommandHandler commandHandler) {
      Object result;
      PluginManager.commandHandler = commandHandler;
      BabelCompiler.INSTANCE.clearUsedKeys();
      PluginManager pluginManager = this;

      Object outcome;
      try {
         outcome = pluginManager;
         Stream<Path> autoCloseable = Files.list(dir);
         Throwable throwable = null;

         List scriptPaths;
         try {
            Stream stream = autoCloseable;
            scriptPaths = SequencesKt.toList(
               SequencesKt.filter(SequencesKt.asSequence(stream.iterator()), path -> Intrinsics.areEqual(PathsKt.getExtension((Path)path), "js"))
            );
         } catch (Throwable cause) {
            throwable = cause;
            throw cause;
         } finally {
            AutoCloseableKt.closeFinally(autoCloseable, throwable);
         }

         Iterable pathsToRead = scriptPaths;
         ArrayList discovered = new ArrayList();

         for (Object element : pathsToRead) {
            Path path = (Path)element;
            PluginManager manager = (PluginManager)outcome;

            Object readResult;
            try {
               String source = KotlinDefaults.readText(path, null, 1, null);
               String prepared = BabelCompiler.INSTANCE.compile(source, PathsKt.getName(path), BabelCompiler.INSTANCE.getCacheDir(dir));
               readResult = KotlinInterop.constructResult(
                  new DiscoveredPlugin(PathsKt.getName(path), manager.resolvePluginName(PathsKt.getName(path), prepared), source, prepared)
               );
            } catch (Throwable readError) {
               readResult = KotlinInterop.constructResult(ResultKt.createFailure(readError));
            }

            Throwable readFailure = KotlinInterop.exceptionOrNullResult(readResult);
            if (readFailure != null) {
               SeraphInitializer.getLogger().error("Failed to read '" + PathsKt.getName(path) + '\'', readFailure);
            }

            Object readValue = KotlinInterop.getOrNull(readResult);

            DiscoveredPlugin readPlugin = (DiscoveredPlugin)readValue;
            if ((DiscoveredPlugin)readValue != null) {
               DiscoveredPlugin discoveredPlugin = readPlugin;
               discovered.add(discoveredPlugin);
            }
         }

         List listx = discovered;

         for (DiscoveredPlugin discoveredPlugin : (Iterable<DiscoveredPlugin>)((PluginManager)outcome).sortByDependencies(listx)) {
            PluginManager loader = (PluginManager)outcome;

            try {
               if (loader.isModuleLoaded(discoveredPlugin.getFileName())) {
                  Iterable iterable = loadedModules;
                  Iterator iterator = iterable.iterator();

                  LoadedModule loadedModule;
                  Object candidate;
                  do {
                     if (!iterator.hasNext()) {
                        throw new NoSuchElementException("Collection contains no element matching the predicate.");
                     }

                     candidate = iterator.next();
                     loadedModule = (LoadedModule)candidate;
                  } while (!Intrinsics.areEqual(loadedModule.getName(), discoveredPlugin.getFileName()));

                  LoadedModule existingModule = (LoadedModule)candidate;
                  SeraphInitializer.getLogger().info("Module '" + discoveredPlugin.getFileName() + "' is already loaded and modules are not swapped out");
                  BabelCompiler.INSTANCE.markUsed(existingModule.getSource());
                  if (!Intrinsics.areEqual(discoveredPlugin.getSource(), existingModule.getSource())) {
                     ChatUtil.sendMessage("§e" + discoveredPlugin.getFileName() + " has changed. Restart the client to load it.");
                  }
               } else if (!PluginContext.INSTANCE.isPluginEnabled(discoveredPlugin.getPluginName())) {
                  SeraphInitializer.getLogger().info("Plugin '" + discoveredPlugin.getFileName() + "' is listed but disabled, so it was not run");
               } else {
                  List missingDependencies = loader.findMissingDependencies(discoveredPlugin.getPluginName());
                  if (!missingDependencies.isEmpty()) {
                     Logger pluginLogger = SeraphInitializer.getLogger();
                     StringBuilder warningBuilder = new StringBuilder()
                        .append("Plugin '")
                        .append(discoveredPlugin.getFileName())
                        .append("' was not run because it depends on ")
                        .append(KotlinDefaults.joinToString(missingDependencies, ", ", null, null, 0, null, null, 62, null))
                        .append(", which ");
                     Logger warningLogger;
                     StringBuilder messageBuilder;
                     String verb;
                     if (missingDependencies.size() != 1) {
                        StringBuilder stringBuilder = warningBuilder;
                        Logger logger = pluginLogger;
                        verb = "are";
                        messageBuilder = stringBuilder;
                        warningLogger = logger;
                     } else {
                        verb = "is";
                        messageBuilder = warningBuilder;
                        warningLogger = pluginLogger;
                     }

                     warningLogger.warn(messageBuilder.append(verb).append(" not loaded").toString());
                  } else {
                     loader.runPlugin(
                        discoveredPlugin.getFileName(),
                        discoveredPlugin.getPrepared(),
                        dir,
                        discoveredPlugin.getPluginName(),
                        discoveredPlugin.getSource()
                     );
                     SeraphInitializer.getLogger().info("Loaded plugin '" + discoveredPlugin.getFileName() + '\'');
                  }
               }

               result = KotlinInterop.constructResult(Unit.INSTANCE);
            } catch (Throwable loadError) {
               result = KotlinInterop.constructResult(ResultKt.createFailure(loadError));
            }

            Throwable loadFailure = KotlinInterop.exceptionOrNullResult(result);
            if (loadFailure != null) {
               Throwable failure = loadFailure;
               SeraphInitializer.getLogger().error("Failed to load '" + discoveredPlugin.getFileName() + '\'', failure);
            }
         }

         outcome = KotlinInterop.constructResult(Unit.INSTANCE);
      } catch (Throwable throwable) {
         outcome = KotlinInterop.constructResult(ResultKt.createFailure(throwable));
      }

      if (KotlinInterop.isSuccessResult(outcome)) {
         SeraphInitializer.getLogger().info("Loaded plugins successfully");
      }

      Throwable overallFailure = KotlinInterop.exceptionOrNullResult(outcome);
      if (overallFailure != null) {
         SeraphInitializer.getLogger().error("Failed to load plugins", overallFailure);
      }

      BabelCompiler.INSTANCE.pruneCache(BabelCompiler.INSTANCE.getCacheDir(dir));
   }

   public final void reload() {
      CommandHandler resolvedHandler;
      if (commandHandler != null) {
         resolvedHandler = commandHandler;
      } else {
         Intrinsics.throwUninitializedPropertyAccessException("commandHandler");
         resolvedHandler = null;
      }

      CommandHandler commandHandlerx = resolvedHandler;
      Iterable iterable = loadedModules;
      ArrayList moduleNames = new ArrayList(CollectionsKt.collectionSizeOrDefault(iterable, 10));

      for (Object element : iterable) {
         LoadedModule loadedModule = (LoadedModule)element;
         moduleNames.add(loadedModule.getContext().getModuleName());
      }

      Set keptPlugins = CollectionsKt.toSet(moduleNames);
      Iterable commands = registeredCommands;
      moduleNames = new ArrayList();
      ArrayList removedCommands = new ArrayList();

      for (Object commandElement : commands) {
         PluginCommand pluginCommand = (PluginCommand)commandElement;
         if (keptPlugins.contains(pluginCommand.getOwner())) {
            boolean addedKept = moduleNames.add(commandElement);
         } else {
            boolean addedRemoved = removedCommands.add(commandElement);
         }
      }

      Pair commandPartition = new Pair<>(moduleNames, removedCommands);
      List listx = (List)commandPartition.component1();

      for (PluginCommand pluginCommand : (Iterable<PluginCommand>)(List)commandPartition.component2()) {
         commandHandlerx.getCommands().remove(pluginCommand.getCommandName());
      }

      registeredCommands.clear();
      CollectionsKt.addAll(registeredCommands, listx);
      Iterable timers = timerApis;
      ArrayList keptTimers = new ArrayList();
      ArrayList removedTimers = new ArrayList();

      for (Object timerElement : timers) {
         PluginTimerApi pluginTimerApi = (PluginTimerApi)timerElement;
         if (keptPlugins.contains(pluginTimerApi.getOwner())) {
            boolean addedKeptTimer = keptTimers.add(timerElement);
         } else {
            boolean addedRemovedTimer = removedTimers.add(timerElement);
         }
      }

      Pair timerPartition = new Pair<>(keptTimers, removedTimers);
      List survivingTimers = (List)timerPartition.component1();
      List staleTimers = (List)timerPartition.component2();

      for (Object staleElement : staleTimers) {
         PluginTimerApi pluginTimerApi = (PluginTimerApi)staleElement;
         pluginTimerApi.shutdown();
      }

      timerApis.clear();
      CollectionsKt.addAll(timerApis, survivingTimers);

      for (CopyOnWriteArrayList eventListeners : listeners.values()) {
         Function1 isStale = scriptListener -> {
            return !keptPlugins.contains(((ScriptListener)scriptListener).getPluginName());
         };
         eventListeners.removeIf(listener -> (Boolean)isStale.invoke(listener));
      }

      for (String pluginName : CollectionsKt.toList(pluginConfigs.keySet())) {
         if (!keptPlugins.contains(pluginName)) {
            PluginNametagRegistry.INSTANCE.clear(pluginName);
            PluginColumnRegistry.INSTANCE.clear(pluginName);
            PluginHudRegistry.INSTANCE.clear(pluginName);
            PluginAnticheatRegistry.INSTANCE.unregisterAll(pluginName);
            pluginConfigs.remove(pluginName);
            storageApis.remove(pluginName);
         }
      }

      PluginManager pluginManager;
      CommandHandler currentHandler;
      if (commandHandler != null) {
         currentHandler = commandHandler;
         pluginManager = this;
      } else {
         Intrinsics.throwUninitializedPropertyAccessException("commandHandler");
         currentHandler = null;
         pluginManager = this;
      }

      pluginManager.loadAll(currentHandler);
      if (keptPlugins.isEmpty()) {
         ChatUtil.sendMessage("§aPlugins reloaded successfully");
      } else {
         ChatUtil.sendMessage("§aScripts reloaded successfully §7(" + keptPlugins.size() + " loaded module(s) left running)");
      }

      SeraphInitializer.getLogger().info("Plugins reloaded, keeping " + keptPlugins.size() + " loaded module(s)");
   }

   public final boolean isModuleLoaded(@NotNull String fileName) {
      List<LoadedModule> iterable = loadedModules;
      boolean loaded;
      if ((Object)iterable instanceof Collection && ((Collection)iterable).isEmpty()) {
         loaded = false;
      } else {
         Iterator iterator = iterable.iterator();

         while (true) {
            if (!iterator.hasNext()) {
               loaded = false;
               break;
            }

            LoadedModule loadedModule = (LoadedModule)iterator.next();
            if (Intrinsics.areEqual(loadedModule.getName(), fileName)) {
               loaded = true;
               break;
            }
         }
      }

      return loaded;
   }

   private final void dispatchToListeners(Context context, String eventName, List<ScriptListener> eventListeners, Object[] args, Function1<Object, Unit> callback) {
      boolean unusedFlag = false;
      LinkedHashSet touchedScopes = new LinkedHashSet();

      for (ScriptListener scriptListener : eventListeners) {
         if (PluginContext.INSTANCE.isPluginEnabled(scriptListener.getPluginName())) {
            touchedScopes.add(scriptListener.getScope());

            Object result;
            try {
               result = KotlinInterop.constructResult(PluginWatchdog.INSTANCE.guard(scriptListener.getPluginName(), 2000L, () -> {
                  ArrayList jsArgs = new ArrayList(args.length);
                  int i = 0;

                  for (int j = args.length; i < j; i++) {
                     Object argument = args[i];
                     jsArgs.add(Context.javaToJS(argument, scriptListener.getScope()));
                  }

                  ArrayList jsArgCollection = jsArgs;
                  Object[] jsArgArray = jsArgCollection.toArray(new Object[0]);
                  Object returned = scriptListener.getFn().call(context, scriptListener.getScope(), scriptListener.getScope(), jsArgArray);
                  Unit unit;
                  if (callback == null) {
                     unit = null;
                  } else {
                     callback.invoke(returned);
                     unit = Unit.INSTANCE;
                  }

                  return unit;
               }));
            } catch (Throwable throwable) {
               result = KotlinInterop.constructResult(ResultKt.createFailure(throwable));
            }

            Throwable failure = KotlinInterop.exceptionOrNullResult(result);
            if (failure != null) {
               SeraphInitializer.getLogger().error("Event '" + eventName + "' failed in a plugin", failure);
            }
         }
      }

      for (Scriptable scriptable : (Iterable<Scriptable>)touchedScopes) {
         MicrotaskPump.INSTANCE.pump(context, scriptable);
      }
   }

   static void dispatchToListeners$default(PluginManager pluginManager, Context context, String eventName, List eventListeners, Object[] args, Function1 callback, int mask, Object unused) {
      if ((mask & 16) != 0) {
         callback = null;
      }

      pluginManager.dispatchToListeners(context, eventName, eventListeners, args, callback);
   }

   public final void fire(@NotNull String eventName, @NotNull Object... args) {
      CopyOnWriteArrayList registeredListeners = listeners.get(eventName);
      if (registeredListeners != null) {
         CopyOnWriteArrayList eventListeners = registeredListeners;
         if (!eventListeners.isEmpty()) {
            ChatUtil.getMinecraft().addScheduledTask(() -> PluginRuntime.getContextFactory().call(context -> {
               dispatchToListeners$default(INSTANCE, context, eventName, eventListeners, args, null, 16, null);
               return Unit.INSTANCE;
            }));
         }
      }
   }

   private final boolean fireCancellable(String eventName, Object... args) {
      CopyOnWriteArrayList registeredListeners = listeners.get(eventName);
      if (registeredListeners != null) {
         CopyOnWriteArrayList eventListeners = registeredListeners;
         if (eventListeners.isEmpty()) {
            return false;
         } else {
            BooleanRef booleanRef = new BooleanRef();
            PluginRuntime.getContextFactory().call(context -> {
               INSTANCE.dispatchToListeners(context, eventName, eventListeners, args, returned -> {
                  if (returned instanceof Boolean && !(Boolean)returned) {
                     booleanRef.element = true;
                  }

                  return Unit.INSTANCE;
               });
               return Unit.INSTANCE;
            });
            return booleanRef.element;
         }
      } else {
         return false;
      }
   }

   private final void fireImmediately(String eventName, Object... args) {
      CopyOnWriteArrayList registeredListeners = listeners.get(eventName);
      if (registeredListeners != null) {
         CopyOnWriteArrayList eventListeners = registeredListeners;
         if (!eventListeners.isEmpty()) {
            PluginRuntime.getContextFactory().call(context -> {
               dispatchToListeners$default(INSTANCE, context, eventName, eventListeners, args, null, 16, null);
               return Unit.INSTANCE;
            });
         }
      }
   }

   public final int addListener(@NotNull String event, @NotNull PluginModule pluginContext, @NotNull Scriptable scope, @NotNull Function fn) {
      if (!PluginRuntime.access$getKNOWN_EVENTS$p().contains(event)) {
         SeraphInitializer.getLogger()
            .warn(
               "Plugin '"
                  + pluginContext.getModuleName()
                  + "' listened for the unknown event '"
                  + event
                  + "'; nothing will ever fire it. Known events: "
                  + KotlinDefaults.joinToString(CollectionsKt.sorted(PluginRuntime.access$getKNOWN_EVENTS$p()), ", ", null, null, 0, null, null, 62, null)
            );
      }

      int andIncrement = nextListenerId.getAndIncrement();
      Map listenerMap = listeners;
      Object existingList = listenerMap.get(event);
      Object targetList;
      if (existingList == null) {
         CopyOnWriteArrayList newList = new CopyOnWriteArrayList();
         listenerMap.put(event, newList);
         targetList = newList;
      } else {
         targetList = existingList;
      }

      Collection listenerCollection = (Collection)targetList;
      listenerCollection.add(new ScriptListener(andIncrement, pluginContext, scope, fn));
      return andIncrement;
   }

   public final boolean removeListener(int listenerId) {
      Collection<CopyOnWriteArrayList<ScriptListener>> iterable = listeners.values();
      boolean removed;
      if ((Object)iterable instanceof Collection && ((Collection)iterable).isEmpty()) {
         removed = false;
      } else {
         Iterator iterator = iterable.iterator();

         while (true) {
            if (!iterator.hasNext()) {
               removed = false;
               break;
            }

            CopyOnWriteArrayList eventListeners = (CopyOnWriteArrayList)iterator.next();
            Function1 hasMatchingId = scriptListener -> {
               return ((ScriptListener)scriptListener).getId() == listenerId;
            };
            if (eventListeners.removeIf(listener -> (Boolean)hasMatchingId.invoke(listener))) {
               removed = true;
               break;
            }
         }
      }

      return removed;
   }

   public final void registerCommand(
      @NotNull String name, @NotNull PluginModule pluginContext, @NotNull Scriptable scope, @NotNull Function fn, @Nullable Function callback
   ) {
      String moduleName = pluginContext.getModuleName();
      if (!PluginContext.INSTANCE.isPluginEnabled(moduleName)) {
         SeraphInitializer.getLogger().warn("Plugin '" + moduleName + "' attempted to register command '/" + name + "' while disabled; ignoring.");
      } else {
         String commandName = name.toLowerCase(Locale.ROOT);
         CommandHandler commandHandlerx;
         if (commandHandler != null) {
            commandHandlerx = commandHandler;
         } else {
            Intrinsics.throwUninitializedPropertyAccessException("commandHandler");
            commandHandlerx = null;
         }

         if (commandHandlerx.getCommands().containsKey(commandName)) {
            SeraphInitializer.getLogger().warn("Plugin execution halted: command '/" + commandName + "' already occupies registry space.");
         } else {
            PluginCommand pluginCommand = new PluginCommand(commandName, pluginContext, scope, fn, callback);
            commandHandlerx.registerCommand(pluginCommand);
            registeredCommands.add(pluginCommand);
            SeraphInitializer.getLogger().info("Successfully linked command: /" + commandName);
         }
      }
   }

   public static void registerCommand(
      PluginManager pluginManager, String name, PluginModule pluginModule, Scriptable scriptable, Function callback, Function tabCompleter, int mask, Object unused
   ) {
      if ((mask & 16) != 0) {
         tabCompleter = null;
      }

      pluginManager.registerCommand(name, pluginModule, scriptable, callback, tabCompleter);
   }

   @Subscribe
   public final void onTick(@NotNull ClientTickEvent event) {
      if (ChatUtil.getMinecraft().thePlayer != null && ChatUtil.getMinecraft().theWorld != null) {
         this.fire("tick");
      }
   }

   @Subscribe
   public final void onWorldUnload(@NotNull WorldUnloadEvent event) {
      this.fire("worldUnload");
   }

   @Subscribe
   public final void onRenderOverlay(@NotNull RenderTickPostEvent event) {
      if (ChatUtil.getMinecraft().thePlayer != null && ChatUtil.getMinecraft().theWorld != null && ChatUtil.getMinecraft().currentScreen == null) {
         this.fireImmediately("renderOverlay");
      }
   }

   @NotNull
   public final PluginStorageApi getStorage(@NotNull String pluginName, @NotNull PluginModule pluginContext) {
      Map storageMap = storageApis;
      Object existingStorage = storageMap.get(pluginName);
      Object storage;
      if (existingStorage == null) {
         PluginStorageApi pluginStorageApi = new PluginStorageApi(pluginName, pluginContext);
         storageMap.put(pluginName, pluginStorageApi);
         storage = pluginStorageApi;
      } else {
         storage = existingStorage;
      }

      return (PluginStorageApi)storage;
   }

   @NotNull
   public final List<PluginMetadata> getAllPluginConfigs() {
      return CollectionsKt.toList(pluginConfigs.values());
   }

   public final void setPluginEnabled(@NotNull String pluginName, boolean enabled) {
      WebsocketConfig websocketConfig = Seraph.INSTANCE.getWebsocketConfig();
      Set enabledPlugins = CollectionsKt.toMutableSet(websocketConfig.getPlugins().getEnabledPlugins());
      if (enabled) {
         boolean added = enabledPlugins.add(pluginName);
      } else {
         boolean wasRemoved = enabledPlugins.remove(pluginName);
      }

      Seraph.INSTANCE
         .setWebsocketConfig(
            WebsocketConfig.copy$default(
               websocketConfig, null, null, null, null, null, null, WebsocketPlugins.copy$default(websocketConfig.getPlugins(), false, enabledPlugins, 1, null), 63, null
            )
         );
      JsonFileStore.INSTANCE.saveConfig();
      PluginMetadata foundMetadata = pluginConfigs.get(pluginName);
      if (foundMetadata != null) {
         PluginMetadata pluginMetadata = foundMetadata;
         pluginConfigs.put(
            pluginName,
            PluginMetadata.copy$default(
               pluginMetadata, null, null, null, null, null, null, PluginContext.INSTANCE.isPluginEnabled(pluginName), null, null, 447, null
            )
         );
      }
   }

   public final void updatePluginConfig(@NotNull String pluginName, @NotNull Map<String, ? extends Object> updates) {
      PluginMetadata foundMetadata = pluginConfigs.get(pluginName);
      if (foundMetadata != null) {
         PluginMetadata pluginMetadata = foundMetadata;
         Map configDefaults = pluginMetadata.getConfigDefaults();
         Map mutableDefaults = TypeIntrinsics.isMutableMap(configDefaults) ? configDefaults : null;

         if (mutableDefaults != null) {
            Map config = mutableDefaults;

            for (Entry entry : updates.entrySet()) {
               String key = (String)entry.getKey();
               Object newValue = entry.getValue();
               if (newValue != null) {
                  config.put(key, newValue);
               }
            }

            this.persistPluginConfig(pluginMetadata);
         }
      }
   }

   private final void persistPluginConfig(PluginMetadata pluginMetadata) {
      Object result;
      try {
         Path path = JsonFileStore.INSTANCE.getPath().resolve("plugins").resolve("config");
         LinkOption[] linkOptions = new LinkOption[0];
         if (!Files.exists(path, Arrays.copyOf(linkOptions, linkOptions.length))) {
            FileAttribute[] fileAttributes = new FileAttribute[0];
            Files.createDirectories(path, Arrays.copyOf(fileAttributes, fileAttributes.length));
         }

         KotlinDefaults.writeText(
            path.resolve(pluginMetadata.getName() + ".json").toFile(), new Gson().toJson(pluginMetadata.getConfigDefaults()), null, 2, null
         );
         result = KotlinInterop.constructResult(Unit.INSTANCE);
      } catch (Throwable throwable) {
         result = KotlinInterop.constructResult(ResultKt.createFailure(throwable));
      }

      Throwable failure = KotlinInterop.exceptionOrNullResult(result);
      if (failure != null) {
         SeraphInitializer.getLogger().error("Failed to save runtime config for " + pluginMetadata.getName(), failure);
      }
   }

   @Subscribe
   public final void onFormattedPacket(@NotNull PacketReceiveEvent event) {
      Packet packet = event.getPacket();
      if (packet instanceof S02PacketChat) {
         IChatComponent iChatComponent = ((S02PacketChat)packet).getChatComponent();
         String message = ChatUtil.getStrippedText(iChatComponent);
         String formattedText = iChatComponent.getFormattedText();
         boolean isSystem = ((S02PacketChat)packet).getType() == 2;

         Object[] chatArgs = new Object[]{new ChatData(message, formattedText, isSystem)};
         if (this.fireCancellable("chat", chatArgs)) {
            event.setCancelled(true);
         }

         if (isSystem) {
            chatArgs = new Object[]{new ActionBarData(message, formattedText)};
            if (this.fireCancellable("actionBar", chatArgs)) {
               event.setCancelled(true);
            }
         }
      } else if (packet instanceof S45PacketTitle) {
         PluginManager titleManager;
         String eventName;
         Object[] titleArgs;
         byte messageIndex;
         String titleText;
         Object[] args;
         label171: {
            args = new Object[]{((S45PacketTitle)packet).getType().name(), null};
            IChatComponent packetMessage = ((S45PacketTitle)packet).getMessage();
            PluginManager pluginManager;
            String pendingEventName;
            Object[] pendingArgs;
            byte pendingIndex;
            if (packetMessage == null) {
               pendingIndex = 1;
               pendingArgs = args;
               pendingEventName = "title";
               pluginManager = this;
            } else {
               String strippedTitle = ChatUtil.getStrippedText(packetMessage);
               if (strippedTitle != null) {
                  titleText = strippedTitle;
                  messageIndex = 1;
                  titleArgs = args;
                  eventName = "title";
                  titleManager = this;
                  break label171;
               }

               pendingIndex = 1;
               pendingArgs = args;
               pendingEventName = "title";
               pluginManager = this;
            }

            titleText = "";
            messageIndex = pendingIndex;
            titleArgs = pendingArgs;
            eventName = pendingEventName;
            titleManager = pluginManager;
         }

         titleArgs[messageIndex] = titleText;
         titleManager.fire(eventName, args);
      } else if (packet instanceof S3FPacketCustomPayload) {
         String channelName = ((S3FPacketCustomPayload)packet).getChannelName();
         if (ClientChannelListener.getChannels(ClientChannelListener.getClientType()).contains(channelName)) {
            Object result;
            try {
               result = KotlinInterop.constructResult(ClientChannelListener.readPayload((S3FPacketCustomPayload)packet));
            } catch (Throwable throwable) {
               result = KotlinInterop.constructResult(ResultKt.createFailure(throwable));
            }

            Object payload = KotlinInterop.getOrNull(result);

            byte[] bytes = (byte[])payload;
            if ((byte[])payload != null) {
               result = bytes;

               for (ServerModData serverModData : ClientChannelListener.getServerModData(channelName, (byte[])result)) {
                  PluginManager pluginManager = INSTANCE;
                  Object[] args = new Object[]{serverModData};
                  pluginManager.fire("serverMod", args);
               }
            }
         }
      } else if (packet instanceof S08PacketPlayerPosLook) {
         Object[] args = new Object[]{
            new MovementData(
               ((S08PacketPlayerPosLook)packet).getX(),
               ((S08PacketPlayerPosLook)packet).getY(),
               ((S08PacketPlayerPosLook)packet).getZ(),
               ((S08PacketPlayerPosLook)packet).getYaw(),
               ((S08PacketPlayerPosLook)packet).getPitch()
            )
         };
         this.fire("playerMove", args);
      } else if (packet instanceof S23PacketBlockChange) {
         BlockPos blockPos = ((S23PacketBlockChange)packet).getBlockPosition();
         String localizedName = ((S23PacketBlockChange)packet).getBlockState().getBlock().getLocalizedName();
         String blockRegistryName = localizedName != null ? localizedName : "minecraft:air";

         Object[] args = new Object[]{new BlockUpdateData(blockPos.getX(), blockPos.getY(), blockPos.getZ(), blockRegistryName)};
         this.fire("blockUpdate", args);
      } else if (packet instanceof S22PacketMultiBlockChange) {
         net.minecraft.network.play.server.S22PacketMultiBlockChange.BlockUpdateData[] blockUpdateDatas = ((S22PacketMultiBlockChange)packet)
            .getChangedBlocks();
         int j = 0;

         for (int k = blockUpdateDatas.length; j < k; j++) {
            net.minecraft.network.play.server.S22PacketMultiBlockChange.BlockUpdateData blockUpdateData = blockUpdateDatas[j];
            BlockPos pos = blockUpdateData.getPos();
            String unlocalizedName = blockUpdateData.getBlockState().getBlock().getUnlocalizedName();
            String blockRegistryName = unlocalizedName != null ? unlocalizedName : "minecraft:air";

            Object[] args = new Object[]{new BlockUpdateData(pos.getX(), pos.getY(), pos.getZ(), blockRegistryName)};
            this.fire("blockUpdate", args);
         }
      } else if (packet instanceof S38PacketPlayerListItem) {
         Action action = ((S38PacketPlayerListItem)packet).getAction();

         for (AddPlayerData addPlayerData : ((S38PacketPlayerListItem)packet).getEntries()) {
            String uuid = addPlayerData.getProfile().getId().toString();
            String name = addPlayerData.getProfile().getName();
            if (action == Action.ADD_PLAYER) {
               Object[] args = new Object[]{new PlayerConnectionData(uuid, name)};
               this.fire("playerJoin", args);
            } else if (action == Action.REMOVE_PLAYER) {
               Object[] args = new Object[]{new PlayerConnectionData(uuid, name)};
               this.fire("playerLeave", args);
            }
         }
      } else if (packet instanceof S19PacketEntityStatus) {
         if (((S19PacketEntityStatus)packet).getOpCode() == 3) {
            Entity entity = ((S19PacketEntityStatus)packet).getEntity(ChatUtil.getMinecraft().theWorld);
            if (entity instanceof EntityPlayer) {
               Object[] args = new Object[]{((EntityPlayer)entity).getGameProfile().getId().toString()};
               this.fire("playerDeath", args);
            }
         }
      } else if (packet instanceof S07PacketRespawn) {
         PluginManager pluginManager;
         String eventName;
         Object[] respawnArgs;
         byte uuidIndex;
         String respawnUuid;
         Object[] args;
         label140: {
            args = new Object[1];
            EntityPlayerSP entityPlayerSP = ChatUtil.getMinecraft().thePlayer;
            PluginManager pendingManager;
            String respawnEventName;
            Object[] pendingRespawnArgs;
            byte pendingUuidIndex;
            if (entityPlayerSP == null) {
               pendingUuidIndex = 0;
               pendingRespawnArgs = args;
               respawnEventName = "playerRespawn";
               pendingManager = this;
            } else {
               GameProfile gameProfile = entityPlayerSP.getGameProfile();
               if (gameProfile == null) {
                  pendingUuidIndex = 0;
                  pendingRespawnArgs = args;
                  respawnEventName = "playerRespawn";
                  pendingManager = this;
               } else {
                  UUID uUID = gameProfile.getId();
                  if (uUID == null) {
                     pendingUuidIndex = 0;
                     pendingRespawnArgs = args;
                     respawnEventName = "playerRespawn";
                     pendingManager = this;
                  } else {
                     String uuidString = uUID.toString();
                     if (uuidString != null) {
                        respawnUuid = uuidString;
                        uuidIndex = 0;
                        respawnArgs = args;
                        eventName = "playerRespawn";
                        pluginManager = this;
                        break label140;
                     }

                     pendingUuidIndex = 0;
                     pendingRespawnArgs = args;
                     respawnEventName = "playerRespawn";
                     pendingManager = this;
                  }
               }
            }

            respawnUuid = "";
            uuidIndex = pendingUuidIndex;
            respawnArgs = pendingRespawnArgs;
            eventName = respawnEventName;
            pluginManager = pendingManager;
         }

         respawnArgs[uuidIndex] = respawnUuid;
         pluginManager.fire(eventName, args);
      } else if (packet instanceof S0APacketUseBed) {
         EntityPlayer entityPlayer = ((S0APacketUseBed)packet).getPlayer(ChatUtil.getMinecraft().theWorld);
         if (entityPlayer != null) {
            Object[] args = new Object[]{new InteractionData(entityPlayer.getEntityId(), "SLEEP")};
            this.fire("playerInteract", args);
         }
      } else if (packet instanceof S12PacketEntityVelocity) {
         Object[] args = new Object[]{
            new EntityVelocityData(
               ((S12PacketEntityVelocity)packet).getEntityID(),
               ((S12PacketEntityVelocity)packet).getMotionX() / 8000.0,
               ((S12PacketEntityVelocity)packet).getMotionY() / 8000.0,
               ((S12PacketEntityVelocity)packet).getMotionZ() / 8000.0
            )
         };
         this.fire("entityVelocity", args);
      } else if (packet instanceof S29PacketSoundEffect) {
         Object[] args = new Object[]{
            new SoundData(
               ((S29PacketSoundEffect)packet).getSoundName(),
               ((S29PacketSoundEffect)packet).getX(),
               ((S29PacketSoundEffect)packet).getY(),
               ((S29PacketSoundEffect)packet).getZ(),
               ((S29PacketSoundEffect)packet).getVolume(),
               ((S29PacketSoundEffect)packet).getPitch()
            )
         };
         this.fire("soundPlay", args);
      } else if (packet instanceof S2APacketParticles) {
         Object[] args = new Object[]{
            new ParticleData(
               ((S2APacketParticles)packet).getParticleType().name(),
               ((S2APacketParticles)packet).getXCoordinate(),
               ((S2APacketParticles)packet).getYCoordinate(),
               ((S2APacketParticles)packet).getZCoordinate(),
               ((S2APacketParticles)packet).getParticleCount()
            )
         };
         this.fire("particleSpawn", args);
      } else if (packet instanceof S2DPacketOpenWindow) {
         Object[] args = new Object[]{
            new WindowData(
               ((S2DPacketOpenWindow)packet).getWindowId(),
               ChatUtil.getStrippedText(((S2DPacketOpenWindow)packet).getWindowTitle()),
               ((S2DPacketOpenWindow)packet).getSlotCount()
            )
         };
         this.fire("windowOpen", args);
      } else if (packet instanceof S2EPacketCloseWindow) {
         this.fire("windowClose");
      } else if (packet instanceof S3BPacketScoreboardObjective) {
         Object[] args = new Object[1];
         String objectiveName = ((S3BPacketScoreboardObjective)packet).func_149339_c();
         String objectiveValue = ((S3BPacketScoreboardObjective)packet).func_149337_d();
         PluginManager pluginManager;
         String scoreboardEventName;
         Object[] scoreboardArgs;
         byte objectiveIndex;
         String rawObjectiveName;
         String displayValue;
         if (objectiveValue != null) {
            displayValue = objectiveValue;
            rawObjectiveName = objectiveName;
            objectiveIndex = 0;
            scoreboardArgs = args;
            scoreboardEventName = "scoreboardObjective";
            pluginManager = this;
         } else {
            displayValue = "";
            rawObjectiveName = objectiveName;
            objectiveIndex = 0;
            scoreboardArgs = args;
            scoreboardEventName = "scoreboardObjective";
            pluginManager = this;
         }

         PluginManager objectiveManager;
         String eventName;
         Object[] objectiveArgs;
         byte argIndex;
         String name;
         String value;
         String type;
         label124: {
            EnumRenderType enumRenderType = ((S3BPacketScoreboardObjective)packet).func_179817_d();
            PluginManager fallbackManager;
            String fallbackEventName;
            Object[] fallbackArgs;
            byte fallbackIndex;
            String fallbackName;
            String fallbackValue;
            if (enumRenderType == null) {
               fallbackValue = displayValue;
               fallbackName = rawObjectiveName;
               fallbackIndex = objectiveIndex;
               fallbackArgs = scoreboardArgs;
               fallbackEventName = scoreboardEventName;
               fallbackManager = pluginManager;
            } else {
               String renderTypeName = enumRenderType.name();
               if (renderTypeName != null) {
                  type = renderTypeName;
                  value = displayValue;
                  name = rawObjectiveName;
                  argIndex = objectiveIndex;
                  objectiveArgs = scoreboardArgs;
                  eventName = scoreboardEventName;
                  objectiveManager = pluginManager;
                  break label124;
               }

               fallbackValue = displayValue;
               fallbackName = rawObjectiveName;
               fallbackIndex = objectiveIndex;
               fallbackArgs = scoreboardArgs;
               fallbackEventName = scoreboardEventName;
               fallbackManager = pluginManager;
            }

            type = "INTEGER";
            value = fallbackValue;
            name = fallbackName;
            argIndex = fallbackIndex;
            objectiveArgs = fallbackArgs;
            eventName = fallbackEventName;
            objectiveManager = fallbackManager;
         }

         int mode = ((S3BPacketScoreboardObjective)packet).func_149338_e();
         objectiveArgs[argIndex] = new ScoreboardObjectiveData(name, value, type, mode);
         objectiveManager.fire(eventName, args);
      }
   }

   @Subscribe
   public final void onPacket(@NotNull PacketReceiveEvent event) {
      Object[] packetArgs = new Object[]{event.getPacket()};
      if (this.fireCancellable("packet", packetArgs)) {
         event.setCancelled(true);
      }
   }

   private final Object safeProperty(Scriptable scriptable, String key) {
      Object property = ScriptableObject.getProperty(scriptable, key);
      return !Intrinsics.areEqual(property, Scriptable.NOT_FOUND) && !Intrinsics.areEqual(property, Context.getUndefinedValue())
         ? property
         : null;
   }

   private final PluginMetadata readModule(Scriptable scriptable, String fallbackName) {
      String pluginName;
      label46: {
         Object nameProperty = this.safeProperty(scriptable, "name");
         if (nameProperty != null) {
            nameProperty = nameProperty.toString();
            if (nameProperty != null) {
               pluginName = (String)nameProperty;
               break label46;
            }
         }

         pluginName = fallbackName;
      }

      List listx = this.toStringList(this.safeProperty(scriptable, "permissions"));
      List dependsOn = this.toStringList(this.safeProperty(scriptable, "dependsOn"));
      List secrets = this.toStringList(this.safeProperty(scriptable, "secrets"));
      Object property = ScriptableObject.getProperty(scriptable, "config");
      Map configMap;
      if (property instanceof ScriptableObject) {
         Object sanitised = PluginObservableMap.Companion.sanitise(property);
         Map sanitisedMap = sanitised instanceof Map ? (Map)sanitised : null;

         if (sanitisedMap != null) {
            configMap = sanitisedMap;
         } else {
            configMap = MapsKt.emptyMap();
         }
      } else {
         configMap = MapsKt.emptyMap();
      }

      Object versionProperty = this.safeProperty(scriptable, "version");
      String nameForVersion;
      String versionText;
      if (versionProperty == null) {
         versionText = null;
         nameForVersion = pluginName;
      } else {
         versionText = versionProperty.toString();
         nameForVersion = pluginName;
      }

      Object authorProperty = this.safeProperty(scriptable, "author");
      String nameForAuthor;
      String versionForAuthor;
      String authorText;
      if (authorProperty == null) {
         authorText = null;
         versionForAuthor = versionText;
         nameForAuthor = nameForVersion;
      } else {
         authorText = authorProperty.toString();
         versionForAuthor = versionText;
         nameForAuthor = nameForVersion;
      }

      Object descriptionProperty = this.safeProperty(scriptable, "description");
      String name;
      String version;
      String author;
      String description;
      if (descriptionProperty == null) {
         description = null;
         author = authorText;
         version = versionForAuthor;
         name = nameForAuthor;
      } else {
         description = descriptionProperty.toString();
         author = authorText;
         version = versionForAuthor;
         name = nameForAuthor;
      }

      Map mergedConfig = this.loadPluginConfig(pluginName, configMap);
      boolean pluginEnabled = PluginContext.INSTANCE.isPluginEnabled(pluginName);
      Map configDefaults = mergedConfig;
      return new PluginMetadata(name, version, author, description, configDefaults, listx, pluginEnabled, dependsOn, secrets);
   }

   private final List<String> toStringList(Object array) {
      if (!(array instanceof Scriptable)) {
         return CollectionsKt.emptyList();
      } else {
         Object property = ScriptableObject.getProperty((Scriptable)array, "length");
         Number lengthNumber = property instanceof Number ? (Number)property : null;

         int length = lengthNumber == null ? 0 : lengthNumber.intValue();

         Iterable iterable = RangesKt.until(0, length);
         ArrayList entryTexts = new ArrayList();
         Iterator iterator = iterable.iterator();

         while (iterator.hasNext()) {
            String entryText;
            label47: {
               int index = ((IntIterator)iterator).nextInt();
               Object element = ScriptableObject.getProperty((Scriptable)array, index);
               if (element != null) {
                  element = element.toString();
                  if (element != null) {
                     String text = (String)element;
                     if (!StringsKt.isBlank(text)) {
                        entryText = text;
                     } else {
                        entryText = null;
                     }
                     break label47;
                  }
               }

               entryText = null;
            }

            if (entryText != null) {
               entryTexts.add(entryText);
            }
         }

         return entryTexts;
      }
   }

   @SneakyThrows
   private final Map<String, Object> loadPluginConfig(String pluginName, Map<String, ? extends Object> defaults) {
      boolean unusedFlag = false;
      Map config = new LinkedHashMap();
      config.putAll(defaults);
      Path path = JsonFileStore.INSTANCE.getPath().resolve("plugins").resolve("config");
      LinkOption[] linkOptions = new LinkOption[0];
      if (!Files.exists(path, Arrays.copyOf(linkOptions, linkOptions.length))) {
         FileAttribute[] fileAttributes = new FileAttribute[0];
         Files.createDirectories(path, Arrays.copyOf(fileAttributes, fileAttributes.length));
      }

      File file = path.resolve(pluginName + ".json").toFile();
      if (file.exists()) {
         Object result;
         try {
            Gson gson = new Gson();
            JsonObject jsonObject = JsonElementKt.getJsonObject(Json.Default.parseToJsonElement(KotlinDefaults.readText(file, null, 1, null)));

            for (Entry entry : defaults.entrySet()) {
               String key = (String)entry.getKey();
               Object defaultValue = entry.getValue();
               JsonElement storedElement = jsonObject.get((Object)key);
               if (storedElement != null) {
                  JsonElement jsonElement = storedElement;
                  if (jsonElement instanceof JsonPrimitive) {
                     Object parsedValue;
                     if (defaultValue instanceof Boolean) {
                        parsedValue = JsonElementKt.getBoolean((JsonPrimitive)jsonElement);
                     } else if (defaultValue instanceof Number) {
                        Long parsedLong = JsonElementKt.getLongOrNull((JsonPrimitive)jsonElement);
                        if (parsedLong != null) {
                           parsedValue = parsedLong;
                        } else {
                           parsedValue = JsonElementKt.getDouble((JsonPrimitive)jsonElement);
                        }
                     } else if (defaultValue instanceof String) {
                        parsedValue = ((JsonPrimitive)jsonElement).getContent();
                     } else {
                        parsedValue = gson.fromJson(((JsonPrimitive)jsonElement).toString(), defaultValue.getClass());
                     }

                     config.put(key, parsedValue);
                  } else {
                     config.put(key, gson.fromJson(jsonElement.toString(), defaultValue.getClass()));
                  }
               }
            }

            result = KotlinInterop.constructResult(Unit.INSTANCE);
         } catch (Throwable throwable) {
            result = KotlinInterop.constructResult(ResultKt.createFailure(throwable));
         }

         Throwable parseFailure = KotlinInterop.exceptionOrNullResult(result);
         if (parseFailure != null) {
            SeraphInitializer.getLogger().error("Failed to parse config for " + pluginName + ", resetting to defaults", parseFailure);
         }
      } else {
         Object result;
         try {
            KotlinDefaults.writeText(file, new Gson().toJson(config), null, 2, null);
            result = KotlinInterop.constructResult(Unit.INSTANCE);
         } catch (Throwable throwable) {
            result = KotlinInterop.constructResult(ResultKt.createFailure(throwable));
         }

         Throwable writeFailure = KotlinInterop.exceptionOrNullResult(result);
         if (writeFailure != null) {
            SeraphInitializer.getLogger().error("Failed to write initial config for " + pluginName, writeFailure);
         }
      }

      return config;
   }

   private final String resolvePluginName(String fileName, String preparedSource) {
      Iterable iterable = loadedModules;
      Iterator iterator = iterable.iterator();

      Object found;
      while (true) {
         if (iterator.hasNext()) {
            Object candidate = iterator.next();
            LoadedModule candidateModule = (LoadedModule)candidate;
            if (!Intrinsics.areEqual(candidateModule.getName(), fileName)) {
               continue;
            }

            found = candidate;
            break;
         }

         found = null;
         break;
      }

      LoadedModule loadedModule = (LoadedModule)found;
      if (loadedModule != null) {
         return loadedModule.getContext().getModuleName();
      } else {
         String pluginName = StringsKt.removeSuffix(fileName, ".js");
         String extractedSource = this.extractMetadataSource(preparedSource, fileName);
         PluginMetadata pluginMetadata;
         if (extractedSource == null) {
            pluginMetadata = null;
         } else {
            String metadataSource = extractedSource;
            PluginManager pluginManager = INSTANCE;

            Object result;
            try {
               result = KotlinInterop.constructResult(PluginRuntime.getContextFactory().call(context -> {
                  boolean unusedFlag = false;
                  context.setOptimizationLevel(-1);
                  context.setLanguageVersion(200);
                  ScriptableObject scriptableObject = context.initSafeStandardObjects(null, true);
                  Object evaluated = context.evaluateString(scriptableObject, '(' + metadataSource + ')', fileName + " [metadata]", 1, null);
                  Scriptable scriptable = evaluated instanceof Scriptable ? (Scriptable)evaluated : null;

                  return scriptable == null ? null : pluginManager.readModule(scriptable, pluginName);
               }));
            } catch (Throwable throwable) {
               result = KotlinInterop.constructResult(ResultKt.createFailure(throwable));
            }

            Throwable failure = KotlinInterop.exceptionOrNullResult(result);
            if (failure != null) {
               SeraphInitializer.getLogger().warn("Could not read the metadata of '" + fileName + "' without running it", failure);
            }

            Object metadataValue = KotlinInterop.getOrNull(result);

            pluginMetadata = (PluginMetadata)metadataValue;
         }

         if (pluginMetadata != null) {
            pluginConfigs.put(pluginMetadata.getName(), pluginMetadata);
            return pluginMetadata.getName();
         } else {
            SeraphInitializer.getLogger().info("Plugin '" + fileName + "' declares no readable metadata; listing it under its file name");
            Map configs = pluginConfigs;
            Object existingConfig = configs.get(pluginName);
            if (existingConfig == null) {
               PluginMetadata fallbackMetadata = new PluginMetadata(
                  pluginName, null, null, "", MapsKt.emptyMap(), CollectionsKt.emptyList(), PluginContext.INSTANCE.isPluginEnabled(pluginName), null, null, 384, null
               );
               configs.put(pluginName, fallbackMetadata);
            }

            return pluginName;
         }
      }
   }

   private final String extractMetadataSource(String source, String fileName) {
      CompilerEnvirons environs = new CompilerEnvirons();
      environs.setLanguageVersion(200);
      environs.setRecordingComments(false);
      environs.setErrorReporter(SilentErrorReporter.INSTANCE);
      CompilerEnvirons compilerEnvirons = environs;

      Object result;
      try {
         result = KotlinInterop.constructResult(new Parser(compilerEnvirons).parse(source, fileName, 1));
      } catch (Throwable throwable) {
         result = KotlinInterop.constructResult(ResultKt.createFailure(throwable));
      }

      Object parsed = KotlinInterop.getOrNull(result);

      AstRoot parsedRoot = (AstRoot)parsed;
      if ((AstRoot)parsed != null) {
         AstRoot astRoot = parsedRoot;
         ObjectRef objectRef = new ObjectRef();
         astRoot.visitAll(astNode -> {
            if (objectRef.element != null) {
               return false;
            } else {
               FunctionCall functionCall = astNode instanceof FunctionCall ? (FunctionCall)astNode : null;

               if (functionCall != null) {
                  AstNode target = functionCall.getTarget();
                  Name name = target instanceof Name ? (Name)target : null;

                  String identifier = name == null ? null : name.getIdentifier();

                  if (Intrinsics.areEqual(identifier, "declareModule")) {
                     if (!functionCall.getArguments().isEmpty()) {
                        objectRef.element = CollectionsKt.first(functionCall.getArguments()).toSource();
                        return false;
                     }
                  }

                  return true;
               } else {
                  return true;
               }
            }
         });
         return (String)objectRef.element;
      } else {
         return null;
      }
   }

   private final List<String> findMissingDependencies(String pluginName2) {
      PluginMetadata pluginMetadata = pluginConfigs.get(pluginName2);
      if (pluginMetadata != null) {
         List dependsOn = pluginMetadata.getDependsOn();
         if (dependsOn != null) {
            Iterable iterable = dependsOn;
            ArrayList missing = new ArrayList();

            for (Object element : iterable) {
               String pluginName = (String)element;
               if (!(pluginConfigs.get(pluginName) != null && PluginContext.INSTANCE.isPluginEnabled(pluginName))) {
                  missing.add(element);
               }
            }

            return missing;
         }
      }

      return CollectionsKt.emptyList();
   }

   private final List<DiscoveredPlugin> sortByDependencies(List<DiscoveredPlugin> plugins) {
      Iterable iterable = plugins;
      int capacity = RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault(iterable, 10)), 16);
      Map dependencies = new LinkedHashMap(capacity);

      for (Object element : iterable) {
         DiscoveredPlugin discoveredPlugin = (DiscoveredPlugin)element;
         String pluginName = discoveredPlugin.getPluginName();
         PluginMetadata pluginMetadata = pluginConfigs.get(discoveredPlugin.getPluginName());
         String key;
         List listx;
         if (pluginMetadata == null) {
            String nameWithoutMetadata = pluginName;
            listx = null;
            key = nameWithoutMetadata;
         } else {
            listx = pluginMetadata.getDependsOn();
            key = pluginName;
         }

         String pairKey;
         List pairValue;
         if (listx != null) {
            pairValue = listx;
            pairKey = key;
         } else {
            pairValue = CollectionsKt.emptyList();
            pairKey = key;
         }

         Pair pair = TuplesKt.to(pairKey, pairValue);
         dependencies.put(pair.getFirst(), pair.getSecond());
      }

      iterable = dependencies.values();
      boolean noDependencies;
      if (iterable instanceof Collection && ((Collection)iterable).isEmpty()) {
         noDependencies = true;
      } else {
         Iterator iterator = iterable.iterator();

         while (true) {
            if (!iterator.hasNext()) {
               noDependencies = true;
               break;
            }

            List requirements = (List)iterator.next();
            if (!requirements.isEmpty()) {
               noDependencies = false;
               break;
            }
         }
      }

      if (noDependencies) {
         return plugins;
      } else {
         Iterable pluginsToIndex = plugins;
         int indexCapacity = RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault(pluginsToIndex, 10)), 16);
         Map index = new LinkedHashMap(indexCapacity);

         for (Object pluginElement : pluginsToIndex) {
            DiscoveredPlugin discoveredPlugin = (DiscoveredPlugin)pluginElement;
            index.put(discoveredPlugin.getPluginName(), pluginElement);
         }

         Map pluginsByName = index;
         Iterable pluginsToSort = plugins;
         PluginDependencySorter pluginDependencySorter = PluginDependencySorter.INSTANCE;
         ArrayList names = new ArrayList(CollectionsKt.collectionSizeOrDefault(pluginsToSort, 10));

         for (Object nameElement : pluginsToSort) {
            DiscoveredPlugin discoveredPlugin = (DiscoveredPlugin)nameElement;
            names.add(discoveredPlugin.getPluginName());
         }

         List sortedNames = pluginDependencySorter.sort(
            names,
            dependencies,
            cycle -> {
               SeraphInitializer.getLogger()
                  .error(
                     "Plugins "
                        + KotlinDefaults.joinToString(cycle, " -> ", null, null, 0, null, null, 62, null)
                        + " depend on each other in a circle, so the order between them is arbitrary"
                  );
               return Unit.INSTANCE;
            }
         );
         Iterable orderedNames = sortedNames;
         ArrayList orderedPlugins = new ArrayList();

         for (Object orderedElement : orderedNames) {
            String orderedName = (String)orderedElement;
            DiscoveredPlugin discoveredPlugin = (DiscoveredPlugin)pluginsByName.get(orderedName);
            if (discoveredPlugin != null) {
               DiscoveredPlugin orderedPlugin = discoveredPlugin;
               orderedPlugins.add(orderedPlugin);
            }
         }

         return orderedPlugins;
      }
   }

   @Nullable
   public final Scriptable moduleExports(@NotNull String id) {
      Iterable iterable = loadedModules;
      Iterator iterator = iterable.iterator();

      Object found;
      while (true) {
         if (iterator.hasNext()) {
            Object candidate = iterator.next();
            LoadedModule loadedModule = (LoadedModule)candidate;
            if (!StringsKt.equals(loadedModule.getContext().getModuleName(), id, true)) {
               continue;
            }

            found = candidate;
            break;
         }

         found = null;
         break;
      }

      LoadedModule module = (LoadedModule)found;
      return (LoadedModule)found == null ? null : module.getExports();
   }

   private final Script compileScript(Context context, String source, String sourceName) {
      if (context.getOptimizationLevel() < 0) {
         return context.compileString(source, sourceName, 1, null);
      } else {
         Object result;
         try {
            result = KotlinInterop.constructResult(context.compileString(source, sourceName, 1, null));
         } catch (Throwable throwable) {
            result = KotlinInterop.constructResult(ResultKt.createFailure(throwable));
         }

         Throwable compileFailure = KotlinInterop.exceptionOrNullResult(result);
         Object script;
         if (compileFailure != null) {
            Throwable throwable = compileFailure;
            SeraphInitializer.getLogger().warn("Could not compile '" + sourceName + "' to bytecode, running it interpreted instead", throwable);
            context.setOptimizationLevel(-1);
            script = context.compileString(source, sourceName, 1, null);
         } else {
            script = result;
         }

         return (Script)script;
      }
   }

   private final void runPlugin(String pluginName, String preparedSource, Path path, String moduleName, String source) {
      PluginRuntime.getContextFactory()
         .call(
            context -> {
               Context targetContext;
               byte optimizationLevel;
               if (!KotlinDefaults.endsWith(pluginName, ".mod.js", false, 2, null)) {
                  optimizationLevel = -1;
                  targetContext = context;
               } else {
                  optimizationLevel = 9;
                  targetContext = context;
               }

               targetContext.setOptimizationLevel(optimizationLevel);
               context.setLanguageVersion(200);
               ScriptableObject scriptableObject = context.initSafeStandardObjects(null, false);
               ClassCache classCache = ClassCache.get(scriptableObject);
               if (classCache != null) {
                  classCache.clearCaches();
               }

               PolyfillInstaller.INSTANCE.install(context, scriptableObject);
               PluginModule pluginModule = new PluginModule(moduleName, null, 2, null);
               PluginTimerApi pluginTimerApi = new PluginTimerApi(scriptableObject, pluginModule, null, 4, null);
               timerApis.add(pluginTimerApi);
               PluginModuleLoader pluginModuleLoader = new PluginModuleLoader(path, scriptableObject, id -> INSTANCE.moduleExports(id));
               PluginConfigApi pluginConfigApi = new PluginConfigApi(pluginModule, pluginConfigs, null, 4, null);
               pluginConfigApi.setParentScope(scriptableObject);
               pluginConfigApi.setPrototype(ScriptableObject.getObjectPrototype(scriptableObject));
               ScriptableObject.putProperty(scriptableObject, "_rawConfig", pluginConfigApi);
               DeclareModuleFunction declareModuleFunction = new DeclareModuleFunction(moduleName, pluginModule);
               SavePluginConfigFunction savePluginConfigFunction = new SavePluginConfigFunction(pluginModule);
               ScriptableObject.putProperty(scriptableObject, "chat", Context.javaToJS(new PluginChatApi(pluginModule), scriptableObject));
               ScriptableObject.putProperty(scriptableObject, "console", Context.javaToJS(new PluginLogger(pluginModule), scriptableObject));
               ScriptableObject.putProperty(
                  scriptableObject, "events", Context.javaToJS(new PluginClientEventsApi(scriptableObject, pluginModule), scriptableObject)
               );
               ScriptableObject.putProperty(scriptableObject, "player", Context.javaToJS(new PluginPlayerApi(pluginModule), scriptableObject));
               ScriptableObject.putProperty(scriptableObject, "world", Context.javaToJS(new PluginWorldApi(pluginModule), scriptableObject));
               ScriptableObject.putProperty(
                  scriptableObject, "http", Context.javaToJS(new PluginHttpApi(scriptableObject, pluginModule, null, null, null, 28, null), scriptableObject)
               );
               ScriptableObject.putProperty(scriptableObject, "scheduler", Context.javaToJS(pluginTimerApi, scriptableObject));
               ScriptableObject.putProperty(scriptableObject, "input", Context.javaToJS(new PluginKeyboardApi(), scriptableObject));
               ScriptableObject.putProperty(scriptableObject, "platform", Context.javaToJS(new PluginClientApi(), scriptableObject));
               ScriptableObject.putProperty(scriptableObject, "waypoints", Context.javaToJS(new PluginWorldTextApi(pluginModule), scriptableObject));
               ScriptableObject.putProperty(scriptableObject, "nametags", Context.javaToJS(new PluginNametagApi(pluginModule), scriptableObject));
               ScriptableObject.putProperty(scriptableObject, "overlay", Context.javaToJS(new PluginColumnApi(pluginModule), scriptableObject));
               ScriptableObject.putProperty(scriptableObject, "party", Context.javaToJS(new PluginPartyApi(), scriptableObject));
               ScriptableObject.putProperty(scriptableObject, "hud", Context.javaToJS(new PluginNotifyApi(pluginModule), scriptableObject));
               ScriptableObject.putProperty(scriptableObject, "movement", Context.javaToJS(new PluginSelfApi(pluginModule), scriptableObject));
               ScriptableObject.putProperty(scriptableObject, "text", Context.javaToJS(new PluginTextApi(), scriptableObject));
               ScriptableObject.putProperty(scriptableObject, "stats", Context.javaToJS(new PluginPlayersApi(scriptableObject, pluginModule), scriptableObject));
               ScriptableObject.putProperty(scriptableObject, "render", Context.javaToJS(new PluginScreenApi(pluginModule), scriptableObject));
               ScriptableObject.putProperty(
                  scriptableObject, "anticheat", Context.javaToJS(new PluginAnticheatApi(scriptableObject, pluginModule), scriptableObject)
               );
               ScriptableObject.putProperty(scriptableObject, "tray", Context.javaToJS(new PluginTrayApi(pluginModule), scriptableObject));
               ScriptableObject.putProperty(scriptableObject, "storage", Context.javaToJS(INSTANCE.getStorage(pluginName, pluginModule), scriptableObject));
               ScriptableObject.putProperty(scriptableObject, "declareModule", declareModuleFunction);
               ScriptableObject.putProperty(scriptableObject, "savePluginConfig", savePluginConfigFunction);
               ScriptableObject.putProperty(scriptableObject, "config", Context.javaToJS(pluginConfigApi, scriptableObject));
               SetTimeoutFunction setTimeoutFunction = new SetTimeoutFunction(pluginTimerApi);
               SetIntervalFunction setIntervalFunction = new SetIntervalFunction(pluginTimerApi);
               ClearTimerFunction clearTimerFunction = new ClearTimerFunction(pluginTimerApi);
               CronFunction cronFunction = new CronFunction(pluginTimerApi);
               ScriptableObject.putProperty(scriptableObject, "setTimeout", setTimeoutFunction);
               ScriptableObject.putProperty(scriptableObject, "setInterval", setIntervalFunction);
               ScriptableObject.putProperty(scriptableObject, "clearTimeout", clearTimerFunction);
               ScriptableObject.putProperty(scriptableObject, "clearInterval", clearTimerFunction);
               ScriptableObject.putProperty(scriptableObject, "cron", cronFunction);
               ScriptableObject.putProperty(scriptableObject, "clearCron", clearTimerFunction);
               RequireFunction requireFunction = new RequireFunction(pluginModuleLoader);
               Scriptable scriptable = context.newObject(scriptableObject);
               Scriptable moduleObject = context.newObject(scriptableObject);
               ScriptableObject.putProperty(moduleObject, "exports", scriptable);
               ScriptableObject.putProperty(scriptableObject, "require", requireFunction);
               ScriptableObject.putProperty(scriptableObject, "module", moduleObject);
               ScriptableObject.putProperty(scriptableObject, "exports", scriptable);
               ScriptableObject.putProperty(scriptableObject, "__filename", path.resolve(pluginName).toString());
               ScriptableObject.putProperty(scriptableObject, "__dirname", path.toString());
               Script script = INSTANCE.compileScript(context, preparedSource, pluginName);
               PluginWatchdog.INSTANCE.guard(moduleName, 10000L, () -> script.exec(context, scriptableObject));
               MicrotaskPump.INSTANCE.pump(context, scriptableObject);
               if (KotlinDefaults.endsWith(pluginName, ".mod.js", false, 2, null)) {
                  Object property = ScriptableObject.getProperty(moduleObject, "exports");
                  Scriptable exports = property instanceof Scriptable ? (Scriptable)property : null;

                  if (exports == null) {
                     SeraphInitializer.getLogger().warn("Module '" + pluginName + "' exported nothing, so it has no lifecycle to run");
                  } else {
                     loadedModules.add(new LoadedModule(pluginName, pluginModule, scriptableObject, exports, source));
                     INSTANCE.invokeModuleHook(context, "enable", CollectionsKt.last(loadedModules));
                  }
               }

               return Unit.INSTANCE;
            }
         );
   }

   private final void invokeModuleHook(Context context, String hookName, LoadedModule loadedModule) {
      Object property = ScriptableObject.getProperty(loadedModule.getExports(), hookName);
      Function hookOrNull = property instanceof Function ? (Function)property : null;

      if (hookOrNull != null) {
         Function hook = hookOrNull;

         try {
            property = KotlinInterop.constructResult(
               PluginWatchdog.INSTANCE
                  .guard(
                     loadedModule.getContext().getModuleName(),
                     10000L,
                     () -> hook.call(context, loadedModule.getScope(), loadedModule.getExports(), new Object[0])
                  )
            );
         } catch (Throwable throwable) {
            property = KotlinInterop.constructResult(ResultKt.createFailure(throwable));
         }

         Throwable failure = KotlinInterop.exceptionOrNullResult(property);
         if (failure != null) {
            SeraphInitializer.getLogger().error("The '" + hookName + "' hook of module '" + loadedModule.getName() + "' failed", failure);
         }

         MicrotaskPump.INSTANCE.pump(context, loadedModule.getScope());
      }
   }

   private final void disableModules() {
      if (!loadedModules.isEmpty()) {
         List listx = CollectionsKt.toList(loadedModules);
         loadedModules.clear();
         PluginManager pluginManager = this;

         Object result;
         try {
            result = pluginManager;
            PluginRuntime.getContextFactory().call(context -> {
               for (LoadedModule loadedModule : (Iterable<LoadedModule>)CollectionsKt.asReversed(listx)) {
                  pluginManager.invokeModuleHook(context, "disable", loadedModule);
               }

               return Unit.INSTANCE;
            });
            result = KotlinInterop.constructResult(Unit.INSTANCE);
         } catch (Throwable throwable) {
            result = KotlinInterop.constructResult(ResultKt.createFailure(throwable));
         }

         Throwable failure = KotlinInterop.exceptionOrNullResult(result);
         if (failure != null) {
            SeraphInitializer.getLogger().error("Could not wind down the loaded modules", failure);
         }
      }
   }

   public static final Object access$safeProperty(PluginManager pluginManager, Scriptable scriptable, String key) {
      return pluginManager.safeProperty(scriptable, key);
   }

   public static final Map access$getPluginConfigs$p() {
      return pluginConfigs;
   }

   public static final PluginMetadata access$readModule(PluginManager pluginManager, Scriptable scriptable, String fallbackName) {
      return pluginManager.readModule(scriptable, fallbackName);
   }

   public static final void access$persistPluginConfig(PluginManager pluginManager, PluginMetadata pluginMetadata) {
      pluginManager.persistPluginConfig(pluginMetadata);
   }

   static {
      SeraphInitializer.getLogger().info("Registering Plugin API features...");
      if (!ContextFactory.hasExplicitGlobal()) {
         ContextFactory.initGlobal(PluginRuntime.getContextFactory());
      }

      Runtime.getRuntime().addShutdownHook(new Thread(() -> INSTANCE.disableModules(), "seraph-plugin-shutdown"));
      SeraphInitializer.getLogger().info("Registered Plugin API features");
   }
}
