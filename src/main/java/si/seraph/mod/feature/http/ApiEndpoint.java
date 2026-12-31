package si.seraph.mod.feature.http;

import java.io.OutputStream;
import java.util.Map;

import com.sun.net.httpserver.HttpExchange;
import com.sun.net.httpserver.HttpHandler;
import kotlin.io.CloseableKt;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MagicApiIntrinsics;
import kotlin.reflect.KType;
import kotlin.text.Charsets;
import kotlinx.serialization.SerializersKt;
import kotlinx.serialization.json.Json;
import kotlinx.serialization.modules.SerializersModule;

public final class ApiEndpoint implements HttpHandler {
   final String routeTemplate;
   final Function3 callback;

   public ApiEndpoint(String routeTemplate, Function3 callback) {
      this.routeTemplate = routeTemplate;
      this.callback = callback;
   }

   @Override
   public final void handle(HttpExchange httpExchange) {
      try {
         Map pathParams = LocalHttpServer.INSTANCE.matchPath(this.routeTemplate, httpExchange.getRequestURI().getPath());
         if (pathParams == null) {
            LocalHttpServer.respondTextAccess(LocalHttpServer.INSTANCE, httpExchange, 404, "Not Found");
            return;
         }

         Object response = this.callback.invoke(httpExchange, pathParams, LocalHttpServer.parseQueryAccess(LocalHttpServer.INSTANCE, httpExchange.getRequestURI().getQuery()));
         Json json = Json.Default;
         SerializersModule serializersModule = json.getSerializersModule();
         Intrinsics.reifiedOperationMarker(6, "T");
         MagicApiIntrinsics.voidMagicApiCall("si.seraph.libs.kotlinx.serialization.serializer.withModule");
         String responseJson = json.encodeToString(SerializersKt.serializer(serializersModule, (KType)null), response);
         byte[] bytes = responseJson.getBytes(Charsets.UTF_8);
         httpExchange.getResponseHeaders().set("Content-Type", "application/json");
         httpExchange.sendResponseHeaders(200, bytes.length);
         OutputStream outputStream = httpExchange.getResponseBody();
         Throwable throwable = null;

         try {
            OutputStream stream = outputStream;
            stream.write(bytes);
         } catch (Throwable writeError) {
            throwable = writeError;
            throw writeError;
         } finally {
            CloseableKt.closeFinally(outputStream, throwable);
         }
      } catch (Exception exception) {
         LocalHttpServer.respondTextAccess(LocalHttpServer.INSTANCE, httpExchange, 500, "Internal Server Error");
      }
   }
}
