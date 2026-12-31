package si.seraph.mod.asm;

import java.util.Arrays;

import kotlin.Unit;
import org.jetbrains.annotations.NotNull;
import org.objectweb.asm.Handle;
import org.objectweb.asm.tree.AbstractInsnNode;
import org.objectweb.asm.tree.FieldInsnNode;
import org.objectweb.asm.tree.FrameNode;
import org.objectweb.asm.tree.IincInsnNode;
import org.objectweb.asm.tree.InsnList;
import org.objectweb.asm.tree.InsnNode;
import org.objectweb.asm.tree.IntInsnNode;
import org.objectweb.asm.tree.InvokeDynamicInsnNode;
import org.objectweb.asm.tree.JumpInsnNode;
import org.objectweb.asm.tree.LabelNode;
import org.objectweb.asm.tree.LdcInsnNode;
import org.objectweb.asm.tree.LookupSwitchInsnNode;
import org.objectweb.asm.tree.MethodInsnNode;
import org.objectweb.asm.tree.MultiANewArrayInsnNode;
import org.objectweb.asm.tree.TableSwitchInsnNode;
import org.objectweb.asm.tree.TypeInsnNode;
import org.objectweb.asm.tree.VarInsnNode;

public abstract class AsmBuilder {
   public abstract void add(@NotNull AbstractInsnNode instruction);

   public abstract void add(@NotNull InsnList instructions);

   public final void getstatic(@NotNull String owner, @NotNull String name, @NotNull String desc) {
      this.add(new FieldInsnNode(178, owner, name, desc));
   }

   public final void putstatic(@NotNull String owner, @NotNull String name, @NotNull String desc) {
      this.add(new FieldInsnNode(179, owner, name, desc));
   }

   public final void getfield(@NotNull String owner, @NotNull String name, @NotNull String desc) {
      this.add(new FieldInsnNode(180, owner, name, desc));
   }

   public final void putfield(@NotNull String owner, @NotNull String name, @NotNull String desc) {
      this.add(new FieldInsnNode(181, owner, name, desc));
   }

   public final void iinc(int varIndex, int increment) {
      this.add(new IincInsnNode(varIndex, increment));
   }

   @NotNull
   public final Unit nop() {
      this.add(new InsnNode(0));
      return Unit.INSTANCE;
   }

   @NotNull
   public final Unit aconst_null() {
      this.add(new InsnNode(1));
      return Unit.INSTANCE;
   }

   @NotNull
   public final Unit iconst_m1() {
      this.add(new InsnNode(2));
      return Unit.INSTANCE;
   }

   @NotNull
   public final Unit iconst_0() {
      this.add(new InsnNode(3));
      return Unit.INSTANCE;
   }

   @NotNull
   public final Unit iconst_1() {
      this.add(new InsnNode(4));
      return Unit.INSTANCE;
   }

   @NotNull
   public final Unit iconst_2() {
      this.add(new InsnNode(5));
      return Unit.INSTANCE;
   }

   @NotNull
   public final Unit iconst_3() {
      this.add(new InsnNode(6));
      return Unit.INSTANCE;
   }

   @NotNull
   public final Unit iconst_4() {
      this.add(new InsnNode(7));
      return Unit.INSTANCE;
   }

   @NotNull
   public final Unit iconst_5() {
      this.add(new InsnNode(8));
      return Unit.INSTANCE;
   }

   @NotNull
   public final Unit lconst_0() {
      this.add(new InsnNode(9));
      return Unit.INSTANCE;
   }

   @NotNull
   public final Unit lconst_1() {
      this.add(new InsnNode(10));
      return Unit.INSTANCE;
   }

   @NotNull
   public final Unit fconst_0() {
      this.add(new InsnNode(11));
      return Unit.INSTANCE;
   }

   @NotNull
   public final Unit fconst_1() {
      this.add(new InsnNode(12));
      return Unit.INSTANCE;
   }

   @NotNull
   public final Unit fconst_2() {
      this.add(new InsnNode(13));
      return Unit.INSTANCE;
   }

   @NotNull
   public final Unit dconst_0() {
      this.add(new InsnNode(14));
      return Unit.INSTANCE;
   }

   @NotNull
   public final Unit dconst_1() {
      this.add(new InsnNode(15));
      return Unit.INSTANCE;
   }

   @NotNull
   public final Unit iaload() {
      this.add(new InsnNode(46));
      return Unit.INSTANCE;
   }

   @NotNull
   public final Unit laload() {
      this.add(new InsnNode(47));
      return Unit.INSTANCE;
   }

   @NotNull
   public final Unit faload() {
      this.add(new InsnNode(48));
      return Unit.INSTANCE;
   }

   @NotNull
   public final Unit daload() {
      this.add(new InsnNode(49));
      return Unit.INSTANCE;
   }

   @NotNull
   public final Unit aaload() {
      this.add(new InsnNode(50));
      return Unit.INSTANCE;
   }

   @NotNull
   public final Unit baload() {
      this.add(new InsnNode(51));
      return Unit.INSTANCE;
   }

   @NotNull
   public final Unit caload() {
      this.add(new InsnNode(52));
      return Unit.INSTANCE;
   }

   @NotNull
   public final Unit saload() {
      this.add(new InsnNode(53));
      return Unit.INSTANCE;
   }

   @NotNull
   public final Unit iastore() {
      this.add(new InsnNode(79));
      return Unit.INSTANCE;
   }

   @NotNull
   public final Unit lastore() {
      this.add(new InsnNode(80));
      return Unit.INSTANCE;
   }

   @NotNull
   public final Unit fastore() {
      this.add(new InsnNode(81));
      return Unit.INSTANCE;
   }

   @NotNull
   public final Unit dastore() {
      this.add(new InsnNode(82));
      return Unit.INSTANCE;
   }

   @NotNull
   public final Unit aastore() {
      this.add(new InsnNode(83));
      return Unit.INSTANCE;
   }

   @NotNull
   public final Unit bastore() {
      this.add(new InsnNode(84));
      return Unit.INSTANCE;
   }

   @NotNull
   public final Unit castore() {
      this.add(new InsnNode(85));
      return Unit.INSTANCE;
   }

   @NotNull
   public final Unit sastore() {
      this.add(new InsnNode(86));
      return Unit.INSTANCE;
   }

   @NotNull
   public final Unit pop() {
      this.add(new InsnNode(87));
      return Unit.INSTANCE;
   }

   @NotNull
   public final Unit pop2() {
      this.add(new InsnNode(88));
      return Unit.INSTANCE;
   }

   @NotNull
   public final Unit dup() {
      this.add(new InsnNode(89));
      return Unit.INSTANCE;
   }

   @NotNull
   public final Unit dup_x1() {
      this.add(new InsnNode(90));
      return Unit.INSTANCE;
   }

   @NotNull
   public final Unit dup_x2() {
      this.add(new InsnNode(91));
      return Unit.INSTANCE;
   }

   @NotNull
   public final Unit dup2() {
      this.add(new InsnNode(92));
      return Unit.INSTANCE;
   }

   @NotNull
   public final Unit dup2_x1() {
      this.add(new InsnNode(93));
      return Unit.INSTANCE;
   }

   @NotNull
   public final Unit dup2_x2() {
      this.add(new InsnNode(94));
      return Unit.INSTANCE;
   }

   @NotNull
   public final Unit swap() {
      this.add(new InsnNode(95));
      return Unit.INSTANCE;
   }

   @NotNull
   public final Unit iadd() {
      this.add(new InsnNode(96));
      return Unit.INSTANCE;
   }

   @NotNull
   public final Unit ladd() {
      this.add(new InsnNode(97));
      return Unit.INSTANCE;
   }

   @NotNull
   public final Unit fadd() {
      this.add(new InsnNode(98));
      return Unit.INSTANCE;
   }

   @NotNull
   public final Unit dadd() {
      this.add(new InsnNode(99));
      return Unit.INSTANCE;
   }

   @NotNull
   public final Unit isub() {
      this.add(new InsnNode(100));
      return Unit.INSTANCE;
   }

   @NotNull
   public final Unit lsub() {
      this.add(new InsnNode(101));
      return Unit.INSTANCE;
   }

   @NotNull
   public final Unit fsub() {
      this.add(new InsnNode(102));
      return Unit.INSTANCE;
   }

   @NotNull
   public final Unit dsub() {
      this.add(new InsnNode(103));
      return Unit.INSTANCE;
   }

   @NotNull
   public final Unit imul() {
      this.add(new InsnNode(104));
      return Unit.INSTANCE;
   }

   @NotNull
   public final Unit lmul() {
      this.add(new InsnNode(105));
      return Unit.INSTANCE;
   }

   @NotNull
   public final Unit fmul() {
      this.add(new InsnNode(106));
      return Unit.INSTANCE;
   }

   @NotNull
   public final Unit dmul() {
      this.add(new InsnNode(107));
      return Unit.INSTANCE;
   }

   @NotNull
   public final Unit idiv() {
      this.add(new InsnNode(108));
      return Unit.INSTANCE;
   }

   @NotNull
   public final Unit ldiv() {
      this.add(new InsnNode(109));
      return Unit.INSTANCE;
   }

   @NotNull
   public final Unit fdiv() {
      this.add(new InsnNode(110));
      return Unit.INSTANCE;
   }

   @NotNull
   public final Unit ddiv() {
      this.add(new InsnNode(111));
      return Unit.INSTANCE;
   }

   @NotNull
   public final Unit irem() {
      this.add(new InsnNode(112));
      return Unit.INSTANCE;
   }

   @NotNull
   public final Unit lrem() {
      this.add(new InsnNode(113));
      return Unit.INSTANCE;
   }

   @NotNull
   public final Unit frem() {
      this.add(new InsnNode(114));
      return Unit.INSTANCE;
   }

   @NotNull
   public final Unit drem() {
      this.add(new InsnNode(115));
      return Unit.INSTANCE;
   }

   @NotNull
   public final Unit ineg() {
      this.add(new InsnNode(116));
      return Unit.INSTANCE;
   }

   @NotNull
   public final Unit lneg() {
      this.add(new InsnNode(117));
      return Unit.INSTANCE;
   }

   @NotNull
   public final Unit fneg() {
      this.add(new InsnNode(118));
      return Unit.INSTANCE;
   }

   @NotNull
   public final Unit dneg() {
      this.add(new InsnNode(119));
      return Unit.INSTANCE;
   }

   @NotNull
   public final Unit ishl() {
      this.add(new InsnNode(120));
      return Unit.INSTANCE;
   }

   @NotNull
   public final Unit lshl() {
      this.add(new InsnNode(121));
      return Unit.INSTANCE;
   }

   @NotNull
   public final Unit ishr() {
      this.add(new InsnNode(122));
      return Unit.INSTANCE;
   }

   @NotNull
   public final Unit lshr() {
      this.add(new InsnNode(123));
      return Unit.INSTANCE;
   }

   @NotNull
   public final Unit iushr() {
      this.add(new InsnNode(124));
      return Unit.INSTANCE;
   }

   @NotNull
   public final Unit lushr() {
      this.add(new InsnNode(125));
      return Unit.INSTANCE;
   }

   @NotNull
   public final Unit iand() {
      this.add(new InsnNode(126));
      return Unit.INSTANCE;
   }

   @NotNull
   public final Unit land() {
      this.add(new InsnNode(127));
      return Unit.INSTANCE;
   }

   @NotNull
   public final Unit ior() {
      this.add(new InsnNode(128));
      return Unit.INSTANCE;
   }

   @NotNull
   public final Unit lor() {
      this.add(new InsnNode(129));
      return Unit.INSTANCE;
   }

   @NotNull
   public final Unit ixor() {
      this.add(new InsnNode(130));
      return Unit.INSTANCE;
   }

   @NotNull
   public final Unit lxor() {
      this.add(new InsnNode(131));
      return Unit.INSTANCE;
   }

   @NotNull
   public final Unit i2l() {
      this.add(new InsnNode(133));
      return Unit.INSTANCE;
   }

   @NotNull
   public final Unit i2f() {
      this.add(new InsnNode(134));
      return Unit.INSTANCE;
   }

   @NotNull
   public final Unit i2d() {
      this.add(new InsnNode(135));
      return Unit.INSTANCE;
   }

   @NotNull
   public final Unit l2i() {
      this.add(new InsnNode(136));
      return Unit.INSTANCE;
   }

   @NotNull
   public final Unit l2f() {
      this.add(new InsnNode(137));
      return Unit.INSTANCE;
   }

   @NotNull
   public final Unit l2d() {
      this.add(new InsnNode(138));
      return Unit.INSTANCE;
   }

   @NotNull
   public final Unit f2i() {
      this.add(new InsnNode(139));
      return Unit.INSTANCE;
   }

   @NotNull
   public final Unit f2l() {
      this.add(new InsnNode(140));
      return Unit.INSTANCE;
   }

   @NotNull
   public final Unit f2d() {
      this.add(new InsnNode(141));
      return Unit.INSTANCE;
   }

   @NotNull
   public final Unit d2i() {
      this.add(new InsnNode(142));
      return Unit.INSTANCE;
   }

   @NotNull
   public final Unit d2l() {
      this.add(new InsnNode(143));
      return Unit.INSTANCE;
   }

   @NotNull
   public final Unit d2f() {
      this.add(new InsnNode(144));
      return Unit.INSTANCE;
   }

   @NotNull
   public final Unit i2b() {
      this.add(new InsnNode(145));
      return Unit.INSTANCE;
   }

   @NotNull
   public final Unit i2c() {
      this.add(new InsnNode(146));
      return Unit.INSTANCE;
   }

   @NotNull
   public final Unit i2s() {
      this.add(new InsnNode(147));
      return Unit.INSTANCE;
   }

   @NotNull
   public final Unit lcmp() {
      this.add(new InsnNode(148));
      return Unit.INSTANCE;
   }

   @NotNull
   public final Unit fcmpl() {
      this.add(new InsnNode(149));
      return Unit.INSTANCE;
   }

   @NotNull
   public final Unit fcmpg() {
      this.add(new InsnNode(150));
      return Unit.INSTANCE;
   }

   @NotNull
   public final Unit dcmpl() {
      this.add(new InsnNode(151));
      return Unit.INSTANCE;
   }

   @NotNull
   public final Unit dcmpg() {
      this.add(new InsnNode(152));
      return Unit.INSTANCE;
   }

   @NotNull
   public final Unit ireturn() {
      this.add(new InsnNode(172));
      return Unit.INSTANCE;
   }

   @NotNull
   public final Unit lreturn() {
      this.add(new InsnNode(173));
      return Unit.INSTANCE;
   }

   @NotNull
   public final Unit freturn() {
      this.add(new InsnNode(174));
      return Unit.INSTANCE;
   }

   @NotNull
   public final Unit dreturn() {
      this.add(new InsnNode(175));
      return Unit.INSTANCE;
   }

   @NotNull
   public final Unit areturn() {
      this.add(new InsnNode(176));
      return Unit.INSTANCE;
   }

   @NotNull
   public final Unit return_() {
      this.add(new InsnNode(177));
      return Unit.INSTANCE;
   }

   @NotNull
   public final Unit arraylength() {
      this.add(new InsnNode(190));
      return Unit.INSTANCE;
   }

   @NotNull
   public final Unit athrow() {
      this.add(new InsnNode(191));
      return Unit.INSTANCE;
   }

   @NotNull
   public final Unit monitorenter() {
      this.add(new InsnNode(194));
      return Unit.INSTANCE;
   }

   @NotNull
   public final Unit monitorexit() {
      this.add(new InsnNode(195));
      return Unit.INSTANCE;
   }

   public final void bipush(int operand) {
      this.add(new IntInsnNode(16, operand));
   }

   public final void sipush(int operand) {
      this.add(new IntInsnNode(17, operand));
   }

   public final void newarray(int arrayType) {
      this.add(new IntInsnNode(188, arrayType));
   }

   public final void ldc(@NotNull Object cst) {
      this.add(new LdcInsnNode(cst));
   }

   public final void ifeq(@NotNull LabelNode label) {
      this.add(new JumpInsnNode(153, label));
   }

   public final void ifne(@NotNull LabelNode label) {
      this.add(new JumpInsnNode(154, label));
   }

   public final void iflt(@NotNull LabelNode label) {
      this.add(new JumpInsnNode(155, label));
   }

   public final void ifge(@NotNull LabelNode label) {
      this.add(new JumpInsnNode(156, label));
   }

   public final void ifgt(@NotNull LabelNode label) {
      this.add(new JumpInsnNode(157, label));
   }

   public final void ifle(@NotNull LabelNode label) {
      this.add(new JumpInsnNode(158, label));
   }

   public final void if_icmpeq(@NotNull LabelNode label) {
      this.add(new JumpInsnNode(159, label));
   }

   public final void if_icmpne(@NotNull LabelNode label) {
      this.add(new JumpInsnNode(160, label));
   }

   public final void if_icmplt(@NotNull LabelNode label) {
      this.add(new JumpInsnNode(161, label));
   }

   public final void if_icmpge(@NotNull LabelNode label) {
      this.add(new JumpInsnNode(162, label));
   }

   public final void if_icmpgt(@NotNull LabelNode label) {
      this.add(new JumpInsnNode(163, label));
   }

   public final void if_icmple(@NotNull LabelNode label) {
      this.add(new JumpInsnNode(164, label));
   }

   public final void if_acmpeq(@NotNull LabelNode label) {
      this.add(new JumpInsnNode(165, label));
   }

   public final void if_acmpne(@NotNull LabelNode label) {
      this.add(new JumpInsnNode(166, label));
   }

   public final void goto_(@NotNull LabelNode label) {
      this.add(new JumpInsnNode(167, label));
   }

   public final void ifnull(@NotNull LabelNode label) {
      this.add(new JumpInsnNode(198, label));
   }

   public final void ifnonnull(@NotNull LabelNode label) {
      this.add(new JumpInsnNode(199, label));
   }

   public final void invokedynamic(@NotNull String name, @NotNull String desc, @NotNull Handle bsm, @NotNull Object... bsmArgs) {
      this.add(new InvokeDynamicInsnNode(name, desc, bsm, Arrays.copyOf(bsmArgs, bsmArgs.length)));
   }

   public final void invokevirtual(@NotNull String owner, @NotNull String name, @NotNull String desc) {
      this.add(new MethodInsnNode(182, owner, name, desc, false));
   }

   public final void invokespecial(@NotNull String owner, @NotNull String name, @NotNull String desc) {
      this.add(new MethodInsnNode(183, owner, name, desc, false));
   }

   public final void invokestatic(@NotNull String owner, @NotNull String name, @NotNull String desc) {
      this.add(new MethodInsnNode(184, owner, name, desc, false));
   }

   public final void invokeinterface(@NotNull String owner, @NotNull String name, @NotNull String desc) {
      this.add(new MethodInsnNode(185, owner, name, desc, true));
   }

   public final void lookupswitch(@NotNull LabelNode defaultLabel, @NotNull int[] keys, @NotNull LabelNode[] labels) {
      this.add(new LookupSwitchInsnNode(defaultLabel, keys, labels));
   }

   public final void tableswitch(int min, int max, @NotNull LabelNode defaultLabel, @NotNull LabelNode... labels) {
      this.add(new TableSwitchInsnNode(min, max, defaultLabel, Arrays.copyOf(labels, labels.length)));
   }

   public final void multianewarray(@NotNull String desc, int dimensions) {
      this.add(new MultiANewArrayInsnNode(desc, dimensions));
   }

   public final void new_(@NotNull String type) {
      this.add(new TypeInsnNode(187, type));
   }

   public final void anewarray(@NotNull String type) {
      this.add(new TypeInsnNode(189, type));
   }

   public final void checkcast(@NotNull String type) {
      this.add(new TypeInsnNode(192, type));
   }

   public final void instanceof_(@NotNull String type) {
      this.add(new TypeInsnNode(193, type));
   }

   public final void iload(int varIndex) {
      this.add(new VarInsnNode(21, varIndex));
   }

   public final void lload(int varIndex) {
      this.add(new VarInsnNode(22, varIndex));
   }

   public final void fload(int varIndex) {
      this.add(new VarInsnNode(23, varIndex));
   }

   public final void dload(int varIndex) {
      this.add(new VarInsnNode(24, varIndex));
   }

   public final void aload(int varIndex) {
      this.add(new VarInsnNode(25, varIndex));
   }

   public final void istore(int varIndex) {
      this.add(new VarInsnNode(54, varIndex));
   }

   public final void lstore(int varIndex) {
      this.add(new VarInsnNode(55, varIndex));
   }

   public final void fstore(int varIndex) {
      this.add(new VarInsnNode(56, varIndex));
   }

   public final void dstore(int varIndex) {
      this.add(new VarInsnNode(57, varIndex));
   }

   public final void astore(int varIndex) {
      this.add(new VarInsnNode(58, varIndex));
   }

   public final void frameNew(@NotNull Object[] local, @NotNull Object[] stack) {
      this.add(new FrameNode(-1, local.length, local, stack.length, stack));
   }

   public final void frameFull(@NotNull Object[] local, @NotNull Object[] stack) {
      this.add(new FrameNode(0, local.length, local, stack.length, stack));
   }

   public final void frameAppend(@NotNull Object... locals) {
      this.add(new FrameNode(1, locals.length, locals, 0, null));
   }

   public final void frameChop(int localCount) {
      this.add(new FrameNode(2, localCount, null, 0, null));
   }

   public final void frameSame() {
      this.add(new FrameNode(3, 0, null, 0, null));
   }

   public final void frameSame1(@NotNull Object stack) {
      Object[] stackEntries = new Object[]{stack};
      this.add(new FrameNode(4, 0, null, 1, stackEntries));
   }
}
