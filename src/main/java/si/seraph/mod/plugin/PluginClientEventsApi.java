package si.seraph.mod.plugin;

import java.util.Collection;
import java.util.List;
import java.util.Locale;

import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.Intrinsics;
import net.minecraft.client.entity.EntityPlayerSP;
import net.minecraft.util.ChatComponentText;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.mozilla.javascript.Context;
import org.mozilla.javascript.Function;
import org.mozilla.javascript.Scriptable;
import org.mozilla.javascript.ScriptableObject;
import org.mozilla.javascript.Wrapper;

import si.seraph.mod.SeraphInitializer;
import si.seraph.mod.command.TabCompletion;
import si.seraph.mod.util.ChatUtil;

public final class PluginClientEventsApi {
   @NotNull
   private final Scriptable scope;
   @NotNull
   private final PluginModule pluginContext;

   public PluginClientEventsApi(@NotNull Scriptable scope, @NotNull PluginModule pluginContext) {
      this.scope = scope;
      this.pluginContext = pluginContext;
   }

   public final int on(@NotNull String name, @NotNull Function fn) {
      return PluginManager.INSTANCE.addListener(name, this.pluginContext, this.scope, fn);
   }

   public final boolean off(int listenerId) {
      return PluginManager.INSTANCE.removeListener(listenerId);
   }

   @NotNull
   public final Scriptable completePlayers(@Nullable Object input) {
      String partial;
      if (input instanceof CharSequence) {
         partial = input.toString();
      } else if (input instanceof Scriptable) {
         Object property = ScriptableObject.getProperty((Scriptable)input, "length");
         int length = (property instanceof Number ? (Number)property : null) != null ? (property instanceof Number ? (Number)property : null).intValue() : 0;
         partial = length <= 0 ? "" : Context.toString(((Scriptable)input).get(length - 1, (Scriptable)input));
      } else {
         partial = "";
      }

      String partialName = partial;
      List suggestions = TabCompletion.filterByPrefix(CollectionsKt.listOf(partialName), ChatUtil.getOtherPlayerNames());
      if (suggestions == null) {
         suggestions = CollectionsKt.emptyList();
      }

      Collection suggestionCollection = suggestions;
      Object[] suggestionArray = suggestionCollection.toArray(new Object[0]);
      Context context = Context.getCurrentContext();
      if (context != null) {
         Scriptable scriptable = context.newArray(this.scope, suggestionArray);
         if (scriptable != null) {
            return scriptable;
         }
      }

      return PluginRuntime.getContextFactory().call(contextx -> contextx.newArray(this.scope, suggestionArray));
   }

   public final boolean isPacket(@Nullable Object packet, @NotNull String name) {
      Object target = packet;
      if (packet instanceof Wrapper) {
         Object unwrapped = ((Wrapper)packet).unwrap();
         if (unwrapped != null) {
            target = unwrapped;
         }
      }

      if (target == null) {
         return false;
      }

      return Intrinsics.areEqual(target.getClass().getSimpleName(), name) || Intrinsics.areEqual(target.getClass().getName(), name);
   }

   @JvmOverloads
   public final void registerCommand(@NotNull String name, @NotNull Object callback, @Nullable Function tabCompleter) {
      String commandName = name.toLowerCase(Locale.ROOT);
      if (callback instanceof Function) {
         PluginManager.INSTANCE.registerCommand(commandName, this.pluginContext, this.scope, (Function)callback, tabCompleter);
      } else if (callback instanceof Scriptable) {
         SubcommandDispatchFunction subcommandDispatchFunction = new SubcommandDispatchFunction(this, name, callback);
         Function completer = tabCompleter;
         if (tabCompleter == null) {
            completer = this.createSubcommandCompleter((Scriptable)callback);
         }

         Function resolvedCompleter = completer;
         PluginManager.INSTANCE.registerCommand(commandName, this.pluginContext, this.scope, subcommandDispatchFunction, resolvedCompleter);
      } else {
         SeraphInitializer.getLogger().error("Invalid registration argument type passed to command /" + commandName);
      }
   }

   public static void registerCommand$default(PluginClientEventsApi pluginClientEventsApi, String name, Object subcommands, Function callback, int mask, Object unused) {
      if ((mask & 4) != 0) {
         callback = null;
      }

      pluginClientEventsApi.registerCommand(name, subcommands, callback);
   }

   private final Function createSubcommandCompleter(Scriptable scriptable) {
      return new SubcommandTabCompleteFunction(scriptable);
   }

   private final void displayHelpMenu(String commandName, Scriptable scriptable) {
      String prefix = "§7[§6" + this.pluginContext.getModuleName() + "§7] §r";
      StringBuilder stringBuilder = new StringBuilder();
      StringBuilder helpBuilder = stringBuilder;
      boolean unusedFlag = false;
      stringBuilder.append("§cAvailable subcommands for /" + commandName + ':');
      stringBuilder.append("\n");
      Object[] ids = scriptable.getIds();
      int i = 0;

      for (int j = ids.length; i < j; i++) {
         Object id = ids[i];
         helpBuilder.append(" §7- §e" + id.toString().toLowerCase(Locale.ROOT)).append('\n');
      }

      String helpText = stringBuilder.toString();
      EntityPlayerSP entityPlayerSP = ChatUtil.getMinecraft().thePlayer;
      if (entityPlayerSP != null) {
         entityPlayerSP.addChatMessage(new ChatComponentText(prefix + helpText));
      }
   }

   @JvmOverloads
   public final void registerCommand(@NotNull String name, @NotNull Object callback) {
      registerCommand$default(this, name, callback, null, 4, null);
   }

   public static final void access$displayHelpMenu(PluginClientEventsApi pluginClientEventsApi, String commandName, Scriptable scriptable) {
      pluginClientEventsApi.displayHelpMenu(commandName, scriptable);
   }
}
