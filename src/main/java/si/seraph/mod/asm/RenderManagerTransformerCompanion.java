package si.seraph.mod.asm;

import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import net.minecraft.entity.Entity;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import si.seraph.mod.Seraph;
import si.seraph.mod.event.RenderDebugBoundingBoxEvent;
import si.seraph.mod.event.RenderDebugBoundingBoxPostEvent;
import si.seraph.mod.event.RenderEntityEvent;

public final class RenderManagerTransformerCompanion {
   private RenderManagerTransformerCompanion() {
   }

   @JvmStatic
   @Nullable
   public final Boolean onRenderEntityStatic(@NotNull Entity entity, float partialTicks, boolean hideDebugBox) {
      RenderEntityEvent renderEntityEvent = new RenderEntityEvent(entity, partialTicks, hideDebugBox);
      Seraph.INSTANCE.getEventBus().post(renderEntityEvent);
      return renderEntityEvent.isCancelled() ? null : renderEntityEvent.isHideDebugBox();
   }

   @JvmStatic
   public final void onRenderDebugBoundingBox(@NotNull Entity entity) {
      Seraph.INSTANCE.getEventBus().post(new RenderDebugBoundingBoxEvent(entity));
   }

   @JvmStatic
   public final void onRenderDebugBoundingBoxPost() {
      Seraph.INSTANCE.getEventBus().post(new RenderDebugBoundingBoxPostEvent());
   }

   public RenderManagerTransformerCompanion(DefaultConstructorMarker defaultConstructorMarker) {
      this();
   }
}
