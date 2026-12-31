package si.seraph.mod.settings;

import org.jetbrains.annotations.NotNull;

public interface ColorSettings {
   @NotNull
   ColorConfig getPingColors();

   @NotNull
   ColorConfig getHealthColors();

   @NotNull
   ColorConfig getNwLevelColors();
}
