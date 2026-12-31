package si.seraph.mod.util;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import net.minecraft.util.EnumChatFormatting;
import org.jetbrains.annotations.NotNull;

public enum BedwarsTeam {
   RED("Red", 'R', EnumChatFormatting.RED, 16733525, null, null, 48, null),
   BLUE("Blue", 'B', EnumChatFormatting.BLUE, 5592575, null, null, 48, null),
   GREEN("Green", 'G', EnumChatFormatting.GREEN, 5635925, null, null, 48, null),
   YELLOW("Yellow", 'Y', EnumChatFormatting.YELLOW, 16777045, null, null, 48, null),
   AQUA("Aqua", 'A', EnumChatFormatting.AQUA, 5636095, null, null, 48, null),
   WHITE("White", 'W', EnumChatFormatting.WHITE, 16777215, null, null, 48, null),
   PINK("Pink", 'P', EnumChatFormatting.LIGHT_PURPLE, 16733695, null, null, 48, null),
   GRAY("Gray", 'S', EnumChatFormatting.DARK_GRAY, 5592405, null, null, 48, null);

   @NotNull
   public static final BedwarsTeamCompanion Companion = new BedwarsTeamCompanion(null);
   @NotNull
   private final String displayName;
   private final char initial;
   @NotNull
   private final EnumChatFormatting enumChatFormatting;
   private final int rgbColor;
   @NotNull
   private final String tabPrefix;
   @NotNull
   private final String colorPrefix;
   private static final BedwarsTeam[] bedwarsTeams = createValues();
   private static final EnumEntries enumEntries = EnumEntriesKt.enumEntries(bedwarsTeams);

   private BedwarsTeam(String displayName, char initial, EnumChatFormatting enumChatFormatting, int rgbColor, String tabPrefix, String colorPrefix) {
      this.displayName = displayName;
      this.initial = initial;
      this.enumChatFormatting = enumChatFormatting;
      this.rgbColor = rgbColor;
      this.tabPrefix = tabPrefix;
      this.colorPrefix = colorPrefix;
   }

   BedwarsTeam(
      String displayName,
      char initial,
      EnumChatFormatting enumChatFormatting,
      int rgbColor,
      String tabPrefix,
      String colorPrefix,
      int mask,
      DefaultConstructorMarker defaultConstructorMarker
   ) {
      this(
         displayName,
         initial,
         enumChatFormatting,
         rgbColor,
         ((mask & 16) != 0) ? enumChatFormatting + "§l" + initial + " §r" + enumChatFormatting : tabPrefix,
         ((mask & 32) != 0) ? String.valueOf(enumChatFormatting) : colorPrefix
      );
   }

   @NotNull
   public final EnumChatFormatting getEnumChatFormatting() {
      return this.enumChatFormatting;
   }

   public final int getRgbColor() {
      return this.rgbColor;
   }

   @NotNull
   public final String getTabPrefix() {
      return this.tabPrefix;
   }

   @NotNull
   public final String getColorPrefix() {
      return this.colorPrefix;
   }

   @NotNull
   public static EnumEntries<BedwarsTeam> getEnumEntries() {
      return enumEntries;
   }

   private static final BedwarsTeam[] createValues() {
      return new BedwarsTeam[]{RED, BLUE, GREEN, YELLOW, AQUA, WHITE, PINK, GRAY};
   }
}
