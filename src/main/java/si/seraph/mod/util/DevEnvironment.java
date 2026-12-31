package si.seraph.mod.util;

import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;

import si.seraph.mod.SeraphInitializer;

public final class DevEnvironment {
   @NotNull
   public static final DevEnvironment INSTANCE = new DevEnvironment();

   private DevEnvironment() {
   }

   public final boolean isDevMode() {
      String devFlag = System.getenv("SERAPH_DEV_ENV");
      if (devFlag != null) {
         Boolean parsedFlag = StringsKt.toBooleanStrictOrNull(devFlag);
         if (parsedFlag != null) {
            return parsedFlag;
         }
      }

      return false;
   }

   public final boolean isDevSocketMode() {
      String socketFlag = System.getenv("SERAPH_DEV_WEBSOCKET");
      if (socketFlag != null) {
         Boolean parsedFlag = StringsKt.toBooleanStrictOrNull(socketFlag);
         if (parsedFlag != null) {
            return parsedFlag;
         }
      }

      return false;
   }

   static {
      SeraphInitializer.getLogger().info("Dev mode: " + System.getenv("SERAPH_DEV_ENV"));
      SeraphInitializer.getLogger().info("Dev socket mode: " + System.getenv("SERAPH_DEV_WEBSOCKET"));
   }
}
