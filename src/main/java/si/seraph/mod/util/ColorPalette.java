package si.seraph.mod.util;

import java.util.Iterator;
import java.util.List;

import kotlin.collections.CollectionsKt;
import org.jetbrains.annotations.NotNull;

public final class ColorPalette {
   @NotNull
   public static final ColorPalette INSTANCE = new ColorPalette();
   @NotNull
   private static final ColourRule colourRule = new ColourRule(0, "AAAAAA", "text-gray-400", "==", "§7");
   @NotNull
   private static final List<ColourRule> winstreakRules;
   @NotNull
   private static final List<ColourRule> deathCountRules;
   @NotNull
   private static final List<ColourRule> winCountRules;
   @NotNull
   private static final List<ColourRule> ratioRules;
   @NotNull
   private static final List<ColourRule> commandRatioRules;

   private ColorPalette() {
   }

   @NotNull
   public final ColourRule findRule(int stat, @NotNull List<ColourRule> rules) {
      Iterable iterable = rules;
      Iterator iterator = iterable.iterator();

      Object matched;
      while (true) {
         if (!iterator.hasNext()) {
            matched = null;
            break;
         }

         Object candidate;
         boolean matches;
         label59: {
            candidate = iterator.next();
            ColourRule colourRule = (ColourRule)candidate;
            String op = colourRule.getOp();
            switch (op) {
               case "<":
                  if (stat < colourRule.getRequirement()) {
                     matches = true;
                  } else {
                     matches = false;
                  }
                  break label59;
                  
               case ">":
                  if (stat > colourRule.getRequirement()) {
                     matches = true;
                  } else {
                     matches = false;
                  }
                  break label59;
                  
               case "<=":
                  if (stat <= colourRule.getRequirement()) {
                     matches = true;
                  } else {
                     matches = false;
                  }
                  break label59;
                  
               case "==":
                  if (stat == colourRule.getRequirement()) {
                     matches = true;
                  } else {
                     matches = false;
                  }
                  break label59;
                  
               case ">=":
                  if (stat >= colourRule.getRequirement()) {
                     matches = true;
                  } else {
                     matches = false;
                  }
                  break label59;
            }

            matches = false;
         }

         if (matches) {
            matched = candidate;
            break;
         }
      }

      ColourRule matchedRule = (ColourRule)matched;
      return (ColourRule)matched != null ? matchedRule : colourRule;
   }

   @NotNull
   public final String getColorCode(int stat, @NotNull List<ColourRule> rules) {
      return this.findRule(stat, rules).getMinecraftColour();
   }

   @NotNull
   public final List<ColourRule> getWinstreakRules() {
      return winstreakRules;
   }

   @NotNull
   public final List<ColourRule> getDeathCountRules() {
      return deathCountRules;
   }

   @NotNull
   public final List<ColourRule> getWinCountRules() {
      return winCountRules;
   }

   @NotNull
   public final List<ColourRule> getRatioRules() {
      return ratioRules;
   }

   @NotNull
   public final List<ColourRule> getCommandRatioRules() {
      return commandRatioRules;
   }

   static {
      ColourRule[] colourRules = new ColourRule[]{
         new ColourRule(0, "AAAAAA", "text-gray-400", "==", "§7"),
         new ColourRule(50, "AAAAAA", "text-gray-400", "<=", "§7"),
         new ColourRule(200, "FFFFFF", "text-white", "<=", "§f"),
         new ColourRule(350, "FFAA00", "text-yellow-500", "<=", "§6"),
         new ColourRule(500, "00AA00", "text-green-600", "<=", "§2"),
         new ColourRule(650, "FF5555", "text-red-500", "<=", "§c"),
         new ColourRule(800, "AA0000", "text-red-700", "<=", "§4"),
         new ColourRule(1000, "FF55FF", "text-pink-500", "<=", "§d"),
         new ColourRule(1000, "AA00AA", "text-purple-600", ">", "§5")
      };
      winstreakRules = CollectionsKt.listOf(colourRules);
      colourRules = new ColourRule[]{
         new ColourRule(100, "AAAAAA", "text-gray-400", "<=", "§7"),
         new ColourRule(400, "FFFFFF", "text-white", "<=", "§f"),
         new ColourRule(1200, "FFAA00", "text-yellow-500", "<=", "§6"),
         new ColourRule(3600, "00AA00", "text-green-600", "<=", "§2"),
         new ColourRule(5000, "FF5555", "text-red-500", "<=", "§c"),
         new ColourRule(7500, "AA0000", "text-red-800", "<=", "§4"),
         new ColourRule(10000, "FF55FF", "text-pink-500", "<=", "§d"),
         new ColourRule(15000, "00FFFF", "text-cyan-400", "<=", "§b"),
         new ColourRule(20000, "FFD700", "text-yellow-300", "<=", "§e"),
         new ColourRule(25000, "8B008B", "text-purple-800", "<=", "§5"),
         new ColourRule(25000, "32CD32", "text-green-500", ">", "§a")
      };
      deathCountRules = CollectionsKt.listOf(colourRules);
      colourRules = new ColourRule[]{
         new ColourRule(1000, "AAAAAA", "text-gray-400", "<=", "§7"),
         new ColourRule(2000, "AAAAAA", "text-gray-400", "<=", "§7"),
         new ColourRule(4000, "FFFFFF", "text-white", "<=", "§f"),
         new ColourRule(6000, "FFAA00", "text-yellow-500", "<=", "§6"),
         new ColourRule(7000, "00AA00", "text-green-600", "<=", "§2"),
         new ColourRule(10000, "FF5555", "text-red-500", "<=", "§c"),
         new ColourRule(15000, "AA0000", "text-red-800", "<=", "§4"),
         new ColourRule(20000, "FF55FF", "text-pink-500", "<=", "§d"),
         new ColourRule(30000, "00FFFF", "text-cyan-400", "<=", "§b"),
         new ColourRule(40000, "FFD700", "text-yellow-300", "<=", "§e"),
         new ColourRule(50000, "8B008B", "text-purple-800", "<=", "§5"),
         new ColourRule(60000, "FF4500", "text-orange-600", "<=", "§6"),
         new ColourRule(70000, "32CD32", "text-green-500", "<=", "§a"),
         new ColourRule(80000, "1E90FF", "text-blue-400", "<=", "§9"),
         new ColourRule(90000, "FF69B4", "text-pink-400", "<=", "§d"),
         new ColourRule(100000, "FFD700", "text-yellow-400", "<=", "§e"),
         new ColourRule(100000, "DC143C", "text-red-600", ">", "§4")
      };
      winCountRules = CollectionsKt.listOf(colourRules);
      colourRules = new ColourRule[]{
         new ColourRule(1, "AAAAAA", "text-gray-400", "<=", "§7"),
         new ColourRule(2, "FFFFFF", "text-white", "<=", "§f"),
         new ColourRule(4, "FFAA00", "text-yellow-500", "<=", "§6"),
         new ColourRule(7, "00AA00", "text-green-600", "<=", "§2"),
         new ColourRule(10, "FF5555", "text-red-500", "<=", "§c"),
         new ColourRule(25, "AA0000", "text-red-800", "<=", "§4"),
         new ColourRule(50, "FF55FF", "text-pink-500", "<=", "§d"),
         new ColourRule(75, "00FFFF", "text-cyan-400", "<=", "§b"),
         new ColourRule(75, "FFD700", "text-yellow-300", ">", "§e")
      };
      ratioRules = CollectionsKt.listOf(colourRules);
      colourRules = new ColourRule[]{
         new ColourRule(0, "AA0000", "text-red-700", "==", "§4"),
         new ColourRule(1, "FF5555", "text-red-500", "<=", "§c"),
         new ColourRule(2, "FFAA00", "text-yellow-500", "<=", "§6"),
         new ColourRule(3, "00AA00", "text-green-600", "<=", "§2"),
         new ColourRule(5, "FFFFFF", "text-white", "<=", "§f"),
         new ColourRule(6, "AAAAAA", "text-gray-400", "<=", "§7"),
         new ColourRule(10, "FF55FF", "text-pink-500", "<=", "§d"),
         new ColourRule(15, "00FFFF", "text-cyan-400", "<=", "§b"),
         new ColourRule(15, "FFD700", "text-yellow-300", ">", "§e")
      };
      commandRatioRules = CollectionsKt.listOf(colourRules);
   }
}
