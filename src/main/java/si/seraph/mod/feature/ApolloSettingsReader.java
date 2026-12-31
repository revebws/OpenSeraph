package si.seraph.mod.feature;

import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.json.JsonArray;
import kotlinx.serialization.json.JsonElement;
import kotlinx.serialization.json.JsonElementKt;
import kotlinx.serialization.json.JsonNull;
import kotlinx.serialization.json.JsonObject;
import kotlinx.serialization.json.JsonPrimitive;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import si.seraph.mod.util.KotlinDefaults;
import si.seraph.mod.util.PacketPayloadUtil;
import si.seraph.mod.util.ProtoField;

public final class ApolloSettingsReader {

   @Nullable
   public static final JsonObject readSettings(@NotNull byte[] payload) {
      if (payload.length > 65536) {
         return null;
      } else {
         List parsedFields = PacketPayloadUtil.parseFields(payload);
         if (parsedFields != null) {
            List fields = parsedFields;
            List nonEmptyFields = (!fields.isEmpty()) ? fields : null;

            if (nonEmptyFields != null) {
               String typeUrl = PacketPayloadUtil.getLastString(nonEmptyFields, 1);
               if (typeUrl != null) {
                  String typeSuffix = KotlinDefaults.substringAfterLast(typeUrl, '/', null, 2, null);
                  if (typeSuffix != null) {
                     String messageType = typeSuffix;
                     byte[] rawBody = PacketPayloadUtil.getLastBytes(nonEmptyFields, 2);
                     byte[] body = rawBody != null ? rawBody : new byte[0];

                     JsonObject settings;
                     if (Intrinsics.areEqual(messageType, "lunarclient.apollo.configurable.v1.OverrideConfigurableSettingsMessage")) {
                        parsedFields = PacketPayloadUtil.parseFields(body);
                        if (parsedFields == null) {
                           return null;
                        }

                        List overrideFields = parsedFields;
                        Iterable iterable = PacketPayloadUtil.getAllBytes(overrideFields, 1);
                        String settingsKey = "configurable_settings";
                        ArrayList decodedSettings = new ArrayList();

                        for (Object entry : iterable) {
                           byte[] entryBytes = (byte[])entry;
                           JsonObject decodedSetting = decodeSetting$default(entryBytes, 0, 2, null);
                           if (decodedSetting != null) {
                              JsonObject jsonObject = decodedSetting;
                              decodedSettings.add(jsonObject);
                           }
                        }

                        List settingsList = decodedSettings;
                        Map wrapper = MapsKt.mapOf(TuplesKt.to(settingsKey, new JsonArray(settingsList)));
                        settings = new JsonObject(wrapper);
                     } else if (Intrinsics.areEqual(messageType, "lunarclient.apollo.configurable.v1.ConfigurableSettings")) {
                        settings = decodeSetting$default(body, 0, 2, null);
                     } else {
                        settings = null;
                     }

                     return settings;
                  }
               }

               return null;
            }
         }

         return null;
      }
   }

   private static final JsonObject decodeSetting(byte[] payload, int depth) {
      List parsedFields = PacketPayloadUtil.parseFields(payload);
      if (parsedFields != null) {
         List fields = parsedFields;
         LinkedHashMap members = new LinkedHashMap();
         String lunarModName = PacketPayloadUtil.getLastString(fields, 1);
         if (lunarModName != null) {
            String lunarMod = lunarModName;
            members.put("lunar_client_mod", JsonElementKt.JsonPrimitive(lunarMod));
         }

         String moduleName = PacketPayloadUtil.getLastString(fields, 2);
         if (moduleName != null) {
            String apolloModule = moduleName;
            members.put("apollo_module", JsonElementKt.JsonPrimitive(apolloModule));
         }

         Map targetMap = members;
         String enableKey = "enable";
         Long enableValue = PacketPayloadUtil.getLastVarint(fields, 3);
         long enableNumber;
         if (enableValue == null) {
            enableNumber = 0L;
         } else {
            enableNumber = enableValue;
         }

         boolean enabled = enableNumber != 0L;

         JsonPrimitive jsonPrimitive = JsonElementKt.JsonPrimitive(enabled);
         targetMap.put(enableKey, jsonPrimitive);
         members.put("properties", decodeProperties(PacketPayloadUtil.getAllBytes(fields, 4), depth));
         return new JsonObject(members);
      } else {
         return null;
      }
   }

   static JsonObject decodeSetting$default(byte[] self, int depth, int mask, Object unused) {
      if ((mask & 2) != 0) {
         depth = 0;
      }

      return decodeSetting(self, depth);
   }

   private static final JsonObject decodeProperties(List<byte[]> propertyEntries, int depth) {
      Object decoded = null;
      LinkedHashMap properties = new LinkedHashMap();

      for (byte[] payload : propertyEntries) {
         decoded = PacketPayloadUtil.parseFields(payload);
         if (decoded != null) {
            List entryFields = (List)decoded;
            decoded = PacketPayloadUtil.getLastString(entryFields, 1);
            if (decoded != null) {
               Map targetMap;
               String propertyName;
               JsonElement jsonElement;
               label26: {
                  propertyName = (String)decoded;
                  targetMap = properties;
                  decoded = PacketPayloadUtil.getLastBytes(entryFields, 2);
                  if (decoded != null) {
                     byte[] valueBytes = (byte[])decoded;
                     decoded = decodeValue(valueBytes, depth);
                     if (decoded != null) {
                        jsonElement = (JsonElement)decoded;
                        break label26;
                     }
                  }

                  jsonElement = JsonNull.INSTANCE;
               }

               targetMap.put(propertyName, jsonElement);
            }
         }
      }

      return new JsonObject(properties);
   }

   private static final JsonElement decodeValue(byte[] payload, int depth) {
      if (depth >= 32) {
         return JsonNull.INSTANCE;
      } else {
         List fields = PacketPayloadUtil.parseFields(payload);
         if (fields != null) {
            ProtoField protoField = (ProtoField)CollectionsKt.lastOrNull(fields);
            if (protoField != null) {
               ProtoField lastField = protoField;
               JsonElement jsonElement;
               switch (lastField.getFieldNumber()) {
                  case 2: {
                     Double decoded = Double.longBitsToDouble(lastField.getVarint());
                     double number = decoded.doubleValue();
                     Double finiteValue = (Math.abs(number) <= Double.MAX_VALUE) ? decoded : null;

                     JsonPrimitive jsonPrimitive;
                     label60: {
                        if (finiteValue != null) {
                           Number finiteNumber = finiteValue;
                           JsonPrimitive numberPrimitive = JsonElementKt.JsonPrimitive(finiteNumber);
                           if (numberPrimitive != null) {
                              jsonPrimitive = numberPrimitive;
                              break label60;
                           }
                        }

                        jsonPrimitive = JsonNull.INSTANCE;
                     }

                     jsonElement = jsonPrimitive;
                     break;
                  }
                  case 3:
                     byte[] stringBytes = lastField.getBs();
                     String text;
                     if (stringBytes == null) {
                        text = "";
                     } else {
                        byte[] utf8Bytes = stringBytes;
                        Charset charset = StandardCharsets.UTF_8;
                        text = new String(utf8Bytes, charset);
                     }

                     jsonElement = JsonElementKt.JsonPrimitive(text);
                     break;
                  case 4:
                     boolean booleanValue = lastField.getVarint() != 0L;

                     jsonElement = JsonElementKt.JsonPrimitive(booleanValue);
                     break;
                  case 5:
                     jsonElement = decodeProperties(readListEntries(lastField.getBs()), depth + 1);
                     break;
                  case 6:
                     Iterable iterable = readListEntries(lastField.getBs());
                     ArrayList elements = new ArrayList(CollectionsKt.collectionSizeOrDefault(iterable, 10));

                     for (Object item : iterable) {
                        byte[] itemBytes = (byte[])item;
                        elements.add(decodeValue(itemBytes, depth + 1));
                     }

                     List elementList = elements;
                     jsonElement = new JsonArray(elementList);
                     break;
                  default:
                     jsonElement = JsonNull.INSTANCE;
               }

               return jsonElement;
            }
         }

         return JsonNull.INSTANCE;
      }
   }

   private static final List<byte[]> readListEntries(byte[] payload) {
      if (payload != null) {
         List fields = PacketPayloadUtil.parseFields(payload);
         if (fields != null) {
            fields = PacketPayloadUtil.getAllBytes(fields, 1);
            if (fields != null) {
               return fields;
            }
         }
      }

      return CollectionsKt.emptyList();
   }
}
