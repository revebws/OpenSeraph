package si.seraph.mod.config;

import java.util.List;

import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmField;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.SerializationStrategy;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.CompositeEncoder;
import kotlinx.serialization.internal.ArrayListSerializer;
import kotlinx.serialization.internal.PluginExceptionsKt;
import kotlinx.serialization.internal.SerializationConstructorMarker;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Serializable
public final class WebsocketColorConfig {
   @NotNull
   public static final WebsocketColorConfigCompanion Companion = new WebsocketColorConfigCompanion(null);
   private final int defaultColor;
   @NotNull
   private final List<WebsocketColorRule> rules;
   @JvmField
   @NotNull
   private static final Lazy<KSerializer<Object>>[] childSerializerCache;

   public WebsocketColorConfig(int defaultColor, @NotNull List<WebsocketColorRule> rules) {
      this.defaultColor = defaultColor;
      this.rules = rules;
   }

   public WebsocketColorConfig(int defaultColor, List rules, int mask, DefaultConstructorMarker defaultConstructorMarker) {
      this(((mask & 1) != 0) ? 11184810 : defaultColor, ((mask & 2) != 0) ? CollectionsKt.emptyList() : rules);
   }

   public final int getDefaultColor() {
      return this.defaultColor;
   }

   @NotNull
   public final List<WebsocketColorRule> getRules() {
      return this.rules;
   }

   public final int component1() {
      return this.defaultColor;
   }

   @NotNull
   public final List<WebsocketColorRule> component2() {
      return this.rules;
   }

   @NotNull
   public final WebsocketColorConfig copy(int defaultColor, @NotNull List<WebsocketColorRule> rules) {
      return new WebsocketColorConfig(defaultColor, rules);
   }

   @NotNull
   @Override
   public String toString() {
      return "WebsocketColorConfig(defaultColor=" + this.defaultColor + ", rules=" + this.rules + ')';
   }

   @Override
   public int hashCode() {
      int hash = Integer.hashCode(this.defaultColor);
      return hash * 31 + this.rules.hashCode();
   }

   @Override
   public boolean equals(@Nullable Object other) {
      if (this == other) {
         return true;
      } else if (!(other instanceof WebsocketColorConfig)) {
         return false;
      } else {
         WebsocketColorConfig websocketColorConfig = (WebsocketColorConfig)other;
         return this.defaultColor == websocketColorConfig.defaultColor && Intrinsics.areEqual(this.rules, websocketColorConfig.rules);
      }
   }

   @JvmStatic
   public static final void writeSelf(WebsocketColorConfig websocketColorConfig, CompositeEncoder compositeEncoder, SerialDescriptor serialDescriptor) {
      Lazy[] serializers = childSerializerCache;
      if (compositeEncoder.shouldEncodeElementDefault(serialDescriptor, 0) || websocketColorConfig.defaultColor != 11184810) {
         compositeEncoder.encodeIntElement(serialDescriptor, 0, websocketColorConfig.defaultColor);
      }

      if ((compositeEncoder.shouldEncodeElementDefault(serialDescriptor, 1) || !Intrinsics.areEqual(websocketColorConfig.rules, CollectionsKt.emptyList()))
         )
       {
         compositeEncoder.encodeSerializableElement(
            serialDescriptor, 1, (SerializationStrategy<? super List<WebsocketColorRule>>)serializers[1].getValue(), websocketColorConfig.rules
         );
      }
   }

   public WebsocketColorConfig(int mask, int defaultColor, List rules, SerializationConstructorMarker serializationConstructorMarker) {
      super();
      if ((0 & mask) != 0) {
         PluginExceptionsKt.throwMissingFieldException(mask, 0, WebsocketColorConfigSerializer.INSTANCE.getDescriptor());
      }

      if ((mask & 1) == 0) {
         this.defaultColor = 11184810;
      } else {
         this.defaultColor = defaultColor;
      }

      if ((mask & 2) == 0) {
         this.rules = CollectionsKt.emptyList();
      } else {
         this.rules = rules;
      }
   }

   public WebsocketColorConfig() {
      this(0, null, 3, null);
   }

   public static final Lazy[] getChildSerializerCache() {
      return childSerializerCache;
   }

   static {
      Lazy[] serializers = new Lazy[]{null, LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, () -> new ArrayListSerializer<>(WebsocketColorRuleSerializer.INSTANCE))};
      childSerializerCache = serializers;
   }
}
