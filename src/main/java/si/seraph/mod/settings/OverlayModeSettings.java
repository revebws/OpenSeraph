package si.seraph.mod.settings;

import java.util.List;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import si.seraph.mod.overlay.OverlayColumn;

public final class OverlayModeSettings<C extends ColorSettings> {
   private final boolean enabled;
   @NotNull
   private final TabListConfig tabList;
   private final boolean compactMode;
   @NotNull
   private final OverlayColumn compactModeColumn;
   @NotNull
   private final List<HighlightRule> highlightRules;
   @NotNull
   private final List<OverlayColumn> columns;
   @NotNull
   private final C colors;

   public OverlayModeSettings(
      boolean enabled,
      @NotNull TabListConfig tabList,
      boolean compactMode,
      @NotNull OverlayColumn compactModeColumn,
      @NotNull List<HighlightRule> highlightRules,
      @NotNull List<? extends OverlayColumn> columns,
      @NotNull C colors
   ) {
      this.enabled = enabled;
      this.tabList = tabList;
      this.compactMode = compactMode;
      this.compactModeColumn = compactModeColumn;
      this.highlightRules = highlightRules;
      this.columns = (List)columns;
      this.colors = colors;
   }

   public final boolean isEnabled() {
      return this.enabled;
   }

   @NotNull
   public final TabListConfig getTabList() {
      return this.tabList;
   }

   public final boolean isCompactMode() {
      return this.compactMode;
   }

   @NotNull
   public final OverlayColumn getCompactModeColumn() {
      return this.compactModeColumn;
   }

   @NotNull
   public final List<HighlightRule> getHighlightRules() {
      return this.highlightRules;
   }

   @NotNull
   public final List<OverlayColumn> getColumns() {
      return this.columns;
   }

   @NotNull
   public final C getColors() {
      return this.colors;
   }

   public final boolean component1() {
      return this.enabled;
   }

   @NotNull
   public final TabListConfig component2() {
      return this.tabList;
   }

   public final boolean component3() {
      return this.compactMode;
   }

   @NotNull
   public final OverlayColumn component4() {
      return this.compactModeColumn;
   }

   @NotNull
   public final List<HighlightRule> component5() {
      return this.highlightRules;
   }

   @NotNull
   public final List<OverlayColumn> component6() {
      return this.columns;
   }

   @NotNull
   public final C component7() {
      return this.colors;
   }

   @NotNull
   public final OverlayModeSettings<C> copy(
      boolean enabled,
      @NotNull TabListConfig tabList,
      boolean compactMode,
      @NotNull OverlayColumn compactModeColumn,
      @NotNull List<HighlightRule> highlightRules,
      @NotNull List<? extends OverlayColumn> columns,
      @NotNull C colors
   ) {
      return new OverlayModeSettings<>(enabled, tabList, compactMode, compactModeColumn, highlightRules, columns, colors);
   }

   @NotNull
   @Override
   public String toString() {
      return "OverlayModeSettings(enabled="
         + this.enabled
         + ", tabList="
         + this.tabList
         + ", compactMode="
         + this.compactMode
         + ", compactModeColumn="
         + this.compactModeColumn
         + ", highlightRules="
         + this.highlightRules
         + ", columns="
         + this.columns
         + ", colors="
         + this.colors
         + ')';
   }

   @Override
   public int hashCode() {
      int hash = Boolean.hashCode(this.enabled);
      hash = hash * 31 + this.tabList.hashCode();
      hash = hash * 31 + Boolean.hashCode(this.compactMode);
      hash = hash * 31 + this.compactModeColumn.hashCode();
      hash = hash * 31 + this.highlightRules.hashCode();
      hash = hash * 31 + this.columns.hashCode();
      return hash * 31 + this.colors.hashCode();
   }

   @Override
   public boolean equals(@Nullable Object other) {
      if (this == other) {
         return true;
      } else if (!(other instanceof OverlayModeSettings)) {
         return false;
      } else {
         OverlayModeSettings overlayModeSettings = (OverlayModeSettings)other;
         if (this.enabled != overlayModeSettings.enabled) {
            return false;
         } else if (!Intrinsics.areEqual(this.tabList, overlayModeSettings.tabList)) {
            return false;
         } else if (this.compactMode != overlayModeSettings.compactMode) {
            return false;
         } else if (!Intrinsics.areEqual(this.compactModeColumn, overlayModeSettings.compactModeColumn)) {
            return false;
         } else if (!Intrinsics.areEqual(this.highlightRules, overlayModeSettings.highlightRules)) {
            return false;
         } else {
            return Intrinsics.areEqual(this.columns, overlayModeSettings.columns) && Intrinsics.areEqual(this.colors, overlayModeSettings.colors);
         }
      }
   }
}
