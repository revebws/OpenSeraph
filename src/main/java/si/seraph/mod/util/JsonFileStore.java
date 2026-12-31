package si.seraph.mod.util;

import java.io.BufferedWriter;
import java.io.OutputStream;
import java.io.OutputStreamWriter;
import java.io.Writer;
import java.nio.channels.FileChannel;
import java.nio.channels.FileLock;
import java.nio.charset.Charset;
import java.nio.file.Files;
import java.nio.file.LinkOption;
import java.nio.file.OpenOption;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardOpenOption;
import java.nio.file.attribute.FileAttribute;
import java.util.Arrays;
import java.util.Locale;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.locks.ReentrantLock;

import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.io.CloseableKt;
import kotlin.io.path.PathsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MagicApiIntrinsics;
import kotlin.reflect.KType;
import kotlin.text.Charsets;
import kotlinx.serialization.SerializersKt;
import kotlinx.serialization.json.Json;
import kotlinx.serialization.modules.SerializersModule;
import lombok.SneakyThrows;
import org.apache.logging.log4j.Logger;
import org.jetbrains.annotations.NotNull;

import si.seraph.mod.Seraph;
import si.seraph.mod.SeraphInitializer;
import si.seraph.mod.config.WebsocketConfig;

public final class JsonFileStore {
   @NotNull
   public static final JsonFileStore INSTANCE;
   public static final long LOCK_RETRY_MILLIS = 25L;
   @NotNull
   private static final Json json;
   @NotNull
   private static final ConcurrentHashMap<String, ReentrantLock> fileLocks;
   @NotNull
   private static final Path path;
   @NotNull
   private static final Path configPath;
   private static volatile boolean configUnreadable;

   private JsonFileStore() {
   }

   @NotNull
   public final Json getJson() {
      return json;
   }

   @NotNull
   public final Path getPath() {
      return path;
   }

   @NotNull
   public final Path getConfigPath() {
      return configPath;
   }

   public final <T> Object loadJson(String path) {
      Path file = this.getPath().resolve(path + ".json");
      LinkOption[] linkOptions = new LinkOption[0];
      if (!Files.exists(file, Arrays.copyOf(linkOptions, linkOptions.length))) {
         return KotlinInterop.constructResult(null);
      } else {
         Object loaded;
         try {
            loaded = PathsKt.readText(file, Charsets.UTF_8);
            Json json = this.getJson();
            SerializersModule serializersModule = json.getSerializersModule();
            Intrinsics.reifiedOperationMarker(6, "T");
            MagicApiIntrinsics.voidMagicApiCall("si.seraph.libs.kotlinx.serialization.serializer.withModule");
            loaded = KotlinInterop.constructResult(json.decodeFromString(SerializersKt.serializer(serializersModule, (KType)null), (String)loaded));
         } catch (Exception exception) {
            Logger logger = SeraphInitializer.getLogger();
            Object[] logArgs = new Object[]{file, exception};
            logger.error("Failed to load file {}", logArgs);
            loaded = KotlinInterop.constructResult(ResultKt.createFailure(exception));
         }

         return loaded;
      }
   }

   public final <T> Object saveJson(String path, T content) {
      Logger logger = null;
      Path file = this.getPath().resolve(path + ".json");

      try {
         OpenOption[] openOptions = new OpenOption[0];
         OutputStream outputStream = Files.newOutputStream(file, Arrays.copyOf(openOptions, openOptions.length));
         Charset charset = Charsets.UTF_8;
         Writer writer = new OutputStreamWriter(outputStream, charset);
         short bufferSize = 8192;
         BufferedWriter bufferedWriter = writer instanceof BufferedWriter
            ? (BufferedWriter)writer
            : new BufferedWriter(writer, bufferSize);

         BufferedWriter openedWriter = bufferedWriter;
         Throwable writeError = null;

         try {
            BufferedWriter output = openedWriter;
            Json json = INSTANCE.getJson();
            SerializersModule serializersModule = json.getSerializersModule();
            Intrinsics.reifiedOperationMarker(6, "T");
            MagicApiIntrinsics.voidMagicApiCall("si.seraph.libs.kotlinx.serialization.serializer.withModule");
            output.write(json.encodeToString(SerializersKt.serializer(serializersModule, (KType)null), content));
         } catch (Throwable throwable) {
            writeError = throwable;
            throw throwable;
         } finally {
            CloseableKt.closeFinally(openedWriter, writeError);
         }

         return KotlinInterop.constructResult(Unit.INSTANCE);
      } catch (Exception exception) {
         logger = SeraphInitializer.getLogger();
         Object[] logArgs = new Object[]{file, exception};
         logger.error("Failed to save file {}", logArgs);
         return KotlinInterop.constructResult(ResultKt.createFailure(exception));
      }
   }

   public final <T> T withFileLock(@NotNull String name, long timeoutMillis, @NotNull Function0<? extends T> block) {
      ConcurrentHashMap locks = fileLocks;
      Function1 createLock = it -> new ReentrantLock();
      ReentrantLock reentrantLock = (ReentrantLock)locks.computeIfAbsent(name, key -> (ReentrantLock)createLock.invoke(key));
      if (reentrantLock.isHeldByCurrentThread()) {
         return (T)block.invoke();
      } else {
         reentrantLock.lock();

         try {
            FileChannel fileChannel;
            try {
               Path lockFile = path.resolve(name + ".lock");
               OpenOption[] openOptions = new OpenOption[]{StandardOpenOption.CREATE, StandardOpenOption.WRITE};
               fileChannel = FileChannel.open(lockFile, openOptions);
            } catch (Exception exception) {
               Logger logger = SeraphInitializer.getLogger();
               Object[] logArgs = new Object[]{name, exception};
               logger.error("Could not open the lock for {}, carrying on without it", logArgs);
               return (T)block.invoke();
            }

            fileChannel = fileChannel;
            Throwable throwable = null;

            Object locked;
            try {
               locked = fileChannel;
               INSTANCE.lockWithTimeout((FileChannel)locked, name, timeoutMillis);
               locked = block.invoke();
            } catch (Throwable error) {
               throwable = error;
               throw error;
            } finally {
               CloseableKt.closeFinally(fileChannel, throwable);
            }

            return (T)locked;
         } finally {
            reentrantLock.unlock();
         }
      }
   }

   public static Object withFileLock$default(JsonFileStore jsonFileStore, String name, long timeoutMillis, Function0 callback, int mask, Object unused) {
      if ((mask & 2) != 0) {
         timeoutMillis = 10000L;
      }

      return jsonFileStore.withFileLock(name, timeoutMillis, callback);
   }

   @SneakyThrows
   private final void lockWithTimeout(FileChannel fileChannel, String name, long timeoutMillis) {
      long deadline = System.currentTimeMillis() + timeoutMillis;

      while (true) {
         FileLock fileLock;
         try {
            fileLock = fileChannel.tryLock();
         } catch (Exception exception) {
            Logger logger = SeraphInitializer.getLogger();
            Object[] logArgs = new Object[]{name, exception};
            logger.error("Could not lock {}, carrying on without it", logArgs);
            return;
         }

         if (fileLock != null) {
            return;
         }

         if (System.currentTimeMillis() >= deadline) {
            Logger logger = SeraphInitializer.getLogger();
            Object[] timeoutArgs = new Object[]{name, timeoutMillis};
            logger.warn("Gave up waiting for the lock on {} after {}ms", timeoutArgs);
            return;
         }

         Thread.sleep(25L);
      }
   }

   public final boolean isConfigUnreadable() {
      return configUnreadable;
   }

   @NotNull
   public final WebsocketConfig getWebsocketConfig() {
      WebsocketConfig websocketConfig;
      Path path = configPath;
      LinkOption[] linkOptions = new LinkOption[0];
      if (Files.notExists(path, Arrays.copyOf(linkOptions, linkOptions.length))) {
         return new WebsocketConfig(null, null, null, null, null, null, null, 127, null);
      } else {
         String configText;
         try {
            configText = KotlinDefaults.readText(configPath, null, 1, null);
         } catch (Exception throwable) {
            configUnreadable = true;
            SeraphInitializer.getLogger().error("Could not read the config, leaving it untouched", throwable);
            return new WebsocketConfig(null, null, null, null, null, null, null, 127, null);
         }

         String config = configText;

         try {
            Logger logger = SeraphInitializer.getLogger();
            Object[] loadingArgs = new Object[]{ConfigFile.INSTANCE.describeMigrations(config)};
            logger.info("Loading config: {}", loadingArgs);
            websocketConfig = ConfigFile.INSTANCE.decode(config);
         } catch (Exception exception) {
            configUnreadable = true;
            Path backupPath = this.backupUnreadableConfig(configText);
            Logger logger = SeraphInitializer.getLogger();
            Object[] logArgs = new Object[]{backupPath, exception};
            logger.error("Could not read the config, so the defaults are in use for now. A copy is at {}", logArgs);
            websocketConfig = new WebsocketConfig(null, null, null, null, null, null, null, 127, null);
         }

         return websocketConfig;
      }
   }

   private final Path backupUnreadableConfig(String content) {
      Path backupFile;
      try {
         backupFile = path.resolve("config.unreadable-" + System.currentTimeMillis() + ".json");
         KotlinDefaults.writeText(backupFile, content, null, new OpenOption[0], 2, null);
         backupFile = backupFile;
      } catch (Exception exception) {
         SeraphInitializer.getLogger().error("Could not keep a copy of the unreadable config", exception);
         backupFile = null;
      }

      return backupFile;
   }

   public final void saveConfig() {
      if (configUnreadable) {
         SeraphInitializer.getLogger().warn("Not writing over a config that could not be read; fix or remove it and restart");
      } else {
         try {
            KotlinDefaults.writeText(configPath, ConfigFile.INSTANCE.encodePretty(Seraph.INSTANCE.getWebsocketConfig()), null, new OpenOption[0], 2, null);
         } catch (Exception exception) {
            SeraphInitializer.getLogger().error("Failed to save config", exception);
         }
      }
   }

   static {
      Path dataRoot;
      INSTANCE = new JsonFileStore();
      json = KotlinDefaults.Json(null, JsonScope -> {
         JsonScope.setIgnoreUnknownKeys(true);
         JsonScope.setPrettyPrint(true);
         return Unit.INSTANCE;
      }, 1, null);
      fileLocks = new ConcurrentHashMap<>();
      String property = System.getProperty("user.home");
      String osName = System.getProperty("os.name");
      String lowerOsName = osName.toLowerCase(Locale.US);
      label35:
      if (KotlinDefaults.contains(lowerOsName, "win", false, 2, null)) {
         String appData = System.getenv("AppData");
         if (appData != null) {
            String appDataDir = appData;
            Path appDataPath = Paths.get(appDataDir);
            if (appDataPath != null) {
               dataRoot = appDataPath;
               break label35;
            }
         }

         String[] roamingSegments = new String[]{"AppData", "Roaming"};
         dataRoot = Paths.get(property, Arrays.copyOf(roamingSegments, roamingSegments.length));
      } else if (KotlinDefaults.contains(lowerOsName, "mac", false, 2, null)) {
         dataRoot = Paths.get(property.toString());
      } else {
         label28: {
            String xdgDataHome = System.getenv("XDG_DATA_HOME");
            if (xdgDataHome != null) {
               String xdgDir = xdgDataHome;
               Path xdgPath = Paths.get(xdgDir);
               if (xdgPath != null) {
                  dataRoot = xdgPath;
                  break label28;
               }
            }

            String[] shareSegments = new String[]{".local", "share"};
            dataRoot = Paths.get(property, Arrays.copyOf(shareSegments, shareSegments.length));
         }
      }

      Path seraphDir = dataRoot.resolve("Seraph");
      LinkOption[] linkOptions = new LinkOption[0];
      if (Files.notExists(seraphDir, Arrays.copyOf(linkOptions, linkOptions.length))) {
         FileAttribute[] fileAttributes = new FileAttribute[0];
         KotlinInterop.unchecked(() -> Files.createDirectories(seraphDir, Arrays.copyOf(fileAttributes, fileAttributes.length)));
      }

      path = seraphDir;
      configPath = path.resolve("config.json");
   }
}
