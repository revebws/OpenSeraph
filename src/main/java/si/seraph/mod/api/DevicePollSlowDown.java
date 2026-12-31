package si.seraph.mod.api;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class DevicePollSlowDown implements DevicePollResult {
   @NotNull
   public static final DevicePollSlowDown INSTANCE = new DevicePollSlowDown();
   private static final String TO_STRING_PREFIX = "SlowDown";

   private DevicePollSlowDown() {
   }

   @NotNull
   @Override
   public String toString() {
      return TO_STRING_PREFIX;
   }

   @Override
   public int hashCode() {
      return -1625364879;
   }

   @Override
   public boolean equals(@Nullable Object other) {
      return this == other || other instanceof DevicePollSlowDown;
   }
}
