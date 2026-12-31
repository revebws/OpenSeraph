package si.seraph.mod.api;

import java.io.InputStream;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLConnection;
import java.util.ArrayList;
import java.util.Base64.Decoder;
import java.util.Base64;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map.Entry;
import java.util.Map;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.TimeUnit;

import com.google.common.cache.Cache;
import com.google.common.cache.CacheBuilder;
import com.google.gson.Gson;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.collections.SetsKt;
import kotlin.io.CloseableKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MagicApiIntrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KType;
import kotlin.text.Charsets;
import kotlin.text.MatchResult;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import kotlin.uuid.Uuid;
import kotlinx.serialization.SerializationStrategy;
import kotlinx.serialization.SerializersKt;
import kotlinx.serialization.builtins.BuiltinSerializersKt;
import kotlinx.serialization.internal.ArrayListSerializer;
import kotlinx.serialization.json.Json;
import kotlinx.serialization.json.JsonElement;
import kotlinx.serialization.json.JsonElementBuildersKt;
import kotlinx.serialization.json.JsonObject;
import kotlinx.serialization.json.JsonObjectBuilder;
import kotlinx.serialization.json.JvmStreamsKt;
import kotlinx.serialization.modules.SerializersModule;
import lombok.SneakyThrows;
import net.minecraft.util.EnumChatFormatting;
import org.apache.http.client.utils.URIBuilder;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.mozilla.javascript.Context;
import org.mozilla.javascript.ScriptableObject;

import si.seraph.mod.Seraph;
import si.seraph.mod.SeraphInitializer;
import si.seraph.mod.network.PlayerUpdate;
import si.seraph.mod.util.BuildInfoLoader;
import si.seraph.mod.util.ChatUtil;
import si.seraph.mod.util.KotlinDefaults;
import si.seraph.mod.util.KotlinInterop;
import si.seraph.mod.util.RenderResult;
import si.seraph.mod.util.TemplateFormatter;

public final class ApiClient {
   @NotNull
   public static final ApiClient INSTANCE = new ApiClient();
   @NotNull
   private static final String USER_AGENT = "Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/144.0.0.0 Safari/537.36 SeraphMod/v"
      + BuildInfoLoader.getBuildInfo().getVersion();
   @NotNull
   private static final Json json = ApiJson.getJson();
   @NotNull
   private static Pair<String, Long> accessTokenAndExpiry = TuplesKt.to("", 0L);
   @NotNull
   private static final Object sessionLock = new Object();
   @Nullable
   private static volatile SeraphSession seraphSession;
   private static final Cache<String, MojangResponse> cache = CacheBuilder.newBuilder().maximumSize(200L).expireAfterWrite(10L, TimeUnit.MINUTES).build();
   @NotNull
   private static final Set<String> methodsWithBody;

   private ApiClient() {
   }

   @NotNull
   public final String getApiBaseUrl() {
      String property = System.getProperty("seraph.api.url");
      String baseUrl;
      if (property != null) {
         baseUrl = property;
      } else {
         baseUrl = "https://api.seraph.si";
      }

      return baseUrl;
   }

   @Nullable
   public final SeraphSession getSeraphSession() {
      return seraphSession;
   }

   public final void setSeraphSession(@Nullable SeraphSession seraphSession) {
      ApiClient.seraphSession = seraphSession;
   }

   @NotNull
   @SneakyThrows
   public final HttpURLConnection openConnection(@NotNull URL url, boolean authenticated) {
      Object apiKeyCandidate = null;
      URLConnection uRLConnection = url.openConnection();
      Intrinsics.checkNotNull(uRLConnection, "null cannot be cast to non-null type java.net.HttpURLConnection");
      HttpURLConnection httpURLConnection = (HttpURLConnection)uRLConnection;
      httpURLConnection.setUseCaches(true);
      httpURLConnection.setReadTimeout(15000);
      httpURLConnection.setConnectTimeout(15000);
      httpURLConnection.addRequestProperty("User-Agent", USER_AGENT);
      if (this.isSeraphUrl(url)) {
         if (authenticated) {
            httpURLConnection.setRequestProperty("Authorization", "Bearer " + this.getAccessToken());
         }

         apiKeyCandidate = this.getSeraphApiKey();
         if (apiKeyCandidate != null) {
            String seraphApiKey = (String)apiKeyCandidate;
            httpURLConnection.setRequestProperty("seraph-api-key", seraphApiKey);
         }
      } else if (KotlinDefaults.endsWith(url.getHost(), ".hypixel.net", false, 2, null) && Seraph.INSTANCE.isInitialized()) {
         if (!StringsKt.isBlank(Seraph.INSTANCE.getSettingsView().getHypixelApiKey())) {
            httpURLConnection.setRequestProperty("API-Key", Seraph.INSTANCE.getSettingsView().getHypixelApiKey());
         }
      }

      if (Seraph.INSTANCE.isInitialized() && Seraph.INSTANCE.getSettingsView().isLegacyNetworkCompatibility()) {
         httpURLConnection.setRequestProperty("Connection", "close");
      }

      return httpURLConnection;
   }

   private final boolean isSeraphUrl(URL url) {
      boolean isSeraph;
      if (!KotlinDefaults.endsWith(url.getHost(), ".seraph.si", false, 2, null)
         && !Intrinsics.areEqual(url.getProtocol() + "://" + url.getAuthority(), this.getApiBaseUrl())) {
         isSeraph = false;
      } else {
         isSeraph = true;
      }

      return isSeraph;
   }

   @SneakyThrows
   public final <T> HttpURLConnection openConnectionWithBody(String url, T body, List<Pair<String, String>> properties, boolean authenticated, String method) {
      Object ignored = null;
      HttpURLConnection connection = this.openConnection(new URL(url), authenticated);
      HttpURLConnection request = connection;

      for (Object header : properties) {
         Pair pairx = (Pair)header;
         String headerName = (String)pairx.component1();
         String headerValue = (String)pairx.component2();
         request.addRequestProperty(headerName, headerValue);
      }

      request.setRequestMethod(method);
      request.setDoOutput(true);
      request.addRequestProperty("Content-Type", "application/json");
      request.addRequestProperty("Accept", "application/json");
      HttpURLConnection httpURLConnection = connection;
      OutputStream bodyStream = httpURLConnection.getOutputStream();
      Throwable closeCause = null;

      try {
         OutputStream outputStream = bodyStream;
         if (body instanceof String) {
            outputStream.write(((String)body).getBytes(Charsets.UTF_8));
         } else {
            Json json = getJson();
            SerializersModule serializersModule = json.getSerializersModule();
            Intrinsics.reifiedOperationMarker(6, "T");
            MagicApiIntrinsics.voidMagicApiCall("si.seraph.libs.kotlinx.serialization.serializer.withModule");
            JvmStreamsKt.encodeToStream(json, SerializersKt.serializer(serializersModule, (KType)null), body, outputStream);
         }
      } catch (Throwable throwable) {
         closeCause = throwable;
         throw throwable;
      } finally {
         CloseableKt.closeFinally(bodyStream, closeCause);
      }

      return httpURLConnection;
   }

   @SneakyThrows
   private final HttpURLConnection openRequest(String url, List<Pair<String, String>> headers, boolean authenticated, String method) {
      String requestUrl = url;
      SeraphInitializer.getLogger().debug("Fetching " + url + " - conn");
      if (KotlinDefaults.contains(url, ".hypixel.net", false, 2, null)) {
         boolean usesCustomProxy = !StringsKt.isBlank(Seraph.INSTANCE.getSettingsView().getHypixelCustomProxy());

         if (usesCustomProxy) {
            requestUrl = KotlinDefaults.replace(url, "https://api.hypixel.net", Seraph.INSTANCE.getSettingsView().getHypixelCustomProxy(), false, 4, null);
         }
      }

      HttpURLConnection httpURLConnection = this.openConnection(new URL(requestUrl), authenticated);
      HttpURLConnection request = httpURLConnection;

      for (Object header : headers) {
         Pair pairx = (Pair)header;
         String headerName = (String)pairx.component1();
         String headerValue = (String)pairx.component2();
         request.addRequestProperty(headerName, headerValue);
      }

      request.setRequestProperty("Accept", "application/json");
      request.setRequestMethod(method);
      return httpURLConnection;
   }

   static HttpURLConnection openRequest$default(ApiClient apiClient, String url, List headers, boolean authenticated, String method, int mask, Object unused) {
      if ((mask & 2) != 0) {
         headers = CollectionsKt.emptyList();
      }

      if ((mask & 4) != 0) {
         authenticated = true;
      }

      if ((mask & 8) != 0) {
         method = "GET";
      }

      return apiClient.openRequest(url, headers, authenticated, method);
   }

   @NotNull
   public final String getAccessToken() {
      Object lock = sessionLock;
      String accessToken;
      synchronized (lock) {
         if (accessTokenAndExpiry.getSecond().longValue() - System.currentTimeMillis() < 60000L) {
            SeraphSession refreshedSession = SeraphAuthClient.INSTANCE.withTokenLock(() -> {
               SeraphSession latestSession = SeraphAuthClient.INSTANCE.latestSession(seraphSession);
               if (latestSession != null) {
                  SeraphSession foundSession = latestSession;
                  SeraphSession currentSession = foundSession;
                  seraphSession = foundSession;

                  TokenGrant tokenGrant;
                  try {
                     tokenGrant = SeraphAuthClient.INSTANCE.refreshTokens(currentSession.getRefreshToken());
                  } catch (ApiException apiException) {
                     if (apiException.getStatusCode() == 401 || apiException.getStatusCode() == 403) {
                        seraphSession = null;
                        accessTokenAndExpiry = TuplesKt.to("", 0L);
                        SeraphAuthClient.INSTANCE.clearSession();
                        ChatUtil.sendMessage(EnumChatFormatting.RED + "Your Seraph session has ended, opening a browser to sign in again.");
                        DeviceLoginManager.INSTANCE.startLogin();
                     }

                     throw apiException;
                  }

                  return INSTANCE.applyTokenGrant(tokenGrant);
               } else {
                  DeviceLoginManager.INSTANCE.startLogin();
                  throw new ApiException(401, "You are not signed in. A browser has been opened to sign this game in.", null, 4, null);
               }
            });
            return accessTokenAndExpiry.getFirst();
         }

         accessToken = accessTokenAndExpiry.getFirst();
      }

      return accessToken;
   }

   @NotNull
   public final SeraphSession applyTokenGrant(@NotNull TokenGrant grant) {
      Object lock = sessionLock;
      synchronized (lock) {
         SeraphSession savedSession = SeraphAuthClient.INSTANCE.saveSession(grant.getRefreshToken(), grant.getSessionId());
         seraphSession = savedSession;
         accessTokenAndExpiry = TuplesKt.to(grant.getAccessToken(), System.currentTimeMillis() + grant.getExpiresIn() * 1000);
         return savedSession;
      }
   }

   @NotNull
   public final String getCachedAccessToken() {
      return accessTokenAndExpiry.getFirst();
   }

   @Nullable
   public final String getSeraphApiKey() {
      SeraphTokenPayload seraphTokenPayload = this.decodeTokenPayload(accessTokenAndExpiry.getFirst());
      if (seraphTokenPayload != null) {
         String seraphApiKey = seraphTokenPayload.getSeraphApiKey();
         if (seraphApiKey != null) {
            String apiKey = seraphApiKey;
            return (!StringsKt.isBlank(apiKey)) ? apiKey : null;
         }
      }

      return null;
   }

   @NotNull
   @SneakyThrows
   public final HttpURLConnection openBearerConnection(@NotNull String url, @NotNull String accessToken, @NotNull String method) {
      HttpURLConnection httpURLConnection = this.openConnection(new URL(url), false);
      httpURLConnection.setRequestProperty("Authorization", "Bearer " + accessToken);
      httpURLConnection.setRequestProperty("Accept", "application/json");
      httpURLConnection.setRequestMethod(method);
      return httpURLConnection;
   }

   public static HttpURLConnection openBearerConnection$default(ApiClient apiClient, String url, String accessToken, String method, int mask, Object unused) {
      if ((mask & 4) != 0) {
         method = "GET";
      }

      return apiClient.openBearerConnection(url, accessToken, method);
   }

   @NotNull
   public final Set<String> getMethodsWithBody() {
      return methodsWithBody;
   }

   @SneakyThrows
   private final <T> RequestResponse<T> request(String url, String method, Object body2, boolean authenticated, List<Pair<String, String>> headers) {
      String requestMethod = method.toUpperCase(Locale.ROOT);
      HttpURLConnection openedConnection;
      if (body2 != null && this.getMethodsWithBody().contains(requestMethod)) {
         HttpURLConnection bodyConnection = this.openConnection(new URL(url), authenticated);
         HttpURLConnection bodyRequest = bodyConnection;

         for (Object header : headers) {
            Pair pairx = (Pair)header;
            String headerName = (String)pairx.component1();
            String headerValue = (String)pairx.component2();
            bodyRequest.addRequestProperty(headerName, headerValue);
         }

         bodyRequest.setRequestMethod(requestMethod);
         bodyRequest.setDoOutput(true);
         bodyRequest.addRequestProperty("Content-Type", "application/json");
         bodyRequest.addRequestProperty("Accept", "application/json");
         HttpURLConnection writtenConnection = bodyConnection;
         OutputStream bodyStream = writtenConnection.getOutputStream();
         Throwable throwable = null;

         try {
            OutputStream outputStream = bodyStream;
            if (body2 instanceof String) {
               outputStream.write(((String)body2).getBytes(Charsets.UTF_8));
            } else {
               Json json = getJson();
               JvmStreamsKt.encodeToStream(
                  json,
                  (SerializationStrategy<? super T>)SerializersKt.noCompiledSerializer(
                     json.getSerializersModule(), Reflection.getOrCreateKotlinClass(Object.class)
                  ),
                  (T)body2,
                  outputStream
               );
            }
         } catch (Throwable writeError) {
            throwable = writeError;
            throw writeError;
         } finally {
            CloseableKt.closeFinally(bodyStream, throwable);
         }

         openedConnection = writtenConnection;
      } else {
         openedConnection = openRequestBridge(this, url, headers, authenticated, requestMethod);
      }

      HttpURLConnection httpURLConnection = openedConnection;

      RequestResponse requestResponse;
      try {
         String responseMessage = httpURLConnection.getResponseMessage();
         int responseCode = httpURLConnection.getResponseCode();
         InputStream inputStream = httpURLConnection.getInputStream();
         Throwable throwable = null;

         Object body;
         try {
            body = inputStream;
            Json json = ApiJson.getJson();
            SerializersModule serializersModule = json.getSerializersModule();
            Intrinsics.reifiedOperationMarker(6, "T");
            MagicApiIntrinsics.voidMagicApiCall("si.seraph.libs.kotlinx.serialization.serializer.withModule");
            body = JvmStreamsKt.decodeFromStream(json, SerializersKt.serializer(serializersModule, (KType)null), (InputStream)body);
         } catch (Throwable readError) {
            throwable = readError;
            throw readError;
         } finally {
            CloseableKt.closeFinally(inputStream, throwable);
         }

         requestResponse = new RequestResponse<>(responseCode, responseMessage, body);
      } catch (ApiException apiException) {
         throw apiException;
      } catch (Exception exception) {
         SeraphInitializer.getLogger().error("Network error with " + url + ": " + exception.getMessage());
         throw exception;
      } finally {
         ApiJson.drainResponse(openedConnection);
      }

      return requestResponse;
   }

   @NotNull
   @SneakyThrows
   public final RequestResponse<JsonObject> requestJson(
      @NotNull String url, @NotNull String method, @Nullable Object body2, @Nullable ScriptableObject scriptableObject
   ) {
      Object headerProperty = null;
      ArrayList scriptHeaders = new ArrayList();
      Object serializedBody = body2;
      if (scriptableObject != null) {
         Object[] ids = scriptableObject.getIds();
         int i = 0;

         for (int j = ids.length; i < j; i++) {
            Object headerId = ids[i];
            String headerKey = headerId.toString();
            headerProperty = ScriptableObject.getProperty(scriptableObject, headerKey);
            String headerText = headerProperty == null ? null : headerProperty.toString();

            if (headerText != null) {
               scriptHeaders.add(TuplesKt.to(headerKey, headerText));
            }
         }
      }

      if (body2 != null && (StringsKt.equals(method, "POST", true) || StringsKt.equals(method, "PUT", true))) {
         String bodyJson;
         if (body2 instanceof ScriptableObject) {
            bodyJson = new Gson().toJson(Context.jsToJava(body2, Map.class));
         } else if (body2 instanceof String) {
            bodyJson = (String)body2;
         } else {
            bodyJson = new Gson().toJson(body2);
         }

         serializedBody = bodyJson;
      }

      List headers = scriptHeaders;
      boolean authenticated = true;
      String requestMethod = method.toUpperCase(Locale.ROOT);
      HttpURLConnection openedConnection;
      if (serializedBody != null && this.getMethodsWithBody().contains(requestMethod)) {
         Object payload = serializedBody;
         HttpURLConnection httpURLConnection = this.openConnection(new URL(url), authenticated);
         HttpURLConnection bodyRequest = httpURLConnection;

         for (Object header : headers) {
            Pair pairx = (Pair)header;
            String headerName = (String)pairx.component1();
            String headerValue = (String)pairx.component2();
            bodyRequest.addRequestProperty(headerName, headerValue);
         }

         bodyRequest.setRequestMethod(requestMethod);
         bodyRequest.setDoOutput(true);
         bodyRequest.addRequestProperty("Content-Type", "application/json");
         bodyRequest.addRequestProperty("Accept", "application/json");
         OutputStream bodyStream = httpURLConnection.getOutputStream();
         Throwable throwable = null;

         try {
            OutputStream outputStream = bodyStream;
            if (payload instanceof String) {
               outputStream.write(((String)payload).getBytes(Charsets.UTF_8));
            } else {
               Json json = getJson();
               JvmStreamsKt.encodeToStream(
                  json,
                  (SerializationStrategy<? super Object>)SerializersKt.noCompiledSerializer(
                     json.getSerializersModule(), Reflection.getOrCreateKotlinClass(Object.class)
                  ),
                  payload,
                  outputStream
               );
            }
         } catch (Throwable writeError) {
            throwable = writeError;
            throw writeError;
         } finally {
            CloseableKt.closeFinally(bodyStream, throwable);
         }

         openedConnection = httpURLConnection;
      } else {
         openedConnection = openRequestBridge(this, url, headers, authenticated, requestMethod);
      }

      HttpURLConnection connection = openedConnection;

      RequestResponse requestResponse;
      try {
         String responseMessage = connection.getResponseMessage();
         int responseCode = connection.getResponseCode();
         InputStream inputStream = connection.getInputStream();
         Throwable throwable = null;

         Object body;
         try {
            body = inputStream;
            Json json = ApiJson.getJson();
            json.getSerializersModule();
            body = JvmStreamsKt.decodeFromStream(json, JsonObject.Companion.serializer(), (InputStream)body);
         } catch (Throwable readError) {
            throwable = readError;
            throw readError;
         } finally {
            CloseableKt.closeFinally(inputStream, throwable);
         }

         requestResponse = new RequestResponse<>(responseCode, responseMessage, body);
      } catch (ApiException apiException) {
         throw apiException;
      } catch (Exception exception) {
         SeraphInitializer.getLogger().error("Network error with " + url + ": " + exception.getMessage());
         throw exception;
      } finally {
         ApiJson.drainResponse(openedConnection);
      }

      return requestResponse;
   }

   @NotNull
   @SneakyThrows
   public final List<SeraphClientData> fetchClientData(@NotNull UUID uuid) {
      String url = "https://client.seraph.si/client/" + uuid;
      String method = "GET";
      boolean authenticated = true;
      List headers = CollectionsKt.emptyList();
      String requestMethod = method.toUpperCase(Locale.ROOT);
      HttpURLConnection httpURLConnection = openRequestBridge(this, url, headers, authenticated, requestMethod);

      RequestResponse requestResponse;
      try {
         String responseMessage = httpURLConnection.getResponseMessage();
         int responseCode = httpURLConnection.getResponseCode();
         InputStream inputStream = httpURLConnection.getInputStream();
         Throwable throwable = null;

         Object body;
         try {
            body = inputStream;
            Json json = ApiJson.getJson();
            json.getSerializersModule();
            body = JvmStreamsKt.decodeFromStream(json, new ArrayListSerializer<>(SeraphClientData.Companion.serializer()), (InputStream)body);
         } catch (Throwable readError) {
            throwable = readError;
            throw readError;
         } finally {
            CloseableKt.closeFinally(inputStream, throwable);
         }

         requestResponse = new RequestResponse<>(responseCode, responseMessage, body);
      } catch (ApiException apiException) {
         throw apiException;
      } catch (Exception exception) {
         SeraphInitializer.getLogger().error("Network error with " + url + ": " + exception.getMessage());
         throw exception;
      } finally {
         ApiJson.drainResponse(httpURLConnection);
      }

      return (List<SeraphClientData>)requestResponse.getBody();
   }

   @Nullable
   @SneakyThrows
   public final SeraphPingData fetchPingData(@NotNull UUID uuid) {
      String url = "https://stash.seraph.si/ping/today/" + uuid;
      String method = "GET";
      boolean authenticated = true;
      List headers = CollectionsKt.emptyList();
      String requestMethod = method.toUpperCase(Locale.ROOT);
      HttpURLConnection httpURLConnection = openRequestBridge(this, url, headers, authenticated, requestMethod);

      RequestResponse requestResponse;
      try {
         String responseMessage = httpURLConnection.getResponseMessage();
         int responseCode = httpURLConnection.getResponseCode();
         InputStream inputStream = httpURLConnection.getInputStream();
         Throwable throwable = null;

         Object body;
         try {
            body = inputStream;
            Json json = ApiJson.getJson();
            json.getSerializersModule();
            body = JvmStreamsKt.decodeFromStream(json, BuiltinSerializersKt.getNullable(SeraphPingData.Companion.serializer()), (InputStream)body);
         } catch (Throwable readError) {
            throwable = readError;
            throw readError;
         } finally {
            CloseableKt.closeFinally(inputStream, throwable);
         }

         requestResponse = new RequestResponse<>(responseCode, responseMessage, body);
      } catch (ApiException apiException) {
         throw apiException;
      } catch (Exception exception) {
         SeraphInitializer.getLogger().error("Network error with " + url + ": " + exception.getMessage());
         throw exception;
      } finally {
         ApiJson.drainResponse(httpURLConnection);
      }

      return (SeraphPingData)requestResponse.getBody();
   }

   @NotNull
   @SneakyThrows
   public final GuildResponse fetchGuild(@NotNull UUID uuid) {
      Object errorField = null;
      String url = "https://api.hypixel.net/v2/guild?player=" + uuid;
      String method = "GET";
      boolean authenticated = true;
      List headers = CollectionsKt.emptyList();
      String requestMethod = method.toUpperCase(Locale.ROOT);
      HttpURLConnection httpURLConnection = openRequestBridge(this, url, headers, authenticated, requestMethod);

      RequestResponse requestResponse;
      try {
         String responseMessage = httpURLConnection.getResponseMessage();
         int responseCode = httpURLConnection.getResponseCode();
         InputStream inputStream = httpURLConnection.getInputStream();
         Throwable throwable = null;

         Object body;
         try {
            body = inputStream;
            Json json = ApiJson.getJson();
            json.getSerializersModule();
            body = JvmStreamsKt.decodeFromStream(json, JsonObject.Companion.serializer(), (InputStream)body);
         } catch (Throwable readError) {
            throwable = readError;
            throw readError;
         } finally {
            CloseableKt.closeFinally(inputStream, throwable);
         }

         requestResponse = new RequestResponse<>(responseCode, responseMessage, body);
      } catch (ApiException apiException) {
         throw apiException;
      } catch (Exception exception) {
         SeraphInitializer.getLogger().error("Network error with " + url + ": " + exception.getMessage());
         throw exception;
      } finally {
         ApiJson.drainResponse(httpURLConnection);
      }

      JsonObject jsonObject = (JsonObject)requestResponse.getBody();
      if (requestResponse.getResponseCode() != 200) {
         Map mapBuilder = MapsKt.createMapBuilder();
         errorField = jsonObject.get("error");
         if (errorField != null) {
            JsonElement jsonElement = (JsonElement)errorField;
            errorField = mapBuilder.put("error", jsonElement);
         }

         errorField = jsonObject.get("cause");
         if (errorField != null) {
            JsonElement jsonElement = (JsonElement)errorField;
            mapBuilder.put("cause", jsonElement);
         }

         Map errorFields = MapsKt.build(mapBuilder);
         JsonObject guild = new JsonObject(errorFields);
         return new GuildResponse(guild);
      } else {
         JsonElement jsonElement = jsonObject == null ? null : jsonObject.get("guild");

         return jsonElement instanceof JsonObject
            ? new GuildResponse((JsonObject)jsonElement)
            : new GuildResponse(new JsonObject(MapsKt.emptyMap()));
      }
   }

   @NotNull
   @SneakyThrows
   public final HypixelData fetchPlayer(@NotNull UUID uuid) {
      Object errorField = null;
      String url = "https://api.hypixel.net/v2/player?uuid=" + uuid;
      String method = "GET";
      boolean authenticated = true;
      List headers = CollectionsKt.emptyList();
      String requestMethod = method.toUpperCase(Locale.ROOT);
      HttpURLConnection httpURLConnection = openRequestBridge(this, url, headers, authenticated, requestMethod);

      RequestResponse requestResponse;
      try {
         String responseMessage = httpURLConnection.getResponseMessage();
         int responseCode = httpURLConnection.getResponseCode();
         InputStream inputStream = httpURLConnection.getInputStream();
         Throwable throwable = null;

         Object body;
         try {
            body = inputStream;
            Json json = ApiJson.getJson();
            json.getSerializersModule();
            body = JvmStreamsKt.decodeFromStream(json, JsonObject.Companion.serializer(), (InputStream)body);
         } catch (Throwable readError) {
            throwable = readError;
            throw readError;
         } finally {
            CloseableKt.closeFinally(inputStream, throwable);
         }

         requestResponse = new RequestResponse<>(responseCode, responseMessage, body);
      } catch (ApiException apiException) {
         throw apiException;
      } catch (Exception exception) {
         SeraphInitializer.getLogger().error("Network error with " + url + ": " + exception.getMessage());
         throw exception;
      } finally {
         ApiJson.drainResponse(httpURLConnection);
      }

      JsonObject jsonObject = (JsonObject)requestResponse.getBody();
      if (requestResponse.getResponseCode() != 200) {
         Map mapBuilder = MapsKt.createMapBuilder();
         errorField = jsonObject.get("error");
         if (errorField != null) {
            JsonElement jsonElement = (JsonElement)errorField;
            errorField = mapBuilder.put("error", jsonElement);
         }

         errorField = jsonObject.get("cause");
         if (errorField != null) {
            JsonElement jsonElement = (JsonElement)errorField;
            mapBuilder.put("cause", jsonElement);
         }

         Map errorFields = MapsKt.build(mapBuilder);
         JsonObject player = new JsonObject(errorFields);
         return new HypixelData(player);
      } else {
         JsonElement jsonElement = jsonObject == null ? null : jsonObject.get("player");

         return jsonElement instanceof JsonObject
            ? new HypixelData((JsonObject)jsonElement)
            : new HypixelData(new JsonObject(MapsKt.emptyMap()));
      }
   }

   @NotNull
   @SneakyThrows
   public final List<CustomTagSchema> fetchCustomTags(@NotNull String url, @NotNull String name, @NotNull UUID id) {
      String sourceType = Seraph.INSTANCE.getGameModeInfo().getServerType() == null ? "MANUAL" : "GAME";

      Pair[] pairs = new Pair[]{TuplesKt.to("name", name), TuplesKt.to("id", id.toString()), TuplesKt.to("sources", sourceType)};
      Map values = MapsKt.mapOf(pairs);
      RenderResult renderResult = TemplateFormatter.INSTANCE.render(doubleBracePlaceholders(url), values);
      String renderedUrl = renderResult.component1();
      Set setx = renderResult.component2();
      URIBuilder uRIBuilder = new URIBuilder(renderedUrl);
      LinkedHashMap unusedValues = new LinkedHashMap();

      for (Entry valueEntry : (Iterable<Entry>)values.entrySet()) {
         String placeholderName = (String)valueEntry.getKey();
         if (!setx.contains(placeholderName)) {
            unusedValues.put(valueEntry.getKey(), valueEntry.getValue());
         }
      }

      Map queryParameters = unusedValues;

      for (Entry entry1 : (Iterable<Entry>)queryParameters.entrySet()) {
         String parameterName = (String)entry1.getKey();
         String parameterValue = (String)entry1.getValue();
         uRIBuilder.setParameter(parameterName, parameterValue);
      }

      String requestUrl = uRIBuilder.build().normalize().toString();
      String method = "GET";
      boolean authenticated = true;
      List headers = CollectionsKt.emptyList();
      String requestMethod = method.toUpperCase(Locale.ROOT);
      HttpURLConnection httpURLConnection = openRequestBridge(this, requestUrl, headers, authenticated, requestMethod);

      RequestResponse requestResponse;
      try {
         String responseMessage = httpURLConnection.getResponseMessage();
         int responseCode = httpURLConnection.getResponseCode();
         InputStream inputStream = httpURLConnection.getInputStream();
         Throwable throwable = null;

         Object body;
         try {
            body = inputStream;
            Json json = ApiJson.getJson();
            json.getSerializersModule();
            body = JvmStreamsKt.decodeFromStream(json, BuiltinSerializersKt.getNullable(CustomTagResponse.Companion.serializer()), (InputStream)body);
         } catch (Throwable readError) {
            throwable = readError;
            throw readError;
         } finally {
            CloseableKt.closeFinally(inputStream, throwable);
         }

         requestResponse = new RequestResponse<>(responseCode, responseMessage, body);
      } catch (ApiException apiException) {
         throw apiException;
      } catch (Exception exception) {
         SeraphInitializer.getLogger().error("Network error with " + requestUrl + ": " + exception.getMessage());
         throw exception;
      } finally {
         ApiJson.drainResponse(httpURLConnection);
      }

      CustomTagResponse customTagResponse = (CustomTagResponse)requestResponse.getBody();
      List tags = customTagResponse == null ? null : customTagResponse.getTags();

      return tags != null ? tags : CollectionsKt.emptyList();
   }

   @NotNull
   @SneakyThrows
   public final List<CustomTagSchema> fetchSeraphTags(@NotNull UUID id) {
      String url = this.getApiBaseUrl() + "/cubelify/blacklist/" + id;
      String method = "GET";
      boolean authenticated = true;
      List headers = CollectionsKt.emptyList();
      String requestMethod = method.toUpperCase(Locale.ROOT);
      HttpURLConnection httpURLConnection = openRequestBridge(this, url, headers, authenticated, requestMethod);

      RequestResponse requestResponse;
      try {
         String responseMessage = httpURLConnection.getResponseMessage();
         int responseCode = httpURLConnection.getResponseCode();
         InputStream inputStream = httpURLConnection.getInputStream();
         Throwable throwable = null;

         Object body;
         try {
            body = inputStream;
            Json json = ApiJson.getJson();
            json.getSerializersModule();
            body = JvmStreamsKt.decodeFromStream(json, BuiltinSerializersKt.getNullable(CustomTagResponse.Companion.serializer()), (InputStream)body);
         } catch (Throwable readError) {
            throwable = readError;
            throw readError;
         } finally {
            CloseableKt.closeFinally(inputStream, throwable);
         }

         requestResponse = new RequestResponse<>(responseCode, responseMessage, body);
      } catch (ApiException apiException) {
         throw apiException;
      } catch (Exception exception) {
         SeraphInitializer.getLogger().error("Network error with " + url + ": " + exception.getMessage());
         throw exception;
      } finally {
         ApiJson.drainResponse(httpURLConnection);
      }

      CustomTagResponse customTagResponse = (CustomTagResponse)requestResponse.getBody();
      List tags = customTagResponse == null ? null : customTagResponse.getTags();

      return tags != null ? tags : CollectionsKt.emptyList();
   }

   @NotNull
   @SneakyThrows
   public final PlayerUpdate fetchPlayerUpdate(@NotNull UUID id) {
      String url = "https://developer-api.seraph.si/player/" + id;
      String method = "GET";
      boolean authenticated = true;
      List headers = CollectionsKt.emptyList();
      String requestMethod = method.toUpperCase(Locale.ROOT);
      HttpURLConnection httpURLConnection = openRequestBridge(this, url, headers, authenticated, requestMethod);

      RequestResponse requestResponse;
      try {
         String responseMessage = httpURLConnection.getResponseMessage();
         int responseCode = httpURLConnection.getResponseCode();
         InputStream inputStream = httpURLConnection.getInputStream();
         Throwable throwable = null;

         Object body;
         try {
            body = inputStream;
            Json json = ApiJson.getJson();
            json.getSerializersModule();
            body = JvmStreamsKt.decodeFromStream(json, PlayerUpdate.Companion.serializer(), (InputStream)body);
         } catch (Throwable readError) {
            throwable = readError;
            throw readError;
         } finally {
            CloseableKt.closeFinally(inputStream, throwable);
         }

         requestResponse = new RequestResponse<>(responseCode, responseMessage, body);
      } catch (ApiException apiException) {
         throw apiException;
      } catch (Exception exception) {
         SeraphInitializer.getLogger().error("Network error with " + url + ": " + exception.getMessage());
         throw exception;
      } finally {
         ApiJson.drainResponse(httpURLConnection);
      }

      return (PlayerUpdate)requestResponse.getBody();
   }

   @Nullable
   @SneakyThrows
   public final Pair<String, UUID> resolveProfile(@NotNull String nameOrId) {
      String cacheKey = nameOrId.toLowerCase(Locale.ROOT);
      MojangResponse mojangResponse = cache.getIfPresent(cacheKey);
      if (mojangResponse != null) {
         String mojangResponseName = mojangResponse.getName();
         Uuid mojangResponseId = mojangResponse.getId();
         long leastSignificantBits = mojangResponseId.getLeastSignificantBits();
         long mostSignificantBits = mojangResponseId.getMostSignificantBits();
         return TuplesKt.to(mojangResponseName, new UUID(mostSignificantBits, leastSignificantBits));
      } else {
         String url = "https://mowojang.seraph.si/" + nameOrId;
         String method = "GET";
         boolean authenticated = true;
         List headers = CollectionsKt.emptyList();
         String requestMethod = method.toUpperCase(Locale.ROOT);
         HttpURLConnection httpURLConnection = openRequestBridge(this, url, headers, authenticated, requestMethod);

         RequestResponse requestResponse;
         try {
            String responseMessage = httpURLConnection.getResponseMessage();
            int responseCode = httpURLConnection.getResponseCode();
            InputStream inputStream = httpURLConnection.getInputStream();
            Throwable throwable = null;

            Object body;
            try {
               body = inputStream;
               Json json = ApiJson.getJson();
               json.getSerializersModule();
               body = JvmStreamsKt.decodeFromStream(json, BuiltinSerializersKt.getNullable(MojangResponse.Companion.serializer()), (InputStream)body);
            } catch (Throwable readError) {
               throwable = readError;
               throw readError;
            } finally {
               CloseableKt.closeFinally(inputStream, throwable);
            }

            requestResponse = new RequestResponse<>(responseCode, responseMessage, body);
         } catch (ApiException apiException) {
            throw apiException;
         } catch (Exception exception) {
            SeraphInitializer.getLogger().error("Network error with " + url + ": " + exception.getMessage());
            throw exception;
         } finally {
            ApiJson.drainResponse(httpURLConnection);
         }

         MojangResponse fetchedProfile = (MojangResponse)requestResponse.getBody();
         Pair pairx;
         if (fetchedProfile == null) {
            pairx = null;
         } else {
            MojangResponse profile = fetchedProfile;
            cache.put(cacheKey, profile);
            String profileName = profile.getName();
            Uuid uuid = profile.getId();
            long leastSignificantBits = uuid.getLeastSignificantBits();
            long mostSignificantBits = uuid.getMostSignificantBits();
            pairx = TuplesKt.to(profileName, new UUID(mostSignificantBits, leastSignificantBits));
         }

         return pairx;
      }
   }

   @SneakyThrows
   public final boolean hasOptifineCape(@NotNull String name) {
      Object ignored = null;
      HttpURLConnection httpURLConnection = openRequest$default(this, "http://s.optifine.net/capes/" + name + ".png", null, false, null, 14, null);

      boolean hasCape;
      try {
         boolean isOk = httpURLConnection.getResponseCode() == 200;

         hasCape = isOk;
      } finally {
         ApiJson.drainResponse(httpURLConnection);
      }

      return hasCape;
   }

   @SneakyThrows
   private final void ensureSuccess(HttpURLConnection httpURLConnection) {
      try {
         int responseCode = httpURLConnection.getResponseCode();
         boolean isSuccessful;
         if (200 <= responseCode) {
            if (responseCode < 300) {
               isSuccessful = true;
            } else {
               isSuccessful = false;
            }
         } else {
            isSuccessful = false;
         }

         if (!isSuccessful) {
            int statusCode = httpURLConnection.getResponseCode();

            Object result;
            try {
               InputStream inputStream = httpURLConnection.getErrorStream();
               Throwable throwable = null;

               Object errorBody;
               try {
                  errorBody = inputStream;
                  Json json = ApiJson.getJson();
                  json.getSerializersModule();
                  errorBody = JvmStreamsKt.decodeFromStream(json, SeraphError.Companion.serializer(), (InputStream)errorBody);
               } catch (Throwable parseError) {
                  throwable = parseError;
                  throw parseError;
               } finally {
                  CloseableKt.closeFinally(inputStream, throwable);
               }

               result = KotlinInterop.constructResult(((SeraphError)errorBody).getCause());
            } catch (Throwable throwable) {
               result = KotlinInterop.constructResult(ResultKt.createFailure(throwable));
            }

            int errorStatus;
            Object causeCandidate;
            if (!KotlinInterop.isFailureResult(result)) {
               causeCandidate = result;
               errorStatus = statusCode;
            } else {
               causeCandidate = null;
               errorStatus = statusCode;
            }

            String errorCause = (String)causeCandidate;
            Object defaultConstructorMarker = null;
            byte defaultsMask = 4;
            Object requestUrl = null;
            String message = errorCause;
            throw new ApiException(errorStatus, message, (String)requestUrl, defaultsMask, (DefaultConstructorMarker)defaultConstructorMarker);
         }
      } finally {
         ApiJson.drainResponse(httpURLConnection);
      }
   }

   @SneakyThrows
   public final void reportPlayer(@NotNull UUID id, @NotNull String reportType, @Nullable String reason) {
      CharSequence reasonText = reason;
      if (!(reasonText != null && !StringsKt.isBlank(reasonText))) {
         throw new ApiException(400, "a report needs a reason, and stays pending until you post evidence for staff to review", null, 4, null);
      } else {
         JsonObjectBuilder jsonObjectBuilder = new JsonObjectBuilder();
         JsonElementBuildersKt.put(jsonObjectBuilder, "uuid", id.toString());
         JsonElementBuildersKt.put(jsonObjectBuilder, "report_type", reportType);
         JsonElementBuildersKt.put(jsonObjectBuilder, "reason", reason);
         JsonObject reportJson = jsonObjectBuilder.build();
         String url = this.getApiBaseUrl() + "/addsniper";
         JsonObject jsonObject = reportJson;
         List headers = CollectionsKt.emptyList();
         boolean authenticated = true;
         String method = "POST";
         HttpURLConnection httpURLConnection = this.openConnection(new URL(url), authenticated);
         HttpURLConnection request = httpURLConnection;

         for (Object header : headers) {
            Pair pairx = (Pair)header;
            String headerName = (String)pairx.component1();
            String headerValue = (String)pairx.component2();
            request.addRequestProperty(headerName, headerValue);
         }

         request.setRequestMethod(method);
         request.setDoOutput(true);
         request.addRequestProperty("Content-Type", "application/json");
         request.addRequestProperty("Accept", "application/json");
         OutputStream bodyStream = httpURLConnection.getOutputStream();
         Throwable closeCause = null;

         try {
            OutputStream outputStream = bodyStream;
            if ((Object)jsonObject instanceof String) {
               outputStream.write(((String)(Object)jsonObject).getBytes(Charsets.UTF_8));
            } else {
               Json json = getJson();
               json.getSerializersModule();
               JvmStreamsKt.encodeToStream(json, JsonObject.Companion.serializer(), jsonObject, outputStream);
            }
         } catch (Throwable throwable) {
            closeCause = throwable;
            throw throwable;
         } finally {
            CloseableKt.closeFinally(bodyStream, closeCause);
         }

         this.ensureSuccess(httpURLConnection);
      }
   }

   public final void safelistPlayer(@NotNull UUID id) {
      this.ensureSuccess(openRequest$default(this, this.getApiBaseUrl() + "/safelist/" + id, null, false, null, 14, null));
   }

   @NotNull
   @SneakyThrows
   public final Map<UUID, SeraphBlacklistData> fetchBlacklistBulk(@NotNull List<UUID> ids) {
      Map blacklistById;
      if (ids.isEmpty()) {
         return MapsKt.emptyMap();
      } else {
         JsonObjectBuilder jsonObjectBuilder = new JsonObjectBuilder();
         JsonElementBuildersKt.putJsonArray(jsonObjectBuilder, "uuids", putJsonArrayScope -> {
            for (Object uuidElement : ids) {
               UUID uUID = (UUID)uuidElement;
               JsonElementBuildersKt.add(putJsonArrayScope, uUID.toString());
            }

            return Unit.INSTANCE;
         });
         JsonObject jsonObject = jsonObjectBuilder.build();
         String url = this.getApiBaseUrl() + "/mod/blacklist/bulk";
         JsonObject requestBody = jsonObject;
         List headers = CollectionsKt.emptyList();
         boolean authenticated = true;
         String method = "POST";
         HttpURLConnection connection = this.openConnection(new URL(url), authenticated);
         HttpURLConnection request = connection;

         for (Object header : headers) {
            Pair pairx = (Pair)header;
            String headerName = (String)pairx.component1();
            String headerValue = (String)pairx.component2();
            request.addRequestProperty(headerName, headerValue);
         }

         request.setRequestMethod(method);
         request.setDoOutput(true);
         request.addRequestProperty("Content-Type", "application/json");
         request.addRequestProperty("Accept", "application/json");
         OutputStream bodyStream = connection.getOutputStream();
         Throwable closeCause = null;

         try {
            OutputStream outputStream = bodyStream;
            if ((Object)requestBody instanceof String) {
               outputStream.write(((String)(Object)requestBody).getBytes(Charsets.UTF_8));
            } else {
               Json json = getJson();
               json.getSerializersModule();
               JvmStreamsKt.encodeToStream(json, JsonObject.Companion.serializer(), requestBody, outputStream);
            }
         } catch (Throwable writeError) {
            closeCause = writeError;
            throw writeError;
         } finally {
            CloseableKt.closeFinally(bodyStream, closeCause);
         }

         HttpURLConnection httpURLConnection = connection;

         try {
            int responseCode = httpURLConnection.getResponseCode();
            boolean isSuccessful;
            if (200 <= responseCode) {
               if (responseCode < 300) {
                  isSuccessful = true;
               } else {
                  isSuccessful = false;
               }
            } else {
               isSuccessful = false;
            }

            if (!isSuccessful) {
               Object result;
               try {
                  InputStream errorStream = httpURLConnection.getErrorStream();
                  Throwable errorCloseCause = null;

                  Object errorBody;
                  try {
                     errorBody = errorStream;
                     Json json = ApiJson.getJson();
                     json.getSerializersModule();
                     errorBody = JvmStreamsKt.decodeFromStream(json, SeraphError.Companion.serializer(), (InputStream)errorBody);
                  } catch (Throwable errorReadError) {
                     errorCloseCause = errorReadError;
                     throw errorReadError;
                  } finally {
                     CloseableKt.closeFinally(errorStream, errorCloseCause);
                  }

                  result = KotlinInterop.constructResult(((SeraphError)errorBody).getCause());
               } catch (Throwable errorParseFailure) {
                  result = KotlinInterop.constructResult(ResultKt.createFailure(errorParseFailure));
               }

               Object errorCause = KotlinInterop.getOrNull(result);

               url = (String)errorCause;
               throw new ApiException(httpURLConnection.getResponseCode(), url, null, 4, null);
            }

            InputStream inputStream = httpURLConnection.getInputStream();
            SeraphBulkBlacklistResponse response;
            Throwable responseCloseCause = null;

            try {
               InputStream responseStream = inputStream;
               Json json = ApiJson.getJson();
               json.getSerializersModule();
               response = JvmStreamsKt.decodeFromStream(json, SeraphBulkBlacklistResponse.Companion.serializer(), responseStream);
            } catch (Throwable throwable) {
               responseCloseCause = throwable;
               throw throwable;
            } finally {
               CloseableKt.closeFinally(inputStream, responseCloseCause);
            }

            Map results = response.getResults();
            ArrayList parsedEntries = new ArrayList();

            for (Entry resultEntry : (Iterable<Entry>)results.entrySet()) {
               String uuidString = (String)resultEntry.getKey();
               SeraphBlacklistData seraphBlacklistData = (SeraphBlacklistData)resultEntry.getValue();

               Object result;
               try {
                  result = KotlinInterop.constructResult(UUID.fromString(uuidString));
               } catch (Throwable uuidParseError) {
                  result = KotlinInterop.constructResult(ResultKt.createFailure(uuidParseError));
               }

               Object parsedUuid = KotlinInterop.getOrNull(result);

               UUID uUID = (UUID)parsedUuid;
               Pair parsedEntry;
               if ((UUID)parsedUuid == null) {
                  parsedEntry = null;
               } else {
                  result = uUID;
                  parsedEntry = TuplesKt.to(result, seraphBlacklistData);
               }

               if (parsedEntry != null) {
                  parsedEntries.add(parsedEntry);
               }
            }

            Map entriesById = MapsKt.toMap(parsedEntries);
            blacklistById = entriesById;
         } finally {
            ApiJson.drainResponse(connection);
         }

         return blacklistById;
      }
   }

   @Nullable
   public final SeraphTokenPayload decodeTokenPayload(@NotNull String token) {
      try {
         if (StringsKt.isBlank(token)) {
            return null;
         } else {
            CharSequence tokenText = token;
            String[] delimiters = new String[]{"."};
            List segments = KotlinDefaults.split(tokenText, delimiters, false, 0, 6, null);
            if (segments.size() < 2) {
               return null;
            } else {
               Decoder decoder = Base64.getUrlDecoder();
               byte[] payloadBytes = decoder.decode((String)segments.get(1));
               String payloadJson = new String(payloadBytes, Charsets.UTF_8);
               Json jsonFormat = json;
               jsonFormat.getSerializersModule();
               return jsonFormat.decodeFromString(SeraphTokenPayload.Companion.serializer(), payloadJson);
            }
         }
      } catch (Exception exception) {
         return null;
      }
   }

   private static final String doubleBracePlaceholders(String template) {
      String placeholderPattern = "(?<!\\{)\\{([^{}]+)\\}(?!\\})";
      Regex rege = new Regex(placeholderPattern);
      CharSequence input = template;
      Function1 replacer = it -> "{{" + ((MatchResult)it).getGroupValues().get(1) + "}}";
      return rege.replace(input, replacer);
   }

   public static final HttpURLConnection openRequestBridge(ApiClient apiClient, String url, List headers, boolean authenticated, String method) {
      return apiClient.openRequest(url, headers, authenticated, method);
   }

   public static final Json getJson() {
      return json;
   }

   static {
      String[] bodyMethodNames = new String[]{"POST", "PUT"};
      methodsWithBody = SetsKt.setOf(bodyMethodNames);
   }
}
