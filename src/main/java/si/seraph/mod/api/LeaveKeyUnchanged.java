package si.seraph.mod.api;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class LeaveKeyUnchanged implements KeySyncAction {
   @NotNull
   public static final LeaveKeyUnchanged INSTANCE = new LeaveKeyUnchanged();
   private static final String TO_STRING_PREFIX = "Leave";

   private LeaveKeyUnchanged() {
   }

   @NotNull
   @Override
   public String toString() {
      return TO_STRING_PREFIX;
   }

   @Override
   public int hashCode() {
      return 929876116;
   }

   @Override
   public boolean equals(@Nullable Object other) {
      return this == other || other instanceof LeaveKeyUnchanged;
   }
}
