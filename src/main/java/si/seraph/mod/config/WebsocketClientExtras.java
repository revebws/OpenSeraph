package si.seraph.mod.config;

import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.CompositeEncoder;
import kotlinx.serialization.internal.PluginExceptionsKt;
import kotlinx.serialization.internal.SerializationConstructorMarker;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Serializable
public final class WebsocketClientExtras {
   @NotNull
   public static final WebsocketClientExtrasCompanion Companion = new WebsocketClientExtrasCompanion(null);
   private final boolean mergerEnabled;
   private final boolean patpatModToggle;
   private final boolean replacePingData;
   private final boolean legacyNetworkCompatibility;
   private final boolean duelsPerformance;
   private final boolean muteLobbyPortalSounds;
   private final boolean showCapeOnNickSkin;
   private final boolean showNicknameNextToRealUser;

   public WebsocketClientExtras(
      boolean mergerEnabled,
      boolean patpatModToggle,
      boolean replacePingData,
      boolean legacyNetworkCompatibility,
      boolean duelsPerformance,
      boolean muteLobbyPortalSounds,
      boolean showCapeOnNickSkin,
      boolean showNicknameNextToRealUser
   ) {
      this.mergerEnabled = mergerEnabled;
      this.patpatModToggle = patpatModToggle;
      this.replacePingData = replacePingData;
      this.legacyNetworkCompatibility = legacyNetworkCompatibility;
      this.duelsPerformance = duelsPerformance;
      this.muteLobbyPortalSounds = muteLobbyPortalSounds;
      this.showCapeOnNickSkin = showCapeOnNickSkin;
      this.showNicknameNextToRealUser = showNicknameNextToRealUser;
   }

   public WebsocketClientExtras(
      boolean mergerEnabled,
      boolean patpatModToggle,
      boolean replacePingData,
      boolean legacyNetworkCompatibility,
      boolean duelsPerformance,
      boolean muteLobbyPortalSounds,
      boolean showCapeOnNickSkin,
      boolean showNicknameNextToRealUser,
      int mask,
      DefaultConstructorMarker defaultConstructorMarker
   ) {
      this(
         (mask & 1) != 0 || mergerEnabled,
         (mask & 2) == 0 && patpatModToggle,
         (mask & 4) != 0 || replacePingData,
         (mask & 8) == 0 && legacyNetworkCompatibility,
         (mask & 16) == 0 && duelsPerformance,
         (mask & 32) != 0 || muteLobbyPortalSounds,
         (mask & 64) == 0 && showCapeOnNickSkin,
         ((mask & 128) != 0 || showNicknameNextToRealUser)
      );
   }

   public final boolean isMergerEnabled() {
      return this.mergerEnabled;
   }

   public final boolean isPatpatModToggle() {
      return this.patpatModToggle;
   }

   public final boolean isReplacePingData() {
      return this.replacePingData;
   }

   public final boolean isLegacyNetworkCompatibility() {
      return this.legacyNetworkCompatibility;
   }

   public final boolean isDuelsPerformance() {
      return this.duelsPerformance;
   }

   public final boolean isMuteLobbyPortalSounds() {
      return this.muteLobbyPortalSounds;
   }

   public final boolean isShowCapeOnNickSkin() {
      return this.showCapeOnNickSkin;
   }

   public final boolean isShowNicknameNextToRealUser() {
      return this.showNicknameNextToRealUser;
   }

   public final boolean component1() {
      return this.mergerEnabled;
   }

   public final boolean component2() {
      return this.patpatModToggle;
   }

   public final boolean component3() {
      return this.replacePingData;
   }

   public final boolean component4() {
      return this.legacyNetworkCompatibility;
   }

   public final boolean component5() {
      return this.duelsPerformance;
   }

   public final boolean component6() {
      return this.muteLobbyPortalSounds;
   }

   public final boolean component7() {
      return this.showCapeOnNickSkin;
   }

   public final boolean component8() {
      return this.showNicknameNextToRealUser;
   }

   @NotNull
   public final WebsocketClientExtras copy(
      boolean mergerEnabled, boolean patpatModToggle, boolean replacePingData, boolean legacyNetworkCompatibility, boolean duelsPerformance, boolean muteLobbyPortalSounds, boolean showCapeOnNickSkin, boolean showNicknameNextToRealUser
   ) {
      return new WebsocketClientExtras(mergerEnabled, patpatModToggle, replacePingData, legacyNetworkCompatibility, duelsPerformance, muteLobbyPortalSounds, showCapeOnNickSkin, showNicknameNextToRealUser);
   }

   @NotNull
   @Override
   public String toString() {
      return "WebsocketClientExtras(mergerEnabled="
         + this.mergerEnabled
         + ", patpatModToggle="
         + this.patpatModToggle
         + ", replacePingData="
         + this.replacePingData
         + ", legacyNetworkCompatibility="
         + this.legacyNetworkCompatibility
         + ", duelsPerformance="
         + this.duelsPerformance
         + ", muteLobbyPortalSounds="
         + this.muteLobbyPortalSounds
         + ", showCapeOnNickSkin="
         + this.showCapeOnNickSkin
         + ", showNicknameNextToRealUser="
         + this.showNicknameNextToRealUser
         + ')';
   }

   @Override
   public int hashCode() {
      int hash = Boolean.hashCode(this.mergerEnabled);
      hash = hash * 31 + Boolean.hashCode(this.patpatModToggle);
      hash = hash * 31 + Boolean.hashCode(this.replacePingData);
      hash = hash * 31 + Boolean.hashCode(this.legacyNetworkCompatibility);
      hash = hash * 31 + Boolean.hashCode(this.duelsPerformance);
      hash = hash * 31 + Boolean.hashCode(this.muteLobbyPortalSounds);
      hash = hash * 31 + Boolean.hashCode(this.showCapeOnNickSkin);
      return hash * 31 + Boolean.hashCode(this.showNicknameNextToRealUser);
   }

   @Override
   public boolean equals(@Nullable Object other) {
      if (this == other) {
         return true;
      } else if (!(other instanceof WebsocketClientExtras)) {
         return false;
      } else {
         WebsocketClientExtras websocketClientExtras = (WebsocketClientExtras)other;
         if (this.mergerEnabled != websocketClientExtras.mergerEnabled) {
            return false;
         } else if (this.patpatModToggle != websocketClientExtras.patpatModToggle) {
            return false;
         } else if (this.replacePingData != websocketClientExtras.replacePingData) {
            return false;
         } else if (this.legacyNetworkCompatibility != websocketClientExtras.legacyNetworkCompatibility) {
            return false;
         } else if (this.duelsPerformance != websocketClientExtras.duelsPerformance) {
            return false;
         } else if (this.muteLobbyPortalSounds != websocketClientExtras.muteLobbyPortalSounds) {
            return false;
         } else {
            return this.showCapeOnNickSkin == websocketClientExtras.showCapeOnNickSkin && this.showNicknameNextToRealUser == websocketClientExtras.showNicknameNextToRealUser;
         }
      }
   }

   @JvmStatic
   public static final void writeSelf(WebsocketClientExtras websocketClientExtras, CompositeEncoder compositeEncoder, SerialDescriptor serialDescriptor) {
      if (compositeEncoder.shouldEncodeElementDefault(serialDescriptor, 0) || !websocketClientExtras.mergerEnabled) {
         compositeEncoder.encodeBooleanElement(serialDescriptor, 0, websocketClientExtras.mergerEnabled);
      }

      if (compositeEncoder.shouldEncodeElementDefault(serialDescriptor, 1) || websocketClientExtras.patpatModToggle) {
         compositeEncoder.encodeBooleanElement(serialDescriptor, 1, websocketClientExtras.patpatModToggle);
      }

      if (compositeEncoder.shouldEncodeElementDefault(serialDescriptor, 2) || !websocketClientExtras.replacePingData) {
         compositeEncoder.encodeBooleanElement(serialDescriptor, 2, websocketClientExtras.replacePingData);
      }

      if (compositeEncoder.shouldEncodeElementDefault(serialDescriptor, 3) || websocketClientExtras.legacyNetworkCompatibility) {
         compositeEncoder.encodeBooleanElement(serialDescriptor, 3, websocketClientExtras.legacyNetworkCompatibility);
      }

      if (compositeEncoder.shouldEncodeElementDefault(serialDescriptor, 4) || websocketClientExtras.duelsPerformance) {
         compositeEncoder.encodeBooleanElement(serialDescriptor, 4, websocketClientExtras.duelsPerformance);
      }

      if (compositeEncoder.shouldEncodeElementDefault(serialDescriptor, 5) || !websocketClientExtras.muteLobbyPortalSounds) {
         compositeEncoder.encodeBooleanElement(serialDescriptor, 5, websocketClientExtras.muteLobbyPortalSounds);
      }

      if (compositeEncoder.shouldEncodeElementDefault(serialDescriptor, 6) || websocketClientExtras.showCapeOnNickSkin) {
         compositeEncoder.encodeBooleanElement(serialDescriptor, 6, websocketClientExtras.showCapeOnNickSkin);
      }

      if (compositeEncoder.shouldEncodeElementDefault(serialDescriptor, 7) || !websocketClientExtras.showNicknameNextToRealUser) {
         compositeEncoder.encodeBooleanElement(serialDescriptor, 7, websocketClientExtras.showNicknameNextToRealUser);
      }
   }

   public WebsocketClientExtras(
      int mask,
      boolean mergerEnabled,
      boolean patpatModToggle,
      boolean replacePingData,
      boolean legacyNetworkCompatibility,
      boolean duelsPerformance,
      boolean muteLobbyPortalSounds,
      boolean showCapeOnNickSkin,
      boolean showNicknameNextToRealUser,
      SerializationConstructorMarker serializationConstructorMarker
   ) {
      super();
      if ((0 & mask) != 0) {
         PluginExceptionsKt.throwMissingFieldException(mask, 0, WebsocketClientExtrasSerializer.INSTANCE.getDescriptor());
      }

      if ((mask & 1) == 0) {
         this.mergerEnabled = true;
      } else {
         this.mergerEnabled = mergerEnabled;
      }

      if ((mask & 2) == 0) {
         this.patpatModToggle = false;
      } else {
         this.patpatModToggle = patpatModToggle;
      }

      if ((mask & 4) == 0) {
         this.replacePingData = true;
      } else {
         this.replacePingData = replacePingData;
      }

      if ((mask & 8) == 0) {
         this.legacyNetworkCompatibility = false;
      } else {
         this.legacyNetworkCompatibility = legacyNetworkCompatibility;
      }

      if ((mask & 16) == 0) {
         this.duelsPerformance = false;
      } else {
         this.duelsPerformance = duelsPerformance;
      }

      if ((mask & 32) == 0) {
         this.muteLobbyPortalSounds = true;
      } else {
         this.muteLobbyPortalSounds = muteLobbyPortalSounds;
      }

      if ((mask & 64) == 0) {
         this.showCapeOnNickSkin = false;
      } else {
         this.showCapeOnNickSkin = showCapeOnNickSkin;
      }

      if ((mask & 128) == 0) {
         this.showNicknameNextToRealUser = true;
      } else {
         this.showNicknameNextToRealUser = showNicknameNextToRealUser;
      }
   }

   public WebsocketClientExtras() {
      this(false, false, false, false, false, false, false, false, 255, null);
   }
}
