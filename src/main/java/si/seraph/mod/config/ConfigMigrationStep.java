package si.seraph.mod.config;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import org.jetbrains.annotations.NotNull;

final class ConfigMigrationStep {
   private final int version;
   @NotNull
   private final String summary;
   @NotNull
   private final Function1<ConfigFieldMove, Unit> apply;

   public ConfigMigrationStep(int version, @NotNull String summary, @NotNull Function1<? super ConfigFieldMove, Unit> apply) {
      this.version = version;
      this.summary = summary;
      this.apply = (Function1)apply;
   }

   public final int getVersion() {
      return this.version;
   }

   @NotNull
   public final String getSummary() {
      return this.summary;
   }

   @NotNull
   public final Function1<ConfigFieldMove, Unit> getApply() {
      return this.apply;
   }
}
