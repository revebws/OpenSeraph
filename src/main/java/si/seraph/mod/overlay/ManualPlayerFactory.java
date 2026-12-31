package si.seraph.mod.overlay;

import java.util.UUID;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Ref.BooleanRef;

public final class ManualPlayerFactory implements Function1<String, PlayerData> {
   final BooleanRef booleanRef;
   final OverlayManager overlayManager;
   final String playerName;
   final UUID uuid;

   public ManualPlayerFactory(BooleanRef booleanRef, OverlayManager overlayManager, String playerName, UUID uuid) {
      this.booleanRef = booleanRef;
      this.overlayManager = overlayManager;
      this.playerName = playerName;
      this.uuid = uuid;
   }

   @Override
   public final PlayerData invoke(String key) {
      this.booleanRef.element = true;
      return PlayerDataLoader.load$default(this.overlayManager.getPlayerDataLoader(), this.playerName, new Trusted(this.uuid), null, null, false, null, 48, null);
   }
}
