package si.seraph.mod.asm;

import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import net.minecraft.entity.item.EntityItem;
import org.jetbrains.annotations.NotNull;

import si.seraph.mod.Seraph;
import si.seraph.mod.event.RenderEntityItemEvent;

public final class RenderEntityItemTransformerCompanion {
   private RenderEntityItemTransformerCompanion() {
   }

   @JvmStatic
   public final boolean onRenderEntityItem(@NotNull EntityItem entityItem) {
      RenderEntityItemEvent renderEntityItemEvent = new RenderEntityItemEvent(entityItem);
      Seraph.INSTANCE.getEventBus().post(renderEntityItemEvent);
      return renderEntityItemEvent.isCancelled();
   }

   public RenderEntityItemTransformerCompanion(DefaultConstructorMarker defaultConstructorMarker) {
      this();
   }
}
