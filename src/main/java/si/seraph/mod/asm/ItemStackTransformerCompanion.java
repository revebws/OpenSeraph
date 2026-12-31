package si.seraph.mod.asm;

import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.ItemStack;
import org.jetbrains.annotations.NotNull;

import si.seraph.mod.Seraph;
import si.seraph.mod.event.ItemChangeEvent;

public final class ItemStackTransformerCompanion {
   private ItemStackTransformerCompanion() {
   }

   @JvmStatic
   public final void onItemUseFinish(@NotNull ItemStack newItem, @NotNull ItemStack oldItem, @NotNull EntityPlayer plr) {
      Seraph.INSTANCE.getEventBus().post(new ItemChangeEvent(plr, oldItem, newItem));
   }

   public ItemStackTransformerCompanion(DefaultConstructorMarker defaultConstructorMarker) {
      this();
   }
}
