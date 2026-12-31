package si.seraph.mod.event;

import java.util.UUID;

import org.jetbrains.annotations.NotNull;

import si.seraph.mod.network.SeraphData;

public final class PluginMessageEvent extends Event {
   @NotNull
   private final UUID id;
   @NotNull
   private final SeraphData payload;
   private final boolean partial;

   public PluginMessageEvent(@NotNull UUID id, @NotNull SeraphData payload, boolean partial) {
      super(false, 1, null);
      this.id = id;
      this.payload = payload;
      this.partial = partial;
   }

   @NotNull
   public final UUID getId() {
      return this.id;
   }

   @NotNull
   public final SeraphData getPayload() {
      return this.payload;
   }

   public final boolean isPartial() {
      return this.partial;
   }
}
