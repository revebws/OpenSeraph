package si.seraph.mod.event;

import net.minecraft.client.gui.GuiPlayerTabOverlay;
import org.jetbrains.annotations.NotNull;

public final class RenderHudPostEvent extends Event {
   @NotNull
   private final GuiPlayerTabOverlay guiPlayerTabOverlay;

   public RenderHudPostEvent(@NotNull GuiPlayerTabOverlay guiPlayerTabOverlay) {
      super(false, 1, null);
      this.guiPlayerTabOverlay = guiPlayerTabOverlay;
   }

   @NotNull
   public final GuiPlayerTabOverlay getGuiPlayerTabOverlay() {
      return this.guiPlayerTabOverlay;
   }
}
