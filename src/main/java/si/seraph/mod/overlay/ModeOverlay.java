package si.seraph.mod.overlay;

import java.util.List;

import kotlin.collections.CollectionsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import si.seraph.mod.api.HypixelData;
import si.seraph.mod.overlay.hud.OverlayGameMode;

public interface ModeOverlay {
   @NotNull
   List<OverlayColumn> getColumns();

   @NotNull
   default List<OverlayCell> getHeaderCells() {
      return CollectionsKt.emptyList();
   }

   @NotNull
   default List<OverlayCell> getFooterCells() {
      return CollectionsKt.emptyList();
   }

   @NotNull
   default List<OverlayCell> getCompactHeaderCells() {
      return this.getHeaderCells();
   }

   @NotNull
   default List<OverlayCell> getCompactFooterCells() {
      return this.getFooterCells();
   }

   @Nullable
   default String formatNamePrefix(@NotNull HypixelData hypixel) {
      return null;
   }

   @Nullable
   default OverlayCell createCompactStatCell(@NotNull PlayerData player) {
      return null;
   }

   @Nullable
   default OverlayCell createHealthCell(@NotNull PlayerData data, @NotNull OverlayGameMode mode) {
      return OverlayColumns.INSTANCE.getHealthColumn().createCell(data, mode);
   }

}
