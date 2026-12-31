package si.seraph.mod.feature;

import java.util.UUID;
import java.util.WeakHashMap;

import com.mojang.authlib.GameProfile;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.event.ClickEvent;
import net.minecraft.event.HoverEvent.Action;
import net.minecraft.event.HoverEvent;
import net.minecraft.util.ChatComponentText;
import net.minecraft.util.ChatStyle;
import net.minecraft.util.EnumChatFormatting;
import net.minecraft.util.IChatComponent;
import org.jetbrains.annotations.NotNull;

import si.seraph.mod.Seraph;
import si.seraph.mod.event.ClientTickEvent;
import si.seraph.mod.event.Subscribe;
import si.seraph.mod.event.WorldUnloadEvent;
import si.seraph.mod.feature.anticheat.AnticheatCheckType;
import si.seraph.mod.feature.anticheat.AnticheatManager;
import si.seraph.mod.plugin.PluginAnticheatRegistry;
import si.seraph.mod.plugin.PluginManager;
import si.seraph.mod.plugin.RegisteredAnticheatCheck;
import si.seraph.mod.util.ChatUtil;
import si.seraph.mod.util.SoundPlayer;
import si.seraph.mod.util.TemplateFormatter;

public final class AnticheatAlertFeature {
   @NotNull
   private final WeakHashMap<EntityPlayer, AnticheatManager> weakHashMap = new WeakHashMap<>();

   @Subscribe
   public final void onClientTick(@NotNull ClientTickEvent event) {
      if (ChatUtil.getMinecraft().thePlayer != null && ChatUtil.getMinecraft().theWorld != null && Seraph.INSTANCE.getGameModeInfo().isInGameOrReplay()) {
         for (EntityPlayer entityPlayer : ChatUtil.getMinecraft().theWorld.playerEntities) {
            if (entityPlayer != null && !Intrinsics.areEqual(entityPlayer, ChatUtil.getMinecraft().thePlayer) && !this.isIgnoredNpc(entityPlayer)) {
               WeakHashMap weakHashMap = this.weakHashMap;
               Function1 createManager = entityPlayerx -> new AnticheatManager();
               AnticheatManager anticheatManager = (AnticheatManager)weakHashMap.computeIfAbsent(entityPlayer, key -> (AnticheatManager)createManager.invoke(key));
               anticheatManager.update(entityPlayer);

               for (AnticheatCheckType anticheatCheckType : AnticheatCheckType.getEnumEntries()) {
                  if (anticheatManager.isFlagged(anticheatCheckType)) {
                     sendFlagAlert$default(this, entityPlayer, anticheatCheckType.getDisplayName(), anticheatCheckType.getBlacklistCode(), null, 8, null);
                     anticheatManager.reset(anticheatCheckType);
                     if (anticheatCheckType == AnticheatCheckType.AUTO_BLOCK) {
                        anticheatManager.setAutoBlockFlagged(true);
                        Seraph.INSTANCE.getOverlayManager().flagAutoblock(entityPlayer.getGameProfile().getName());
                     }

                     PluginManager pluginManager = PluginManager.INSTANCE;
                     Object[] args = new Object[]{
                        entityPlayer.getGameProfile().getId().toString(), anticheatCheckType.getFlagId(), anticheatCheckType.getDisplayName()
                     };
                     pluginManager.fire("anticheatFlag", args);
                  }
               }

               for (RegisteredAnticheatCheck registeredAnticheatCheck : PluginAnticheatRegistry.INSTANCE.entries()) {
                  if (anticheatManager.isPluginCheckFlagged(registeredAnticheatCheck.getId())) {
                     sendFlagAlert$default(this, entityPlayer, registeredAnticheatCheck.getUserFriendlyName(), registeredAnticheatCheck.getBlacklistCode(), null, 8, null);
                     anticheatManager.resetPluginCheck(registeredAnticheatCheck.getId());
                     PluginManager pluginManager = PluginManager.INSTANCE;
                     Object[] args = new Object[]{
                        entityPlayer.getGameProfile().getId().toString(), registeredAnticheatCheck.getId(), registeredAnticheatCheck.getUserFriendlyName()
                     };
                     pluginManager.fire("anticheatFlag", args);
                  }
               }
            }
         }
      }
   }

   public final boolean isIgnoredNpc(@NotNull EntityPlayer player) {
      return Seraph.INSTANCE.getSettingsView().isAnticheatIgnoreNpcs() && ChatUtil.isNpc(player);
   }

   @Subscribe
   public final void onWorldUnload(@NotNull WorldUnloadEvent event) {
      this.weakHashMap.clear();
   }

   private final void sendFlagAlert(EntityPlayer entityPlayer, String flagName, String blacklistCode, IChatComponent iChatComponent) {
      if (!ChatUtil.isTeammate(entityPlayer.getName())) {
         TemplateFormatter templateFormatter = TemplateFormatter.INSTANCE;
         String anticheatFlagMessage = Seraph.INSTANCE.getSettingsView().getAnticheatFlagMessage();
         Pair[] pairs = new Pair[]{
            TuplesKt.to("player", entityPlayer.getDisplayName().getFormattedText()),
            TuplesKt.to("flag", EnumChatFormatting.AQUA + flagName + EnumChatFormatting.RESET + EnumChatFormatting.WHITE)
         };
         String alertText = templateFormatter.render(anticheatFlagMessage, MapsKt.mapOf(pairs)).getResult();
         GameProfile flaggedProfile = entityPlayer.getGameProfile();
         if (flaggedProfile != null) {
            GameProfile gameProfile = flaggedProfile;
            String textWithoutFormattingCodes = EnumChatFormatting.getTextWithoutFormattingCodes(gameProfile.getName());
            UUID uUID = gameProfile.getId();
            IChatComponent reportButton = new ChatComponentText(" §4§l[WDR] ")
               .setChatStyle(
                  new ChatStyle()
                     .setChatHoverEvent(new HoverEvent(Action.SHOW_TEXT, new ChatComponentText("§cClick to report to Seraph and Hypixel §l")))
                     .setChatClickEvent(new ClickEvent(net.minecraft.event.ClickEvent.Action.RUN_COMMAND, "/seraph fastreport " + uUID + ' ' + flagName))
               );
            IChatComponent nickReportButton = new ChatComponentText(" §4§l[WDR] ")
               .setChatStyle(
                  new ChatStyle()
                     .setChatHoverEvent(new HoverEvent(Action.SHOW_TEXT, new ChatComponentText("§cClick to report nick Hypixel §l")))
                     .setChatClickEvent(new ClickEvent(net.minecraft.event.ClickEvent.Action.RUN_COMMAND, "/seraph fastreport " + textWithoutFormattingCodes + " -nick"))
               );
            IChatComponent blacklistButton = new ChatComponentText(" §c§l[BLACKLIST]")
               .setChatStyle(
                  new ChatStyle()
                     .setChatHoverEvent(new HoverEvent(Action.SHOW_TEXT, new ChatComponentText("§cReport directly to Seraph§l")))
                     .setChatClickEvent(
                        new ClickEvent(net.minecraft.event.ClickEvent.Action.RUN_COMMAND, "/seraph blacklist " + uUID + ' ' + blacklistCode + ' ' + flagName)
                     )
               );
            ChatComponentText chatComponentText = new ChatComponentText(alertText);
            if (iChatComponent != null) {
               chatComponentText.appendSibling(new ChatComponentText(" ")).appendSibling(iChatComponent);
            }

            if (uUID.version() == 4) {
               if (blacklistCode != null) {
                  chatComponentText.appendSibling(blacklistButton);
               }

               IChatComponent appendedReport = chatComponentText.appendSibling(reportButton);
            } else {
               IChatComponent appendedNickReport = chatComponentText.appendSibling(nickReportButton);
            }

            ChatUtil.sendComponent(chatComponentText);
            if (Seraph.INSTANCE.getSettingsView().isAnticheatFlagPlaySound()) {
               SoundPlayer.play$default(SoundPlayer.INSTANCE, Seraph.INSTANCE.getSettingsView().getAnticheatFlagSound(), 0.0F, 0.0F, 6, null);
            }
         }
      }
   }

   static void sendFlagAlert$default(
      AnticheatAlertFeature anticheatAlertFeature, EntityPlayer entityPlayer, String flagName, String blacklistCode, IChatComponent iChatComponent, int mask, Object unused
   ) {
      if ((mask & 8) != 0) {
         iChatComponent = null;
      }

      anticheatAlertFeature.sendFlagAlert(entityPlayer, flagName, blacklistCode, iChatComponent);
   }
}
