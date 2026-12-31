package si.seraph.mod.ui;

import java.awt.Desktop;
import java.io.File;
import java.nio.file.Files;
import java.nio.file.LinkOption;
import java.nio.file.Path;
import java.nio.file.attribute.FileAttribute;
import java.util.Arrays;
import java.util.List;
import java.util.Locale;

import com.google.gson.Gson;
import io.github.nilsen84.ultralight.AwtClipboard;
import io.github.nilsen84.ultralight.ResourceFileSystem;
import io.github.nilsen84.ultralight.Ultralight;
import io.github.nilsen84.ultralight.UltralightLoader;
import io.github.nilsen84.ultralight.UltralightRenderer;
import io.github.nilsen84.ultralight.UltralightView;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import org.apache.logging.log4j.Level;
import org.apache.logging.log4j.Logger;
import org.jetbrains.annotations.NotNull;

import si.seraph.mod.Seraph;
import si.seraph.mod.SeraphInitializer;
import si.seraph.mod.event.RenderTickPreEvent;
import si.seraph.mod.event.Subscribe;
import si.seraph.mod.plugin.PluginManager;
import si.seraph.mod.util.BuildInfoLoader;
import si.seraph.mod.util.ChatUtil;
import si.seraph.mod.util.ConfigFile;
import si.seraph.mod.util.JsonFileStore;
import si.seraph.mod.util.KotlinDefaults;
import si.seraph.mod.util.KotlinInterop;

public final class UltralightManager {
   private boolean domReady;
   @NotNull
   private final UltralightRenderer ultralightRenderer;
   @NotNull
   private final UltralightView ultralightView;

   public UltralightManager() {
      UltralightLoader.INSTANCE.load();
      this.ultralightRenderer = Ultralight.INSTANCE
         .createRenderer(
            new ResourceFileSystem(KotlinDefaults.substringBeforeLast("si/seraph/mod/webfs/index.html", '/', null, 2, null) + '/', ResourceFileSystem.class.getClassLoader()),
            (level, message) -> {
               Logger logger = SeraphInitializer.getLogger();
               Level logLevel;
               switch (UltralightManagerSwitchMap.ordinalMap[level.ordinal()]) {
                  case 1:
                     logLevel = Level.INFO;
                     break;
                  case 2:
                     logLevel = Level.WARN;
                     break;
                  case 3:
                     logLevel = Level.ERROR;
                     break;
                  default:
                     throw new NoWhenBranchMatchedException();
               }

               Object[] logArgs = new Object[]{message};
               logger.log(logLevel, "{}", logArgs);
            },
            new AwtClipboard()
         );
      UltralightView view = this.ultralightRenderer.createView(1, 1);
      view.bindFunction("seraphModGetInitialConfig", it -> ConfigFile.INSTANCE.encodeCompact(Seraph.INSTANCE.getWebsocketConfig()));
      view.bindFunction("seraphModGetPlugins", it -> new Gson().toJson(PluginManager.INSTANCE.getAllPluginConfigs()));
      view.bindFunction("seraphModSaveState", args -> {
         String config = ArraysKt.getOrNull(args, 0);
         String pluginsJson = ArraysKt.getOrNull(args, 1);
         ChatUtil.getMinecraft().addScheduledTask(() -> JsConfigSetter.INSTANCE.applyConfig(config, pluginsJson, false));
         return "";
      });
      view.bindFunction("seraphModGetVersion", it -> BuildInfoLoader.getBuildInfo().getFullVersion());
      view.bindFunction("seraphModOpenPluginsFolder", it -> {
         Path path = JsonFileStore.INSTANCE.getPath().resolve("plugins");
         LinkOption[] linkOptions = new LinkOption[0];
         if (Files.notExists(path, Arrays.copyOf(linkOptions, linkOptions.length))) {
            FileAttribute[] fileAttributes = new FileAttribute[0];
            KotlinInterop.unchecked(() -> Files.createDirectories(path, Arrays.copyOf(fileAttributes, fileAttributes.length)));
         }

         this.openFolder(path.toFile());
         return "";
      });
      view.setLoadListener(new BrowserLoadListener(this));
      view.setViewListener(new BrowserViewListener());
      view.loadUrl("file:///index.html");
      this.ultralightView = view;
   }

   public final boolean isDomReady() {
      return this.domReady;
   }

   public final void setDomReady(boolean domReady) {
      this.domReady = domReady;
   }

   @NotNull
   public final UltralightRenderer getUltralightRenderer() {
      return this.ultralightRenderer;
   }

   @NotNull
   public final UltralightView getUltralightView() {
      return this.ultralightView;
   }

   @Subscribe
   public final void onRenderTick(@NotNull RenderTickPreEvent event) {
      if (!this.domReady) {
         this.ultralightRenderer.update();
      }
   }

   private final void openFolder(File file) {
      String osName = System.getProperty("os.name").toLowerCase(Locale.ROOT);
      List openCommand;
      if (KotlinDefaults.contains(osName, "win", false, 2, null)) {
         String[] windowsCommand = new String[]{"explorer.exe", file.getAbsolutePath()};
         openCommand = CollectionsKt.listOf(windowsCommand);
      } else if (KotlinDefaults.contains(osName, "mac", false, 2, null)) {
         String[] macCommand = new String[]{"open", file.getAbsolutePath()};
         openCommand = CollectionsKt.listOf(macCommand);
      } else {
         String[] linuxCommand = new String[]{"xdg-open", file.getAbsolutePath()};
         openCommand = CollectionsKt.listOf(linuxCommand);
      }

      List command = openCommand;

      Object result;
      try {
         result = KotlinInterop.constructResult(new ProcessBuilder(command).start());
      } catch (Throwable throwable) {
         result = KotlinInterop.constructResult(ResultKt.createFailure(throwable));
      }

      result = KotlinInterop.exceptionOrNullResult(result);
      Object fallbackResult;
      if (result == null) {
         fallbackResult = null;
      } else {
         try {
            Desktop.getDesktop().open(file);
            fallbackResult = KotlinInterop.constructResult(Unit.INSTANCE);
         } catch (Throwable throwable) {
            fallbackResult = KotlinInterop.constructResult(ResultKt.createFailure(throwable));
         }
      }

      Object openResult = fallbackResult;
      Throwable failure = KotlinInterop.exceptionOrNullResult(openResult);
      if (failure != null) {
         result = failure;
         SeraphInitializer.getLogger().error("Failed to open plugins folder", (Throwable)result);
         ChatUtil.getMinecraft().addScheduledTask(() -> ChatUtil.sendMessage("§cFailed to open the plugins folder: " + file.getAbsolutePath()));
      }
   }
}
