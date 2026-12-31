package si.seraph.mod.overlay;

import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.DefaultConstructorMarker;
import net.minecraft.util.EnumChatFormatting;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import si.seraph.mod.api.HypixelData;
import si.seraph.mod.overlay.hud.OverlayGameMode;
import si.seraph.mod.rule.ValueNode;
import si.seraph.mod.util.AsyncState;
import si.seraph.mod.util.AsyncStates;
import si.seraph.mod.util.BedwarsPrestige;
import si.seraph.mod.util.BedwarsPrestigeCompanion;
import si.seraph.mod.util.Done;
import si.seraph.mod.util.Error;
import si.seraph.mod.util.Loading;

public final class StarsColumn implements OverlayColumn, ValueNode {
   @NotNull
   @Override
   public String getLabel() {
      return "Stars";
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
            overlayCell = hypixelData != null
               ? new TextCell(
                  BedwarsPrestigeCompanion.formatWithSchemeDefault(
                     BedwarsPrestige.Companion, hypixelData.getStars(), hypixelData.getActivePrestige(), hypixelData.getActiveStar(), null, 8, null
                  ),
                  0,
                  2,
                  null
               )
               : new TextCell("-", 0, 2, null);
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

   @Nullable
   @Override
   public Double getNumericValue(@NotNull PlayerData player) {
      AsyncState asyncState = player.getHypixelData();
      AsyncState starsState;
      if (asyncState instanceof Done) {
         HypixelData hypixelData = (HypixelData)((Done)asyncState).getValue();
         Double stars = hypixelData != null ? (double)hypixelData.getStars() : null;
         starsState = new Done<>(stars);
      } else if (asyncState instanceof Loading) {
         starsState = Loading.INSTANCE;
      } else {
         if (!(asyncState instanceof Error)) {
            throw new NoWhenBranchMatchedException();
         }

         starsState = new Error(((Error)asyncState).getError());
      }

      return (Double)AsyncStates.getOrNull(starsState);
   }
}
