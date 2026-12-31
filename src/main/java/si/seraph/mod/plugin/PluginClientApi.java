package si.seraph.mod.plugin;

import kotlin.ResultKt;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;

import si.seraph.mod.Seraph;
import si.seraph.mod.platform.ClientType;
import si.seraph.mod.util.KotlinInterop;

public final class PluginClientApi {
   private final ClientType getClientType() {
      Object result;
      try {
         result = KotlinInterop.constructResult(Seraph.INSTANCE.getClientPlatform().getClientType());
      } catch (Throwable throwable) {
         result = KotlinInterop.constructResult(ResultKt.createFailure(throwable));
      }

      return (ClientType)(KotlinInterop.getOrNull(result));
   }

   @NotNull
   public final String getClient() {
      ClientType clientType = this.getClientType();
      if (clientType != null) {
         String clientName = clientType.name();
         if (clientName != null) {
            return clientName;
         }
      }

      return "Unknown";
   }

   public final boolean isLunar() {
      return this.getClientType() == ClientType.Lunar;
   }

   public final boolean isBadlion() {
      return this.getClientType() == ClientType.Badlion;
   }

   public final boolean isForge() {
      return this.getClientType() == ClientType.Forge;
   }

   public final boolean isClient(@NotNull String name) {
      ClientType clientType = this.getClientType();
      return StringsKt.equals(clientType != null ? clientType.name() : null, name, true);
   }
}
