package si.seraph.mod.feature;

import kotlin.jvm.internal.Intrinsics;
import net.minecraft.init.Items;
import net.minecraft.item.ItemStack;
import net.minecraft.util.EnumChatFormatting;
import org.jetbrains.annotations.NotNull;

import si.seraph.mod.Seraph;
import si.seraph.mod.event.ClientTickEvent;
import si.seraph.mod.event.Subscribe;
import si.seraph.mod.util.ChatUtil;
import si.seraph.mod.util.GameModeInfo;
import si.seraph.mod.util.SoundPlayer;

public final class ArrowWarningFeature {
   private boolean arrowsAvailable;

   public final boolean isArrowsAvailable() {
      return this.arrowsAvailable;
   }

   public final void setArrowsAvailable(boolean arrowsAvailable) {
      this.arrowsAvailable = arrowsAvailable;
   }

   @Subscribe
   public final void onClientTick(@NotNull ClientTickEvent event) {
      if (ChatUtil.getMinecraft().thePlayer == null) {
         ArrowWarningFeature arrowWarningFeature = this;
         arrowWarningFeature.arrowsAvailable = false;
      } else if (GameModeInfo.isInLobby$default(Seraph.INSTANCE.getGameModeInfo(), null, 1, null)) {
         Object[] mainInventory = ChatUtil.getMinecraft().thePlayer.inventory.mainInventory;
         int i = 0;
         int slotCount = mainInventory.length;

         boolean found;
         while (true) {
            if (i >= slotCount) {
               found = false;
               break;
            }

            ItemStack itemStack = (ItemStack)mainInventory[i];
            if (Intrinsics.areEqual(itemStack != null ? itemStack.getItem() : null, Items.arrow)) {
               found = true;
               break;
            }

            i++;
         }

         boolean hasArrows = found;
         Object[] inventorySlots = ChatUtil.getMinecraft().thePlayer.inventory.mainInventory;
         slotCount = 0;
         int inventorySize = inventorySlots.length;

         while (true) {
            if (slotCount >= inventorySize) {
               found = false;
               break;
            }

            ItemStack itemStack = (ItemStack)inventorySlots[slotCount];
            if (Intrinsics.areEqual(itemStack != null ? itemStack.getItem() : null, Items.bow)) {
               found = true;
               break;
            }

            slotCount++;
         }

         if (found) {
            if (!hasArrows && this.arrowsAvailable) {
               if (SettingsAccess.settings().getOutOfArrowsReminderMode().isSound()) {
                  SoundPlayer.INSTANCE.play(SettingsAccess.settings().getOutOfArrowsReminderSound(), 1.0F, 1.0F);
               }

               if (SettingsAccess.settings().getOutOfArrowsReminderMode().isTitle()) {
                  StringBuilder stringBuilder = new StringBuilder();
                  stringBuilder.append(EnumChatFormatting.RED);
                  stringBuilder.append("Warning: Out of Arrows");
                  ChatUtil.showTitle$default(stringBuilder.toString(), "", 20, 0, 0, 24, null);
               }

               if (SettingsAccess.settings().getOutOfArrowsReminderMode().isMessage()) {
                  ChatUtil.sendMessage("Warning: You are out of arrows");
               }
            }

            this.arrowsAvailable = hasArrows;
         }
      }
   }
}
