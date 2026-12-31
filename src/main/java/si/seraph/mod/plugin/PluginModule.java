package si.seraph.mod.plugin;

import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class PluginModule {
   @NotNull
   private String moduleName;
   @Nullable
   private String displayName;

   public PluginModule(@NotNull String moduleName, @Nullable String displayName) {
      this.moduleName = moduleName;
      this.displayName = displayName;
   }

   public PluginModule(String moduleName, String displayName, int mask, DefaultConstructorMarker defaultConstructorMarker) {
      this(moduleName, ((mask & 2) != 0) ? null : displayName);
   }

   @NotNull
   public final String getModuleName() {
      return this.moduleName;
   }

   public final void setModuleName(@NotNull String value) {
      this.moduleName = value;
   }

   @Nullable
   public final String getDisplayName() {
      return this.displayName;
   }

   public final void setDisplayName(@Nullable String displayName) {
      this.displayName = displayName;
   }
}
