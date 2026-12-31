package si.seraph.mod.util;

public enum PlayerRank {
   NONE("§7", "§7"),
   VIP("§a[VIP]", "§a"),
   VIP_PLUS("§a[VIP§6+§a]", "§a"),
   MVP("§b[MVP]", "§b"),
   MVP_PLUS("§b[MVPx+§b]", "§b");

   final String prefix;
   final String nameColor;
   private static final PlayerRank[] playerRanks = new PlayerRank[]{NONE, VIP, VIP_PLUS, MVP, MVP_PLUS};

   public String getPrefix() {
      return this.prefix;
   }

   public String getNameColor() {
      return this.nameColor;
   }

   private PlayerRank(String prefix, String nameColor) {
      this.prefix = prefix;
      this.nameColor = nameColor;
   }
}
