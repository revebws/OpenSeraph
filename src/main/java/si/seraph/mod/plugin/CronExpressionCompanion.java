package si.seraph.mod.plugin;

import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Set;

import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import si.seraph.mod.util.KotlinDefaults;

public final class CronExpressionCompanion {
   private CronExpressionCompanion() {
   }

   @Nullable
   public final CronExpression parse(@NotNull String expression) {
      CharSequence trimmedInput = StringsKt.trim(expression).toString();
      boolean unusedFlag = false;
      Regex rege = new Regex("\\s+");
      byte splitLimit = 0;
      List fields = rege.split(trimmedInput, splitLimit);
      if (fields.size() != 5) {
         return null;
      } else {
         Set parsedMinutes = parseFieldWithDefaults(this, (String)fields.get(0), 0, 59, null, 8, null);
         if (parsedMinutes == null) {
            return null;
         } else {
            Set minutes = parsedMinutes;
            Set parsedHours = parseFieldWithDefaults(this, (String)fields.get(1), 0, 23, null, 8, null);
            if (parsedHours == null) {
               return null;
            } else {
               Set hours = parsedHours;
               Set parsedDaysOfMonth = parseFieldWithDefaults(this, (String)fields.get(2), 1, 31, null, 8, null);
               if (parsedDaysOfMonth == null) {
                  return null;
               } else {
                  Set daysOfMonth = parsedDaysOfMonth;
                  Set parsedMonths = this.parseField((String)fields.get(3), 1, 12, CronExpression.access$getMONTH_NAMES$cp());
                  if (parsedMonths == null) {
                     return null;
                  } else {
                     Set months = parsedMonths;
                     Set parsedDaysOfWeek = this.parseField((String)fields.get(4), 0, 7, CronExpression.access$getDAY_NAMES$cp());
                     if (parsedDaysOfWeek != null) {
                        Iterable iterable = parsedDaysOfWeek;
                        ArrayList normalizedDays = new ArrayList(CollectionsKt.collectionSizeOrDefault(iterable, 10));

                        for (Object dayValue : iterable) {
                           int day = ((Number)dayValue).intValue();
                           normalizedDays.add(day == 7 ? 0 : day);
                        }

                        Set normalizedDaySet = CollectionsKt.toSet(normalizedDays);
                        if (normalizedDaySet != null) {
                           Set daysOfWeek = normalizedDaySet;
                           String trimmedExpression = StringsKt.trim(expression).toString();
                           boolean dayOfMonthRestricted = !Intrinsics.areEqual(StringsKt.trim((String)fields.get(2)).toString(), "*");
                           boolean dayOfWeekRestricted = !Intrinsics.areEqual(StringsKt.trim((String)fields.get(4)).toString(), "*");
                           Object defaultConstructorMarker = null;
                           boolean restrictsDayOfWeek = dayOfWeekRestricted;
                           boolean restrictsDayOfMonth = dayOfMonthRestricted;
                           String normalizedExpression = trimmedExpression;
                           return new CronExpression(normalizedExpression, minutes, hours, daysOfMonth, months, daysOfWeek, restrictsDayOfMonth, restrictsDayOfWeek, (DefaultConstructorMarker)defaultConstructorMarker);
                        }
                     }

                     return null;
                  }
               }
            }
         }
      }
   }

   private final Set<Integer> parseField(String field, int min, int max, List<String> names) {
      LinkedHashSet matched = new LinkedHashSet();
      CharSequence source = StringsKt.trim(field).toString();
      char[] listSeparators = new char[]{','};

      for (String part : KotlinDefaults.split(source, listSeparators, false, 0, 6, null)) {
         if (part.length() == 0) {
            return null;
         }

         int step;
         String rangeText;
         if (KotlinDefaults.contains(part, '/', false, 2, null)) {
            source = part;
            char[] stepSeparators = new char[]{'/'};
            List stepParts = KotlinDefaults.split(source, stepSeparators, false, 0, 6, null);
            if (stepParts.size() != 2) {
               return null;
            }

            Integer parsedStep = StringsKt.toIntOrNull((String)stepParts.get(1));
            if (parsedStep == null) {
               return null;
            }

            Integer rawStep = parsedStep;
            int stepValue = rawStep.intValue();
            Integer positiveStep = stepValue > 0 ? rawStep : null;
            if (positiveStep == null) {
               return null;
            }

            step = positiveStep;
            rangeText = (String)stepParts.get(0);
         } else {
            step = 1;
            rangeText = part;
         }

         int start;
         int end;
         if (Intrinsics.areEqual(rangeText, "*")) {
            start = min;
            end = max;
         } else if (KotlinDefaults.contains(rangeText, '-', false, 2, null)) {
            source = rangeText;
            char[] rangeSeparators = new char[]{'-'};
            List bounds = KotlinDefaults.split(source, rangeSeparators, false, 0, 6, null);
            if (bounds.size() != 2) {
               return null;
            }

            Integer parsedStart = this.parseValue((String)bounds.get(0), names);
            if (parsedStart == null) {
               return null;
            }

            start = parsedStart;
            Integer parsedEnd = this.parseValue((String)bounds.get(1), names);
            if (parsedEnd == null) {
               return null;
            }

            end = parsedEnd;
         } else {
            Integer parsedSingle = this.parseValue(rangeText, names);
            if (parsedSingle == null) {
               return null;
            }

            start = parsedSingle;
            end = step == 1 ? start : max;
         }

         if (start < min || end > max || start > end) {
            return null;
         }

         for (int number = start; number <= end; number += step) {
            matched.add(number);
         }
      }

      return !matched.isEmpty() ? matched : null;
   }

   static Set parseFieldWithDefaults(CronExpressionCompanion cronExpressionCompanion, String field, int min, int max, List names, int mask, Object unused) {
      if ((mask & 8) != 0) {
         names = CollectionsKt.emptyList();
      }

      return cronExpressionCompanion.parseField(field, min, max, names);
   }

   private final Integer parseValue(String token, List<String> names) {
      String trimmed = StringsKt.trim(token).toString();
      Integer numeric = StringsKt.toIntOrNull(trimmed);
      if (numeric != null) {
         return numeric.intValue();
      } else {
         int index = names.indexOf(trimmed.toLowerCase(Locale.ROOT));
         return index >= 0 ? index + (names == CronExpression.access$getMONTH_NAMES$cp() ? 1 : 0) : null;
      }
   }

   public CronExpressionCompanion(DefaultConstructorMarker defaultConstructorMarker) {
      this();
   }
}
