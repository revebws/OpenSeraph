package si.seraph.mod.feature.http;

import java.io.OutputStream;
import java.net.BindException;
import java.net.InetSocketAddress;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

import com.sun.net.httpserver.HttpExchange;
import com.sun.net.httpserver.HttpServer;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.io.CloseableKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MagicApiIntrinsics;
import kotlin.ranges.RangesKt;
import kotlin.reflect.KType;
import kotlin.text.Charsets;
import kotlin.text.StringsKt;
import kotlinx.serialization.SerializersKt;
import kotlinx.serialization.json.Json;
import kotlinx.serialization.modules.SerializersModule;
import lombok.SneakyThrows;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import si.seraph.mod.Seraph;
import si.seraph.mod.SeraphInitializer;
import si.seraph.mod.event.ConfigUpdateEvent;
import si.seraph.mod.event.Subscribe;
import si.seraph.mod.settings.HttpServerConfig;
import si.seraph.mod.settings.SettingsView;
import si.seraph.mod.util.KotlinDefaults;

public final class LocalHttpServer {
   @NotNull
   public static final LocalHttpServer INSTANCE = new LocalHttpServer();
   @Nullable
   private static HttpServer httpServer;
   private static boolean running;
   @Nullable
   private static HttpServerConfig httpServerConfig;
   @NotNull
   private static WebserverPlayerResponse webserverPlayerResponse = new WebserverPlayerResponse(CollectionsKt.emptyList());

   private LocalHttpServer() {
   }

   @NotNull
   public final WebserverPlayerResponse getWebserverPlayerResponse() {
      return webserverPlayerResponse;
   }

   public final void setWebserverPlayerResponse(@NotNull WebserverPlayerResponse value) {
      webserverPlayerResponse = value;
   }

   public final void applyConfig(@NotNull SettingsView cfg) {
      HttpServerConfig serverConfig = cfg.getHttpServer();
      if (!serverConfig.isEnabled()) {
         this.stop();
      } else if (Intrinsics.areEqual(httpServerConfig, serverConfig)) {
         this.start();
      } else {
         this.stop();

         try {
            HttpServer httpServerx = HttpServer.create(new InetSocketAddress(serverConfig.getPort()), 0);
            if (serverConfig.isMergerRouteEnabled()) {
               String mergerPath = "/merger";
               if (httpServer != null) {
                  httpServer.createContext("/api" + mergerPath, new MergerEndpoint());
               }
            }

            if (serverConfig.getRoutes().isPlayerCache()) {
               String playersPath = "/players";
               if (httpServer != null) {
                  httpServer.createContext("/api" + playersPath, new ConfigEndpoint());
               }
            }

            if (serverConfig.getRoutes().isLocation()) {
               String locationPath = "/location";
               if (httpServer != null) {
                  httpServer.createContext("/api" + locationPath, new LocationEndpoint());
               }
            }

            httpServerx.setExecutor(Seraph.INSTANCE.getExecutorService());
            httpServer = httpServerx;
            httpServerConfig = serverConfig;
            this.start();
         } catch (BindException bindException) {
            SeraphInitializer.getLogger().error("Port " + serverConfig.getPort() + " is already in use! HTTP server is disabled.");
         } catch (Exception exception) {
            SeraphInitializer.getLogger().error("Failed to initialise the HTTP server due to an unexpected error.", exception);
         }
      }
   }

   @Subscribe
   public final void onConfigUpdate(@NotNull ConfigUpdateEvent event) {
      this.applyConfig(Seraph.INSTANCE.getSettingsView());
   }

   private final <T> void registerRoute(String path, Function2<? super HttpExchange, ? super Map<String, String>, ? extends T> callback) {
      HttpServer httpServerx = httpServer;
      if (httpServer != null) {
         String fullPath = "/api" + path;
         Intrinsics.needClassReification();
         httpServerx.createContext(fullPath, new PlayersEndpoint(callback));
      }
   }

   private final <T> void registerParameterizedRoute(String route, Function3<? super HttpExchange, ? super Map<String, String>, ? super Map<String, String>, ? extends T> callback) {
      StringBuilder pathBuilder = new StringBuilder().append('/');
      CharSequence routeChars = route;
      String[] separators = new String[]{"/"};
      Iterable iterable = KotlinDefaults.split(routeChars, separators, false, 0, 6, null);
      StringBuilder stringBuilder = pathBuilder;
      ArrayList segments = new ArrayList();

      for (Object part : iterable) {
         String segment = (String)part;
         if (segment.length() > 0) {
            segments.add(part);
         }
      }

      String firstSegment = (String)CollectionsKt.getOrNull(segments, 0);
      if (firstSegment == null) {
         firstSegment = "";
      }

      String contextPath = stringBuilder.append(firstSegment).toString();
      HttpServer httpServerx = httpServer;
      if (httpServer != null) {
         Intrinsics.needClassReification();
         httpServerx.createContext(contextPath, new ApiEndpoint(route, callback));
      }
   }

   private final Map<String, String> parseQuery(String query) {
      CharSequence queryChars = query;
      if (queryChars == null || StringsKt.isBlank(queryChars)) {
         return MapsKt.emptyMap();
      } else {
         CharSequence querySource = query;
         String[] ampersand = new String[]{"&"};
         Iterable iterable = KotlinDefaults.split(querySource, ampersand, false, 0, 6, null);
         int capacity = RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault(iterable, 10)), 16);
         Map params = new LinkedHashMap(capacity);

         for (Object item : iterable) {
            String parameter = (String)item;
            querySource = parameter;
            String[] equalsSign = new String[]{"="};
            List keyAndValue = KotlinDefaults.split(querySource, equalsSign, false, 2, 2, null);
            String key = (String)keyAndValue.get(0);
            String parameterValue = keyAndValue.size() > 1 ? (String)keyAndValue.get(1) : "";
            Pair entry = TuplesKt.to(key, parameterValue);
            params.put(entry.getFirst(), entry.getSecond());
         }

         return params;
      }
   }

   @Nullable
   public final Map<String, String> matchPath(@NotNull String template, @NotNull String actualPath) {
      CharSequence templateChars = template;
      String[] templateSeparators = new String[]{"/"};
      Iterable iterable = KotlinDefaults.split(templateChars, templateSeparators, false, 0, 6, null);
      ArrayList templateSegments = new ArrayList();

      for (Object templatePart : iterable) {
         String templateSegment = (String)templatePart;
         if (templateSegment.length() > 0) {
            templateSegments.add(templatePart);
         }
      }

      List expected = templateSegments;
      templateChars = actualPath;
      String[] pathSeparators = new String[]{"/"};
      Iterable pathParts = KotlinDefaults.split(templateChars, pathSeparators, false, 0, 6, null);
      ArrayList pathSegments = new ArrayList();

      for (Object pathPart : pathParts) {
         String pathSegment = (String)pathPart;
         if (pathSegment.length() > 0) {
            pathSegments.add(pathPart);
         }
      }

      List actual = pathSegments;
      if (expected.size() != actual.size()) {
         return null;
      } else {
         Map pathParams = new LinkedHashMap();

         for (Pair segmentPair : (Iterable<Pair>)(CollectionsKt.zip(expected, actual))) {
            String expectedSegment = (String)segmentPair.component1();
            String actualSegment = (String)segmentPair.component2();
            if (KotlinDefaults.startsWith(expectedSegment, ":", false, 2, null)) {
               pathParams.put(StringsKt.removePrefix(expectedSegment, ":"), actualSegment);
            } else if (!Intrinsics.areEqual(expectedSegment, actualSegment)) {
               return null;
            }
         }

         return pathParams;
      }
   }

   @SneakyThrows
   private final <T> void respondJson(HttpExchange httpExchange, T body) {
      Json json = Json.Default;
      SerializersModule serializersModule = json.getSerializersModule();
      Intrinsics.reifiedOperationMarker(6, "T");
      MagicApiIntrinsics.voidMagicApiCall("si.seraph.libs.kotlinx.serialization.serializer.withModule");
      String responseJson = json.encodeToString(SerializersKt.serializer(serializersModule, (KType)null), body);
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
   }

   @SneakyThrows
   private final void respondText(HttpExchange httpExchange, int status, String message) {
      byte[] bytes = message.getBytes(Charsets.UTF_8);
      httpExchange.sendResponseHeaders(status, bytes.length);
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
   }

   public final void stop() {
      if (httpServerConfig != null) {
         if (httpServer != null) {
            httpServer.stop(0);
         }

         httpServer = null;
         running = false;
         httpServerConfig = null;
      }
   }

   public final void start() {
      if (httpServerConfig == null) {
         SeraphInitializer.getLogger().warn("Cannot start HTTP server because initialisation failed (likely due to port conflict).");
      } else if (!running) {
         if (httpServer != null) {
            httpServer.start();
         }

         running = true;
      }
   }

   public static final Map parseQueryAccess(LocalHttpServer localHttpServer, String query) {
      return localHttpServer.parseQuery(query);
   }

   public static final void respondTextAccess(LocalHttpServer localHttpServer, HttpExchange httpExchange, int status, String message) {
      localHttpServer.respondText(httpExchange, status, message);
   }
}
