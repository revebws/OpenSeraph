package si.seraph.mod.event;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.minecraft.entity.player.EntityPlayer;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class ScoreNametagColorOverrideEvent extends Event {
   @NotNull
   private final EntityPlayer player;
   private final int score;
   @Nullable
   private Integer color;

   public ScoreNametagColorOverrideEvent(@NotNull EntityPlayer player, int score, @Nullable Integer color) {
      super(false, 1, null);
      this.player = player;
      this.score = score;
      this.color = color;
   }

   public ScoreNametagColorOverrideEvent(EntityPlayer entityPlayer, int score, Integer color, int mask, DefaultConstructorMarker defaultConstructorMarker) {
      this(entityPlayer, score, ((mask & 4) != 0) ? null : color);
   }

   @NotNull
   public final EntityPlayer getPlayer() {
      return this.player;
   }

   public final int getScore() {
      return this.score;
   }

   @Nullable
   public final Integer getColor() {
      return this.color;
   }

   public final void setColor(@Nullable Integer color) {
      this.color = color;
   }

   @NotNull
   public final EntityPlayer component1() {
      return this.player;
   }

   public final int component2() {
      return this.score;
   }

   @Nullable
   public final Integer component3() {
      return this.color;
   }

   @NotNull
   public final ScoreNametagColorOverrideEvent copy(@NotNull EntityPlayer player, int score, @Nullable Integer color) {
      return new ScoreNametagColorOverrideEvent(player, score, color);
   }

   @NotNull
   @Override
   public String toString() {
      return "ScoreNametagColorOverrideEvent(player=" + this.player + ", score=" + this.score + ", color=" + this.color + ')';
   }

   @Override
   public int hashCode() {
      int hash = this.player.hashCode();
      hash = hash * 31 + Integer.hashCode(this.score);
      return hash * 31 + (this.color == null ? 0 : this.color.hashCode());
   }

   @Override
   public boolean equals(@Nullable Object other) {
      if (this == other) {
         return true;
      } else if (!(other instanceof ScoreNametagColorOverrideEvent)) {
         return false;
      } else {
         ScoreNametagColorOverrideEvent scoreNametagColorOverrideEvent = (ScoreNametagColorOverrideEvent)other;
         if (!Intrinsics.areEqual(this.player, scoreNametagColorOverrideEvent.player)) {
            return false;
         } else {
            return this.score == scoreNametagColorOverrideEvent.score && Intrinsics.areEqual(this.color, scoreNametagColorOverrideEvent.color);
         }
      }
   }
}
