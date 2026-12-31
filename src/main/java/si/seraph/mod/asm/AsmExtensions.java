package si.seraph.mod.asm;

import java.util.ArrayList;
import java.util.Iterator;

import kotlin.Unit;
import kotlin.jvm.JvmName;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.sequences.Sequence;
import kotlin.sequences.SequencesKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.objectweb.asm.MethodVisitor;
import org.objectweb.asm.Opcodes;
import org.objectweb.asm.Type;
import org.objectweb.asm.tree.AbstractInsnNode;
import org.objectweb.asm.tree.ClassNode;
import org.objectweb.asm.tree.FrameNode;
import org.objectweb.asm.tree.InsnList;
import org.objectweb.asm.tree.InsnNode;
import org.objectweb.asm.tree.MethodInsnNode;
import org.objectweb.asm.tree.MethodNode;

public final class AsmExtensions {
   @NotNull
   public static final InsnList buildInsnList(@NotNull Function1<? super AsmBuilder, Unit> block) {
      InsnListAsmBuilder insnListAsmBuilder = new InsnListAsmBuilder();
      block.invoke(insnListAsmBuilder);
      return insnListAsmBuilder.getInsnList();
   }

   public static final void visitAsm(@NotNull MethodVisitor receiver, @NotNull Function1<? super AsmBuilder, Unit> block) {
      block.invoke(new NestedAsmBuilder(receiver));
   }

   @Nullable
   public static final MethodNode findMethodOrNull(@NotNull ClassNode receiver, @NotNull String nameAndDesc) {
      Iterable methods = receiver.methods;
      Iterator iterator = methods.iterator();

      Object match;
      while (true) {
         if (iterator.hasNext()) {
            Object element = iterator.next();
            MethodNode methodNode = (MethodNode)element;
            if (!Intrinsics.areEqual(methodNode.name + methodNode.desc, nameAndDesc)) {
               continue;
            }

            match = element;
            break;
         }

         match = null;
         break;
      }

      return (MethodNode)match;
   }

   @NotNull
   public static final MethodNode findMethod(@NotNull ClassNode receiver, @NotNull String nameAndDesc) {
      MethodNode methodNode = findMethodOrNull(receiver, nameAndDesc);
      if (methodNode == null) {
         throw new IllegalStateException("failed to find method " + nameAndDesc + " in class " + receiver.name);
      }

      return methodNode;
   }

   @JvmName(
      name = "next2"
   )
   @Nullable
   public static final AbstractInsnNode findNext(@NotNull AbstractInsnNode receiver, int limit, @NotNull Function1<? super AbstractInsnNode, Boolean> predicate) {
      Sequence candidates = SequencesKt.take(SequencesKt.generateSequence(receiver.getNext(), it -> it.getNext()), limit);
      Iterator iterator = candidates.iterator();

      Object match;
      while (true) {
         if (iterator.hasNext()) {
            Object element = iterator.next();
            if (!(Boolean)((Function1)predicate).invoke(element)) {
               continue;
            }

            match = element;
            break;
         }

         match = null;
         break;
      }

      return (AbstractInsnNode)match;
   }

   @JvmName(
      name = "prev2"
   )
   @Nullable
   public static final AbstractInsnNode findPrevious(@NotNull AbstractInsnNode receiver, int limit, @NotNull Function1<? super AbstractInsnNode, Boolean> predicate) {
      Sequence candidates = SequencesKt.take(SequencesKt.generateSequence(receiver.getPrevious(), it -> it.getPrevious()), limit);
      Iterator iterator = candidates.iterator();

      Object match;
      while (true) {
         if (iterator.hasNext()) {
            Object element = iterator.next();
            if (!(Boolean)((Function1)predicate).invoke(element)) {
               continue;
            }

            match = element;
            break;
         }

         match = null;
         break;
      }

      return (AbstractInsnNode)match;
   }

   public static final boolean matchesCall(@NotNull MethodInsnNode receiver, @NotNull String call) {
      return Intrinsics.areEqual(receiver.owner + '.' + receiver.name + receiver.desc, call);
   }

   @Nullable
   public static final MethodInsnNode findNextCall(@NotNull AbstractInsnNode receiver, @NotNull String call, int limit) {
      Sequence followingInstructions = SequencesKt.take(SequencesKt.generateSequence(receiver.getNext(), NextInstructionFunction.INSTANCE), limit);
      Sequence methodCalls = SequencesKt.filter(followingInstructions, NextMethodCallFilter.INSTANCE);
      Intrinsics.checkNotNull(
         methodCalls, "null cannot be cast to non-null type kotlin.sequences.Sequence<R of kotlin.sequences.SequencesKt___SequencesKt.filterIsInstance>"
      );
      Sequence typedMethodCalls = methodCalls;
      Iterator iterator = typedMethodCalls.iterator();

      AbstractInsnNode found;
      while (true) {
         if (iterator.hasNext()) {
            Object element = iterator.next();
            MethodInsnNode methodInsnNode = (MethodInsnNode)element;
            if (!Intrinsics.areEqual(methodInsnNode.owner + '.' + methodInsnNode.name + methodInsnNode.desc, call)) {
               continue;
            }

            found = (AbstractInsnNode)element;
            break;
         }

         found = null;
         break;
      }

      return (MethodInsnNode)(found);
   }

   @Nullable
   public static final MethodInsnNode findCall(@NotNull MethodNode receiver, @NotNull String call) {
      Sequence allInstructions = SequencesKt.generateSequence(receiver.instructions != null ? receiver.instructions.getFirst() : null, it -> it.getNext());
      Sequence methodCalls = SequencesKt.filter(allInstructions, MethodCallFilter.INSTANCE);
      Intrinsics.checkNotNull(
         methodCalls, "null cannot be cast to non-null type kotlin.sequences.Sequence<R of kotlin.sequences.SequencesKt___SequencesKt.filterIsInstance>"
      );
      Sequence typedMethodCalls = methodCalls;
      Iterator iterator = typedMethodCalls.iterator();

      AbstractInsnNode found;
      while (true) {
         if (iterator.hasNext()) {
            Object element = iterator.next();
            MethodInsnNode methodInsnNode = (MethodInsnNode)element;
            if (!Intrinsics.areEqual(methodInsnNode.owner + '.' + methodInsnNode.name + methodInsnNode.desc, call)) {
               continue;
            }

            found = (AbstractInsnNode)element;
            break;
         }

         found = null;
         break;
      }

      return (MethodInsnNode)found;
   }

   public static final void pushInt(@NotNull AsmBuilder receiver, int cst) {
      if (-1 <= cst && cst < 6) {
         receiver.add(new InsnNode(3 + cst));
      } else if (-128 <= cst && cst <= 127) {
         receiver.bipush(cst);
      } else if (-32768 <= cst && cst <= 32767) {
         receiver.sipush(cst);
      } else {
         receiver.ldc(cst);
      }
   }

   public static final void hookStart(@NotNull InsnList receiver, @NotNull Function1<? super AsmBuilder, Unit> block) {
      receiver.insert(buildInsnList(block));
   }

   public static final void hookReturn(@NotNull InsnList receiver, @NotNull Function1<? super AsmBuilder, Unit> block) {
      int hookCount = 0;

      for (AbstractInsnNode abstractInsnNode : receiver) {
         int opcode = abstractInsnNode.getOpcode();
         if (172 <= opcode && opcode < 178) {
            hookCount++;
            receiver.insertBefore(abstractInsnNode, buildInsnList(block));
         }
      }

      if (hookCount <= 0) {
         String errorMessage = "hookReturn found no return instruction";
         throw new IllegalStateException(errorMessage.toString());
      }
   }

   public static final void hookLastReturn(@NotNull InsnList receiver, @NotNull Function1<? super AsmBuilder, Unit> block) {
      AbstractInsnNode abstractInsnNode;
      for (abstractInsnNode = receiver.getLast(); abstractInsnNode != null; abstractInsnNode = abstractInsnNode.getPrevious()) {
         int opcode = abstractInsnNode.getOpcode();
         if (172 <= opcode && opcode < 178) {
            break;
         }
      }

      if (abstractInsnNode == null) {
         String errorMessage = "hookLastReturn found no return instruction";
         throw new IllegalStateException(errorMessage.toString());
      } else {
         receiver.insertBefore(abstractInsnNode, buildInsnList(block));
      }
   }

   public static final void ensureArgumentsInFrames(@NotNull MethodNode receiver, @NotNull ClassNode cn, @Nullable Integer minLocalCount) {
      boolean isStatic = (receiver.access & 8) != 0;
      Type[] types = Type.getArgumentTypes(receiver.desc);
      ArrayList argumentLocals = new ArrayList();
      if (!isStatic) {
         argumentLocals.add(cn.name);
      }

      Type[] parameterTypes = types;
      int i = 0;

      for (int j = types.length; i < j; i++) {
         Type type = parameterTypes[i];
         switch (type.getSort()) {
            case 1:
            case 2:
            case 3:
            case 4:
            case 5:
               argumentLocals.add(Opcodes.INTEGER);
               break;
            case 6:
               argumentLocals.add(Opcodes.FLOAT);
               break;
            case 7:
               argumentLocals.add(Opcodes.LONG);
               break;
            case 8:
               argumentLocals.add(Opcodes.DOUBLE);
               break;
            case 9:
            case 10:
               argumentLocals.add(type.getInternalName());
               break;
            default:
               throw new IllegalStateException(("unexpected argument type: " + type).toString());
         }
      }

      int requiredLocals = minLocalCount != null ? minLocalCount : argumentLocals.size();

      for (AbstractInsnNode abstractInsnNode : receiver.instructions) {
         if (abstractInsnNode instanceof FrameNode) {
            if (((FrameNode)abstractInsnNode).type != -1) {
               throw new IllegalStateException("ensureArgumentsInFrames requires expanded frames to work".toString());
            }

            while (((FrameNode)abstractInsnNode).local.size() < requiredLocals) {
               ((FrameNode)abstractInsnNode).local.add(argumentLocals.get(((FrameNode)abstractInsnNode).local.size()));
            }

            for (int l = 0; l < requiredLocals; l++) {
               Object actualLocal = ((FrameNode)abstractInsnNode).local.get(l);
               Object expectedLocal = argumentLocals.get(l);
               if (Intrinsics.areEqual(actualLocal, Opcodes.TOP)) {
                  ((FrameNode)abstractInsnNode).local.set(l, expectedLocal);
               } else if (!Intrinsics.areEqual(actualLocal, expectedLocal)) {
                  String methodName = cn.name + '.' + receiver.name + receiver.desc;
                  throw new IllegalStateException(
                     ("Frame inconsistency detected in "
                           + methodName
                           + " at local "
                           + l
                           + ".\nExpected argument type: "
                           + expectedLocal
                           + "/Opcodes.TOP\nFound in frame: "
                           + actualLocal
                           + "\nThis likely indicates the local variable slot was reused for a different type.")
                        .toString()
                  );
               }
            }
         }
      }
   }

   @NotNull
   public static final Type[] getArgumentTypes(@NotNull MethodNode receiver) {
      return Type.getArgumentTypes(receiver.desc);
   }

   @NotNull
   public static final Type getReturnType(@NotNull MethodNode receiver) {
      return Type.getReturnType(receiver.desc);
   }
}
