package si.seraph.mod.config;

import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.CompositeEncoder;
import kotlinx.serialization.internal.PluginExceptionsKt;
import kotlinx.serialization.internal.SerializationConstructorMarker;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Serializable
public final class WebsocketHighlightRule {
   @NotNull
   public static final WebsocketHighlightRuleCompanion Companion = new WebsocketHighlightRuleCompanion(null);
   @NotNull
   private final String id;
   @NotNull
   private final String condition;
   private final int color;
   private final boolean enabled;

   public WebsocketHighlightRule(@NotNull String id, @NotNull String condition, int color, boolean enabled) {
      this.id = id;
      this.condition = condition;
      this.color = color;
      this.enabled = enabled;
   }

   public WebsocketHighlightRule(String id, String condition, int color, boolean enabled, int mask, DefaultConstructorMarker defaultConstructorMarker) {
      this(((mask & 1) != 0) ? "" : id, ((mask & 2) != 0) ? "" : condition, ((mask & 4) != 0) ? -1 : color, (mask & 8) != 0 || enabled);
   }

   @NotNull
   public final String getId() {
      return this.id;
   }

   @NotNull
   public final String getCondition() {
      return this.condition;
   }

   public final int getColor() {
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
   public final String component2() {
      return this.condition;
   }

   public final int component3() {
      return this.color;
   }

   public final boolean component4() {
      return this.enabled;
   }

   @NotNull
   public final WebsocketHighlightRule copy(@NotNull String id, @NotNull String condition, int color, boolean enabled) {
      return new WebsocketHighlightRule(id, condition, color, enabled);
   }

   @NotNull
   @Override
   public String toString() {
      return "WebsocketHighlightRule(id=" + this.id + ", condition=" + this.condition + ", color=" + this.color + ", enabled=" + this.enabled + ')';
   }

   @Override
   public int hashCode() {
      int hash = this.id.hashCode();
      hash = hash * 31 + this.condition.hashCode();
      hash = hash * 31 + Integer.hashCode(this.color);
      return hash * 31 + Boolean.hashCode(this.enabled);
   }

   @Override
   public boolean equals(@Nullable Object other) {
      if (this == other) {
         return true;
      } else if (!(other instanceof WebsocketHighlightRule)) {
         return false;
      } else {
         WebsocketHighlightRule websocketHighlightRule = (WebsocketHighlightRule)other;
         if (!Intrinsics.areEqual(this.id, websocketHighlightRule.id)) {
            return false;
         } else if (!Intrinsics.areEqual(this.condition, websocketHighlightRule.condition)) {
            return false;
         } else {
            return this.color == websocketHighlightRule.color && this.enabled == websocketHighlightRule.enabled;
         }
      }
   }

   @JvmStatic
   public static final void writeSelf(WebsocketHighlightRule websocketHighlightRule, CompositeEncoder compositeEncoder, SerialDescriptor serialDescriptor) {
      if (compositeEncoder.shouldEncodeElementDefault(serialDescriptor, 0) || !Intrinsics.areEqual(websocketHighlightRule.id, "")) {
         compositeEncoder.encodeStringElement(serialDescriptor, 0, websocketHighlightRule.id);
      }

      if (compositeEncoder.shouldEncodeElementDefault(serialDescriptor, 1) || !Intrinsics.areEqual(websocketHighlightRule.condition, "")) {
         compositeEncoder.encodeStringElement(serialDescriptor, 1, websocketHighlightRule.condition);
      }

      if (compositeEncoder.shouldEncodeElementDefault(serialDescriptor, 2) || websocketHighlightRule.color != -1) {
         compositeEncoder.encodeIntElement(serialDescriptor, 2, websocketHighlightRule.color);
      }

      if (compositeEncoder.shouldEncodeElementDefault(serialDescriptor, 3) || !websocketHighlightRule.enabled) {
         compositeEncoder.encodeBooleanElement(serialDescriptor, 3, websocketHighlightRule.enabled);
      }
   }

   public WebsocketHighlightRule(int mask, String id, String condition, int color, boolean enabled, SerializationConstructorMarker serializationConstructorMarker) {
      super();
      if ((0 & mask) != 0) {
         PluginExceptionsKt.throwMissingFieldException(mask, 0, WebsocketHighlightRuleSerializer.INSTANCE.getDescriptor());
      }

      if ((mask & 1) == 0) {
         this.id = "";
      } else {
         this.id = id;
      }

      if ((mask & 2) == 0) {
         this.condition = "";
      } else {
         this.condition = condition;
      }

      if ((mask & 4) == 0) {
         this.color = -1;
      } else {
         this.color = color;
      }

      if ((mask & 8) == 0) {
         this.enabled = true;
      } else {
         this.enabled = enabled;
      }
   }

   public WebsocketHighlightRule() {
      this(null, null, 0, false, 15, null);
   }
}
