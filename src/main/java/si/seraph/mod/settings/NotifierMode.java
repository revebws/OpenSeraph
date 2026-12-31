package si.seraph.mod.settings;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class NotifierMode {
   private final boolean sound;
   private final boolean title;
   private final boolean message;

   public NotifierMode(boolean sound, boolean title, boolean message) {
      this.sound = sound;
      this.title = title;
      this.message = message;
   }

   public final boolean isSound() {
      return this.sound;
   }

   public final boolean isTitle() {
      return this.title;
   }

   public final boolean isMessage() {
      return this.message;
   }

   public final boolean component1() {
      return this.sound;
   }

   public final boolean component2() {
      return this.title;
   }

   public final boolean component3() {
      return this.message;
   }

   @NotNull
   public final NotifierMode copy(boolean sound, boolean title, boolean message) {
      return new NotifierMode(sound, title, message);
   }

   @NotNull
   @Override
   public String toString() {
      return "NotifierMode(sound=" + this.sound + ", title=" + this.title + ", message=" + this.message + ')';
   }

   @Override
   public int hashCode() {
      int hash = Boolean.hashCode(this.sound);
      hash = hash * 31 + Boolean.hashCode(this.title);
      return hash * 31 + Boolean.hashCode(this.message);
   }

   @Override
   public boolean equals(@Nullable Object other) {
      if (this == other) {
         return true;
      } else if (!(other instanceof NotifierMode)) {
         return false;
      } else {
         NotifierMode notifierMode = (NotifierMode)other;
         if (this.sound != notifierMode.sound) {
            return false;
         } else {
            return this.title == notifierMode.title && this.message == notifierMode.message;
         }
      }
   }
}
