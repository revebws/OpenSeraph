package si.seraph.mod.asm;

import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import net.minecraft.client.Minecraft;
import net.minecraft.client.settings.KeyBinding;
import org.jetbrains.annotations.NotNull;

import si.seraph.mod.Seraph;
import si.seraph.mod.event.TogglePerspectiveEvent;

public final class KeyBindingTransformerCompanion {

   private KeyBindingTransformerCompanion() {
   }

   @JvmStatic
   public final void onIsPressed(@NotNull KeyBinding keyBinding) {
      if (keyBinding == Minecraft.getMinecraft().gameSettings.keyBindTogglePerspective) {
         Seraph.INSTANCE.getEventBus().post(new TogglePerspectiveEvent());
      }
   }

   public KeyBindingTransformerCompanion(DefaultConstructorMarker defaultConstructorMarker) {
      this();
   }
}
