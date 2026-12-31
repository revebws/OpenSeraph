package si.seraph.mod.overlay.hud;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.text.Regex;
import org.jetbrains.annotations.NotNull;

public final class BedwarsSessionCompanion {
   private BedwarsSessionCompanion() {
   }

   @NotNull
   public final Regex getChatMessagePattern() {
      return BedwarsSession.accessChatMessagePattern();
   }

   public BedwarsSessionCompanion(DefaultConstructorMarker defaultConstructorMarker) {
      this();
   }
}
