package si.seraph.mod.rule;

import java.util.Map;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import si.seraph.mod.overlay.OverlayColumn;

public final class ParseContext {
   @NotNull
   private final Map<String, OverlayColumn> columns;

   public ParseContext(@NotNull Map<String, ? extends OverlayColumn> columns) {
      this.columns = (Map)columns;
   }

   @NotNull
   public final Map<String, OverlayColumn> getColumns() {
      return this.columns;
   }

   @NotNull
   public final Map<String, OverlayColumn> component1() {
      return this.columns;
   }

   @NotNull
   public final ParseContext copy(@NotNull Map<String, ? extends OverlayColumn> columns) {
      return new ParseContext(columns);
   }

   @NotNull
   @Override
   public String toString() {
      return "ParseContext(columns=" + this.columns + ')';
   }

   @Override
   public int hashCode() {
      return this.columns.hashCode();
   }

   @Override
   public boolean equals(@Nullable Object other) {
      if (this == other) {
         return true;
      } else if (!(other instanceof ParseContext)) {
         return false;
      } else {
         ParseContext parseContext = (ParseContext)other;
         return Intrinsics.areEqual(this.columns, parseContext.columns);
      }
   }
}
