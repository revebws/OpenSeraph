package si.seraph.mod.feature.http;

import java.io.OutputStream;

import com.sun.net.httpserver.HttpExchange;
import com.sun.net.httpserver.HttpHandler;
import kotlin.io.CloseableKt;
import kotlin.text.Charsets;
import kotlinx.serialization.json.Json;
import lombok.SneakyThrows;
import net.hypixel.data.type.ServerType;

import si.seraph.mod.Seraph;

public final class LocationEndpoint implements HttpHandler {
   @Override
   @SneakyThrows
   public final void handle(HttpExchange httpExchange) {
      try {
         LocalHttpServer.parseQueryAccess(LocalHttpServer.INSTANCE, httpExchange.getRequestURI().getQuery());
         ServerType serverType = Seraph.INSTANCE.getGameModeInfo().getServerType();
         String serverTypeName = serverType != null ? serverType.getName() : null;
         String mode = Seraph.INSTANCE.getGameModeInfo().getMode();
         String lobbyName = Seraph.INSTANCE.getGameModeInfo().getLobbyName();
         String serverName = serverTypeName;
         WebserverHypixelLocation webserverHypixelLocation = new WebserverHypixelLocation(serverName, lobbyName, mode);
         Json json = Json.Default;
         json.getSerializersModule();
         String responseJson = json.encodeToString(WebserverHypixelLocation.Companion.serializer(), webserverHypixelLocation);
         byte[] bytes = responseJson.getBytes(Charsets.UTF_8);
         httpExchange.getResponseHeaders().set("Content-Type", "application/json");
         httpExchange.getResponseHeaders().set("Access-Control-Allow-Origin", "*");
         httpExchange.sendResponseHeaders(200, bytes.length);
         OutputStream responseBody = httpExchange.getResponseBody();
         Throwable throwable = null;

         try {
            OutputStream outputStream = responseBody;
            outputStream.write(bytes);
         } catch (Throwable writeError) {
            throwable = writeError;
            throw writeError;
         } finally {
            CloseableKt.closeFinally(responseBody, throwable);
         }
      } catch (Exception exception) {
         exception.printStackTrace();
         byte[] errorBytes = "Internal Server Error".getBytes(Charsets.UTF_8);
         httpExchange.sendResponseHeaders(500, errorBytes.length);
         OutputStream outputStream = httpExchange.getResponseBody();
         Throwable throwable = null;

         try {
            OutputStream errorStream = outputStream;
            errorStream.write(errorBytes);
         } catch (Throwable errorWriteFailure) {
            throwable = errorWriteFailure;
            throw errorWriteFailure;
         } finally {
            CloseableKt.closeFinally(outputStream, throwable);
         }
      }
   }
}
