package si.seraph.mod.feature;

import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Map.Entry;

import io.netty.buffer.ByteBuf;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import kotlinx.serialization.json.Json;
import kotlinx.serialization.json.JsonArray;
import kotlinx.serialization.json.JsonElement;
import kotlinx.serialization.json.JsonElementKt;
import kotlinx.serialization.json.JsonObject;
import kotlinx.serialization.json.JsonPrimitive;
import net.minecraft.network.PacketBuffer;
import net.minecraft.network.play.server.S3FPacketCustomPayload;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import si.seraph.mod.Seraph;
import si.seraph.mod.platform.ClientType;
import si.seraph.mod.plugin.ServerModData;
import si.seraph.mod.util.KotlinDefaults;
import si.seraph.mod.util.KotlinInterop;

public final class ClientChannelListener {
   @NotNull
   private static final Json json = KotlinDefaults.Json(null, JsonScope -> {
      JsonScope.setIgnoreUnknownKeys(true);
      JsonScope.setLenient(true);
      return Unit.INSTANCE;
   }, 1, null);

   @NotNull
   public static final List<String> getChannels(@Nullable ClientType clientType) {
      int ordinal = clientType != null ? ClientChannelListenerSwitchMap.ordinalMap[clientType.ordinal()] : -1;

      List channels;
      switch (ordinal) {
         case 1:
            channels = CollectionsKt.listOf("badlion:modapi");
            break;
         case 2:
            String[] lunarChannels = new String[]{"apollo:json", "lunar:apollo"};
            channels = CollectionsKt.listOf(lunarChannels);
            break;
         default:
            channels = CollectionsKt.emptyList();
      }

      return channels;
   }

   @Nullable
   public static final ClientType getClientType() {
      Object result;
      try {
         result = KotlinInterop.constructResult(Seraph.INSTANCE.getClientPlatform().getClientType());
      } catch (Throwable throwable) {
         result = KotlinInterop.constructResult(ResultKt.createFailure(throwable));
      }

      return (ClientType)(KotlinInterop.getOrNull(result));
   }

   @Nullable
   public static final String getClientName(@NotNull String channel) {
      switch (channel) {
         case "badlion:modapi":
            return "Badlion Client";
            
         case "lunar:apollo":
            return "Lunar Client";
            
         case "apollo:json":
            return "Lunar Client";
      }

      return null;
   }

   private static final JsonObject parsePayload(String channelName, byte[] payload) {
      switch (channelName.hashCode()) {
         case -2089926703:
            if (!channelName.equals("badlion:modapi")) {
               return null;
            }
            break;
         case 1531444691:
            if (channelName.equals("lunar:apollo")) {
               Object result;
               try {
                  result = KotlinInterop.constructResult(ApolloSettingsReader.readSettings(payload));
               } catch (Throwable throwable) {
                  result = KotlinInterop.constructResult(ResultKt.createFailure(throwable));
               }

               return (JsonObject)(KotlinInterop.getOrNull(result));
            }

            return null;
         case 2036495539:
            if (!channelName.equals("apollo:json")) {
               return null;
            }
            break;
         default:
            return null;
      }

      Object parseResult;
      try {
         Charset charset = StandardCharsets.UTF_8;
         JsonElement jsonElement = json.parseToJsonElement(new String(payload, charset));
         JsonObject jsonObject = jsonElement instanceof JsonObject ? (JsonObject)jsonElement : null;

         parseResult = KotlinInterop.constructResult(jsonObject);
      } catch (Throwable throwable) {
         parseResult = KotlinInterop.constructResult(ResultKt.createFailure(throwable));
      }

      return (JsonObject)(KotlinInterop.getOrNull(parseResult));
   }

   @NotNull
   public static final List<String> getDisabledFeatures(@NotNull String channel, @NotNull String payload) {
      return getDisabledFeatures(channel, payload.getBytes(StandardCharsets.UTF_8));
   }

   @NotNull
   public static final List<String> getDisabledFeatures(@NotNull String channel, @NotNull byte[] payload) {
      JsonObject parsedPayload = parsePayload(channel, payload);
      if (parsedPayload == null) {
         return CollectionsKt.emptyList();
      } else {
         JsonObject jsonObject = parsedPayload;
         switch (channel) {
            case "badlion:modapi":
               return parseBadlionRestrictions(jsonObject);
               
            case "lunar:apollo":
               return parseLunarRestrictions(jsonObject);
               
            case "apollo:json":
               return parseLunarRestrictions(jsonObject);
         }

         return CollectionsKt.emptyList();
      }
   }

   private static final List<String> parseBadlionRestrictions(JsonObject jsonObject) {
      Object modsElement = jsonObject.get("modsDisallowed");
      JsonObject disallowedMods = modsElement instanceof JsonObject ? (JsonObject)modsElement : null;

      if (disallowedMods == null) {
         return CollectionsKt.emptyList();
      } else {
         modsElement = disallowedMods.entrySet();
         ArrayList disabledEntries = new ArrayList();

         for (Object modEntry : (Iterable)modsElement) {
            Entry entry = (Entry)modEntry;
            JsonElement jsonElement = (JsonElement)entry.getValue();
            JsonObject modSettings = jsonElement instanceof JsonObject ? (JsonObject)jsonElement : null;

            JsonElement disabledElement = modSettings == null ? null : modSettings.get("disabled");

            if (Intrinsics.areEqual(asBoolean(disabledElement), true)) {
               disabledEntries.add(modEntry);
            }
         }

         modsElement = disabledEntries;
         disabledEntries = new ArrayList(CollectionsKt.collectionSizeOrDefault((Iterable)modsElement, 10));

         for (Object disabledEntry : (Iterable)modsElement) {
            Entry entry1 = (Entry)disabledEntry;
            String raw = (String)entry1.getKey();
            disabledEntries.add(formatFeatureName(raw));
         }

         List disabledMods = CollectionsKt.sorted(disabledEntries);
         List listBuilder = CollectionsKt.createListBuilder();
         Object leftCpsElement = jsonObject.get("clicksPerSecondLimit");
         JsonPrimitive jsonPrimitive = leftCpsElement instanceof JsonPrimitive ? (JsonPrimitive)leftCpsElement : null;

         if (jsonPrimitive != null) {
            leftCpsElement = JsonElementKt.getIntOrNull(jsonPrimitive);
            if (leftCpsElement != null) {
               int leftCps = ((Number)leftCpsElement).intValue();
               Integer positiveLeftCps = (leftCps > 0) ? (Integer)leftCpsElement : null;

               if (positiveLeftCps != null) {
                  leftCps = positiveLeftCps.intValue();
                  listBuilder.add("left click capped at " + leftCps + " CPS");
               }
            }
         }

         leftCpsElement = jsonObject.get("clicksPerSecondLimitRight");
         JsonPrimitive rightCpsPrimitive = leftCpsElement instanceof JsonPrimitive ? (JsonPrimitive)leftCpsElement : null;

         if (rightCpsPrimitive != null) {
            leftCpsElement = JsonElementKt.getIntOrNull(rightCpsPrimitive);
            if (leftCpsElement != null) {
               int rightCps = ((Number)leftCpsElement).intValue();
               Integer positiveRightCps = (rightCps > 0) ? (Integer)leftCpsElement : null;

               if (positiveRightCps != null) {
                  rightCps = positiveRightCps.intValue();
                  listBuilder.add("right click capped at " + rightCps + " CPS");
               }
            }
         }

         modsElement = CollectionsKt.build(listBuilder);
         return CollectionsKt.plus(disabledMods, (Iterable<? extends String>)modsElement);
      }
   }

   private static final List<String> parseLunarRestrictions(JsonObject jsonObject) {
      Object settingsElement = jsonObject.get("configurable_settings");
      JsonArray jsonArray = settingsElement instanceof JsonArray ? (JsonArray)settingsElement : null;

      List settingsObjects;
      if (jsonArray == null) {
         settingsObjects = CollectionsKt.listOf(jsonObject);
      } else {
         Iterable arrayElements = jsonArray;
         ArrayList objectElements = new ArrayList();

         for (Object element : arrayElements) {
            if (element instanceof JsonObject) {
               objectElements.add(element);
            }
         }

         settingsObjects = objectElements;
      }

      Iterable iterable = settingsObjects;
      ArrayList features = new ArrayList();

      for (Object settingsEntry : iterable) {
         JsonObject settingsObject = (JsonObject)settingsEntry;
         Iterable settingFeatures = parseLunarSetting(settingsObject);
         CollectionsKt.addAll(features, settingFeatures);
      }

      return CollectionsKt.sorted(CollectionsKt.distinct(features));
   }

   private static final List<String> parseLunarSetting(JsonObject jsonObject) {
      Object raw = jsonObject.get("lunar_client_mod");
      JsonPrimitive jsonPrimitive = raw instanceof JsonPrimitive ? (JsonPrimitive)raw : null;

      if (jsonPrimitive != null) {
         raw = JsonElementKt.getContentOrNull(jsonPrimitive);
         if (raw != null) {
            return !Intrinsics.areEqual(asBoolean(jsonObject.get("enable")), true)
               ? CollectionsKt.listOf(formatFeatureName((String)raw))
               : CollectionsKt.emptyList();
         }
      }

      Object moduleElement = jsonObject.get("apollo_module");
      JsonPrimitive modulePrimitive = moduleElement instanceof JsonPrimitive ? (JsonPrimitive)moduleElement : null;

      if (modulePrimitive != null) {
         String contentOrNull = JsonElementKt.getContentOrNull(modulePrimitive);
         if (contentOrNull != null) {
            String module = contentOrNull;
            Object propertiesElement = jsonObject.get("properties");
            JsonObject properties = propertiesElement instanceof JsonObject ? (JsonObject)propertiesElement : null;

            if (properties == null) {
               return CollectionsKt.emptyList();
            }

            moduleElement = properties.entrySet();
            ArrayList disabledNames = new ArrayList();

            for (Object propertyItem : (Iterable)moduleElement) {
               Entry property = (Entry)propertyItem;
               String propertyName = (String)property.getKey();
               JsonElement jsonElement = (JsonElement)property.getValue();
               Boolean enabledFlag = asBoolean(jsonElement);
               String featureName;
               if (Intrinsics.areEqual(module, "mod_setting")
                  && KotlinDefaults.endsWith(propertyName, ".enabled", false, 2, null)
                  && Intrinsics.areEqual(enabledFlag, false)) {
                  featureName = formatFeatureName(StringsKt.removeSuffix(propertyName, ".enabled"));
               } else if (Intrinsics.areEqual(module, "server_rule")
                  && KotlinDefaults.startsWith(propertyName, "disable-", false, 2, null)
                  && Intrinsics.areEqual(enabledFlag, true)) {
                  featureName = formatFeatureName(StringsKt.removePrefix(propertyName, "disable-"));
               } else {
                  featureName = null;
               }

               if (featureName != null) {
                  disabledNames.add(featureName);
               }
            }

            return disabledNames;
         }
      }

      return CollectionsKt.emptyList();
   }

   @NotNull
   public static final List<ServerModData> getServerModData(@NotNull String channel, @NotNull String payload) {
      return getServerModData(channel, payload.getBytes(StandardCharsets.UTF_8));
   }

   @NotNull
   public static final List<ServerModData> getServerModData(@NotNull String channel, @NotNull byte[] payload) {
      JsonObject parsedPayload = parsePayload(channel, payload);
      if (parsedPayload != null) {
         JsonObject json = parsedPayload;
         String resolvedClientName = getClientName(channel);
         if (resolvedClientName == null) {
            return CollectionsKt.emptyList();
         } else {
            String clientName = resolvedClientName;
            String sourceClient = clientName;
            switch (channel.hashCode()) {
               case -2089926703:
                  if (channel.equals("badlion:modapi")) {
                     Object modElement = json.get("mod");
                     JsonPrimitive jsonPrimitive = modElement instanceof JsonPrimitive ? (JsonPrimitive)modElement : null;

                     if (jsonPrimitive == null) {
                        return CollectionsKt.emptyList();
                     }

                     String contentOrNull = JsonElementKt.getContentOrNull(jsonPrimitive);
                     if (contentOrNull == null) {
                        return CollectionsKt.emptyList();
                     }

                     String modName = contentOrNull;
                     JsonElement payloadElement = json.get("payload");
                     String client;
                     String mod;
                     JsonElement jsonElement;
                     if (payloadElement != null) {
                        jsonElement = payloadElement;
                        mod = modName;
                        client = clientName;
                     } else {
                        jsonElement = new JsonObject(MapsKt.emptyMap());
                        mod = modName;
                        client = clientName;
                     }

                     String modPayload = jsonElement.toString();
                     return CollectionsKt.listOf(new ServerModData(client, mod, modPayload));
                  }

                  return CollectionsKt.emptyList();
               case 1531444691:
                  if (!channel.equals("lunar:apollo")) {
                     return CollectionsKt.emptyList();
                  }
                  break;
               case 2036495539:
                  if (!channel.equals("apollo:json")) {
                     return CollectionsKt.emptyList();
                  }
                  break;
               default:
                  return CollectionsKt.emptyList();
            }

            Object settingsElement = json.get("configurable_settings");
            JsonArray jsonArray = settingsElement instanceof JsonArray ? (JsonArray)settingsElement : null;

            List settingsObjects;
            if (jsonArray == null) {
               settingsObjects = CollectionsKt.listOf(json);
            } else {
               Iterable arrayElements = jsonArray;
               ArrayList objectElements = new ArrayList();

               for (Object element : arrayElements) {
                  if (element instanceof JsonObject) {
                     objectElements.add(element);
                  }
               }

               settingsObjects = objectElements;
            }

            Iterable iterable = settingsObjects;
            ArrayList modEntries = new ArrayList();

            for (Object settingsEntry : iterable) {
               JsonObject jsonObject = (JsonObject)settingsEntry;
               Object moduleElement = jsonObject.get("apollo_module");
               JsonPrimitive jsonPrimitive = moduleElement instanceof JsonPrimitive ? (JsonPrimitive)moduleElement : null;

               ServerModData serverModData;
               label140: {
                  String modId;
                  label141: {
                     if (jsonPrimitive != null) {
                        String contentOrNull = JsonElementKt.getContentOrNull(jsonPrimitive);
                        if (contentOrNull != null) {
                           modId = contentOrNull;
                           break label141;
                        }
                     }

                     Object lunarElement = jsonObject.get("lunar_client_mod");
                     JsonPrimitive lunarPrimitive = lunarElement instanceof JsonPrimitive ? (JsonPrimitive)lunarElement : null;

                     String lunarModName = lunarPrimitive == null ? null : JsonElementKt.getContentOrNull(lunarPrimitive);

                     if (lunarModName == null) {
                        serverModData = null;
                        break label140;
                     }

                     modId = lunarModName;
                  }

                  JsonElement jsonElement = jsonObject.get("properties");
                  String client;
                  String mod;
                  JsonElement propertiesJson;
                  if (jsonElement != null) {
                     propertiesJson = jsonElement;
                     mod = modId;
                     client = sourceClient;
                  } else {
                     propertiesJson = new JsonObject(MapsKt.emptyMap());
                     mod = modId;
                     client = sourceClient;
                  }

                  String propertiesText = propertiesJson.toString();
                  serverModData = new ServerModData(client, mod, propertiesText);
               }

               if (serverModData != null) {
                  modEntries.add(serverModData);
               }
            }

            return modEntries;
         }
      } else {
         return CollectionsKt.emptyList();
      }
   }

   @Nullable
   public static final byte[] readPayload(@NotNull S3FPacketCustomPayload packet) {
      PacketBuffer packetBuffer = packet.getBufferData();
      if (packetBuffer != null) {
         ByteBuf duplicateBuffer = packetBuffer.duplicate();
         if (duplicateBuffer != null) {
            ByteBuf byteBuf = duplicateBuffer;
            byteBuf.resetReaderIndex();
            if (!byteBuf.isReadable()) {
               return null;
            }

            byte[] bytes = new byte[byteBuf.readableBytes()];
            byteBuf.readBytes(bytes);
            return bytes;
         }
      }

      return null;
   }

   private static final Boolean asBoolean(Object element) {
      JsonPrimitive jsonPrimitive = element instanceof JsonPrimitive ? (JsonPrimitive)element : null;

      return jsonPrimitive == null ? null : JsonElementKt.getBooleanOrNull(jsonPrimitive);
   }

   @NotNull
   public static final String formatFeatureName(@NotNull String raw) {
      CharSequence spaced = KotlinDefaults.replace(KotlinDefaults.replace(raw, '_', ' ', false, 4, null), '-', ' ', false, 4, null);
      Regex rege = new Regex("([a-z0-9])([A-Z])");
      String camelCaseReplacement = "$1 $2";
      CharSequence separated = StringsKt.trim(rege.replace(spaced, camelCaseReplacement)).toString();
      char[] spaceChars = new char[]{' '};
      Iterable iterable = KotlinDefaults.split(separated, spaceChars, false, 0, 6, null);
      separated = null;
      ArrayList words = new ArrayList();

      for (Object part : iterable) {
         String word = (String)part;
         if (word.length() > 0) {
            words.add(part);
         }
      }

      return KotlinDefaults.joinToString(words, " ", null, null, 0, null, word -> {
         boolean isNotEmpty = ((String)word).length() > 0;

         String capitalized;
         if (isNotEmpty) {
            StringBuilder builder = new StringBuilder();
            char firstChar = ((String)word).charAt(0);
            StringBuilder stringBuilder = builder;
            String firstLetter = String.valueOf(firstChar);
            Intrinsics.checkNotNull(firstLetter, "null cannot be cast to non-null type java.lang.String");
            builder = stringBuilder.append(firstLetter.toUpperCase(Locale.ROOT));
            byte restStart = 1;
            capitalized = builder.append(((String)word).substring(restStart)).toString();
         } else {
            capitalized = (String)word;
         }

         return capitalized;
      }, 30, null);
   }
}
