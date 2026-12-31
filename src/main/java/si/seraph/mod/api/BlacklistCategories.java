package si.seraph.mod.api;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Locale;
import java.util.Map;

import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import si.seraph.mod.util.KotlinDefaults;

public final class BlacklistCategories {
   @NotNull
   public static final BlacklistCategories INSTANCE = new BlacklistCategories();
   @NotNull
   private static final Map<String, String> categoryAliases;
   @NotNull
   private static final List<String> categoryInputs;

   private BlacklistCategories() {
   }

   @NotNull
   public final Map<String, String> getCategoryAliases() {
      return categoryAliases;
   }

   @NotNull
   public final List<String> getCategoryInputs() {
      return categoryInputs;
   }

   @NotNull
   public final String resolveCategory(@NotNull String input) {
      String category = categoryAliases.get(input);
      if (category == null) {
         category = input;
      }

      return category;
   }

   @NotNull
   public final String formatCategoryName(@Nullable String category) {
      String trimmed = category != null ? StringsKt.trim(category).toString() : null;
      if (trimmed == null) {
         trimmed = "";
      }

      String normalized = trimmed;
      if (normalized.length() == 0) {
         return "";
      } else {
         CharSequence spaced = KotlinDefaults.replace(normalized, '_', ' ', false, 4, null);
         char[] delimiters = new char[]{' '};
         Iterable iterable = KotlinDefaults.split(spaced, delimiters, false, 0, 6, null);
         ArrayList words = new ArrayList();

         for (Object part : iterable) {
            String partText = (String)part;
            if (partText.length() > 0) {
               words.add(part);
            }
         }

         return KotlinDefaults.joinToString(words, " ", null, null, 0, null, word -> {
            String lowercase = ((String)word).toLowerCase(Locale.ROOT);
            String capitalized;
            if (lowercase.length() > 0) {
               StringBuilder builder = new StringBuilder();
               char firstChar = lowercase.charAt(0);
               StringBuilder stringBuilder = builder;
               capitalized = String.valueOf(firstChar);
               Intrinsics.checkNotNull(capitalized, "null cannot be cast to non-null type java.lang.String");
               StringBuilder withInitial = stringBuilder.append(capitalized.toUpperCase(Locale.ROOT));
               byte restStart = 1;
               capitalized = withInitial.append(lowercase.substring(restStart)).toString();
            } else {
               capitalized = lowercase;
            }

            return capitalized;
         }, 30, null);
      }
   }

   static {
      Pair[] pairs = new Pair[]{
         TuplesKt.to("cc", "cheating_closet"),
         TuplesKt.to("s", "sniping"),
         TuplesKt.to("bc", "cheating_blatant"),
         TuplesKt.to("a", "alt"),
         TuplesKt.to("ps", "sniping_potential"),
         TuplesKt.to("bot", "bot"),
         TuplesKt.to("ls", "sniper_legit"),
         TuplesKt.to("c", "caution"),
         TuplesKt.to("al", "annoy_list"),
         TuplesKt.to("ck", "cookie")
      };
      categoryAliases = MapsKt.mapOf(pairs);
      Collection aliasKeys = CollectionsKt.toList(categoryAliases.keySet());
      Iterable iterable = categoryAliases.values();
      Collection baseInputs = aliasKeys;
      ArrayList extraCategories = new ArrayList();

      for (Object categoryCandidate : iterable) {
         String categoryName = (String)categoryCandidate;
         if (!categoryAliases.containsKey(categoryName)) {
            extraCategories.add(categoryCandidate);
         }
      }

      categoryInputs = CollectionsKt.plus(baseInputs, extraCategories);
   }
}
