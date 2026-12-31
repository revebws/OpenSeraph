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
public final class WebsocketOverlayGeneral {
   @NotNull
   public static final WebsocketOverlayGeneralCompanion Companion = new WebsocketOverlayGeneralCompanion(null);
   @NotNull
   private final WebsocketOverlayHighlighting highlighting;
   @NotNull
   private final WebsocketOverlayTimers timers;
   @NotNull
   private final WebsocketOverlayPlacement placement;
   @NotNull
   private final WebsocketOverlayAppearance appearance;
   @NotNull
   private final WebsocketOverlayData data;

   public WebsocketOverlayGeneral(
      @NotNull WebsocketOverlayHighlighting highlighting,
      @NotNull WebsocketOverlayTimers timers,
      @NotNull WebsocketOverlayPlacement placement,
      @NotNull WebsocketOverlayAppearance appearance,
      @NotNull WebsocketOverlayData data
   ) {
      this.highlighting = highlighting;
      this.timers = timers;
      this.placement = placement;
      this.appearance = appearance;
      this.data = data;
   }

   public WebsocketOverlayGeneral(
      WebsocketOverlayHighlighting websocketOverlayHighlighting,
      WebsocketOverlayTimers websocketOverlayTimers,
      WebsocketOverlayPlacement websocketOverlayPlacement,
      WebsocketOverlayAppearance websocketOverlayAppearance,
      WebsocketOverlayData websocketOverlayData,
      int mask,
      DefaultConstructorMarker defaultConstructorMarker
   ) {
      this(
         ((mask & 1) != 0) ? new WebsocketOverlayHighlighting(false, false, false, 0, 15, null) : websocketOverlayHighlighting,
         ((mask & 2) != 0) ? new WebsocketOverlayTimers(false, false, 3, null) : websocketOverlayTimers,
         ((mask & 4) != 0) ? new WebsocketOverlayPlacement(null, 0, 0, 0.0F, 15, null) : websocketOverlayPlacement,
         ((mask & 8) != 0) ? new WebsocketOverlayAppearance(0.0F, false, 3, null) : websocketOverlayAppearance,
         ((mask & 16) != 0) ? new WebsocketOverlayData(null, 0, 3, null) : websocketOverlayData
      );
   }

   @NotNull
   public final WebsocketOverlayHighlighting getHighlighting() {
      return this.highlighting;
   }

   @NotNull
   public final WebsocketOverlayTimers getTimers() {
      return this.timers;
   }

   @NotNull
   public final WebsocketOverlayPlacement getPlacement() {
      return this.placement;
   }

   @NotNull
   public final WebsocketOverlayAppearance getAppearance() {
      return this.appearance;
   }

   @NotNull
   public final WebsocketOverlayData getData() {
      return this.data;
   }

   @NotNull
   public final WebsocketOverlayHighlighting component1() {
      return this.highlighting;
   }

   @NotNull
   public final WebsocketOverlayTimers component2() {
      return this.timers;
   }

   @NotNull
   public final WebsocketOverlayPlacement component3() {
      return this.placement;
   }

   @NotNull
   public final WebsocketOverlayAppearance component4() {
      return this.appearance;
   }

   @NotNull
   public final WebsocketOverlayData component5() {
      return this.data;
   }

   @NotNull
   public final WebsocketOverlayGeneral copy(
      @NotNull WebsocketOverlayHighlighting highlighting,
      @NotNull WebsocketOverlayTimers timers,
      @NotNull WebsocketOverlayPlacement placement,
      @NotNull WebsocketOverlayAppearance appearance,
      @NotNull WebsocketOverlayData data
   ) {
      return new WebsocketOverlayGeneral(highlighting, timers, placement, appearance, data);
   }

   @NotNull
   @Override
   public String toString() {
      return "WebsocketOverlayGeneral(highlighting="
         + this.highlighting
         + ", timers="
         + this.timers
         + ", placement="
         + this.placement
         + ", appearance="
         + this.appearance
         + ", data="
         + this.data
         + ')';
   }

   @Override
   public int hashCode() {
      int hash = this.highlighting.hashCode();
      hash = hash * 31 + this.timers.hashCode();
      hash = hash * 31 + this.placement.hashCode();
      hash = hash * 31 + this.appearance.hashCode();
      return hash * 31 + this.data.hashCode();
   }

   @Override
   public boolean equals(@Nullable Object other) {
      if (this == other) {
         return true;
      } else if (!(other instanceof WebsocketOverlayGeneral)) {
         return false;
      } else {
         WebsocketOverlayGeneral websocketOverlayGeneral = (WebsocketOverlayGeneral)other;
         if (!Intrinsics.areEqual(this.highlighting, websocketOverlayGeneral.highlighting)) {
            return false;
         } else if (!Intrinsics.areEqual(this.timers, websocketOverlayGeneral.timers)) {
            return false;
         } else if (!Intrinsics.areEqual(this.placement, websocketOverlayGeneral.placement)) {
            return false;
         } else {
            return Intrinsics.areEqual(this.appearance, websocketOverlayGeneral.appearance) && Intrinsics.areEqual(this.data, websocketOverlayGeneral.data);
         }
      }
   }

   @JvmStatic
   public static final void writeSelf(WebsocketOverlayGeneral websocketOverlayGeneral, CompositeEncoder compositeEncoder, SerialDescriptor serialDescriptor) {
      if (compositeEncoder.shouldEncodeElementDefault(serialDescriptor, 0) || !Intrinsics.areEqual(websocketOverlayGeneral.highlighting, new WebsocketOverlayHighlighting(false, false, false, 0, 15, null))) {
         compositeEncoder.encodeSerializableElement(serialDescriptor, 0, WebsocketOverlayHighlightingSerializer.INSTANCE, websocketOverlayGeneral.highlighting);
      }

      if (compositeEncoder.shouldEncodeElementDefault(serialDescriptor, 1) || !Intrinsics.areEqual(websocketOverlayGeneral.timers, new WebsocketOverlayTimers(false, false, 3, null))) {
         compositeEncoder.encodeSerializableElement(serialDescriptor, 1, WebsocketOverlayTimersSerializer.INSTANCE, websocketOverlayGeneral.timers);
      }

      if (compositeEncoder.shouldEncodeElementDefault(serialDescriptor, 2) || !Intrinsics.areEqual(websocketOverlayGeneral.placement, new WebsocketOverlayPlacement(null, 0, 0, 0.0F, 15, null))) {
         compositeEncoder.encodeSerializableElement(serialDescriptor, 2, WebsocketOverlayPlacementSerializer.INSTANCE, websocketOverlayGeneral.placement);
      }

      if (compositeEncoder.shouldEncodeElementDefault(serialDescriptor, 3) || !Intrinsics.areEqual(websocketOverlayGeneral.appearance, new WebsocketOverlayAppearance(0.0F, false, 3, null))) {
         compositeEncoder.encodeSerializableElement(serialDescriptor, 3, WebsocketOverlayAppearanceSerializer.INSTANCE, websocketOverlayGeneral.appearance);
      }

      if (compositeEncoder.shouldEncodeElementDefault(serialDescriptor, 4) || !Intrinsics.areEqual(websocketOverlayGeneral.data, new WebsocketOverlayData(null, 0, 3, null))) {
         compositeEncoder.encodeSerializableElement(serialDescriptor, 4, WebsocketOverlayDataSerializer.INSTANCE, websocketOverlayGeneral.data);
      }
   }

   public WebsocketOverlayGeneral(
      int mask,
      WebsocketOverlayHighlighting highlighting,
      WebsocketOverlayTimers timers,
      WebsocketOverlayPlacement placement,
      WebsocketOverlayAppearance appearance,
      WebsocketOverlayData data,
      SerializationConstructorMarker serializationConstructorMarker
   ) {
      super();
      if ((0 & mask) != 0) {
         PluginExceptionsKt.throwMissingFieldException(mask, 0, WebsocketOverlayGeneralSerializer.INSTANCE.getDescriptor());
      }

      if ((mask & 1) == 0) {
         this.highlighting = new WebsocketOverlayHighlighting(false, false, false, 0, 15, null);
      } else {
         this.highlighting = highlighting;
      }

      if ((mask & 2) == 0) {
         this.timers = new WebsocketOverlayTimers(false, false, 3, null);
      } else {
         this.timers = timers;
      }

      if ((mask & 4) == 0) {
         this.placement = new WebsocketOverlayPlacement(null, 0, 0, 0.0F, 15, null);
      } else {
         this.placement = placement;
      }

      if ((mask & 8) == 0) {
         this.appearance = new WebsocketOverlayAppearance(0.0F, false, 3, null);
      } else {
         this.appearance = appearance;
      }

      if ((mask & 16) == 0) {
         this.data = new WebsocketOverlayData(null, 0, 3, null);
      } else {
         this.data = data;
      }
   }

   public WebsocketOverlayGeneral() {
      this(null, null, null, null, null, 31, null);
   }
}
