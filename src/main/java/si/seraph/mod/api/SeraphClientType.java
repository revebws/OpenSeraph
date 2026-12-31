package si.seraph.mod.api;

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
public enum SeraphClientType {
   LUNAR,
   BADLION,
   ESSENTIAL,
   FEATHER,
   LABYMOD,
   UNKNOWN;

   @NotNull
   public static final SeraphClientTypeCompanion Companion = new SeraphClientTypeCompanion(null);
   @NotNull
   private static final Lazy<KSerializer<Object>> childSerializerCache = (Lazy)LazyKt.lazy(
      LazyThreadSafetyMode.PUBLICATION, () -> EnumsKt.createSimpleEnumSerializer("si.seraph.mod.api.SeraphClientData.Client", values())
   );
   private static final SeraphClientType[] seraphClientTypes = buildValues();
   private static final EnumEntries enumEntries = EnumEntriesKt.enumEntries(seraphClientTypes);

   @NotNull
   public static EnumEntries<SeraphClientType> getEnumEntries() {
      return enumEntries;
   }

   private static final SeraphClientType[] buildValues() {
      return new SeraphClientType[]{LUNAR, BADLION, ESSENTIAL, FEATHER, LABYMOD, UNKNOWN};
   }

   public static final Lazy getChildSerializerCache() {
      return childSerializerCache;
   }
}
