package si.seraph.mod.plugin;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

import com.mojang.authlib.GameProfile;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import net.minecraft.client.entity.EntityPlayerSP;
import net.minecraft.client.multiplayer.PlayerControllerMP;
import net.minecraft.entity.player.InventoryPlayer;
import net.minecraft.item.ItemStack;
import net.minecraft.util.FoodStats;
import net.minecraft.util.IChatComponent;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import si.seraph.mod.util.ChatUtil;

public final class PluginPlayerApi {
   @NotNull
   private final PluginModule pluginContext;

   public PluginPlayerApi(@NotNull PluginModule pluginContext) {
      this.pluginContext = pluginContext;
   }

   private final boolean canControlPlayer() {
      return PluginContext.INSTANCE.isAllowed(this.pluginContext.getModuleName(), "player");
   }

   @NotNull
   public final String getName() {
      EntityPlayerSP entityPlayerSP = ChatUtil.getMinecraft().thePlayer;
      if (entityPlayerSP != null) {
         GameProfile gameProfile = entityPlayerSP.getGameProfile();
         if (gameProfile != null) {
            String gameProfileName = gameProfile.getName();
            if (gameProfileName != null) {
               return gameProfileName;
            }
         }
      }

      return "";
   }

   @NotNull
   public final String getDisplayName() {
      EntityPlayerSP entityPlayerSP = ChatUtil.getMinecraft().thePlayer;
      if (entityPlayerSP != null) {
         IChatComponent iChatComponent = entityPlayerSP.getDisplayName();
         if (iChatComponent != null) {
            String formattedName = ChatUtil.getStrippedText(iChatComponent);
            if (formattedName != null) {
               return formattedName;
            }
         }
      }

      return "";
   }

   @NotNull
   public final String getUUID() {
      EntityPlayerSP entityPlayerSP = ChatUtil.getMinecraft().thePlayer;
      if (entityPlayerSP != null) {
         GameProfile gameProfile = entityPlayerSP.getGameProfile();
         if (gameProfile != null) {
            UUID uUID = gameProfile.getId();
            if (uUID != null) {
               String uuidString = uUID.toString();
               if (uuidString != null) {
                  return uuidString;
               }
            }
         }
      }

      return "";
   }

   public final float getHealth() {
      EntityPlayerSP entityPlayerSP = ChatUtil.getMinecraft().thePlayer;
      return entityPlayerSP != null ? entityPlayerSP.getHealth() : 0.0F;
   }

   public final float getMaxHealth() {
      EntityPlayerSP entityPlayerSP = ChatUtil.getMinecraft().thePlayer;
      return entityPlayerSP != null ? entityPlayerSP.getMaxHealth() : 0.0F;
   }

   public final int getFoodLevel() {
      EntityPlayerSP entityPlayerSP = ChatUtil.getMinecraft().thePlayer;
      if (entityPlayerSP != null) {
         FoodStats foodStats = entityPlayerSP.getFoodStats();
         if (foodStats != null) {
            return foodStats.getFoodLevel();
         }
      }

      return 0;
   }

   public final int getAir() {
      EntityPlayerSP entityPlayerSP = ChatUtil.getMinecraft().thePlayer;
      return entityPlayerSP != null ? entityPlayerSP.getAir() : 300;
   }

   public final float getExperienceProgress() {
      EntityPlayerSP entityPlayerSP = ChatUtil.getMinecraft().thePlayer;
      return entityPlayerSP != null ? entityPlayerSP.experience : 0.0F;
   }

   public final int getExperienceLevel() {
      EntityPlayerSP entityPlayerSP = ChatUtil.getMinecraft().thePlayer;
      return entityPlayerSP != null ? entityPlayerSP.experienceLevel : 0;
   }

   public final double getPosX() {
      EntityPlayerSP entityPlayerSP = ChatUtil.getMinecraft().thePlayer;
      return entityPlayerSP != null ? entityPlayerSP.posX : 0.0;
   }

   public final double getPosY() {
      EntityPlayerSP entityPlayerSP = ChatUtil.getMinecraft().thePlayer;
      return entityPlayerSP != null ? entityPlayerSP.posY : 0.0;
   }

   public final double getPosZ() {
      EntityPlayerSP entityPlayerSP = ChatUtil.getMinecraft().thePlayer;
      return entityPlayerSP != null ? entityPlayerSP.posZ : 0.0;
   }

   public final boolean isSprinting() {
      EntityPlayerSP entityPlayerSP = ChatUtil.getMinecraft().thePlayer;
      return entityPlayerSP != null && entityPlayerSP.isSprinting();
   }

   public final boolean isSneaking() {
      EntityPlayerSP entityPlayerSP = ChatUtil.getMinecraft().thePlayer;
      return entityPlayerSP != null && entityPlayerSP.isSneaking();
   }

   public final boolean isOnGround() {
      EntityPlayerSP entityPlayerSP = ChatUtil.getMinecraft().thePlayer;
      return entityPlayerSP != null && entityPlayerSP.onGround;
   }

   public final boolean isBlocking() {
      EntityPlayerSP entityPlayerSP = ChatUtil.getMinecraft().thePlayer;
      return entityPlayerSP != null && entityPlayerSP.isBlocking();
   }

   public final void swingItem() {
      if (this.canControlPlayer()) {
         EntityPlayerSP entityPlayerSP = ChatUtil.getMinecraft().thePlayer;
         if (entityPlayerSP != null) {
            entityPlayerSP.swingItem();
         }
      }
   }

   public final void respawn() {
      if (this.canControlPlayer()) {
         EntityPlayerSP entityPlayerSP = ChatUtil.getMinecraft().thePlayer;
         if (entityPlayerSP != null) {
            entityPlayerSP.respawnPlayer();
         }
      }
   }

   @Nullable
   public final InventoryPlayer getInventory() {
      EntityPlayerSP entityPlayerSP = ChatUtil.getMinecraft().thePlayer;
      return entityPlayerSP != null ? entityPlayerSP.inventory : null;
   }

   @NotNull
   public final String getCurrentItemName() {
      EntityPlayerSP entityPlayerSP = ChatUtil.getMinecraft().thePlayer;
      if (entityPlayerSP != null) {
         ItemStack itemStack = entityPlayerSP.getHeldItem();
         if (itemStack != null) {
            String displayName = itemStack.getDisplayName();
            if (displayName != null) {
               return displayName;
            }
         }
      }

      return "Air";
   }

   public final int getHeldItemSlot() {
      EntityPlayerSP entityPlayerSP = ChatUtil.getMinecraft().thePlayer;
      return entityPlayerSP != null && entityPlayerSP.inventory != null ? entityPlayerSP.inventory.currentItem : 0;
   }

   public final void setHeldItemSlot(int currentItem) {
      if ((0 <= currentItem && currentItem < 9) && this.canControlPlayer()) {
         EntityPlayerSP entityPlayerSP = ChatUtil.getMinecraft().thePlayer;
         if (entityPlayerSP != null && entityPlayerSP.inventory != null) {
            entityPlayerSP.inventory.currentItem = currentItem;
         }
      }
   }

   @NotNull
   public final List<ItemStackData> getArmorItems() {
      EntityPlayerSP entityPlayerSP = ChatUtil.getMinecraft().thePlayer;
      if (entityPlayerSP != null && entityPlayerSP.inventory != null) {
         InventoryPlayer inventoryPlayer = entityPlayerSP.inventory;
         List armorItems = new ArrayList();
         ItemStack[] itemStacks = inventoryPlayer.armorInventory;
         int slot = 0;

         for (int j = itemStacks.length; slot < j; slot++) {
            ItemStack itemStack = itemStacks[slot];
            if (itemStack != null) {
               armorItems.add(new ItemStackData(slot, itemStack.getDisplayName(), itemStack.stackSize, itemStack.getMaxStackSize(), itemStack.getUnlocalizedName()));
            }
         }

         return armorItems;
      } else {
         return CollectionsKt.emptyList();
      }
   }

   @Nullable
   public final ItemStackData getItemInSlot(int slot) {
      EntityPlayerSP entityPlayerSP = ChatUtil.getMinecraft().thePlayer;
      if (entityPlayerSP != null && entityPlayerSP.inventory != null && entityPlayerSP.inventory.mainInventory != null) {
         ItemStack slotStack = ArraysKt.getOrNull(entityPlayerSP.inventory.mainInventory, slot);
         if (slotStack != null) {
            ItemStack itemStack = slotStack;
            return new ItemStackData(slot, itemStack.getDisplayName(), itemStack.stackSize, itemStack.getMaxStackSize(), itemStack.getUnlocalizedName());
         }
      }

      return null;
   }

   public final boolean isSlotEmpty(int slot) {
      return this.getItemInSlot(slot) == null;
   }

   public final void clickWindow(int slotId, int clickedButton, int mode) {
      if (this.canControlPlayer()) {
         EntityPlayerSP thePlayer = ChatUtil.getMinecraft().thePlayer;
         if (thePlayer != null) {
            EntityPlayerSP entityPlayerSP = thePlayer;
            int windowId = entityPlayerSP.openContainer != null ? entityPlayerSP.openContainer.windowId : 0;
            ChatUtil.getMinecraft().addScheduledTask(() -> {
               PlayerControllerMP playerControllerMP = ChatUtil.getMinecraft().playerController;
               if (playerControllerMP != null) {
                  playerControllerMP.windowClick(windowId, slotId, clickedButton, mode, entityPlayerSP);
               }
            });
         }
      }
   }

   public final void closeContainer() {
      if (this.canControlPlayer()) {
         ChatUtil.getMinecraft().addScheduledTask(() -> {
            EntityPlayerSP entityPlayerSP = ChatUtil.getMinecraft().thePlayer;
            if (entityPlayerSP != null) {
               entityPlayerSP.closeScreen();
            }
         });
      }
   }

   public final void dropHeldItem(boolean dropAll) {
      if (this.canControlPlayer()) {
         ChatUtil.getMinecraft().addScheduledTask(() -> {
            EntityPlayerSP entityPlayerSP = ChatUtil.getMinecraft().thePlayer;
            if (entityPlayerSP != null) {
               entityPlayerSP.dropOneItem(dropAll);
            }
         });
      }
   }

   @NotNull
   public final List<ItemStackData> getInventoryItems() {
      EntityPlayerSP entityPlayerSP = ChatUtil.getMinecraft().thePlayer;
      if (entityPlayerSP != null && entityPlayerSP.inventory != null) {
         InventoryPlayer inventoryPlayer = entityPlayerSP.inventory;
         List items = new ArrayList();
         ItemStack[] itemStacks = inventoryPlayer.mainInventory;
         int slot = 0;

         for (int j = itemStacks.length; slot < j; slot++) {
            ItemStack itemStack = itemStacks[slot];
            if (itemStack != null) {
               items.add(new ItemStackData(slot, itemStack.getDisplayName(), itemStack.stackSize, itemStack.getMaxStackSize(), itemStack.getUnlocalizedName()));
            }
         }

         return items;
      } else {
         return CollectionsKt.emptyList();
      }
   }

   public final void lookAt(double x, double y, double z) {
      if (this.canControlPlayer()) {
         EntityPlayerSP thePlayer = ChatUtil.getMinecraft().thePlayer;
         if (thePlayer != null) {
            EntityPlayerSP entityPlayerSP = thePlayer;
            double deltaX = x - entityPlayerSP.posX;
            double deltaY = y - (entityPlayerSP.posY + entityPlayerSP.getEyeHeight());
            double deltaZ = z - entityPlayerSP.posZ;
            double horizontalDistance = Math.sqrt(deltaX * deltaX + deltaZ * deltaZ);
            float rotationYaw = (float)(Math.atan2(deltaZ, deltaX) * 180.0 / Math.PI) - 90.0F;
            float rotationPitch = (float)(-(Math.atan2(deltaY, horizontalDistance) * 180.0 / Math.PI));
            entityPlayerSP.rotationYaw = rotationYaw;
            entityPlayerSP.rotationPitch = rotationPitch;
         }
      }
   }
}
