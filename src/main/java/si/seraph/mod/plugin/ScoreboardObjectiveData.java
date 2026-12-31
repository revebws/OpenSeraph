package si.seraph.mod.plugin;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@PluginNamedType(
   name = "scoreboardObjective",
   type = ScoreboardObjectiveData.class
)
public final class ScoreboardObjectiveData {
   @NotNull
   private final String name;
   @NotNull
   private final String value;
   @NotNull
   private final String type;
   private final int mode;

   public ScoreboardObjectiveData(@NotNull String name, @NotNull String value, @NotNull String type, int mode) {
      this.name = name;
      this.value = value;
      this.type = type;
      this.mode = mode;
   }

   @NotNull
   public final String getName() {
      return this.name;
   }

   @NotNull
   public final String getValue() {
      return this.value;
   }

   @NotNull
   public final String getType() {
      return this.type;
   }

   public final int getMode() {
      return this.mode;
   }

   @NotNull
   public final String component1() {
      return this.name;
   }

   @NotNull
   public final String component2() {
      return this.value;
   }

   @NotNull
   public final String component3() {
      return this.type;
   }

   public final int component4() {
      return this.mode;
   }

   @NotNull
   public final ScoreboardObjectiveData copy(@NotNull String name, @NotNull String value, @NotNull String type, int mode) {
      return new ScoreboardObjectiveData(name, value, type, mode);
   }

   @NotNull
   @Override
   public String toString() {
      return "ScoreboardObjectiveData(name=" + this.name + ", value=" + this.value + ", type=" + this.type + ", mode=" + this.mode + ')';
   }

   @Override
   public int hashCode() {
      int hash = this.name.hashCode();
      hash = hash * 31 + this.value.hashCode();
      hash = hash * 31 + this.type.hashCode();
      return hash * 31 + Integer.hashCode(this.mode);
   }

   @Override
   public boolean equals(@Nullable Object other) {
      if (this == other) {
         return true;
      } else if (!(other instanceof ScoreboardObjectiveData)) {
         return false;
      } else {
         ScoreboardObjectiveData scoreboardObjectiveData = (ScoreboardObjectiveData)other;
         if (!Intrinsics.areEqual(this.name, scoreboardObjectiveData.name)) {
            return false;
         } else if (!Intrinsics.areEqual(this.value, scoreboardObjectiveData.value)) {
            return false;
         } else {
            return Intrinsics.areEqual(this.type, scoreboardObjectiveData.type) && this.mode == scoreboardObjectiveData.mode;
         }
      }
   }
}
