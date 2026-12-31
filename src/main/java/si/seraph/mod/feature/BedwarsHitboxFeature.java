package si.seraph.mod.feature;

import kotlin.jvm.internal.Intrinsics;
import net.minecraft.client.multiplayer.WorldClient;
import net.minecraft.entity.Entity;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.scoreboard.ScorePlayerTeam;
import net.minecraft.scoreboard.Scoreboard;
import net.minecraft.util.AxisAlignedBB;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import si.seraph.mod.Seraph;
import si.seraph.mod.event.DrawSelectionBoxEvent;
import si.seraph.mod.event.RenderDebugBoundingBoxEvent;
import si.seraph.mod.event.RenderDebugBoundingBoxPostEvent;
import si.seraph.mod.event.Subscribe;
import si.seraph.mod.util.BedwarsTeam;
import si.seraph.mod.util.ChatUtil;

public final class BedwarsHitboxFeature {
   @Nullable
   private Entity entity;
   private static final String EXPAND_EXPRESSION = "expand(...)";

   @Nullable
   public final Entity getEntity() {
      return this.entity;
   }

   public final void setEntity(@Nullable Entity entity) {
      this.entity = entity;
   }

   @Nullable
   public final Integer getTeamColor(@NotNull Entity target) {
      if (!Seraph.INSTANCE.getGameModeInfo().isBedwarsGameStarted() || !Seraph.INSTANCE.getSettingsView().isBedwarsHitboxes()) {
         return null;
      } else if (!(target instanceof EntityPlayer)) {
         return null;
      } else {
         WorldClient worldClient = ChatUtil.getMinecraft().theWorld;
         if (worldClient != null) {
            Scoreboard worldScoreboard = worldClient.getScoreboard();
            if (worldScoreboard != null) {
               Scoreboard scoreboard = worldScoreboard;
               ScorePlayerTeam playersTeam = scoreboard.getPlayersTeam(((EntityPlayer)target).getName());
               if (playersTeam == null) {
                  return null;
               }

               ScorePlayerTeam scorePlayerTeam = playersTeam;
               BedwarsTeam resolvedTeam = BedwarsTeam.Companion.findByPrefix(scorePlayerTeam);
               if (resolvedTeam == null) {
                  return null;
               }

               BedwarsTeam bedwarsTeam = resolvedTeam;
               return bedwarsTeam.getRgbColor() | 0xFF000000;
            }
         }

         return null;
      }
   }

   @Subscribe
   public final void onDrawSelectionBox(@NotNull DrawSelectionBoxEvent event) {
      if (this.entity != null) {
         Entity entity = this.entity;
         Integer teamColor = this.getTeamColor(entity);
         if (teamColor == null) {
            return;
         }

         int color = teamColor;
         event.setRed(color >> 16 & 0xFF);
         event.setGreen(color >> 8 & 0xFF);
         event.setBlue(color & 0xFF);
         event.setAlpha(color >> 24 & 0xFF);
         double collisionBorderSize = entity.getCollisionBorderSize();
         AxisAlignedBB axisAlignedBB = event.getBb().expand(collisionBorderSize, collisionBorderSize, collisionBorderSize);
         Intrinsics.checkNotNullExpressionValue(axisAlignedBB, EXPAND_EXPRESSION);
         event.setBb(axisAlignedBB);
         this.entity = null;
      }
   }

   @Subscribe
   public final void onRenderBoundingBox(@NotNull RenderDebugBoundingBoxEvent event) {
      this.entity = event.getEntity();
   }

   @Subscribe
   public final void onRenderBoundingBoxPost(@NotNull RenderDebugBoundingBoxPostEvent event) {
      this.entity = null;
   }
}
