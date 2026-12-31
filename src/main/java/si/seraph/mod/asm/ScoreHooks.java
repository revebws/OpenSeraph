package si.seraph.mod.asm;

import kotlin.jvm.JvmStatic;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.player.EntityPlayer;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import si.seraph.mod.Seraph;
import si.seraph.mod.event.ScoreNametagColorOverrideEvent;
import si.seraph.mod.util.AsmHook;

public final class ScoreHooks {
   @NotNull
   public static final ScoreHooks INSTANCE = new ScoreHooks();
   @Nullable
   private static Integer colorOverride;

   private ScoreHooks() {
   }

   @AsmHook
   @JvmStatic
   public static final void onRenderScorePre(@NotNull EntityLivingBase entity, int score) {
      EntityPlayer maybePlayer = entity instanceof EntityPlayer ? (EntityPlayer)entity : null;
      if (maybePlayer != null) {
         EntityPlayer entityPlayer = maybePlayer;
         ScoreNametagColorOverrideEvent scoreNametagColorOverrideEvent = new ScoreNametagColorOverrideEvent(entityPlayer, score, null, 4, null);
         Seraph.INSTANCE.getEventBus().post(scoreNametagColorOverrideEvent);
         colorOverride = scoreNametagColorOverrideEvent.getColor();
      }
   }

   @AsmHook
   @JvmStatic
   public static final void onRenderScorePost() {
      colorOverride = null;
   }

   @AsmHook
   @JvmStatic
   public static final int getNewColor(int originalColor) {
      if (colorOverride != null) {
         int overrideColor = colorOverride;
         return originalColor & 0xFF000000 | overrideColor & 16777215;
      } else {
         return originalColor;
      }
   }
}
