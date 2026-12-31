package si.seraph.mod.feature;

import si.seraph.mod.Seraph;
import si.seraph.mod.settings.SettingsView;
import si.seraph.mod.util.GameModeInfo;

public final class SettingsAccess {
   private static final SettingsView getSettingsView() {
      return Seraph.INSTANCE.getSettingsView();
   }

   private static final GameModeInfo getGameModeInfo() {
      return Seraph.INSTANCE.getGameModeInfo();
   }

   public static final SettingsView settings() {
      return getSettingsView();
   }

   public static final GameModeInfo gameModeInfo() {
      return getGameModeInfo();
   }
}
