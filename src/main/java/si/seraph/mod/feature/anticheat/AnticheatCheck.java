package si.seraph.mod.feature.anticheat;

import net.minecraft.entity.player.EntityPlayer;
import org.jetbrains.annotations.NotNull;

public interface AnticheatCheck {
   void update(@NotNull EntityPlayer player);

   boolean isFlagged();

   void reset();
}
