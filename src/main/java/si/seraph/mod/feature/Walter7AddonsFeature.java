package si.seraph.mod.feature;

import kotlin.collections.CollectionsKt;
import org.jetbrains.annotations.NotNull;

import si.seraph.mod.Seraph;

public final class Walter7AddonsFeature {
   @NotNull
   private final BetterTabFeature betterTabFeature = new BetterTabFeature();

   public Walter7AddonsFeature() {
      Object[] listeners = new Object[9];
      listeners[0] = new JumpBoostWarningFeature();
      listeners[1] = new MiningFatigueFeature();
      listeners[2] = new ArrowWarningFeature();
      listeners[3] = new ParticleRemovalFeature();
      listeners[4] = new BowDropProtectionFeature();
      Object unused = null;
      listeners[5] = new BowHealthFeature();
      listeners[6] = this.betterTabFeature;
      listeners[7] = new MuteOwnStepsFeature();
      listeners[8] = new NickGeneratorFeature();

      for (Object listener : CollectionsKt.listOf(listeners)) {
         Seraph.INSTANCE.getEventBus().register(listener);
      }
   }

   @NotNull
   public final BetterTabFeature getBetterTabFeature() {
      return this.betterTabFeature;
   }
}
