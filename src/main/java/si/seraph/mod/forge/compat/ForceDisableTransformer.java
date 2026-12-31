package si.seraph.mod.forge.compat;

import net.minecraft.client.Minecraft;
import net.minecraft.client.settings.KeyBinding;
import org.jetbrains.annotations.NotNull;
import org.objectweb.asm.tree.ClassNode;
import org.objectweb.asm.tree.MethodNode;

import si.seraph.mod.Seraph;
import si.seraph.mod.asm.AsmExtensions;
import si.seraph.mod.asm.ClassHook;
import si.seraph.mod.platform.ClientType;

public class ForceDisableTransformer extends ClassHook {
   private static boolean toggleMode = false;
   private static boolean tabToggled = false;
   private static boolean keyDown = false;

   public ForceDisableTransformer() {
      super("org/polyfrost/vanillahud/VanillaHUD");
   }

   @Override
   public void transform(@NotNull ClassNode classNode, @NotNull ClientType clientType) {
      MethodNode methodNode = AsmExtensions.findMethod(classNode, "isForceDisableCompactTab()Z");
      methodNode.instructions.insert(new ForceDisableInstructions(this));
   }

   public static void updateToggleState() {
      toggleMode = VanillaHudCompat.isToggleMode();
      if (!toggleMode) {
         tabToggled = false;
         keyDown = false;
      } else {
         KeyBinding keyBinding = Minecraft.getMinecraft().gameSettings.keyBindPlayerList;
         boolean keyDown = keyBinding.isKeyDown();
         if (keyDown && !ForceDisableTransformer.keyDown) {
            tabToggled = !tabToggled;
         }

         ForceDisableTransformer.keyDown = keyDown;
      }
   }

   public static boolean hookForceDisable() {
      return Seraph.INSTANCE.isInitialized() && Seraph.INSTANCE.getOverlayManager().shouldRenderOverlay();
   }

   public static boolean isToggleMode() {
      return toggleMode;
   }

   public static boolean isTabToggled() {
      return tabToggled;
   }
}
