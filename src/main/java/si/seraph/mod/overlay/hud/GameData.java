package si.seraph.mod.overlay.hud;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import si.seraph.mod.util.GeneratorTimings;

public final class GameData {
   @Nullable
   private final GeneratorTimings timings;
   private static final String TO_STRING_PREFIX = "GameData(timers=";

   public GameData(@Nullable GeneratorTimings generatorTimings) {
      this.timings = generatorTimings;
   }

   @Nullable
   public final GeneratorTimings getTimings() {
      return this.timings;
   }

   @Nullable
   public final GeneratorTimings component1() {
      return this.timings;
   }

   @NotNull
   public final GameData copy(@Nullable GeneratorTimings generatorTimings) {
      return new GameData(generatorTimings);
   }

   public static GameData copyDefault(GameData gameData, GeneratorTimings generatorTimings, int mask, Object unused) {
      if ((mask & 1) != 0) {
         generatorTimings = gameData.timings;
      }

      return gameData.copy(generatorTimings);
   }

   @NotNull
   @Override
   public String toString() {
      return TO_STRING_PREFIX + this.timings + ')';
   }

   @Override
   public int hashCode() {
      return this.timings == null ? 0 : this.timings.hashCode();
   }

   @Override
   public boolean equals(@Nullable Object other) {
      if (this == other) {
         return true;
      } else if (!(other instanceof GameData)) {
         return false;
      } else {
         GameData gameData = (GameData)other;
         return Intrinsics.areEqual(this.timings, gameData.timings);
      }
   }
}
