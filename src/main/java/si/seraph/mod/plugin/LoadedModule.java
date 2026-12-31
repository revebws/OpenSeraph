package si.seraph.mod.plugin;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.mozilla.javascript.Scriptable;

final class LoadedModule {
   @NotNull
   private final String name;
   @NotNull
   private final PluginModule context;
   @NotNull
   private final Scriptable scope;
   @NotNull
   private final Scriptable exports;
   @NotNull
   private final String source;

   public LoadedModule(@NotNull String name, @NotNull PluginModule context, @NotNull Scriptable scope, @NotNull Scriptable exports, @NotNull String source) {
      this.name = name;
      this.context = context;
      this.scope = scope;
      this.exports = exports;
      this.source = source;
   }

   @NotNull
   public final String getName() {
      return this.name;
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
   public final Scriptable getExports() {
      return this.exports;
   }

   @NotNull
   public final String getSource() {
      return this.source;
   }

   @NotNull
   public final String component1() {
      return this.name;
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
   public final Scriptable component4() {
      return this.exports;
   }

   @NotNull
   public final String component5() {
      return this.source;
   }

   @NotNull
   public final LoadedModule copy(
      @NotNull String name, @NotNull PluginModule context, @NotNull Scriptable scope, @NotNull Scriptable exports, @NotNull String source
   ) {
      return new LoadedModule(name, context, scope, exports, source);
   }

   @NotNull
   @Override
   public String toString() {
      return "LoadedModule(name="
         + this.name
         + ", context="
         + this.context
         + ", scope="
         + this.scope
         + ", exports="
         + this.exports
         + ", source="
         + this.source
         + ')';
   }

   @Override
   public int hashCode() {
      int hash = this.name.hashCode();
      hash = hash * 31 + this.context.hashCode();
      hash = hash * 31 + this.scope.hashCode();
      hash = hash * 31 + this.exports.hashCode();
      return hash * 31 + this.source.hashCode();
   }

   @Override
   public boolean equals(@Nullable Object other) {
      if (this == other) {
         return true;
      } else if (!(other instanceof LoadedModule)) {
         return false;
      } else {
         LoadedModule loadedModule = (LoadedModule)other;
         if (!Intrinsics.areEqual(this.name, loadedModule.name)) {
            return false;
         } else if (!Intrinsics.areEqual(this.context, loadedModule.context)) {
            return false;
         } else if (!Intrinsics.areEqual(this.scope, loadedModule.scope)) {
            return false;
         } else {
            return Intrinsics.areEqual(this.exports, loadedModule.exports) && Intrinsics.areEqual(this.source, loadedModule.source);
         }
      }
   }
}
