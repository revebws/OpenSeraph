package si.seraph.mod.event;

import net.minecraft.entity.player.EntityPlayer;
import org.jetbrains.annotations.NotNull;

public final class WindowClickEvent extends Event {
   private int slotId;
   private int mouseButton;
   private int clickMode;
   @NotNull
   private final EntityPlayer entityPlayer;

   public WindowClickEvent(int slotId, int mouseButton, int clickMode, @NotNull EntityPlayer entityPlayer) {
      super(false, 1, null);
      this.slotId = slotId;
      this.mouseButton = mouseButton;
      this.clickMode = clickMode;
      this.entityPlayer = entityPlayer;
   }

   public final int getSlotId() {
      return this.slotId;
   }

   public final void setSlotId(int slotId) {
      this.slotId = slotId;
   }

   public final int getMouseButton() {
      return this.mouseButton;
   }

   public final void setMouseButton(int mouseButton) {
      this.mouseButton = mouseButton;
   }

   public final int getClickMode() {
      return this.clickMode;
   }

   public final void setClickMode(int clickMode) {
      this.clickMode = clickMode;
   }

   @NotNull
   public final EntityPlayer getEntityPlayer() {
      return this.entityPlayer;
   }
}
