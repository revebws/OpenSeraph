package si.seraph.mod.plugin;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

final class DiscoveredPlugin {
   @NotNull
   private final String fileName;
   @NotNull
   private final String pluginName;
   @NotNull
   private final String source;
   @NotNull
   private final String prepared;

   public DiscoveredPlugin(@NotNull String fileName, @NotNull String pluginName, @NotNull String source, @NotNull String prepared) {
      this.fileName = fileName;
      this.pluginName = pluginName;
      this.source = source;
      this.prepared = prepared;
   }

   @NotNull
   public final String getFileName() {
      return this.fileName;
   }

   @NotNull
   public final String getPluginName() {
      return this.pluginName;
   }

   @NotNull
   public final String getSource() {
      return this.source;
   }

   @NotNull
   public final String getPrepared() {
      return this.prepared;
   }

   @NotNull
   public final String component1() {
      return this.fileName;
   }

   @NotNull
   public final String component2() {
      return this.pluginName;
   }

   @NotNull
   public final String component3() {
      return this.source;
   }

   @NotNull
   public final String component4() {
      return this.prepared;
   }

   @NotNull
   public final DiscoveredPlugin copy(@NotNull String fileName, @NotNull String pluginName, @NotNull String source, @NotNull String prepared) {
      return new DiscoveredPlugin(fileName, pluginName, source, prepared);
   }

   @NotNull
   @Override
   public String toString() {
      return "DiscoveredPlugin(fileName=" + this.fileName + ", pluginName=" + this.pluginName + ", source=" + this.source + ", prepared=" + this.prepared + ')';
   }

   @Override
   public int hashCode() {
      int hash = this.fileName.hashCode();
      hash = hash * 31 + this.pluginName.hashCode();
      hash = hash * 31 + this.source.hashCode();
      return hash * 31 + this.prepared.hashCode();
   }

   @Override
   public boolean equals(@Nullable Object other) {
      if (this == other) {
         return true;
      } else if (!(other instanceof DiscoveredPlugin)) {
         return false;
      } else {
         DiscoveredPlugin discoveredPlugin = (DiscoveredPlugin)other;
         if (!Intrinsics.areEqual(this.fileName, discoveredPlugin.fileName)) {
            return false;
         } else if (!Intrinsics.areEqual(this.pluginName, discoveredPlugin.pluginName)) {
            return false;
         } else {
            return Intrinsics.areEqual(this.source, discoveredPlugin.source) && Intrinsics.areEqual(this.prepared, discoveredPlugin.prepared);
         }
      }
   }
}
