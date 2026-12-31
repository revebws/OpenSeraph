package si.seraph.mod.plugin;

import java.util.Locale;

import org.jetbrains.annotations.NotNull;
import org.lwjgl.input.Keyboard;

public final class PluginKeyboardApi {
   public final boolean isKeyDown(@NotNull String keyName) {
      int keyIndex = Keyboard.getKeyIndex(keyName.toUpperCase(Locale.ROOT));
      return keyIndex != 0 && Keyboard.isKeyDown(keyIndex);
   }
}
