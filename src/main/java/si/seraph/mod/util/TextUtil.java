package si.seraph.mod.util;

import java.text.NumberFormat;
import java.time.Instant;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.time.temporal.ChronoUnit;
import java.util.Map.Entry;
import java.util.Map;

import kotlin.jvm.functions.Function1;
import kotlin.text.Regex;
import org.jetbrains.annotations.NotNull;

public final class TextUtil {
   @NotNull
   private static final Regex ampersandCodePattern = new Regex("&(?=[0-9a-fk-orA-FK-OR])");

   public static final double safeDivide(int numerator, int denominator) {
      return denominator == 0 ? 0.0 : (double)numerator / denominator;
   }

   @NotNull
   public static final String translateColorCodes(@NotNull String receiver) {
      CharSequence input = receiver;
      Regex rege = ampersandCodePattern;
      String sectionSign = "§";
      return rege.replace(input, sectionSign);
   }

   @NotNull
   public static final String fillPlaceholders(@NotNull String receiver, @NotNull Map<String, String> values) {
      String filled = translateColorCodes(receiver);

      for (Entry placeholder : values.entrySet()) {
         String key = (String)placeholder.getKey();
         String replacement = (String)placeholder.getValue();
         filled = KotlinDefaults.replace(filled, "{{" + key + "}}", replacement, false, 4, null);
      }

      return filled;
   }

   @NotNull
   public static final String formatNumber(double number) {
      NumberFormat numberFormat = NumberFormat.getNumberInstance();
      numberFormat.setMaximumFractionDigits(2);
      numberFormat.setMinimumFractionDigits(0);
      return numberFormat.format(number);
   }

   @NotNull
   public static final String formatTimeAgo(long timestamp) {
      Function1<Long, String> pluralSuffix = amount -> amount > 1L ? "s" : "";
      LocalDateTime localDateTime = LocalDateTime.now(ZoneId.systemDefault());
      LocalDateTime then = LocalDateTime.ofInstant(Instant.ofEpochMilli(timestamp), ZoneId.systemDefault());
      long years = then.until(localDateTime, ChronoUnit.YEARS);
      if (years > 0L) {
         return years + " year" + pluralSuffix.invoke(years) + " ago";
      } else {
         long months = then.until(localDateTime, ChronoUnit.MONTHS);
         if (months > 0L) {
            return months + " month" + pluralSuffix.invoke(months) + " ago";
         } else {
            long days = then.until(localDateTime, ChronoUnit.DAYS);
            if (days > 0L) {
               return days + " day" + pluralSuffix.invoke(days) + " ago";
            } else {
               long hours = then.until(localDateTime, ChronoUnit.HOURS);
               if (hours > 0L) {
                  return hours + " hour" + pluralSuffix.invoke(hours) + " ago";
               } else {
                  long minutes = then.until(localDateTime, ChronoUnit.MINUTES);
                  if (minutes > 0L) {
                     return minutes + " minute" + pluralSuffix.invoke(minutes) + " ago";
                  } else {
                     long seconds = then.until(localDateTime, ChronoUnit.SECONDS);
                     return seconds > 0L ? seconds + " second" + pluralSuffix.invoke(seconds) + " ago" : "just now";
                  }
               }
            }
         }
      }
   }
}
