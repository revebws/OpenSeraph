package si.seraph.mod.plugin;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.mozilla.javascript.Function;
import org.mozilla.javascript.Scriptable;

final class ScriptListener {
   private final int id;
   @NotNull
   private final PluginModule context;
   @NotNull
   private final Scriptable scope;
   @NotNull
   private final Function fn;

   public ScriptListener(int id, @NotNull PluginModule context, @NotNull Scriptable scope, @NotNull Function fn) {
      this.id = id;
      this.context = context;
      this.scope = scope;
      this.fn = fn;
   }

   public final int getId() {
      return this.id;
   }

   @NotNull
   public final PluginModule getContext() {
      return this.context;
   }

   @NotNull
   public final Scriptable getScope() {
      return this.scope;
   }

   @NotNull
   public final Function getFn() {
      return this.fn;
   }

   @NotNull
   public final String getPluginName() {
      return this.context.getModuleName();
   }

   public final int component1() {
      return this.id;
   }

   @NotNull
   public final PluginModule component2() {
      return this.context;
   }

   @NotNull
   public final Scriptable component3() {
      return this.scope;
   }

   @NotNull
   public final Function component4() {
      return this.fn;
   }

   @NotNull
   public final ScriptListener copy(int id, @NotNull PluginModule context, @NotNull Scriptable scope, @NotNull Function fn) {
      return new ScriptListener(id, context, scope, fn);
   }

   @NotNull
   @Override
   public String toString() {
      return "ScriptListener(id=" + this.id + ", context=" + this.context + ", scope=" + this.scope + ", fn=" + this.fn + ')';
   }

   @Override
   public int hashCode() {
      int hash = Integer.hashCode(this.id);
      hash = hash * 31 + this.context.hashCode();
      hash = hash * 31 + this.scope.hashCode();
      return hash * 31 + this.fn.hashCode();
   }

   @Override
   public boolean equals(@Nullable Object other) {
      if (this == other) {
         return true;
      } else if (!(other instanceof ScriptListener)) {
         return false;
      } else {
         ScriptListener scriptListener = (ScriptListener)other;
         if (this.id != scriptListener.id) {
            return false;
         } else if (!Intrinsics.areEqual(this.context, scriptListener.context)) {
            return false;
         } else {
            return Intrinsics.areEqual(this.scope, scriptListener.scope) && Intrinsics.areEqual(this.fn, scriptListener.fn);
         }
      }
   }
}
