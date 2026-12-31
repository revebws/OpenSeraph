package si.seraph.mod.plugin;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@PluginNamedType(
   name = "serverMod",
   type = ServerModData.class
)
public final class ServerModData {
   @NotNull
   private final String client;
   @NotNull
   private final String mod;
   @NotNull
   private final String payload;

   public ServerModData(@NotNull String client, @NotNull String mod, @NotNull String payload) {
      this.client = client;
      this.mod = mod;
      this.payload = payload;
   }

   @NotNull
   public final String getClient() {
      return this.client;
   }

   @NotNull
   public final String getMod() {
      return this.mod;
   }

   @NotNull
   public final String getPayload() {
      return this.payload;
   }

   @NotNull
   public final String component1() {
      return this.client;
   }

   @NotNull
   public final String component2() {
      return this.mod;
   }

   @NotNull
   public final String component3() {
      return this.payload;
   }

   @NotNull
   public final ServerModData copy(@NotNull String client, @NotNull String mod, @NotNull String payload) {
      return new ServerModData(client, mod, payload);
   }

   @NotNull
   @Override
   public String toString() {
      return "ServerModData(client=" + this.client + ", mod=" + this.mod + ", payload=" + this.payload + ')';
   }

   @Override
   public int hashCode() {
      int hash = this.client.hashCode();
      hash = hash * 31 + this.mod.hashCode();
      return hash * 31 + this.payload.hashCode();
   }

   @Override
   public boolean equals(@Nullable Object other) {
      if (this == other) {
         return true;
      } else if (!(other instanceof ServerModData)) {
         return false;
      } else {
         ServerModData serverModData = (ServerModData)other;
         if (!Intrinsics.areEqual(this.client, serverModData.client)) {
            return false;
         } else {
            return Intrinsics.areEqual(this.mod, serverModData.mod) && Intrinsics.areEqual(this.payload, serverModData.payload);
         }
      }
   }
}
