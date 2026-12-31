package si.seraph.mod.config;

import java.util.Comparator;

import kotlin.comparisons.ComparisonsKt;

public final class ConfigMigratorComparator implements Comparator {
   @Override
   public final int compare(Object first, Object second) {
      ConfigMigrationStep configMigrationStep = (ConfigMigrationStep)first;
      Comparable firstVersion = configMigrationStep.getVersion();
      configMigrationStep = (ConfigMigrationStep)second;
      Comparable comparedVersion = firstVersion;
      return ComparisonsKt.compareValues(comparedVersion, configMigrationStep.getVersion());
   }
}
