package si.seraph.mod.feature.http;

import java.io.OutputStream;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ConcurrentLinkedQueue;

import com.sun.net.httpserver.HttpExchange;
import com.sun.net.httpserver.HttpHandler;
import kotlin.collections.CollectionsKt;
import kotlin.io.CloseableKt;
import kotlin.jvm.functions.Function1;
import kotlin.text.Charsets;
import kotlinx.serialization.json.Json;
import lombok.SneakyThrows;

import si.seraph.mod.Seraph;
import si.seraph.mod.SeraphInitializer;
import si.seraph.mod.api.CustomTagResponse;
import si.seraph.mod.util.ChatUtil;

public final class MergerEndpoint implements HttpHandler {
   @Override
   @SneakyThrows
   public final void handle(HttpExchange httpExchange) {
      try {
         Map queryParams = LocalHttpServer.parseQueryAccess(LocalHttpServer.INSTANCE, httpExchange.getRequestURI().getQuery());
         String rawParameter = (String)queryParams.get("name");
         CustomTagResponse response;
         if (rawParameter == null) {
            response = new CustomTagResponse(null, 1, null);
         } else {
            String playerName = rawParameter;
            rawParameter = (String)queryParams.get("id");
            if (rawParameter == null) {
               response = new CustomTagResponse(null, 1, null);
            } else {
               String idText = rawParameter;
               UUID uUID = UUID.fromString(idText);
               ConcurrentLinkedQueue collectedTags = new ConcurrentLinkedQueue();
               Iterable customCubelifyApis = Seraph.INSTANCE.getSettingsView().getCustomCubelifyApis();
               ArrayList futures = new ArrayList(CollectionsKt.collectionSizeOrDefault(customCubelifyApis, 10));

               for (Object item : customCubelifyApis) {
                  String apiUrl = (String)item;
                  CompletableFuture completableFuture = ChatUtil.supplyAsync(Seraph.INSTANCE, new CustomTagFetchSupplier(apiUrl, playerName, uUID));
                  Function1 callback = new CustomTagCollector(collectedTags);
                  futures.add(completableFuture.thenAccept(new CustomTagConsumerAdapter(callback)));
               }

               ArrayList futureList = futures;
               CompletableFuture[] completableFutures = (CompletableFuture[])futureList.toArray(new CompletableFuture[0]);

               try {
                  CompletableFuture.allOf(Arrays.copyOf(completableFutures, completableFutures.length)).join();
               } catch (Exception exception) {
                  SeraphInitializer.getLogger().error("Error awaiting tag fetches", exception);
               }

               response = new CustomTagResponse(CollectionsKt.toList(collectedTags));
            }
         }

         CustomTagResponse customTagResponse = response;
         Json json = Json.Default;
         json.getSerializersModule();
         String responseJson = json.encodeToString(CustomTagResponse.Companion.serializer(), customTagResponse);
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
      } catch (Exception error) {
         error.printStackTrace();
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
