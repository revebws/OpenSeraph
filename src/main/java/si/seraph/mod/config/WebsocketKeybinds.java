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
public final class WebsocketKeybinds {
   @NotNull
   public static final WebsocketKeybindsCompanion Companion = new WebsocketKeybindsCompanion(null);
   private final int openConfigKeybind;
   private final int recheckKeybind;
   private final int clearPlayersKeybind;
   private final int toggleOverlayKeybind;
   private final int patKeybind;

   public WebsocketKeybinds(int openConfigKeybind, int recheckKeybind, int clearPlayersKeybind, int toggleOverlayKeybind, int patKeybind) {
      this.openConfigKeybind = openConfigKeybind;
      this.recheckKeybind = recheckKeybind;
      this.clearPlayersKeybind = clearPlayersKeybind;
      this.toggleOverlayKeybind = toggleOverlayKeybind;
      this.patKeybind = patKeybind;
   }

   public WebsocketKeybinds(int openConfigKeybind, int recheckKeybind, int clearPlayersKeybind, int toggleOverlayKeybind, int patKeybind, int mask, DefaultConstructorMarker defaultConstructorMarker) {
      this(((mask & 1) != 0) ? 0 : openConfigKeybind, ((mask & 2) != 0) ? 0 : recheckKeybind, ((mask & 4) != 0) ? 0 : clearPlayersKeybind, ((mask & 8) != 0) ? 0 : toggleOverlayKeybind, ((mask & 16) != 0) ? 0 : patKeybind);
   }

   public final int getOpenConfigKeybind() {
      return this.openConfigKeybind;
   }

   public final int getRecheckKeybind() {
      return this.recheckKeybind;
   }

   public final int getClearPlayersKeybind() {
      return this.clearPlayersKeybind;
   }

   public final int getToggleOverlayKeybind() {
      return this.toggleOverlayKeybind;
   }

   public final int getPatKeybind() {
      return this.patKeybind;
   }

   public final int component1() {
      return this.openConfigKeybind;
   }

   public final int component2() {
      return this.recheckKeybind;
   }

   public final int component3() {
      return this.clearPlayersKeybind;
   }

   public final int component4() {
      return this.toggleOverlayKeybind;
   }

   public final int component5() {
      return this.patKeybind;
   }

   @NotNull
   public final WebsocketKeybinds copy(int openConfigKeybind, int recheckKeybind, int clearPlayersKeybind, int toggleOverlayKeybind, int patKeybind) {
      return new WebsocketKeybinds(openConfigKeybind, recheckKeybind, clearPlayersKeybind, toggleOverlayKeybind, patKeybind);
   }

   @NotNull
   @Override
   public String toString() {
      return "WebsocketKeybinds(openConfigKeybind="
         + this.openConfigKeybind
         + ", recheckKeybind="
         + this.recheckKeybind
         + ", clearPlayersKeybind="
         + this.clearPlayersKeybind
         + ", toggleOverlayKeybind="
         + this.toggleOverlayKeybind
         + ", patKeybind="
         + this.patKeybind
         + ')';
   }

   @Override
   public int hashCode() {
      int hash = Integer.hashCode(this.openConfigKeybind);
      hash = hash * 31 + Integer.hashCode(this.recheckKeybind);
      hash = hash * 31 + Integer.hashCode(this.clearPlayersKeybind);
      hash = hash * 31 + Integer.hashCode(this.toggleOverlayKeybind);
      return hash * 31 + Integer.hashCode(this.patKeybind);
   }

   @Override
   public boolean equals(@Nullable Object other) {
      if (this == other) {
         return true;
      } else if (!(other instanceof WebsocketKeybinds)) {
         return false;
      } else {
         WebsocketKeybinds websocketKeybinds = (WebsocketKeybinds)other;
         if (this.openConfigKeybind != websocketKeybinds.openConfigKeybind) {
            return false;
         } else if (this.recheckKeybind != websocketKeybinds.recheckKeybind) {
            return false;
         } else if (this.clearPlayersKeybind != websocketKeybinds.clearPlayersKeybind) {
            return false;
         } else {
            return this.toggleOverlayKeybind == websocketKeybinds.toggleOverlayKeybind && this.patKeybind == websocketKeybinds.patKeybind;
         }
      }
   }

   @JvmStatic
   public static final void writeSelf(WebsocketKeybinds websocketKeybinds, CompositeEncoder compositeEncoder, SerialDescriptor serialDescriptor) {
      if (compositeEncoder.shouldEncodeElementDefault(serialDescriptor, 0) || websocketKeybinds.openConfigKeybind != 0) {
         compositeEncoder.encodeIntElement(serialDescriptor, 0, websocketKeybinds.openConfigKeybind);
      }

      if (compositeEncoder.shouldEncodeElementDefault(serialDescriptor, 1) || websocketKeybinds.recheckKeybind != 0) {
         compositeEncoder.encodeIntElement(serialDescriptor, 1, websocketKeybinds.recheckKeybind);
      }

      if (compositeEncoder.shouldEncodeElementDefault(serialDescriptor, 2) || websocketKeybinds.clearPlayersKeybind != 0) {
         compositeEncoder.encodeIntElement(serialDescriptor, 2, websocketKeybinds.clearPlayersKeybind);
      }

      if (compositeEncoder.shouldEncodeElementDefault(serialDescriptor, 3) || websocketKeybinds.toggleOverlayKeybind != 0) {
         compositeEncoder.encodeIntElement(serialDescriptor, 3, websocketKeybinds.toggleOverlayKeybind);
      }

      if (compositeEncoder.shouldEncodeElementDefault(serialDescriptor, 4) || websocketKeybinds.patKeybind != 0) {
         compositeEncoder.encodeIntElement(serialDescriptor, 4, websocketKeybinds.patKeybind);
      }
   }

   public WebsocketKeybinds(
      int mask,
      int openConfigKeybind,
      int recheckKeybind,
      int clearPlayersKeybind,
      int toggleOverlayKeybind,
      int patKeybind,
      SerializationConstructorMarker serializationConstructorMarker
   ) {
      super();
      if ((0 & mask) != 0) {
         PluginExceptionsKt.throwMissingFieldException(mask, 0, WebsocketKeybindsSerializer.INSTANCE.getDescriptor());
      }

      if ((mask & 1) == 0) {
         this.openConfigKeybind = 0;
      } else {
         this.openConfigKeybind = openConfigKeybind;
      }

      if ((mask & 2) == 0) {
         this.recheckKeybind = 0;
      } else {
         this.recheckKeybind = recheckKeybind;
      }

      if ((mask & 4) == 0) {
         this.clearPlayersKeybind = 0;
      } else {
         this.clearPlayersKeybind = clearPlayersKeybind;
      }

      if ((mask & 8) == 0) {
         this.toggleOverlayKeybind = 0;
      } else {
         this.toggleOverlayKeybind = toggleOverlayKeybind;
      }

      if ((mask & 16) == 0) {
         this.patKeybind = 0;
      } else {
         this.patKeybind = patKeybind;
      }
   }

   public WebsocketKeybinds() {
      this(0, 0, 0, 0, 0, 31, (DefaultConstructorMarker)null);
   }
}
