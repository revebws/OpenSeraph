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
public final class WebsocketSkywarsColumns {
   @NotNull
   public static final WebsocketSkywarsColumnsCompanion Companion = new WebsocketSkywarsColumnsCompanion(null);
   @NotNull
   private final WebsocketColorConfig pingColors;
   @NotNull
   private final WebsocketColorConfig nwLevelColors;
   @NotNull
   private final WebsocketColorConfig healthColors;
   @NotNull
   private final WebsocketColorConfig winsColors;
   @NotNull
   private final WebsocketColorConfig winstreakColors;
   @NotNull
   private final WebsocketColorConfig killsColors;
   @NotNull
   private final WebsocketColorConfig kdrColors;
   @NotNull
   private final WebsocketColorConfig wlrColors;
   @NotNull
   private final WebsocketColorConfig levelColors;

   public WebsocketSkywarsColumns(
      @NotNull WebsocketColorConfig pingColors,
      @NotNull WebsocketColorConfig nwLevelColors,
      @NotNull WebsocketColorConfig healthColors,
      @NotNull WebsocketColorConfig winsColors,
      @NotNull WebsocketColorConfig winstreakColors,
      @NotNull WebsocketColorConfig killsColors,
      @NotNull WebsocketColorConfig kdrColors,
      @NotNull WebsocketColorConfig wlrColors,
      @NotNull WebsocketColorConfig levelColors
   ) {
      this.pingColors = pingColors;
      this.nwLevelColors = nwLevelColors;
      this.healthColors = healthColors;
      this.winsColors = winsColors;
      this.winstreakColors = winstreakColors;
      this.killsColors = killsColors;
      this.kdrColors = kdrColors;
      this.wlrColors = wlrColors;
      this.levelColors = levelColors;
   }

   public WebsocketSkywarsColumns(
      WebsocketColorConfig websocketColorConfig,
      WebsocketColorConfig nwLevelColors,
      WebsocketColorConfig healthColors,
      WebsocketColorConfig winsColors,
      WebsocketColorConfig winstreakColors,
      WebsocketColorConfig killsColors,
      WebsocketColorConfig kdrColors,
      WebsocketColorConfig wlrColors,
      WebsocketColorConfig levelColors,
      int mask,
      DefaultConstructorMarker defaultConstructorMarker
   ) {
      this(
         ((mask & 1) != 0) ? DefaultColorConfigs.getWebsocketColorConfig() : websocketColorConfig,
         ((mask & 2) != 0) ? DefaultColorConfigs.getDefaultNwLevelColors() : nwLevelColors,
         ((mask & 4) != 0) ? DefaultColorConfigs.getDefaultHealthColors() : healthColors,
         ((mask & 8) != 0) ? DefaultColorConfigs.getDefaultWinsColors() : winsColors,
         ((mask & 16) != 0) ? DefaultColorConfigs.getDefaultWinstreakColors() : winstreakColors,
         ((mask & 32) != 0) ? DefaultColorConfigs.getDefaultPlainColors() : killsColors,
         ((mask & 64) != 0) ? DefaultColorConfigs.getDefaultKdrColors() : kdrColors,
         ((mask & 128) != 0) ? DefaultColorConfigs.getDefaultWlrColors() : wlrColors,
         ((mask & 256) != 0) ? DefaultColorConfigs.getDefaultPlainColors() : levelColors
      );
   }

   @NotNull
   public final WebsocketColorConfig getPingColors() {
      return this.pingColors;
   }

   @NotNull
   public final WebsocketColorConfig getNwLevelColors() {
      return this.nwLevelColors;
   }

   @NotNull
   public final WebsocketColorConfig getHealthColors() {
      return this.healthColors;
   }

   @NotNull
   public final WebsocketColorConfig getWinsColors() {
      return this.winsColors;
   }

   @NotNull
   public final WebsocketColorConfig getWinstreakColors() {
      return this.winstreakColors;
   }

   @NotNull
   public final WebsocketColorConfig getKillsColors() {
      return this.killsColors;
   }

   @NotNull
   public final WebsocketColorConfig getKdrColors() {
      return this.kdrColors;
   }

   @NotNull
   public final WebsocketColorConfig getWlrColors() {
      return this.wlrColors;
   }

   @NotNull
   public final WebsocketColorConfig getLevelColors() {
      return this.levelColors;
   }

   @NotNull
   public final WebsocketColorConfig component1() {
      return this.pingColors;
   }

   @NotNull
   public final WebsocketColorConfig component2() {
      return this.nwLevelColors;
   }

   @NotNull
   public final WebsocketColorConfig component3() {
      return this.healthColors;
   }

   @NotNull
   public final WebsocketColorConfig component4() {
      return this.winsColors;
   }

   @NotNull
   public final WebsocketColorConfig component5() {
      return this.winstreakColors;
   }

   @NotNull
   public final WebsocketColorConfig component6() {
      return this.killsColors;
   }

   @NotNull
   public final WebsocketColorConfig component7() {
      return this.kdrColors;
   }

   @NotNull
   public final WebsocketColorConfig component8() {
      return this.wlrColors;
   }

   @NotNull
   public final WebsocketColorConfig component9() {
      return this.levelColors;
   }

   @NotNull
   public final WebsocketSkywarsColumns copy(
      @NotNull WebsocketColorConfig pingColors,
      @NotNull WebsocketColorConfig nwLevelColors,
      @NotNull WebsocketColorConfig healthColors,
      @NotNull WebsocketColorConfig winsColors,
      @NotNull WebsocketColorConfig winstreakColors,
      @NotNull WebsocketColorConfig killsColors,
      @NotNull WebsocketColorConfig kdrColors,
      @NotNull WebsocketColorConfig wlrColors,
      @NotNull WebsocketColorConfig levelColors
   ) {
      return new WebsocketSkywarsColumns(pingColors, nwLevelColors, healthColors, winsColors, winstreakColors, killsColors, kdrColors, wlrColors, levelColors);
   }

   @NotNull
   @Override
   public String toString() {
      return "WebsocketSkywarsColumns(pingColors="
         + this.pingColors
         + ", nwLevelColors="
         + this.nwLevelColors
         + ", healthColors="
         + this.healthColors
         + ", winsColors="
         + this.winsColors
         + ", winstreakColors="
         + this.winstreakColors
         + ", killsColors="
         + this.killsColors
         + ", kdrColors="
         + this.kdrColors
         + ", wlrColors="
         + this.wlrColors
         + ", levelColors="
         + this.levelColors
         + ')';
   }

   @Override
   public int hashCode() {
      int hash = this.pingColors.hashCode();
      hash = hash * 31 + this.nwLevelColors.hashCode();
      hash = hash * 31 + this.healthColors.hashCode();
      hash = hash * 31 + this.winsColors.hashCode();
      hash = hash * 31 + this.winstreakColors.hashCode();
      hash = hash * 31 + this.killsColors.hashCode();
      hash = hash * 31 + this.kdrColors.hashCode();
      hash = hash * 31 + this.wlrColors.hashCode();
      return hash * 31 + this.levelColors.hashCode();
   }

   @Override
   public boolean equals(@Nullable Object other) {
      if (this == other) {
         return true;
      } else if (!(other instanceof WebsocketSkywarsColumns)) {
         return false;
      } else {
         WebsocketSkywarsColumns websocketSkywarsColumns = (WebsocketSkywarsColumns)other;
         if (!Intrinsics.areEqual(this.pingColors, websocketSkywarsColumns.pingColors)) {
            return false;
         } else if (!Intrinsics.areEqual(this.nwLevelColors, websocketSkywarsColumns.nwLevelColors)) {
            return false;
         } else if (!Intrinsics.areEqual(this.healthColors, websocketSkywarsColumns.healthColors)) {
            return false;
         } else if (!Intrinsics.areEqual(this.winsColors, websocketSkywarsColumns.winsColors)) {
            return false;
         } else if (!Intrinsics.areEqual(this.winstreakColors, websocketSkywarsColumns.winstreakColors)) {
            return false;
         } else if (!Intrinsics.areEqual(this.killsColors, websocketSkywarsColumns.killsColors)) {
            return false;
         } else if (!Intrinsics.areEqual(this.kdrColors, websocketSkywarsColumns.kdrColors)) {
            return false;
         } else {
            return Intrinsics.areEqual(this.wlrColors, websocketSkywarsColumns.wlrColors) && Intrinsics.areEqual(this.levelColors, websocketSkywarsColumns.levelColors);
         }
      }
   }

   @JvmStatic
   public static final void writeSelf(WebsocketSkywarsColumns websocketSkywarsColumns, CompositeEncoder compositeEncoder, SerialDescriptor serialDescriptor) {
      if (compositeEncoder.shouldEncodeElementDefault(serialDescriptor, 0) || !Intrinsics.areEqual(websocketSkywarsColumns.pingColors, DefaultColorConfigs.getWebsocketColorConfig())) {
         compositeEncoder.encodeSerializableElement(serialDescriptor, 0, WebsocketColorConfigSerializer.INSTANCE, websocketSkywarsColumns.pingColors);
      }

      if (compositeEncoder.shouldEncodeElementDefault(serialDescriptor, 1) || !Intrinsics.areEqual(websocketSkywarsColumns.nwLevelColors, DefaultColorConfigs.getDefaultNwLevelColors())) {
         compositeEncoder.encodeSerializableElement(serialDescriptor, 1, WebsocketColorConfigSerializer.INSTANCE, websocketSkywarsColumns.nwLevelColors);
      }

      if (compositeEncoder.shouldEncodeElementDefault(serialDescriptor, 2) || !Intrinsics.areEqual(websocketSkywarsColumns.healthColors, DefaultColorConfigs.getDefaultHealthColors())) {
         compositeEncoder.encodeSerializableElement(serialDescriptor, 2, WebsocketColorConfigSerializer.INSTANCE, websocketSkywarsColumns.healthColors);
      }

      if (compositeEncoder.shouldEncodeElementDefault(serialDescriptor, 3) || !Intrinsics.areEqual(websocketSkywarsColumns.winsColors, DefaultColorConfigs.getDefaultWinsColors())) {
         compositeEncoder.encodeSerializableElement(serialDescriptor, 3, WebsocketColorConfigSerializer.INSTANCE, websocketSkywarsColumns.winsColors);
      }

      if (compositeEncoder.shouldEncodeElementDefault(serialDescriptor, 4) || !Intrinsics.areEqual(websocketSkywarsColumns.winstreakColors, DefaultColorConfigs.getDefaultWinstreakColors())) {
         compositeEncoder.encodeSerializableElement(serialDescriptor, 4, WebsocketColorConfigSerializer.INSTANCE, websocketSkywarsColumns.winstreakColors);
      }

      if (compositeEncoder.shouldEncodeElementDefault(serialDescriptor, 5) || !Intrinsics.areEqual(websocketSkywarsColumns.killsColors, DefaultColorConfigs.getDefaultPlainColors())) {
         compositeEncoder.encodeSerializableElement(serialDescriptor, 5, WebsocketColorConfigSerializer.INSTANCE, websocketSkywarsColumns.killsColors);
      }

      if (compositeEncoder.shouldEncodeElementDefault(serialDescriptor, 6) || !Intrinsics.areEqual(websocketSkywarsColumns.kdrColors, DefaultColorConfigs.getDefaultKdrColors())) {
         compositeEncoder.encodeSerializableElement(serialDescriptor, 6, WebsocketColorConfigSerializer.INSTANCE, websocketSkywarsColumns.kdrColors);
      }

      if (compositeEncoder.shouldEncodeElementDefault(serialDescriptor, 7) || !Intrinsics.areEqual(websocketSkywarsColumns.wlrColors, DefaultColorConfigs.getDefaultWlrColors())) {
         compositeEncoder.encodeSerializableElement(serialDescriptor, 7, WebsocketColorConfigSerializer.INSTANCE, websocketSkywarsColumns.wlrColors);
      }

      if (compositeEncoder.shouldEncodeElementDefault(serialDescriptor, 8) || !Intrinsics.areEqual(websocketSkywarsColumns.levelColors, DefaultColorConfigs.getDefaultPlainColors())) {
         compositeEncoder.encodeSerializableElement(serialDescriptor, 8, WebsocketColorConfigSerializer.INSTANCE, websocketSkywarsColumns.levelColors);
      }
   }

   public WebsocketSkywarsColumns(
      int mask,
      WebsocketColorConfig pingColors,
      WebsocketColorConfig nwLevelColors,
      WebsocketColorConfig healthColors,
      WebsocketColorConfig winsColors,
      WebsocketColorConfig winstreakColors,
      WebsocketColorConfig killsColors,
      WebsocketColorConfig kdrColors,
      WebsocketColorConfig wlrColors,
      WebsocketColorConfig levelColors,
      SerializationConstructorMarker serializationConstructorMarker
   ) {
      super();
      if ((0 & mask) != 0) {
         PluginExceptionsKt.throwMissingFieldException(mask, 0, WebsocketSkywarsColumnsSerializer.INSTANCE.getDescriptor());
      }

      if ((mask & 1) == 0) {
         this.pingColors = DefaultColorConfigs.getWebsocketColorConfig();
      } else {
         this.pingColors = pingColors;
      }

      if ((mask & 2) == 0) {
         this.nwLevelColors = DefaultColorConfigs.getDefaultNwLevelColors();
      } else {
         this.nwLevelColors = nwLevelColors;
      }

      if ((mask & 4) == 0) {
         this.healthColors = DefaultColorConfigs.getDefaultHealthColors();
      } else {
         this.healthColors = healthColors;
      }

      if ((mask & 8) == 0) {
         this.winsColors = DefaultColorConfigs.getDefaultWinsColors();
      } else {
         this.winsColors = winsColors;
      }

      if ((mask & 16) == 0) {
         this.winstreakColors = DefaultColorConfigs.getDefaultWinstreakColors();
      } else {
         this.winstreakColors = winstreakColors;
      }

      if ((mask & 32) == 0) {
         this.killsColors = DefaultColorConfigs.getDefaultPlainColors();
      } else {
         this.killsColors = killsColors;
      }

      if ((mask & 64) == 0) {
         this.kdrColors = DefaultColorConfigs.getDefaultKdrColors();
      } else {
         this.kdrColors = kdrColors;
      }

      if ((mask & 128) == 0) {
         this.wlrColors = DefaultColorConfigs.getDefaultWlrColors();
      } else {
         this.wlrColors = wlrColors;
      }

      if ((mask & 256) == 0) {
         this.levelColors = DefaultColorConfigs.getDefaultPlainColors();
      } else {
         this.levelColors = levelColors;
      }
   }

   public WebsocketSkywarsColumns() {
      this(null, null, null, null, null, null, null, null, null, 511, null);
   }
}
