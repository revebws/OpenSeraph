package si.seraph.mod.asm;

import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiScreen;
import net.minecraft.client.multiplayer.WorldClient;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.objectweb.asm.tree.ClassNode;
import org.objectweb.asm.tree.LabelNode;
import org.objectweb.asm.tree.MethodNode;

import si.seraph.mod.platform.ClientType;

public final class MinecraftTransformer extends ClassHook {
   @NotNull
   public static final MinecraftTransformerCompanion Companion = new MinecraftTransformerCompanion(null);

   public MinecraftTransformer() {
      super(new String[]{"net/minecraft/client/Minecraft"});
   }

   @Override
   public void transform(@NotNull ClassNode cn, @NotNull ClientType client) {
      MethodNode methodNode = AsmExtensions.findMethod(cn, "func_71407_l()V");
      methodNode.instructions.insert(AsmExtensions.buildInsnList(asmScope -> {
         asmScope.invokestatic(this.hookOwnerName(), "onTick", "()V");
         return Unit.INSTANCE;
      }));
      AsmExtensions.hookLastReturn(methodNode.instructions, hookLastReturnScope -> {
         hookLastReturnScope.invokestatic(this.hookOwnerName(), "onTickPost", "()V");
         return Unit.INSTANCE;
      });
      MethodNode loadWorldMethod = AsmExtensions.findMethod(cn, "func_71353_a(Lnet/minecraft/client/multiplayer/WorldClient;Ljava/lang/String;)V");
      loadWorldMethod.instructions.insert(AsmExtensions.buildInsnList(asmScope -> {
         LabelNode labelNode = new LabelNode();
         asmScope.aload(0);
         asmScope.getfield(cn.name, "field_71441_e", "Lnet/minecraft/client/multiplayer/WorldClient;");
         asmScope.ifnull(labelNode);
         asmScope.aload(1);
         asmScope.invokestatic(this.hookOwnerName(), "onWorldUnload", "(Lnet/minecraft/client/multiplayer/WorldClient;)V");
         asmScope.add(labelNode);
         asmScope.frameSame();
         return Unit.INSTANCE;
      }));
      MethodNode displayGuiScreenMethod = AsmExtensions.findMethod(cn, "func_147108_a(Lnet/minecraft/client/gui/GuiScreen;)V");
      displayGuiScreenMethod.instructions.insert(AsmExtensions.buildInsnList(asmScope -> {
         LabelNode labelNode = new LabelNode();
         asmScope.aload(0);
         asmScope.aload(1);
         asmScope.invokestatic(this.hookOwnerName(), "onDisplayGuiScreen", "(Lnet/minecraft/client/Minecraft;Lnet/minecraft/client/gui/GuiScreen;)Z");
         asmScope.ifeq(labelNode);
         asmScope.return_();
         asmScope.add(labelNode);
         asmScope.frameSame();
         return Unit.INSTANCE;
      }));
   }

   @JvmStatic
   public static final void onTick() {
      Companion.onTick();
   }

   @JvmStatic
   public static final void onTickPost() {
      Companion.onTickPost();
   }

   @JvmStatic
   public static final void onWorldUnload(@Nullable WorldClient worldClient) {
      Companion.onWorldUnload(worldClient);
   }

   @JvmStatic
   public static final boolean onDisplayGuiScreen(@NotNull Minecraft minecraft, @Nullable GuiScreen guiScreen) {
      return Companion.onDisplayGuiScreen(minecraft, guiScreen);
   }
}
