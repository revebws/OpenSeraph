package si.seraph.mod.asm;

import java.util.ArrayList;
import java.util.EnumSet;
import java.util.HashMap;
import java.util.List;
import java.util.Map.Entry;
import java.util.Set;

import kotlin.jvm.functions.Function1;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.objectweb.asm.ClassReader;
import org.objectweb.asm.ClassVisitor;
import org.objectweb.asm.ClassWriter;
import org.objectweb.asm.tree.ClassNode;
import org.objectweb.asm.util.CheckClassAdapter;

import si.seraph.mod.platform.ClientType;
import si.seraph.mod.util.BuildInfoLoader;

public abstract class TransformerRegistry {
   @NotNull
   private final ClientType client;
   @NotNull
   private final HashMap<String, List<ClassHook>> hooksByTarget;

   public TransformerRegistry(@NotNull ClientType client) {
      this.client = client;
      Object unused = null;
      this.hooksByTarget = new HashMap<>();

      for (Object element : DefaultClassHooks.classHooks) {
         ClassHook classHook = (ClassHook)element;
         this.register(classHook);
      }
   }

   @NotNull
   public final ClientType getClient() {
      return this.client;
   }

   public final void register(@NotNull ClassHook hook) {
      for (Entry entry : hook.getTargets().entrySet()) {
         String target = (String)entry.getKey();
         EnumSet enumSet = (EnumSet)entry.getValue();
         if (enumSet.contains(this.client)) {
            HashMap registry = this.hooksByTarget;
            Function1 createList = it -> new ArrayList();
            ((List)registry.computeIfAbsent(target, key -> (List)createList.invoke(key))).add(hook);
         }
      }
   }

   @NotNull
   public final Set<String> getTargetClasses() {
      return this.hooksByTarget.keySet();
   }

   private final boolean requiresExpandedFrames(ClassReader classReader, List<? extends ClassHook> hooks) {
      boolean needsExpanded = false;
      boolean needsCompressed = false;

      for (ClassHook classHook : hooks) {
         switch (TransformerRegistrySwitchMap.ordinalMap[classHook.getFrameExpansion(classReader, this.client).ordinal()]) {
            case 1:
               needsExpanded = true;
               break;
            case 2:
               needsCompressed = true;
         }
      }

      if (needsExpanded && needsCompressed) {
         throw new IllegalStateException("conflicting frame expansion rules".toString());
      } else {
         return needsExpanded;
      }
   }

   @Nullable
   public final byte[] transformClass(@NotNull String internalName, @NotNull byte[] classBytes) {
      List registeredHooks = this.hooksByTarget.get(internalName);
      if (registeredHooks == null) {
         return null;
      } else {
         List hooks = registeredHooks;
         if (hooks.isEmpty()) {
            return null;
         } else {
            ClassReader classReader = new ClassReader(classBytes);
            byte parsingOptions;
            if (this.requiresExpandedFrames(classReader, hooks)) {
               parsingOptions = 8;
            } else {
               parsingOptions = 0;
            }

            ClassNode classNode = new ClassNode();
            classReader.accept(classNode, parsingOptions);

            for (Object element : hooks) {
               ClassHook classHook = (ClassHook)element;
               classHook.transform(classNode, this.client);
            }

            ClassWriter classWriter = new ClassWriter(classReader, 1);
            ClassNode outputNode;
            ClassVisitor classVisitor;
            if (!BuildInfoLoader.getBuildInfo().isDevelop()) {
               classVisitor = classWriter;
               outputNode = classNode;
            } else {
               classVisitor = new CheckClassAdapter(classWriter);
               outputNode = classNode;
            }

            outputNode.accept(classVisitor);
            return classWriter.toByteArray();
         }
      }
   }
}
