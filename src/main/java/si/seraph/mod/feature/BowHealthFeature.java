package si.seraph.mod.feature;

import java.util.Arrays;
import java.util.NoSuchElementException;

import kotlin.text.MatchResult;
import kotlin.text.Regex;
import net.minecraft.client.entity.EntityPlayerSP;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.network.play.server.S02PacketChat;
import net.minecraft.util.ChatComponentText;
import net.minecraft.util.EnumChatFormatting;
import net.minecraft.util.Vec3;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import si.seraph.mod.Seraph;
import si.seraph.mod.config.ThresholdOperator;
import si.seraph.mod.config.WebsocketEnumColourRule;
import si.seraph.mod.event.PacketReceiveEvent;
import si.seraph.mod.event.StopUsingBowEvent;
import si.seraph.mod.event.Subscribe;
import si.seraph.mod.event.WorldUnloadEvent;
import si.seraph.mod.util.ChatUtil;

public final class BowHealthFeature {
   @Nullable
   private Vec3 vec;
   @NotNull
   private final Regex hpMessageRegex = new Regex("^(\\w+) is on .* HP!$");

   @Nullable
   public final Vec3 getVec() {
      return this.vec;
   }

   public final void setVec(@Nullable Vec3 vec) {
      this.vec = vec;
   }

   @NotNull
   public final Regex getHpMessageRegex() {
      return this.hpMessageRegex;
   }

   @Subscribe
   public final void onWorldUnload(@NotNull WorldUnloadEvent event) {
      this.vec = null;
   }

   @Subscribe
   public final void onStopUsingBow(@NotNull StopUsingBowEvent event) {
      this.vec = ChatUtil.getMinecraft().thePlayer.getPositionVector();
   }

   @Subscribe
   public final void onPacketReceive(@NotNull PacketReceiveEvent event) {
      if (event.getPacket() instanceof S02PacketChat
         && ChatUtil.isChatMessage((S02PacketChat)event.getPacket())
         && this.vec != null
         && Seraph.INSTANCE.getGameModeInfo().isOnHypixel()
         && SettingsAccess.settings().isShowDistanceShot()) {
         String message = ChatUtil.getStrippedText(((S02PacketChat)event.getPacket()).getChatComponent());
         MatchResult hpMatch = this.hpMessageRegex.matchEntire(message);
         if (hpMatch != null) {
            MatchResult matchResult = hpMatch;
            String targetName = matchResult.getGroupValues().get(1);
            EntityPlayer playerEntityByName = ChatUtil.getMinecraft().theWorld.getPlayerEntityByName(targetName);
            if (playerEntityByName != null) {
               EntityPlayer entityPlayer = playerEntityByName;
               double distance = entityPlayer.getPositionVector().distanceTo(this.vec);
               event.setCancelled(true);

               for (Object rule : Seraph.INSTANCE.getSettingsView().getDistanceShotColour()) {
                  WebsocketEnumColourRule candidateRule = (WebsocketEnumColourRule)rule;
                  if (candidateRule.getOp() == ThresholdOperator.GTE && distance > candidateRule.getCondition()
                     || candidateRule.getOp() == ThresholdOperator.LTE && distance < candidateRule.getCondition()) {
                     WebsocketEnumColourRule websocketEnumColourRule = (WebsocketEnumColourRule)rule;
                     StringBuilder stringBuilder = new StringBuilder();
                     stringBuilder.append(EnumChatFormatting.getValueByName(websocketEnumColourRule.getColor()));
                     stringBuilder.append("(%.1f blocks)");
                     String distanceFormat = stringBuilder.toString();
                     EntityPlayerSP thePlayer = ChatUtil.getMinecraft().thePlayer;
                     stringBuilder = new StringBuilder();
                     EntityPlayerSP entityPlayerSP = thePlayer;
                     stringBuilder.append(((S02PacketChat)event.getPacket()).getChatComponent().getFormattedText());
                     String suffixFormat = "" + ' ' + EnumChatFormatting.RESET + distanceFormat;
                     Object[] formatArgs = new Object[]{distance};
                     stringBuilder.append(String.format(suffixFormat, Arrays.copyOf(formatArgs, formatArgs.length)));
                     String fullMessage = stringBuilder.toString();
                     entityPlayerSP.addChatMessage(new ChatComponentText(fullMessage));
                     return;
                  }
               }

               throw new NoSuchElementException("Collection contains no element matching the predicate.");
            }
         }
      }
   }
}
