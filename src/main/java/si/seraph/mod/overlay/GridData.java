package si.seraph.mod.overlay;

import java.util.List;

import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

final class GridData {
   @NotNull
   private final List<OverlayCell> header;
   @NotNull
   private final List<OverlayCell> footer;
   @NotNull
   private final List<List<OverlayCell>> cells;
   private final int xGap;
   private final int yGap;
   private final int xPadding;
   private final int yPadding;
   @NotNull
   private final List<OverlayCell> labels;

   public GridData(
      @NotNull List<? extends OverlayCell> header,
      @NotNull List<? extends OverlayCell> footer,
      @NotNull List<? extends List<? extends OverlayCell>> cells,
      int xGap,
      int yGap,
      int xPadding,
      int yPadding,
      @NotNull List<? extends OverlayCell> labels
   ) {
      this.header = (List)header;
      this.footer = (List)footer;
      this.cells = (List)cells;
      this.xGap = xGap;
      this.yGap = yGap;
      this.xPadding = xPadding;
      this.yPadding = yPadding;
      this.labels = (List)labels;
   }

   public GridData(List header, List footer, List cells, int xGap, int yGap, int xPadding, int yPadding, List labels, int mask, DefaultConstructorMarker defaultConstructorMarker) {
      this(header, footer, cells, xGap, yGap, xPadding, yPadding, ((mask & 128) != 0) ? CollectionsKt.emptyList() : labels);
   }

   @NotNull
   public final List<OverlayCell> getHeader() {
      return this.header;
   }

   @NotNull
   public final List<OverlayCell> getFooter() {
      return this.footer;
   }

   @NotNull
   public final List<List<OverlayCell>> getCells() {
      return this.cells;
   }

   public final int getXGap() {
      return this.xGap;
   }

   public final int getYGap() {
      return this.yGap;
   }

   public final int getXPadding() {
      return this.xPadding;
   }

   public final int getYPadding() {
      return this.yPadding;
   }

   @NotNull
   public final List<OverlayCell> getLabels() {
      return this.labels;
   }

   @NotNull
   public final List<OverlayCell> component1() {
      return this.header;
   }

   @NotNull
   public final List<OverlayCell> component2() {
      return this.footer;
   }

   @NotNull
   public final List<List<OverlayCell>> component3() {
      return this.cells;
   }

   public final int component4() {
      return this.xGap;
   }

   public final int component5() {
      return this.yGap;
   }

   public final int component6() {
      return this.xPadding;
   }

   public final int component7() {
      return this.yPadding;
   }

   @NotNull
   public final List<OverlayCell> component8() {
      return this.labels;
   }

   @NotNull
   public final GridData copy(
      @NotNull List<? extends OverlayCell> header,
      @NotNull List<? extends OverlayCell> footer,
      @NotNull List<? extends List<? extends OverlayCell>> cells,
      int xGap,
      int yGap,
      int xPadding,
      int yPadding,
      @NotNull List<? extends OverlayCell> labels
   ) {
      return new GridData(header, footer, cells, xGap, yGap, xPadding, yPadding, labels);
   }

   public static GridData copyDefault(GridData gridData, List header, List footer, List cells, int xGap, int yGap, int xPadding, int yPadding, List labels, int mask, Object unused) {
      if ((mask & 1) != 0) {
         header = gridData.header;
      }

      if ((mask & 2) != 0) {
         footer = gridData.footer;
      }

      if ((mask & 4) != 0) {
         cells = gridData.cells;
      }

      if ((mask & 8) != 0) {
         xGap = gridData.xGap;
      }

      if ((mask & 16) != 0) {
         yGap = gridData.yGap;
      }

      if ((mask & 32) != 0) {
         xPadding = gridData.xPadding;
      }

      if ((mask & 64) != 0) {
         yPadding = gridData.yPadding;
      }

      if ((mask & 128) != 0) {
         labels = gridData.labels;
      }

      return gridData.copy(header, footer, cells, xGap, yGap, xPadding, yPadding, labels);
   }

   @NotNull
   @Override
   public String toString() {
      return "GridData(header="
         + this.header
         + ", footer="
         + this.footer
         + ", cells="
         + this.cells
         + ", xGap="
         + this.xGap
         + ", yGap="
         + this.yGap
         + ", xPadding="
         + this.xPadding
         + ", yPadding="
         + this.yPadding
         + ", labels="
         + this.labels
         + ')';
   }

   @Override
   public int hashCode() {
      int hash = this.header.hashCode();
      hash = hash * 31 + this.footer.hashCode();
      hash = hash * 31 + this.cells.hashCode();
      hash = hash * 31 + Integer.hashCode(this.xGap);
      hash = hash * 31 + Integer.hashCode(this.yGap);
      hash = hash * 31 + Integer.hashCode(this.xPadding);
      hash = hash * 31 + Integer.hashCode(this.yPadding);
      return hash * 31 + this.labels.hashCode();
   }

   @Override
   public boolean equals(@Nullable Object other) {
      if (this == other) {
         return true;
      } else if (!(other instanceof GridData)) {
         return false;
      } else {
         GridData gridData = (GridData)other;
         if (!Intrinsics.areEqual(this.header, gridData.header)) {
            return false;
         } else if (!Intrinsics.areEqual(this.footer, gridData.footer)) {
            return false;
         } else if (!Intrinsics.areEqual(this.cells, gridData.cells)) {
            return false;
         } else if (this.xGap != gridData.xGap) {
            return false;
         } else if (this.yGap != gridData.yGap) {
            return false;
         } else if (this.xPadding != gridData.xPadding) {
            return false;
         } else {
            return this.yPadding == gridData.yPadding && Intrinsics.areEqual(this.labels, gridData.labels);
         }
      }
   }
}
