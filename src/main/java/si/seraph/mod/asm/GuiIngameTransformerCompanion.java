package si.seraph.mod.asm;

import java.util.ArrayList;

import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.minecraft.scoreboard.Score;
import net.minecraft.scoreboard.ScoreObjective;
import net.minecraft.scoreboard.Scoreboard;
import org.jetbrains.annotations.NotNull;

import si.seraph.mod.Seraph;
import si.seraph.mod.event.ScoreboardLinesEvent;

public final class GuiIngameTransformerCompanion {
   private static final String GET_SCOREBOARD_EXPRESSION = "getScoreboard(...)";

   private GuiIngameTransformerCompanion() {
   }

   @JvmStatic
   @NotNull
   public final ArrayList<Score> onScoreboardLines(@NotNull ScoreObjective objective, @NotNull ArrayList<Score> lines) {
      Scoreboard scoreboard = objective.getScoreboard();
      Intrinsics.checkNotNullExpressionValue(scoreboard, GET_SCOREBOARD_EXPRESSION);
      ScoreboardLinesEvent scoreboardLinesEvent = new ScoreboardLinesEvent(scoreboard, objective, lines);
      Seraph.INSTANCE.getEventBus().post(scoreboardLinesEvent);
      return scoreboardLinesEvent.getLines();
   }

   public GuiIngameTransformerCompanion(DefaultConstructorMarker defaultConstructorMarker) {
      this();
   }
}
