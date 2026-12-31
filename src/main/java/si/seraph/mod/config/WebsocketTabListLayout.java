package si.seraph.mod.config;

import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.CompositeEncoder;
import kotlinx.serialization.internal.PluginExceptionsKt;
import kotlinx.serialization.internal.SerializationConstructorMarker;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Serializable
public final class WebsocketTabListLayout {
   @NotNull
   public static final WebsocketTabListLayoutCompanion Companion = new WebsocketTabListLayoutCompanion(null);
   private final int maxRowsPerColumn;
   private final int maxColumns;
   private final int columnGap;
   private final int rowGap;
   private final int padding;

   public WebsocketTabListLayout(int maxRowsPerColumn, int maxColumns, int columnGap, int rowGap, int padding) {
      this.maxRowsPerColumn = maxRowsPerColumn;
      this.maxColumns = maxColumns;
      this.columnGap = columnGap;
      this.rowGap = rowGap;
      this.padding = padding;
   }

   public WebsocketTabListLayout(int maxRowsPerColumn, int maxColumns, int columnGap, int rowGap, int padding, int mask, DefaultConstructorMarker defaultConstructorMarker) {
      this(((mask & 1) != 0) ? 0 : maxRowsPerColumn, ((mask & 2) != 0) ? 0 : maxColumns, ((mask & 4) != 0) ? 5 : columnGap, ((mask & 8) != 0) ? 1 : rowGap, ((mask & 16) != 0) ? 5 : padding);
   }

   public final int getMaxRowsPerColumn() {
      return this.maxRowsPerColumn;
   }

   public final int getMaxColumns() {
      return this.maxColumns;
   }

   public final int getColumnGap() {
      return this.columnGap;
   }

   public final int getRowGap() {
      return this.rowGap;
   }

   public final int getPadding() {
      return this.padding;
   }

   public final int component1() {
      return this.maxRowsPerColumn;
   }

   public final int component2() {
      return this.maxColumns;
   }

   public final int component3() {
      return this.columnGap;
   }

   public final int component4() {
      return this.rowGap;
   }

   public final int component5() {
      return this.padding;
   }

   @NotNull
   public final WebsocketTabListLayout copy(int maxRowsPerColumn, int maxColumns, int columnGap, int rowGap, int padding) {
      return new WebsocketTabListLayout(maxRowsPerColumn, maxColumns, columnGap, rowGap, padding);
   }

   @NotNull
   @Override
   public String toString() {
      return "WebsocketTabListLayout(maxRowsPerColumn="
         + this.maxRowsPerColumn
         + ", maxColumns="
         + this.maxColumns
         + ", columnGap="
         + this.columnGap
         + ", rowGap="
         + this.rowGap
         + ", padding="
         + this.padding
         + ')';
   }

   @Override
   public int hashCode() {
      int hash = Integer.hashCode(this.maxRowsPerColumn);
      hash = hash * 31 + Integer.hashCode(this.maxColumns);
      hash = hash * 31 + Integer.hashCode(this.columnGap);
      hash = hash * 31 + Integer.hashCode(this.rowGap);
      return hash * 31 + Integer.hashCode(this.padding);
   }

   @Override
   public boolean equals(@Nullable Object other) {
      if (this == other) {
         return true;
      } else if (!(other instanceof WebsocketTabListLayout)) {
         return false;
      } else {
         WebsocketTabListLayout websocketTabListLayout = (WebsocketTabListLayout)other;
         if (this.maxRowsPerColumn != websocketTabListLayout.maxRowsPerColumn) {
            return false;
         } else if (this.maxColumns != websocketTabListLayout.maxColumns) {
            return false;
         } else if (this.columnGap != websocketTabListLayout.columnGap) {
            return false;
         } else {
            return this.rowGap == websocketTabListLayout.rowGap && this.padding == websocketTabListLayout.padding;
         }
      }
   }

   @JvmStatic
   public static final void writeSelf(WebsocketTabListLayout websocketTabListLayout, CompositeEncoder compositeEncoder, SerialDescriptor serialDescriptor) {
      if (compositeEncoder.shouldEncodeElementDefault(serialDescriptor, 0) || websocketTabListLayout.maxRowsPerColumn != 0) {
         compositeEncoder.encodeIntElement(serialDescriptor, 0, websocketTabListLayout.maxRowsPerColumn);
      }

      if (compositeEncoder.shouldEncodeElementDefault(serialDescriptor, 1) || websocketTabListLayout.maxColumns != 0) {
         compositeEncoder.encodeIntElement(serialDescriptor, 1, websocketTabListLayout.maxColumns);
      }

      if (compositeEncoder.shouldEncodeElementDefault(serialDescriptor, 2) || websocketTabListLayout.columnGap != 5) {
         compositeEncoder.encodeIntElement(serialDescriptor, 2, websocketTabListLayout.columnGap);
      }

      if (compositeEncoder.shouldEncodeElementDefault(serialDescriptor, 3) || websocketTabListLayout.rowGap != 1) {
         compositeEncoder.encodeIntElement(serialDescriptor, 3, websocketTabListLayout.rowGap);
      }

      if (compositeEncoder.shouldEncodeElementDefault(serialDescriptor, 4) || websocketTabListLayout.padding != 5) {
         compositeEncoder.encodeIntElement(serialDescriptor, 4, websocketTabListLayout.padding);
      }
   }

   public WebsocketTabListLayout(
      int mask, int maxRowsPerColumn, int maxColumns, int columnGap, int rowGap, int padding, SerializationConstructorMarker serializationConstructorMarker
   ) {
      super();
      if ((0 & mask) != 0) {
         PluginExceptionsKt.throwMissingFieldException(mask, 0, WebsocketTabListLayoutSerializer.INSTANCE.getDescriptor());
      }

      if ((mask & 1) == 0) {
         this.maxRowsPerColumn = 0;
      } else {
         this.maxRowsPerColumn = maxRowsPerColumn;
      }

      if ((mask & 2) == 0) {
         this.maxColumns = 0;
      } else {
         this.maxColumns = maxColumns;
      }

      if ((mask & 4) == 0) {
         this.columnGap = 5;
      } else {
         this.columnGap = columnGap;
      }

      if ((mask & 8) == 0) {
         this.rowGap = 1;
      } else {
         this.rowGap = rowGap;
      }

      if ((mask & 16) == 0) {
         this.padding = 5;
      } else {
         this.padding = padding;
      }
   }

   public WebsocketTabListLayout() {
      this(0, 0, 0, 0, 0, 31, (DefaultConstructorMarker)null);
   }
}
