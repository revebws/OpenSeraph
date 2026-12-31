package si.seraph.mod.config;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map.Entry;
import java.util.Map;
import java.util.Set;

import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.IntIterator;
import kotlin.collections.MapsKt;
import kotlin.ranges.RangesKt;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.json.JsonElement;
import kotlinx.serialization.json.JsonElementKt;
import kotlinx.serialization.json.JsonObject;
import kotlinx.serialization.json.JsonTransformingSerializer;
import org.jetbrains.annotations.NotNull;

public abstract class GroupingSerializer<T> extends JsonTransformingSerializer<T> {
   @NotNull
   private final Map<String, Set<String>> groups;

   public GroupingSerializer(@NotNull KSerializer<T> serializer, @NotNull String... groupNames) {
      super(serializer);
      Map mapBuilder = MapsKt.createMapBuilder();
      Map groupsBuilder = mapBuilder;
      SerialDescriptor serialDescriptor = serializer.getDescriptor();
      Set groupNameSet = ArraysKt.toSet(groupNames);
      int i = 0;

      for (int j = serialDescriptor.getElementsCount(); i < j; i++) {
         String elementName = serialDescriptor.getElementName(i);
         if (groupNameSet.contains(elementName)) {
            SerialDescriptor elementDescriptor = serialDescriptor.getElementDescriptor(i);
            Iterable iterable = RangesKt.until(0, elementDescriptor.getElementsCount());
            ArrayList elementNames = new ArrayList(CollectionsKt.collectionSizeOrDefault(iterable, 10));
            Iterator iterator = iterable.iterator();

            while (iterator.hasNext()) {
               int elementIndex = ((IntIterator)iterator).nextInt();
               elementNames.add(elementDescriptor.getElementName(elementIndex));
            }

            List memberNameList = elementNames;
            groupsBuilder.put(elementName, CollectionsKt.toSet(memberNameList));
         }
      }

      this.groups = MapsKt.build(mapBuilder);
   }

   @NotNull
   @Override
   protected JsonElement transformDeserialize(@NotNull JsonElement element) {
      Object groupObject = null;
      JsonObject jsonObject = JsonElementKt.getJsonObject(element);
      LinkedHashMap output = new LinkedHashMap();
      Set consumedKeys = new LinkedHashSet();

      for (Entry group : this.groups.entrySet()) {
         String groupName = (String)group.getKey();
         Set memberNames = (Set)group.getValue();
         LinkedHashMap groupContent = new LinkedHashMap();
         Object existingGroup = jsonObject.get((Object)groupName);
         groupObject = existingGroup instanceof JsonObject ? (JsonObject)existingGroup : null;
         if ((existingGroup instanceof JsonObject ? (JsonObject)existingGroup : null) != null) {
            existingGroup = (Map)groupObject;

            for (Entry entry1 : (Iterable<Entry>)((Map)existingGroup).entrySet()) {
               String nestedKey = (String)entry1.getKey();
               JsonElement jsonElement = (JsonElement)entry1.getValue();
               groupContent.put(nestedKey, jsonElement);
            }
         }

         for (String memberName : (Iterable<String>)memberNames) {
            groupObject = jsonObject.get((Object)memberName);
            if (groupObject != null) {
               JsonElement jsonElement = (JsonElement)groupObject;
               groupContent.put(memberName, jsonElement);
            }
         }

         CollectionsKt.addAll(consumedKeys, memberNames);
         consumedKeys.add(groupName);
         output.put(groupName, new JsonObject(groupContent));
      }

      for (Entry entry2 : jsonObject.entrySet()) {
         String key = (String)entry2.getKey();
         JsonElement jsonElement = (JsonElement)entry2.getValue();
         if (!consumedKeys.contains(key)) {
            output.put(key, jsonElement);
         }
      }

      return new JsonObject(output);
   }

   @NotNull
   @Override
   protected JsonElement transformSerialize(@NotNull JsonElement element) {
      Object unused = null;
      JsonObject jsonObject = JsonElementKt.getJsonObject(element);
      LinkedHashMap flattened = new LinkedHashMap();

      for (Entry property : jsonObject.entrySet()) {
         String key = (String)property.getKey();
         JsonElement jsonElement = (JsonElement)property.getValue();
         if (this.groups.containsKey(key) && jsonElement instanceof JsonObject) {
            Map nested = (Map)jsonElement;

            for (Entry entry1 : (Iterable<Entry>)nested.entrySet()) {
               String nestedKey = (String)entry1.getKey();
               JsonElement nestedValue = (JsonElement)entry1.getValue();
               flattened.put(nestedKey, nestedValue);
            }
         } else {
            flattened.put(key, jsonElement);
         }
      }

      return new JsonObject(flattened);
   }
}
