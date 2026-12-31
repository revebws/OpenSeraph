package si.seraph.mod.plugin;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@PluginNamedType(
   name = "actionBar",
   type = ActionBarData.class
)
public final class ActionBarData {
   @NotNull
   private final String message;
   @NotNull
   private final String formatted;

   public ActionBarData(@NotNull String message, @NotNull String formatted) {
      this.message = message;
      this.formatted = formatted;
   }

   @NotNull
   public final String getMessage() {
      return this.message;
   }

   @NotNull
   public final String getFormatted() {
      return this.formatted;
   }

   @NotNull
   public final String component1() {
      return this.message;
   }

   @NotNull
   public final String component2() {
      return this.formatted;
   }

   @NotNull
   public final ActionBarData copy(@NotNull String message, @NotNull String formatted) {
      return new ActionBarData(message, formatted);
   }

   @NotNull
   @Override
   public String toString() {
      return "ActionBarData(message=" + this.message + ", formatted=" + this.formatted + ')';
   }

   @Override
   public int hashCode() {
      int hash = this.message.hashCode();
      return hash * 31 + this.formatted.hashCode();
   }

   @Override
   public boolean equals(@Nullable Object other) {
      if (this == other) {
         return true;
      } else if (!(other instanceof ActionBarData)) {
         return false;
      } else {
         ActionBarData actionBarData = (ActionBarData)other;
         return Intrinsics.areEqual(this.message, actionBarData.message) && Intrinsics.areEqual(this.formatted, actionBarData.formatted);
      }
   }
}
