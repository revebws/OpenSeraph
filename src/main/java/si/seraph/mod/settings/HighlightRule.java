package si.seraph.mod.settings;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import si.seraph.mod.rule.RuleCondition;

public final class HighlightRule {
   @NotNull
   private final RuleCondition condition;
   private final int color;

   public HighlightRule(@NotNull RuleCondition condition, int color) {
      this.condition = condition;
      this.color = color;
   }

   @NotNull
   public final RuleCondition getCondition() {
      return this.condition;
   }

   public final int getColor() {
      return this.color;
   }

   @NotNull
   public final RuleCondition component1() {
      return this.condition;
   }

   public final int component2() {
      return this.color;
   }

   @NotNull
   public final HighlightRule copy(@NotNull RuleCondition condition, int color) {
      return new HighlightRule(condition, color);
   }

   @NotNull
   @Override
   public String toString() {
      return "HighlightRule(condition=" + this.condition + ", color=" + this.color + ')';
   }

   @Override
   public int hashCode() {
      int hash = this.condition.hashCode();
      return hash * 31 + Integer.hashCode(this.color);
   }

   @Override
   public boolean equals(@Nullable Object other) {
      if (this == other) {
         return true;
      } else if (!(other instanceof HighlightRule)) {
         return false;
      } else {
         HighlightRule highlightRule = (HighlightRule)other;
         return Intrinsics.areEqual(this.condition, highlightRule.condition) && this.color == highlightRule.color;
      }
   }
}
