package si.seraph.mod.feature;

import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import net.minecraft.client.settings.KeyBinding;
import org.jetbrains.annotations.NotNull;

import si.seraph.mod.Seraph;
import si.seraph.mod.command.ClearPlayersCommand;
import si.seraph.mod.command.RecheckCommand;
import si.seraph.mod.event.Subscribe;
import si.seraph.mod.event.TogglePerspectiveEvent;
import si.seraph.mod.overlay.OverlayManager;
import si.seraph.mod.settings.AutotextEntry;
import si.seraph.mod.util.ChatUtil;
import si.seraph.mod.util.KeyBindings;

public final class OverlayToggleFeature {
   @Subscribe
   public final void onTogglePerspective(@NotNull TogglePerspectiveEvent event) {
      KeyBindings keyBindings = Seraph.INSTANCE.getKeyBindings();
      if (keyBindings.getOpenConfigKey().isPressed()) {
         Seraph.INSTANCE.setConfigScreenRequested(true);
      }

      if (keyBindings.getRecheckKey().isPressed()) {
         RecheckCommand.INSTANCE.execute(CollectionsKt.emptyList());
      }

      if (keyBindings.getClearPlayersKey().isPressed()) {
         ClearPlayersCommand.INSTANCE.execute(CollectionsKt.emptyList());
      }

      for (Pair binding : keyBindings.getList()) {
         KeyBinding keyBinding = (KeyBinding)binding.component1();
         AutotextEntry autotextEntry = (AutotextEntry)binding.component2();
         if (keyBinding.isPressed()) {
            InternalChatSender.INSTANCE.sendMessage(autotextEntry.getText());
         }
      }

      if (keyBindings.getToggleOverlayKey().isPressed()) {
         OverlayManager overlayManager = Seraph.INSTANCE.getOverlayManager();
         overlayManager.setOverlayHidden(!overlayManager.isOverlayHidden());
         ChatUtil.sendMessage(overlayManager.isOverlayHidden() ? "Overlay hidden" : "Overlay shown");
      }
   }
}
