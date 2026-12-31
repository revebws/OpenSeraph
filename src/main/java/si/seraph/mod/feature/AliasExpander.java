package si.seraph.mod.feature;

import java.util.Iterator;
import java.util.List;
import java.util.Locale;

import kotlin.jvm.internal.Intrinsics;
import kotlin.text.CharsKt;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import si.seraph.mod.settings.AutotextEntry;
import si.seraph.mod.util.KotlinDefaults;

public final class AliasExpander {
   @NotNull
   public static final String normalizeAlias(@NotNull String alias) {
      String trimmed = StringsKt.trim(alias).toString();
      char[] slashChars = new char[]{'/'};
      CharSequence withoutSlash = StringsKt.trimStart(trimmed, slashChars);
      StringBuilder stringBuilder = new StringBuilder();

      for (int i = 0; i < withoutSlash.length(); i++) {
         char ch = withoutSlash.charAt(i);
         if (!CharsKt.isWhitespace(ch)) {
            stringBuilder.append(ch);
         }
      }

      return stringBuilder.toString().toLowerCase(Locale.ROOT);
   }

   @Nullable
   public static final String expandCommand(@NotNull String message, @NotNull List<AutotextEntry> entries) {
      if (!KotlinDefaults.startsWith(message, "/", false, 2, null)) {
         return null;
      } else {
         String commandLine = StringsKt.removePrefix(message, "/");
         String commandAlias = KotlinDefaults.substringBefore(commandLine, ' ', null, 2, null).toLowerCase(Locale.ROOT);
         if (commandAlias.length() == 0) {
            return null;
         } else {
            Iterable iterable = entries;
            Iterator iterator = iterable.iterator();

            Object found;
            while (true) {
               if (iterator.hasNext()) {
                  Object candidate = iterator.next();
                  AutotextEntry autotextEntry1 = (AutotextEntry)candidate;
                  if (!Intrinsics.areEqual(normalizeAlias(autotextEntry1.getAlias()), commandAlias)) {
                     continue;
                  }

                  found = candidate;
                  break;
               }

               found = null;
               break;
            }

            found = (AutotextEntry)found;
            if ((AutotextEntry)found == null) {
               return null;
            } else {
               AutotextEntry autotextEntry = (AutotextEntry)found;
               String arguments = StringsKt.trim(StringsKt.substringAfter(commandLine, ' ', "")).toString();
               String autotextEntryText = arguments.length() == 0 ? autotextEntry.getText() : autotextEntry.getText() + ' ' + arguments;
               return !Intrinsics.areEqual(autotextEntryText, message) ? autotextEntryText : null;
            }
         }
      }
   }
}
