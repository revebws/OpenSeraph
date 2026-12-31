package si.seraph.mod.util;

public enum StaffRank {
   ADMIN("§c[ADMIN]", "§c"),
   GAME_MASTER("§2[GM]", "§2"),
   YOUTUBER("§c[§fYOUTUBE§c]", "§c"),
   STAFF("§c[§6ዞ§c]", "§c");

   final String prefix;
   final String nameColor;
   private static final StaffRank[] staffRanks = new StaffRank[]{ADMIN, GAME_MASTER, YOUTUBER, STAFF};

   public String getPrefix() {
      return this.prefix;
   }

   public String getNameColor() {
      return this.nameColor;
   }

   private StaffRank(String prefix, String nameColor) {
      this.prefix = prefix;
      this.nameColor = nameColor;
   }
}
