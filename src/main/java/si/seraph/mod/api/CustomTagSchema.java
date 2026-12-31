package si.seraph.mod.api;

import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.CompositeEncoder;
import kotlinx.serialization.internal.BooleanSerializer;
import kotlinx.serialization.internal.PluginExceptionsKt;
import kotlinx.serialization.internal.SerializationConstructorMarker;
import kotlinx.serialization.internal.StringSerializer;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Serializable
public final class CustomTagSchema {
   @NotNull
   public static final CustomTagSchemaCompanion Companion = new CustomTagSchemaCompanion(null);
   @Nullable
   private final String icon;
   @Nullable
   private final String text;
   @Nullable
   private final String tooltip;
   private final int color;
   @Nullable
   private final Boolean alert;

   public CustomTagSchema(@Nullable String icon, @Nullable String text, @Nullable String tooltip, int color, @Nullable Boolean alert) {
      this.icon = icon;
      this.text = text;
      this.tooltip = tooltip;
      this.color = color;
      this.alert = alert;
   }

   public CustomTagSchema(String icon, String text, String tooltip, int color, Boolean alert, int mask, DefaultConstructorMarker defaultConstructorMarker) {
      this(
         ((mask & 1) != 0) ? null : icon,
         ((mask & 2) != 0) ? null : text,
         ((mask & 4) != 0) ? null : tooltip,
         ((mask & 8) != 0) ? -1 : color,
         ((mask & 16) != 0) ? null : alert
      );
   }

   @Nullable
   public final String getIcon() {
      return this.icon;
   }

   @Nullable
   public final String getText() {
      return this.text;
   }

   @Nullable
   public final String getTooltip() {
      return this.tooltip;
   }

   public final int getColor() {
      return this.color;
   }

   @Nullable
   public final Boolean getAlert() {
      return this.alert;
   }

   @Nullable
   public final String component1() {
      return this.icon;
   }

   @Nullable
   public final String component2() {
      return this.text;
   }

   @Nullable
   public final String component3() {
      return this.tooltip;
   }

   public final int component4() {
      return this.color;
   }

   @Nullable
   public final Boolean component5() {
      return this.alert;
   }

   @NotNull
   public final CustomTagSchema copy(@Nullable String icon, @Nullable String text, @Nullable String tooltip, int color, @Nullable Boolean alert) {
      return new CustomTagSchema(icon, text, tooltip, color, alert);
   }

   @NotNull
   @Override
   public String toString() {
      return "CustomTagSchema(icon="
         + this.icon
         + ", text="
         + this.text
         + ", tooltip="
         + this.tooltip
         + ", color="
         + this.color
         + ", alert="
         + this.alert
         + ')';
   }

   @Override
   public int hashCode() {
      int hash = this.icon == null ? 0 : this.icon.hashCode();
      hash = hash * 31 + (this.text == null ? 0 : this.text.hashCode());
      hash = hash * 31 + (this.tooltip == null ? 0 : this.tooltip.hashCode());
      hash = hash * 31 + Integer.hashCode(this.color);
      return hash * 31 + (this.alert == null ? 0 : this.alert.hashCode());
   }

   @Override
   public boolean equals(@Nullable Object other) {
      if (this == other) {
         return true;
      } else if (!(other instanceof CustomTagSchema)) {
         return false;
      } else {
         CustomTagSchema customTagSchema = (CustomTagSchema)other;
         if (!Intrinsics.areEqual(this.icon, customTagSchema.icon)) {
            return false;
         } else if (!Intrinsics.areEqual(this.text, customTagSchema.text)) {
            return false;
         } else if (!Intrinsics.areEqual(this.tooltip, customTagSchema.tooltip)) {
            return false;
         } else {
            return this.color == customTagSchema.color && Intrinsics.areEqual(this.alert, customTagSchema.alert);
         }
      }
   }

   @JvmStatic
   public static final void writeSelf(CustomTagSchema customTagSchema, CompositeEncoder compositeEncoder, SerialDescriptor serialDescriptor) {
      if (compositeEncoder.shouldEncodeElementDefault(serialDescriptor, 0) || customTagSchema.icon != null) {
         compositeEncoder.encodeNullableSerializableElement(serialDescriptor, 0, StringSerializer.INSTANCE, customTagSchema.icon);
      }

      if (compositeEncoder.shouldEncodeElementDefault(serialDescriptor, 1) || customTagSchema.text != null) {
         compositeEncoder.encodeNullableSerializableElement(serialDescriptor, 1, StringSerializer.INSTANCE, customTagSchema.text);
      }

      if (compositeEncoder.shouldEncodeElementDefault(serialDescriptor, 2) || customTagSchema.tooltip != null) {
         compositeEncoder.encodeNullableSerializableElement(serialDescriptor, 2, StringSerializer.INSTANCE, customTagSchema.tooltip);
      }

      if (compositeEncoder.shouldEncodeElementDefault(serialDescriptor, 3) || customTagSchema.color != -1) {
         compositeEncoder.encodeIntElement(serialDescriptor, 3, customTagSchema.color);
      }

      if (compositeEncoder.shouldEncodeElementDefault(serialDescriptor, 4) || customTagSchema.alert != null) {
         compositeEncoder.encodeNullableSerializableElement(serialDescriptor, 4, BooleanSerializer.INSTANCE, customTagSchema.alert);
      }
   }

   public CustomTagSchema(
      int mask, String icon, String text, String tooltip, int color, Boolean alert, SerializationConstructorMarker serializationConstructorMarker
   ) {
      super();
      if ((0 & mask) != 0) {
         PluginExceptionsKt.throwMissingFieldException(mask, 0, CustomTagSchemaSerializer.INSTANCE.getDescriptor());
      }

      if ((mask & 1) == 0) {
         this.icon = null;
      } else {
         this.icon = icon;
      }

      if ((mask & 2) == 0) {
         this.text = null;
      } else {
         this.text = text;
      }

      if ((mask & 4) == 0) {
         this.tooltip = null;
      } else {
         this.tooltip = tooltip;
      }

      if ((mask & 8) == 0) {
         this.color = -1;
      } else {
         this.color = color;
      }

      if ((mask & 16) == 0) {
         this.alert = null;
      } else {
         this.alert = alert;
      }
   }

   public CustomTagSchema() {
      this(null, null, null, 0, null, 31, null);
   }
}
