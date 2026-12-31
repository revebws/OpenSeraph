package si.seraph.mod.event;

import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.ItemStack;
import org.jetbrains.annotations.NotNull;

public final class ItemChangeEvent extends Event {
   @NotNull
   private final EntityPlayer player;
   @NotNull
   private final ItemStack item;
   @NotNull
   private final ItemStack newItem;

   public ItemChangeEvent(@NotNull EntityPlayer player, @NotNull ItemStack item, @NotNull ItemStack newItem) {
      super(false, 1, null);
      this.player = player;
      this.item = item;
      this.newItem = newItem;
   }

   @NotNull
   public final EntityPlayer getPlayer() {
      return this.player;
   }

   @NotNull
   public final ItemStack getItem() {
      return this.item;
   }

   @NotNull
   public final ItemStack getNewItem() {
      return this.newItem;
   }
}
