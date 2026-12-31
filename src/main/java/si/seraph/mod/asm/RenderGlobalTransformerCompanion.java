package si.seraph.mod.asm;

import java.util.List;

import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import net.minecraft.util.AxisAlignedBB;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import si.seraph.mod.Seraph;
import si.seraph.mod.event.DrawSelectionBoxEvent;

public final class RenderGlobalTransformerCompanion {

   private RenderGlobalTransformerCompanion() {
   }

   @JvmStatic
   @Nullable
   public final List<Object> getEvent(@NotNull AxisAlignedBB axisAlignedBB, int red, int green, int blue, int alpha) {
      List arguments = null;
      DrawSelectionBoxEvent drawSelectionBoxEvent = new DrawSelectionBoxEvent(axisAlignedBB, red, green, blue, alpha);
      Seraph.INSTANCE.getEventBus().post(drawSelectionBoxEvent);
      if (drawSelectionBoxEvent.isCancelled()) {
         arguments = null;
      } else {
         Object[] elements = new Object[]{
            drawSelectionBoxEvent.getBb(),
            drawSelectionBoxEvent.getRed(),
            drawSelectionBoxEvent.getGreen(),
            drawSelectionBoxEvent.getBlue(),
            drawSelectionBoxEvent.getAlpha()
         };
         arguments = CollectionsKt.listOf(elements);
      }

      return arguments;
   }

   public RenderGlobalTransformerCompanion(DefaultConstructorMarker defaultConstructorMarker) {
      this();
   }
}
