package si.seraph.mod.settings;

import java.util.List;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class TabListConfig {
   private final boolean showServerHeader;
   private final boolean showServerFooter;
   @NotNull
   private final List<String> customHeader;
   @NotNull
   private final List<String> customFooter;
   private final boolean showPlayerHeads;
   private final boolean showPingBars;
   private final int maxRowsPerColumn;
   private final int maxColumns;
   private final int columnGap;
   private final int rowGap;
   private final int padding;

   public TabListConfig(
      boolean showServerHeader,
      boolean showServerFooter,
      @NotNull List<String> customHeader,
      @NotNull List<String> customFooter,
      boolean showPlayerHeads,
      boolean showPingBars,
      int maxRowsPerColumn,
      int maxColumns,
      int columnGap,
      int rowGap,
      int padding
   ) {
      this.showServerHeader = showServerHeader;
      this.showServerFooter = showServerFooter;
      this.customHeader = customHeader;
      this.customFooter = customFooter;
      this.showPlayerHeads = showPlayerHeads;
      this.showPingBars = showPingBars;
      this.maxRowsPerColumn = maxRowsPerColumn;
      this.maxColumns = maxColumns;
      this.columnGap = columnGap;
      this.rowGap = rowGap;
      this.padding = padding;
   }

   public final boolean isShowServerHeader() {
      return this.showServerHeader;
   }

   public final boolean isShowServerFooter() {
      return this.showServerFooter;
   }

   @NotNull
   public final List<String> getCustomHeader() {
      return this.customHeader;
   }

   @NotNull
   public final List<String> getCustomFooter() {
      return this.customFooter;
   }

   public final boolean isShowPlayerHeads() {
      return this.showPlayerHeads;
   }

   public final boolean isShowPingBars() {
      return this.showPingBars;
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

   public final boolean component1() {
      return this.showServerHeader;
   }

   public final boolean component2() {
      return this.showServerFooter;
   }

   @NotNull
   public final List<String> component3() {
      return this.customHeader;
   }

   @NotNull
   public final List<String> component4() {
      return this.customFooter;
   }

   public final boolean component5() {
      return this.showPlayerHeads;
   }

   public final boolean component6() {
      return this.showPingBars;
   }

   public final int component7() {
      return this.maxRowsPerColumn;
   }

   public final int component8() {
      return this.maxColumns;
   }

   public final int component9() {
      return this.columnGap;
   }

   public final int component10() {
      return this.rowGap;
   }

   public final int component11() {
      return this.padding;
   }

   @NotNull
   public final TabListConfig copy(
      boolean showServerHeader,
      boolean showServerFooter,
      @NotNull List<String> customHeader,
      @NotNull List<String> customFooter,
      boolean showPlayerHeads,
      boolean showPingBars,
      int maxRowsPerColumn,
      int maxColumns,
      int columnGap,
      int rowGap,
      int padding
   ) {
      return new TabListConfig(showServerHeader, showServerFooter, customHeader, customFooter, showPlayerHeads, showPingBars, maxRowsPerColumn, maxColumns, columnGap, rowGap, padding);
   }

   @NotNull
   @Override
   public String toString() {
      StringBuilder stringBuilder = new StringBuilder();
      stringBuilder.append("TabListConfig(showServerHeader=")
         .append(this.showServerHeader)
         .append(", showServerFooter=")
         .append(this.showServerFooter)
         .append(", customHeader=")
         .append(this.customHeader)
         .append(", customFooter=")
         .append(this.customFooter)
         .append(", showPlayerHeads=")
         .append(this.showPlayerHeads)
         .append(", showPingBars=")
         .append(this.showPingBars)
         .append(", maxRowsPerColumn=")
         .append(this.maxRowsPerColumn)
         .append(", maxColumns=")
         .append(this.maxColumns)
         .append(", columnGap=")
         .append(this.columnGap)
         .append(", rowGap=")
         .append(this.rowGap)
         .append(", padding=")
         .append(this.padding)
         .append(')');
      return stringBuilder.toString();
   }

   @Override
   public int hashCode() {
      int hash = Boolean.hashCode(this.showServerHeader);
      hash = hash * 31 + Boolean.hashCode(this.showServerFooter);
      hash = hash * 31 + this.customHeader.hashCode();
      hash = hash * 31 + this.customFooter.hashCode();
      hash = hash * 31 + Boolean.hashCode(this.showPlayerHeads);
      hash = hash * 31 + Boolean.hashCode(this.showPingBars);
      hash = hash * 31 + Integer.hashCode(this.maxRowsPerColumn);
      hash = hash * 31 + Integer.hashCode(this.maxColumns);
      hash = hash * 31 + Integer.hashCode(this.columnGap);
      hash = hash * 31 + Integer.hashCode(this.rowGap);
      return hash * 31 + Integer.hashCode(this.padding);
   }

   @Override
   public boolean equals(@Nullable Object other) {
      if (this == other) {
         return true;
      } else if (!(other instanceof TabListConfig)) {
         return false;
      } else {
         TabListConfig tabListConfig = (TabListConfig)other;
         if (this.showServerHeader != tabListConfig.showServerHeader) {
            return false;
         } else if (this.showServerFooter != tabListConfig.showServerFooter) {
            return false;
         } else if (!Intrinsics.areEqual(this.customHeader, tabListConfig.customHeader)) {
            return false;
         } else if (!Intrinsics.areEqual(this.customFooter, tabListConfig.customFooter)) {
            return false;
         } else if (this.showPlayerHeads != tabListConfig.showPlayerHeads) {
            return false;
         } else if (this.showPingBars != tabListConfig.showPingBars) {
            return false;
         } else if (this.maxRowsPerColumn != tabListConfig.maxRowsPerColumn) {
            return false;
         } else if (this.maxColumns != tabListConfig.maxColumns) {
            return false;
         } else if (this.columnGap != tabListConfig.columnGap) {
            return false;
         } else {
            return this.rowGap == tabListConfig.rowGap && this.padding == tabListConfig.padding;
         }
      }
   }
}
