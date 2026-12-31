package si.seraph.mod.rule;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import si.seraph.mod.overlay.PlayerData;

public final class EvaluationContext {
   @NotNull
   private final PlayerData player;

   public EvaluationContext(@NotNull PlayerData player) {
      this.player = player;
   }

   @NotNull
   public final PlayerData getPlayer() {
      return this.player;
   }

   @NotNull
   public final PlayerData component1() {
      return this.player;
   }

   @NotNull
   public final EvaluationContext copy(@NotNull PlayerData player) {
      return new EvaluationContext(player);
   }

   @NotNull
   @Override
   public String toString() {
      return "EvaluationContext(player=" + this.player + ')';
   }

   @Override
   public int hashCode() {
      return this.player.hashCode();
   }

   @Override
   public boolean equals(@Nullable Object other) {
      if (this == other) {
         return true;
      } else if (!(other instanceof EvaluationContext)) {
         return false;
      } else {
         EvaluationContext evaluationContext = (EvaluationContext)other;
         return Intrinsics.areEqual(this.player, evaluationContext.player);
      }
   }
}
