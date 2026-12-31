package si.seraph.mod.util;

import java.io.InputStream;
import java.util.Properties;

import kotlin.io.CloseableKt;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;

public final class BuildInfoLoader {
   @NotNull
   private static final BuildInfo buildInfo = load();

   @NotNull
   public static final BuildInfo getBuildInfo() {
      return buildInfo;
   }

   @lombok.SneakyThrows
   private static BuildInfo load() {
      Properties properties = new Properties();
      Properties loadedProperties = properties;
      InputStream inputStream = BuildInfo.class.getResourceAsStream("/si/seraph/mod/build-info.properties");
      if (inputStream != null) {
         InputStream openedStream = inputStream;
         Throwable throwable = null;

         try {
            InputStream stream = openedStream;
            loadedProperties.load(stream);
         } catch (Throwable error) {
            throwable = error;
            throw error;
         } finally {
            CloseableKt.closeFinally(openedStream, throwable);
         }

         boolean isDebug;
         label42: {
            String property = properties.getProperty("debug");
            if (property != null) {
               Boolean parsedDebug = StringsKt.toBooleanStrictOrNull(property);
               if (parsedDebug != null) {
                  isDebug = parsedDebug;
                  break label42;
               }
            }

            isDebug = false;
         }

         String versionText = properties.getProperty("version");
         String discriminator = properties.getProperty("discriminator");
         String version = versionText;
         boolean develop = isDebug;
         return new BuildInfo(develop, version, discriminator);
      } else {
         throw new IllegalStateException("build-info.properties not found".toString());
      }
   }
}
