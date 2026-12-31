package si.seraph.mod.config;

import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.CompositeEncoder;
import kotlinx.serialization.internal.PluginExceptionsKt;
import kotlinx.serialization.internal.SerializationConstructorMarker;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Serializable
public final class WebsocketOverlayData {
   @NotNull
   public static final WebsocketOverlayDataCompanion Companion = new WebsocketOverlayDataCompanion(null);
   @NotNull
   private final String customCubelifyApiUrls;
   private final int autoRefreshAttempts;

   public WebsocketOverlayData(@NotNull String customCubelifyApiUrls, int autoRefreshAttempts) {
      this.customCubelifyApiUrls = customCubelifyApiUrls;
      this.autoRefreshAttempts = autoRefreshAttempts;
   }

   public WebsocketOverlayData(String customCubelifyApiUrls, int autoRefreshAttempts, int mask, DefaultConstructorMarker defaultConstructorMarker) {
      this(((mask & 1) != 0) ? "" : customCubelifyApiUrls, ((mask & 2) != 0) ? 3 : autoRefreshAttempts);
   }

   @NotNull
   public final String getCustomCubelifyApiUrls() {
      return this.customCubelifyApiUrls;
   }

   public final int getAutoRefreshAttempts() {
      return this.autoRefreshAttempts;
   }

   @NotNull
   public final String component1() {
      return this.customCubelifyApiUrls;
   }

   public final int component2() {
      return this.autoRefreshAttempts;
   }

   @NotNull
   public final WebsocketOverlayData copy(@NotNull String customCubelifyApiUrls, int autoRefreshAttempts) {
      return new WebsocketOverlayData(customCubelifyApiUrls, autoRefreshAttempts);
   }

   @NotNull
   @Override
   public String toString() {
      return "WebsocketOverlayData(customCubelifyApiUrls=" + this.customCubelifyApiUrls + ", autoRefreshAttempts=" + this.autoRefreshAttempts + ')';
   }

   @Override
   public int hashCode() {
      int hash = this.customCubelifyApiUrls.hashCode();
      return hash * 31 + Integer.hashCode(this.autoRefreshAttempts);
   }

   @Override
   public boolean equals(@Nullable Object other) {
      if (this == other) {
         return true;
      } else if (!(other instanceof WebsocketOverlayData)) {
         return false;
      } else {
         WebsocketOverlayData websocketOverlayData = (WebsocketOverlayData)other;
         return Intrinsics.areEqual(this.customCubelifyApiUrls, websocketOverlayData.customCubelifyApiUrls) && this.autoRefreshAttempts == websocketOverlayData.autoRefreshAttempts;
      }
   }

   @JvmStatic
   public static final void writeSelf(WebsocketOverlayData websocketOverlayData, CompositeEncoder compositeEncoder, SerialDescriptor serialDescriptor) {
      if (compositeEncoder.shouldEncodeElementDefault(serialDescriptor, 0) || !Intrinsics.areEqual(websocketOverlayData.customCubelifyApiUrls, "")) {
         compositeEncoder.encodeStringElement(serialDescriptor, 0, websocketOverlayData.customCubelifyApiUrls);
      }

      if (compositeEncoder.shouldEncodeElementDefault(serialDescriptor, 1) || websocketOverlayData.autoRefreshAttempts != 3) {
         compositeEncoder.encodeIntElement(serialDescriptor, 1, websocketOverlayData.autoRefreshAttempts);
      }
   }

   public WebsocketOverlayData(int mask, String customCubelifyApiUrls, int autoRefreshAttempts, SerializationConstructorMarker serializationConstructorMarker) {
      super();
      if ((0 & mask) != 0) {
         PluginExceptionsKt.throwMissingFieldException(mask, 0, WebsocketOverlayDataSerializer.INSTANCE.getDescriptor());
      }

      if ((mask & 1) == 0) {
         this.customCubelifyApiUrls = "";
      } else {
         this.customCubelifyApiUrls = customCubelifyApiUrls;
      }

      if ((mask & 2) == 0) {
         this.autoRefreshAttempts = 3;
      } else {
         this.autoRefreshAttempts = autoRefreshAttempts;
      }
   }

   public WebsocketOverlayData() {
      this(null, 0, 3, null);
   }
}
