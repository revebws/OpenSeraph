package si.seraph.mod.plugin;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.uuid.Uuid;
import net.minecraft.block.Block;
import net.minecraft.block.state.IBlockState;
import net.minecraft.client.entity.EntityPlayerSP;
import net.minecraft.client.multiplayer.WorldClient;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.network.play.client.C02PacketUseEntity.Action;
import net.minecraft.network.play.client.C02PacketUseEntity;
import net.minecraft.util.BlockPos;
import net.minecraft.world.EnumDifficulty;
import net.minecraft.world.storage.WorldInfo;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import si.seraph.mod.api.MojangResponse;
import si.seraph.mod.util.ChatUtil;

public final class PluginWorldApi {
   @NotNull
   private final PluginModule pluginContext;

   public PluginWorldApi(@NotNull PluginModule pluginContext) {
      this.pluginContext = pluginContext;
   }

   private final boolean canInteractWithWorld() {
      return PluginContext.INSTANCE.isAllowed(this.pluginContext.getModuleName(), "world");
   }

   @NotNull
   public final String getName() {
      WorldClient worldClient = ChatUtil.getMinecraft().theWorld;
      if (worldClient != null) {
         WorldInfo worldInfo = worldClient.getWorldInfo();
         if (worldInfo != null) {
            String worldName = worldInfo.getWorldName();
            if (worldName != null) {
               return worldName;
            }
         }
      }

      return "";
   }

   public final long getTime() {
      WorldClient worldClient = ChatUtil.getMinecraft().theWorld;
      return worldClient != null ? worldClient.getWorldTime() : 0L;
   }

   public final boolean isRaining() {
      WorldClient worldClient = ChatUtil.getMinecraft().theWorld;
      if (worldClient != null) {
         WorldInfo worldInfo = worldClient.getWorldInfo();
         if (worldInfo != null) {
            return worldInfo.isRaining();
         }
      }

      return false;
   }

   public final boolean isThundering() {
      WorldClient worldClient = ChatUtil.getMinecraft().theWorld;
      if (worldClient != null) {
         WorldInfo worldInfo = worldClient.getWorldInfo();
         if (worldInfo != null) {
            return worldInfo.isThundering();
         }
      }

      return false;
   }

   @NotNull
   public final String getDifficulty() {
      WorldClient worldClient = ChatUtil.getMinecraft().theWorld;
      if (worldClient != null) {
         EnumDifficulty enumDifficulty = worldClient.getDifficulty();
         if (enumDifficulty != null) {
            String difficultyName = enumDifficulty.name();
            if (difficultyName != null) {
               return difficultyName;
            }
         }
      }

      return "PEACEFUL";
   }

   @NotNull
   public final PluginScoreboardApi getScoreboard() {
      return new PluginScoreboardApi();
   }

   @NotNull
   public final String getBlockAt(double x, double y, double z) {
      Block foundBlock;
      label20: {
         boolean unused = false;
         BlockPos blockPos = new BlockPos(x, y, z);
         WorldClient worldClient = ChatUtil.getMinecraft().theWorld;
         if (worldClient != null) {
            IBlockState iBlockState = worldClient.getBlockState(blockPos);
            if (iBlockState != null) {
               foundBlock = iBlockState.getBlock();
               break label20;
            }
         }

         foundBlock = null;
      }

      Block block = foundBlock;
      if (block != null) {
         String unlocalizedName = block.getUnlocalizedName();
         if (unlocalizedName != null) {
            return unlocalizedName;
         }
      }

      return "minecraft:air";
   }

   @NotNull
   public final String[] getPlayerNames() {
      Collection names = ChatUtil.getOtherPlayerNames();
      return (String[])names.toArray(new String[0]);
   }

   @NotNull
   public final List<MojangResponse> getPlayersInWorld() {
      WorldClient worldClient = ChatUtil.getMinecraft().theWorld;
      List players;
      if (worldClient != null && worldClient.playerEntities != null) {
         Iterable playerEntities = worldClient.playerEntities;
         ArrayList playerList = new ArrayList(CollectionsKt.collectionSizeOrDefault(playerEntities, 10));

         for (Object playerEntity : playerEntities) {
            EntityPlayer entityPlayer = (EntityPlayer)playerEntity;
            playerList.add(new MojangResponse(entityPlayer.getGameProfile().getName(), Uuid.Companion.parse(entityPlayer.getGameProfile().getId().toString())));
         }

         players = playerList;
      } else {
         players = CollectionsKt.emptyList();
      }

      return players;
   }

   @NotNull
   public final List<EntityData> getEntities() {
      WorldClient theWorld = ChatUtil.getMinecraft().theWorld;
      if (theWorld == null) {
         return CollectionsKt.emptyList();
      } else {
         WorldClient worldClient = theWorld;
         Iterable loadedEntityList = worldClient.loadedEntityList;
         ArrayList entityData = new ArrayList(CollectionsKt.collectionSizeOrDefault(loadedEntityList, 10));

         for (Object loadedEntity : loadedEntityList) {
            Entity entity = (Entity)loadedEntity;
            entityData.add(this.toEntityData(entity));
         }

         return entityData;
      }
   }

   @Nullable
   public final EntityData getClosestEntity(double range) {
      EntityPlayerSP thePlayer = ChatUtil.getMinecraft().thePlayer;
      if (thePlayer == null) {
         return null;
      } else {
         EntityPlayerSP entityPlayerSP = thePlayer;
         WorldClient theWorld = ChatUtil.getMinecraft().theWorld;
         if (theWorld == null) {
            return null;
         } else {
            WorldClient worldClient = theWorld;
            Entity entity = null;
            double closestDistanceSq = range * range;

            for (Entity entity1 : worldClient.loadedEntityList) {
               if (!Intrinsics.areEqual(entity1, entityPlayerSP)) {
                  double distanceSqToEntity = entity1.getDistanceSqToEntity(entityPlayerSP);
                  if (distanceSqToEntity < closestDistanceSq) {
                     closestDistanceSq = distanceSqToEntity;
                     entity = entity1;
                  }
               }
            }

            return entity != null ? this.toEntityData(entity) : null;
         }
      }
   }

   @Nullable
   public final EntityData getEntityById(int entityId) {
      WorldClient worldClient = ChatUtil.getMinecraft().theWorld;
      if (worldClient != null) {
         Entity entity1 = worldClient.getEntityByID(entityId);
         if (entity1 != null) {
            Entity entity = entity1;
            return this.toEntityData(entity);
         }
      }

      return null;
   }

   public final void attackEntity(int entityId) {
      if (this.canInteractWithWorld()) {
         EntityPlayerSP thePlayer = ChatUtil.getMinecraft().thePlayer;
         if (thePlayer != null) {
            EntityPlayerSP entityPlayerSP = thePlayer;
            WorldClient worldClient = ChatUtil.getMinecraft().theWorld;
            if (worldClient != null) {
               Entity entity1 = worldClient.getEntityByID(entityId);
               if (entity1 != null) {
                  Entity entity = entity1;
                  entityPlayerSP.sendQueue.addToSendQueue(new C02PacketUseEntity(entity, Action.ATTACK));
                  entityPlayerSP.swingItem();
                  return;
               }
            }
         }
      }
   }

   public final void interactEntity(int entityId) {
      if (this.canInteractWithWorld()) {
         EntityPlayerSP thePlayer = ChatUtil.getMinecraft().thePlayer;
         if (thePlayer != null) {
            EntityPlayerSP entityPlayerSP = thePlayer;
            WorldClient worldClient = ChatUtil.getMinecraft().theWorld;
            if (worldClient != null) {
               Entity entity1 = worldClient.getEntityByID(entityId);
               if (entity1 != null) {
                  Entity entity = entity1;
                  entityPlayerSP.sendQueue.addToSendQueue(new C02PacketUseEntity(entity, Action.INTERACT));
                  return;
               }
            }
         }
      }
   }

   private final EntityData toEntityData(Entity entity) {
      EntityLivingBase entityLivingBase = entity instanceof EntityLivingBase ? (EntityLivingBase)entity : null;
      int entityId = entity.getEntityId();
      String entityName = entity.getName();
      if (entityName == null) {
         entityName = "Unknown";
      }

      String simpleName = entity.getClass().getSimpleName();
      float health = entityLivingBase != null ? entityLivingBase.getHealth() : 0.0F;
      float maxHealth = entityLivingBase != null ? entityLivingBase.getMaxHealth() : 0.0F;
      boolean isDead = entity.isDead;
      float reportedMaxHealth = maxHealth;
      float reportedHealth = health;
      double posZ = entity.posZ;
      double posY = entity.posY;
      double posX = entity.posX;
      String type = simpleName;
      String name = entityName;
      int id = entityId;
      return new EntityData(id, name, type, posX, posY, posZ, reportedHealth, reportedMaxHealth, isDead);
   }
}
