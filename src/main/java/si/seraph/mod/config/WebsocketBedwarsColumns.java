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
public final class WebsocketBedwarsColumns {
   @NotNull
   public static final WebsocketBedwarsColumnsCompanion Companion = new WebsocketBedwarsColumnsCompanion(null);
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
   private final WebsocketColorConfig bblrColors;
   @NotNull
   private final WebsocketColorConfig kdrColors;
   @NotNull
   private final WebsocketColorConfig wlrColors;
   @NotNull
   private final WebsocketColorConfig bedsColors;
   @NotNull
   private final WebsocketColorConfig finalsColors;
   @NotNull
   private final WebsocketColorConfig fkdrColors;

   public WebsocketBedwarsColumns(
      @NotNull WebsocketColorConfig pingColors,
      @NotNull WebsocketColorConfig nwLevelColors,
      @NotNull WebsocketColorConfig healthColors,
      @NotNull WebsocketColorConfig winsColors,
      @NotNull WebsocketColorConfig winstreakColors,
      @NotNull WebsocketColorConfig bblrColors,
      @NotNull WebsocketColorConfig kdrColors,
      @NotNull WebsocketColorConfig wlrColors,
      @NotNull WebsocketColorConfig bedsColors,
      @NotNull WebsocketColorConfig finalsColors,
      @NotNull WebsocketColorConfig fkdrColors
   ) {
      this.pingColors = pingColors;
      this.nwLevelColors = nwLevelColors;
      this.healthColors = healthColors;
      this.winsColors = winsColors;
      this.winstreakColors = winstreakColors;
      this.bblrColors = bblrColors;
      this.kdrColors = kdrColors;
      this.wlrColors = wlrColors;
      this.bedsColors = bedsColors;
      this.finalsColors = finalsColors;
      this.fkdrColors = fkdrColors;
   }

   public WebsocketBedwarsColumns(
      WebsocketColorConfig websocketColorConfig,
      WebsocketColorConfig nwLevelColors,
      WebsocketColorConfig healthColors,
      WebsocketColorConfig winsColors,
      WebsocketColorConfig winstreakColors,
      WebsocketColorConfig bblrColors,
      WebsocketColorConfig kdrColors,
      WebsocketColorConfig wlrColors,
      WebsocketColorConfig bedsColors,
      WebsocketColorConfig finalsColors,
      WebsocketColorConfig fkdrColors,
      int mask,
      DefaultConstructorMarker defaultConstructorMarker
   ) {
      this(
         ((mask & 1) != 0) ? DefaultColorConfigs.getWebsocketColorConfig() : websocketColorConfig,
         ((mask & 2) != 0) ? DefaultColorConfigs.getDefaultNwLevelColors() : nwLevelColors,
         ((mask & 4) != 0) ? DefaultColorConfigs.getDefaultHealthColors() : healthColors,
         ((mask & 8) != 0) ? DefaultColorConfigs.getDefaultWinsColors() : winsColors,
         ((mask & 16) != 0) ? DefaultColorConfigs.getDefaultWinstreakColors() : winstreakColors,
         ((mask & 32) != 0) ? new WebsocketColorConfig(11184810, CollectionsKt.listOf(new WebsocketColorRule[]{ new WebsocketColorRule(ThresholdOperator.GTE, 20.0, 11141290), new WebsocketColorRule(ThresholdOperator.GTE, 10.0, 16733695), new WebsocketColorRule(ThresholdOperator.GTE, 6.0, 11141120), new WebsocketColorRule(ThresholdOperator.GTE, 4.0, 16733525), new WebsocketColorRule(ThresholdOperator.GTE, 2.0, 16755200), new WebsocketColorRule(ThresholdOperator.GTE, 1.4, 16777045), new WebsocketColorRule(ThresholdOperator.GTE, 1.0, 43520), new WebsocketColorRule(ThresholdOperator.GTE, 0.6, 5635925), new WebsocketColorRule(ThresholdOperator.GTE, 0.2, 16777215) })) : bblrColors,
         ((mask & 64) != 0) ? DefaultColorConfigs.getDefaultKdrColors() : kdrColors,
         ((mask & 128) != 0) ? DefaultColorConfigs.getDefaultWlrColors() : wlrColors,
         ((mask & 256) != 0) ? new WebsocketColorConfig(11184810, CollectionsKt.listOf(new WebsocketColorRule[]{ new WebsocketColorRule(ThresholdOperator.GTE, 50000.0, 11141290), new WebsocketColorRule(ThresholdOperator.GTE, 25000.0, 16733695), new WebsocketColorRule(ThresholdOperator.GTE, 12500.0, 11141120), new WebsocketColorRule(ThresholdOperator.GTE, 7500.0, 16733525), new WebsocketColorRule(ThresholdOperator.GTE, 3750.0, 16755200), new WebsocketColorRule(ThresholdOperator.GTE, 2500.0, 16777045), new WebsocketColorRule(ThresholdOperator.GTE, 1250.0, 43520), new WebsocketColorRule(ThresholdOperator.GTE, 500.0, 5635925), new WebsocketColorRule(ThresholdOperator.GTE, 250.0, 16777215) })) : bedsColors,
         ((mask & 512) != 0) ? new WebsocketColorConfig(11184810, CollectionsKt.listOf(new WebsocketColorRule[]{ new WebsocketColorRule(ThresholdOperator.GTE, 100000.0, 11141290), new WebsocketColorRule(ThresholdOperator.GTE, 50000.0, 16733695), new WebsocketColorRule(ThresholdOperator.GTE, 25000.0, 11141120), new WebsocketColorRule(ThresholdOperator.GTE, 15000.0, 16733525), new WebsocketColorRule(ThresholdOperator.GTE, 7500.0, 16755200), new WebsocketColorRule(ThresholdOperator.GTE, 5000.0, 16777045), new WebsocketColorRule(ThresholdOperator.GTE, 2500.0, 43520), new WebsocketColorRule(ThresholdOperator.GTE, 1000.0, 5635925), new WebsocketColorRule(ThresholdOperator.GTE, 500.0, 16777215) })) : finalsColors,
         ((mask & 1024) != 0) ? DefaultColorConfigs.getDefaultKdrColors() : fkdrColors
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
   public final WebsocketColorConfig getBblrColors() {
      return this.bblrColors;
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
   public final WebsocketColorConfig getBedsColors() {
      return this.bedsColors;
   }

   @NotNull
   public final WebsocketColorConfig getFinalsColors() {
      return this.finalsColors;
   }

   @NotNull
   public final WebsocketColorConfig getFkdrColors() {
      return this.fkdrColors;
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
      return this.bblrColors;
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
      return this.bedsColors;
   }

   @NotNull
   public final WebsocketColorConfig component10() {
      return this.finalsColors;
   }

   @NotNull
   public final WebsocketColorConfig component11() {
      return this.fkdrColors;
   }

   @NotNull
   public final WebsocketBedwarsColumns copy(
      @NotNull WebsocketColorConfig pingColors,
      @NotNull WebsocketColorConfig nwLevelColors,
      @NotNull WebsocketColorConfig healthColors,
      @NotNull WebsocketColorConfig winsColors,
      @NotNull WebsocketColorConfig winstreakColors,
      @NotNull WebsocketColorConfig bblrColors,
      @NotNull WebsocketColorConfig kdrColors,
      @NotNull WebsocketColorConfig wlrColors,
      @NotNull WebsocketColorConfig bedsColors,
      @NotNull WebsocketColorConfig finalsColors,
      @NotNull WebsocketColorConfig fkdrColors
   ) {
      return new WebsocketBedwarsColumns(
         pingColors, nwLevelColors, healthColors, winsColors, winstreakColors, bblrColors, kdrColors, wlrColors, bedsColors, finalsColors, fkdrColors
      );
   }

   @NotNull
   @Override
   public String toString() {
      StringBuilder stringBuilder = new StringBuilder();
      stringBuilder.append("WebsocketBedwarsColumns(pingColors=")
         .append(this.pingColors)
         .append(", nwLevelColors=")
         .append(this.nwLevelColors)
         .append(", healthColors=")
         .append(this.healthColors)
         .append(", winsColors=")
         .append(this.winsColors)
         .append(", winstreakColors=")
         .append(this.winstreakColors)
         .append(", bblrColors=")
         .append(this.bblrColors)
         .append(", kdrColors=")
         .append(this.kdrColors)
         .append(", wlrColors=")
         .append(this.wlrColors)
         .append(", bedsColors=")
         .append(this.bedsColors)
         .append(", finalsColors=")
         .append(this.finalsColors)
         .append(", fkdrColors=")
         .append(this.fkdrColors)
         .append(')');
      return stringBuilder.toString();
   }

   @Override
   public int hashCode() {
      int hash = this.pingColors.hashCode();
      hash = hash * 31 + this.nwLevelColors.hashCode();
      hash = hash * 31 + this.healthColors.hashCode();
      hash = hash * 31 + this.winsColors.hashCode();
      hash = hash * 31 + this.winstreakColors.hashCode();
      hash = hash * 31 + this.bblrColors.hashCode();
      hash = hash * 31 + this.kdrColors.hashCode();
      hash = hash * 31 + this.wlrColors.hashCode();
      hash = hash * 31 + this.bedsColors.hashCode();
      hash = hash * 31 + this.finalsColors.hashCode();
      return hash * 31 + this.fkdrColors.hashCode();
   }

   @Override
   public boolean equals(@Nullable Object other) {
      if (this == other) {
         return true;
      } else if (!(other instanceof WebsocketBedwarsColumns)) {
         return false;
      } else {
         WebsocketBedwarsColumns websocketBedwarsColumns = (WebsocketBedwarsColumns)other;
         if (!Intrinsics.areEqual(this.pingColors, websocketBedwarsColumns.pingColors)) {
            return false;
         } else if (!Intrinsics.areEqual(this.nwLevelColors, websocketBedwarsColumns.nwLevelColors)) {
            return false;
         } else if (!Intrinsics.areEqual(this.healthColors, websocketBedwarsColumns.healthColors)) {
            return false;
         } else if (!Intrinsics.areEqual(this.winsColors, websocketBedwarsColumns.winsColors)) {
            return false;
         } else if (!Intrinsics.areEqual(this.winstreakColors, websocketBedwarsColumns.winstreakColors)) {
            return false;
         } else if (!Intrinsics.areEqual(this.bblrColors, websocketBedwarsColumns.bblrColors)) {
            return false;
         } else if (!Intrinsics.areEqual(this.kdrColors, websocketBedwarsColumns.kdrColors)) {
            return false;
         } else if (!Intrinsics.areEqual(this.wlrColors, websocketBedwarsColumns.wlrColors)) {
            return false;
         } else if (!Intrinsics.areEqual(this.bedsColors, websocketBedwarsColumns.bedsColors)) {
            return false;
         } else {
            return Intrinsics.areEqual(this.finalsColors, websocketBedwarsColumns.finalsColors) && Intrinsics.areEqual(this.fkdrColors, websocketBedwarsColumns.fkdrColors);
         }
      }
   }

   @JvmStatic
   public static final void writeSelf(WebsocketBedwarsColumns websocketBedwarsColumns, CompositeEncoder compositeEncoder, SerialDescriptor serialDescriptor) {
      if (compositeEncoder.shouldEncodeElementDefault(serialDescriptor, 0) || !Intrinsics.areEqual(websocketBedwarsColumns.pingColors, DefaultColorConfigs.getWebsocketColorConfig())) {
         compositeEncoder.encodeSerializableElement(serialDescriptor, 0, WebsocketColorConfigSerializer.INSTANCE, websocketBedwarsColumns.pingColors);
      }

      if (compositeEncoder.shouldEncodeElementDefault(serialDescriptor, 1) || !Intrinsics.areEqual(websocketBedwarsColumns.nwLevelColors, DefaultColorConfigs.getDefaultNwLevelColors())) {
         compositeEncoder.encodeSerializableElement(serialDescriptor, 1, WebsocketColorConfigSerializer.INSTANCE, websocketBedwarsColumns.nwLevelColors);
      }

      if (compositeEncoder.shouldEncodeElementDefault(serialDescriptor, 2) || !Intrinsics.areEqual(websocketBedwarsColumns.healthColors, DefaultColorConfigs.getDefaultHealthColors())) {
         compositeEncoder.encodeSerializableElement(serialDescriptor, 2, WebsocketColorConfigSerializer.INSTANCE, websocketBedwarsColumns.healthColors);
      }

      if (compositeEncoder.shouldEncodeElementDefault(serialDescriptor, 3) || !Intrinsics.areEqual(websocketBedwarsColumns.winsColors, DefaultColorConfigs.getDefaultWinsColors())) {
         compositeEncoder.encodeSerializableElement(serialDescriptor, 3, WebsocketColorConfigSerializer.INSTANCE, websocketBedwarsColumns.winsColors);
      }

      if (compositeEncoder.shouldEncodeElementDefault(serialDescriptor, 4) || !Intrinsics.areEqual(websocketBedwarsColumns.winstreakColors, DefaultColorConfigs.getDefaultWinstreakColors())) {
         compositeEncoder.encodeSerializableElement(serialDescriptor, 4, WebsocketColorConfigSerializer.INSTANCE, websocketBedwarsColumns.winstreakColors);
      }

      boolean shouldEncode;
      if (compositeEncoder.shouldEncodeElementDefault(serialDescriptor, 5)) {
         shouldEncode = true;
      } else {
         WebsocketColorConfig websocketColorConfig = websocketBedwarsColumns.bblrColors;
         WebsocketColorRule[] websocketColorRules = new WebsocketColorRule[]{
            new WebsocketColorRule(ThresholdOperator.GTE, 20.0, 11141290),
            new WebsocketColorRule(ThresholdOperator.GTE, 10.0, 16733695),
            new WebsocketColorRule(ThresholdOperator.GTE, 6.0, 11141120),
            new WebsocketColorRule(ThresholdOperator.GTE, 4.0, 16733525),
            new WebsocketColorRule(ThresholdOperator.GTE, 2.0, 16755200),
            new WebsocketColorRule(ThresholdOperator.GTE, 1.4, 16777045),
            new WebsocketColorRule(ThresholdOperator.GTE, 1.0, 43520),
            new WebsocketColorRule(ThresholdOperator.GTE, 0.6, 5635925),
            new WebsocketColorRule(ThresholdOperator.GTE, 0.2, 16777215)
         };
         shouldEncode = !Intrinsics.areEqual(websocketColorConfig, new WebsocketColorConfig(11184810, CollectionsKt.listOf(websocketColorRules)));
      }

      if (shouldEncode) {
         compositeEncoder.encodeSerializableElement(serialDescriptor, 5, WebsocketColorConfigSerializer.INSTANCE, websocketBedwarsColumns.bblrColors);
      }

      if (compositeEncoder.shouldEncodeElementDefault(serialDescriptor, 6) || !Intrinsics.areEqual(websocketBedwarsColumns.kdrColors, DefaultColorConfigs.getDefaultKdrColors())) {
         compositeEncoder.encodeSerializableElement(serialDescriptor, 6, WebsocketColorConfigSerializer.INSTANCE, websocketBedwarsColumns.kdrColors);
      }

      if (compositeEncoder.shouldEncodeElementDefault(serialDescriptor, 7) || !Intrinsics.areEqual(websocketBedwarsColumns.wlrColors, DefaultColorConfigs.getDefaultWlrColors())) {
         compositeEncoder.encodeSerializableElement(serialDescriptor, 7, WebsocketColorConfigSerializer.INSTANCE, websocketBedwarsColumns.wlrColors);
      }

      if (compositeEncoder.shouldEncodeElementDefault(serialDescriptor, 8)) {
         shouldEncode = true;
      } else {
         WebsocketColorConfig bedsColors = websocketBedwarsColumns.bedsColors;
         WebsocketColorRule[] websocketColorRules = new WebsocketColorRule[]{
            new WebsocketColorRule(ThresholdOperator.GTE, 50000.0, 11141290),
            new WebsocketColorRule(ThresholdOperator.GTE, 25000.0, 16733695),
            new WebsocketColorRule(ThresholdOperator.GTE, 12500.0, 11141120),
            new WebsocketColorRule(ThresholdOperator.GTE, 7500.0, 16733525),
            new WebsocketColorRule(ThresholdOperator.GTE, 3750.0, 16755200),
            new WebsocketColorRule(ThresholdOperator.GTE, 2500.0, 16777045),
            new WebsocketColorRule(ThresholdOperator.GTE, 1250.0, 43520),
            new WebsocketColorRule(ThresholdOperator.GTE, 500.0, 5635925),
            new WebsocketColorRule(ThresholdOperator.GTE, 250.0, 16777215)
         };
         shouldEncode = !Intrinsics.areEqual(bedsColors, new WebsocketColorConfig(11184810, CollectionsKt.listOf(websocketColorRules)));
      }

      if (shouldEncode) {
         compositeEncoder.encodeSerializableElement(serialDescriptor, 8, WebsocketColorConfigSerializer.INSTANCE, websocketBedwarsColumns.bedsColors);
      }

      if (compositeEncoder.shouldEncodeElementDefault(serialDescriptor, 9)) {
         shouldEncode = true;
      } else {
         WebsocketColorConfig finalsColors = websocketBedwarsColumns.finalsColors;
         WebsocketColorRule[] websocketColorRules = new WebsocketColorRule[]{
            new WebsocketColorRule(ThresholdOperator.GTE, 100000.0, 11141290),
            new WebsocketColorRule(ThresholdOperator.GTE, 50000.0, 16733695),
            new WebsocketColorRule(ThresholdOperator.GTE, 25000.0, 11141120),
            new WebsocketColorRule(ThresholdOperator.GTE, 15000.0, 16733525),
            new WebsocketColorRule(ThresholdOperator.GTE, 7500.0, 16755200),
            new WebsocketColorRule(ThresholdOperator.GTE, 5000.0, 16777045),
            new WebsocketColorRule(ThresholdOperator.GTE, 2500.0, 43520),
            new WebsocketColorRule(ThresholdOperator.GTE, 1000.0, 5635925),
            new WebsocketColorRule(ThresholdOperator.GTE, 500.0, 16777215)
         };
         shouldEncode = !Intrinsics.areEqual(finalsColors, new WebsocketColorConfig(11184810, CollectionsKt.listOf(websocketColorRules)));
      }

      if (shouldEncode) {
         compositeEncoder.encodeSerializableElement(serialDescriptor, 9, WebsocketColorConfigSerializer.INSTANCE, websocketBedwarsColumns.finalsColors);
      }

      if (compositeEncoder.shouldEncodeElementDefault(serialDescriptor, 10) || !Intrinsics.areEqual(websocketBedwarsColumns.fkdrColors, DefaultColorConfigs.getDefaultKdrColors())) {
         compositeEncoder.encodeSerializableElement(serialDescriptor, 10, WebsocketColorConfigSerializer.INSTANCE, websocketBedwarsColumns.fkdrColors);
      }
   }

   public WebsocketBedwarsColumns(
      int mask,
      WebsocketColorConfig pingColors,
      WebsocketColorConfig nwLevelColors,
      WebsocketColorConfig healthColors,
      WebsocketColorConfig winsColors,
      WebsocketColorConfig winstreakColors,
      WebsocketColorConfig bblrColors,
      WebsocketColorConfig kdrColors,
      WebsocketColorConfig wlrColors,
      WebsocketColorConfig bedsColors,
      WebsocketColorConfig finalsColors,
      WebsocketColorConfig fkdrColors,
      SerializationConstructorMarker serializationConstructorMarker
   ) {
      super();
      if ((0 & mask) != 0) {
         PluginExceptionsKt.throwMissingFieldException(mask, 0, WebsocketBedwarsColumnsSerializer.INSTANCE.getDescriptor());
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
         WebsocketColorRule[] websocketColorRules = new WebsocketColorRule[]{
            new WebsocketColorRule(ThresholdOperator.GTE, 20.0, 11141290),
            new WebsocketColorRule(ThresholdOperator.GTE, 10.0, 16733695),
            new WebsocketColorRule(ThresholdOperator.GTE, 6.0, 11141120),
            new WebsocketColorRule(ThresholdOperator.GTE, 4.0, 16733525),
            new WebsocketColorRule(ThresholdOperator.GTE, 2.0, 16755200),
            new WebsocketColorRule(ThresholdOperator.GTE, 1.4, 16777045),
            new WebsocketColorRule(ThresholdOperator.GTE, 1.0, 43520),
            new WebsocketColorRule(ThresholdOperator.GTE, 0.6, 5635925),
            new WebsocketColorRule(ThresholdOperator.GTE, 0.2, 16777215)
         };
         this.bblrColors = new WebsocketColorConfig(11184810, CollectionsKt.listOf(websocketColorRules));
      } else {
         this.bblrColors = bblrColors;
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
         WebsocketColorRule[] websocketColorRules = new WebsocketColorRule[]{
            new WebsocketColorRule(ThresholdOperator.GTE, 50000.0, 11141290),
            new WebsocketColorRule(ThresholdOperator.GTE, 25000.0, 16733695),
            new WebsocketColorRule(ThresholdOperator.GTE, 12500.0, 11141120),
            new WebsocketColorRule(ThresholdOperator.GTE, 7500.0, 16733525),
            new WebsocketColorRule(ThresholdOperator.GTE, 3750.0, 16755200),
            new WebsocketColorRule(ThresholdOperator.GTE, 2500.0, 16777045),
            new WebsocketColorRule(ThresholdOperator.GTE, 1250.0, 43520),
            new WebsocketColorRule(ThresholdOperator.GTE, 500.0, 5635925),
            new WebsocketColorRule(ThresholdOperator.GTE, 250.0, 16777215)
         };
         this.bedsColors = new WebsocketColorConfig(11184810, CollectionsKt.listOf(websocketColorRules));
      } else {
         this.bedsColors = bedsColors;
      }

      if ((mask & 512) == 0) {
         WebsocketColorRule[] websocketColorRules = new WebsocketColorRule[]{
            new WebsocketColorRule(ThresholdOperator.GTE, 100000.0, 11141290),
            new WebsocketColorRule(ThresholdOperator.GTE, 50000.0, 16733695),
            new WebsocketColorRule(ThresholdOperator.GTE, 25000.0, 11141120),
            new WebsocketColorRule(ThresholdOperator.GTE, 15000.0, 16733525),
            new WebsocketColorRule(ThresholdOperator.GTE, 7500.0, 16755200),
            new WebsocketColorRule(ThresholdOperator.GTE, 5000.0, 16777045),
            new WebsocketColorRule(ThresholdOperator.GTE, 2500.0, 43520),
            new WebsocketColorRule(ThresholdOperator.GTE, 1000.0, 5635925),
            new WebsocketColorRule(ThresholdOperator.GTE, 500.0, 16777215)
         };
         this.finalsColors = new WebsocketColorConfig(11184810, CollectionsKt.listOf(websocketColorRules));
      } else {
         this.finalsColors = finalsColors;
      }

      if ((mask & 1024) == 0) {
         this.fkdrColors = DefaultColorConfigs.getDefaultKdrColors();
      } else {
         this.fkdrColors = fkdrColors;
      }
   }

   public WebsocketBedwarsColumns() {
      this(null, null, null, null, null, null, null, null, null, null, null, 2047, null);
   }
}
