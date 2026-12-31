package si.seraph.mod.util;

import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class BuildInfo {
   private final boolean develop;
   @NotNull
   private final String version;
   @Nullable
   private final String discriminator;

   public BuildInfo(boolean develop, @NotNull String version, @Nullable String discriminator) {
      this.develop = develop;
      this.version = version;
      this.discriminator = discriminator;
   }

   public final boolean isDevelop() {
      return this.develop;
   }

   @NotNull
   public final String getVersion() {
      return this.version;
   }

   @Nullable
   public final String getDiscriminator() {
      return this.discriminator;
   }

   @NotNull
   public final String getFullVersion() {
      StringBuilder fullVersion = new StringBuilder().append(this.version);
      if (this.discriminator != null) {
         String discriminator = this.discriminator;
         StringBuilder stringBuilder = fullVersion;
         boolean hasDiscriminator = !StringsKt.isBlank(discriminator);
         fullVersion = stringBuilder;
         String suffix = hasDiscriminator ? discriminator : null;
         if (suffix != null) {
            String presentSuffix = suffix;
            suffix = '-' + presentSuffix;
            fullVersion = stringBuilder;
            if (suffix != null) {
               return stringBuilder.append(suffix).toString();
            }
         }
      }

      return fullVersion.append("").toString();
   }

   @NotNull
   public final String getReleaseChannel() {
      if (this.discriminator != null) {
         String discriminator = this.discriminator;
         String nonBlankDiscriminator = !StringsKt.isBlank(discriminator) ? discriminator : null;
         if (nonBlankDiscriminator != null) {
            nonBlankDiscriminator = KotlinDefaults.substringBefore(nonBlankDiscriminator, '-', null, 2, null);
            if (nonBlankDiscriminator != null) {
               return nonBlankDiscriminator;
            }
         }
      }

      return "stable";
   }

   public final boolean component1() {
      return this.develop;
   }

   @NotNull
   public final String component2() {
      return this.version;
   }

   @Nullable
   public final String component3() {
      return this.discriminator;
   }

   @NotNull
   public final BuildInfo copy(boolean develop, @NotNull String version, @Nullable String discriminator) {
      return new BuildInfo(develop, version, discriminator);
   }

   @NotNull
   @Override
   public String toString() {
      return "BuildInfo(develop=" + this.develop + ", version=" + this.version + ", discriminator=" + this.discriminator + ')';
   }

   @Override
   public int hashCode() {
      int hash = Boolean.hashCode(this.develop);
      hash = hash * 31 + this.version.hashCode();
      return hash * 31 + (this.discriminator == null ? 0 : this.discriminator.hashCode());
   }

   @Override
   public boolean equals(@Nullable Object other) {
      if (this == other) {
         return true;
      } else if (!(other instanceof BuildInfo)) {
         return false;
      } else {
         BuildInfo buildInfo = (BuildInfo)other;
         if (this.develop != buildInfo.develop) {
            return false;
         } else {
            return Intrinsics.areEqual(this.version, buildInfo.version) && Intrinsics.areEqual(this.discriminator, buildInfo.discriminator);
         }
      }
   }
}
