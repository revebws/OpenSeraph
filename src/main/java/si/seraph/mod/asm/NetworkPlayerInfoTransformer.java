package si.seraph.mod.asm;

import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import net.minecraft.client.network.NetworkPlayerInfo;
import net.minecraft.util.ResourceLocation;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.objectweb.asm.Type;
import org.objectweb.asm.tree.ClassNode;
import org.objectweb.asm.tree.LabelNode;
import org.objectweb.asm.tree.MethodNode;

import si.seraph.mod.platform.ClientType;

public final class NetworkPlayerInfoTransformer extends ClassHook {
   @NotNull
   public static final NetworkPlayerInfoTransformerCompanion Companion = new NetworkPlayerInfoTransformerCompanion(null);

   public NetworkPlayerInfoTransformer() {
      super(new String[]{"net/minecraft/client/network/NetworkPlayerInfo"});
   }

   @Override
   public void transform(@NotNull ClassNode cn, @NotNull ClientType client) {
      MethodNode methodNode = AsmExtensions.findMethod(cn, "func_178853_c()I");
      methodNode.instructions
         .insert(
            AsmExtensions.buildInsnList(
               asmScope -> {
                  asmScope.aload(0);
                  asmScope.invokestatic(
                     Type.getInternalName(NetworkPlayerInfoTransformer.class),
                     "onGetResponseTime",
                     "(Lnet/minecraft/client/network/NetworkPlayerInfo;)Ljava/lang/Integer;"
                  );
                  asmScope.dup();
                  LabelNode labelNode = new LabelNode();
                  asmScope.ifnull(labelNode);
                  asmScope.invokevirtual("java/lang/Integer", "intValue", "()I");
                  asmScope.ireturn();
                  asmScope.add(labelNode);
                  asmScope.frameSame1("java/lang/Integer");
                  asmScope.pop();
                  return Unit.INSTANCE;
               }
            )
         );
      MethodNode capeMethod = AsmExtensions.findMethod(cn, "func_178861_h()Lnet/minecraft/util/ResourceLocation;");
      AsmExtensions.hookReturn(
         capeMethod.instructions,
         hookReturnScope -> {
            hookReturnScope.aload(0);
            hookReturnScope.swap();
            hookReturnScope.invokestatic(
               this.hookOwnerName(),
               "onGetLocationCape",
               "(Lnet/minecraft/client/network/NetworkPlayerInfo;Lnet/minecraft/util/ResourceLocation;)Lnet/minecraft/util/ResourceLocation;"
            );
            return Unit.INSTANCE;
         }
      );
   }

   @JvmStatic
   @Nullable
   public static final Integer onGetResponseTime(@NotNull NetworkPlayerInfo networkPlayerInfo) {
      return Companion.onGetResponseTime(networkPlayerInfo);
   }

   @JvmStatic
   @Nullable
   public static final ResourceLocation onGetLocationCape(@NotNull NetworkPlayerInfo networkPlayerInfo, @Nullable ResourceLocation resourceLocation) {
      return Companion.onGetLocationCape(networkPlayerInfo, resourceLocation);
   }
}
