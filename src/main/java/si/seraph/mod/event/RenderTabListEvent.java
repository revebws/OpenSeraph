package si.seraph.mod.event;

import net.minecraft.client.gui.GuiPlayerTabOverlay;
import net.minecraft.scoreboard.ScoreObjective;
import net.minecraft.scoreboard.Scoreboard;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class RenderTabListEvent extends CancellableEvent {
   private final int width;
   @Nullable
   private final Scoreboard scoreboard;
   @Nullable
   private final ScoreObjective scoreObjective;
   @NotNull
   private final GuiPlayerTabOverlay guiPlayerTabOverlay;

   public RenderTabListEvent(int width, @Nullable Scoreboard scoreboard, @Nullable ScoreObjective scoreObjective, @NotNull GuiPlayerTabOverlay guiPlayerTabOverlay) {
      super(false, 1, null);
      this.width = width;
      this.scoreboard = scoreboard;
      this.scoreObjective = scoreObjective;
      this.guiPlayerTabOverlay = guiPlayerTabOverlay;
   }

   public final int getWidth() {
      return this.width;
   }

   @Nullable
   public final Scoreboard getScoreboard() {
      return this.scoreboard;
   }

   @Nullable
   public final ScoreObjective getScoreObjective() {
      return this.scoreObjective;
   }

   @NotNull
   public final GuiPlayerTabOverlay getGuiPlayerTabOverlay() {
      return this.guiPlayerTabOverlay;
   }
}
