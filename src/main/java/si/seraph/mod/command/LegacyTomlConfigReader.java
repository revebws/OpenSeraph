package si.seraph.mod.command;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map.Entry;
import java.util.Map;

import com.moandjiezana.toml.Toml;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;
import kotlin.text.StringsKt;
import kotlin.text.UStringsKt;
import kotlinx.serialization.json.JsonArray;
import kotlinx.serialization.json.JsonElement;
import kotlinx.serialization.json.JsonElementBuildersKt;
import kotlinx.serialization.json.JsonElementKt;
import kotlinx.serialization.json.JsonNull;
import kotlinx.serialization.json.JsonObject;
import kotlinx.serialization.json.JsonObjectBuilder;
import org.jetbrains.annotations.NotNull;

import si.seraph.mod.util.KotlinDefaults;
import si.seraph.mod.util.KotlinInterop;

public final class LegacyTomlConfigReader {
   private static final Object getByPath(Map<?, ?> root, String path) {
      CharSequence pathText = path;
      String[] delimiters = new String[]{"."};
      List keys = KotlinDefaults.split(pathText, delimiters, false, 0, 6, null);
      Object value = root;

      for (String key : (Iterable<String>)keys) {
         if (!(value instanceof Map)) {
            return null;
         }

         value = ((Map)value).get(key);
      }

      return value;
   }

   @NotNull
   public static final Map<String, JsonElement> readOverrides(@NotNull Toml toml) {
      Map overrides = new LinkedHashMap();
      Map tomlValues = toml.toMap();
      copyValue(tomlValues, overrides, "api.seraph_api_key", "api.seraph_api_key");
      copyValue(tomlValues, overrides, "api.hypixel_api_key", "api.hypixel_api_key");
      copyValue(tomlValues, overrides, "api.use_seraph_player_cache", "api.use_seraph_player_cache");
      copyValue(tomlValues, overrides, "anticheat.autoblock", "anticheat.autoblock");
      copyValue(tomlValues, overrides, "anticheat.legit_scaffold", "anticheat.legit_scaffold");
      copyValue(tomlValues, overrides, "overlay.general.enabled", "overlay.modes.bw.enabled");
      copyValue(tomlValues, overrides, "overlay.general.highlight_snipers", "overlay.general.highlight_snipers");
      copyColor(tomlValues, overrides, "overlay.general.sniper_highlight_color", "overlay.general.sniper_highlight_color");
      copyValue(tomlValues, overrides, "overlay.compact.compact_mode", "overlay.modes.bw.compact_mode");
      Object columnsValue = getByPath(tomlValues, "overlay.columns.columns_format");
      String columnsFormat = columnsValue instanceof String ? (String)columnsValue : null;
      if (columnsFormat != null) {
         CharSequence formatText = columnsFormat;
         String[] delimiters = new String[]{"-"};
         Iterable iterable = KotlinDefaults.split(formatText, delimiters, false, 0, 6, null);
         ArrayList columnElements = new ArrayList(CollectionsKt.collectionSizeOrDefault(iterable, 10));

         for (Object element : iterable) {
            String columnName = (String)element;
            columnElements.add(JsonElementKt.JsonPrimitive(columnName));
         }

         List columns = columnElements;
         columnsValue = new JsonArray(columns);
         overrides.put("overlay.columns.bw.columns_format", columnsValue);
      }

      copyColorRules(tomlValues, overrides, "overlay.columns.ping_colors", "overlay.columns.bw.colors.ping_colors");
      copyColorRules(tomlValues, overrides, "overlay.columns.health_colors", "overlay.columns.bw.colors.health_colors");
      copyColorRules(tomlValues, overrides, "overlay.columns.wins_colors", "overlay.columns.bw.colors.wins_colors");
      copyColorRules(tomlValues, overrides, "overlay.columns.bblr_colors", "overlay.columns.bw.colors.bblr_colors");
      copyColorRules(tomlValues, overrides, "overlay.columns.wlr_colors", "overlay.columns.bw.colors.wlr_colors");
      copyColorRules(tomlValues, overrides, "overlay.columns.beds_colors", "overlay.columns.bw.colors.beds_colors");
      copyColorRules(tomlValues, overrides, "overlay.columns.finals_colors", "overlay.columns.bw.colors.finals_colors");
      copyColorRules(tomlValues, overrides, "overlay.columns.fkdr_colors", "overlay.columns.bw.colors.fkdr_colors");
      copyValue(tomlValues, overrides, "misc.general.auto_who", "misc.general.auto_who");
      copyValue(tomlValues, overrides, "misc.general.randomized_auto_gg", "misc.general.randomized_auto_gg");
      copyValue(tomlValues, overrides, "misc.general.auto_safe_list", "misc.general.auto_safe_list");
      copyValue(tomlValues, overrides, "misc.general.replace_ping_data", "misc.general.replace_ping_data");
      copyValue(tomlValues, overrides, "misc.general.missing_trap_reminder", "misc.general.missing_trap_reminder");
      copyValue(tomlValues, overrides, "misc.general.magic_milk_timer", "misc.general.magic_milk_timer");
      copyValue(tomlValues, overrides, "misc.general.magic_milk_reminder_sound", "misc.general.magic_milk_reminder_sound");
      copyValue(tomlValues, overrides, "misc.general.bedwars_hitboxes", "misc.general.bedwars_hitboxes");
      copyValue(tomlValues, overrides, "misc.general.use_middle_click_in_bedwars_guis", "misc.general.use_middle_click_in_bedwars_guis");
      copyValue(tomlValues, overrides, "misc.walter7addons.remove_particles", "misc.walter7addons.remove_particles");
      copyValue(tomlValues, overrides, "misc.walter7addons.better_tab", "misc.walter7addons.better_tab");
      copyValue(tomlValues, overrides, "misc.walter7addons.block_dropping_protection", "misc.walter7addons.block_dropping_protection");
      copyValue(tomlValues, overrides, "tags.displays_tag_mdi_icons", "tags.displays_tag_mdi_icons");
      copyValue(tomlValues, overrides, "tags.blacklist_alerts", "tags.blacklist_alerts");
      return overrides;
   }

   private static final JsonObject applyOverrides(JsonObject jsonObject, Map<String, ? extends JsonElement> overrides) {
      Map merged = toMutableMap(jsonObject);

      for (Entry override : overrides.entrySet()) {
         String path = (String)override.getKey();
         JsonElement jsonElement = (JsonElement)override.getValue();
         CharSequence pathText = path;
         String[] delimiters = new String[]{"."};
         List keys = KotlinDefaults.split(pathText, delimiters, false, 0, 6, null);
         Map currentMap = merged;
         int i = 0;

         for (int j = keys.size() - 1; i < j; i++) {
            String key = (String)keys.get(i);
            Object child = currentMap.get(key);
            if (TypeIntrinsics.isMutableMap(child)) {
               Intrinsics.checkNotNull(child, "null cannot be cast to non-null type kotlin.collections.MutableMap<kotlin.String, kotlin.Any>");
               currentMap = TypeIntrinsics.asMutableMap(child);
            } else {
               Map childMap = new LinkedHashMap();
               currentMap.put(key, childMap);
               currentMap = childMap;
            }
         }

         currentMap.put(CollectionsKt.last(keys), jsonElement);
      }

      return toJsonObject(merged);
   }

   private static final JsonElement toJsonElement(Object raw) {
      JsonElement jsonElement;
      if (raw == null) {
         jsonElement = JsonNull.INSTANCE;
      } else if (raw instanceof Boolean) {
         jsonElement = JsonElementKt.JsonPrimitive((Boolean)raw);
      } else if (raw instanceof Number) {
         jsonElement = JsonElementKt.JsonPrimitive((Number)raw);
      } else if (raw instanceof String) {
         jsonElement = JsonElementKt.JsonPrimitive((String)raw);
      } else if (raw instanceof List) {
         Iterable iterable = (Iterable)raw;
         ArrayList elements = new ArrayList(CollectionsKt.collectionSizeOrDefault(iterable, 10));

         for (Object item : iterable) {
            elements.add(toJsonElement(item));
         }

         List elementList = elements;
         jsonElement = new JsonArray(elementList);
      } else if (raw instanceof Map) {
         JsonObjectBuilder jsonObjectBuilder = new JsonObjectBuilder();
         JsonObjectBuilder objectBuilder = jsonObjectBuilder;

         for (Entry entry : (Iterable<Entry>)((Map)raw).entrySet()) {
            Object entryKey = entry.getKey();
            Object entryValue = entry.getValue();
            objectBuilder.put(String.valueOf(entryKey), toJsonElement(entryValue));
         }

         jsonElement = jsonObjectBuilder.build();
      } else {
         jsonElement = JsonElementKt.JsonPrimitive(raw.toString());
      }

      return jsonElement;
   }

   private static final void copyValue(Map<String, Object> source, Map<String, JsonElement> target, String sourcePath, String targetKey) {
      Object found = getByPath(source, sourcePath);
      if (found != null) {
         target.put(targetKey, toJsonElement(found));
      }
   }

   private static final void copyColor(Map<String, Object> source, Map<String, JsonElement> target, String sourcePath, String targetKey) {
      try {
         Object parsed = getByPath(source, sourcePath);
         String colorText = parsed instanceof String ? (String)parsed : null;
         if (colorText != null) {
            CharSequence colorChars = colorText;
            String[] delimiters = new String[]{","};
            Iterable iterable = KotlinDefaults.split(colorChars, delimiters, false, 4, 2, null);
            ArrayList channels = new ArrayList(CollectionsKt.collectionSizeOrDefault(iterable, 10));

            for (Object element : iterable) {
               String channelText = (String)element;
               channels.add(UStringsKt.toUByte(StringsKt.trim(channelText).toString()) & 255);
            }

            parsed = channels;
            int alpha = ((Number)((List)parsed).get(0)).intValue();
            int red = ((Number)((List)parsed).get(1)).intValue();
            int green = ((Number)((List)parsed).get(2)).intValue();
            int blue = ((Number)((List)parsed).get(3)).intValue();
            target.put(targetKey, JsonElementKt.JsonPrimitive(alpha << 24 | red << 16 | green << 8 | blue));
         }

         KotlinInterop.constructResult(Unit.INSTANCE);
      } catch (Throwable throwable) {
         KotlinInterop.constructResult(ResultKt.createFailure(throwable));
      }
   }

   private static final void copyColorRules(Map<String, Object> source, Map<String, JsonElement> target, String sourcePath, String targetKey) {
      Object rawDefaultColor = getByPath(source, sourcePath + ".defaultColor");
      int defaultColor = (rawDefaultColor instanceof Number ? (Number)rawDefaultColor : null) != null ? (rawDefaultColor instanceof Number ? (Number)rawDefaultColor : null).intValue() : -1;
      Object converted = getByPath(source, sourcePath + ".rules");
      List rawRules = converted instanceof List ? (List)converted : null;
      if (rawRules == null) {
         rawRules = CollectionsKt.emptyList();
      }

      List rules = rawRules;
      converted = rules;
      ArrayList ruleElements = new ArrayList(CollectionsKt.collectionSizeOrDefault((Iterable)converted, 10));

      for (Object element : (Iterable)converted) {
         Map ruleMap = (Map)element;
         JsonObjectBuilder ruleBuilder = new JsonObjectBuilder();
         Object field = ruleMap.get("op");
         String operator = field instanceof String ? (String)field : null;
         if (operator == null) {
            operator = "GTE";
         }

         JsonElementBuildersKt.put(ruleBuilder, "op", operator);
         field = ruleMap.get("number");
         JsonElementBuildersKt.put(
            ruleBuilder,
            "number",
            (field instanceof Number ? (Number)field : null) != null ? (field instanceof Number ? (Number)field : null).doubleValue() : 0.0
         );
         field = ruleMap.get("color");
         JsonElementBuildersKt.put(
            ruleBuilder,
            "color",
            (field instanceof Number ? (Number)field : null) != null ? (field instanceof Number ? (Number)field : null).intValue() : 16777215
         );
         ruleElements.add(ruleBuilder.build());
      }

      rawDefaultColor = ruleElements;
      JsonObjectBuilder jsonObjectBuilder = new JsonObjectBuilder();
      JsonElementBuildersKt.put(jsonObjectBuilder, "defaultColor", defaultColor);
      jsonObjectBuilder.put("rules", new JsonArray((List<? extends JsonElement>)rawDefaultColor));
      converted = jsonObjectBuilder.build();
      target.put(targetKey, (JsonElement)converted);
   }

   private static final Map<String, Object> toMutableMap(JsonObject jsonObject) {
      boolean isRecursive = true;
      Map values = new LinkedHashMap();

      for (Entry entry : jsonObject.entrySet()) {
         String key = (String)entry.getKey();
         JsonElement jsonElement = (JsonElement)entry.getValue();
         values.put(key, jsonElement instanceof JsonObject ? toMutableMap((JsonObject)jsonElement) : jsonElement);
      }

      return values;
   }

   private static final JsonObject toJsonObject(Map<String, Object> values) {
      JsonObjectBuilder jsonObjectBuilder = new JsonObjectBuilder();
      JsonObjectBuilder objectBuilder = jsonObjectBuilder;

      for (Entry entry : values.entrySet()) {
         String key = (String)entry.getKey();
         Object child = entry.getValue();
         if (child instanceof JsonElement) {
            objectBuilder.put(key, (JsonElement)child);
         } else if (TypeIntrinsics.isMutableMap(child)) {
            Intrinsics.checkNotNull(child, "null cannot be cast to non-null type kotlin.collections.MutableMap<kotlin.String, kotlin.Any>");
            objectBuilder.put(key, toJsonObject(TypeIntrinsics.asMutableMap(child)));
         }
      }

      return jsonObjectBuilder.build();
   }

   public static final JsonObject mergeLegacyValues(JsonObject jsonObject, Map overrides) {
      return applyOverrides(jsonObject, overrides);
   }
}
