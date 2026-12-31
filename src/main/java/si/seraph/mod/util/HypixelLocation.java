package si.seraph.mod.util;

import kotlin.jvm.internal.Intrinsics;
import net.hypixel.data.type.ServerType;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class HypixelLocation {
   @Nullable
   private final ServerType serverType;
   @Nullable
   private final String lobbyName;
   @Nullable
   private final String mode;

   public HypixelLocation(@Nullable ServerType serverType, @Nullable String lobbyName, @Nullable String mode) {
      this.serverType = serverType;
      this.lobbyName = lobbyName;
      this.mode = mode;
   }

   @Nullable
   public final ServerType getServerType() {
      return this.serverType;
   }

   @Nullable
   public final String getLobbyName() {
      return this.lobbyName;
   }

   @Nullable
   public final String getMode() {
      return this.mode;
   }

   @Nullable
   public final ServerType component1() {
      return this.serverType;
   }

   @Nullable
   public final String component2() {
      return this.lobbyName;
   }

   @Nullable
   public final String component3() {
      return this.mode;
   }

   @NotNull
   public final HypixelLocation copy(@Nullable ServerType serverType, @Nullable String lobbyName, @Nullable String mode) {
      return new HypixelLocation(serverType, lobbyName, mode);
   }

   @NotNull
   @Override
   public String toString() {
      return "HypixelLocation(serverType=" + this.serverType + ", lobbyName=" + this.lobbyName + ", mode=" + this.mode + ')';
   }

   @Override
   public int hashCode() {
      int hash = this.serverType == null ? 0 : this.serverType.hashCode();
      hash = hash * 31 + (this.lobbyName == null ? 0 : this.lobbyName.hashCode());
      return hash * 31 + (this.mode == null ? 0 : this.mode.hashCode());
   }

   @Override
   public boolean equals(@Nullable Object other) {
      if (this == other) {
         return true;
      } else if (!(other instanceof HypixelLocation)) {
         return false;
      } else {
         HypixelLocation hypixelLocation = (HypixelLocation)other;
         if (!Intrinsics.areEqual(this.serverType, hypixelLocation.serverType)) {
            return false;
         } else {
            return Intrinsics.areEqual(this.lobbyName, hypixelLocation.lobbyName) && Intrinsics.areEqual(this.mode, hypixelLocation.mode);
         }
      }
   }
}
