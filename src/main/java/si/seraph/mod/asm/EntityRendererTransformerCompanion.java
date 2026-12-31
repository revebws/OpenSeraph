package si.seraph.mod.asm;

import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;

import si.seraph.mod.Seraph;
import si.seraph.mod.event.RenderTickPostEvent;
import si.seraph.mod.event.RenderTickPreEvent;

public final class EntityRendererTransformerCompanion {
   private EntityRendererTransformerCompanion() {
   }

   @JvmStatic
   public final void preRenderTick() {
      Seraph.INSTANCE.getEventBus().post(RenderTickPreEvent.INSTANCE);
   }

   @JvmStatic
   public final void postRenderTick() {
      Seraph.INSTANCE.getEventBus().post(RenderTickPostEvent.INSTANCE);
   }

   public EntityRendererTransformerCompanion(DefaultConstructorMarker defaultConstructorMarker) {
      this();
   }
}
