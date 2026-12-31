package si.seraph.mod.plugin;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.mozilla.javascript.Context;
import org.mozilla.javascript.ContextFactory;

final class PluginContextFactory extends ContextFactory {
   private static final String APPLY_EXPRESSION = "apply(...)";

   public PluginContextFactory() {
   }

   @Override
   protected boolean hasFeature(@Nullable Context context, int featureIndex) {
      boolean enabled;
      switch (featureIndex) {
         case 11:
            enabled = true;
            break;
         case 22:
            enabled = true;
            break;
         default:
            enabled = super.hasFeature(context, featureIndex);
      }

      return enabled;
   }

   @NotNull
   @Override
   protected Context makeContext() {
      Context context = super.makeContext();
      context.setInstructionObserverThreshold(10000);
      Intrinsics.checkNotNullExpressionValue(context, APPLY_EXPRESSION);
      return context;
   }

   @Override
   protected void observeInstructionCount(@Nullable Context context, int instructionCount) {
      PluginWatchdog.INSTANCE.check();
   }
}
