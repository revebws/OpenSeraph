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
import si.seraph.mod.util.AsyncStates;
import si.seraph.mod.util.Done;
import si.seraph.mod.util.Error;
import si.seraph.mod.util.Loading;

public final class JsonPathColumn implements OverlayColumn, ValueNode {
   @NotNull
   private final String label;
   @NotNull
   private final String jsonPath;
   @Nullable
   private final Number defaultStat;
   @NotNull
   private final Function1<SettingsView, ColorConfig> colorConfig;

   public JsonPathColumn(
      @NotNull String label, @NotNull String jsonPath, @Nullable Number defaultStat, @NotNull Function1<? super SettingsView, ColorConfig> colorConfig
   ) {
      this.label = label;
      this.jsonPath = jsonPath;
      this.defaultStat = defaultStat;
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
            JsonElement jsonElement = hypixelData == null ? null : hypixelData.findElement(this.jsonPath);

            JsonPrimitive jsonPrimitive = jsonElement instanceof JsonPrimitive ? (JsonPrimitive)jsonElement : null;

            Double numericValue;
            label42: {
               if (jsonPrimitive != null) {
                  Double parsedNumber = JsonElementKt.getDoubleOrNull(jsonPrimitive);
                  if (parsedNumber != null) {
                     numericValue = parsedNumber;
                     break label42;
                  }
               }

               if (this.defaultStat == null) {
                  Number numberx = this.defaultStat;
                  numericValue = null;
               } else {
                  numericValue = this.defaultStat.doubleValue();
               }
            }

            if (numericValue == null) {
               overlayCell = new TextCell("-", -5592406);
            } else {
               overlayCell = OverlayColorUtil.formatCellDefault(TextCell.overlayColorUtil, numericValue, colors, null, 4, null);
            }
         }

         return overlayCell;
      }
   }

   @Nullable
   @Override
   public Double getNumericValue(@NotNull PlayerData player) {
      AsyncState asyncState = player.getHypixelData();
      Double stat;
      if (asyncState instanceof Loading) {
         stat = 0.0;
      } else {
         if (!(asyncState instanceof Error)) {
            if (asyncState instanceof Done) {
               HypixelData hypixel = (HypixelData)((Done)asyncState).getValue();
               hypixel = AsyncStates.getOrNull(player.getHypixelData());
               if (hypixel != null) {
                  HypixelData hypixelData = hypixel;
                  JsonElement jsonElement = hypixelData.findElement(this.jsonPath);
                  JsonPrimitive jsonPrimitive = jsonElement instanceof JsonPrimitive ? (JsonPrimitive)jsonElement : null;

                  Double parsedNumber = jsonPrimitive == null ? null : JsonElementKt.getDoubleOrNull(jsonPrimitive);

                  if (parsedNumber != null) {
                     stat = parsedNumber;
                  } else if (this.defaultStat == null) {
                     Number numberx = this.defaultStat;
                     stat = null;
                  } else {
                     stat = this.defaultStat.doubleValue();
                  }

                  return stat;
               }

               return null;
            }

            throw new NoWhenBranchMatchedException();
         }

         stat = null;
      }

      return stat;
   }
}
