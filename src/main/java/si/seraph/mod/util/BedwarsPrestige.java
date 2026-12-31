package si.seraph.mod.util;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function1;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;

public enum BedwarsPrestige {
   STONE(0, it -> "§7%STARTBRACKET%" + it + "%STAR%%ENDBRACKET%"),
   IRON(100, it -> "§f%STARTBRACKET%" + it + "%STAR%%ENDBRACKET%"),
   GOLD(200, it -> "§6%STARTBRACKET%" + it + "%STAR%%ENDBRACKET%"),
   DIAMOND(300, it -> "§b%STARTBRACKET%" + it + "%STAR%%ENDBRACKET%"),
   EMERALD(400, it -> "§2%STARTBRACKET%" + it + "%STAR%%ENDBRACKET%"),
   SAPPHIRE(500, it -> "§3%STARTBRACKET%" + it + "%STAR%%ENDBRACKET%"),
   RUBY(600, it -> "§4%STARTBRACKET%" + it + "%STAR%%ENDBRACKET%"),
   CRYSTAL(700, it -> "§d%STARTBRACKET%" + it + "%STAR%%ENDBRACKET%"),
   OPAL(800, it -> "§9%STARTBRACKET%" + it + "%STAR%%ENDBRACKET%"),
   AMETHYST(900, it -> "§5%STARTBRACKET%" + it + "%STAR%%ENDBRACKET%"),
   RAINBOW(1000, it -> "§c%STARTBRACKET%§6" + it.charAt(0) + "§e" + it.charAt(1) + "§a" + it.charAt(2) + "§b" + it.charAt(3) + "§d%STAR%§5%ENDBRACKET%"),
   IRON_PRIME(1100, it -> "§7%STARTBRACKET%§f" + it + "§7%STAR%%ENDBRACKET%"),
   GOLD_PRIME(1200, it -> "§7%STARTBRACKET%§e" + it + "§6%STAR%§7%ENDBRACKET%"),
   DIAMOND_PRIME(1300, it -> "§7%STARTBRACKET%§b" + it + "§3%STAR%§7%ENDBRACKET%"),
   EMERALD_PRIME(1400, it -> "§7%STARTBRACKET%§a" + it + "§2%STAR%§7%ENDBRACKET%"),
   SAPPHIRE_PRIME(1500, it -> "§7%STARTBRACKET%§3" + it + "§9%STAR%§7%ENDBRACKET%"),
   RUBY_PRIME(1600, it -> "§7%STARTBRACKET%§c" + it + "§4%STAR%§7%ENDBRACKET%"),
   CRYSTAL_PRIME(1700, it -> "§7%STARTBRACKET%§d" + it + "§5%STAR%§7%ENDBRACKET%"),
   OPAL_PRIME(1800, it -> "§7%STARTBRACKET%§9" + it + "§1%STAR%§7%ENDBRACKET%"),
   AMETHYST_PRIME(1900, it -> "§7%STARTBRACKET%§5" + it + "§8%STAR%§7%ENDBRACKET%"),
   MIRROR(2000, it -> "§8%STARTBRACKET%§7" + it.charAt(0) + "§f" + it.charAt(1) + it.charAt(2) + "§7" + it.charAt(3) + "%STAR%§8%ENDBRACKET%"),
   LIGHT(2100, it -> "§f%STARTBRACKET%" + it.charAt(0) + "§e" + it.charAt(1) + it.charAt(2) + "§6" + it.charAt(3) + "§l%STAR%§r§6%ENDBRACKET%"),
   DAWN(2200, it -> "§6%STARTBRACKET%" + it.charAt(0) + "§f" + it.charAt(1) + it.charAt(2) + "§b" + it.charAt(3) + "§3§l%STAR%§r§3%ENDBRACKET%"),
   DUSK(2300, it -> "§5%STARTBRACKET%" + it.charAt(0) + "§d" + it.charAt(1) + it.charAt(2) + "§6" + it.charAt(3) + "§e§l%STAR%§r§e%ENDBRACKET%"),
   AIR(2400, it -> "§b%STARTBRACKET%" + it.charAt(0) + "§f" + it.charAt(1) + it.charAt(2) + "§7" + it.charAt(3) + "§l%STAR%§r§8%ENDBRACKET%"),
   WIND(2500, it -> "§f%STARTBRACKET%" + it.charAt(0) + "§a" + it.charAt(1) + it.charAt(2) + "§2" + it.charAt(3) + "§l%STAR%§r§2%ENDBRACKET%"),
   NEBULA(2600, it -> "§4%STARTBRACKET%" + it.charAt(0) + "§c" + it.charAt(1) + it.charAt(2) + "§d" + it.charAt(3) + "§l%STAR%§r§d%ENDBRACKET%"),
   THUNDER(2700, it -> "§e%STARTBRACKET%" + it.charAt(0) + "§f" + it.charAt(1) + it.charAt(2) + "§8" + it.charAt(3) + "§l%STAR%§r§8%ENDBRACKET%"),
   EARTH(2800, it -> "§a%STARTBRACKET%" + it.charAt(0) + "§2" + it.charAt(1) + it.charAt(2) + "§6" + it.charAt(3) + "§l%STAR%§r§e%ENDBRACKET%"),
   WATER(2900, it -> "§b%STARTBRACKET%" + it.charAt(0) + "§3" + it.charAt(1) + it.charAt(2) + "§9" + it.charAt(3) + "§l%STAR%§r§1%ENDBRACKET%"),
   FIRE(3000, it -> "§e%STARTBRACKET%" + it.charAt(0) + "§6" + it.charAt(1) + it.charAt(2) + "§c" + it.charAt(3) + "§l%STAR%§r§4%ENDBRACKET%"),
   SUNRISE(3100, it -> "§9%STARTBRACKET%" + it.charAt(0) + "§2" + it.charAt(1) + it.charAt(2) + "§6" + it.charAt(3) + "§l%STAR%§r§e%ENDBRACKET%"),
   ECLIPSE(3200, it -> "§c%STARTBRACKET%§4" + it.charAt(0) + "§7" + it.charAt(1) + it.charAt(2) + "§4" + it.charAt(3) + "§c§l%STAR%§r§c%ENDBRACKET%"),
   GAMMA(3300, it -> "§9%STARTBRACKET%" + it.charAt(0) + it.charAt(1) + "§d" + it.charAt(2) + "§c" + it.charAt(3) + "§l%STAR%§r§4%ENDBRACKET%"),
   MAJESTIC(3400, it -> "§2%STARTBRACKET%§a" + it.charAt(0) + "§d" + it.charAt(1) + it.charAt(2) + "§5" + it.charAt(3) + "§l%STAR%§r§2%ENDBRACKET%"),
   ANDESINE(3500, it -> "§c%STARTBRACKET%" + it.charAt(0) + "§4" + it.charAt(1) + it.charAt(2) + "§2" + it.charAt(3) + "§a§l%STAR%§r§a%ENDBRACKET%"),
   MARINE(3600, it -> "§a%STARTBRACKET%" + it.charAt(0) + it.charAt(1) + "§b" + it.charAt(2) + "§9" + it.charAt(3) + "§l%STAR%§r§1%ENDBRACKET%"),
   ELEMENT(3700, it -> "§4%STARTBRACKET%" + it.charAt(0) + "§c" + it.charAt(1) + it.charAt(2) + "§b" + it.charAt(3) + "§3§l%STAR%§r§3%ENDBRACKET%"),
   GALAXY(3800, it -> "§1%STARTBRACKET%" + it.charAt(0) + "§9" + it.charAt(1) + "§5" + it.charAt(2) + it.charAt(3) + "§d§l%STAR%§r§1%ENDBRACKET%"),
   ATOMIC(3900, it -> "§c%STARTBRACKET%" + it.charAt(0) + "§a" + it.charAt(1) + it.charAt(2) + "§3" + it.charAt(3) + "§9§l%STAR%§r§9%ENDBRACKET%"),
   SUNSET(4000, it -> "§5%STARTBRACKET%" + it.charAt(0) + "§c" + it.charAt(1) + it.charAt(2) + "§6" + it.charAt(3) + "§l%STAR%§r§e%ENDBRACKET%"),
   TIME(4100, it -> "§e%STARTBRACKET%" + it.charAt(0) + "§6" + it.charAt(1) + "§c" + it.charAt(2) + "§d" + it.charAt(3) + "§l%STAR%§r§5%ENDBRACKET%"),
   WINTER(4200, it -> "§1%STARTBRACKET%§9" + it.charAt(0) + "§3" + it.charAt(1) + "§b" + it.charAt(2) + "§f" + it.charAt(3) + "§7§l%STAR%§r§7%ENDBRACKET%"),
   OBSIDIAN(4300, it -> "§0%STARTBRACKET%§5" + it.charAt(0) + "§8" + it.charAt(1) + it.charAt(2) + "§5" + it.charAt(3) + "§l%STAR%§r§0%ENDBRACKET%"),
   SPRING(4400, it -> "§2%STARTBRACKET%" + it.charAt(0) + "§a" + it.charAt(1) + "§e" + it.charAt(2) + "§6" + it.charAt(3) + "§5§l%STAR%§r§d%ENDBRACKET%"),
   ICE(4500, it -> "§f%STARTBRACKET%" + it.charAt(0) + "§b" + it.charAt(1) + it.charAt(2) + "§2" + it.charAt(3) + "§l%STAR%§r§2%ENDBRACKET%"),
   SUMMER(4600, it -> "§2%STARTBRACKET%§b" + it.charAt(0) + "§e" + it.charAt(1) + it.charAt(2) + "§6" + it.charAt(3) + "§d§l%STAR%§r§5%ENDBRACKET%"),
   SPINEL(4700, it -> "§f%STARTBRACKET%§4" + it.charAt(0) + "§c" + it.charAt(1) + it.charAt(2) + "§9" + it.charAt(3) + "§1§l%STAR%§r§9%ENDBRACKET%"),
   AUTUMN(4800, it -> "§5%STARTBRACKET%" + it.charAt(0) + "§c" + it.charAt(1) + "§6" + it.charAt(2) + "§e" + it.charAt(3) + "§b§l%STAR%§r§3%ENDBRACKET%"),
   MYSTIC(4900, it -> "§2%STARTBRACKET%§a" + it.charAt(0) + "§f" + it.charAt(1) + it.charAt(2) + "§a" + it.charAt(3) + "§l%STAR%§r§2%ENDBRACKET%"),
   ETERNAL(5000, it -> "§4%STARTBRACKET%" + it.charAt(0) + "§5" + it.charAt(1) + "§9" + it.charAt(2) + it.charAt(3) + "§1§l%STAR%§r§0%ENDBRACKET%"),
   BURNOUT(5100, it -> "§c%STARTBRACKET%§4" + it.charAt(0) + "§c" + it.charAt(1) + it.charAt(2) + "§e" + it.charAt(3) + "§6§l%STAR%§r§c%ENDBRACKET%"),
   COOLDOWN(5200, it -> "§9%STARTBRACKET%§1" + it.charAt(0) + "§9" + it.charAt(1) + it.charAt(2) + "§b" + it.charAt(3) + "§3§l%STAR%§r§b%ENDBRACKET%"),
   OBLITERATION(5300, it -> "§d%STARTBRACKET%§5" + it.charAt(0) + "§d" + it.charAt(1) + it.charAt(2) + "§8" + it.charAt(3) + "§0§l%STAR%§r§8%ENDBRACKET%"),
   ENDER(5400, it -> "§a%STARTBRACKET%§2" + it.charAt(0) + "§a" + it.charAt(1) + it.charAt(2) + "§0" + it.charAt(3) + "§5§l%STAR%§r§d%ENDBRACKET%"),
   BRUST(5500, it -> "§2%STARTBRACKET%§a" + it.charAt(0) + "§e" + it.charAt(1) + it.charAt(2) + "§6" + it.charAt(3) + "§5§l%STAR%§r§5%ENDBRACKET%"),
   COMICAL(5600, it -> "§c%STARTBRACKET%§4" + it.charAt(0) + "§c" + it.charAt(1) + it.charAt(2) + "§d" + it.charAt(3) + "§5§l%STAR%§r§d%ENDBRACKET%"),
   LUSTERLOST(5700, it -> "§c%STARTBRACKET%§4" + it.charAt(0) + "§c" + it.charAt(1) + it.charAt(2) + "§d" + it.charAt(3) + "§5§l%STAR%§r§5%ENDBRACKET%"),
   MAELSTROM(5800, it -> "§5%STARTBRACKET%§d" + it.charAt(0) + "§5" + it.charAt(1) + it.charAt(2) + "§3" + it.charAt(3) + "§b§l%STAR%§r§3%ENDBRACKET%"),
   TIME_UNDONE(5900, it -> "§8%STARTBRACKET%§0" + it.charAt(0) + "§8" + it.charAt(1) + it.charAt(2) + "§7" + it.charAt(3) + "§f§l%STAR%§r§7%ENDBRACKET%"),
   UMBRELLA(6000, it -> "§c%STARTBRACKET%§4" + it.charAt(0) + "§c" + it.charAt(1) + it.charAt(2) + "§9" + it.charAt(3) + "§b§l%STAR%§r§9%ENDBRACKET%"),
   LUMINOUS(6100, it -> "§e%STARTBRACKET%§6" + it.charAt(0) + "§e" + it.charAt(1) + it.charAt(2) + "§f" + it.charAt(3) + "§b§l%STAR%§r§f%ENDBRACKET%"),
   TORTILLA(6200, it -> "§e%STARTBRACKET%§6" + it.charAt(0) + "§e" + it.charAt(1) + it.charAt(2) + "§a" + it.charAt(3) + "§2§l%STAR%§r§a%ENDBRACKET%"),
   CORN(6300, it -> "§a%STARTBRACKET%§2" + it.charAt(0) + "§a" + it.charAt(1) + it.charAt(2) + "§e" + it.charAt(3) + "§6§l%STAR%§r§e%ENDBRACKET%"),
   BITTERSWEET(6400, it -> "§a%STARTBRACKET%§2" + it.charAt(0) + "§a" + it.charAt(1) + it.charAt(2) + "§d" + it.charAt(3) + "§5§l%STAR%§r§d%ENDBRACKET%"),
   SWEETSOUR(6500, it -> "§a%STARTBRACKET%§2" + it.charAt(0) + "§a" + it.charAt(1) + it.charAt(2) + "§b" + it.charAt(3) + "§3§l%STAR%§r§b%ENDBRACKET%"),
   POP(6600, it -> "§9%STARTBRACKET%§1" + it.charAt(0) + "§9" + it.charAt(1) + it.charAt(2) + "§b" + it.charAt(3) + "§3§l%STAR%§r§3%ENDBRACKET%"),
   BUBBLEGUM(6700, it -> "§d%STARTBRACKET%§5" + it.charAt(0) + "§d" + it.charAt(1) + it.charAt(2) + "§b" + it.charAt(3) + "§3§l%STAR%§r§b%ENDBRACKET%"),
   CONTRAST(6800, it -> "§f%STARTBRACKET%§0" + it.charAt(0) + "§8" + it.charAt(1) + it.charAt(2) + "§7" + it.charAt(3) + "§f§l%STAR%§r§7%ENDBRACKET%"),
   BLENDED(6900, it -> "§a%STARTBRACKET%§2" + it.charAt(0) + "§a" + it.charAt(1) + it.charAt(2) + "§b" + it.charAt(3) + "§3§l%STAR%§r§b%ENDBRACKET%"),
   ALLAY(7000, it -> "§b%STARTBRACKET%§3" + it.charAt(0) + "§b" + it.charAt(1) + it.charAt(2) + "§d" + it.charAt(3) + "§5§l%STAR%§r§d%ENDBRACKET%"),
   BLAZE(7100, it -> "§c%STARTBRACKET%§4" + it.charAt(0) + "§c" + it.charAt(1) + it.charAt(2) + "§6" + it.charAt(3) + "§e§l%STAR%§r§6%ENDBRACKET%"),
   CREEPER(7200, it -> "§a%STARTBRACKET%§2" + it.charAt(0) + "§a" + it.charAt(1) + it.charAt(2) + "§0" + it.charAt(3) + "§7§l%STAR%§r§8%ENDBRACKET%"),
   DROWNED(7300, it -> "§a%STARTBRACKET%§2" + it.charAt(0) + "§a" + it.charAt(1) + it.charAt(2) + "§3" + it.charAt(3) + "§b§l%STAR%§r§3%ENDBRACKET%"),
   ENDERMAN(7400, it -> "§8%STARTBRACKET%§0" + it.charAt(0) + "§8" + it.charAt(1) + it.charAt(2) + "§5" + it.charAt(3) + "§d§l%STAR%§r§5%ENDBRACKET%"),
   FROG(7500, it -> "§e%STARTBRACKET%§6" + it.charAt(0) + "§e" + it.charAt(1) + it.charAt(2) + "§2" + it.charAt(3) + "§a§l%STAR%§r§2%ENDBRACKET%"),
   GHAST(7600, it -> "§7%STARTBRACKET%§f" + it.charAt(0) + "§7" + it.charAt(1) + it.charAt(2) + "§c" + it.charAt(3) + "§4§l%STAR%§r§c%ENDBRACKET%"),
   HOGLIN(7700, it -> "§d%STARTBRACKET%§5" + it.charAt(0) + "§d" + it.charAt(1) + it.charAt(2) + "§6" + it.charAt(3) + "§e§l%STAR%§r§6%ENDBRACKET%"),
   IRON_GOLEM(7800, it -> "§7%STARTBRACKET%§f" + it.charAt(0) + "§7" + it.charAt(1) + it.charAt(2) + "§c" + it.charAt(3) + "§4§l%STAR%§r§c%ENDBRACKET%"),
   JERRY(7900, it -> "§e%STARTBRACKET%§6" + it.charAt(0) + "§e" + it.charAt(1) + it.charAt(2) + "§7" + it.charAt(3) + "§f§l%STAR%§r§7%ENDBRACKET%"),
   KRINGLE(8000, it -> "§a%STARTBRACKET%§2" + it.charAt(0) + "§a" + it.charAt(1) + it.charAt(2) + "§4" + it.charAt(3) + "§c§l%STAR%§r§4%ENDBRACKET%"),
   LIQUID(8100, it -> "§b%STARTBRACKET%§3" + it.charAt(0) + "§b" + it.charAt(1) + it.charAt(2) + "§9" + it.charAt(3) + "§1§l%STAR%§r§1%ENDBRACKET%"),
   MINT(8200, it -> "§7%STARTBRACKET%§f" + it.charAt(0) + "§7" + it.charAt(1) + it.charAt(2) + "§a" + it.charAt(3) + "§2§l%STAR%§r§a%ENDBRACKET%"),
   NEGLECTED(8300, it -> "§c%STARTBRACKET%§4" + it.charAt(0) + "§c" + it.charAt(1) + it.charAt(2) + "§7" + it.charAt(3) + "§8§l%STAR%§r§8%ENDBRACKET%"),
   ONION(8400, it -> "§d%STARTBRACKET%§5" + it.charAt(0) + "§d" + it.charAt(1) + it.charAt(2) + "§a" + it.charAt(3) + "§2§l%STAR%§r§a%ENDBRACKET%"),
   POSER(8500, it -> "§b%STARTBRACKET%§3" + it.charAt(0) + "§b" + it.charAt(1) + it.charAt(2) + "§e" + it.charAt(3) + "§6§l%STAR%§r§e%ENDBRACKET%"),
   QUARTZ(8600, it -> "§d%STARTBRACKET%§5" + it.charAt(0) + "§d" + it.charAt(1) + it.charAt(2) + "§f" + it.charAt(3) + "§7§l%STAR%§r§f%ENDBRACKET%"),
   RICH(8700, it -> "§e%STARTBRACKET%§6" + it.charAt(0) + "§e" + it.charAt(1) + it.charAt(2) + "§b" + it.charAt(3) + "§3§l%STAR%§r§b%ENDBRACKET%"),
   SANGUINE(8800, it -> "§c%STARTBRACKET%§4" + it.charAt(0) + "§c" + it.charAt(1) + it.charAt(2) + "§0" + it.charAt(3) + "§8§l%STAR%§r§0%ENDBRACKET%"),
   TITANIC(8900, it -> "§b%STARTBRACKET%§3" + it.charAt(0) + "§b" + it.charAt(1) + it.charAt(2) + "§9" + it.charAt(3) + "§1§l%STAR%§r§1%ENDBRACKET%"),
   UNORTHODOX(9000, it -> "§d%STARTBRACKET%§5" + it.charAt(0) + "§d" + it.charAt(1) + it.charAt(2) + "§e" + it.charAt(3) + "§6§l%STAR%§r§e%ENDBRACKET%"),
   VOLCANIC(9100, it -> "§c%STARTBRACKET%§4" + it.charAt(0) + "§c" + it.charAt(1) + it.charAt(2) + "§6" + it.charAt(3) + "§e§l%STAR%§r§6%ENDBRACKET%"),
   WEEPING_CHERRY(9200, it -> "§a%STARTBRACKET%§2" + it.charAt(0) + "§a" + it.charAt(1) + it.charAt(2) + "§d" + it.charAt(3) + "§5§l%STAR%§r§d%ENDBRACKET%"),
   X_RAY(9300, it -> "§7%STARTBRACKET%§f" + it.charAt(0) + "§7" + it.charAt(1) + it.charAt(2) + "§b" + it.charAt(3) + "§3§l%STAR%§r§b%ENDBRACKET%"),
   YEARN(9400, it -> "§e%STARTBRACKET%§6" + it.charAt(0) + "§e" + it.charAt(1) + it.charAt(2) + "§7" + it.charAt(3) + "§8§l%STAR%§r§7%ENDBRACKET%"),
   ZEBRA(9500, it -> "§f%STARTBRACKET%§0" + it.charAt(0) + "§8" + it.charAt(1) + it.charAt(2) + "§7" + it.charAt(3) + "§8§l%STAR%§r§7%ENDBRACKET%"),
   CAUTION(9600, it -> "§e%STARTBRACKET%§6" + it.charAt(0) + "§e" + it.charAt(1) + it.charAt(2) + "§0" + it.charAt(3) + "§8§l%STAR%§r§0%ENDBRACKET%"),
   INDESCRIBABLE(9700, it -> "§b%STARTBRACKET%§3" + it.charAt(0) + "§b" + it.charAt(1) + it.charAt(2) + "§d" + it.charAt(3) + "§5§l%STAR%§r§d%ENDBRACKET%"),
   FORGOTTEN(9800, it -> "§8%STARTBRACKET%§0" + it.charAt(0) + "§8" + it.charAt(1) + it.charAt(2) + "§7" + it.charAt(3) + "§f§l%STAR%§r§7%ENDBRACKET%"),
   FUSE(9900, it -> "§e%STARTBRACKET%§6" + it.charAt(0) + "§e" + it.charAt(1) + it.charAt(2) + "§c" + it.charAt(3) + "§4§l%STAR%§r§c%ENDBRACKET%"),
   PRESTIGIOUS(
      10000,
      it -> "§b%STARTBRACKET%§3"
         + StringsKt.take(it, 1)
         + "§b"
         + StringsKt.dropLast(StringsKt.drop(it, 1), 1)
         + "§4"
         + StringsKt.takeLast(StringsKt.drop(it, 1), 1)
         + "§c§l%STAR%§r§4%ENDBRACKET%"
   );

   @NotNull
   public static final BedwarsPrestigeCompanion Companion = new BedwarsPrestigeCompanion(null);
   private final int requiredStars;
   @NotNull
   private final Function1<String, String> callback;
   private static final BedwarsPrestige[] bedwarsPrestiges = createValues();
   private static final EnumEntries enumEntries = EnumEntriesKt.enumEntries(bedwarsPrestiges);

   private BedwarsPrestige(int minimumStars, Function1<? super String, String> callback) {
      this.requiredStars = minimumStars;
      this.callback = (Function1)callback;
   }

   public final int getRequiredStars() {
      return this.requiredStars;
   }

   @NotNull
   public static EnumEntries<BedwarsPrestige> getEnumEntries() {
      return enumEntries;
   }

   private static final BedwarsPrestige[] createValues() {
      return new BedwarsPrestige[]{
         STONE,
         IRON,
         GOLD,
         DIAMOND,
         EMERALD,
         SAPPHIRE,
         RUBY,
         CRYSTAL,
         OPAL,
         AMETHYST,
         RAINBOW,
         IRON_PRIME,
         GOLD_PRIME,
         DIAMOND_PRIME,
         EMERALD_PRIME,
         SAPPHIRE_PRIME,
         RUBY_PRIME,
         CRYSTAL_PRIME,
         OPAL_PRIME,
         AMETHYST_PRIME,
         MIRROR,
         LIGHT,
         DAWN,
         DUSK,
         AIR,
         WIND,
         NEBULA,
         THUNDER,
         EARTH,
         WATER,
         FIRE,
         SUNRISE,
         ECLIPSE,
         GAMMA,
         MAJESTIC,
         ANDESINE,
         MARINE,
         ELEMENT,
         GALAXY,
         ATOMIC,
         SUNSET,
         TIME,
         WINTER,
         OBSIDIAN,
         SPRING,
         ICE,
         SUMMER,
         SPINEL,
         AUTUMN,
         MYSTIC,
         ETERNAL,
         BURNOUT,
         COOLDOWN,
         OBLITERATION,
         ENDER,
         BRUST,
         COMICAL,
         LUSTERLOST,
         MAELSTROM,
         TIME_UNDONE,
         UMBRELLA,
         LUMINOUS,
         TORTILLA,
         CORN,
         BITTERSWEET,
         SWEETSOUR,
         POP,
         BUBBLEGUM,
         CONTRAST,
         BLENDED,
         ALLAY,
         BLAZE,
         CREEPER,
         DROWNED,
         ENDERMAN,
         FROG,
         GHAST,
         HOGLIN,
         IRON_GOLEM,
         JERRY,
         KRINGLE,
         LIQUID,
         MINT,
         NEGLECTED,
         ONION,
         POSER,
         QUARTZ,
         RICH,
         SANGUINE,
         TITANIC,
         UNORTHODOX,
         VOLCANIC,
         WEEPING_CHERRY,
         X_RAY,
         YEARN,
         ZEBRA,
         CAUTION,
         INDESCRIBABLE,
         FORGOTTEN,
         FUSE,
         PRESTIGIOUS
      };
   }

   public static final Function1 getFormatterOf(BedwarsPrestige bedwarsPrestige) {
      return bedwarsPrestige.callback;
   }
}
