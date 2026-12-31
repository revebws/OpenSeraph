package si.seraph.mod.feature;

import kotlin.jvm.internal.Intrinsics;
import net.minecraft.inventory.Container;
import net.minecraft.inventory.ContainerChest;
import net.minecraft.inventory.IInventory;
import org.jetbrains.annotations.NotNull;

import si.seraph.mod.Seraph;
import si.seraph.mod.event.Subscribe;
import si.seraph.mod.event.WindowClickEvent;
import si.seraph.mod.util.ChatUtil;

public final class BedwarsShopHelper {
   @NotNull
   public static final BedwarsShopHelper INSTANCE = new BedwarsShopHelper();

   private BedwarsShopHelper() {
   }

   public final boolean isItemShop(@NotNull Container container) {
      if (!(container instanceof ContainerChest)) {
         return false;
      } else {
         IInventory iInventory = ((ContainerChest)container).getLowerChestInventory();
         if (iInventory.getSizeInventory() != 54) {
            return false;
         } else {
            String title = ChatUtil.stripFormatting(iInventory.getDisplayName().getUnformattedText());
            return Intrinsics.areEqual(title, "Quick Buy")
               || Intrinsics.areEqual(title, "Blocks")
               || Intrinsics.areEqual(title, "Melee")
               || Intrinsics.areEqual(title, "Armor")
               || Intrinsics.areEqual(title, "Tools")
               || Intrinsics.areEqual(title, "Ranged")
               || Intrinsics.areEqual(title, "Potions")
               || Intrinsics.areEqual(title, "Utility")
               || Intrinsics.areEqual(title, "Rotating Items");
         }
      }
   }

   public final boolean isUpgradeShop(@NotNull Container container) {
      if (!(container instanceof ContainerChest)) {
         return false;
      } else {
         IInventory iInventory = ((ContainerChest)container).getLowerChestInventory();
         return iInventory.getSizeInventory() == 54 && Intrinsics.areEqual(ChatUtil.stripFormatting(iInventory.getDisplayName().getUnformattedText()), "Upgrades & Traps");
      }
   }

   @Subscribe
   public final void onWindowClick(@NotNull WindowClickEvent event) {
      if (Seraph.INSTANCE.getGameModeInfo().isBedwarsGameStarted() && Seraph.INSTANCE.getSettingsView().isUseMiddleClickInBwGuis()) {
         if ((this.isItemShop(event.getEntityPlayer().openContainer) || this.isUpgradeShop(event.getEntityPlayer().openContainer))
            && event.getClickMode() == 0
            && event.getMouseButton() == 0) {
            event.setClickMode(3);
            event.setMouseButton(2);
         }
      }
   }
}
