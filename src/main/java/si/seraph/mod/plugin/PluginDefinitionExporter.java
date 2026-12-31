package si.seraph.mod.plugin;

import java.io.InputStream;
import java.nio.file.Path;

import kotlin.io.ByteStreamsKt;
import kotlin.io.CloseableKt;
import kotlin.text.Charsets;

import si.seraph.mod.util.BuildInfoLoader;
import si.seraph.mod.util.JsonFileStore;
import si.seraph.mod.util.KotlinDefaults;

public final class PluginDefinitionExporter {

   public static final void exportDefinitions() {
      InputStream inputStream = PluginManager.class.getResourceAsStream("/si/seraph/mod/plugin.d.ts");
      if (inputStream != null) {
         InputStream stream = inputStream;
         Throwable throwable = null;

         String template;
         try {
            InputStream input = stream;
            template = new String(ByteStreamsKt.readBytes(input), Charsets.UTF_8);
         } catch (Throwable cause) {
            throwable = cause;
            throw cause;
         } finally {
            CloseableKt.closeFinally(stream, throwable);
         }

         String definitions = KotlinDefaults.replace(template, "{version}", BuildInfoLoader.getBuildInfo().getVersion(), false, 4, null);
         Path path = JsonFileStore.INSTANCE.getPath().resolve("plugins/seraph.d.ts");
         path.getParent().toFile().mkdirs();
         KotlinDefaults.writeText(path.toFile(), definitions, null, 2, null);
      } else {
         throw new IllegalStateException("plugin.d.ts not found".toString());
      }
   }
}
