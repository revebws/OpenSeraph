package si.seraph.mod.overlay;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import si.seraph.mod.util.ChatUtil;

public final class Tag {
   @Nullable
   private final Integer texture;
   @Nullable
   private final String label;
   private final int color;

   public Tag(@Nullable Integer texture, @Nullable String label, int color) {
      this.texture = texture;
      this.label = label;
      this.color = color;
   }

   public Tag(Integer texture, String label, int color, int mask, DefaultConstructorMarker defaultConstructorMarker) {
      this(texture, label, ((mask & 4) != 0) ? -1 : color);
   }

   @Nullable
   public final Integer getTexture() {
      return this.texture;
   }

   @Nullable
   public final String getLabel() {
      return this.label;
   }

   public final int getColor() {
      return this.color;
   }

   public final int calculateWidth() {
      int width = 0;
      if (this.texture != null) {
         width += 8;
      }

      if (this.label != null) {
         width += ChatUtil.getMinecraft().fontRendererObj.getStringWidth(this.label);
      }

      if (this.texture != null && this.label != null) {
         width++;
      }

      return width;
   }

   @Nullable
   public final Integer component1() {
      return this.texture;
   }

   @Nullable
   public final String component2() {
      return this.label;
   }

   public final int component3() {
      return this.color;
   }

   @NotNull
   public final Tag copy(@Nullable Integer texture, @Nullable String label, int color) {
      return new Tag(texture, label, color);
   }

   public static Tag copyDefault(Tag tag, Integer texture, String label, int color, int mask, Object unused) {
      if ((mask & 1) != 0) {
         texture = tag.texture;
      }

      if ((mask & 2) != 0) {
         label = tag.label;
      }

      if ((mask & 4) != 0) {
         color = tag.color;
      }

      return tag.copy(texture, label, color);
   }

   @NotNull
   @Override
   public String toString() {
      return "Tag(texture=" + this.texture + ", label=" + this.label + ", color=" + this.color + ')';
   }

   @Override
   public int hashCode() {
      int hash = this.texture == null ? 0 : this.texture.hashCode();
      hash = hash * 31 + (this.label == null ? 0 : this.label.hashCode());
      return hash * 31 + Integer.hashCode(this.color);
   }

   @Override
   public boolean equals(@Nullable Object other) {
      if (this == other) {
         return true;
      } else if (!(other instanceof Tag)) {
         return false;
      } else {
         Tag tag = (Tag)other;
         if (!Intrinsics.areEqual(this.texture, tag.texture)) {
            return false;
         } else {
            return Intrinsics.areEqual(this.label, tag.label) && this.color == tag.color;
         }
      }
   }
}
