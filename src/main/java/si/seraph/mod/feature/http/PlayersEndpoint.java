package si.seraph.mod.feature.http;

import java.io.OutputStream;

import com.sun.net.httpserver.HttpExchange;
import com.sun.net.httpserver.HttpHandler;
import kotlin.io.CloseableKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MagicApiIntrinsics;
import kotlin.reflect.KType;
import kotlin.text.Charsets;
import kotlinx.serialization.SerializersKt;
import kotlinx.serialization.json.Json;
import kotlinx.serialization.modules.SerializersModule;
import lombok.SneakyThrows;

public final class PlayersEndpoint implements HttpHandler {
   final Function2 callback;

   public PlayersEndpoint(Function2 callback) {
      this.callback = callback;
   }

   @Override
   @SneakyThrows
   public final void handle(HttpExchange httpExchange) {
      try {
         Object response = this.callback.invoke(httpExchange, LocalHttpServer.parseQueryAccess(LocalHttpServer.INSTANCE, httpExchange.getRequestURI().getQuery()));
         Json json = Json.Default;
         SerializersModule serializersModule = json.getSerializersModule();
         Intrinsics.reifiedOperationMarker(6, "T");
         MagicApiIntrinsics.voidMagicApiCall("si.seraph.libs.kotlinx.serialization.serializer.withModule");
         String responseJson = json.encodeToString(SerializersKt.serializer(serializersModule, (KType)null), response);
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
         String errorMessage = "Internal Server Error";
         byte[] errorBytes = errorMessage.getBytes(Charsets.UTF_8);
         httpExchange.sendResponseHeaders(500, errorBytes.length);
         OutputStream responseBody = httpExchange.getResponseBody();
         Throwable throwable = null;

         try {
            OutputStream outputStream = responseBody;
            outputStream.write(errorBytes);
         } catch (Throwable errorWriteFailure) {
            throwable = errorWriteFailure;
            throw errorWriteFailure;
         } finally {
            CloseableKt.closeFinally(responseBody, throwable);
         }
      }
   }
}
