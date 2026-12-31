package si.seraph.mod.plugin;

import java.io.File;
import java.lang.reflect.Type;
import java.nio.file.Files;
import java.nio.file.LinkOption;
import java.nio.file.Path;
import java.nio.file.attribute.FileAttribute;
import java.util.Arrays;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.Map;

import com.google.gson.Gson;
import kotlin.ResultKt;
import kotlin.Unit;
import lombok.SneakyThrows;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import si.seraph.mod.SeraphInitializer;
import si.seraph.mod.util.JsonFileStore;
import si.seraph.mod.util.KotlinDefaults;
import si.seraph.mod.util.KotlinInterop;

public final class PluginStorageApi {
   @NotNull
   private final String pluginName;
   @NotNull
   private final PluginModule pluginContext;
   private final File file;
   @NotNull
   private final Map<String, Object> value;

   @SneakyThrows
   public PluginStorageApi(@NotNull String pluginName, @NotNull PluginModule pluginContext) {
      this.pluginName = pluginName;
      this.pluginContext = pluginContext;
      PluginStorageApi pluginStorageApi = this;
      Path path = JsonFileStore.INSTANCE.getPath().resolve("plugins").resolve("storage");
      LinkOption[] linkOptions = new LinkOption[0];
      if (!Files.exists(path, Arrays.copyOf(linkOptions, linkOptions.length))) {
         FileAttribute[] fileAttributes = new FileAttribute[0];
         Files.createDirectories(path, Arrays.copyOf(fileAttributes, fileAttributes.length));
      }

      this.file = path.resolve(pluginStorageApi.pluginName + ".json").toFile();
      pluginStorageApi = this;
      Map value;
      if (pluginStorageApi.file.exists()) {
         PluginStorageApi storageApi = pluginStorageApi;

         Object result;
         try {
            Type type = new StorageTypeToken().getType();
            value = new Gson().fromJson(KotlinDefaults.readText(storageApi.file, null, 1, null), type);
            if (value == null) {
               value = new LinkedHashMap();
            }

            result = KotlinInterop.constructResult(value);
         } catch (Throwable throwable) {
            result = KotlinInterop.constructResult(ResultKt.createFailure(throwable));
         }

         Throwable readError = KotlinInterop.exceptionOrNullResult(result);
         if (readError == null) {
            value = (Map)result;
         } else {
            result = readError;
            SeraphInitializer.getLogger().error("Failed to read storage for plugin '" + pluginStorageApi.pluginName + "', starting fresh", (Throwable)result);
            value = new LinkedHashMap();
         }

         value = value;
      } else {
         value = new LinkedHashMap();
      }

      this.value = value;
   }

   private final boolean canUseStorage() {
      return PluginContext.INSTANCE.isAllowed(this.pluginContext.getModuleName(), "storage");
   }

   @Nullable
   public final Object get(@NotNull String key) {
      return this.value.get(key);
   }

   public final void set(@NotNull String key, @Nullable Object entry) {
      if (this.canUseStorage()) {
         this.value.put(key, entry);
         this.save();
      }
   }

   public final boolean has(@NotNull String key) {
      return this.value.containsKey(key);
   }

   public final void remove(@NotNull String key) {
      if (this.canUseStorage()) {
         this.value.remove(key);
         this.save();
      }
   }

   @NotNull
   public final String[] keys() {
      Collection keySet = this.value.keySet();
      return (String[])keySet.toArray(new String[0]);
   }

   public final void clear() {
      if (this.canUseStorage()) {
         this.value.clear();
         this.save();
      }
   }

   public final void save() {
      PluginStorageApi pluginStorageApi = this;

      Object result;
      try {
         result = pluginStorageApi;
         KotlinDefaults.writeText(((PluginStorageApi)result).file, new Gson().toJson(((PluginStorageApi)result).value), null, 2, null);
         result = KotlinInterop.constructResult(Unit.INSTANCE);
      } catch (Throwable throwable) {
         result = KotlinInterop.constructResult(ResultKt.createFailure(throwable));
      }

      Throwable saveError = KotlinInterop.exceptionOrNullResult(result);
      if (saveError != null) {
         SeraphInitializer.getLogger().error("Failed to save storage for plugin '" + this.pluginName + '\'', saveError);
      }
   }
}
