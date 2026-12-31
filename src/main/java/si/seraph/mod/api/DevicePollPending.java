package si.seraph.mod.api;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class DevicePollPending implements DevicePollResult {
   @NotNull
   public static final DevicePollPending INSTANCE = new DevicePollPending();
   private static final String TO_STRING_PREFIX = "Pending";

   private DevicePollPending() {
   }

   @NotNull
   @Override
   public String toString() {
      return TO_STRING_PREFIX;
   }

   @Override
   public int hashCode() {
      return -1115684951;
   }

   @Override
   public boolean equals(@Nullable Object other) {
      return this == other || other instanceof DevicePollPending;
   }
}
