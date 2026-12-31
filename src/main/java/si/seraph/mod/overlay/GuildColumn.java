package si.seraph.mod.overlay;

import kotlin.NoWhenBranchMatchedException;
import org.jetbrains.annotations.NotNull;

import si.seraph.mod.api.GuildResponse;
import si.seraph.mod.overlay.hud.OverlayGameMode;
import si.seraph.mod.util.AsyncState;
import si.seraph.mod.util.AsyncStates;
import si.seraph.mod.util.Done;
import si.seraph.mod.util.Error;
import si.seraph.mod.util.Loading;

public final class GuildColumn implements OverlayColumn {
   @NotNull
   @Override
   public String getLabel() {
      return "Guild";
   }

   @NotNull
   @Override
   public OverlayCell createCell(@NotNull PlayerData data, @NotNull OverlayGameMode mode) {
      GuildResponse loadedGuild = AsyncStates.getOrNull(data.getGuildData());
      if (loadedGuild != null) {
         GuildResponse guildResponse = loadedGuild;
         new TextCell(guildResponse.getEnumChatFormatting() + guildResponse.getTag(), 0, 2, null);
      } else {
         new EmptyCell(0, 1, null);
      }

      AsyncState asyncState = data.getGuildData();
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

         GuildResponse guild = (GuildResponse)((Done)asyncState).getValue();
         overlayCell = guild != null
            ? new TextCell(guild.getEnumChatFormatting() + guild.getTag(), 0, 2, null)
            : new EmptyCell(0, 1, null);
      }

      return overlayCell;
   }
}
