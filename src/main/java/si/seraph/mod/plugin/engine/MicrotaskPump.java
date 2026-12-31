package si.seraph.mod.plugin.engine;

import kotlin.ResultKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.mozilla.javascript.Context;
import org.mozilla.javascript.Script;
import org.mozilla.javascript.Scriptable;

import si.seraph.mod.SeraphInitializer;
import si.seraph.mod.util.KotlinInterop;

public final class MicrotaskPump {
   @NotNull
   public static final MicrotaskPump INSTANCE = new MicrotaskPump();
   @Nullable
   private static volatile Script script;

   private MicrotaskPump() {
   }

   public final void pump(@NotNull Context cx, @NotNull Scriptable scope) {
      Script pumpScript = script;
      if (script == null) {
         Object result;
         try {
            result = KotlinInterop.constructResult(cx.compileString(";", "microtask-pump", 1, null));
         } catch (Throwable throwable) {
            result = KotlinInterop.constructResult(ResultKt.createFailure(throwable));
         }

         Throwable compileError = KotlinInterop.exceptionOrNullResult(result);
         if (compileError != null) {
            SeraphInitializer.getLogger().error("Could not prepare the plugin microtask pump", compileError);
         }

         Script compiledScript = (Script)(KotlinInterop.getOrNull(result));
         if (compiledScript != null) {
            script = compiledScript;
            pumpScript = compiledScript;
         } else {
            pumpScript = null;
         }

         if (pumpScript == null) {
            return;
         }
      }

      Script scriptx = pumpScript;

      Object execution;
      try {
         execution = KotlinInterop.constructResult(scriptx.exec(cx, scope));
      } catch (Throwable throwable) {
         execution = KotlinInterop.constructResult(ResultKt.createFailure(throwable));
      }

      Throwable executionError = KotlinInterop.exceptionOrNullResult(execution);
      if (executionError != null) {
         SeraphInitializer.getLogger().error("A queued plugin promise callback failed", executionError);
      }
   }
}
