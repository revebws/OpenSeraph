package si.seraph.mod.config;

import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.JvmField;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.SerializationStrategy;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.CompositeEncoder;
import kotlinx.serialization.internal.PluginExceptionsKt;
import kotlinx.serialization.internal.SerializationConstructorMarker;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Serializable
public final class WebsocketColorRule {
   @NotNull
   public static final WebsocketColorRuleCompanion Companion = new WebsocketColorRuleCompanion(null);
   @NotNull
   private final ThresholdOperator op;
   private final double number;
   private final int color;
   @JvmField
   @NotNull
   private static final Lazy<KSerializer<Object>>[] childSerializerCache;

   public WebsocketColorRule(@NotNull ThresholdOperator op, double number, int color) {
      this.op = op;
      this.number = number;
      this.color = color;
   }

   public WebsocketColorRule(ThresholdOperator thresholdOperator, double number, int color, int mask, DefaultConstructorMarker defaultConstructorMarker) {
      this(((mask & 1) != 0) ? ThresholdOperator.GTE : thresholdOperator, ((mask & 2) != 0) ? 0.0 : number, ((mask & 4) != 0) ? 16777215 : color);
   }

   @NotNull
   public final ThresholdOperator getOp() {
      return this.op;
   }

   public final double getNumber() {
      return this.number;
   }

   public final int getColor() {
      return this.color;
   }

   @NotNull
   public final ThresholdOperator component1() {
      return this.op;
   }

   public final double component2() {
      return this.number;
   }

   public final int component3() {
      return this.color;
   }

   @NotNull
   public final WebsocketColorRule copy(@NotNull ThresholdOperator op, double number, int color) {
      return new WebsocketColorRule(op, number, color);
   }

   @NotNull
   @Override
   public String toString() {
      return "WebsocketColorRule(op=" + this.op + ", number=" + this.number + ", color=" + this.color + ')';
   }

   @Override
   public int hashCode() {
      int hash = this.op.hashCode();
      hash = hash * 31 + Double.hashCode(this.number);
      return hash * 31 + Integer.hashCode(this.color);
   }

   @Override
   public boolean equals(@Nullable Object other) {
      if (this == other) {
         return true;
      } else if (!(other instanceof WebsocketColorRule)) {
         return false;
      } else {
         WebsocketColorRule websocketColorRule = (WebsocketColorRule)other;
         if (this.op != websocketColorRule.op) {
            return false;
         } else {
            return Double.compare(this.number, websocketColorRule.number) == 0 && this.color == websocketColorRule.color;
         }
      }
   }

   @JvmStatic
   public static final void writeSelf(WebsocketColorRule websocketColorRule, CompositeEncoder compositeEncoder, SerialDescriptor serialDescriptor) {
      Lazy[] serializers = childSerializerCache;
      if (compositeEncoder.shouldEncodeElementDefault(serialDescriptor, 0) || websocketColorRule.op != ThresholdOperator.GTE) {
         compositeEncoder.encodeSerializableElement(
            serialDescriptor, 0, (SerializationStrategy<? super ThresholdOperator>)serializers[0].getValue(), websocketColorRule.op
         );
      }

      if (compositeEncoder.shouldEncodeElementDefault(serialDescriptor, 1) || Double.compare(websocketColorRule.number, 0.0) != 0) {
         compositeEncoder.encodeDoubleElement(serialDescriptor, 1, websocketColorRule.number);
      }

      if (compositeEncoder.shouldEncodeElementDefault(serialDescriptor, 2) || websocketColorRule.color != 16777215) {
         compositeEncoder.encodeIntElement(serialDescriptor, 2, websocketColorRule.color);
      }
   }

   public WebsocketColorRule(int mask, ThresholdOperator op, double number, int color, SerializationConstructorMarker serializationConstructorMarker) {
      super();
      if ((0 & mask) != 0) {
         PluginExceptionsKt.throwMissingFieldException(mask, 0, WebsocketColorRuleSerializer.INSTANCE.getDescriptor());
      }

      if ((mask & 1) == 0) {
         this.op = ThresholdOperator.GTE;
      } else {
         this.op = op;
      }

      if ((mask & 2) == 0) {
         this.number = 0.0;
      } else {
         this.number = number;
      }

      if ((mask & 4) == 0) {
         this.color = 16777215;
      } else {
         this.color = color;
      }
   }

   public WebsocketColorRule() {
      this(null, 0.0, 0, 7, null);
   }

   public static final Lazy[] getChildSerializerCache() {
      return childSerializerCache;
   }

   static {
      Lazy[] serializers = new Lazy[]{LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, () -> ThresholdOperator.Companion.serializer()), null, null};
      childSerializerCache = serializers;
   }
}
