package si.seraph.mod.plugin;

import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;

import org.jetbrains.annotations.NotNull;

import si.seraph.mod.overlay.EmptyCell;
import si.seraph.mod.overlay.OverlayCell;
import si.seraph.mod.overlay.OverlayColumn;
import si.seraph.mod.overlay.PlayerData;
import si.seraph.mod.overlay.TextCell;
import si.seraph.mod.overlay.hud.OverlayGameMode;

final class PluginOverlayColumn implements OverlayColumn {
   @NotNull
   private final String label;
   @NotNull
   private final ConcurrentHashMap<UUID, String> valuesByPlayer;

   public PluginOverlayColumn(@NotNull String label) {
      this.label = label;
      this.valuesByPlayer = new ConcurrentHashMap<>();
   }

   @NotNull
   @Override
   public String getLabel() {
      return this.label;
   }

   @NotNull
   public final ConcurrentHashMap<UUID, String> getValuesByPlayer() {
      return this.valuesByPlayer;
   }

   @NotNull
   @Override
   public OverlayCell createCell(@NotNull PlayerData data, @NotNull OverlayGameMode mode) {
      UUID playerUuid = data.getResolvedUuid();
      if (playerUuid == null) {
         return new EmptyCell(0, 1, null);
      } else {
         UUID uUID = playerUuid;
         String storedText = this.valuesByPlayer.get(uUID);
         if (storedText == null) {
            return new EmptyCell(0, 1, null);
         } else {
            String cellText = storedText;
            return new TextCell(cellText, 0, 2, null);
         }
      }
   }
}
