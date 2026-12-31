package si.seraph.mod.api;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

enum ApiKeySource {
   HYPIXEL,
   HYPIXEL_PROXY,
   CUSTOM,
   SERAPH;

   private static final ApiKeySource[] apiKeySources = buildValues();
   private static final EnumEntries enumEntries = EnumEntriesKt.enumEntries(apiKeySources);

   @NotNull
   public static EnumEntries<ApiKeySource> getEnumEntries() {
      return enumEntries;
   }

   private static final ApiKeySource[] buildValues() {
      return new ApiKeySource[]{HYPIXEL, HYPIXEL_PROXY, CUSTOM, SERAPH};
   }
}
