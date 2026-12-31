package si.seraph.mod.feature;

import kotlin.jvm.internal.Intrinsics;
import net.minecraft.init.Items;
import net.minecraft.item.ItemStack;
import org.jetbrains.annotations.NotNull;

import si.seraph.mod.event.DropItemEvent;
import si.seraph.mod.event.Subscribe;
import si.seraph.mod.util.ChatUtil;

public final class BowDropProtectionFeature {
   @Subscribe
   public final void onDropItem(@NotNull DropItemEvent event) {
      if (SettingsAccess.settings().isBlockDropProtection()) {
         ItemStack heldItem = ChatUtil.getMinecraft().thePlayer.getHeldItem();
         if (heldItem == null) {
            return;
         }

         ItemStack itemStack = heldItem;
         if (Intrinsics.areEqual(itemStack.getItem(), Items.bow)) {
            event.setCancelled(true);
         }
      }
   }
}
