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
public final class WebsocketBedwarsExtras {
   @NotNull
   public static final WebsocketBedwarsExtrasCompanion Companion = new WebsocketBedwarsExtrasCompanion(null);
   private final boolean bedwarsHitboxes;
   private final boolean hideHitboxForSelf;
   private final boolean useMiddleClickInBedwarsGuis;
   private final boolean tradeIndicator;
   private final boolean autoSafeList;

   public WebsocketBedwarsExtras(
      boolean bedwarsHitboxes, boolean hideHitboxForSelf, boolean useMiddleClickInBedwarsGuis, boolean tradeIndicator, boolean autoSafeList
   ) {
      this.bedwarsHitboxes = bedwarsHitboxes;
      this.hideHitboxForSelf = hideHitboxForSelf;
      this.useMiddleClickInBedwarsGuis = useMiddleClickInBedwarsGuis;
      this.tradeIndicator = tradeIndicator;
      this.autoSafeList = autoSafeList;
   }

   public WebsocketBedwarsExtras(
      boolean bedwarsHitboxes, boolean hideHitboxForSelf, boolean useMiddleClickInBedwarsGuis, boolean tradeIndicator, boolean autoSafeList, int mask, DefaultConstructorMarker defaultConstructorMarker
   ) {
      this(
         (mask & 1) != 0 || bedwarsHitboxes,
         (mask & 2) == 0 && hideHitboxForSelf,
         (mask & 4) == 0 && useMiddleClickInBedwarsGuis,
         (mask & 8) == 0 && tradeIndicator,
         ((mask & 16) == 0 && autoSafeList)
      );
   }

   public final boolean isBedwarsHitboxes() {
      return this.bedwarsHitboxes;
   }

   public final boolean isHideHitboxForSelf() {
      return this.hideHitboxForSelf;
   }

   public final boolean isUseMiddleClickInBedwarsGuis() {
      return this.useMiddleClickInBedwarsGuis;
   }

   public final boolean isTradeIndicator() {
      return this.tradeIndicator;
   }

   public final boolean isAutoSafeList() {
      return this.autoSafeList;
   }

   public final boolean component1() {
      return this.bedwarsHitboxes;
   }

   public final boolean component2() {
      return this.hideHitboxForSelf;
   }

   public final boolean component3() {
      return this.useMiddleClickInBedwarsGuis;
   }

   public final boolean component4() {
      return this.tradeIndicator;
   }

   public final boolean component5() {
      return this.autoSafeList;
   }

   @NotNull
   public final WebsocketBedwarsExtras copy(boolean bedwarsHitboxes, boolean hideHitboxForSelf, boolean useMiddleClickInBedwarsGuis, boolean tradeIndicator, boolean autoSafeList) {
      return new WebsocketBedwarsExtras(bedwarsHitboxes, hideHitboxForSelf, useMiddleClickInBedwarsGuis, tradeIndicator, autoSafeList);
   }

   @NotNull
   @Override
   public String toString() {
      return "WebsocketBedwarsExtras(bedwarsHitboxes="
         + this.bedwarsHitboxes
         + ", hideHitboxForSelf="
         + this.hideHitboxForSelf
         + ", useMiddleClickInBedwarsGuis="
         + this.useMiddleClickInBedwarsGuis
         + ", tradeIndicator="
         + this.tradeIndicator
         + ", autoSafeList="
         + this.autoSafeList
         + ')';
   }

   @Override
   public int hashCode() {
      int hash = Boolean.hashCode(this.bedwarsHitboxes);
      hash = hash * 31 + Boolean.hashCode(this.hideHitboxForSelf);
      hash = hash * 31 + Boolean.hashCode(this.useMiddleClickInBedwarsGuis);
      hash = hash * 31 + Boolean.hashCode(this.tradeIndicator);
      return hash * 31 + Boolean.hashCode(this.autoSafeList);
   }

   @Override
   public boolean equals(@Nullable Object other) {
      if (this == other) {
         return true;
      } else if (!(other instanceof WebsocketBedwarsExtras)) {
         return false;
      } else {
         WebsocketBedwarsExtras websocketBedwarsExtras = (WebsocketBedwarsExtras)other;
         if (this.bedwarsHitboxes != websocketBedwarsExtras.bedwarsHitboxes) {
            return false;
         } else if (this.hideHitboxForSelf != websocketBedwarsExtras.hideHitboxForSelf) {
            return false;
         } else if (this.useMiddleClickInBedwarsGuis != websocketBedwarsExtras.useMiddleClickInBedwarsGuis) {
            return false;
         } else {
            return this.tradeIndicator == websocketBedwarsExtras.tradeIndicator && this.autoSafeList == websocketBedwarsExtras.autoSafeList;
         }
      }
   }

   @JvmStatic
   public static final void writeSelf(WebsocketBedwarsExtras websocketBedwarsExtras, CompositeEncoder compositeEncoder, SerialDescriptor serialDescriptor) {
      if (compositeEncoder.shouldEncodeElementDefault(serialDescriptor, 0) || !websocketBedwarsExtras.bedwarsHitboxes) {
         compositeEncoder.encodeBooleanElement(serialDescriptor, 0, websocketBedwarsExtras.bedwarsHitboxes);
      }

      if (compositeEncoder.shouldEncodeElementDefault(serialDescriptor, 1) || websocketBedwarsExtras.hideHitboxForSelf) {
         compositeEncoder.encodeBooleanElement(serialDescriptor, 1, websocketBedwarsExtras.hideHitboxForSelf);
      }

      if (compositeEncoder.shouldEncodeElementDefault(serialDescriptor, 2) || websocketBedwarsExtras.useMiddleClickInBedwarsGuis) {
         compositeEncoder.encodeBooleanElement(serialDescriptor, 2, websocketBedwarsExtras.useMiddleClickInBedwarsGuis);
      }

      if (compositeEncoder.shouldEncodeElementDefault(serialDescriptor, 3) || websocketBedwarsExtras.tradeIndicator) {
         compositeEncoder.encodeBooleanElement(serialDescriptor, 3, websocketBedwarsExtras.tradeIndicator);
      }

      if (compositeEncoder.shouldEncodeElementDefault(serialDescriptor, 4) || websocketBedwarsExtras.autoSafeList) {
         compositeEncoder.encodeBooleanElement(serialDescriptor, 4, websocketBedwarsExtras.autoSafeList);
      }
   }

   public WebsocketBedwarsExtras(
      int mask,
      boolean bedwarsHitboxes,
      boolean hideHitboxForSelf,
      boolean useMiddleClickInBedwarsGuis,
      boolean tradeIndicator,
      boolean autoSafeList,
      SerializationConstructorMarker serializationConstructorMarker
   ) {
      super();
      if ((0 & mask) != 0) {
         PluginExceptionsKt.throwMissingFieldException(mask, 0, WebsocketBedwarsExtrasSerializer.INSTANCE.getDescriptor());
      }

      if ((mask & 1) == 0) {
         this.bedwarsHitboxes = true;
      } else {
         this.bedwarsHitboxes = bedwarsHitboxes;
      }

      if ((mask & 2) == 0) {
         this.hideHitboxForSelf = false;
      } else {
         this.hideHitboxForSelf = hideHitboxForSelf;
      }

      if ((mask & 4) == 0) {
         this.useMiddleClickInBedwarsGuis = false;
      } else {
         this.useMiddleClickInBedwarsGuis = useMiddleClickInBedwarsGuis;
      }

      if ((mask & 8) == 0) {
         this.tradeIndicator = false;
      } else {
         this.tradeIndicator = tradeIndicator;
      }

      if ((mask & 16) == 0) {
         this.autoSafeList = false;
      } else {
         this.autoSafeList = autoSafeList;
      }
   }

   public WebsocketBedwarsExtras() {
      this(false, false, false, false, false, 31, null);
   }
}
