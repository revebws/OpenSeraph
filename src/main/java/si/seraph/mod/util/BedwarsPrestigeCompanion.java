package si.seraph.mod.util;

import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.Locale;
import java.util.NoSuchElementException;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;

public final class BedwarsPrestigeCompanion {
   private BedwarsPrestigeCompanion() {
   }

   @NotNull
   public final String formatDefault(int stars) {
      int unsignedStars = KotlinInterop.constructUInt(RangesKt.coerceAtLeast(stars, 0));
      List enumEntries = BedwarsPrestige.getEnumEntries();
      ListIterator listIterator = enumEntries.listIterator(enumEntries.size());

      while (listIterator.hasPrevious()) {
         Object candidate = listIterator.previous();
         BedwarsPrestige candidatePrestige = (BedwarsPrestige)candidate;
         if (Integer.compareUnsigned(unsignedStars, candidatePrestige.getRequiredStars()) >= 0) {
            BedwarsPrestige bedwarsPrestige = (BedwarsPrestige)candidate;
            return (String)BedwarsPrestige.getFormatterOf(bedwarsPrestige).invoke(Integer.toUnsignedString(unsignedStars));
         }
      }

      throw new NoSuchElementException("List contains no element matching the predicate.");
   }

   @NotNull
   public final String formatWithScheme(int stars, @NotNull String schemeName, @NotNull String activeStar, @NotNull String activeBracket) {
      String prestigeName = StringsKt.removePrefix(schemeName, "prestige_scheme_").toUpperCase(Locale.ROOT);
      Iterable enumEntries = BedwarsPrestige.getEnumEntries();
      Iterator iterator = enumEntries.iterator();

      Object matched;
      while (true) {
         if (iterator.hasNext()) {
            Object candidate = iterator.next();
            BedwarsPrestige bedwarsPrestige = (BedwarsPrestige)candidate;
            if (!Intrinsics.areEqual(bedwarsPrestige.name(), prestigeName)) {
               continue;
            }

            matched = candidate;
            break;
         }

         matched = null;
         break;
      }

      label16: {
         matched = (BedwarsPrestige)matched;
         if ((BedwarsPrestige)matched != null) {
            matched = (String)BedwarsPrestige.getFormatterOf((BedwarsPrestige)matched).invoke(String.valueOf(RangesKt.coerceAtLeast(stars, 0)));
            if (matched != null) {
               break label16;
            }
         }

         matched = this.formatDefault(stars);
      }

      String template = (String)matched;
      template = this.applyBracket(activeBracket, template);
      return this.applyStar(activeStar, template);
   }

   public static String formatWithSchemeDefault(BedwarsPrestigeCompanion bedwarsPrestigeCompanion, int stars, String schemeName, String activeStar, String activeBracket, int mask, Object unused) {
      if ((mask & 8) != 0) {
         activeBracket = "";
      }

      return bedwarsPrestigeCompanion.formatWithScheme(stars, schemeName, activeStar, activeBracket);
   }

   @NotNull
   public final String applyStar(@NotNull String activeStar, @NotNull String template) {
      switch (activeStar) {
         case "star_black_outlined":
            return KotlinDefaults.replace(template, "%STAR%", "✭", false, 4, null);
            
         case "star_white_outlined":
            return KotlinDefaults.replace(template, "%STAR%", "⚝", false, 4, null);
            
         case "star_pinwheel":
            return KotlinDefaults.replace(template, "%STAR%", "✵", false, 4, null);
            
         case "star_four_clubs":
            return KotlinDefaults.replace(template, "%STAR%", "✥", false, 4, null);
            
         case "star_white_circled":
            return KotlinDefaults.replace(template, "%STAR%", "✪", false, 4, null);
            
         case "star_nautical":
            return KotlinDefaults.replace(template, "%STAR%", "✯", false, 4, null);
            
         case "star_four_pointed":
            return KotlinDefaults.replace(template, "%STAR%", "✦", false, 4, null);
            
         case "star_hollow":
            return KotlinDefaults.replace(template, "%STAR%", "✰", false, 4, null);
            
         case "star_black_open":
            return KotlinDefaults.replace(template, "%STAR%", "✫", false, 4, null);
      }

      return KotlinDefaults.replace(template, "%STAR%", "✫", false, 4, null);
   }

   @NotNull
   public final String applyBracket(@NotNull String activeBracket, @NotNull String template) {
      switch (activeBracket) {
         case "prestige_bracket_parentheses":
            return KotlinDefaults.replace(KotlinDefaults.replace(template, "%STARTBRACKET%", "(", false, 4, null), "%ENDBRACKET%", ")", false, 4, null);
            
         case "prestige_bracket_curly":
            return KotlinDefaults.replace(KotlinDefaults.replace(template, "%STARTBRACKET%", "{", false, 4, null), "%ENDBRACKET%", "}", false, 4, null);
            
         case "prestige_bracket_angled":
            return KotlinDefaults.replace(KotlinDefaults.replace(template, "%STARTBRACKET%", "<", false, 4, null), "%ENDBRACKET%", ">", false, 4, null);
            
         case "prestige_bracket_double_angle":
            return KotlinDefaults.replace(KotlinDefaults.replace(template, "%STARTBRACKET%", "«", false, 4, null), "%ENDBRACKET%", "»", false, 4, null);
      }

      return KotlinDefaults.replace(KotlinDefaults.replace(template, "%STARTBRACKET%", "[", false, 4, null), "%ENDBRACKET%", "]", false, 4, null);
   }

   public BedwarsPrestigeCompanion(DefaultConstructorMarker defaultConstructorMarker) {
      this();
   }
}
