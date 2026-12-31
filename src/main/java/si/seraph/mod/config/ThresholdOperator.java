package si.seraph.mod.config;

import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.internal.EnumsKt;
import org.jetbrains.annotations.NotNull;

@Serializable
public enum ThresholdOperator {
   GTE,
   LTE;

   @NotNull
   public static final ThresholdOperatorCompanion Companion = new ThresholdOperatorCompanion(null);
   @NotNull
   private static final Lazy<KSerializer<Object>> childSerializerCache = (Lazy)LazyKt.lazy(
      LazyThreadSafetyMode.PUBLICATION, () -> EnumsKt.createSimpleEnumSerializer("si.seraph.B.V.r", values())
   );
   private static final ThresholdOperator[] thresholdOperators = createValues();
   private static final EnumEntries enumEntries = EnumEntriesKt.enumEntries(thresholdOperators);

   @NotNull
   public static EnumEntries<ThresholdOperator> getEnumEntries() {
      return enumEntries;
   }

   private static final ThresholdOperator[] createValues() {
      return new ThresholdOperator[]{GTE, LTE};
   }

   public static final Lazy getChildSerializerCache() {
      return childSerializerCache;
   }
}
