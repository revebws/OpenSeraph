package si.seraph.mod.overlay;

import org.jetbrains.annotations.NotNull;

import si.seraph.mod.overlay.hud.OverlayGameMode;

public interface OverlayColumn {
   @NotNull
   String getLabel();

   @NotNull
   OverlayCell createCell(@NotNull PlayerData player, @NotNull OverlayGameMode mode);
}
