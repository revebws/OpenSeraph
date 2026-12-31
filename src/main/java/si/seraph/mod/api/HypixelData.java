package si.seraph.mod.api;

import java.util.Collection;
import java.util.Map.Entry;
import java.util.Map;
import java.util.Set;
import java.util.function.BiFunction;
import java.util.function.Function;

import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;
import kotlinx.serialization.json.JsonElement;
import kotlinx.serialization.json.JsonObject;
import kotlinx.serialization.json.JsonPrimitive;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import si.seraph.mod.util.JsonBacked;
import si.seraph.mod.util.JsonElementUtil;
import si.seraph.mod.util.LazyJsonObject;
import si.seraph.mod.util.RankDisplay;

public final class HypixelData implements JsonBacked {
   static final KProperty<Object>[] kPropertys;
   private final LazyJsonObject lazyJsonObject;
   @NotNull
   private final JsonObject player;
   @Nullable
   private final String error;
   @NotNull
   private final Lazy rankInfoLazy;
   @NotNull
   private final ReadOnlyProperty readOnlyProperty;
   @NotNull
   private final ReadOnlyProperty readOnlyProperty2;
   @NotNull
   private final ReadOnlyProperty starsDelegate;
   @NotNull
   private final ReadOnlyProperty finalKillsDelegate;
   @NotNull
   private final ReadOnlyProperty finalDeathsDelegate;
   @NotNull
   private final ReadOnlyProperty bedwarsWinsDelegate;
   @NotNull
   private final ReadOnlyProperty bedwarsLossesDelegate;
   @NotNull
   private final ReadOnlyProperty bedsBrokenDelegate;
   @NotNull
   private final ReadOnlyProperty bedsLostDelegate;
   @NotNull
   private final ReadOnlyProperty formattedSkywarsLevelDelegate;
   @NotNull
   private final ReadOnlyProperty skywarsExpDelegate;
   @NotNull
   private final ReadOnlyProperty networkExpDelegate;
   private final int networkLevel;
   @NotNull
   private final ReadOnlyProperty skywarsWinsDelegate;
   @NotNull
   private final ReadOnlyProperty skywarsLossesDelegate;
   @NotNull
   private final ReadOnlyProperty skywarsKillsDelegate;
   @NotNull
   private final ReadOnlyProperty skywarsDeathsDelegate;
   @NotNull
   private final ReadOnlyProperty skywarsWinstreakDelegate;
   @NotNull
   private final ReadOnlyProperty duelsWinsDelegate;
   @NotNull
   private final ReadOnlyProperty duelsLossesDelegate;
   @NotNull
   private final ReadOnlyProperty duelsKillsDelegate;
   @NotNull
   private final ReadOnlyProperty duelsDeathsDelegate;
   @NotNull
   private final ReadOnlyProperty duelsWinstreakDelegate;

   public HypixelData(@NotNull JsonObject player) {
      String errorMessage;
      label14: {
         this.lazyJsonObject = new LazyJsonObject(player);
         this.player = player;
         JsonElement errorElement = this.findElement("error");
         if (errorElement != null) {
            errorMessage = JsonElementUtil.stringOrNull(errorElement);
            if (errorMessage != null) {
               break label14;
            }
         }

         JsonElement jsonElement = this.findElement("cause");
         errorMessage = jsonElement != null ? JsonElementUtil.stringOrNull(jsonElement) : null;
      }

      this.error = errorMessage;
      this.rankInfoLazy = LazyKt.lazy(() -> new RankDisplay(this.player));
      this.readOnlyProperty = this.stringProperty("stats.Bedwars.active_star", "");
      this.readOnlyProperty2 = this.stringProperty("stats.Bedwars.active_prestige_scheme", "");
      this.starsDelegate = this.intProperty("achievements.bedwars_level", 1);
      this.finalKillsDelegate = this.intProperty("stats.Bedwars.final_kills_bedwars", 0);
      this.finalDeathsDelegate = this.intProperty("stats.Bedwars.final_deaths_bedwars", 0);
      this.bedwarsWinsDelegate = this.intProperty("stats.Bedwars.wins_bedwars", 0);
      this.bedwarsLossesDelegate = this.intProperty("stats.Bedwars.losses_bedwars", 0);
      this.bedsBrokenDelegate = this.intProperty("stats.Bedwars.beds_broken_bedwars", 0);
      this.bedsLostDelegate = this.intProperty("stats.Bedwars.beds_lost_bedwars", 0);
      this.formattedSkywarsLevelDelegate = this.stringProperty("stats.SkyWars.levelFormattedWithBrackets", "§7[§71§7✯§7]§r");
      this.skywarsExpDelegate = this.floatProperty("stats.SkyWars.skywars_experience", 0.0F);
      this.networkExpDelegate = this.longProperty("networkExp", 0L);
      this.networkLevel = (int)(Math.sqrt((double)2 * this.getNetworkExp() + 30625) / 50 - 2.5);
      this.skywarsWinsDelegate = this.intProperty("stats.SkyWars.wins", 0);
      this.skywarsLossesDelegate = this.intProperty("stats.SkyWars.losses", 0);
      this.skywarsKillsDelegate = this.intProperty("stats.SkyWars.kills", 0);
      this.skywarsDeathsDelegate = this.intProperty("stats.SkyWars.deaths", 0);
      this.skywarsWinstreakDelegate = this.intProperty("stats.SkyWars.winstreak", 0);
      this.duelsWinsDelegate = this.intProperty("stats.Duels.wins", 0);
      this.duelsLossesDelegate = this.intProperty("stats.Duels.losses", 0);
      this.duelsKillsDelegate = this.intProperty("stats.Duels.kills", 0);
      this.duelsDeathsDelegate = this.intProperty("stats.Duels.deaths", 0);
      this.duelsWinstreakDelegate = this.intProperty("stats.Duels.current_winstreak", 0);
   }

   @Nullable
   public final String getError() {
      return this.error;
   }

   @NotNull
   public final RankDisplay getRankInfo() {
      Lazy rankLazy = this.rankInfoLazy;
      return (RankDisplay)rankLazy.getValue();
   }

   @NotNull
   public final String getActiveStar() {
      return (String)this.readOnlyProperty.getValue(this, kPropertys[0]);
   }

   @NotNull
   public final String getActivePrestige() {
      return (String)this.readOnlyProperty2.getValue(this, kPropertys[1]);
   }

   public final int getStars() {
      return ((Number)this.starsDelegate.getValue(this, kPropertys[2])).intValue();
   }

   public final int getFinalKills() {
      return ((Number)this.finalKillsDelegate.getValue(this, kPropertys[3])).intValue();
   }

   public final int getFinalDeaths() {
      return ((Number)this.finalDeathsDelegate.getValue(this, kPropertys[4])).intValue();
   }

   public final int getBedwarsWins() {
      return ((Number)this.bedwarsWinsDelegate.getValue(this, kPropertys[5])).intValue();
   }

   public final int getBedwarsLosses() {
      return ((Number)this.bedwarsLossesDelegate.getValue(this, kPropertys[6])).intValue();
   }

   public final int getBedsBroken() {
      return ((Number)this.bedsBrokenDelegate.getValue(this, kPropertys[7])).intValue();
   }

   public final int getBedsLost() {
      return ((Number)this.bedsLostDelegate.getValue(this, kPropertys[8])).intValue();
   }

   @NotNull
   public final String getFormattedSkywarsLevel() {
      return (String)this.formattedSkywarsLevelDelegate.getValue(this, kPropertys[9]);
   }

   public final float getSkywarsExp() {
      return ((Number)this.skywarsExpDelegate.getValue(this, kPropertys[10])).floatValue();
   }

   public final long getNetworkExp() {
      return ((Number)this.networkExpDelegate.getValue(this, kPropertys[11])).longValue();
   }

   public final int getNetworkLevel() {
      return this.networkLevel;
   }

   public final int getSkywarsWins() {
      return ((Number)this.skywarsWinsDelegate.getValue(this, kPropertys[12])).intValue();
   }

   public final int getSkywarsLosses() {
      return ((Number)this.skywarsLossesDelegate.getValue(this, kPropertys[13])).intValue();
   }

   public final int getSkywarsKills() {
      return ((Number)this.skywarsKillsDelegate.getValue(this, kPropertys[14])).intValue();
   }

   public final int getSkywarsDeaths() {
      return ((Number)this.skywarsDeathsDelegate.getValue(this, kPropertys[15])).intValue();
   }

   public final int getSkywarsWinstreak() {
      return ((Number)this.skywarsWinstreakDelegate.getValue(this, kPropertys[16])).intValue();
   }

   public final int getDuelsWins() {
      return ((Number)this.duelsWinsDelegate.getValue(this, kPropertys[17])).intValue();
   }

   public final int getDuelsLosses() {
      return ((Number)this.duelsLossesDelegate.getValue(this, kPropertys[18])).intValue();
   }

   public final int getDuelsKills() {
      return ((Number)this.duelsKillsDelegate.getValue(this, kPropertys[19])).intValue();
   }

   public final int getDuelsDeaths() {
      return ((Number)this.duelsDeathsDelegate.getValue(this, kPropertys[20])).intValue();
   }

   public final int getDuelsWinstreak() {
      return ((Number)this.duelsWinstreakDelegate.getValue(this, kPropertys[21])).intValue();
   }

   @NotNull
   public final String getRankPrefix() {
      String prefix = this.getRankInfo().getPrefix();
      return !Intrinsics.areEqual(prefix, "§7") ? prefix + ' ' : prefix;
   }

   private final JsonObject getPlayer() {
      return this.player;
   }

   @NotNull
   public final HypixelData copy(@NotNull JsonObject player) {
      return new HypixelData(player);
   }

   @NotNull
   @Override
   public String toString() {
      return "HypixelData(player=" + this.player + ')';
   }

   @Override
   public int hashCode() {
      return this.player.hashCode();
   }

   @Override
   public boolean equals(@Nullable Object other) {
      if (this == other) {
         return true;
      } else if (!(other instanceof HypixelData)) {
         return false;
      } else {
         HypixelData hypixelData = (HypixelData)other;
         return Intrinsics.areEqual(this.player, hypixelData.player);
      }
   }

   @NotNull
   @Override
   public JsonObject getRawJson() {
      return this.lazyJsonObject.getRawJson();
   }

   @Nullable
   @Override
   public JsonElement findElement(@NotNull String path) {
      return this.lazyJsonObject.findElement(path);
   }

   @NotNull
   @Override
   public <T> ReadOnlyProperty<Object, T> jsonProperty(@NotNull String key, T fallback, @NotNull Function1<? super JsonPrimitive, ? extends T> transform) {
      return this.lazyJsonObject.jsonProperty(key, fallback, transform);
   }

   @NotNull
   @Override
   public ReadOnlyProperty<Object, Integer> intProperty(@NotNull String key, int fallback) {
      return this.lazyJsonObject.intProperty(key, fallback);
   }

   @NotNull
   @Override
   public ReadOnlyProperty<Object, Long> longProperty(@NotNull String key, long fallback) {
      return this.lazyJsonObject.longProperty(key, fallback);
   }

   @NotNull
   @Override
   public ReadOnlyProperty<Object, Double> doubleProperty(@NotNull String key, double fallback) {
      return this.lazyJsonObject.doubleProperty(key, fallback);
   }

   @NotNull
   @Override
   public ReadOnlyProperty<Object, Float> floatProperty(@NotNull String key, float fallback) {
      return this.lazyJsonObject.floatProperty(key, fallback);
   }

   @NotNull
   @Override
   public ReadOnlyProperty<Object, Boolean> booleanProperty(@NotNull String key, boolean fallback) {
      return this.lazyJsonObject.booleanProperty(key, fallback);
   }

   @NotNull
   @Override
   public ReadOnlyProperty<Object, String> stringProperty(@NotNull String key, @NotNull String defaultValue) {
      return this.lazyJsonObject.stringProperty(key, defaultValue);
   }

   @Override
   public boolean isEmpty() {
      return this.lazyJsonObject.isEmpty();
   }

   public boolean containsKey(@NotNull String key) {
      return this.lazyJsonObject.containsKey((Object)key);
   }

   public boolean containsValue(@NotNull JsonElement value) {
      return this.lazyJsonObject.containsValue((Object)value);
   }

   @Nullable
   public JsonElement get(@NotNull String key) {
      return this.lazyJsonObject.get((Object)key);
   }

   @Override
   public int size() {
      return this.lazyJsonObject.size();
   }

   @NotNull
   @Override
   public Set<String> keySet() {
      return this.lazyJsonObject.keySet();
   }

   @NotNull
   @Override
   public Collection<JsonElement> values() {
      return this.lazyJsonObject.values();
   }

   @NotNull
   @Override
   public Set<Entry<String, JsonElement>> entrySet() {
      return this.lazyJsonObject.entrySet();
   }

   @Override
   public JsonElement put(String key, JsonElement jsonElement) {
      throw new UnsupportedOperationException("Operation is not supported for read-only collection");
   }

   public JsonElement remove(Object key) {
      throw new UnsupportedOperationException("Operation is not supported for read-only collection");
   }

   @Override
   public boolean remove(Object key, Object element) {
      throw new UnsupportedOperationException("Operation is not supported for read-only collection");
   }

   @Override
   public void putAll(Map<? extends String, ? extends JsonElement> entries) {
      throw new UnsupportedOperationException("Operation is not supported for read-only collection");
   }

   @Override
   public void clear() {
      throw new UnsupportedOperationException("Operation is not supported for read-only collection");
   }

   @Override
   public void replaceAll(BiFunction<? super String, ? super JsonElement, ? extends JsonElement> biFunction) {
      throw new UnsupportedOperationException("Operation is not supported for read-only collection");
   }

   @Override
   public JsonElement putIfAbsent(String key, JsonElement jsonElement) {
      throw new UnsupportedOperationException("Operation is not supported for read-only collection");
   }

   @Override
   public boolean replace(String key, JsonElement jsonElement, JsonElement newElement) {
      throw new UnsupportedOperationException("Operation is not supported for read-only collection");
   }

   @Override
   public JsonElement replace(String key, JsonElement jsonElement) {
      throw new UnsupportedOperationException("Operation is not supported for read-only collection");
   }

   @Override
   public JsonElement computeIfAbsent(String key, Function<? super String, ? extends JsonElement> callback) {
      throw new UnsupportedOperationException("Operation is not supported for read-only collection");
   }

   @Override
   public JsonElement computeIfPresent(String key, BiFunction<? super String, ? super JsonElement, ? extends JsonElement> biFunction) {
      throw new UnsupportedOperationException("Operation is not supported for read-only collection");
   }

   @Override
   public JsonElement compute(String key, BiFunction<? super String, ? super JsonElement, ? extends JsonElement> biFunction) {
      throw new UnsupportedOperationException("Operation is not supported for read-only collection");
   }

   @Override
   public JsonElement merge(String key, JsonElement jsonElement, BiFunction<? super JsonElement, ? super JsonElement, ? extends JsonElement> biFunction) {
      throw new UnsupportedOperationException("Operation is not supported for read-only collection");
   }

   @Override
   public final boolean containsKey(Object key) {
      return key instanceof String && this.containsKey((String)key);
   }

   @Override
   public final boolean containsValue(Object value) {
      return value instanceof JsonElement && this.containsValue((JsonElement)value);
   }

   @Override
   public final JsonElement get(Object key) {
      return !(key instanceof String) ? null : this.get((String)key);
   }

   static {
      KProperty[] properties = new KProperty[]{
         Reflection.property1(new PropertyReference1Impl(HypixelData.class, "activeStar", "getActiveStar()Ljava/lang/String;", 0)),
         Reflection.property1(new PropertyReference1Impl(HypixelData.class, "activePrestige", "getActivePrestige()Ljava/lang/String;", 0)),
         Reflection.property1(new PropertyReference1Impl(HypixelData.class, "stars", "getStars()I", 0)),
         Reflection.property1(new PropertyReference1Impl(HypixelData.class, "finalKills", "getFinalKills()I", 0)),
         Reflection.property1(new PropertyReference1Impl(HypixelData.class, "finalDeaths", "getFinalDeaths()I", 0)),
         Reflection.property1(new PropertyReference1Impl(HypixelData.class, "bedwarsWins", "getBedwarsWins()I", 0)),
         Reflection.property1(new PropertyReference1Impl(HypixelData.class, "bedwarsLosses", "getBedwarsLosses()I", 0)),
         Reflection.property1(new PropertyReference1Impl(HypixelData.class, "bedsBroken", "getBedsBroken()I", 0)),
         Reflection.property1(new PropertyReference1Impl(HypixelData.class, "bedsLost", "getBedsLost()I", 0)),
         Reflection.property1(new PropertyReference1Impl(HypixelData.class, "formattedSkywarsLevel", "getFormattedSkywarsLevel()Ljava/lang/String;", 0)),
         Reflection.property1(new PropertyReference1Impl(HypixelData.class, "skywarsExp", "getSkywarsExp()F", 0)),
         Reflection.property1(new PropertyReference1Impl(HypixelData.class, "networkExp", "getNetworkExp()J", 0)),
         Reflection.property1(new PropertyReference1Impl(HypixelData.class, "skywarsWins", "getSkywarsWins()I", 0)),
         Reflection.property1(new PropertyReference1Impl(HypixelData.class, "skywarsLosses", "getSkywarsLosses()I", 0)),
         Reflection.property1(new PropertyReference1Impl(HypixelData.class, "skywarsKills", "getSkywarsKills()I", 0)),
         Reflection.property1(new PropertyReference1Impl(HypixelData.class, "skywarsDeaths", "getSkywarsDeaths()I", 0)),
         Reflection.property1(new PropertyReference1Impl(HypixelData.class, "skywarsWinstreak", "getSkywarsWinstreak()I", 0)),
         Reflection.property1(new PropertyReference1Impl(HypixelData.class, "duelsWins", "getDuelsWins()I", 0)),
         Reflection.property1(new PropertyReference1Impl(HypixelData.class, "duelsLosses", "getDuelsLosses()I", 0)),
         Reflection.property1(new PropertyReference1Impl(HypixelData.class, "duelsKills", "getDuelsKills()I", 0)),
         Reflection.property1(new PropertyReference1Impl(HypixelData.class, "duelsDeaths", "getDuelsDeaths()I", 0)),
         Reflection.property1(new PropertyReference1Impl(HypixelData.class, "duelsWinstreak", "getDuelsWinstreak()I", 0))
      };
      kPropertys = properties;
   }
}
