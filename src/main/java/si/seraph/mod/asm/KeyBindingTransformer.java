package si.seraph.mod.asm;

import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import net.minecraft.client.settings.KeyBinding;
import org.jetbrains.annotations.NotNull;
import org.objectweb.asm.Type;
import org.objectweb.asm.tree.ClassNode;

import si.seraph.mod.platform.ClientType;

public final class KeyBindingTransformer extends ClassHook {
   @NotNull
   public static final KeyBindingTransformerCompanion Companion = new KeyBindingTransformerCompanion(null);

   public KeyBindingTransformer() {
      super(new String[]{"net/minecraft/client/settings/KeyBinding"});
   }

   @Override
   public void transform(@NotNull ClassNode cn, @NotNull ClientType client) {
      AsmExtensions.findMethod(cn, "func_151468_f()Z").instructions.insert(AsmExtensions.buildInsnList(asmScope -> {
         asmScope.aload(0);
         asmScope.invokestatic(Type.getInternalName(KeyBindingTransformer.class), "onIsPressed", "(L" + cn.name + ";)V");
         return Unit.INSTANCE;
      }));
   }

   @JvmStatic
   public static final void onIsPressed(@NotNull KeyBinding keyBinding) {
      Companion.onIsPressed(keyBinding);
   }
}
