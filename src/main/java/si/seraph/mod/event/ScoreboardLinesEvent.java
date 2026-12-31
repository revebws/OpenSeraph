package si.seraph.mod.event;

import java.util.ArrayList;

import net.minecraft.scoreboard.Score;
import net.minecraft.scoreboard.ScoreObjective;
import net.minecraft.scoreboard.Scoreboard;
import org.jetbrains.annotations.NotNull;

public final class ScoreboardLinesEvent extends Event {
   @NotNull
   private final Scoreboard scoreboard;
   @NotNull
   private final ScoreObjective objective;
   @NotNull
   private ArrayList<Score> lines;

   public ScoreboardLinesEvent(@NotNull Scoreboard scoreboard, @NotNull ScoreObjective objective, @NotNull ArrayList<Score> lines) {
      super(false, 1, null);
      this.scoreboard = scoreboard;
      this.objective = objective;
      this.lines = lines;
   }

   @NotNull
   public final Scoreboard getScoreboard() {
      return this.scoreboard;
   }

   @NotNull
   public final ScoreObjective getObjective() {
      return this.objective;
   }

   @NotNull
   public final ArrayList<Score> getLines() {
      return this.lines;
   }

   public final void setLines(@NotNull ArrayList<Score> value) {
      this.lines = value;
   }
}
