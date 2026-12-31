package si.seraph.mod.plugin;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.IntIterator;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.ranges.RangesKt;
import net.minecraft.command.CommandBase;
import net.minecraft.command.ICommandSender;
import net.minecraft.util.BlockPos;
import net.minecraft.util.ChatComponentText;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.mozilla.javascript.Context;
import org.mozilla.javascript.Function;
import org.mozilla.javascript.Scriptable;
import org.mozilla.javascript.Wrapper;

import si.seraph.mod.SeraphInitializer;
import si.seraph.mod.plugin.engine.MicrotaskPump;
import si.seraph.mod.util.KotlinInterop;

public final class PluginCommand extends CommandBase {
   @NotNull
   private final String name;
   @NotNull
   private final PluginModule pluginContext;
   @NotNull
   private final Scriptable scope;
   @NotNull
   private final Function callback;
   @Nullable
   private final Function tabCompleter;

   public PluginCommand(
      @NotNull String name, @NotNull PluginModule pluginContext, @NotNull Scriptable scope, @NotNull Function callback, @Nullable Function tabCompleter
   ) {
      this.name = name;
      this.pluginContext = pluginContext;
      this.scope = scope;
      this.callback = callback;
      this.tabCompleter = tabCompleter;
   }

   public PluginCommand(
      String name,
      PluginModule pluginModule,
      Scriptable scriptable,
      Function callback,
      Function tabCompleter,
      int mask,
      DefaultConstructorMarker defaultConstructorMarker
   ) {
      this(name, pluginModule, scriptable, callback, ((mask & 16) != 0) ? null : tabCompleter);
   }

   private final String pluginName() {
      return this.pluginContext.getModuleName();
   }

   @NotNull
   public final String getOwner() {
      return this.pluginContext.getModuleName();
   }

   @NotNull
   @Override
   public String getCommandName() {
      return this.name;
   }

   @Override
   public int getRequiredPermissionLevel() {
      return 0;
   }

   @NotNull
   @Override
   public String getCommandUsage(@Nullable ICommandSender iCommandSender) {
      return '/' + this.name + " <args>";
   }

   @Override
   public void processCommand(@Nullable ICommandSender iCommandSender, @NotNull String[] args) {
      if (!PluginContext.INSTANCE.isAllowed(this.pluginName(), "commands")) {
         if (iCommandSender != null) {
            iCommandSender.addChatMessage(new ChatComponentText("§cPlugin '" + this.pluginName() + "' is not enabled or lacks the 'commands' permission."));
         }
      } else {
         PluginRuntime.getContextFactory().call(context -> {
            PluginCommand pluginCommand = this;

            Object result;
            try {
               result = KotlinInterop.constructResult(PluginWatchdog.INSTANCE.guard(pluginCommand.pluginName(), 2000L, () -> {
                  boolean unusedFlag = false;
                  ArrayList jsArgs = new ArrayList(args.length);
                  int i = 0;

                  for (int j = args.length; i < j; i++) {
                     String argument = args[i];
                     jsArgs.add(Context.javaToJS(argument, pluginCommand.scope));
                  }

                  ArrayList jsArgCollection = jsArgs;
                  Object[] jsArgArray = jsArgCollection.toArray(new Object[0]);
                  Scriptable scriptable = context.newArray(pluginCommand.scope, jsArgArray);
                  Function callback = pluginCommand.callback;
                  Scriptable scope = pluginCommand.scope;
                  Scriptable thisScope = pluginCommand.scope;
                  Scriptable[] scriptables = new Scriptable[]{scriptable};
                  return callback.call(context, scope, thisScope, scriptables);
               }));
            } catch (Throwable throwable) {
               result = KotlinInterop.constructResult(ResultKt.createFailure(throwable));
            }

            Throwable failure = KotlinInterop.exceptionOrNullResult(result);
            if (failure != null) {
               SeraphInitializer.getLogger().error("Command '/" + this.name + "' failed execution within plugin context", failure);
            }

            MicrotaskPump.INSTANCE.pump(context, this.scope);
            return Unit.INSTANCE;
         });
      }
   }

   @Nullable
   @Override
   public List<String> addTabCompletionOptions(@Nullable ICommandSender iCommandSender, @Nullable String[] texts, @Nullable BlockPos blockPos) {
      if (this.tabCompleter == null) {
         return CollectionsKt.emptyList();
      } else {
         Function completer = this.tabCompleter;
         String[] providedArgs = texts;
         if (texts == null) {
            providedArgs = new String[0];
         }

         String[] safeArgs = providedArgs;
         return PluginRuntime.getContextFactory().call(context -> {
            PluginCommand pluginCommand = this;

            Object result;
            try {
               String[] sourceArgs = safeArgs;
               ArrayList jsArgs = new ArrayList(safeArgs.length);
               int i = 0;

               for (int j = safeArgs.length; i < j; i++) {
                  String argument = sourceArgs[i];
                  jsArgs.add(Context.javaToJS(argument, pluginCommand.scope));
               }

               Object completions;
               label65: {
                  ArrayList jsArgCollection = jsArgs;
                  Object[] jsArgArray = jsArgCollection.toArray(new Object[0]);
                  Scriptable scriptable = context.newArray(pluginCommand.scope, jsArgArray);
                  Scriptable scope = pluginCommand.scope;
                  Scriptable thisScope = pluginCommand.scope;
                  Scriptable[] scriptables = new Scriptable[]{scriptable};
                  Object returned = completer.call(context, scope, thisScope, scriptables);
                  if (returned instanceof Wrapper) {
                     completions = ((Wrapper)returned).unwrap();
                     if (completions != null) {
                        break label65;
                     }
                  }

                  completions = returned;
               }

               Scriptable arrayOrNull = completions instanceof Scriptable ? (Scriptable)completions : null;
               List value;
               if (arrayOrNull == null) {
                  value = null;
               } else {
                  Scriptable completionArray = arrayOrNull;
                  Object lengthValue = completionArray.get("length", completionArray);
                  int length = (lengthValue instanceof Number ? (Number)lengthValue : null) != null ? (lengthValue instanceof Number ? (Number)lengthValue : null).intValue() : 0;
                  Iterable iterable = RangesKt.until(0, length);
                  ArrayList completionList = new ArrayList(CollectionsKt.collectionSizeOrDefault(iterable, 10));
                  Iterator iterator = iterable.iterator();

                  while (iterator.hasNext()) {
                     int index = ((IntIterator)iterator).nextInt();
                     completionList.add(Context.toString(completionArray.get(index, completionArray)));
                  }

                  value = completionList;
               }

               result = KotlinInterop.constructResult(value);
            } catch (Throwable throwable) {
               result = KotlinInterop.constructResult(ResultKt.createFailure(throwable));
            }

            Throwable error = KotlinInterop.exceptionOrNullResult(result);
            if (error != null) {
               Throwable failure = error;
               SeraphInitializer.getLogger().error("Tab completion for command '/" + this.name + "' failed execution within plugin context", failure);
            }

            return (List<String>)(KotlinInterop.getOrNull(result));
         });
      }
   }
}
