package si.seraph.mod.config;

import java.lang.annotation.Annotation;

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
public enum AlertDisplayType {
   Chat,
   Title,
   Sound;

   @NotNull
   public static final AlertDisplayTypeCompanion Companion = new AlertDisplayTypeCompanion(null);
   @NotNull
   private static final Lazy<KSerializer<Object>> childSerializerCache = LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, () -> {
      Enum[] enums = values();
      String[] serialNames = new String[]{"chat", "title", "sound"};
      Annotation[][] annotations = new Annotation[][]{null, null, null};
      return EnumsKt.createAnnotatedEnumSerializer("si.seraph.B.V.c6", enums, serialNames, annotations, null);
   });
   private static final AlertDisplayType[] alertDisplayTypes = createValues();
   private static final EnumEntries enumEntries = EnumEntriesKt.enumEntries(alertDisplayTypes);

   @NotNull
   public static EnumEntries<AlertDisplayType> getEnumEntries() {
      return enumEntries;
   }

   private static final AlertDisplayType[] createValues() {
      return new AlertDisplayType[]{Chat, Title, Sound};
   }

   public static final Lazy getChildSerializerCache() {
      return childSerializerCache;
   }
}
