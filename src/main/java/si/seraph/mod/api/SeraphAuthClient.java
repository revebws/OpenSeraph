package si.seraph.mod.api;

import java.io.BufferedWriter;
import java.io.Closeable;
import java.io.InputStream;
import java.io.OutputStream;
import java.io.OutputStreamWriter;
import java.io.Writer;
import java.net.HttpURLConnection;
import java.net.InetAddress;
import java.net.URL;
import java.nio.charset.Charset;
import java.nio.file.Files;
import java.nio.file.LinkOption;
import java.nio.file.OpenOption;
import java.nio.file.Path;
import java.util.Arrays;
import java.util.List;

import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.io.CloseableKt;
import kotlin.io.path.PathsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import kotlin.text.StringsKt;
import kotlinx.serialization.json.Json;
import kotlinx.serialization.json.JsonElementBuildersKt;
import kotlinx.serialization.json.JsonObject;
import kotlinx.serialization.json.JsonObjectBuilder;
import kotlinx.serialization.json.JvmStreamsKt;
import lombok.SneakyThrows;
import org.apache.logging.log4j.Logger;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import si.seraph.mod.SeraphInitializer;
import si.seraph.mod.util.JsonFileStore;
import si.seraph.mod.util.KotlinInterop;

public final class SeraphAuthClient {
   @NotNull
   public static final SeraphAuthClient INSTANCE = new SeraphAuthClient();
   @NotNull
   public static final String CLIENT_ID = "seraph-mod";
   public static final int SESSION_VERSION = 4;

   private SeraphAuthClient() {
   }

   public final <T> T withTokenLock(@NotNull Function0<? extends T> block) {
      return (T)JsonFileStore.withFileLock$default(JsonFileStore.INSTANCE, "token", 0L, block, 2, null);
   }

   @Nullable
   public final SeraphSession getSeraphSession() {
      return this.withTokenLock(() -> {
         JsonFileStore jsonFileStore = JsonFileStore.INSTANCE;
         String fileName = "token";
         Path path = jsonFileStore.getPath().resolve(fileName + ".json");
         LinkOption[] linkOptions = new LinkOption[0];
         Object result;
         if (!Files.exists(path, Arrays.copyOf(linkOptions, linkOptions.length))) {
            result = KotlinInterop.constructResult(null);
         } else {
            Object loaded;
            try {
               loaded = PathsKt.readText(path, Charsets.UTF_8);
               Json json = jsonFileStore.getJson();
               json.getSerializersModule();
               loaded = KotlinInterop.constructResult(json.decodeFromString(SeraphSession.Companion.serializer(), (String)loaded));
            } catch (Exception exception) {
               Logger logger = SeraphInitializer.getLogger();
               Object[] logArguments = new Object[]{path, exception};
               logger.error("Failed to load file {}", logArguments);
               loaded = KotlinInterop.constructResult(ResultKt.createFailure(exception));
            }

            result = loaded;
         }

         SeraphSession seraphSession = (SeraphSession)(KotlinInterop.getOrNull(result));
         SeraphSession usableSession;
         if (seraphSession != null) {
            if (!StringsKt.isBlank(seraphSession.getRefreshToken())) {
               usableSession = seraphSession;
            } else {
               usableSession = null;
            }
         } else {
            usableSession = null;
         }

         return usableSession;
      });
   }

   @Nullable
   public final SeraphSession latestSession(@Nullable SeraphSession seraphSession) {
      SeraphSession storedSession = this.getSeraphSession();
      return storedSession != null ? storedSession : seraphSession;
   }

   @NotNull
   public final SeraphSession saveSession(@NotNull String refreshToken, @NotNull String sessionId) {
      return this.withTokenLock(() -> {
         SeraphSession seraphSession = new SeraphSession(4, "seraph-mod", refreshToken, sessionId);
         JsonFileStore jsonFileStore = JsonFileStore.INSTANCE;
         String fileName = "token";
         SeraphSession sessionToSave = seraphSession;
         Path path = jsonFileStore.getPath().resolve(fileName + ".json");

         try {
            OpenOption[] openOptions = new OpenOption[0];
            OutputStream outputStream = Files.newOutputStream(path, Arrays.copyOf(openOptions, openOptions.length));
            Charset charset = Charsets.UTF_8;
            Writer writer = new OutputStreamWriter(outputStream, charset);
            short bufferSize = 8192;
            BufferedWriter bufferedWriter = writer instanceof BufferedWriter
               ? (BufferedWriter)writer
               : new BufferedWriter(writer, bufferSize);

            BufferedWriter openWriter = bufferedWriter;
            Throwable closeCause = null;

            try {
               BufferedWriter output = openWriter;
               Json json = JsonFileStore.INSTANCE.getJson();
               json.getSerializersModule();
               output.write(json.encodeToString(SeraphSession.Companion.serializer(), sessionToSave));
            } catch (Throwable throwable) {
               closeCause = throwable;
               throw throwable;
            } finally {
               CloseableKt.closeFinally(openWriter, closeCause);
            }

            KotlinInterop.constructResult(Unit.INSTANCE);
         } catch (Exception exception) {
            Logger logger = SeraphInitializer.getLogger();
            Object[] logArguments = new Object[]{path, exception};
            logger.error("Failed to save file {}", logArguments);
            KotlinInterop.constructResult(ResultKt.createFailure(exception));
         }

         return seraphSession;
      });
   }

   public final void clearSession() {
      this.withTokenLock(() -> {
         JsonFileStore jsonFileStore = JsonFileStore.INSTANCE;
         String fileName = "token";
         Logger logger = null;
         SeraphSession seraphSession = new SeraphSession(0, null, null, null, 15, null);
         Path path = jsonFileStore.getPath().resolve(fileName + ".json");

         Object value;
         try {
            OpenOption[] openOptions = new OpenOption[0];
            value = Files.newOutputStream(path, Arrays.copyOf(openOptions, openOptions.length));
            Charset charset = Charsets.UTF_8;
            Writer writer = new OutputStreamWriter((OutputStream)value, charset);
            short bufferSize = 8192;
            BufferedWriter bufferedWriter = writer instanceof BufferedWriter
               ? (BufferedWriter)writer
               : new BufferedWriter(writer, bufferSize);

            value = bufferedWriter;
            Throwable closeCause = null;

            try {
               BufferedWriter output = (BufferedWriter)value;
               Json json = JsonFileStore.INSTANCE.getJson();
               json.getSerializersModule();
               output.write(json.encodeToString(SeraphSession.Companion.serializer(), seraphSession));
            } catch (Throwable throwable) {
               closeCause = throwable;
               throw throwable;
            } finally {
               CloseableKt.closeFinally((Closeable)value, closeCause);
            }

            value = KotlinInterop.constructResult(Unit.INSTANCE);
         } catch (Exception exception) {
            logger = SeraphInitializer.getLogger();
            Object[] logArguments = new Object[]{path, exception};
            logger.error("Failed to save file {}", logArguments);
            Object failure = KotlinInterop.constructResult(ResultKt.createFailure(exception));
            return KotlinInterop.boxResult(failure);
         }

         return KotlinInterop.boxResult(value);
      });
   }

   public final boolean isAuthFailure(@Nullable Throwable throwable) {
      boolean isRejected;
      if (throwable == null) {
         isRejected = false;
      } else if (throwable instanceof ApiException) {
         if (((ApiException)throwable).getStatusCode() != 401 && ((ApiException)throwable).getStatusCode() != 403) {
            isRejected = false;
         } else {
            isRejected = true;
         }
      } else {
         Throwable cause = throwable.getCause();
         SeraphAuthClient seraphAuthClient;
         Throwable nextCause;
         if (cause == null) {
            nextCause = null;
            seraphAuthClient = this;
         } else {
            Throwable distinctCause = cause;
            if (!(distinctCause != throwable)) {
               nextCause = null;
               seraphAuthClient = this;
            } else {
               nextCause = distinctCause;
               seraphAuthClient = this;
            }
         }

         isRejected = seraphAuthClient.isAuthFailure(nextCause);
      }

      return isRejected;
   }

   @NotNull
   public final TokenGrant refreshTokens(@NotNull String refreshToken) {
      JsonObjectBuilder jsonObjectBuilder = new JsonObjectBuilder();
      JsonElementBuildersKt.put(jsonObjectBuilder, "grant_type", "refresh_token");
      JsonElementBuildersKt.put(jsonObjectBuilder, "client_id", "seraph-mod");
      JsonElementBuildersKt.put(jsonObjectBuilder, "refresh_token", refreshToken);
      JsonElementBuildersKt.put(jsonObjectBuilder, "device_label", INSTANCE.getDeviceLabel());
      return this.requestToken(jsonObjectBuilder.build());
   }

   @NotNull
   @SneakyThrows
   public final DeviceAuthorisation getDeviceAuthorisation() {
      Object parsedBody;
      JsonObjectBuilder jsonObjectBuilder = new JsonObjectBuilder();
      JsonElementBuildersKt.put(jsonObjectBuilder, "client_id", "seraph-mod");
      JsonElementBuildersKt.put(jsonObjectBuilder, "device_label", INSTANCE.getDeviceLabel());
      Object ignored = null;
      JsonObject jsonObject = jsonObjectBuilder.build();
      ApiClient apiClient = ApiClient.INSTANCE;
      String url = "https://auth.seraph.si/v4/oauth/device";
      JsonObject requestBody = jsonObject;
      boolean authenticated = false;
      List headers = CollectionsKt.emptyList();
      String method = "POST";
      HttpURLConnection httpURLConnection = apiClient.openConnection(new URL(url), authenticated);
      HttpURLConnection request = httpURLConnection;

      for (Object header : headers) {
         Pair headerPair = (Pair)header;
         String headerName = (String)headerPair.component1();
         String headerValue = (String)headerPair.component2();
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
         if ((Object)requestBody instanceof String) {
            outputStream.write(((String)(Object)requestBody).getBytes(Charsets.UTF_8));
         } else {
            Json json = ApiClient.getJson();
            json.getSerializersModule();
            JvmStreamsKt.encodeToStream(json, JsonObject.Companion.serializer(), requestBody, outputStream);
         }
      } catch (Throwable writeError) {
         closeCause = writeError;
         throw writeError;
      } finally {
         CloseableKt.closeFinally(bodyStream, closeCause);
      }

      if (httpURLConnection.getResponseCode() != 200) {
         InputStream errorStream = httpURLConnection.getErrorStream();
         SeraphOAuthError oauthError;
         Throwable errorCloseCause = null;

         try {
            InputStream inputStream = errorStream;
            Json json = ApiJson.getJson();
            json.getSerializersModule();
            oauthError = JvmStreamsKt.decodeFromStream(json, SeraphOAuthError.Companion.serializer(), inputStream);
         } catch (Throwable throwable) {
            errorCloseCause = throwable;
            throw throwable;
         } finally {
            CloseableKt.closeFinally(errorStream, errorCloseCause);
         }

         String errorMessage = this.describeError(oauthError);
         ApiJson.drainResponse(httpURLConnection);
         throw new ApiException(httpURLConnection.getResponseCode(), errorMessage, null, 4, null);
      } else {
         InputStream inputStream = httpURLConnection.getInputStream();
         Throwable responseCloseCause = null;

         try {
            InputStream responseStream = inputStream;
            Json json = ApiJson.getJson();
            json.getSerializersModule();
            parsedBody = JvmStreamsKt.decodeFromStream(json, DeviceAuthorisation.Companion.serializer(), responseStream);
         } catch (Throwable readError) {
            responseCloseCause = readError;
            throw readError;
         } finally {
            CloseableKt.closeFinally(inputStream, responseCloseCause);
         }

         return (DeviceAuthorisation)parsedBody;
      }
   }

   @NotNull
   @SneakyThrows
   public final DevicePollResult pollDeviceToken(@NotNull String deviceCode) {
      Object parsedGrant;
      Object value;
      JsonObjectBuilder jsonObjectBuilder = new JsonObjectBuilder();
      JsonElementBuildersKt.put(jsonObjectBuilder, "grant_type", "urn:ietf:params:oauth:grant-type:device_code");
      JsonElementBuildersKt.put(jsonObjectBuilder, "client_id", "seraph-mod");
      JsonElementBuildersKt.put(jsonObjectBuilder, "device_code", deviceCode);
      JsonObject jsonObject = jsonObjectBuilder.build();
      ApiClient apiClient = ApiClient.INSTANCE;
      String url = "https://auth.seraph.si/v4/oauth/token";
      JsonObject requestBody = jsonObject;
      boolean authenticated = false;
      List headers = CollectionsKt.emptyList();
      String method = "POST";
      HttpURLConnection connection = apiClient.openConnection(new URL(url), authenticated);
      HttpURLConnection request = connection;

      for (Object header : headers) {
         Pair headerPair = (Pair)header;
         String headerName = (String)headerPair.component1();
         String headerValue = (String)headerPair.component2();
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
            Json json = ApiClient.getJson();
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
      if (connection.getResponseCode() == 200) {
         InputStream inputStream = connection.getInputStream();
         Throwable responseCloseCause = null;

         try {
            InputStream responseStream = inputStream;
            Json json = ApiJson.getJson();
            json.getSerializersModule();
            parsedGrant = JvmStreamsKt.decodeFromStream(json, TokenGrant.Companion.serializer(), responseStream);
         } catch (Throwable throwable) {
            responseCloseCause = throwable;
            throw throwable;
         } finally {
            CloseableKt.closeFinally(inputStream, responseCloseCause);
         }

         TokenGrant tokenGrant = (TokenGrant)parsedGrant;
         return new Granted(tokenGrant);
      } else {
         Object result;
         try {
            InputStream inputStream = httpURLConnection.getErrorStream();
            Throwable errorCloseCause = null;

            try {
               InputStream errorStream = inputStream;
               Json json = ApiJson.getJson();
               json.getSerializersModule();
               value = JvmStreamsKt.decodeFromStream(json, SeraphOAuthError.Companion.serializer(), errorStream);
            } catch (Throwable errorReadError) {
               errorCloseCause = errorReadError;
               throw errorReadError;
            } finally {
               CloseableKt.closeFinally(inputStream, errorCloseCause);
            }

            result = KotlinInterop.constructResult((SeraphOAuthError)value);
         } catch (Throwable errorParseFailure) {
            result = KotlinInterop.constructResult(ResultKt.createFailure(errorParseFailure));
         }

         SeraphOAuthError unknownError = new SeraphOAuthError(null, null, 3, null);
         SeraphOAuthError seraphOAuthError = (SeraphOAuthError)(KotlinInterop.isFailureResult(result) ? unknownError : result);
         ApiJson.drainResponse(connection);
         return this.toPollResult(seraphOAuthError);
      }
   }

   @NotNull
   public final DevicePollResult toPollResult(@NotNull SeraphOAuthError failure) {
      String error = failure.getError();
      DevicePollResult devicePollResult;
      if (Intrinsics.areEqual(error, "authorization_pending")) {
         devicePollResult = DevicePollPending.INSTANCE;
      } else if (Intrinsics.areEqual(error, "slow_down")) {
         devicePollResult = DevicePollSlowDown.INSTANCE;
      } else {
         devicePollResult = new Failed(this.describeError(failure));
      }

      return devicePollResult;
   }

   @SneakyThrows
   public final void revokeToken(@NotNull String refreshToken) {
      JsonObjectBuilder jsonObjectBuilder = new JsonObjectBuilder();
      JsonElementBuildersKt.put(jsonObjectBuilder, "token", refreshToken);
      JsonElementBuildersKt.put(jsonObjectBuilder, "token_type_hint", "refresh_token");
      JsonObject jsonObject = jsonObjectBuilder.build();
      ApiClient apiClient = ApiClient.INSTANCE;
      String url = "https://auth.seraph.si/v4/oauth/revoke";
      JsonObject requestBody = jsonObject;
      boolean authenticated = false;
      List headers = CollectionsKt.emptyList();
      String method = "POST";
      HttpURLConnection httpURLConnection = apiClient.openConnection(new URL(url), authenticated);
      HttpURLConnection request = httpURLConnection;

      for (Object header : headers) {
         Pair headerPair = (Pair)header;
         String headerName = (String)headerPair.component1();
         String headerValue = (String)headerPair.component2();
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
         if ((Object)requestBody instanceof String) {
            outputStream.write(((String)(Object)requestBody).getBytes(Charsets.UTF_8));
         } else {
            Json json = ApiClient.getJson();
            json.getSerializersModule();
            JvmStreamsKt.encodeToStream(json, JsonObject.Companion.serializer(), requestBody, outputStream);
         }
      } catch (Throwable throwable) {
         closeCause = throwable;
         throw throwable;
      } finally {
         CloseableKt.closeFinally(bodyStream, closeCause);
      }

      ApiJson.drainResponse(httpURLConnection);
   }

   @NotNull
   @SneakyThrows
   public final List<SeraphSessionSummary> listSessions(@NotNull String accessToken) {
      HttpURLConnection httpURLConnection = ApiClient.openBearerConnection$default(ApiClient.INSTANCE, "https://auth.seraph.si/v4/sessions", accessToken, null, 4, null);
      if (httpURLConnection.getResponseCode() != 200) {
         InputStream errorStream = httpURLConnection.getErrorStream();
         Throwable throwable = null;

         Object failure;
         try {
            failure = errorStream;
            Json json = ApiJson.getJson();
            json.getSerializersModule();
            failure = JvmStreamsKt.decodeFromStream(json, SeraphOAuthError.Companion.serializer(), (InputStream)failure);
         } catch (Throwable parseError) {
            throwable = parseError;
            throw parseError;
         } finally {
            CloseableKt.closeFinally(errorStream, throwable);
         }

         String errorMessage = this.describeError((SeraphOAuthError)failure);
         ApiJson.drainResponse(httpURLConnection);
         throw new ApiException(httpURLConnection.getResponseCode(), errorMessage, null, 4, null);
      } else {
         InputStream inputStream = httpURLConnection.getInputStream();
         Throwable throwable = null;

         Object listing;
         try {
            listing = inputStream;
            Json json = ApiJson.getJson();
            json.getSerializersModule();
            listing = JvmStreamsKt.decodeFromStream(json, SessionListing.Companion.serializer(), (InputStream)listing);
         } catch (Throwable readError) {
            throwable = readError;
            throw readError;
         } finally {
            CloseableKt.closeFinally(inputStream, throwable);
         }

         return ((SessionListing)listing).getSessions();
      }
   }

   @SneakyThrows
   public final void signOutOtherSessions(@NotNull String accessToken) {
      HttpURLConnection httpURLConnection = ApiClient.INSTANCE.openBearerConnection("https://auth.seraph.si/v4/sessions?keep_current=true", accessToken, "DELETE");
      int responseCode = httpURLConnection.getResponseCode();
      ApiJson.drainResponse(httpURLConnection);
      if (responseCode != 200) {
         throw new ApiException(responseCode, "The other devices could not be signed out", null, 4, null);
      }
   }

   @NotNull
   public final String getDeviceLabel() {
      Object result;
      try {
         result = KotlinInterop.constructResult(InetAddress.getLocalHost().getHostName());
      } catch (Throwable throwable) {
         result = KotlinInterop.constructResult(ResultKt.createFailure(throwable));
      }

      String hostName = (String)(KotlinInterop.getOrNull(result));
      if (hostName != null) {
         String usableHostName = (!StringsKt.isBlank(hostName)) ? hostName : null;

         if (usableHostName != null) {
            return StringsKt.take(StringsKt.trim(usableHostName).toString(), 64);
         }
      }

      String fallbackName = System.getenv("COMPUTERNAME");
      String deviceName;
      if (fallbackName != null) {
         deviceName = fallbackName;
      } else {
         fallbackName = System.getProperty("user.name");
         if (fallbackName != null) {
            deviceName = fallbackName;
         } else {
            deviceName = "Minecraft";
         }
      }

      return StringsKt.take(StringsKt.trim(deviceName).toString(), 64);
   }

   @SneakyThrows
   private final TokenGrant requestToken(JsonObject jsonObject) {
      Object value;
      Object parsedGrant;
      Object ignored = null;
      ApiClient apiClient = ApiClient.INSTANCE;
      String url = "https://auth.seraph.si/v4/oauth/token";
      boolean authenticated = false;
      List headers = CollectionsKt.emptyList();
      String method = "POST";
      HttpURLConnection connection = apiClient.openConnection(new URL(url), authenticated);
      HttpURLConnection request = connection;

      for (Object header : headers) {
         Pair headerPair = (Pair)header;
         String headerName = (String)headerPair.component1();
         String headerValue = (String)headerPair.component2();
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
         if ((Object)jsonObject instanceof String) {
            outputStream.write(((String)(Object)jsonObject).getBytes(Charsets.UTF_8));
         } else {
            Json json = ApiClient.getJson();
            json.getSerializersModule();
            JvmStreamsKt.encodeToStream(json, JsonObject.Companion.serializer(), jsonObject, outputStream);
         }
      } catch (Throwable writeError) {
         closeCause = writeError;
         throw writeError;
      } finally {
         CloseableKt.closeFinally(bodyStream, closeCause);
      }

      HttpURLConnection httpURLConnection = connection;
      if (connection.getResponseCode() != 200) {
         Object result;
         try {
            InputStream errorStream = httpURLConnection.getErrorStream();
            Throwable errorCloseCause = null;

            try {
               InputStream inputStream = errorStream;
               Json json = ApiJson.getJson();
               json.getSerializersModule();
               value = JvmStreamsKt.decodeFromStream(json, SeraphOAuthError.Companion.serializer(), inputStream);
            } catch (Throwable throwable) {
               errorCloseCause = throwable;
               throw throwable;
            } finally {
               CloseableKt.closeFinally(errorStream, errorCloseCause);
            }

            result = KotlinInterop.constructResult((SeraphOAuthError)value);
         } catch (Throwable errorParseFailure) {
            result = KotlinInterop.constructResult(ResultKt.createFailure(errorParseFailure));
         }

         SeraphOAuthError unknownError = new SeraphOAuthError(null, null, 3, null);
         SeraphOAuthError seraphOAuthError = (SeraphOAuthError)(KotlinInterop.isFailureResult(result) ? unknownError : result);
         ApiJson.drainResponse(connection);
         SeraphInitializer.getLogger().error("Seraph sign in failed: " + connection.getResponseCode() + ' ' + seraphOAuthError.getError());
         throw new ApiException(connection.getResponseCode(), this.describeError(seraphOAuthError), null, 4, null);
      } else {
         InputStream inputStream = connection.getInputStream();
         Throwable responseCloseCause = null;

         try {
            InputStream responseStream = inputStream;
            Json json = ApiJson.getJson();
            json.getSerializersModule();
            parsedGrant = JvmStreamsKt.decodeFromStream(json, TokenGrant.Companion.serializer(), responseStream);
         } catch (Throwable readError) {
            responseCloseCause = readError;
            throw readError;
         } finally {
            CloseableKt.closeFinally(inputStream, responseCloseCause);
         }

         return (TokenGrant)parsedGrant;
      }
   }

   @NotNull
   public final String describeError(@NotNull SeraphOAuthError failure) {
      boolean hasDescription = !StringsKt.isBlank(failure.getErrorDescription());

      String message;
      if (hasDescription) {
         message = failure.getErrorDescription();
      } else {
         if (!StringsKt.isBlank(failure.getError())) {
            message = failure.getError();
         } else {
            message = "The authentication service refused the request";
         }
      }

      return message;
   }

   @NotNull
   public final TokenGrant parseTokenGrant(@NotNull String payload) {
      Json json = ApiJson.getJson();
      json.getSerializersModule();
      return json.decodeFromString(TokenGrant.Companion.serializer(), payload);
   }
}
