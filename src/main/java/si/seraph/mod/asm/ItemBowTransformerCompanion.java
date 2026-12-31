package si.seraph.mod.asm;

import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;

import si.seraph.mod.Seraph;
import si.seraph.mod.event.StopUsingBowEvent;

public final class ItemBowTransformerCompanion {
   private ItemBowTransformerCompanion() {
   }

   @JvmStatic
   public final void onPlayerStoppedUsing() {
      Seraph.INSTANCE.getEventBus().post(new StopUsingBowEvent());
   }

   public ItemBowTransformerCompanion(DefaultConstructorMarker defaultConstructorMarker) {
      this();
   }
}
