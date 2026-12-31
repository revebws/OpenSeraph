package si.seraph.mod.api;

import java.util.Collection;
import java.util.Map.Entry;
import java.util.Map;
import java.util.Set;
import java.util.function.BiFunction;
import java.util.function.Function;

import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.CompositeEncoder;
import kotlinx.serialization.internal.PluginExceptionsKt;
import kotlinx.serialization.internal.SerializationConstructorMarker;
import kotlinx.serialization.json.JsonElement;
import kotlinx.serialization.json.JsonObject;
import kotlinx.serialization.json.JsonObjectSerializer;
import kotlinx.serialization.json.JsonPrimitive;
import net.minecraft.util.EnumChatFormatting;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import si.seraph.mod.util.JsonBacked;
import si.seraph.mod.util.JsonElementUtil;
import si.seraph.mod.util.LazyJsonObject;

@Serializable
public final class GuildResponse implements JsonBacked {
   @NotNull
   public static final GuildResponseCompanion Companion = new GuildResponseCompanion(null);
   static final KProperty<Object>[] kPropertys;
   private final LazyJsonObject lazyJsonObject;
   @NotNull
   private final JsonObject guild;
   @Nullable
   private final String error;
   @NotNull
   private final ReadOnlyProperty readOnlyProperty;
   @NotNull
   private final ReadOnlyProperty readOnlyProperty2;
   @NotNull
   private final ReadOnlyProperty descriptionDelegate;
   @NotNull
   private final ReadOnlyProperty tagDelegate;
   @NotNull
   private final EnumChatFormatting enumChatFormatting;
   @NotNull
   private final ReadOnlyProperty expDelegate;
   @NotNull
   private final ReadOnlyProperty coinsDelegate;
   @NotNull
   private final ReadOnlyProperty coinsEverDelegate;
   @NotNull
   private final ReadOnlyProperty createdTimestampDelegate;

   public GuildResponse(@NotNull JsonObject guild) {
      String errorMessage;
      label14: {
         Object ignored = null;
         this.lazyJsonObject = new LazyJsonObject(guild);
         this.guild = guild;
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
      this.readOnlyProperty = this.stringProperty("guild._id", "");
      this.readOnlyProperty2 = this.stringProperty("guild.name", "Unknown Guild Name");
      this.descriptionDelegate = this.stringProperty("guild.description", "");
      this.tagDelegate = this.stringProperty("guild.tag", "");
      this.enumChatFormatting = EnumChatFormatting.GRAY;
      this.expDelegate = this.longProperty("guild.exp", 0L);
      this.coinsDelegate = this.longProperty("guild.coins", 0L);
      this.coinsEverDelegate = this.longProperty("guild.coinsEver", 0L);
      this.createdTimestampDelegate = this.longProperty("guild.created", 0L);
   }

   @Nullable
   public final String getError() {
      return this.error;
   }

   @NotNull
   public final String getId() {
      return (String)this.readOnlyProperty.getValue(this, kPropertys[0]);
   }

   @NotNull
   public final String getName() {
      return (String)this.readOnlyProperty2.getValue(this, kPropertys[1]);
   }

   @NotNull
   public final String getDescription() {
      return (String)this.descriptionDelegate.getValue(this, kPropertys[2]);
   }

   @NotNull
   public final String getTag() {
      return (String)this.tagDelegate.getValue(this, kPropertys[3]);
   }

   @NotNull
   public final EnumChatFormatting getEnumChatFormatting() {
      return this.enumChatFormatting;
   }

   public final long getExp() {
      return ((Number)this.expDelegate.getValue(this, kPropertys[4])).longValue();
   }

   public final long getCoins() {
      return ((Number)this.coinsDelegate.getValue(this, kPropertys[5])).longValue();
   }

   public final long getCoinsEver() {
      return ((Number)this.coinsEverDelegate.getValue(this, kPropertys[6])).longValue();
   }

   public final long getCreatedTimestamp() {
      return ((Number)this.createdTimestampDelegate.getValue(this, kPropertys[7])).longValue();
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

   @JvmStatic
   public static final void writeSelf(GuildResponse guildResponse, CompositeEncoder compositeEncoder, SerialDescriptor serialDescriptor) {
      compositeEncoder.encodeSerializableElement(serialDescriptor, 0, JsonObjectSerializer.INSTANCE, guildResponse.guild);
   }

   public GuildResponse(int mask, JsonObject guild, SerializationConstructorMarker serializationConstructorMarker) {
      if (1 != (1 & mask)) {
         PluginExceptionsKt.throwMissingFieldException(mask, 1, GuildResponseSerializer.INSTANCE.getDescriptor());
      }

      String errorMessage;
      label17: {
         this.guild = guild;
         JsonElement errorElement = this.findElement("error");
         if (errorElement != null) {
            errorMessage = JsonElementUtil.stringOrNull(errorElement);
            if (errorMessage != null) {
               break label17;
            }
         }

         JsonElement jsonElement = this.findElement("cause");
         errorMessage = jsonElement != null ? JsonElementUtil.stringOrNull(jsonElement) : null;
      }

      this.error = errorMessage;
      this.readOnlyProperty = this.stringProperty("guild._id", "");
      this.readOnlyProperty2 = this.stringProperty("guild.name", "Unknown Guild Name");
      this.descriptionDelegate = this.stringProperty("guild.description", "");
      this.tagDelegate = this.stringProperty("guild.tag", "");
      this.enumChatFormatting = EnumChatFormatting.GRAY;
      this.expDelegate = this.longProperty("guild.exp", 0L);
      this.coinsDelegate = this.longProperty("guild.coins", 0L);
      this.coinsEverDelegate = this.longProperty("guild.coinsEver", 0L);
      this.createdTimestampDelegate = this.longProperty("guild.created", 0L);
      this.lazyJsonObject = new LazyJsonObject(this.guild);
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
         Reflection.property1(new PropertyReference1Impl(GuildResponse.class, "id", "getId()Ljava/lang/String;", 0)),
         Reflection.property1(new PropertyReference1Impl(GuildResponse.class, "name", "getName()Ljava/lang/String;", 0)),
         Reflection.property1(new PropertyReference1Impl(GuildResponse.class, "description", "getDescription()Ljava/lang/String;", 0)),
         Reflection.property1(new PropertyReference1Impl(GuildResponse.class, "tag", "getTag()Ljava/lang/String;", 0)),
         Reflection.property1(new PropertyReference1Impl(GuildResponse.class, "exp", "getExp()J", 0)),
         Reflection.property1(new PropertyReference1Impl(GuildResponse.class, "coins", "getCoins()J", 0)),
         Reflection.property1(new PropertyReference1Impl(GuildResponse.class, "coinsEver", "getCoinsEver()J", 0)),
         Reflection.property1(new PropertyReference1Impl(GuildResponse.class, "createdTimestamp", "getCreatedTimestamp()J", 0))
      };
      kPropertys = properties;
   }
}
