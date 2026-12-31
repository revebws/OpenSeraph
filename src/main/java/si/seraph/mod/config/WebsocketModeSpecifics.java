package si.seraph.mod.config;

import kotlin.collections.CollectionsKt;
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
public final class WebsocketModeSpecifics {
   @NotNull
   public static final WebsocketModeSpecificsCompanion Companion = new WebsocketModeSpecificsCompanion(null);
   @NotNull
   private final WebsocketModeSpecificOverlay bw;
   @NotNull
   private final WebsocketModeSpecificOverlay sw;
   @NotNull
   private final WebsocketModeSpecificOverlay duels;

   public WebsocketModeSpecifics(
      @NotNull WebsocketModeSpecificOverlay bw, @NotNull WebsocketModeSpecificOverlay sw, @NotNull WebsocketModeSpecificOverlay duels
   ) {
      this.bw = bw;
      this.sw = sw;
      this.duels = duels;
   }

   public WebsocketModeSpecifics(
      WebsocketModeSpecificOverlay websocketModeSpecificOverlay,
      WebsocketModeSpecificOverlay websocketModeSpecificOverlay2,
      WebsocketModeSpecificOverlay duels,
      int mask,
      DefaultConstructorMarker defaultConstructorMarker
   ) {
      this(
         ((mask & 1) != 0) ? new WebsocketModeSpecificOverlay(false, CollectionsKt.listOf(new WebsocketHighlightRule[]{ new WebsocketHighlightRule("1", "stars >= 300", -1, true), new WebsocketHighlightRule("2", "fkdr >= 5", -1, true), new WebsocketHighlightRule("3", "fkdr * fkdr * stars >= 2500", -1, true) }), false, 0, false, null, 61, null) : websocketModeSpecificOverlay,
         ((mask & 2) != 0) ? new WebsocketModeSpecificOverlay(false, null, false, 0, false, null, 63, null) : websocketModeSpecificOverlay2,
         ((mask & 4) != 0) ? new WebsocketModeSpecificOverlay(false, null, false, 0, false, null, 63, null) : duels
      );
   }

   @NotNull
   public final WebsocketModeSpecificOverlay getBw() {
      return this.bw;
   }

   @NotNull
   public final WebsocketModeSpecificOverlay getSw() {
      return this.sw;
   }

   @NotNull
   public final WebsocketModeSpecificOverlay getDuels() {
      return this.duels;
   }

   @NotNull
   public final WebsocketModeSpecificOverlay component1() {
      return this.bw;
   }

   @NotNull
   public final WebsocketModeSpecificOverlay component2() {
      return this.sw;
   }

   @NotNull
   public final WebsocketModeSpecificOverlay component3() {
      return this.duels;
   }

   @NotNull
   public final WebsocketModeSpecifics copy(
      @NotNull WebsocketModeSpecificOverlay bw, @NotNull WebsocketModeSpecificOverlay sw, @NotNull WebsocketModeSpecificOverlay duels
   ) {
      return new WebsocketModeSpecifics(bw, sw, duels);
   }

   @NotNull
   @Override
   public String toString() {
      return "WebsocketModeSpecifics(bw=" + this.bw + ", sw=" + this.sw + ", duels=" + this.duels + ')';
   }

   @Override
   public int hashCode() {
      int hash = this.bw.hashCode();
      hash = hash * 31 + this.sw.hashCode();
      return hash * 31 + this.duels.hashCode();
   }

   @Override
   public boolean equals(@Nullable Object other) {
      if (this == other) {
         return true;
      } else if (!(other instanceof WebsocketModeSpecifics)) {
         return false;
      } else {
         WebsocketModeSpecifics websocketModeSpecifics = (WebsocketModeSpecifics)other;
         if (!Intrinsics.areEqual(this.bw, websocketModeSpecifics.bw)) {
            return false;
         } else {
            return Intrinsics.areEqual(this.sw, websocketModeSpecifics.sw) && Intrinsics.areEqual(this.duels, websocketModeSpecifics.duels);
         }
      }
   }

   @JvmStatic
   public static final void writeSelf(WebsocketModeSpecifics websocketModeSpecifics, CompositeEncoder compositeEncoder, SerialDescriptor serialDescriptor) {
      boolean shouldEncode;
      if (compositeEncoder.shouldEncodeElementDefault(serialDescriptor, 0)) {
         shouldEncode = true;
      } else {
         WebsocketModeSpecificOverlay websocketModeSpecificOverlay = websocketModeSpecifics.bw;
         WebsocketHighlightRule[] websocketHighlightRules = new WebsocketHighlightRule[]{
            new WebsocketHighlightRule("1", "stars >= 300", -1, true),
            new WebsocketHighlightRule("2", "fkdr >= 5", -1, true),
            new WebsocketHighlightRule("3", "fkdr * fkdr * stars >= 2500", -1, true)
         };
         shouldEncode = !Intrinsics.areEqual(
            websocketModeSpecificOverlay,
            new WebsocketModeSpecificOverlay(false, CollectionsKt.listOf(websocketHighlightRules), false, 0, false, null, 61, null)
         );
      }

      if (shouldEncode) {
         compositeEncoder.encodeSerializableElement(serialDescriptor, 0, WebsocketModeSpecificOverlaySerializer.INSTANCE, websocketModeSpecifics.bw);
      }

      if (compositeEncoder.shouldEncodeElementDefault(serialDescriptor, 1) || !Intrinsics.areEqual(websocketModeSpecifics.sw, new WebsocketModeSpecificOverlay(false, null, false, 0, false, null, 63, null))) {
         compositeEncoder.encodeSerializableElement(serialDescriptor, 1, WebsocketModeSpecificOverlaySerializer.INSTANCE, websocketModeSpecifics.sw);
      }

      if (compositeEncoder.shouldEncodeElementDefault(serialDescriptor, 2) || !Intrinsics.areEqual(websocketModeSpecifics.duels, new WebsocketModeSpecificOverlay(false, null, false, 0, false, null, 63, null))) {
         compositeEncoder.encodeSerializableElement(serialDescriptor, 2, WebsocketModeSpecificOverlaySerializer.INSTANCE, websocketModeSpecifics.duels);
      }
   }

   public WebsocketModeSpecifics(
      int mask,
      WebsocketModeSpecificOverlay bw,
      WebsocketModeSpecificOverlay sw,
      WebsocketModeSpecificOverlay duels,
      SerializationConstructorMarker serializationConstructorMarker
   ) {
      super();
      if ((0 & mask) != 0) {
         PluginExceptionsKt.throwMissingFieldException(mask, 0, WebsocketModeSpecificsSerializer.INSTANCE.getDescriptor());
      }

      if ((mask & 1) == 0) {
         WebsocketHighlightRule[] websocketHighlightRules = new WebsocketHighlightRule[]{
            new WebsocketHighlightRule("1", "stars >= 300", -1, true),
            new WebsocketHighlightRule("2", "fkdr >= 5", -1, true),
            new WebsocketHighlightRule("3", "fkdr * fkdr * stars >= 2500", -1, true)
         };
         this.bw = new WebsocketModeSpecificOverlay(false, CollectionsKt.listOf(websocketHighlightRules), false, 0, false, null, 61, null);
      } else {
         this.bw = bw;
      }

      if ((mask & 2) == 0) {
         this.sw = new WebsocketModeSpecificOverlay(false, null, false, 0, false, null, 63, null);
      } else {
         this.sw = sw;
      }

      if ((mask & 4) == 0) {
         this.duels = new WebsocketModeSpecificOverlay(false, null, false, 0, false, null, 63, null);
      } else {
         this.duels = duels;
      }
   }

   public WebsocketModeSpecifics() {
      this(null, null, null, 7, null);
   }
}
