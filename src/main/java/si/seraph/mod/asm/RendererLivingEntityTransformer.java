package si.seraph.mod.asm;

import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import net.minecraft.entity.EntityLivingBase;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.objectweb.asm.tree.ClassNode;
import org.objectweb.asm.tree.MethodNode;

import si.seraph.mod.platform.ClientType;

public final class RendererLivingEntityTransformer extends ClassHook {
   @NotNull
   public static final RendererLivingEntityTransformerCompanion Companion = new RendererLivingEntityTransformerCompanion(null);
   @Nullable
   private static EntityLivingBase entityLivingBase;
   private static double renderX;
   private static double renderY;
   private static double renderZ;
   private static float renderPartialTicks;

   public RendererLivingEntityTransformer() {
      super(new String[]{"net/minecraft/client/renderer/entity/RendererLivingEntity"});
   }

   @Override
   public void transform(@NotNull ClassNode cn, @NotNull ClientType client) {
      MethodNode methodNode = AsmExtensions.findMethod(cn, "func_76986_a(Lnet/minecraft/entity/EntityLivingBase;DDDFF)V");
      methodNode.instructions.insert(AsmExtensions.buildInsnList(asmScope -> {
         asmScope.aload(1);
         asmScope.fload(9);
         asmScope.dload(2);
         asmScope.dload(4);
         asmScope.dload(6);
         asmScope.invokestatic(this.hookOwnerName(), "onRender", "(Lnet/minecraft/entity/EntityLivingBase;FDDD)V");
         return Unit.INSTANCE;
      }));
      AsmExtensions.hookReturn(methodNode.instructions, hookReturnScope -> {
         hookReturnScope.invokestatic(this.hookOwnerName(), "onRenderPost", "()V");
         return Unit.INSTANCE;
      });
   }

   @JvmStatic
   public static final void onRender(@NotNull EntityLivingBase entityLivingBase, float partialTicks, double x, double y, double z) {
      Companion.onRender(entityLivingBase, partialTicks, x, y, z);
   }

   @JvmStatic
   public static final void onRenderPost() {
      Companion.onRenderPost();
   }

   public static final EntityLivingBase access$getE$cp() {
      return entityLivingBase;
   }

   public static final void access$setE$cp(EntityLivingBase entityLivingBase) {
      RendererLivingEntityTransformer.entityLivingBase = entityLivingBase;
   }

   public static final double access$getX$cp() {
      return renderX;
   }

   public static final void access$setX$cp(double x) {
      renderX = x;
   }

   public static final double access$getY$cp() {
      return renderY;
   }

   public static final void access$setY$cp(double y) {
      renderY = y;
   }

   public static final double access$getZ$cp() {
      return renderZ;
   }

   public static final void access$setZ$cp(double z) {
      renderZ = z;
   }

   public static final float access$getPartial$cp() {
      return renderPartialTicks;
   }

   public static final void access$setPartial$cp(float partialTicks) {
      renderPartialTicks = partialTicks;
   }
}
