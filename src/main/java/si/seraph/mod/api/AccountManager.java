package si.seraph.mod.api;

import java.io.InputStream;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;

import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.io.CloseableKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import kotlin.text.StringsKt;
import kotlinx.serialization.json.Json;
import kotlinx.serialization.json.JsonElementBuildersKt;
import kotlinx.serialization.json.JsonObject;
import kotlinx.serialization.json.JsonObjectBuilder;
import kotlinx.serialization.json.JvmStreamsKt;
import lombok.SneakyThrows;
import org.jetbrains.annotations.NotNull;

import si.seraph.mod.Seraph;
import si.seraph.mod.SeraphInitializer;
import si.seraph.mod.config.ConfigMigrations;
import si.seraph.mod.config.WebsocketApiConfig;
import si.seraph.mod.config.WebsocketConfig;
import si.seraph.mod.util.JsonFileStore;
import si.seraph.mod.util.KotlinInterop;

public final class AccountManager {
   @NotNull
   public static final AccountManager INSTANCE = new AccountManager();
   @NotNull
   public static final String DEFAULT_MANAGE_URL = "https://seraph.si/account";
   @NotNull
   private static final AtomicBoolean syncInProgress = new AtomicBoolean(false);
   @NotNull
   private static volatile String manageUrl = "https://seraph.si/account";

   private AccountManager() {
   }

   @NotNull
   public final String getManageUrl() {
      return manageUrl;
   }

   @NotNull
   public final SeraphAccountData fetchAccount(@NotNull String accessToken) {
      return this.rememberManageUrl(this.readAccountResponse(ApiClient.openBearerConnection$default(ApiClient.INSTANCE, "https://auth.seraph.si/v4/account", accessToken, null, 4, null)));
   }

   @NotNull
   @SneakyThrows
   public final SeraphAccountData uploadHypixelApiKey(@NotNull String accessToken, @NotNull String hypixelApiKey) {
      JsonObjectBuilder jsonObjectBuilder = new JsonObjectBuilder();
      JsonElementBuildersKt.put(jsonObjectBuilder, "hypixel_api_key", hypixelApiKey);
      JsonObject jsonObject = jsonObjectBuilder.build();
      ApiClient apiClient = ApiClient.INSTANCE;
      String url = "https://auth.seraph.si/v4/account";
      JsonObject requestBody = jsonObject;
      List headers = CollectionsKt.listOf(TuplesKt.to("Authorization", "Bearer " + accessToken));
      boolean authenticated = false;
      String requestMethod = "PUT";
      HttpURLConnection httpURLConnection = apiClient.openConnection(new URL(url), authenticated);
      HttpURLConnection request = httpURLConnection;

      for (Object header : headers) {
         Pair headerPair = (Pair)header;
         String headerName = (String)headerPair.component1();
         String headerValue = (String)headerPair.component2();
         request.addRequestProperty(headerName, headerValue);
      }

      request.setRequestMethod(requestMethod);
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

      return this.rememberManageUrl(this.readAccountResponse(httpURLConnection));
   }

   public final void syncInBackground() {
      if (Seraph.INSTANCE.isInitialized()) {
         if (syncInProgress.compareAndSet(false, true)) {
            Thread thread = new Thread(() -> {
               try {
                  INSTANCE.syncHypixelApiKey(ApiClient.INSTANCE.getAccessToken());
               } catch (Exception exception) {
                  SeraphInitializer.getLogger().warn("Could not read the Seraph account: " + exception.getMessage());
               } finally {
                  syncInProgress.set(false);
               }
            }, "Seraph-Account");
            thread.setDaemon(true);
            thread.start();
         }
      }
   }

   public final void syncHypixelApiKey(@NotNull String accessToken) {
      SeraphAccountData seraphAccountData = this.fetchAccount(accessToken);
      KeySyncAction keySyncAction = this.decideKeySync(seraphAccountData.getHypixelApiKey(), Seraph.INSTANCE.getSettingsView().getHypixelApiKey());
      if (keySyncAction instanceof Adopt) {
         this.applyHypixelApiKey(((Adopt)keySyncAction).getKey());
      } else if (keySyncAction instanceof Publish) {
         this.uploadHypixelApiKey(accessToken, ((Publish)keySyncAction).getKey());
      } else if (!Intrinsics.areEqual(keySyncAction, LeaveKeyUnchanged.INSTANCE)) {
         throw new NoWhenBranchMatchedException();
      }
   }

   @NotNull
   public final KeySyncAction decideKeySync(@NotNull String onAccount, @NotNull String local) {
      return !StringsKt.isBlank(onAccount) && !Intrinsics.areEqual(onAccount, local)
         ? new Adopt(onAccount)
         : (StringsKt.isBlank(onAccount) && !StringsKt.isBlank(local) ? new Publish(local) : LeaveKeyUnchanged.INSTANCE);
   }

   public final void applyHypixelApiKey(@NotNull String hypixelApiKey) {
      Seraph.INSTANCE
         .setWebsocketConfig(
            WebsocketConfig.copy$default(
               Seraph.INSTANCE.getWebsocketConfig(),
               null,
               null,
               WebsocketApiConfig.copy$default(Seraph.INSTANCE.getWebsocketConfig().getApi(), hypixelApiKey, null, false, 6, null),
               null,
               null,
               null,
               null,
               123,
               null
            )
         );
      Seraph.INSTANCE.setSettingsView(ConfigMigrations.toSettingsView(Seraph.INSTANCE.getWebsocketConfig()));
      JsonFileStore.INSTANCE.saveConfig();
   }

   @SneakyThrows
   private final SeraphAccountData readAccountResponse(HttpURLConnection httpURLConnection) {
      if (httpURLConnection.getResponseCode() != 200) {
         Object result;
         try {
            SeraphAuthClient seraphAuthClient = SeraphAuthClient.INSTANCE;
            InputStream errorStream = httpURLConnection.getErrorStream();
            Throwable throwable = null;

            Object failure;
            try {
               failure = errorStream;
               Json json = ApiJson.getJson();
               json.getSerializersModule();
               failure = JvmStreamsKt.decodeFromStream(json, SeraphOAuthError.Companion.serializer(), (InputStream)failure);
            } catch (Throwable readError) {
               throwable = readError;
               throw readError;
            } finally {
               CloseableKt.closeFinally(errorStream, throwable);
            }

            result = KotlinInterop.constructResult(seraphAuthClient.describeError((SeraphOAuthError)failure));
         } catch (Throwable throwable) {
            result = KotlinInterop.constructResult(ResultKt.createFailure(throwable));
         }

         String fallbackMessage = "The account could not be read";
         String errorMessage = (String)(KotlinInterop.isFailureResult(result) ? fallbackMessage : result);
         ApiJson.drainResponse(httpURLConnection);
         throw new ApiException(httpURLConnection.getResponseCode(), errorMessage, null, 4, null);
      } else {
         InputStream inputStream = httpURLConnection.getInputStream();
         Throwable throwable = null;

         Object account;
         try {
            account = inputStream;
            Json json = ApiJson.getJson();
            json.getSerializersModule();
            account = JvmStreamsKt.decodeFromStream(json, SeraphAccountData.Companion.serializer(), (InputStream)account);
         } catch (Throwable parseError) {
            throwable = parseError;
            throw parseError;
         } finally {
            CloseableKt.closeFinally(inputStream, throwable);
         }

         return (SeraphAccountData)account;
      }
   }

   private final SeraphAccountData rememberManageUrl(SeraphAccountData seraphAccountData) {
      if (!StringsKt.isBlank(seraphAccountData.getManageUrl())) {
         manageUrl = seraphAccountData.getManageUrl();
      }

      return seraphAccountData;
   }
}
