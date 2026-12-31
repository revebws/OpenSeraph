package si.seraph.mod.feature;

import org.jetbrains.annotations.NotNull;

public final class UnsetMarker {
   @NotNull
   public static final UnsetMarker INSTANCE = new UnsetMarker();

   private UnsetMarker() {
   }
}
