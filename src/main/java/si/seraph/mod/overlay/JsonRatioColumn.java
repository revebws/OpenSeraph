package si.seraph.mod.overlay;

import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.functions.Function1;
import kotlinx.serialization.json.JsonElement;
import kotlinx.serialization.json.JsonElementKt;
import kotlinx.serialization.json.JsonPrimitive;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import si.seraph.mod.Seraph;
import si.seraph.mod.api.HypixelData;
import si.seraph.mod.overlay.hud.OverlayGameMode;
import si.seraph.mod.rule.ValueNode;
import si.seraph.mod.settings.ColorConfig;
import si.seraph.mod.settings.SettingsView;
import si.seraph.mod.util.AsyncState;
import si.seraph.mod.util.Done;
import si.seraph.mod.util.Error;
import si.seraph.mod.util.Loading;

public final class JsonRatioColumn implements OverlayColumn, ValueNode {
   @NotNull
   private final String label;
   @NotNull
   private final String jsonPathNum;
   @NotNull
   private final Number numDefault;
   @NotNull
   private final String jsonPathDen;
   @NotNull
   private final Number denDefault;
   @NotNull
   private final Function1<SettingsView, ColorConfig> colorConfig;

   public JsonRatioColumn(
      @NotNull String label,
      @NotNull String jsonPathNum,
      @NotNull Number numDefault,
      @NotNull String jsonPathDen,
      @NotNull Number denDefault,
      @NotNull Function1<? super SettingsView, ColorConfig> colorConfig
   ) {
      this.label = label;
      this.jsonPathNum = jsonPathNum;
      this.numDefault = numDefault;
      this.jsonPathDen = jsonPathDen;
      this.denDefault = denDefault;
      this.colorConfig = (Function1)colorConfig;
   }

   @NotNull
   @Override
   public String getLabel() {
      return this.label;
   }

   @NotNull
   @Override
   public OverlayCell createCell(@NotNull PlayerData data, @NotNull OverlayGameMode mode) {
      ColorConfig colors = this.colorConfig.invoke(Seraph.INSTANCE.getSettingsView());
      if (data.isNicked()) {
         return TextCell.overlayColorUtil.formatCell(0, colors, it -> "-");
      } else {
         AsyncState asyncState = data.getHypixelData();
         String errorText = "-";
         String loadingText = "...";
         OverlayCell overlayCell;
         if (asyncState instanceof Loading) {
            overlayCell = new TextCell(loadingText, 0, 2, null);
         } else if (asyncState instanceof Error) {
            overlayCell = new TextCell(errorText, -5592406);
         } else {
            if (!(asyncState instanceof Done)) {
               throw new NoWhenBranchMatchedException();
            }

            HypixelData hypixelData = (HypixelData)((Done)asyncState).getValue();
            JsonElement jsonElement = hypixelData == null ? null : hypixelData.findElement(this.jsonPathNum);

            JsonPrimitive jsonPrimitive = jsonElement instanceof JsonPrimitive ? (JsonPrimitive)jsonElement : null;

            Double doubleOrNull = jsonPrimitive == null ? null : JsonElementKt.getDoubleOrNull(jsonPrimitive);

            JsonElement denominatorElement = hypixelData == null ? null : hypixelData.findElement(this.jsonPathDen);

            JsonPrimitive denominatorPrimitive = denominatorElement instanceof JsonPrimitive ? (JsonPrimitive)denominatorElement : null;

            Double denominatorStat = denominatorPrimitive == null ? null : JsonElementKt.getDoubleOrNull(denominatorPrimitive);

            if (doubleOrNull == null && denominatorStat == null) {
               overlayCell = new TextCell("-", -5592406);
            } else {
               double numerator;
               if (doubleOrNull == null) {
                  numerator = this.numDefault.doubleValue();
               } else {
                  numerator = doubleOrNull;
               }

               double denominator;
               if (denominatorStat == null) {
                  denominator = this.denDefault.doubleValue();
               } else {
                  denominator = denominatorStat;
               }

               double divisor = denominator;
               if (denominator == 0.0) {
                  divisor = 1.0;
               }

               overlayCell = OverlayColorUtil.formatCellDefault(TextCell.overlayColorUtil, numerator / divisor, colors, null, 4, null);
            }
         }

         return overlayCell;
      }
   }

   @Nullable
   @Override
   public Double getNumericValue(@NotNull PlayerData player) {
      AsyncState asyncState = player.getHypixelData();
      Double ratio;
      if (asyncState instanceof Loading) {
         ratio = 0.0;
      } else if (asyncState instanceof Error) {
         ratio = null;
      } else {
         if (!(asyncState instanceof Done)) {
            throw new NoWhenBranchMatchedException();
         }

         HypixelData hypixelData = (HypixelData)((Done)asyncState).getValue();
         JsonElement jsonElement = hypixelData == null ? null : hypixelData.findElement(this.jsonPathNum);

         JsonPrimitive jsonPrimitive = jsonElement instanceof JsonPrimitive ? (JsonPrimitive)jsonElement : null;

         double numerator;
         label64: {
            if (jsonPrimitive != null) {
               Double doubleOrNull = JsonElementKt.getDoubleOrNull(jsonPrimitive);
               if (doubleOrNull != null) {
                  numerator = doubleOrNull;
                  break label64;
               }
            }

            numerator = this.numDefault.doubleValue();
         }

         JsonElement denominatorElement = hypixelData == null ? null : hypixelData.findElement(this.jsonPathDen);

         JsonPrimitive denominatorPrimitive = denominatorElement instanceof JsonPrimitive ? (JsonPrimitive)denominatorElement : null;

         double denominator;
         label57: {
            if (denominatorPrimitive != null) {
               Double doubleOrNull = JsonElementKt.getDoubleOrNull(denominatorPrimitive);
               if (doubleOrNull != null) {
                  denominator = doubleOrNull;
                  break label57;
               }
            }

            denominator = this.denDefault.doubleValue();
         }

         double divisor = denominator;
         if (denominator == 0.0) {
            divisor = 1.0;
         }

         ratio = numerator / divisor;
      }

      return ratio;
   }
}
