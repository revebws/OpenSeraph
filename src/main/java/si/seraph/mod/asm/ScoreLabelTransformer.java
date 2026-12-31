package si.seraph.mod.asm;

import java.util.NoSuchElementException;

import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.IndexedValue;
import lombok.SneakyThrows;
import org.jetbrains.annotations.NotNull;
import org.objectweb.asm.Type;
import org.objectweb.asm.tree.AbstractInsnNode;
import org.objectweb.asm.tree.ClassNode;
import org.objectweb.asm.tree.MethodInsnNode;
import org.objectweb.asm.tree.MethodNode;
import org.objectweb.asm.tree.analysis.Analyzer;
import org.objectweb.asm.tree.analysis.BasicInterpreter;
import org.objectweb.asm.tree.analysis.Frame;

import si.seraph.mod.platform.ClientType;

public final class ScoreLabelTransformer extends ClassHook {
   @NotNull
   private final String abstractClientPlayerClass;
   @NotNull
   private final String entityLivingBaseClass;
   @NotNull
   private final String getScorePointsCall;

   public ScoreLabelTransformer() {
      super(
         new Pair[]{
         TuplesKt.to("net/minecraft/client/renderer/entity/RendererLivingEntity", ClientType.Lunar),
         TuplesKt.to("net/minecraft/client/renderer/entity/RenderPlayer", ClientType.Forge)
      },
         null,
         2,
         null
      );
      this.abstractClientPlayerClass = "net/minecraft/client/entity/AbstractClientPlayer";
      this.entityLivingBaseClass = "net/minecraft/entity/EntityLivingBase";
      this.getScorePointsCall = "net/minecraft/scoreboard/Score.func_96652_c()I";
   }

   @SneakyThrows
   public final void patchScoreLabel(@NotNull ClassNode cn, @NotNull String method) {
      MethodNode methodNode = AsmExtensions.findMethod(cn, method);
      String[] playerClasses = new String[]{this.abstractClientPlayerClass, this.entityLivingBaseClass};
      if (!ArraysKt.contains(playerClasses, ArraysKt.first(AsmExtensions.getArgumentTypes(methodNode)).getInternalName())) {
         throw new IllegalStateException("Check failed.");
      } else {
         Iterable iterable = CollectionsKt.withIndex(methodNode.instructions);
         IndexedValue scoreCall = null;
         boolean found = false;

         for (Object element : iterable) {
            IndexedValue indexedValue = (IndexedValue)element;
            AbstractInsnNode abstractInsnNode = (AbstractInsnNode)indexedValue.component2();
            if (abstractInsnNode instanceof MethodInsnNode && AsmExtensions.matchesCall((MethodInsnNode)abstractInsnNode, this.getScorePointsCall)) {
               if (found) {
                  throw new IllegalArgumentException("Collection contains more than one matching element.");
               }

               scoreCall = indexedValue;
               found = true;
            }
         }

         if (!found) {
            throw new NoSuchElementException("Collection contains no element matching the predicate.");
         } else {
               int index = scoreCall.component1();
            AbstractInsnNode abstractInsnNode = (AbstractInsnNode)scoreCall.component2();
            methodNode.instructions.insert(abstractInsnNode, AsmExtensions.buildInsnList(asmScope -> {
               asmScope.dup();
               asmScope.aload(1);
               asmScope.swap();
               asmScope.invokestatic(Type.getInternalName(ScoreHooks.class), "onRenderScorePre", "(L" + this.entityLivingBaseClass + ";I)V");
               return Unit.INSTANCE;
            }));
            Analyzer analyzer = new Analyzer<>(new BasicInterpreter());
            Frame[] frames = analyzer.analyze(cn.name, methodNode);

            while (frames[index].getStackSize() > 0) {
               index++;
            }

            methodNode.instructions.insertBefore(methodNode.instructions.get(index), AsmExtensions.buildInsnList(asmScope -> {
               asmScope.invokestatic(Type.getInternalName(ScoreHooks.class), "onRenderScorePost", "()V");
               return Unit.INSTANCE;
            }));
         }
      }
   }

   @Override
   public void transform(@NotNull ClassNode cn, @NotNull ClientType client) {
      if (ScoreLabelClientSwitchMap.ordinalMap[client.ordinal()] == 1) {
         this.patchScoreLabel(cn, "impl$renderLivingLabel(L" + this.entityLivingBaseClass + ";Lnet/kyori/adventure/text/TextComponent;DDDIZ)D");
      } else {
         this.patchScoreLabel(cn, "func_177069_a(Lnet/minecraft/client/entity/AbstractClientPlayer;DDDLjava/lang/String;FD)V");
      }
   }
}
