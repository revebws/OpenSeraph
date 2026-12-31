package si.seraph.mod.plugin;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.mozilla.javascript.ErrorReporter;
import org.mozilla.javascript.EvaluatorException;

final class SilentErrorReporter implements ErrorReporter {
   @NotNull
   public static final SilentErrorReporter INSTANCE = new SilentErrorReporter();

   private SilentErrorReporter() {
   }

   @Override
   public void warning(@Nullable String message, @Nullable String sourceName, int line, @Nullable String lineSource, int lineOffset) {
   }

   @Override
   public void error(@Nullable String message, @Nullable String sourceName, int line, @Nullable String lineSource, int lineOffset) {
   }

   @NotNull
   @Override
   public EvaluatorException runtimeError(@Nullable String message, @Nullable String sourceName, int line, @Nullable String lineSource, int lineOffset) {
      return new EvaluatorException(message, sourceName, line, lineSource, lineOffset);
   }
}
