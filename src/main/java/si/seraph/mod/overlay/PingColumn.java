package si.seraph.mod.overlay;

import kotlin.NoWhenBranchMatchedException;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import si.seraph.mod.api.Data;
import si.seraph.mod.api.PingData;
import si.seraph.mod.api.SeraphPingData;
import si.seraph.mod.overlay.hud.OverlayGameMode;
import si.seraph.mod.rule.ValueNode;
import si.seraph.mod.util.AsyncState;
import si.seraph.mod.util.AsyncStates;
import si.seraph.mod.util.Done;
import si.seraph.mod.util.Error;
import si.seraph.mod.util.Loading;

public final class PingColumn implements OverlayColumn, ValueNode {
   @NotNull
   @Override
   public String getLabel() {
      return "Ping";
   }

   @NotNull
   @Override
   public OverlayCell createCell(@NotNull PlayerData data, @NotNull OverlayGameMode mode) {
      AsyncState asyncState = data.getSeraphPingDataState();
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

         Integer num;
         label30: {
            SeraphPingData seraphPingData = (SeraphPingData)((Done)asyncState).getValue();
            if (seraphPingData != null) {
               Data pingDetails = seraphPingData.getData();
               if (pingDetails != null) {
                  PingData pingData = pingDetails.getToday();
                  if (pingData != null) {
                     num = pingData.getAvg();
                     break label30;
                  }
               }
            }

            num = null;
         }

         if (num == null) {
            overlayCell = new TextCell("-", -5592406);
         } else {
            overlayCell = OverlayColorUtil.formatCellDefault(
               TextCell.overlayColorUtil, num, mode.getOverlayModeSettings().getColors().getPingColors(), null, 4, null
            );
         }
      }

      return overlayCell;
   }

   @Nullable
   @Override
   public Double getNumericValue(@NotNull PlayerData player) {
      AsyncState asyncState = player.getSeraphPingDataState();
      AsyncState pingState;
      if (asyncState instanceof Done) {
         Double averagePing;
         label28: {
            SeraphPingData seraphPingData = (SeraphPingData)((Done)asyncState).getValue();
            if (seraphPingData != null) {
               Data data = seraphPingData.getData();
               if (data != null) {
                  PingData pingData = data.getToday();
                  if (pingData != null) {
                     averagePing = (double)pingData.getAvg();
                     break label28;
                  }
               }
            }

            averagePing = null;
         }

         pingState = new Done<>(averagePing);
      } else if (asyncState instanceof Loading) {
         pingState = Loading.INSTANCE;
      } else {
         if (!(asyncState instanceof Error)) {
            throw new NoWhenBranchMatchedException();
         }

         pingState = new Error(((Error)asyncState).getError());
      }

      return (Double)AsyncStates.getOrNull(pingState);
   }
}
