package si.seraph.mod.event.error;

import kotlin.jvm.internal.Intrinsics;
import lombok.SneakyThrows;
import org.jetbrains.annotations.NotNull;

import si.seraph.mod.event.Event;

public final class LoggingExceptionHandler implements EventExceptionHandler {
   @NotNull
   public static final LoggingExceptionHandler INSTANCE = new LoggingExceptionHandler();
   private static Intrinsics[] intrinsicss;

   private LoggingExceptionHandler() {
   }

   @Override
   @SneakyThrows
   public void handle(@NotNull Exception exception, @NotNull Event event) {
      throw exception;
   }

   public static void setIntrinsicss(Intrinsics[] intrinsicss) {
      LoggingExceptionHandler.intrinsicss = intrinsicss;
   }

   public static Intrinsics[] getIntrinsicss() {
      return intrinsicss;
   }
}
