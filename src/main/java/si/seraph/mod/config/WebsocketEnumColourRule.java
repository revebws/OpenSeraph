package si.seraph.mod.config;

import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.JvmField;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.SerializationStrategy;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.CompositeEncoder;
import kotlinx.serialization.internal.PluginExceptionsKt;
import kotlinx.serialization.internal.SerializationConstructorMarker;
import net.minecraft.util.EnumChatFormatting;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Serializable
public final class WebsocketEnumColourRule {
   @NotNull
   public static final WebsocketEnumColourRuleCompanion Companion = new WebsocketEnumColourRuleCompanion(null);
   @NotNull
   private final String id;
   @NotNull
   private final ThresholdOperator op;
   private final int condition;
   @NotNull
   private final String color;
   private final boolean enabled;
   @JvmField
   @NotNull
   private static final Lazy<KSerializer<Object>>[] childSerializerCache;

   public WebsocketEnumColourRule(@NotNull String id, @NotNull ThresholdOperator op, int condition, @NotNull String color, boolean enabled) {
      this.id = id;
      this.op = op;
      this.condition = condition;
      this.color = color;
      this.enabled = enabled;
   }

   public WebsocketEnumColourRule(
      String id, ThresholdOperator thresholdOperator, int condition, String color, boolean enabled, int mask, DefaultConstructorMarker defaultConstructorMarker
   ) {
      this(
         ((mask & 1) != 0) ? "" : id,
         ((mask & 2) != 0) ? ThresholdOperator.GTE : thresholdOperator,
         ((mask & 4) != 0) ? 0 : condition,
         ((mask & 8) != 0) ? EnumChatFormatting.WHITE.getFriendlyName() : color,
         ((mask & 16) != 0 || enabled)
      );
   }

   @NotNull
   public final String getId() {
      return this.id;
   }

   @NotNull
   public final ThresholdOperator getOp() {
      return this.op;
   }

   public final int getCondition() {
      return this.condition;
   }

   @NotNull
   public final String getColor() {
      return this.color;
   }

   public final boolean isEnabled() {
      return this.enabled;
   }

   @NotNull
   public final String component1() {
      return this.id;
   }

   @NotNull
   public final ThresholdOperator component2() {
      return this.op;
   }

   public final int component3() {
      return this.condition;
   }

   @NotNull
   public final String component4() {
      return this.color;
   }

   public final boolean component5() {
      return this.enabled;
   }

   @NotNull
   public final WebsocketEnumColourRule copy(@NotNull String id, @NotNull ThresholdOperator op, int condition, @NotNull String color, boolean enabled) {
      return new WebsocketEnumColourRule(id, op, condition, color, enabled);
   }

   @NotNull
   @Override
   public String toString() {
      return "WebsocketEnumColourRule(id="
         + this.id
         + ", op="
         + this.op
         + ", condition="
         + this.condition
         + ", color="
         + this.color
         + ", enabled="
         + this.enabled
         + ')';
   }

   @Override
   public int hashCode() {
      int hash = this.id.hashCode();
      hash = hash * 31 + this.op.hashCode();
      hash = hash * 31 + Integer.hashCode(this.condition);
      hash = hash * 31 + this.color.hashCode();
      return hash * 31 + Boolean.hashCode(this.enabled);
   }

   @Override
   public boolean equals(@Nullable Object other) {
      if (this == other) {
         return true;
      } else if (!(other instanceof WebsocketEnumColourRule)) {
         return false;
      } else {
         WebsocketEnumColourRule websocketEnumColourRule = (WebsocketEnumColourRule)other;
         if (!Intrinsics.areEqual(this.id, websocketEnumColourRule.id)) {
            return false;
         } else if (this.op != websocketEnumColourRule.op) {
            return false;
         } else if (this.condition != websocketEnumColourRule.condition) {
            return false;
         } else {
            return Intrinsics.areEqual(this.color, websocketEnumColourRule.color) && this.enabled == websocketEnumColourRule.enabled;
         }
      }
   }

   @JvmStatic
   public static final void writeSelf(WebsocketEnumColourRule websocketEnumColourRule, CompositeEncoder compositeEncoder, SerialDescriptor serialDescriptor) {
      Lazy[] serializers = childSerializerCache;
      if (compositeEncoder.shouldEncodeElementDefault(serialDescriptor, 0) || !Intrinsics.areEqual(websocketEnumColourRule.id, "")) {
         compositeEncoder.encodeStringElement(serialDescriptor, 0, websocketEnumColourRule.id);
      }

      if (compositeEncoder.shouldEncodeElementDefault(serialDescriptor, 1) || websocketEnumColourRule.op != ThresholdOperator.GTE) {
         compositeEncoder.encodeSerializableElement(
            serialDescriptor, 1, (SerializationStrategy<? super ThresholdOperator>)serializers[1].getValue(), websocketEnumColourRule.op
         );
      }

      if (compositeEncoder.shouldEncodeElementDefault(serialDescriptor, 2) || websocketEnumColourRule.condition != 0) {
         compositeEncoder.encodeIntElement(serialDescriptor, 2, websocketEnumColourRule.condition);
      }

      if (compositeEncoder.shouldEncodeElementDefault(serialDescriptor, 3) || !Intrinsics.areEqual(websocketEnumColourRule.color, EnumChatFormatting.WHITE.getFriendlyName())) {
         compositeEncoder.encodeStringElement(serialDescriptor, 3, websocketEnumColourRule.color);
      }

      if (compositeEncoder.shouldEncodeElementDefault(serialDescriptor, 4) || !websocketEnumColourRule.enabled) {
         compositeEncoder.encodeBooleanElement(serialDescriptor, 4, websocketEnumColourRule.enabled);
      }
   }

   public WebsocketEnumColourRule(
      int mask, String id, ThresholdOperator op, int condition, String color, boolean enabled, SerializationConstructorMarker serializationConstructorMarker
   ) {
      super();
      if ((0 & mask) != 0) {
         PluginExceptionsKt.throwMissingFieldException(mask, 0, WebsocketEnumColourRuleSerializer.INSTANCE.getDescriptor());
      }

      if ((mask & 1) == 0) {
         this.id = "";
      } else {
         this.id = id;
      }

      if ((mask & 2) == 0) {
         this.op = ThresholdOperator.GTE;
      } else {
         this.op = op;
      }

      if ((mask & 4) == 0) {
         this.condition = 0;
      } else {
         this.condition = condition;
      }

      if ((mask & 8) == 0) {
         this.color = EnumChatFormatting.WHITE.getFriendlyName();
      } else {
         this.color = color;
      }

      if ((mask & 16) == 0) {
         this.enabled = true;
      } else {
         this.enabled = enabled;
      }
   }

   public WebsocketEnumColourRule() {
      this(null, null, 0, null, false, 31, null);
   }

   public static final Lazy[] getChildSerializerCache() {
      return childSerializerCache;
   }

   static {
      Lazy[] serializers = new Lazy[]{null, LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, () -> ThresholdOperator.Companion.serializer()), null, null, null};
      childSerializerCache = serializers;
   }
}
