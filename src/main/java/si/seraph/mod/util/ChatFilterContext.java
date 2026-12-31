package si.seraph.mod.util;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.RestrictsSuspension;
import net.minecraft.util.IChatComponent;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@RestrictsSuspension
public interface ChatFilterContext {
   @NotNull
   String getUnformatted();

   @NotNull
   IChatComponent getComponent();

   @Nullable
   Object hideAndAwaitNext(@NotNull Continuation<? super Unit> continuation);

   @Nullable
   Object keepAndAwaitNext(@NotNull Continuation<? super Unit> continuation);
}
