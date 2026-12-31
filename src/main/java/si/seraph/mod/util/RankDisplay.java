package si.seraph.mod.util;

import java.util.HashMap;

import kotlinx.serialization.json.JsonObject;
import kotlinx.serialization.json.JsonPrimitive;

public class RankDisplay {
   private final char sectionSign = 167;
   private final HashMap<String, String> colorCodes = new MinecraftColorMap(this);
   private String customPrefix = null;
   private StaffRank staffRank = null;
   private boolean superstar = false;
   private PlayerRank playerRank = PlayerRank.NONE;
   private String monthlyRankColor = "§6";
   private String plusColor = "§c";

   public RankDisplay(JsonObject jsonObject) {
      if (jsonObject.containsKey("prefix")) {
         String prefixText = getString(jsonObject, "prefix");
         if (!prefixText.equals("NONE") && !prefixText.isEmpty()) {
            this.customPrefix = prefixText;
            return;
         }
      }

      if (jsonObject.containsKey("rank")) {
         String rankName = getString(jsonObject, "rank");
         if (!rankName.equals("NONE") && !rankName.isEmpty() && !rankName.equals("NORMAL")) {
            try {
               this.staffRank = StaffRank.valueOf(rankName);
               return;
            } catch (Exception throwable) {
            }
         }
      }

      if (jsonObject.containsKey("monthlyPackageRank") && getString(jsonObject, "monthlyPackageRank").equals("SUPERSTAR")) {
         this.superstar = true;
         if (jsonObject.containsKey("monthlyRankColor")) {
            this.monthlyRankColor = this.colorCodeOrDefault(getString(jsonObject, "monthlyRankColor"), this.monthlyRankColor);
         }

         if (jsonObject.containsKey("rankPlusColor")) {
            this.plusColor = this.colorCodeOrDefault(getString(jsonObject, "rankPlusColor"), this.plusColor);
         }
      } else {
         if (jsonObject.containsKey("newPackageRank")) {
            String newPackageRank = getString(jsonObject, "newPackageRank");
            if (!newPackageRank.equals("NONE") && !newPackageRank.isEmpty()) {
               if (jsonObject.containsKey("rankPlusColor")) {
                  this.plusColor = this.colorCodeOrDefault(getString(jsonObject, "rankPlusColor"), this.plusColor);
               }

               try {
                  this.playerRank = PlayerRank.valueOf(newPackageRank);
                  return;
               } catch (Exception throwable) {
               }
            }
         }

         if (jsonObject.containsKey("packageRank")) {
            String legacyPackageRank = getString(jsonObject, "packageRank");
            if (!legacyPackageRank.equals("NONE") && !legacyPackageRank.isEmpty()) {
               if (jsonObject.containsKey("rankPlusColor")) {
                  this.plusColor = this.colorCodeOrDefault(getString(jsonObject, "rankPlusColor"), this.plusColor);
               }

               try {
                  this.playerRank = PlayerRank.valueOf(legacyPackageRank);
               } catch (Exception exception) {
               }
            }
         }
      }
   }

   public String getNameColor() {
      if (this.staffRank != null) {
         return this.staffRank.getNameColor();
      } else if (this.superstar) {
         return this.monthlyRankColor;
      } else {
         return this.playerRank != null ? this.playerRank.getNameColor() : "§7";
      }
   }

   public String getPrefix() {
      if (this.customPrefix != null) {
         return this.customPrefix;
      } else if (this.staffRank != null) {
         return this.staffRank.getPrefix();
      } else if (this.superstar) {
         return "y[MVPx++y]".replace("y", this.monthlyRankColor).replace("x", this.plusColor);
      } else if (this.playerRank != null) {
         return this.playerRank.equals(PlayerRank.MVP_PLUS) ? this.playerRank.getPrefix().replace("x", this.plusColor) : this.playerRank.getPrefix();
      } else {
         return "§7";
      }
   }

   private static String getString(JsonObject jsonObject, String key) {
      return ((JsonPrimitive)jsonObject.get(key)).getContent();
   }

   private String lookupColorCode(String colorName) {
      return this.colorCodes.get(colorName);
   }

   private String colorCodeOrDefault(String colorName, String fallback) {
      String code = this.lookupColorCode(colorName);
      return code != null ? code : fallback;
   }

   public char getSectionSign() {
      return '§';
   }

   public HashMap<String, String> getColorCodes() {
      return this.colorCodes;
   }

   public String getCustomPrefix() {
      return this.customPrefix;
   }

   public StaffRank getStaffRank() {
      return this.staffRank;
   }

   public boolean isSuperstar() {
      return this.superstar;
   }

   public PlayerRank getPlayerRank() {
      return this.playerRank;
   }

   public String getMonthlyRankColor() {
      return this.monthlyRankColor;
   }

   public String getPlusColor() {
      return this.plusColor;
   }
}
