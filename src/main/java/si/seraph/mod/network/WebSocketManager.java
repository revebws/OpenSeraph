package si.seraph.mod.network;

import java.net.URI;
import java.util.List;

import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlinx.serialization.json.Json;
import lombok.SneakyThrows;
import org.java_websocket.drafts.Draft_6455;
import org.java_websocket.extensions.DefaultExtension;
import org.java_websocket.extensions.IExtension;
import org.java_websocket.extensions.permessage_deflate.PerMessageDeflateExtension;
import org.jetbrains.annotations.NotNull;

import si.seraph.mod.api.ApiClient;
import si.seraph.mod.util.DevEnvironment;
import si.seraph.mod.util.KotlinDefaults;

public final class WebSocketManager {
   @NotNull
   private static final Json json = KotlinDefaults.Json(null, JsonScope -> {
      JsonScope.setIgnoreUnknownKeys(true);
      return Unit.INSTANCE;
   }, 1, null);
   @NotNull
   private static final String baseUrl = DevEnvironment.INSTANCE.isDevSocketMode() ? "ws://127.0.0.1:3001" : "wss://mod-socket.seraph.si";
   @NotNull
   private static final List<String> defaultOptions;

   @SneakyThrows
   private static final URI buildUri(String token) {
      return new URI(baseUrl + "/ws?token=" + token);
   }

   static URI buildUri$default(String self, int mask, Object unused) {
      if ((mask & 1) != 0) {
         self = ApiClient.INSTANCE.getAccessToken();
      }

      return buildUri(self);
   }

   private static final boolean isFailedReply(IncomingMessage incomingMessage) {
      return incomingMessage instanceof PlayerUpdate
         ? ((PlayerUpdate)incomingMessage).isRetryable()
            || ((PlayerUpdate)incomingMessage).getError() != null && ((PlayerUpdate)incomingMessage).getPayload() == null
         : (
            incomingMessage instanceof ReportUpdate
               ? ((ReportUpdate)incomingMessage).isRetryable()
                  || ((ReportUpdate)incomingMessage).getError() != null && ((ReportUpdate)incomingMessage).getPayload() == null
               : (
                  (incomingMessage instanceof ReportsUpdate && (((ReportsUpdate)incomingMessage).isRetryable()
                        || ((ReportsUpdate)incomingMessage).getError() != null && ((ReportsUpdate)incomingMessage).getPayloads().isEmpty()))
               )
         );
   }

   private static final Draft_6455 createDraft() {
      PerMessageDeflateExtension perMessageDeflateExtension = new PerMessageDeflateExtension();
      perMessageDeflateExtension.setThreshold(256);
      perMessageDeflateExtension.setClientNoContextTakeover(true);
      perMessageDeflateExtension.setServerNoContextTakeover(true);
      IExtension[] iExtensions = new IExtension[]{perMessageDeflateExtension, new DefaultExtension()};
      return new Draft_6455(CollectionsKt.listOf(iExtensions));
   }

   public static final Draft_6455 newDraft() {
      return createDraft();
   }

   public static final URI createUri(String token) {
      return buildUri(token);
   }

   public static final List getDefaultOptions() {
      return defaultOptions;
   }

   public static final boolean isFailureReply(IncomingMessage incomingMessage) {
      return isFailedReply(incomingMessage);
   }

   public static final Json getJson() {
      return json;
   }

   static {
      String[] optionNames = new String[]{"PLAYER", "GUILD"};
      defaultOptions = CollectionsKt.listOf(optionNames);
   }
}
