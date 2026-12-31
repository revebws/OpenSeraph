package si.seraph.mod.util;

import java.io.File;
import java.nio.charset.Charset;
import java.nio.file.OpenOption;
import java.nio.file.Path;
import java.util.Comparator;
import java.util.List;

import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.concurrent.ThreadsKt;
import kotlin.io.FilesKt;
import kotlin.io.encoding.Base64;
import kotlin.io.path.PathsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.sequences.Sequence;
import kotlin.text.Charsets;
import kotlin.text.MatchResult;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import kotlinx.serialization.json.Json;
import kotlinx.serialization.json.JsonBuilder;
import kotlinx.serialization.json.JsonKt;
import lombok.SneakyThrows;

public final class KotlinDefaults {
   public static String joinToString(
      byte[] array,
      CharSequence separator,
      CharSequence prefix,
      CharSequence postfi,
      int limit,
      CharSequence truncated,
      Function1<? super Byte, ? extends CharSequence> transform,
      int mask,
      Object unused
   ) {
      if ((mask & 1) != 0) {
         separator = ", ";
      }

      if ((mask & 2) != 0) {
         prefix = "";
      }

      if ((mask & 4) != 0) {
         postfi = "";
      }

      if ((mask & 8) != 0) {
         limit = -1;
      }

      if ((mask & 16) != 0) {
         truncated = "...";
      }

      if ((mask & 32) != 0) {
         transform = null;
      }

      return ArraysKt.joinToString(array, separator, prefix, postfi, limit, truncated, transform);
   }

   public static <T> int binarySearch(List<? extends T> items, T element, Comparator<? super T> comparator, int fromIndex, int toIndex, int mask, Object unused) {
      if ((mask & 4) != 0) {
         fromIndex = 0;
      }

      if ((mask & 8) != 0) {
         toIndex = items.size();
      }

      return CollectionsKt.binarySearch(items, element, comparator, fromIndex, toIndex);
   }

   public static <T> String joinToString(
      Iterable<? extends T> iterable,
      CharSequence separator,
      CharSequence prefix,
      CharSequence postfi,
      int limit,
      CharSequence truncated,
      Function1<? super T, ? extends CharSequence> transform,
      int mask,
      Object unused
   ) {
      if ((mask & 1) != 0) {
         separator = ", ";
      }

      if ((mask & 2) != 0) {
         prefix = "";
      }

      if ((mask & 4) != 0) {
         postfi = "";
      }

      if ((mask & 8) != 0) {
         limit = -1;
      }

      if ((mask & 16) != 0) {
         truncated = "...";
      }

      if ((mask & 32) != 0) {
         transform = null;
      }

      return CollectionsKt.joinToString(iterable, separator, prefix, postfi, limit, truncated, transform);
   }

   public static Thread thread(boolean start, boolean isDaemon, ClassLoader contextClassLoader, String name, int priority, Function0<Unit> block, int mask, Object unused) {
      if ((mask & 1) != 0) {
         start = true;
      }

      if ((mask & 2) != 0) {
         isDaemon = false;
      }

      if ((mask & 4) != 0) {
         contextClassLoader = null;
      }

      if ((mask & 8) != 0) {
         name = null;
      }

      if ((mask & 16) != 0) {
         priority = -1;
      }

      return ThreadsKt.thread(start, isDaemon, contextClassLoader, name, priority, block);
   }

   public static String readText(File file, Charset charset, int mask, Object unused) {
      if ((mask & 1) != 0) {
         charset = Charsets.UTF_8;
      }

      return FilesKt.readText(file, charset);
   }

   public static void writeText(File file, String text, Charset charset, int mask, Object unused) {
      if ((mask & 2) != 0) {
         charset = Charsets.UTF_8;
      }

      FilesKt.writeText(file, text, charset);
   }

   public static byte[] decode(Base64 base64, CharSequence source, int startIndex, int endIndex, int mask, Object marker) {
      if (marker != null) {
         throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: decode");
      } else {
         if ((mask & 2) != 0) {
            startIndex = 0;
         }

         if ((mask & 4) != 0) {
            endIndex = source.length();
         }

         return base64.decode(source, startIndex, endIndex);
      }
   }

   @SneakyThrows
   public static List<Path> listDirectoryEntries(Path directory, String glob, int mask, Object unused) {
      if ((mask & 1) != 0) {
         glob = "*";
      }

      return PathsKt.listDirectoryEntries(directory, glob);
   }

   @SneakyThrows
   public static String readText(Path path, Charset charset, int mask, Object unused) {
      if ((mask & 1) != 0) {
         charset = Charsets.UTF_8;
      }

      return PathsKt.readText(path, charset);
   }

   @SneakyThrows
   public static void writeText(Path path, CharSequence text, Charset charset, OpenOption[] options, int mask, Object unused) {
      if ((mask & 2) != 0) {
         charset = Charsets.UTF_8;
      }

      PathsKt.writeText(path, text, charset, options);
   }

   public static MatchResult find(Regex rege, CharSequence input, int startIndex, int mask, Object unused) {
      if ((mask & 2) != 0) {
         startIndex = 0;
      }

      return rege.find(input, startIndex);
   }

   public static Sequence<MatchResult> findAll(Regex rege, CharSequence input, int startIndex, int mask, Object unused) {
      if ((mask & 2) != 0) {
         startIndex = 0;
      }

      return rege.findAll(input, startIndex);
   }

   public static boolean contains(CharSequence source, char target, boolean ignoreCase, int mask, Object unused) {
      if ((mask & 2) != 0) {
         ignoreCase = false;
      }

      return StringsKt.contains(source, target, ignoreCase);
   }

   public static boolean contains(CharSequence source, CharSequence target, boolean ignoreCase, int mask, Object unused) {
      if ((mask & 2) != 0) {
         ignoreCase = false;
      }

      return StringsKt.contains(source, target, ignoreCase);
   }

   public static boolean endsWith(String source, String suffix, boolean ignoreCase, int mask, Object unused) {
      if ((mask & 2) != 0) {
         ignoreCase = false;
      }

      return StringsKt.endsWith(source, suffix, ignoreCase);
   }

   public static int indexOf(CharSequence source, String target, int startIndex, boolean ignoreCase, int mask, Object unused) {
      if ((mask & 2) != 0) {
         startIndex = 0;
      }

      if ((mask & 4) != 0) {
         ignoreCase = false;
      }

      return StringsKt.indexOf(source, target, startIndex, ignoreCase);
   }

   public static int lastIndexOf(CharSequence source, String target, int startIndex, boolean ignoreCase, int mask, Object unused) {
      if ((mask & 2) != 0) {
         startIndex = StringsKt.getLastIndex(source);
      }

      if ((mask & 4) != 0) {
         ignoreCase = false;
      }

      return StringsKt.lastIndexOf(source, target, startIndex, ignoreCase);
   }

   public static String replace(String source, char oldChar, char newChar, boolean ignoreCase, int mask, Object unused) {
      if ((mask & 4) != 0) {
         ignoreCase = false;
      }

      return StringsKt.replace(source, oldChar, newChar, ignoreCase);
   }

   public static String replace(String source, String oldText, String newText, boolean ignoreCase, int mask, Object unused) {
      if ((mask & 4) != 0) {
         ignoreCase = false;
      }

      return StringsKt.replace(source, oldText, newText, ignoreCase);
   }

   public static List<String> split(CharSequence source, char[] delimiters, boolean ignoreCase, int limit, int mask, Object unused) {
      if ((mask & 2) != 0) {
         ignoreCase = false;
      }

      if ((mask & 4) != 0) {
         limit = 0;
      }

      return StringsKt.split(source, delimiters, ignoreCase, limit);
   }

   public static List<String> split(CharSequence source, String[] delimiters, boolean ignoreCase, int limit, int mask, Object unused) {
      if ((mask & 2) != 0) {
         ignoreCase = false;
      }

      if ((mask & 4) != 0) {
         limit = 0;
      }

      return StringsKt.split(source, delimiters, ignoreCase, limit);
   }

   public static boolean startsWith(String source, String prefix, boolean ignoreCase, int mask, Object unused) {
      if ((mask & 2) != 0) {
         ignoreCase = false;
      }

      return StringsKt.startsWith(source, prefix, ignoreCase);
   }

   public static String substringAfter(String source, String delimiter, String missingDelimiterValue, int mask, Object unused) {
      if ((mask & 2) != 0) {
         missingDelimiterValue = source;
      }

      return StringsKt.substringAfter(source, delimiter, missingDelimiterValue);
   }

   public static String substringAfterLast(String source, char delimiter, String missingDelimiterValue, int mask, Object unused) {
      if ((mask & 2) != 0) {
         missingDelimiterValue = source;
      }

      return StringsKt.substringAfterLast(source, delimiter, missingDelimiterValue);
   }

   public static String substringBefore(String source, char delimiter, String missingDelimiterValue, int mask, Object unused) {
      if ((mask & 2) != 0) {
         missingDelimiterValue = source;
      }

      return StringsKt.substringBefore(source, delimiter, missingDelimiterValue);
   }

   public static String substringBeforeLast(String source, char delimiter, String missingDelimiterValue, int mask, Object unused) {
      if ((mask & 2) != 0) {
         missingDelimiterValue = source;
      }

      return StringsKt.substringBeforeLast(source, delimiter, missingDelimiterValue);
   }

   public static Json Json(Json from, Function1<? super JsonBuilder, Unit> builderAction, int mask, Object unused) {
      if ((mask & 1) != 0) {
         from = Json.Default;
      }

      return JsonKt.Json(from, builderAction);
   }
}
