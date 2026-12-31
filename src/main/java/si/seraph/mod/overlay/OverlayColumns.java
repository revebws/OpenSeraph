package si.seraph.mod.overlay;

import java.util.List;
import java.util.Map;

import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import org.jetbrains.annotations.NotNull;

public final class OverlayColumns {
   @NotNull
   public static final OverlayColumns INSTANCE = new OverlayColumns();
   @NotNull
   private static final NameColumn nameColumn = new NameColumn();
   @NotNull
   private static final PingColumn pingColumn = new PingColumn();
   @NotNull
   private static final GuildColumn guildColumn = new GuildColumn();
   @NotNull
   private static final NetworkLevelColumn networkLevelColumn = new NetworkLevelColumn();
   @NotNull
   private static final LabelledTagColumn seraphTagsColumn = new LabelledTagColumn(true, true, false, "S. Tags");
   @NotNull
   private static final LabelledTagColumn customTagsColumn = new LabelledTagColumn(false, false, true, "C. Tags");
   @NotNull
   private static final LabelledTagColumn compactTagsColumn = new LabelledTagColumn(false, true, true, "Compact Tags");
   @NotNull
   private static final LabelledTagColumn clientColumn = new LabelledTagColumn(true, false, false, "Client");
   @NotNull
   private static final HealthColumn healthColumn = new HealthColumn();
   @NotNull
   private static final JsonPathColumn finalsColumn = new JsonPathColumn(
      "Finals", "stats.Bedwars.final_kills_bedwars", 0, it -> it.getBedwarsOverlay().getColors().getFinalsColors()
   );
   @NotNull
   private static final JsonPathColumn winsColumn = new JsonPathColumn(
      "Wins", "stats.Bedwars.wins_bedwars", 0, it -> it.getBedwarsOverlay().getColors().getWinsColors()
   );
   @NotNull
   private static final JsonPathColumn bedsColumn = new JsonPathColumn(
      "Beds", "stats.Bedwars.beds_broken_bedwars", 0, it -> it.getBedwarsOverlay().getColors().getBedsColors()
   );
   @NotNull
   private static final JsonPathColumn winstreakColumn = new JsonPathColumn(
      "WS", "stats.Bedwars.winstreak", null, it -> it.getBedwarsOverlay().getColors().getWinstreakColors()
   );
   @NotNull
   private static final JsonRatioColumn fkdrColumn = new JsonRatioColumn(
      "F/D", "stats.Bedwars.final_kills_bedwars", 0, "stats.Bedwars.final_deaths_bedwars", 0, it -> it.getBedwarsOverlay().getColors().getFkdrColors()
   );
   @NotNull
   private static final JsonRatioColumn kdrColumn = new JsonRatioColumn(
      "K/D", "stats.Bedwars.kills_bedwars", 0, "stats.Bedwars.deaths_bedwars", 0, it -> it.getBedwarsOverlay().getColors().getKdrColors()
   );
   @NotNull
   private static final JsonRatioColumn wlrColumn = new JsonRatioColumn(
      "W/L", "stats.Bedwars.wins_bedwars", 0, "stats.Bedwars.losses_bedwars", 0, it -> it.getBedwarsOverlay().getColors().getWlrColors()
   );
   @NotNull
   private static final JsonRatioColumn bblrColumn = new JsonRatioColumn(
      "BB/L", "stats.Bedwars.beds_broken_bedwars", 0, "stats.Bedwars.beds_lost_bedwars", 0, it -> it.getBedwarsOverlay().getColors().getBblrColors()
   );
   @NotNull
   private static final StarsColumn starsColumn = new StarsColumn();
   @NotNull
   private static final JsonPathColumn skywarsWinsColumn = new JsonPathColumn(
      "Wins", "stats.SkyWars.wins", 0, it -> it.getSkywarsOverlay().getColors().getWinsColors()
   );
   @NotNull
   private static final JsonRatioColumn skywarsWlrColumn = new JsonRatioColumn(
      "W/L", "stats.SkyWars.wins", 0, "stats.SkyWars.losses", 0, it -> it.getSkywarsOverlay().getColors().getWlrColors()
   );
   @NotNull
   private static final JsonPathColumn skywarsKillsColumn = new JsonPathColumn(
      "Kills", "stats.SkyWars.kills", 0, it -> it.getSkywarsOverlay().getColors().getKillsColors()
   );
   @NotNull
   private static final JsonRatioColumn skywarsKdrColumn = new JsonRatioColumn(
      "K/D", "stats.SkyWars.kills", 0, "stats.SkyWars.deaths", 0, it -> it.getSkywarsOverlay().getColors().getKdrColors()
   );
   @NotNull
   private static final JsonPathColumn skywarsWinstreakColumn = new JsonPathColumn(
      "WS", "stats.SkyWars.winstreak", null, it -> it.getSkywarsOverlay().getColors().getWinsColors()
   );
   @NotNull
   private static final LevelColumn levelColumn = new LevelColumn();
   @NotNull
   private static final JsonPathColumn duelsWinsColumn = new JsonPathColumn(
      "Wins", "stats.Duels.wins", 0, it -> it.getDuelsOverlay().getColors().getWinsColors()
   );
   @NotNull
   private static final JsonRatioColumn duelsWlrColumn = new JsonRatioColumn(
      "W/L", "stats.Duels.wins", 0, "stats.Duels.losses", 0, it -> it.getDuelsOverlay().getColors().getWlrColors()
   );
   @NotNull
   private static final JsonPathColumn duelsKillsColumn = new JsonPathColumn(
      "Kills", "stats.Duels.kills", 0, it -> it.getDuelsOverlay().getColors().getKillsColors()
   );
   @NotNull
   private static final JsonRatioColumn duelsKdrColumn = new JsonRatioColumn(
      "K/D", "stats.Duels.kills", 0, "stats.Duels.deaths", 0, it -> it.getDuelsOverlay().getColors().getKdrColors()
   );
   @NotNull
   private static final JsonPathColumn duelsWinstreakColumn = new JsonPathColumn(
      "WS", "stats.Duels.current_winstreak", null, it -> it.getDuelsOverlay().getColors().getWinstreakColors()
   );
   @NotNull
   private static final Map<String, OverlayColumn> commonColumnsById;
   @NotNull
   private static final Map<String, OverlayColumn> bedwarsColumnsById;
   @NotNull
   private static final Map<String, OverlayColumn> skywarsColumnsById;
   @NotNull
   private static final Map<String, OverlayColumn> duelsColumnsById;
   @NotNull
   private static final List<OverlayColumn> bedwarsColumns;
   @NotNull
   private static final List<OverlayColumn> skywarsColumns;
   @NotNull
   private static final List<OverlayColumn> duelsColumns;

   private OverlayColumns() {
   }

   @NotNull
   public final NameColumn getNameColumn() {
      return nameColumn;
   }

   @NotNull
   public final PingColumn getPingColumn() {
      return pingColumn;
   }

   @NotNull
   public final GuildColumn getGuildColumn() {
      return guildColumn;
   }

   @NotNull
   public final NetworkLevelColumn getNetworkLevelColumn() {
      return networkLevelColumn;
   }

   @NotNull
   public final LabelledTagColumn getSeraphTagsColumn() {
      return seraphTagsColumn;
   }

   @NotNull
   public final LabelledTagColumn getCustomTagsColumn() {
      return customTagsColumn;
   }

   @NotNull
   public final LabelledTagColumn getCompactTagsColumn() {
      return compactTagsColumn;
   }

   @NotNull
   public final LabelledTagColumn getClientColumn() {
      return clientColumn;
   }

   @NotNull
   public final HealthColumn getHealthColumn() {
      return healthColumn;
   }

   @NotNull
   public final JsonPathColumn getFinalsColumn() {
      return finalsColumn;
   }

   @NotNull
   public final JsonPathColumn getWinsColumn() {
      return winsColumn;
   }

   @NotNull
   public final JsonPathColumn getBedsColumn() {
      return bedsColumn;
   }

   @NotNull
   public final JsonPathColumn getWinstreakColumn() {
      return winstreakColumn;
   }

   @NotNull
   public final JsonRatioColumn getFkdrColumn() {
      return fkdrColumn;
   }

   @NotNull
   public final JsonRatioColumn getKdrColumn() {
      return kdrColumn;
   }

   @NotNull
   public final JsonRatioColumn getWlrColumn() {
      return wlrColumn;
   }

   @NotNull
   public final JsonRatioColumn getBblrColumn() {
      return bblrColumn;
   }

   @NotNull
   public final StarsColumn getStarsColumn() {
      return starsColumn;
   }

   @NotNull
   public final JsonPathColumn getSkywarsWinsColumn() {
      return skywarsWinsColumn;
   }

   @NotNull
   public final JsonRatioColumn getSkywarsWlrColumn() {
      return skywarsWlrColumn;
   }

   @NotNull
   public final JsonPathColumn getSkywarsKillsColumn() {
      return skywarsKillsColumn;
   }

   @NotNull
   public final JsonRatioColumn getSkywarsKdrColumn() {
      return skywarsKdrColumn;
   }

   @NotNull
   public final JsonPathColumn getSkywarsWinstreakColumn() {
      return skywarsWinstreakColumn;
   }

   @NotNull
   public final LevelColumn getLevelColumn() {
      return levelColumn;
   }

   @NotNull
   public final JsonPathColumn getDuelsWinsColumn() {
      return duelsWinsColumn;
   }

   @NotNull
   public final JsonRatioColumn getDuelsWlrColumn() {
      return duelsWlrColumn;
   }

   @NotNull
   public final JsonPathColumn getDuelsKillsColumn() {
      return duelsKillsColumn;
   }

   @NotNull
   public final JsonRatioColumn getDuelsKdrColumn() {
      return duelsKdrColumn;
   }

   @NotNull
   public final JsonPathColumn getDuelsWinstreakColumn() {
      return duelsWinstreakColumn;
   }

   @NotNull
   public final Map<String, OverlayColumn> getCommonColumnsById() {
      return commonColumnsById;
   }

   @NotNull
   public final Map<String, OverlayColumn> getBedwarsColumnsById() {
      return bedwarsColumnsById;
   }

   @NotNull
   public final Map<String, OverlayColumn> getSkywarsColumnsById() {
      return skywarsColumnsById;
   }

   @NotNull
   public final Map<String, OverlayColumn> getDuelsColumnsById() {
      return duelsColumnsById;
   }

   @NotNull
   public final List<OverlayColumn> getBedwarsColumns() {
      return bedwarsColumns;
   }

   @NotNull
   public final List<OverlayColumn> getSkywarsColumns() {
      return skywarsColumns;
   }

   @NotNull
   public final List<OverlayColumn> getDuelsColumns() {
      return duelsColumns;
   }

   static {
      Pair[] pairs = new Pair[]{
         TuplesKt.to("name", nameColumn),
         TuplesKt.to("hp", healthColumn),
         TuplesKt.to("ping", pingColumn),
         TuplesKt.to("tags", seraphTagsColumn),
         TuplesKt.to("custom_tags", customTagsColumn),
         TuplesKt.to("client", clientColumn),
         TuplesKt.to("guild", guildColumn),
         TuplesKt.to("nw_level", networkLevelColumn)
      };
      commonColumnsById = MapsKt.mapOf(pairs);
      Map commonColumns = commonColumnsById;
      pairs = new Pair[]{
         TuplesKt.to("finals", finalsColumn),
         TuplesKt.to("wins", winsColumn),
         TuplesKt.to("beds", bedsColumn),
         TuplesKt.to("ws", winstreakColumn),
         TuplesKt.to("fkdr", fkdrColumn),
         TuplesKt.to("kdr", kdrColumn),
         TuplesKt.to("wlr", wlrColumn),
         TuplesKt.to("bblr", bblrColumn),
         TuplesKt.to("stars", starsColumn)
      };
      bedwarsColumnsById = MapsKt.plus(commonColumns, MapsKt.mapOf(pairs));
      commonColumns = commonColumnsById;
      pairs = new Pair[]{
         TuplesKt.to("wins", skywarsWinsColumn),
         TuplesKt.to("wlr", skywarsWlrColumn),
         TuplesKt.to("kills", skywarsKillsColumn),
         TuplesKt.to("kdr", skywarsKdrColumn),
         TuplesKt.to("ws", skywarsWinstreakColumn),
         TuplesKt.to("level", levelColumn)
      };
      skywarsColumnsById = MapsKt.plus(commonColumns, MapsKt.mapOf(pairs));
      commonColumns = commonColumnsById;
      pairs = new Pair[]{
         TuplesKt.to("wins", duelsWinsColumn),
         TuplesKt.to("wlr", duelsWlrColumn),
         TuplesKt.to("kills", duelsKillsColumn),
         TuplesKt.to("kdr", duelsKdrColumn),
         TuplesKt.to("ws", duelsWinstreakColumn)
      };
      duelsColumnsById = MapsKt.plus(commonColumns, MapsKt.mapOf(pairs));
      OverlayColumn[] columns = new OverlayColumn[]{
         starsColumn,
         nameColumn,
         healthColumn,
         finalsColumn,
         fkdrColumn,
         winsColumn,
         wlrColumn,
         bedsColumn,
         bblrColumn,
         kdrColumn,
         winstreakColumn,
         pingColumn,
         seraphTagsColumn,
         customTagsColumn,
         clientColumn,
         guildColumn,
         networkLevelColumn
      };
      bedwarsColumns = CollectionsKt.listOf(columns);
      OverlayColumn[] skywarsColumnArray = new OverlayColumn[]{
         levelColumn,
         nameColumn,
         healthColumn,
         skywarsWinsColumn,
         skywarsKillsColumn,
         skywarsKdrColumn,
         skywarsWlrColumn,
         skywarsWinstreakColumn,
         pingColumn,
         seraphTagsColumn,
         customTagsColumn,
         clientColumn,
         guildColumn,
         networkLevelColumn
      };
      skywarsColumns = CollectionsKt.listOf(skywarsColumnArray);
      OverlayColumn[] duelsColumnArray = new OverlayColumn[]{
         nameColumn,
         healthColumn,
         duelsWinsColumn,
         duelsKillsColumn,
         duelsKdrColumn,
         duelsWlrColumn,
         duelsWinstreakColumn,
         pingColumn,
         seraphTagsColumn,
         customTagsColumn,
         clientColumn,
         guildColumn,
         networkLevelColumn
      };
      duelsColumns = CollectionsKt.listOf(duelsColumnArray);
   }
}
