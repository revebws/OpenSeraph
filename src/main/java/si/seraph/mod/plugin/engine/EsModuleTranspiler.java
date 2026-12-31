package si.seraph.mod.plugin.engine;

import java.util.ArrayList;
import java.util.List;

import kotlin.collections.CollectionsKt;
import kotlin.sequences.SequencesKt;
import kotlin.text.MatchResult.Destructured;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;

import si.seraph.mod.util.KotlinDefaults;

public final class EsModuleTranspiler {
   @NotNull
   public static final EsModuleTranspiler INSTANCE = new EsModuleTranspiler();
   @NotNull
   private static final Regex defaultAndNamedImportRegex = new Regex("import\\s+([A-Za-z0-9_$]+)\\s*,\\s*\\{\\s*([^}]*)\\s*}\\s*from\\s*['\"]([^'\"]+)['\"];?");
   @NotNull
   private static final Regex regex2 = new Regex("import\\s+([A-Za-z0-9_$]+)\\s+from\\s*['\"]([^'\"]+)['\"];?");
   @NotNull
   private static final Regex namespaceImportRegex = new Regex("import\\s+\\*\\s+as\\s+([A-Za-z0-9_$]+)\\s+from\\s*['\"]([^'\"]+)['\"];?");
   @NotNull
   private static final Regex namedImportRegex = new Regex("import\\s*\\{\\s*([^}]*)\\s*}\\s*from\\s*['\"]([^'\"]+)['\"];?");
   @NotNull
   private static final Regex sideEffectImportRegex = new Regex("import\\s*['\"]([^'\"]+)['\"];?");
   @NotNull
   private static final Regex exportDefaultRegex = new Regex("export\\s+default\\s+");
   @NotNull
   private static final Regex exportVariableRegex = new Regex("export\\s+(const|let|var)\\s+([A-Za-z0-9_$]+)");
   @NotNull
   private static final Regex exportDeclarationRegex = new Regex("export\\s+(function|class)\\s+([A-Za-z0-9_$]+)");
   @NotNull
   private static final Regex exportListRegex = new Regex("export\\s*\\{\\s*([^}]*)\\s*};?");

   private EsModuleTranspiler() {
   }

   private final String toDestructuringDeclaration(String bindingList, String moduleExpression) {
      boolean unused = false;
      CharSequence bindingChars = bindingList;
      String[] delimiters = new String[]{","};
      Iterable iterable = KotlinDefaults.split(bindingChars, delimiters, false, 0, 6, null);
      ArrayList bindingBuffer = new ArrayList(CollectionsKt.collectionSizeOrDefault(iterable, 10));

      for (Object rawBinding : iterable) {
         String bindingText = (String)rawBinding;
         bindingBuffer.add(StringsKt.trim(bindingText).toString());
      }

      ArrayList trimmedBindings = bindingBuffer;
      bindingBuffer = new ArrayList();

      for (Object candidate : trimmedBindings) {
         String candidateText = (String)candidate;
         if (candidateText.length() > 0) {
            bindingBuffer.add(candidate);
         }
      }

      String pattern = KotlinDefaults.joinToString(
         bindingBuffer,
         ", ",
         null,
         null,
         0,
         null,
         binding -> {
            CharSequence aliasedBinding = (CharSequence)binding;
            Regex rege = new Regex("\\s+as\\s+");
            byte limit = 0;
            List parts = rege.split(aliasedBinding, limit);
            return parts.size() == 2
               ? StringsKt.trim((String)parts.get(0)).toString() + ": " + StringsKt.trim((String)parts.get(1)).toString()
               : StringsKt.trim((String)parts.get(0)).toString();
         },
         30,
         null
      );
      return "var { " + pattern + " } = " + moduleExpression + ';';
   }

   @NotNull
   public final String transpile(@NotNull String source) {
      String code = defaultAndNamedImportRegex.replace(
         source,
         match -> {
            Destructured destructured = match.getDestructured();
            String defaultName = destructured.getMatch().getGroupValues().get(1);
            String namedBindings = destructured.getMatch().getGroupValues().get(2);
            String modulePath = destructured.getMatch().getGroupValues().get(3);
            String requireCall = "require('" + modulePath + "')";
            return "var "
               + defaultName
               + " = "
               + requireCall
               + ".default !== undefined ? "
               + requireCall
               + ".default : "
               + requireCall
               + "; "
               + INSTANCE.toDestructuringDeclaration(namedBindings, requireCall);
         }
      );
      code = namespaceImportRegex.replace(code, match -> {
         Destructured destructured = match.getDestructured();
         String namespaceName = destructured.getMatch().getGroupValues().get(1);
         String modulePath = destructured.getMatch().getGroupValues().get(2);
         return "var " + namespaceName + " = require('" + modulePath + "');";
      });
      code = regex2.replace(code, match -> {
         Destructured destructured = match.getDestructured();
         String defaultName = destructured.getMatch().getGroupValues().get(1);
         String modulePath = destructured.getMatch().getGroupValues().get(2);
         String requireCall = "require('" + modulePath + "')";
         return "var " + defaultName + " = " + requireCall + ".default !== undefined ? " + requireCall + ".default : " + requireCall + ';';
      });
      code = namedImportRegex.replace(code, match -> {
         Destructured destructured = match.getDestructured();
         String namedBindings = destructured.getMatch().getGroupValues().get(1);
         String modulePath = destructured.getMatch().getGroupValues().get(2);
         return INSTANCE.toDestructuringDeclaration(namedBindings, "require('" + modulePath + "')");
      });
      code = sideEffectImportRegex.replace(code, match -> "require('" + match.getGroupValues().get(1) + "');");
      code = exportDefaultRegex.replace(code, "module.exports.default = ");
      List exportedVariables = SequencesKt.toList(SequencesKt.map(KotlinDefaults.findAll(exportVariableRegex, code, 0, 2, null), it -> it.getGroupValues().get(2)));
      code = exportVariableRegex.replace(code, match -> match.getGroupValues().get(1) + ' ' + match.getGroupValues().get(2));
      List exportedDeclarations = SequencesKt.toList(SequencesKt.map(KotlinDefaults.findAll(exportDeclarationRegex, code, 0, 2, null), it -> it.getGroupValues().get(2)));
      code = exportDeclarationRegex.replace(code, match -> match.getGroupValues().get(1) + ' ' + match.getGroupValues().get(2));
      List exportedNames = CollectionsKt.plus(exportedVariables, exportedDeclarations);
      if (!exportedNames.isEmpty()) {
         code = code + '\n' + KotlinDefaults.joinToString(exportedNames, "\n", null, null, 0, null, it -> "module.exports." + it + " = " + it + ';', 30, null);
      }

      return exportListRegex.replace(code, match -> {
         CharSequence exportChars = match.getGroupValues().get(1);
         String[] delimiters = new String[]{","};
         Iterable iterable = KotlinDefaults.split(exportChars, delimiters, false, 0, 6, null);
         boolean unused = false;
         ArrayList specifierBuffer = new ArrayList(CollectionsKt.collectionSizeOrDefault(iterable, 10));

         for (Object rawSpecifier : iterable) {
            String specifierText = (String)rawSpecifier;
            specifierBuffer.add(StringsKt.trim(specifierText).toString());
         }

         ArrayList trimmedSpecifiers = specifierBuffer;
         specifierBuffer = new ArrayList();

         for (Object candidate : trimmedSpecifiers) {
            String candidateText = (String)candidate;
            if (candidateText.length() > 0) {
               specifierBuffer.add(candidate);
            }
         }

         return KotlinDefaults.joinToString(specifierBuffer, " ", null, null, 0, null, binding -> {
            CharSequence specifierChars = (CharSequence)binding;
            Regex rege = new Regex("\\s+as\\s+");
            byte limit = 0;
            List parts = rege.split(specifierChars, limit);
            String localName = StringsKt.trim((String)parts.get(0)).toString();
            String exportedName = parts.size() == 2 ? StringsKt.trim((String)parts.get(1)).toString() : localName;
            return "module.exports." + exportedName + " = " + localName + ';';
         }, 30, null);
      });
   }
}
