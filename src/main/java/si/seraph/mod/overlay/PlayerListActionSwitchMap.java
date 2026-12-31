package si.seraph.mod.overlay;

import net.minecraft.network.play.server.S38PacketPlayerListItem.Action;

public final class PlayerListActionSwitchMap {
   public static final int[] actionOrdinals;

   static {
      int[] ordinals = new int[Action.values().length];

      try {
         ordinals[Action.ADD_PLAYER.ordinal()] = 1;
      } catch (NoSuchFieldError throwable) {
      }

      try {
         ordinals[Action.REMOVE_PLAYER.ordinal()] = 2;
      } catch (NoSuchFieldError noSuchFieldError) {
      }

      actionOrdinals = ordinals;
   }
}
