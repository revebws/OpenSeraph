package si.seraph.mod.plugin;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@PluginNamedType(
   name = "key",
   type = KeyEventData.class
)
public final class KeyEventData {
   @NotNull
   private final String keyName;
   private final int keyCode;

   public KeyEventData(@NotNull String keyName, int keyCode) {
      this.keyName = keyName;
      this.keyCode = keyCode;
   }

   @NotNull
   public final String getKeyName() {
      return this.keyName;
   }

   public final int getKeyCode() {
      return this.keyCode;
   }

   @NotNull
   public final String component1() {
      return this.keyName;
   }

   public final int component2() {
      return this.keyCode;
   }

   @NotNull
   public final KeyEventData copy(@NotNull String keyName, int keyCode) {
      return new KeyEventData(keyName, keyCode);
   }

   @NotNull
   @Override
   public String toString() {
      return "KeyEventData(keyName=" + this.keyName + ", keyCode=" + this.keyCode + ')';
   }

   @Override
   public int hashCode() {
      int hash = this.keyName.hashCode();
      return hash * 31 + Integer.hashCode(this.keyCode);
   }

   @Override
   public boolean equals(@Nullable Object other) {
      if (this == other) {
         return true;
      } else if (!(other instanceof KeyEventData)) {
         return false;
      } else {
         KeyEventData keyEventData = (KeyEventData)other;
         return Intrinsics.areEqual(this.keyName, keyEventData.keyName) && this.keyCode == keyEventData.keyCode;
      }
   }
}
