package si.seraph.mod.overlay;

import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.DefaultConstructorMarker;
import net.minecraft.util.EnumChatFormatting;
import org.jetbrains.annotations.NotNull;

import si.seraph.mod.api.HypixelData;
import si.seraph.mod.overlay.hud.OverlayGameMode;
import si.seraph.mod.util.AsyncState;
import si.seraph.mod.util.Done;
import si.seraph.mod.util.Error;
import si.seraph.mod.util.Loading;

public final class LevelColumn implements OverlayColumn {
   @NotNull
   @Override
   public String getLabel() {
      return "Level";
   }

   @NotNull
   @Override
   public OverlayCell createCell(@NotNull PlayerData data, @NotNull OverlayGameMode mode) {
      OverlayCell overlayCell;
      if (data.isNicked()) {
         StringBuilder stringBuilder = new StringBuilder();
         stringBuilder.append(EnumChatFormatting.DARK_PURPLE);
         stringBuilder.append("[NICK]");
         String nickLabel = stringBuilder.toString();
         Object defaultConstructorMarker = null;
         byte defaultsMask = 2;
         byte color = 0;
         String nickText = nickLabel;
         overlayCell = new TextCell(nickText, color, defaultsMask, (DefaultConstructorMarker)defaultConstructorMarker);
      } else {
         AsyncState asyncState = data.getHypixelData();
         if (asyncState instanceof Done) {
            HypixelData hypixelData = (HypixelData)((Done)asyncState).getValue();
            overlayCell = hypixelData != null ? new TextCell(hypixelData.getFormattedSkywarsLevel(), 0, 2, null) : new TextCell("-", 0, 2, null);
         } else if (asyncState instanceof Error) {
            ((Error)asyncState).getError();
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(EnumChatFormatting.RED);
            stringBuilder.append("[ERR]");
            String errorLabel = stringBuilder.toString();
            Object defaultConstructorMarker = null;
            byte errorDefaultsMask = 2;
            byte color = 0;
            String errorText = errorLabel;
            overlayCell = new TextCell(errorText, color, errorDefaultsMask, (DefaultConstructorMarker)defaultConstructorMarker);
         } else {
            if (!(asyncState instanceof Loading)) {
               throw new NoWhenBranchMatchedException();
            }

            overlayCell = new EmptyCell(0, 1, null);
         }
      }

      return overlayCell;
   }
}
