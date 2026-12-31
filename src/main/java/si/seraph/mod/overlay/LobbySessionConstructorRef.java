package si.seraph.mod.overlay;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AdaptedFunctionReference;

import si.seraph.mod.overlay.hud.LobbySession;

final class LobbySessionConstructorRef extends AdaptedFunctionReference implements Function0 {
   public static final LobbySessionConstructorRef INSTANCE = new LobbySessionConstructorRef();

   LobbySessionConstructorRef() {
      super(0, LobbySession.class, "<init>", "<init>(Lsi/seraph/B/G/y/Y/n;)V", 0);
   }

   public final LobbySession invoke() {
      return new LobbySession(null, 1, null);
   }
}
