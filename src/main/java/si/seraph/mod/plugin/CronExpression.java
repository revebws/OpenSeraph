package si.seraph.mod.plugin;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Set;

import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class CronExpression {
   @NotNull
   public static final CronExpressionCompanion Companion = new CronExpressionCompanion(null);
   @NotNull
   private final String expression;
   @NotNull
   private final Set<Integer> minutes;
   @NotNull
   private final Set<Integer> hours;
   @NotNull
   private final Set<Integer> daysOfMonth;
   @NotNull
   private final Set<Integer> months;
   @NotNull
   private final Set<Integer> daysOfWeek;
   private final boolean restrictsDayOfMonth;
   private final boolean restrictsDayOfWeek;
   @NotNull
   private static final List<String> MONTH_NAMES;
   @NotNull
   private static final List<String> DAY_NAMES;

   private CronExpression(
      String expression, Set<Integer> minutes, Set<Integer> hours, Set<Integer> daysOfMonth, Set<Integer> months, Set<Integer> daysOfWeek, boolean restrictsDayOfMonth, boolean restrictsDayOfWeek
   ) {
      this.expression = expression;
      this.minutes = minutes;
      this.hours = hours;
      this.daysOfMonth = daysOfMonth;
      this.months = months;
      this.daysOfWeek = daysOfWeek;
      this.restrictsDayOfMonth = restrictsDayOfMonth;
      this.restrictsDayOfWeek = restrictsDayOfWeek;
   }

   @NotNull
   @Override
   public String toString() {
      return this.expression;
   }

   @Nullable
   public final LocalDateTime nextAfter(@NotNull LocalDateTime from) {
      LocalDateTime localDateTime = from.withSecond(0).withNano(0).plusMinutes(1L);
      LocalDateTime limit = from.plusYears(4L);

      while (localDateTime.isBefore(limit)) {
         if (!this.months.contains(localDateTime.getMonthValue())) {
            localDateTime = localDateTime.plusMonths(1L).withDayOfMonth(1).withHour(0).withMinute(0);
         } else if (!this.matchesDay(localDateTime)) {
            localDateTime = localDateTime.plusDays(1L).withHour(0).withMinute(0);
         } else if (!this.hours.contains(localDateTime.getHour())) {
            localDateTime = localDateTime.plusHours(1L).withMinute(0);
         } else {
            if (this.minutes.contains(localDateTime.getMinute())) {
               return localDateTime;
            }

            localDateTime = localDateTime.plusMinutes(1L);
         }
      }

      return null;
   }

   private final boolean matchesDay(LocalDateTime localDateTime) {
      boolean matchesDayOfMonth = this.daysOfMonth.contains(localDateTime.getDayOfMonth());
      boolean matchesDayOfWeek = this.daysOfWeek.contains(localDateTime.getDayOfWeek().getValue() % 7);
      return this.restrictsDayOfMonth && this.restrictsDayOfWeek ? matchesDayOfMonth || matchesDayOfWeek : (this.restrictsDayOfMonth ? matchesDayOfMonth : (!this.restrictsDayOfWeek || matchesDayOfWeek));
   }

   public static final List access$getMONTH_NAMES$cp() {
      return MONTH_NAMES;
   }

   public static final List access$getDAY_NAMES$cp() {
      return DAY_NAMES;
   }

   public CronExpression(
      String expression, Set minutes, Set hours, Set daysOfMonth, Set months, Set daysOfWeek, boolean restrictsDayOfMonth, boolean restrictsDayOfWeek, DefaultConstructorMarker defaultConstructorMarker
   ) {
      this(expression, minutes, hours, daysOfMonth, months, daysOfWeek, restrictsDayOfMonth, restrictsDayOfWeek);
   }

   static {
      String[] names = new String[]{"jan", "feb", "mar", "apr", "may", "jun", "jul", "aug", "sep", "oct", "nov", "dec"};
      MONTH_NAMES = CollectionsKt.listOf(names);
      names = new String[]{"sun", "mon", "tue", "wed", "thu", "fri", "sat"};
      DAY_NAMES = CollectionsKt.listOf(names);
   }
}
