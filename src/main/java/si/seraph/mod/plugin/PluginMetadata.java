package si.seraph.mod.plugin;

import java.util.List;
import java.util.Map;

import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@PluginNamedType(
   name = "plugin",
   type = PluginMetadata.class
)
public final class PluginMetadata {
   @NotNull
   private final String name;
   @Nullable
   private final String version;
   @Nullable
   private final String author;
   @Nullable
   private final String description;
   @NotNull
   private final Map<String, Object> configDefaults;
   @NotNull
   private final List<String> permissions;
   private final boolean enabled;
   @NotNull
   private final List<String> dependsOn;
   @NotNull
   private final List<String> secrets;

   public PluginMetadata(
      @NotNull String name,
      @Nullable String version,
      @Nullable String author,
      @Nullable String description,
      @NotNull Map<String, ? extends Object> configDefaults,
      @NotNull List<String> permissions,
      boolean enabled,
      @NotNull List<String> dependsOn,
      @NotNull List<String> secrets
   ) {
      this.name = name;
      this.version = version;
      this.author = author;
      this.description = description;
      this.configDefaults = (Map)configDefaults;
      this.permissions = permissions;
      this.enabled = enabled;
      this.dependsOn = dependsOn;
      this.secrets = secrets;
   }

   public PluginMetadata(
      String name,
      String version,
      String author,
      String description,
      Map configDefaults,
      List permissions,
      boolean enabled,
      List dependsOn,
      List secrets,
      int mask,
      DefaultConstructorMarker defaultConstructorMarker
   ) {
      this(
         name,
         version,
         author,
         ((mask & 8) != 0) ? "" : description,
         ((mask & 16) != 0) ? MapsKt.emptyMap() : configDefaults,
         ((mask & 32) != 0) ? CollectionsKt.emptyList() : permissions,
         (mask & 64) == 0 && enabled,
         ((mask & 128) != 0) ? CollectionsKt.emptyList() : dependsOn,
         ((mask & 256) != 0) ? CollectionsKt.emptyList() : secrets
      );
   }

   @NotNull
   public final String getName() {
      return this.name;
   }

   @Nullable
   public final String getVersion() {
      return this.version;
   }

   @Nullable
   public final String getAuthor() {
      return this.author;
   }

   @Nullable
   public final String getDescription() {
      return this.description;
   }

   @NotNull
   public final Map<String, Object> getConfigDefaults() {
      return this.configDefaults;
   }

   @NotNull
   public final List<String> getPermissions() {
      return this.permissions;
   }

   public final boolean getEnabled() {
      return this.enabled;
   }

   @NotNull
   public final List<String> getDependsOn() {
      return this.dependsOn;
   }

   @NotNull
   public final List<String> getSecrets() {
      return this.secrets;
   }

   @NotNull
   public final String component1() {
      return this.name;
   }

   @Nullable
   public final String component2() {
      return this.version;
   }

   @Nullable
   public final String component3() {
      return this.author;
   }

   @Nullable
   public final String component4() {
      return this.description;
   }

   @NotNull
   public final Map<String, Object> component5() {
      return this.configDefaults;
   }

   @NotNull
   public final List<String> component6() {
      return this.permissions;
   }

   public final boolean component7() {
      return this.enabled;
   }

   @NotNull
   public final List<String> component8() {
      return this.dependsOn;
   }

   @NotNull
   public final List<String> component9() {
      return this.secrets;
   }

   @NotNull
   public final PluginMetadata copy(
      @NotNull String name,
      @Nullable String version,
      @Nullable String author,
      @Nullable String description,
      @NotNull Map<String, ? extends Object> configDefaults,
      @NotNull List<String> permissions,
      boolean enabled,
      @NotNull List<String> dependsOn,
      @NotNull List<String> secrets
   ) {
      return new PluginMetadata(name, version, author, description, configDefaults, permissions, enabled, dependsOn, secrets);
   }

   public static PluginMetadata copy$default(
      PluginMetadata pluginMetadata,
      String name,
      String version,
      String author,
      String description,
      Map configDefaults,
      List permissions,
      boolean enabled,
      List dependsOn,
      List secrets,
      int mask,
      Object unused
   ) {
      if ((mask & 1) != 0) {
         name = pluginMetadata.name;
      }

      if ((mask & 2) != 0) {
         version = pluginMetadata.version;
      }

      if ((mask & 4) != 0) {
         author = pluginMetadata.author;
      }

      if ((mask & 8) != 0) {
         description = pluginMetadata.description;
      }

      if ((mask & 16) != 0) {
         configDefaults = pluginMetadata.configDefaults;
      }

      if ((mask & 32) != 0) {
         permissions = pluginMetadata.permissions;
      }

      if ((mask & 64) != 0) {
         enabled = pluginMetadata.enabled;
      }

      if ((mask & 128) != 0) {
         dependsOn = pluginMetadata.dependsOn;
      }

      if ((mask & 256) != 0) {
         secrets = pluginMetadata.secrets;
      }

      return pluginMetadata.copy(name, version, author, description, configDefaults, permissions, enabled, dependsOn, secrets);
   }

   @NotNull
   @Override
   public String toString() {
      return "PluginMetadata(name="
         + this.name
         + ", version="
         + this.version
         + ", author="
         + this.author
         + ", description="
         + this.description
         + ", configDefaults="
         + this.configDefaults
         + ", permissions="
         + this.permissions
         + ", enabled="
         + this.enabled
         + ", dependsOn="
         + this.dependsOn
         + ", secrets="
         + this.secrets
         + ')';
   }

   @Override
   public int hashCode() {
      int hash = this.name.hashCode();
      hash = hash * 31 + (this.version == null ? 0 : this.version.hashCode());
      hash = hash * 31 + (this.author == null ? 0 : this.author.hashCode());
      hash = hash * 31 + (this.description == null ? 0 : this.description.hashCode());
      hash = hash * 31 + this.configDefaults.hashCode();
      hash = hash * 31 + this.permissions.hashCode();
      hash = hash * 31 + Boolean.hashCode(this.enabled);
      hash = hash * 31 + this.dependsOn.hashCode();
      return hash * 31 + this.secrets.hashCode();
   }

   @Override
   public boolean equals(@Nullable Object other) {
      if (this == other) {
         return true;
      } else if (!(other instanceof PluginMetadata)) {
         return false;
      } else {
         PluginMetadata pluginMetadata = (PluginMetadata)other;
         if (!Intrinsics.areEqual(this.name, pluginMetadata.name)) {
            return false;
         } else if (!Intrinsics.areEqual(this.version, pluginMetadata.version)) {
            return false;
         } else if (!Intrinsics.areEqual(this.author, pluginMetadata.author)) {
            return false;
         } else if (!Intrinsics.areEqual(this.description, pluginMetadata.description)) {
            return false;
         } else if (!Intrinsics.areEqual(this.configDefaults, pluginMetadata.configDefaults)) {
            return false;
         } else if (!Intrinsics.areEqual(this.permissions, pluginMetadata.permissions)) {
            return false;
         } else if (this.enabled != pluginMetadata.enabled) {
            return false;
         } else {
            return Intrinsics.areEqual(this.dependsOn, pluginMetadata.dependsOn) && Intrinsics.areEqual(this.secrets, pluginMetadata.secrets);
         }
      }
   }
}
