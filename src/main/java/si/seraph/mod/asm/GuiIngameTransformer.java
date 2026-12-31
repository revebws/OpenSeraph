package si.seraph.mod.asm;

import java.util.ArrayList;
import java.util.Iterator;

import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.sequences.Sequence;
import kotlin.sequences.SequencesKt;
import net.minecraft.scoreboard.Score;
import net.minecraft.scoreboard.ScoreObjective;
import org.jetbrains.annotations.NotNull;
import org.objectweb.asm.Type;
import org.objectweb.asm.tree.AbstractInsnNode;
import org.objectweb.asm.tree.ClassNode;
import org.objectweb.asm.tree.MethodInsnNode;
import org.objectweb.asm.tree.MethodNode;
import org.objectweb.asm.tree.VarInsnNode;

import si.seraph.mod.platform.ClientType;

public final class GuiIngameTransformer extends ClassHook {
   @NotNull
   public static final GuiIngameTransformerCompanion Companion = new GuiIngameTransformerCompanion(null);

   public GuiIngameTransformer() {
      super(new String[]{"net/minecraft/client/gui/GuiIngame"});
   }

   @Override
   public void transform(@NotNull ClassNode cn, @NotNull ClientType client) {
      MethodNode methodNode = AsmExtensions.findMethod(cn, "func_180475_a(Lnet/minecraft/scoreboard/ScoreObjective;Lnet/minecraft/client/gui/ScaledResolution;)V");
      MethodInsnNode methodInsnNode = AsmExtensions.findCall(methodNode, "net/minecraft/client/gui/FontRenderer.func_78256_a(Ljava/lang/String;)I");
      MethodInsnNode getSortedScoresCall = AsmExtensions.findCall(
         methodNode, "net/minecraft/scoreboard/Scoreboard.func_96534_i(Lnet/minecraft/scoreboard/ScoreObjective;)Ljava/util/Collection;"
      );
      AbstractInsnNode abstractInsnNode = getSortedScoresCall;
      byte searchLimit = 1;
      Sequence followingInstructions = SequencesKt.take(SequencesKt.generateSequence(abstractInsnNode.getNext(), NextInstructionFunction.INSTANCE), searchLimit);
      Sequence varInstructions = SequencesKt.filter(followingInstructions, VarInstructionFilter.INSTANCE);
      Intrinsics.checkNotNull(
         varInstructions, "null cannot be cast to non-null type kotlin.sequences.Sequence<R of kotlin.sequences.SequencesKt___SequencesKt.filterIsInstance>"
      );
      Sequence typedVarInstructions = varInstructions;
      Iterator iterator = typedVarInstructions.iterator();

      AbstractInsnNode found;
      while (true) {
         if (iterator.hasNext()) {
            Object element = iterator.next();
            VarInsnNode varInsnNode = (VarInsnNode)element;
            if (varInsnNode.getOpcode() != 58) {
               continue;
            }

            found = (AbstractInsnNode)element;
            break;
         }

         found = null;
         break;
      }

      int linesVarIndex = ((VarInsnNode)(found)).var;
      methodNode.instructions
         .insertBefore(
            methodInsnNode,
            AsmExtensions.buildInsnList(
               asmScope -> {
                  asmScope.aload(1);
                  asmScope.aload(linesVarIndex);
                  asmScope.invokestatic(
                     Type.getInternalName(GuiIngameTransformer.class),
                     "onScoreboardLines",
                     "(Lnet/minecraft/scoreboard/ScoreObjective;Ljava/util/ArrayList;)Ljava/util/ArrayList;"
                  );
                  asmScope.astore(linesVarIndex);
                  return Unit.INSTANCE;
               }
            )
         );
   }

   @JvmStatic
   @NotNull
   public static final ArrayList<Score> onScoreboardLines(@NotNull ScoreObjective scoreObjective, @NotNull ArrayList<Score> lines) {
      return Companion.onScoreboardLines(scoreObjective, lines);
   }
}
