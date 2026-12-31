package si.seraph.mod.overlay.hud;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import si.seraph.mod.Seraph;
import si.seraph.mod.overlay.ModeOverlay;
import si.seraph.mod.overlay.PlayerData;

public interface OverlaySession {
   default void collectPlayers(@NotNull PlayerCollector playerCollector) {
   }

   default boolean shouldDisplay(@NotNull PlayerData player) {
      return true;
   }

   default boolean isActive() {
      return true;
   }

   @NotNull
   default ModeOverlay decorateOverlay(@NotNull ModeOverlay overlay) {
      return overlay;
   }

   default boolean isReplaced() {
      return Seraph.INSTANCE.getOverlayManager().getSession() != this;
   }

   @Nullable
   default OverlayGameMode getOverlayGameMode() {
      return null;
   }

}
