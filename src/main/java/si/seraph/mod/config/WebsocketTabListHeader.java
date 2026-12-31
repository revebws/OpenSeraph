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
public final class WebsocketTabListHeader {
   @NotNull
   public static final WebsocketTabListHeaderCompanion Companion = new WebsocketTabListHeaderCompanion(null);
   private final boolean showServerHeader;
   private final boolean showServerFooter;
   @NotNull
   private final String customHeader;
   @NotNull
   private final String customFooter;

   public WebsocketTabListHeader(boolean showServerHeader, boolean showServerFooter, @NotNull String customHeader, @NotNull String customFooter) {
      this.showServerHeader = showServerHeader;
      this.showServerFooter = showServerFooter;
      this.customHeader = customHeader;
      this.customFooter = customFooter;
   }

   public WebsocketTabListHeader(boolean showServerHeader, boolean showServerFooter, String customHeader, String customFooter, int mask, DefaultConstructorMarker defaultConstructorMarker) {
      this((mask & 1) != 0 || showServerHeader, (mask & 2) != 0 || showServerFooter, ((mask & 4) != 0) ? "" : customHeader, ((mask & 8) != 0) ? "" : customFooter);
   }

   public final boolean isShowServerHeader() {
      return this.showServerHeader;
   }

   public final boolean isShowServerFooter() {
      return this.showServerFooter;
   }

   @NotNull
   public final String getCustomHeader() {
      return this.customHeader;
   }

   @NotNull
   public final String getCustomFooter() {
      return this.customFooter;
   }

   public final boolean component1() {
      return this.showServerHeader;
   }

   public final boolean component2() {
      return this.showServerFooter;
   }

   @NotNull
   public final String component3() {
      return this.customHeader;
   }

   @NotNull
   public final String component4() {
      return this.customFooter;
   }

   @NotNull
   public final WebsocketTabListHeader copy(boolean showServerHeader, boolean showServerFooter, @NotNull String customHeader, @NotNull String customFooter) {
      return new WebsocketTabListHeader(showServerHeader, showServerFooter, customHeader, customFooter);
   }

   @NotNull
   @Override
   public String toString() {
      return "WebsocketTabListHeader(showServerHeader="
         + this.showServerHeader
         + ", showServerFooter="
         + this.showServerFooter
         + ", customHeader="
         + this.customHeader
         + ", customFooter="
         + this.customFooter
         + ')';
   }

   @Override
   public int hashCode() {
      int hash = Boolean.hashCode(this.showServerHeader);
      hash = hash * 31 + Boolean.hashCode(this.showServerFooter);
      hash = hash * 31 + this.customHeader.hashCode();
      return hash * 31 + this.customFooter.hashCode();
   }

   @Override
   public boolean equals(@Nullable Object other) {
      if (this == other) {
         return true;
      } else if (!(other instanceof WebsocketTabListHeader)) {
         return false;
      } else {
         WebsocketTabListHeader websocketTabListHeader = (WebsocketTabListHeader)other;
         if (this.showServerHeader != websocketTabListHeader.showServerHeader) {
            return false;
         } else if (this.showServerFooter != websocketTabListHeader.showServerFooter) {
            return false;
         } else {
            return Intrinsics.areEqual(this.customHeader, websocketTabListHeader.customHeader) && Intrinsics.areEqual(this.customFooter, websocketTabListHeader.customFooter);
         }
      }
   }

   @JvmStatic
   public static final void writeSelf(WebsocketTabListHeader websocketTabListHeader, CompositeEncoder compositeEncoder, SerialDescriptor serialDescriptor) {
      if (compositeEncoder.shouldEncodeElementDefault(serialDescriptor, 0) || !websocketTabListHeader.showServerHeader) {
         compositeEncoder.encodeBooleanElement(serialDescriptor, 0, websocketTabListHeader.showServerHeader);
      }

      if (compositeEncoder.shouldEncodeElementDefault(serialDescriptor, 1) || !websocketTabListHeader.showServerFooter) {
         compositeEncoder.encodeBooleanElement(serialDescriptor, 1, websocketTabListHeader.showServerFooter);
      }

      if (compositeEncoder.shouldEncodeElementDefault(serialDescriptor, 2) || !Intrinsics.areEqual(websocketTabListHeader.customHeader, "")) {
         compositeEncoder.encodeStringElement(serialDescriptor, 2, websocketTabListHeader.customHeader);
      }

      if (compositeEncoder.shouldEncodeElementDefault(serialDescriptor, 3) || !Intrinsics.areEqual(websocketTabListHeader.customFooter, "")) {
         compositeEncoder.encodeStringElement(serialDescriptor, 3, websocketTabListHeader.customFooter);
      }
   }

   public WebsocketTabListHeader(
      int mask,
      boolean showServerHeader,
      boolean showServerFooter,
      String customHeader,
      String customFooter,
      SerializationConstructorMarker serializationConstructorMarker
   ) {
      super();
      if ((0 & mask) != 0) {
         PluginExceptionsKt.throwMissingFieldException(mask, 0, WebsocketTabListHeaderSerializer.INSTANCE.getDescriptor());
      }

      if ((mask & 1) == 0) {
         this.showServerHeader = true;
      } else {
         this.showServerHeader = showServerHeader;
      }

      if ((mask & 2) == 0) {
         this.showServerFooter = true;
      } else {
         this.showServerFooter = showServerFooter;
      }

      if ((mask & 4) == 0) {
         this.customHeader = "";
      } else {
         this.customHeader = customHeader;
      }

      if ((mask & 8) == 0) {
         this.customFooter = "";
      } else {
         this.customFooter = customFooter;
      }
   }

   public WebsocketTabListHeader() {
      this(false, false, null, null, 15, null);
   }
}
