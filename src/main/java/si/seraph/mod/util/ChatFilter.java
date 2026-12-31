package si.seraph.mod.util;

import net.minecraft.util.IChatComponent;
import org.jetbrains.annotations.NotNull;

public interface ChatFilter {
   boolean shouldHide(@NotNull IChatComponent component, @NotNull String unformatted);
}
