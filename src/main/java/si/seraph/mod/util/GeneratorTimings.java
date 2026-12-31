package si.seraph.mod.util;

import kotlin.Pair;
import kotlin.Triple;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.ranges.RangesKt;
import org.jetbrains.annotations.NotNull;

public final class GeneratorTimings {
   @NotNull
   public static final GeneratorTimingsCompanion Companion = new GeneratorTimingsCompanion(null);
   private final long tierDuration;
   @NotNull
   private final Triple<Long, Long, Long> diamondTimings;
   @NotNull
   private final Triple<Long, Long, Long> emeraldTimings;
   private final long firstDiamondDelay;
   private final long firstEmeraldDelay;
   private final long startTime;
   @NotNull
   private static final Triple<Long, Long, Long> diamondIntervals;
   @NotNull
   private static final Triple<Long, Long, Long> eightTeamEmeraldIntervals;
   @NotNull
   private static final Triple<Long, Long, Long> fourTeamEmeraldIntervals;

   public GeneratorTimings(long tierDuration, @NotNull Triple<Long, Long, Long> diamondTimings, @NotNull Triple<Long, Long, Long> emeraldTimings, long firstDiamondDelay, long firstEmeraldDelay) {
      this.tierDuration = tierDuration;
      this.diamondTimings = diamondTimings;
      this.emeraldTimings = emeraldTimings;
      this.firstDiamondDelay = firstDiamondDelay;
      this.firstEmeraldDelay = firstEmeraldDelay;
      this.startTime = System.currentTimeMillis();
   }

   public GeneratorTimings(long tierDuration, Triple diamondTimings, Triple emeraldTimings, long firstDiamondDelay, long firstEmeraldDelay, int mask, DefaultConstructorMarker defaultConstructorMarker) {
      this(tierDuration, diamondTimings, emeraldTimings, (mask & 8) != 0 ? 1000L : firstDiamondDelay, (mask & 16) != 0 ? 30000L : firstEmeraldDelay);
   }

   public final long getTierDuration() {
      return this.tierDuration;
   }

   @NotNull
   public final Triple<Long, Long, Long> getDiamondTimings() {
      return this.diamondTimings;
   }

   @NotNull
   public final Triple<Long, Long, Long> getEmeraldTimings() {
      return this.emeraldTimings;
   }

   public final long getFirstDiamondDelay() {
      return this.firstDiamondDelay;
   }

   public final long getFirstEmeraldDelay() {
      return this.firstEmeraldDelay;
   }

   private final int countSpawns(long firstSpawnTime, long elapsed, long secondTierTime, long thirdTierTime, Triple<Long, Long, Long> intervals) {
      long spawnCount = 0L;
      if (elapsed >= thirdTierTime) {
         spawnCount += 1L + (elapsed - thirdTierTime) / ((Number)intervals.getThird()).longValue();
      }

      if (elapsed >= secondTierTime) {
         spawnCount += 1L + (RangesKt.coerceAtMost(elapsed, thirdTierTime - 1L) - secondTierTime) / ((Number)intervals.getSecond()).longValue();
      }

      if (elapsed >= firstSpawnTime) {
         spawnCount += 1L + (RangesKt.coerceAtMost(elapsed, secondTierTime - 1L) - firstSpawnTime) / ((Number)intervals.getFirst()).longValue();
      }

      return (int)spawnCount;
   }

   public final int secondsUntilSpawn(long firstSpawnTime, long elapsed, long secondTierTime, long thirdTierTime, @NotNull Triple<Long, Long, Long> cycleTimes) {
      Pair phase = elapsed >= thirdTierTime
         ? new Pair<>(thirdTierTime, cycleTimes.getThird())
         : (elapsed >= secondTierTime ? new Pair<>(secondTierTime, cycleTimes.getSecond()) : (elapsed >= firstSpawnTime ? new Pair<>(firstSpawnTime, cycleTimes.getFirst()) : new Pair<>(0L, firstSpawnTime)));
      long phaseStart = ((Number)phase.component1()).longValue();
      long interval = ((Number)phase.component2()).longValue();
      long sincePhaseStart = elapsed - phaseStart;
      long sinceLastSpawn = sincePhaseStart % interval;
      long intervalSeconds = (interval + 999) / 1000;
      return (int)(intervalSeconds - sinceLastSpawn / 1000L);
   }

   @NotNull
   public final State getState(long currentTime) {
      long elapsedTime = currentTime - this.startTime;
      int diamondCount = this.countSpawns(this.firstDiamondDelay, elapsedTime, this.tierDuration * 1L, this.tierDuration * 3, this.diamondTimings);
      int emeraldCount = this.countSpawns(this.firstEmeraldDelay, elapsedTime, this.tierDuration * 2, this.tierDuration * 4, this.emeraldTimings);
      int diamondTimer = this.secondsUntilSpawn(this.firstDiamondDelay, elapsedTime, this.tierDuration * 1L, this.tierDuration * 3, this.diamondTimings);
      int emeraldTimer = this.secondsUntilSpawn(this.firstEmeraldDelay, elapsedTime, this.tierDuration * 2, this.tierDuration * 4, this.emeraldTimings);
      return new State(diamondCount, emeraldCount, diamondTimer, emeraldTimer);
   }

   public static State getState$default(GeneratorTimings generatorTimings, long currentTime, int mask, Object unused) {
      if ((mask & 1) != 0) {
         currentTime = System.currentTimeMillis();
      }

      return generatorTimings.getState(currentTime);
   }

   public static final Triple getDiamondIntervals() {
      return diamondIntervals;
   }

   public static final Triple getEightTeamEmeraldIntervals() {
      return eightTeamEmeraldIntervals;
   }

   public static final Triple getFourTeamEmeraldIntervals() {
      return fourTeamEmeraldIntervals;
   }

   static {
      diamondIntervals = new Triple<>(30000L, 23000L, 11500L);
      eightTeamEmeraldIntervals = new Triple<>(65000L, 50000L, 35000L);
      fourTeamEmeraldIntervals = new Triple<>(55000L, 40000L, 27000L);
   }
}
