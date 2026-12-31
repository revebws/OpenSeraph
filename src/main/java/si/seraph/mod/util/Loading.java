package si.seraph.mod.util;

import org.jetbrains.annotations.NotNull;

public final class Loading implements AsyncState {
   @NotNull
   public static final Loading INSTANCE = new Loading();

   private Loading() {
   }
}
