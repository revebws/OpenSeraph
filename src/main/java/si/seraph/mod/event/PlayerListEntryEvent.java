package si.seraph.mod.event;

import java.util.UUID;

import net.minecraft.network.play.server.S38PacketPlayerListItem.Action;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class PlayerListEntryEvent extends Event {
   @Nullable
   private final String name;
   @NotNull
   private final Action action;
   @NotNull
   private final UUID id;

   public PlayerListEntryEvent(@Nullable String name, @NotNull Action action, @NotNull UUID id) {
      super(false, 1, null);
      this.name = name;
      this.action = action;
      this.id = id;
   }

   @Nullable
   public final String getName() {
      return this.name;
   }

   @NotNull
   public final Action getAction() {
      return this.action;
   }

   @NotNull
   public final UUID getId() {
      return this.id;
   }
}
