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
public final class WebsocketOverlayHighlighting {
   @NotNull
   public static final WebsocketOverlayHighlightingCompanion Companion = new WebsocketOverlayHighlightingCompanion(null);
   private final boolean highlightPlayers;
   private final boolean highlightSelf;
   private final boolean highlightSnipers;
   private final int sniperHighlightColor;

   public WebsocketOverlayHighlighting(boolean highlightPlayers, boolean highlightSelf, boolean highlightSnipers, int sniperHighlightColor) {
      this.highlightPlayers = highlightPlayers;
      this.highlightSelf = highlightSelf;
      this.highlightSnipers = highlightSnipers;
      this.sniperHighlightColor = sniperHighlightColor;
   }

   public WebsocketOverlayHighlighting(boolean highlightPlayers, boolean highlightSelf, boolean highlightSnipers, int sniperHighlightColor, int mask, DefaultConstructorMarker defaultConstructorMarker) {
      this((mask & 1) == 0 && highlightPlayers, (mask & 2) != 0 || highlightSelf, (mask & 4) != 0 || highlightSnipers, ((mask & 8) != 0) ? 1627328512 : sniperHighlightColor);
   }

   public final boolean isHighlightPlayers() {
      return this.highlightPlayers;
   }

   public final boolean isHighlightSelf() {
      return this.highlightSelf;
   }

   public final boolean isHighlightSnipers() {
      return this.highlightSnipers;
   }

   public final int getSniperHighlightColor() {
      return this.sniperHighlightColor;
   }

   public final boolean component1() {
      return this.highlightPlayers;
   }

   public final boolean component2() {
      return this.highlightSelf;
   }

   public final boolean component3() {
      return this.highlightSnipers;
   }

   public final int component4() {
      return this.sniperHighlightColor;
   }

   @NotNull
   public final WebsocketOverlayHighlighting copy(boolean highlightPlayers, boolean highlightSelf, boolean highlightSnipers, int sniperHighlightColor) {
      return new WebsocketOverlayHighlighting(highlightPlayers, highlightSelf, highlightSnipers, sniperHighlightColor);
   }

   @NotNull
   @Override
   public String toString() {
      return "WebsocketOverlayHighlighting(highlightPlayers="
         + this.highlightPlayers
         + ", highlightSelf="
         + this.highlightSelf
         + ", highlightSnipers="
         + this.highlightSnipers
         + ", sniperHighlightColor="
         + this.sniperHighlightColor
         + ')';
   }

   @Override
   public int hashCode() {
      int hash = Boolean.hashCode(this.highlightPlayers);
      hash = hash * 31 + Boolean.hashCode(this.highlightSelf);
      hash = hash * 31 + Boolean.hashCode(this.highlightSnipers);
      return hash * 31 + Integer.hashCode(this.sniperHighlightColor);
   }

   @Override
   public boolean equals(@Nullable Object other) {
      if (this == other) {
         return true;
      } else if (!(other instanceof WebsocketOverlayHighlighting)) {
         return false;
      } else {
         WebsocketOverlayHighlighting websocketOverlayHighlighting = (WebsocketOverlayHighlighting)other;
         if (this.highlightPlayers != websocketOverlayHighlighting.highlightPlayers) {
            return false;
         } else if (this.highlightSelf != websocketOverlayHighlighting.highlightSelf) {
            return false;
         } else {
            return this.highlightSnipers == websocketOverlayHighlighting.highlightSnipers && this.sniperHighlightColor == websocketOverlayHighlighting.sniperHighlightColor;
         }
      }
   }

   @JvmStatic
   public static final void writeSelf(
      WebsocketOverlayHighlighting websocketOverlayHighlighting, CompositeEncoder compositeEncoder, SerialDescriptor serialDescriptor
   ) {
      if (compositeEncoder.shouldEncodeElementDefault(serialDescriptor, 0) || websocketOverlayHighlighting.highlightPlayers) {
         compositeEncoder.encodeBooleanElement(serialDescriptor, 0, websocketOverlayHighlighting.highlightPlayers);
      }

      if (compositeEncoder.shouldEncodeElementDefault(serialDescriptor, 1) || !websocketOverlayHighlighting.highlightSelf) {
         compositeEncoder.encodeBooleanElement(serialDescriptor, 1, websocketOverlayHighlighting.highlightSelf);
      }

      if (compositeEncoder.shouldEncodeElementDefault(serialDescriptor, 2) || !websocketOverlayHighlighting.highlightSnipers) {
         compositeEncoder.encodeBooleanElement(serialDescriptor, 2, websocketOverlayHighlighting.highlightSnipers);
      }

      if (compositeEncoder.shouldEncodeElementDefault(serialDescriptor, 3) || websocketOverlayHighlighting.sniperHighlightColor != 1627328512) {
         compositeEncoder.encodeIntElement(serialDescriptor, 3, websocketOverlayHighlighting.sniperHighlightColor);
      }
   }

   public WebsocketOverlayHighlighting(
      int mask,
      boolean highlightPlayers,
      boolean highlightSelf,
      boolean highlightSnipers,
      int sniperHighlightColor,
      SerializationConstructorMarker serializationConstructorMarker
   ) {
      super();
      if ((0 & mask) != 0) {
         PluginExceptionsKt.throwMissingFieldException(mask, 0, WebsocketOverlayHighlightingSerializer.INSTANCE.getDescriptor());
      }

      if ((mask & 1) == 0) {
         this.highlightPlayers = false;
      } else {
         this.highlightPlayers = highlightPlayers;
      }

      if ((mask & 2) == 0) {
         this.highlightSelf = true;
      } else {
         this.highlightSelf = highlightSelf;
      }

      if ((mask & 4) == 0) {
         this.highlightSnipers = true;
      } else {
         this.highlightSnipers = highlightSnipers;
      }

      if ((mask & 8) == 0) {
         this.sniperHighlightColor = 1627328512;
      } else {
         this.sniperHighlightColor = sniperHighlightColor;
      }
   }

   public WebsocketOverlayHighlighting() {
      this(false, false, false, 0, 15, null);
   }
}
