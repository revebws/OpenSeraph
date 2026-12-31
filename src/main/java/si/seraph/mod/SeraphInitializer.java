package si.seraph.mod;

import java.util.UUID;

import io.sentry.Sentry;
import io.sentry.protocol.User;
import kotlin.KotlinNothingValueException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.jetbrains.annotations.NotNull;

import si.seraph.mod.api.AccountManager;
import si.seraph.mod.api.ApiClient;
import si.seraph.mod.api.DeviceLoginManager;
import si.seraph.mod.api.SeraphAuthClient;
import si.seraph.mod.api.SeraphSession;
import si.seraph.mod.config.ConfigMigrations;
import si.seraph.mod.network.SeraphWebSocketClient;
import si.seraph.mod.platform.ClientPlatform;
import si.seraph.mod.plugin.PluginManager;
import si.seraph.mod.util.BuildInfoLoader;
import si.seraph.mod.util.ChatUtil;
import si.seraph.mod.util.DevEnvironment;
import si.seraph.mod.util.JsonFileStore;
import si.seraph.mod.util.KotlinInterop;

public final class SeraphInitializer {
   @NotNull
   private static final Logger logger = LogManager.getLogger("Seraph");
   private static volatile boolean socketInitialized;

   @NotNull
   public static final Logger getLogger() {
      return logger;
   }

   private static final void initializeSocket() {
      String token = ApiClient.INSTANCE.getAccessToken();
      if (!socketInitialized) {
         logger.info("Initialising Seraph websocket");
         Seraph.INSTANCE.setSeraphWebSocketClient(new SeraphWebSocketClient(token));
         socketInitialized = true;
         logger.info("Seraph websocket initialised");
      }
   }

   public static final void start(@NotNull ClientPlatform platform) {
      Object result;
      try {
         String sentryDsn = System.getProperty("seraph.sentry.dsn");
         if (sentryDsn != null && !DevEnvironment.INSTANCE.isDevMode()) {
            logger.info("Initialising Sentry");
            Sentry.init(
               options -> {
                  options.setDsn(sentryDsn);
                  options.setRelease(BuildInfoLoader.getBuildInfo().getVersion());
                  options.setEnvironment(DevEnvironment.INSTANCE.isDevMode() ? "development" : "production");
                  options.setDist("mod");
                  options.setSendDefaultPii(false);
                  options.addInAppInclude("si.seraph");
                  options.setBeforeSend(
                     (event, unused) -> event.getRelease() != null && !Intrinsics.areEqual(event.getRelease(), BuildInfoLoader.getBuildInfo().getVersion())
                        ? null
                        : event
                  );
               }
            );
            logger.info("Sentry initialised");
            logger.info("Setting logging to Privacy Mode");
         }

         result = KotlinInterop.constructResult(Unit.INSTANCE);
      } catch (Throwable throwable) {
         result = KotlinInterop.constructResult(ResultKt.createFailure(throwable));
      }

      if (KotlinInterop.exceptionOrNullResult(result) != null) {
         logger.info("Failed to initialise Sentry");
      }

      logger.info(
         "Mod running in "
            + (DevEnvironment.INSTANCE.isDevMode() ? "development" : "production")
            + " mode. Socket running in "
            + (DevEnvironment.INSTANCE.isDevSocketMode() ? "development" : "production")
            + " mode"
      );

      try {
         DeviceLoginManager.INSTANCE.setCallback(it -> {
            initializeSocket();
            AccountManager.INSTANCE.syncInBackground();
            return Unit.INSTANCE;
         });
         SeraphSession seraphSession = SeraphAuthClient.INSTANCE.getSeraphSession();
         Object value;
         if (seraphSession == null) {
            logger.info("No Seraph session stored, starting the device sign in");
            DeviceLoginManager.INSTANCE.startLogin();
            value = Unit.INSTANCE;
         } else {
            logger.info("Loaded a Seraph session, renewing it");
            ApiClient.INSTANCE.setSeraphSession(seraphSession);

            Object renewResult;
            try {
               initializeSocket();
               renewResult = KotlinInterop.constructResult(Unit.INSTANCE);
            } catch (Throwable throwable) {
               renewResult = KotlinInterop.constructResult(ResultKt.createFailure(throwable));
            }

            value = KotlinInterop.exceptionOrNullResult(renewResult);
            if (value != null) {
               Throwable throwable = (Throwable)value;
               if (SeraphAuthClient.INSTANCE.isAuthFailure(throwable)) {
                  logger.warn("The stored Seraph session was refused, starting the device sign in", throwable);
                  DeviceLoginManager.INSTANCE.startLogin();
               } else {
                  logger.warn("Seraph could not be reached, so the stored session has been kept", throwable);
                  Thread thread = new Thread(() -> {
                     byte maxAttempts = 5;

                     for (int i = 0; i < maxAttempts; i++) {
                        KotlinInterop.unchecked(() -> {
                           Thread.sleep(30000L);
                           return null;
                        });

                        Object objectx;
                        try {
                           initializeSocket();
                           objectx = KotlinInterop.constructResult(Unit.INSTANCE);
                        } catch (Throwable attemptError) {
                           objectx = KotlinInterop.constructResult(ResultKt.createFailure(attemptError));
                        }

                        Throwable retryFailure = KotlinInterop.exceptionOrNullResult(objectx);
                        if (retryFailure == null) {
                           return;
                        }

                        Throwable retryError = retryFailure;
                        if (SeraphAuthClient.INSTANCE.isAuthFailure(retryError)) {
                           logger.warn("The stored Seraph session was refused, starting the device sign in", retryError);
                           DeviceLoginManager.INSTANCE.startLogin();
                           return;
                        }

                        logger.warn("Seraph is still out of reach, trying again shortly", retryError);
                     }
                  }, "Seraph-Reconnect");
                  thread.setDaemon(true);
                  thread.start();
               }
            }

            value = KotlinInterop.boxResult(renewResult);
         }

         result = KotlinInterop.constructResult(value);
      } catch (Throwable throwable) {
         result = KotlinInterop.constructResult(ResultKt.createFailure(throwable));
      }

      Throwable sessionFailure = KotlinInterop.exceptionOrNullResult(result);
      if (sessionFailure != null) {
         Throwable sessionError = sessionFailure;
         platform.crashWithMessage(sessionError, "Failed to start the Seraph session");
         throw new KotlinNothingValueException();
      } else {
         try {
            logger.info("Loading config");
            Seraph.INSTANCE.setWebsocketConfig(JsonFileStore.INSTANCE.getWebsocketConfig());
            Seraph.INSTANCE.setSettingsView(ConfigMigrations.toSettingsView(Seraph.INSTANCE.getWebsocketConfig()));
            logger.info("Config loaded");
            result = KotlinInterop.constructResult(Unit.INSTANCE);
         } catch (Throwable configError) {
            result = KotlinInterop.constructResult(ResultKt.createFailure(configError));
         }

         sessionFailure = KotlinInterop.exceptionOrNullResult(result);
         if (sessionFailure != null) {
            Throwable configFailure = sessionFailure;
            platform.crashWithMessage(configFailure, "Failed to load config");
            throw new KotlinNothingValueException();
         } else {
            ChatUtil.getMinecraft().addScheduledTask(() -> {
               Object initResult;
               try {
                  logger.info("Initialising Seraph");
                  Seraph.INSTANCE.initialize(platform);
                  logger.info("Seraph init completed");
                  AccountManager.INSTANCE.syncInBackground();
                  initResult = KotlinInterop.constructResult(Unit.INSTANCE);
               } catch (Throwable initError) {
                  initResult = KotlinInterop.constructResult(ResultKt.createFailure(initError));
               }

               Throwable initFailure = KotlinInterop.exceptionOrNullResult(initResult);
               if (initFailure != null) {
                  Throwable initCause = initFailure;
                  platform.crashWithMessage(initCause, "Failed to finish initialising Seraph");
                  throw new KotlinNothingValueException();
               }
            });

            try {
               Sentry.configureScope(iScope -> {
                  iScope.setTag("client", platform.getClientType().name());
                  User user = new User();
                  user.setId(UUID.randomUUID().toString());
                  iScope.setUser(user);
               });
               result = KotlinInterop.constructResult(Unit.INSTANCE);
            } catch (Throwable sentryError) {
               result = KotlinInterop.constructResult(ResultKt.createFailure(sentryError));
            }

            if (KotlinInterop.exceptionOrNullResult(result) != null) {
               logger.error("Failed to generate Seraph unique ID. This is not an issue, just ignore this message.");
            }

            try {
               logger.info("Initialising Plugins API");

               Object registerResult;
               try {
                  Seraph.INSTANCE.getEventBus().register(PluginManager.INSTANCE);
                  registerResult = KotlinInterop.constructResult(Unit.INSTANCE);
               } catch (Throwable registerError) {
                  registerResult = KotlinInterop.constructResult(ResultKt.createFailure(registerError));
               }

               sessionFailure = KotlinInterop.exceptionOrNullResult(registerResult);
               if (sessionFailure != null) {
                  Throwable registerFailure = sessionFailure;
                  logger.error("Failed to register Plugins API event handlers", registerFailure);
               }

               if (KotlinInterop.isSuccessResult(registerResult)) {
                  logger.info("Registered Plugins API event handlers");
               }

               PluginManager.INSTANCE.loadAll(platform.getCommandHandler());
               logger.info("Registered all plugins, running initialisation hooks");
               logger.info("Plugins API initialised");
               result = KotlinInterop.constructResult(Unit.INSTANCE);
            } catch (Throwable pluginsError) {
               result = KotlinInterop.constructResult(ResultKt.createFailure(pluginsError));
            }

            sessionFailure = KotlinInterop.exceptionOrNullResult(result);
            if (sessionFailure != null) {
               Throwable pluginsFailure = sessionFailure;
               logger.error("Failed to initialise Plugins API", pluginsFailure);
               logger.error("Seraph will not be able to load plugins - report this if you require plugins");
            }
         }
      }
   }
}
