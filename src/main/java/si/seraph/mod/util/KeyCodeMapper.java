package si.seraph.mod.util;

import java.util.HashMap;
import java.util.Map;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class KeyCodeMapper {
   @NotNull
   public static final KeyCodeMapper INSTANCE = new KeyCodeMapper();
   @NotNull
   private static final Map<String, Integer> keyCodes = new HashMap<>();

   private KeyCodeMapper() {
   }

   public final int toKeyCode(@Nullable String keyName) {
      return keyCodes.getOrDefault(keyName, 0).intValue();
   }

   static {
      for (char letter = 'A'; Intrinsics.compare(letter, 90) <= 0; letter++) {
         keyCodes.put("Key" + letter, Integer.valueOf(letter));
      }

      for (int i = 0; i < 10; i++) {
         keyCodes.put("Digit" + i, 48 + i);
      }

      keyCodes.put("Enter", 10);
      keyCodes.put("Backspace", 8);
      keyCodes.put("Tab", 9);
      keyCodes.put("Escape", 27);
      keyCodes.put("Space", 32);
      keyCodes.put("ArrowLeft", 37);
      keyCodes.put("ArrowUp", 38);
      keyCodes.put("ArrowRight", 39);
      keyCodes.put("ArrowDown", 40);
      keyCodes.put("ShiftLeft", 16);
      keyCodes.put("ControlLeft", 17);
      keyCodes.put("AltLeft", 18);
   }
}
