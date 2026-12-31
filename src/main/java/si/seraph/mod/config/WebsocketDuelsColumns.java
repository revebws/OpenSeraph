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
public final class WebsocketDuelsColumns {
   @NotNull
   public static final WebsocketDuelsColumnsCompanion Companion = new WebsocketDuelsColumnsCompanion(null);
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

   public WebsocketDuelsColumns(
      @NotNull WebsocketColorConfig pingColors,
      @NotNull WebsocketColorConfig nwLevelColors,
      @NotNull WebsocketColorConfig healthColors,
      @NotNull WebsocketColorConfig winsColors,
      @NotNull WebsocketColorConfig winstreakColors,
      @NotNull WebsocketColorConfig killsColors,
      @NotNull WebsocketColorConfig kdrColors,
      @NotNull WebsocketColorConfig wlrColors
   ) {
      this.pingColors = pingColors;
      this.nwLevelColors = nwLevelColors;
      this.healthColors = healthColors;
      this.winsColors = winsColors;
      this.winstreakColors = winstreakColors;
      this.killsColors = killsColors;
      this.kdrColors = kdrColors;
      this.wlrColors = wlrColors;
   }

   public WebsocketDuelsColumns(
      WebsocketColorConfig websocketColorConfig,
      WebsocketColorConfig nwLevelColors,
      WebsocketColorConfig healthColors,
      WebsocketColorConfig winsColors,
      WebsocketColorConfig winstreakColors,
      WebsocketColorConfig killsColors,
      WebsocketColorConfig kdrColors,
      WebsocketColorConfig wlrColors,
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
         ((mask & 128) != 0) ? DefaultColorConfigs.getDefaultWlrColors() : wlrColors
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
   public final WebsocketDuelsColumns copy(
      @NotNull WebsocketColorConfig pingColors,
      @NotNull WebsocketColorConfig nwLevelColors,
      @NotNull WebsocketColorConfig healthColors,
      @NotNull WebsocketColorConfig winsColors,
      @NotNull WebsocketColorConfig winstreakColors,
      @NotNull WebsocketColorConfig killsColors,
      @NotNull WebsocketColorConfig kdrColors,
      @NotNull WebsocketColorConfig wlrColors
   ) {
      return new WebsocketDuelsColumns(pingColors, nwLevelColors, healthColors, winsColors, winstreakColors, killsColors, kdrColors, wlrColors);
   }

   @NotNull
   @Override
   public String toString() {
      return "WebsocketDuelsColumns(pingColors="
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
      return hash * 31 + this.wlrColors.hashCode();
   }

   @Override
   public boolean equals(@Nullable Object other) {
      if (this == other) {
         return true;
      } else if (!(other instanceof WebsocketDuelsColumns)) {
         return false;
      } else {
         WebsocketDuelsColumns websocketDuelsColumns = (WebsocketDuelsColumns)other;
         if (!Intrinsics.areEqual(this.pingColors, websocketDuelsColumns.pingColors)) {
            return false;
         } else if (!Intrinsics.areEqual(this.nwLevelColors, websocketDuelsColumns.nwLevelColors)) {
            return false;
         } else if (!Intrinsics.areEqual(this.healthColors, websocketDuelsColumns.healthColors)) {
            return false;
         } else if (!Intrinsics.areEqual(this.winsColors, websocketDuelsColumns.winsColors)) {
            return false;
         } else if (!Intrinsics.areEqual(this.winstreakColors, websocketDuelsColumns.winstreakColors)) {
            return false;
         } else if (!Intrinsics.areEqual(this.killsColors, websocketDuelsColumns.killsColors)) {
            return false;
         } else {
            return Intrinsics.areEqual(this.kdrColors, websocketDuelsColumns.kdrColors) && Intrinsics.areEqual(this.wlrColors, websocketDuelsColumns.wlrColors);
         }
      }
   }

   @JvmStatic
   public static final void writeSelf(WebsocketDuelsColumns websocketDuelsColumns, CompositeEncoder compositeEncoder, SerialDescriptor serialDescriptor) {
      if (compositeEncoder.shouldEncodeElementDefault(serialDescriptor, 0) || !Intrinsics.areEqual(websocketDuelsColumns.pingColors, DefaultColorConfigs.getWebsocketColorConfig())) {
         compositeEncoder.encodeSerializableElement(serialDescriptor, 0, WebsocketColorConfigSerializer.INSTANCE, websocketDuelsColumns.pingColors);
      }

      if (compositeEncoder.shouldEncodeElementDefault(serialDescriptor, 1) || !Intrinsics.areEqual(websocketDuelsColumns.nwLevelColors, DefaultColorConfigs.getDefaultNwLevelColors())) {
         compositeEncoder.encodeSerializableElement(serialDescriptor, 1, WebsocketColorConfigSerializer.INSTANCE, websocketDuelsColumns.nwLevelColors);
      }

      if (compositeEncoder.shouldEncodeElementDefault(serialDescriptor, 2) || !Intrinsics.areEqual(websocketDuelsColumns.healthColors, DefaultColorConfigs.getDefaultHealthColors())) {
         compositeEncoder.encodeSerializableElement(serialDescriptor, 2, WebsocketColorConfigSerializer.INSTANCE, websocketDuelsColumns.healthColors);
      }

      if (compositeEncoder.shouldEncodeElementDefault(serialDescriptor, 3) || !Intrinsics.areEqual(websocketDuelsColumns.winsColors, DefaultColorConfigs.getDefaultWinsColors())) {
         compositeEncoder.encodeSerializableElement(serialDescriptor, 3, WebsocketColorConfigSerializer.INSTANCE, websocketDuelsColumns.winsColors);
      }

      if (compositeEncoder.shouldEncodeElementDefault(serialDescriptor, 4) || !Intrinsics.areEqual(websocketDuelsColumns.winstreakColors, DefaultColorConfigs.getDefaultWinstreakColors())) {
         compositeEncoder.encodeSerializableElement(serialDescriptor, 4, WebsocketColorConfigSerializer.INSTANCE, websocketDuelsColumns.winstreakColors);
      }

      if (compositeEncoder.shouldEncodeElementDefault(serialDescriptor, 5) || !Intrinsics.areEqual(websocketDuelsColumns.killsColors, DefaultColorConfigs.getDefaultPlainColors())) {
         compositeEncoder.encodeSerializableElement(serialDescriptor, 5, WebsocketColorConfigSerializer.INSTANCE, websocketDuelsColumns.killsColors);
      }

      if ((compositeEncoder.shouldEncodeElementDefault(serialDescriptor, 6) || !Intrinsics.areEqual(websocketDuelsColumns.kdrColors, DefaultColorConfigs.getDefaultKdrColors()))
         )
       {
         compositeEncoder.encodeSerializableElement(serialDescriptor, 6, WebsocketColorConfigSerializer.INSTANCE, websocketDuelsColumns.kdrColors);
      }

      if ((compositeEncoder.shouldEncodeElementDefault(serialDescriptor, 7) || !Intrinsics.areEqual(websocketDuelsColumns.wlrColors, DefaultColorConfigs.getDefaultWlrColors()))
         )
       {
         compositeEncoder.encodeSerializableElement(serialDescriptor, 7, WebsocketColorConfigSerializer.INSTANCE, websocketDuelsColumns.wlrColors);
      }
   }

   public WebsocketDuelsColumns(
      int mask,
      WebsocketColorConfig pingColors,
      WebsocketColorConfig nwLevelColors,
      WebsocketColorConfig healthColors,
      WebsocketColorConfig winsColors,
      WebsocketColorConfig winstreakColors,
      WebsocketColorConfig killsColors,
      WebsocketColorConfig kdrColors,
      WebsocketColorConfig wlrColors,
      SerializationConstructorMarker serializationConstructorMarker
   ) {
      super();
      if ((0 & mask) != 0) {
         PluginExceptionsKt.throwMissingFieldException(mask, 0, WebsocketDuelsColumnsSerializer.INSTANCE.getDescriptor());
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
   }

   public WebsocketDuelsColumns() {
      this(null, null, null, null, null, null, null, null, 255, null);
   }
}
