package si.seraph.mod.overlay;

import kotlin.jvm.internal.Intrinsics;
import net.minecraft.client.network.NetworkPlayerInfo;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import si.seraph.mod.overlay.hud.OverlaySession;

public final class InGamePlayerData {
   @NotNull
   private final NetworkPlayerInfo info;
   @NotNull
   private final OverlaySession session;
   @Nullable
   private final GameModeData mode;

   public InGamePlayerData(@NotNull NetworkPlayerInfo info, @NotNull OverlaySession session, @Nullable GameModeData mode) {
      this.info = info;
      this.session = session;
      this.mode = mode;
   }

   @NotNull
   public final NetworkPlayerInfo getInfo() {
      return this.info;
   }

   @NotNull
   public final OverlaySession getSession() {
      return this.session;
   }

   @Nullable
   public final GameModeData getMode() {
      return this.mode;
   }

   @NotNull
   public final NetworkPlayerInfo component1() {
      return this.info;
   }

   @NotNull
   public final OverlaySession component2() {
      return this.session;
   }

   @Nullable
   public final GameModeData component3() {
      return this.mode;
   }

   @NotNull
   public final InGamePlayerData copy(@NotNull NetworkPlayerInfo info, @NotNull OverlaySession session, @Nullable GameModeData gameModeData) {
      return new InGamePlayerData(info, session, gameModeData);
   }

   @NotNull
   @Override
   public String toString() {
      return "InGamePlayerData(info=" + this.info + ", session=" + this.session + ", mode=" + this.mode + ')';
   }

   @Override
   public int hashCode() {
      int hash = this.info.hashCode();
      hash = hash * 31 + this.session.hashCode();
      return hash * 31 + (this.mode == null ? 0 : this.mode.hashCode());
   }

   @Override
   public boolean equals(@Nullable Object other) {
      if (this == other) {
         return true;
      } else if (!(other instanceof InGamePlayerData)) {
         return false;
      } else {
         InGamePlayerData inGamePlayerData = (InGamePlayerData)other;
         if (!Intrinsics.areEqual(this.info, inGamePlayerData.info)) {
            return false;
         } else {
            return Intrinsics.areEqual(this.session, inGamePlayerData.session) && Intrinsics.areEqual(this.mode, inGamePlayerData.mode);
         }
      }
   }
}
