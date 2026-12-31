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
public final class WebsocketOverlayPlacement {
   @NotNull
   public static final WebsocketOverlayPlacementCompanion Companion = new WebsocketOverlayPlacementCompanion(null);
   @NotNull
   private final String anchor;
   private final int offsetX;
   private final int offsetY;
   private final float scale;

   public WebsocketOverlayPlacement(@NotNull String anchor, int offsetX, int offsetY, float scale) {
      this.anchor = anchor;
      this.offsetX = offsetX;
      this.offsetY = offsetY;
      this.scale = scale;
   }

   public WebsocketOverlayPlacement(String anchor, int offsetX, int offsetY, float scale, int mask, DefaultConstructorMarker defaultConstructorMarker) {
      this(((mask & 1) != 0) ? "centre" : anchor, ((mask & 2) != 0) ? 0 : offsetX, ((mask & 4) != 0) ? 20 : offsetY, ((mask & 8) != 0) ? 1.0F : scale);
   }

   @NotNull
   public final String getAnchor() {
      return this.anchor;
   }

   public final int getOffsetX() {
      return this.offsetX;
   }

   public final int getOffsetY() {
      return this.offsetY;
   }

   public final float getScale() {
      return this.scale;
   }

   @NotNull
   public final String component1() {
      return this.anchor;
   }

   public final int component2() {
      return this.offsetX;
   }

   public final int component3() {
      return this.offsetY;
   }

   public final float component4() {
      return this.scale;
   }

   @NotNull
   public final WebsocketOverlayPlacement copy(@NotNull String anchor, int offsetX, int offsetY, float scale) {
      return new WebsocketOverlayPlacement(anchor, offsetX, offsetY, scale);
   }

   @NotNull
   @Override
   public String toString() {
      return "WebsocketOverlayPlacement(anchor=" + this.anchor + ", offsetX=" + this.offsetX + ", offsetY=" + this.offsetY + ", scale=" + this.scale + ')';
   }

   @Override
   public int hashCode() {
      int hash = this.anchor.hashCode();
      hash = hash * 31 + Integer.hashCode(this.offsetX);
      hash = hash * 31 + Integer.hashCode(this.offsetY);
      return hash * 31 + Float.hashCode(this.scale);
   }

   @Override
   public boolean equals(@Nullable Object other) {
      if (this == other) {
         return true;
      } else if (!(other instanceof WebsocketOverlayPlacement)) {
         return false;
      } else {
         WebsocketOverlayPlacement websocketOverlayPlacement = (WebsocketOverlayPlacement)other;
         if (!Intrinsics.areEqual(this.anchor, websocketOverlayPlacement.anchor)) {
            return false;
         } else if (this.offsetX != websocketOverlayPlacement.offsetX) {
            return false;
         } else {
            return this.offsetY == websocketOverlayPlacement.offsetY && Float.compare(this.scale, websocketOverlayPlacement.scale) == 0;
         }
      }
   }

   @JvmStatic
   public static final void writeSelf(WebsocketOverlayPlacement websocketOverlayPlacement, CompositeEncoder compositeEncoder, SerialDescriptor serialDescriptor) {
      if (compositeEncoder.shouldEncodeElementDefault(serialDescriptor, 0) || !Intrinsics.areEqual(websocketOverlayPlacement.anchor, "centre")) {
         compositeEncoder.encodeStringElement(serialDescriptor, 0, websocketOverlayPlacement.anchor);
      }

      if (compositeEncoder.shouldEncodeElementDefault(serialDescriptor, 1) || websocketOverlayPlacement.offsetX != 0) {
         compositeEncoder.encodeIntElement(serialDescriptor, 1, websocketOverlayPlacement.offsetX);
      }

      if (compositeEncoder.shouldEncodeElementDefault(serialDescriptor, 2) || websocketOverlayPlacement.offsetY != 20) {
         compositeEncoder.encodeIntElement(serialDescriptor, 2, websocketOverlayPlacement.offsetY);
      }

      if (compositeEncoder.shouldEncodeElementDefault(serialDescriptor, 3) || Float.compare(websocketOverlayPlacement.scale, 1.0F) != 0) {
         compositeEncoder.encodeFloatElement(serialDescriptor, 3, websocketOverlayPlacement.scale);
      }
   }

   public WebsocketOverlayPlacement(int mask, String anchor, int offsetX, int offsetY, float scale, SerializationConstructorMarker serializationConstructorMarker) {
      super();
      if ((0 & mask) != 0) {
         PluginExceptionsKt.throwMissingFieldException(mask, 0, WebsocketOverlayPlacementSerializer.INSTANCE.getDescriptor());
      }

      if ((mask & 1) == 0) {
         this.anchor = "centre";
      } else {
         this.anchor = anchor;
      }

      if ((mask & 2) == 0) {
         this.offsetX = 0;
      } else {
         this.offsetX = offsetX;
      }

      if ((mask & 4) == 0) {
         this.offsetY = 20;
      } else {
         this.offsetY = offsetY;
      }

      if ((mask & 8) == 0) {
         this.scale = 1.0F;
      } else {
         this.scale = scale;
      }
   }

   public WebsocketOverlayPlacement() {
      this(null, 0, 0, 0.0F, 15, null);
   }
}
