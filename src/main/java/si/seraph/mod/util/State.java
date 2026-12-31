package si.seraph.mod.util;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class State {
   private final int diamondCount;
   private final int emeraldCount;
   private final int diamondTimer;
   private final int emeraldTimer;

   public State(int diamondCount, int emeraldCount, int diamondTimer, int emeraldTimer) {
      this.diamondCount = diamondCount;
      this.emeraldCount = emeraldCount;
      this.diamondTimer = diamondTimer;
      this.emeraldTimer = emeraldTimer;
   }

   public final int getDiamondCount() {
      return this.diamondCount;
   }

   public final int getEmeraldCount() {
      return this.emeraldCount;
   }

   public final int getDiamondTimer() {
      return this.diamondTimer;
   }

   public final int getEmeraldTimer() {
      return this.emeraldTimer;
   }

   public final int component1() {
      return this.diamondCount;
   }

   public final int component2() {
      return this.emeraldCount;
   }

   public final int component3() {
      return this.diamondTimer;
   }

   public final int component4() {
      return this.emeraldTimer;
   }

   @NotNull
   public final State copy(int diamondCount, int emeraldCount, int diamondTimer, int emeraldTimer) {
      return new State(diamondCount, emeraldCount, diamondTimer, emeraldTimer);
   }

   public static State copyDefault(State state, int diamondCount, int emeraldCount, int diamondTimer, int emeraldTimer, int mask, Object unused) {
      if ((mask & 1) != 0) {
         diamondCount = state.diamondCount;
      }

      if ((mask & 2) != 0) {
         emeraldCount = state.emeraldCount;
      }

      if ((mask & 4) != 0) {
         diamondTimer = state.diamondTimer;
      }

      if ((mask & 8) != 0) {
         emeraldTimer = state.emeraldTimer;
      }

      return state.copy(diamondCount, emeraldCount, diamondTimer, emeraldTimer);
   }

   @NotNull
   @Override
   public String toString() {
      return "State(diamondCount="
         + this.diamondCount
         + ", emeraldCount="
         + this.emeraldCount
         + ", diamondTimer="
         + this.diamondTimer
         + ", emeraldTimer="
         + this.emeraldTimer
         + ')';
   }

   @Override
   public int hashCode() {
      int hash = Integer.hashCode(this.diamondCount);
      hash = hash * 31 + Integer.hashCode(this.emeraldCount);
      hash = hash * 31 + Integer.hashCode(this.diamondTimer);
      return hash * 31 + Integer.hashCode(this.emeraldTimer);
   }

   @Override
   public boolean equals(@Nullable Object other) {
      if (this == other) {
         return true;
      } else if (!(other instanceof State)) {
         return false;
      } else {
         State state = (State)other;
         if (this.diamondCount != state.diamondCount) {
            return false;
         } else if (this.emeraldCount != state.emeraldCount) {
            return false;
         } else {
            return this.diamondTimer == state.diamondTimer && this.emeraldTimer == state.emeraldTimer;
         }
      }
   }
}
