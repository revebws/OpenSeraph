package si.seraph.mod.settings;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class AutotextEntry {
   @NotNull
   private final String alias;
   @NotNull
   private final String text;
   private final int keybind;

   public AutotextEntry(@NotNull String alias, @NotNull String text, int keybind) {
      this.alias = alias;
      this.text = text;
      this.keybind = keybind;
   }

   @NotNull
   public final String getAlias() {
      return this.alias;
   }

   @NotNull
   public final String getText() {
      return this.text;
   }

   public final int getKeybind() {
      return this.keybind;
   }

   @NotNull
   public final String component1() {
      return this.alias;
   }

   @NotNull
   public final String component2() {
      return this.text;
   }

   public final int component3() {
      return this.keybind;
   }

   @NotNull
   public final AutotextEntry copy(@NotNull String alias, @NotNull String text, int keybind) {
      return new AutotextEntry(alias, text, keybind);
   }

   @NotNull
   @Override
   public String toString() {
      return "AutotextEntry(alias=" + this.alias + ", text=" + this.text + ", keybind=" + this.keybind + ')';
   }

   @Override
   public int hashCode() {
      int hash = this.alias.hashCode();
      hash = hash * 31 + this.text.hashCode();
      return hash * 31 + Integer.hashCode(this.keybind);
   }

   @Override
   public boolean equals(@Nullable Object other) {
      if (this == other) {
         return true;
      } else if (!(other instanceof AutotextEntry)) {
         return false;
      } else {
         AutotextEntry autotextEntry = (AutotextEntry)other;
         if (!Intrinsics.areEqual(this.alias, autotextEntry.alias)) {
            return false;
         } else {
            return Intrinsics.areEqual(this.text, autotextEntry.text) && this.keybind == autotextEntry.keybind;
         }
      }
   }
}
