package si.seraph.mod.rule;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import si.seraph.mod.overlay.PlayerData;

public interface ValueNode {
   @Nullable
   Double getNumericValue(@NotNull PlayerData player);
}
