package si.seraph.mod.util;

import java.util.HashMap;

class MinecraftColorMap extends HashMap<String, String> {
   final RankDisplay rankDisplay;

   MinecraftColorMap(RankDisplay rankDisplay) {
      this.rankDisplay = rankDisplay;
      this.put("BLACK", "§0");
      this.put("DARK_BLUE", "§1");
      this.put("DARK_GREEN", "§2");
      this.put("DARK_AQUA", "§3");
      this.put("DARK_RED", "§4");
      this.put("DARK_PURPLE", "§5");
      this.put("GOLD", "§6");
      this.put("GRAY", "§7");
      this.put("DARK_GRAY", "§8");
      this.put("BLUE", "§9");
      this.put("GREEN", "§a");
      this.put("AQUA", "§b");
      this.put("RED", "§c");
      this.put("LIGHT_PURPLE", "§d");
      this.put("YELLOW", "§e");
      this.put("WHITE", "§f");
   }
}
