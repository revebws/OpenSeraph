package si.seraph.mod.asm;

import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import net.minecraft.network.Packet;
import org.jetbrains.annotations.NotNull;
import org.objectweb.asm.tree.ClassNode;
import org.objectweb.asm.tree.LabelNode;
import org.objectweb.asm.tree.MethodNode;

import si.seraph.mod.platform.ClientType;

public final class NetHandlerPlayClientTransformer extends ClassHook {
   @NotNull
   public static final NetHandlerPlayClientTransformerCompanion Companion = new NetHandlerPlayClientTransformerCompanion(null);

   public NetHandlerPlayClientTransformer() {
      super(new String[]{"net/minecraft/client/network/NetHandlerPlayClient"});
   }

   @Override
   public void transform(@NotNull ClassNode cn, @NotNull ClientType client) {
      MethodNode methodNode = AsmExtensions.findMethod(cn, "func_147297_a(Lnet/minecraft/network/Packet;)V");
      methodNode.instructions.insert(AsmExtensions.buildInsnList(asmScope -> {
         asmScope.aload(1);
         asmScope.invokestatic(this.hookOwnerName(), "onSendPacket", "(Lnet/minecraft/network/Packet;)Z");
         LabelNode labelNode = new LabelNode();
         asmScope.ifeq(labelNode);
         asmScope.return_();
         asmScope.add(labelNode);
         asmScope.frameSame();
         return Unit.INSTANCE;
      }));
   }

   @JvmStatic
   public static final boolean onSendPacket(@NotNull Packet<?> packet) {
      return Companion.onSendPacket(packet);
   }
}
