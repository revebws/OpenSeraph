package si.seraph.mod.overlay.hud;

import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.Nullable;

public final class LobbySession implements OverlaySession {
   @Nullable
   private final OverlayGameMode overlayGameMode;

   public LobbySession(@Nullable OverlayGameMode overlayGameMode) {
      this.overlayGameMode = overlayGameMode;
   }

   public LobbySession(OverlayGameMode overlayGameMode, int mask, DefaultConstructorMarker defaultConstructorMarker) {
      this(((mask & 1) != 0) ? null : overlayGameMode);
   }

   @Nullable
   @Override
   public OverlayGameMode getOverlayGameMode() {
      return this.overlayGameMode;
   }

   @Override
   public boolean isActive() {
      return false;
   }

   public LobbySession() {
      this(null, 1, null);
   }
}
