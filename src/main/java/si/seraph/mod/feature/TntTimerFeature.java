package si.seraph.mod.feature;

import java.util.Arrays;
import java.util.UUID;

import net.minecraft.client.entity.EntityPlayerSP;
import net.minecraft.client.gui.ScaledResolution;
import net.minecraft.client.multiplayer.WorldClient;
import net.minecraft.entity.Entity;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.network.Packet;
import net.minecraft.network.play.client.C02PacketUseEntity.Action;
import net.minecraft.network.play.client.C02PacketUseEntity;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import si.seraph.mod.Seraph;
import si.seraph.mod.event.ClientTickEvent;
import si.seraph.mod.event.PacketQueueEvent;
import si.seraph.mod.event.RenderTickPostEvent;
import si.seraph.mod.event.Subscribe;
import si.seraph.mod.event.WorldUnloadEvent;
import si.seraph.mod.util.ChatUtil;

public final class TntTimerFeature {
   @Nullable
   private UUID uuid;
   private float healthDifference;
   private int lastAttackTick;
   private int tickCounter;

   @Subscribe
   public final void onWorldUnload(@NotNull WorldUnloadEvent event) {
      this.uuid = null;
      this.healthDifference = 0.0F;
   }

   @Subscribe
   public final void onPacketQueue(@NotNull PacketQueueEvent event) {
      if (Seraph.INSTANCE.getSettingsView().isTradeIndicator()) {
         Packet packet = event.getPacket();
         C02PacketUseEntity c02PacketUseEntity1 = packet instanceof C02PacketUseEntity ? (C02PacketUseEntity)packet : null;
         if (c02PacketUseEntity1 != null) {
            C02PacketUseEntity c02PacketUseEntity = c02PacketUseEntity1;
            if (c02PacketUseEntity.getAction() == Action.ATTACK) {
               Entity entity = c02PacketUseEntity.getEntityFromWorld(ChatUtil.getMinecraft().theWorld);
               EntityPlayer targetPlayer = entity instanceof EntityPlayer ? (EntityPlayer)entity : null;
               if (targetPlayer != null) {
                  EntityPlayer entityPlayer = targetPlayer;
                  this.uuid = entityPlayer.getUniqueID();
                  this.lastAttackTick = this.tickCounter;
               }
            }
         }
      }
   }

   @Subscribe
   public final void onClientTick(@NotNull ClientTickEvent event) {
      if (Seraph.INSTANCE.getSettingsView().isTradeIndicator()) {
         int previousTick = this.tickCounter++;
         if (this.tickCounter - this.lastAttackTick > 60) {
            this.uuid = null;
         } else if (this.uuid != null) {
            UUID uUID = this.uuid;
            EntityPlayerSP thePlayer = ChatUtil.getMinecraft().thePlayer;
            if (thePlayer != null) {
               EntityPlayerSP entityPlayerSP = thePlayer;
               WorldClient worldClient = ChatUtil.getMinecraft().theWorld;
               if (worldClient != null) {
                  EntityPlayer playerEntityByUUID = worldClient.getPlayerEntityByUUID(uUID);
                  if (playerEntityByUUID != null) {
                     EntityPlayer entityPlayer = playerEntityByUUID;
                     float ownHealth = entityPlayerSP.getHealth() + entityPlayerSP.getAbsorptionAmount();
                     float targetHealth = entityPlayer.getHealth() + entityPlayer.getAbsorptionAmount();
                     if (targetHealth <= 0.0F) {
                        this.uuid = null;
                        return;
                     }

                     this.healthDifference = ownHealth - targetHealth;
                     return;
                  }
               }
            }
         }
      }
   }

   @Subscribe
   public final void onRenderTick(@NotNull RenderTickPostEvent event) {
      if (Seraph.INSTANCE.getSettingsView().isTradeIndicator()) {
         if (this.uuid != null && this.healthDifference != 0.0F) {
            if (ChatUtil.getMinecraft().thePlayer != null) {
               if (ChatUtil.getMinecraft().currentScreen == null) {
                  ScaledResolution scaledResolution = new ScaledResolution(ChatUtil.getMinecraft());
                  int centerX = scaledResolution.getScaledWidth() / 2;
                  int textY = scaledResolution.getScaledHeight() / 2 + 12;
                  String sign = this.healthDifference > 0.0F ? "+" : "";
                  StringBuilder stringBuilder = new StringBuilder().append(sign);
                  String healthFormat = "%.1f";
                  Object[] formatArgs = new Object[]{this.healthDifference};
                  String text = stringBuilder.append(String.format(healthFormat, Arrays.copyOf(formatArgs, formatArgs.length))).toString();
                  int color = this.healthDifference > 0.0F ? -11141291 : -43691;
                  int stringWidth = ChatUtil.getMinecraft().fontRendererObj.getStringWidth(text);
                  ChatUtil.getMinecraft().fontRendererObj.drawStringWithShadow(text, centerX - stringWidth / 2, textY, color);
               }
            }
         }
      }
   }
}
