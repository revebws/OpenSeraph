package si.seraph.mod.command;

import java.nio.file.Files;
import java.nio.file.LinkOption;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.Arrays;
import java.util.List;
import java.util.Map;

import com.moandjiezana.toml.Toml;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.json.Json;
import kotlinx.serialization.json.JsonElement;
import kotlinx.serialization.json.JsonObject;
import org.jetbrains.annotations.NotNull;

import si.seraph.mod.Seraph;
import si.seraph.mod.config.ConfigMigrations;
import si.seraph.mod.config.WebsocketConfig;
import si.seraph.mod.util.ChatUtil;
import si.seraph.mod.util.ConfigFile;
import si.seraph.mod.util.JsonFileStore;
import si.seraph.mod.util.KotlinInterop;

public final class MigrateConfigCommand extends SeraphSubCommand {
   @NotNull
   public static final MigrateConfigCommand INSTANCE = new MigrateConfigCommand();

   private MigrateConfigCommand() {
      super("migrateconfig", null, null, false, "Migrate legacy config", 14, null);
   }

   @NotNull
   @Override
   public CommandResult execute(@NotNull List<String> args) {
      String property = System.getProperty("user.home");
      String[] fileNames = new String[]{"seraph.toml"};
      Path path = Paths.get(property, Arrays.copyOf(fileNames, fileNames.length));
      LinkOption[] linkOptions = new LinkOption[0];
      if (!Files.isRegularFile(path, Arrays.copyOf(linkOptions, linkOptions.length))) {
         ChatUtil.sendMessage("You don't have a legacy config (~/seraph.toml)");
         return CommandResult.OK;
      } else {
         MigrateConfigCommand migrateConfigCommand = this;

         Object result;
         try {
            MigrateConfigCommand command = migrateConfigCommand;
            command.migrate(path);
            ChatUtil.sendMessage("Successfully migrated legacy config");
            result = KotlinInterop.constructResult(Unit.INSTANCE);
         } catch (Throwable throwable) {
            result = KotlinInterop.constructResult(ResultKt.createFailure(throwable));
         }

         Throwable failure = KotlinInterop.exceptionOrNullResult(result);
         if (failure != null) {
            Throwable error = failure;
            ChatUtil.sendMessage("Failed to migrate config: " + error);
         }

         return CommandResult.OK;
      }
   }

   private final void migrate(Path path) {
      Toml toml = new Toml().read(path.toFile());
      Map overrides = LegacyTomlConfigReader.readOverrides(toml);
      Json json = ConfigFile.INSTANCE.getJson();
      WebsocketConfig websocketConfig = Seraph.INSTANCE.getWebsocketConfig();
      json.getSerializersModule();
      JsonElement currentElement = json.encodeToJsonElement(WebsocketConfig.Companion.serializer(), websocketConfig);
      Intrinsics.checkNotNull(currentElement, "null cannot be cast to non-null type kotlinx.serialization.json.JsonObject");
      JsonObject jsonObject = (JsonObject)currentElement;
      JsonObject mergedConfig = LegacyTomlConfigReader.mergeLegacyValues(jsonObject, overrides);
      Json decoder = ConfigFile.INSTANCE.getJson();
      JsonElement jsonElement = mergedConfig;
      decoder.getSerializersModule();
      WebsocketConfig value = decoder.decodeFromJsonElement(WebsocketConfig.Companion.serializer(), jsonElement);
      Seraph.INSTANCE.setWebsocketConfig(value);
      Seraph.INSTANCE.setSettingsView(ConfigMigrations.toSettingsView(Seraph.INSTANCE.getWebsocketConfig()));
      JsonFileStore.INSTANCE.saveConfig();
   }
}
