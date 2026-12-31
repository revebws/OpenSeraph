package si.seraph.mod.asm;

import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import net.minecraft.entity.Entity;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import si.seraph.mod.Seraph;

public final class HitboxesTransformerCompanion {
   private HitboxesTransformerCompanion() {
   }

   @JvmStatic
   @Nullable
   public final Integer onGetHitboxColor(@NotNull Entity entity) {
      return !Seraph.INSTANCE.isInitialized() ? null : Seraph.INSTANCE.getHitboxFeature().getTeamColor(entity);
   }

   public HitboxesTransformerCompanion(DefaultConstructorMarker defaultConstructorMarker) {
      this();
   }
}
