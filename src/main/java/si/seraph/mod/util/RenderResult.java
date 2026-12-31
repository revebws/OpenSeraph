package si.seraph.mod.util;

import java.util.Set;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class RenderResult {
   @NotNull
   private final String result;
   @NotNull
   private final Set<String> usedKeys;

   public RenderResult(@NotNull String result, @NotNull Set<String> usedKeys) {
      this.result = result;
      this.usedKeys = usedKeys;
   }

   @NotNull
   public final String getResult() {
      return this.result;
   }

   @NotNull
   public final Set<String> getUsedKeys() {
      return this.usedKeys;
   }

   @NotNull
   public final String component1() {
      return this.result;
   }

   @NotNull
   public final Set<String> component2() {
      return this.usedKeys;
   }

   @NotNull
   public final RenderResult copy(@NotNull String result, @NotNull Set<String> usedKeys) {
      return new RenderResult(result, usedKeys);
   }

   public static RenderResult copyDefault(RenderResult renderResult, String result, Set usedKeys, int mask, Object unused) {
      if ((mask & 1) != 0) {
         result = renderResult.result;
      }

      if ((mask & 2) != 0) {
         usedKeys = renderResult.usedKeys;
      }

      return renderResult.copy(result, usedKeys);
   }

   @NotNull
   @Override
   public String toString() {
      return "RenderResult(result=" + this.result + ", usedKeys=" + this.usedKeys + ')';
   }

   @Override
   public int hashCode() {
      int hash = this.result.hashCode();
      return hash * 31 + this.usedKeys.hashCode();
   }

   @Override
   public boolean equals(@Nullable Object other) {
      if (this == other) {
         return true;
      } else if (!(other instanceof RenderResult)) {
         return false;
      } else {
         RenderResult renderResult = (RenderResult)other;
         return Intrinsics.areEqual(this.result, renderResult.result) && Intrinsics.areEqual(this.usedKeys, renderResult.usedKeys);
      }
   }
}
