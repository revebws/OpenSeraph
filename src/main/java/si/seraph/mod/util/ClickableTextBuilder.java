package si.seraph.mod.util;

import net.minecraft.event.ClickEvent.Action;
import net.minecraft.event.ClickEvent;
import net.minecraft.event.HoverEvent;
import net.minecraft.util.ChatComponentText;
import net.minecraft.util.ChatStyle;
import net.minecraft.util.IChatComponent;
import org.jetbrains.annotations.NotNull;

public final class ClickableTextBuilder {
   @NotNull
   private final ChatStyle style;

   public ClickableTextBuilder(@NotNull ChatStyle style) {
      this.style = style;
   }

   public final void onClick(@NotNull Action action, @NotNull String value) {
      this.style.setChatClickEvent(new ClickEvent(action, value));
   }

   public final void hoverText(@NotNull String text) {
      this.style.setChatHoverEvent(new HoverEvent(net.minecraft.event.HoverEvent.Action.SHOW_TEXT, new ChatComponentText(text)));
   }

   public final void hoverComponent(@NotNull IChatComponent component) {
      this.style.setChatHoverEvent(new HoverEvent(net.minecraft.event.HoverEvent.Action.SHOW_TEXT, component));
   }
}
