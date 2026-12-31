package si.seraph.mod.plugin;

import java.nio.file.Path;
import java.nio.file.StandardWatchEventKinds;
import java.nio.file.WatchEvent.Kind;
import java.nio.file.WatchEvent;
import java.nio.file.WatchKey;
import java.nio.file.WatchService;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;

import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import lombok.SneakyThrows;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import si.seraph.mod.SeraphInitializer;
import si.seraph.mod.util.ChatUtil;
import si.seraph.mod.util.KotlinDefaults;
import si.seraph.mod.util.KotlinInterop;

public final class PluginDirectoryWatcher {
   @NotNull
   public static final PluginDirectoryWatcher INSTANCE = new PluginDirectoryWatcher();
   @Nullable
   private static WatchService watchService;
   @Nullable
   private static WatchKey watchKey;
   @Nullable
   private static Thread thread;
   private static final ScheduledExecutorService scheduledExecutorService = Executors.newSingleThreadScheduledExecutor(
      runnable -> KotlinDefaults.thread(false, true, null, "seraph-plugin-watcher-debounce", 0, () -> {
         runnable.run();
         return Unit.INSTANCE;
      }, 20, null)
   );
   @Nullable
   private static ScheduledFuture<?> scheduledFuture;

   private PluginDirectoryWatcher() {
   }

   public final synchronized void start(@NotNull Path dir) {
      this.stop();
      PluginDirectoryWatcher pluginDirectoryWatcher = this;

      Object result;
      try {
         result = pluginDirectoryWatcher;
         WatchService newWatchService = dir.getFileSystem().newWatchService();
         Kind[] kinds = new Kind[]{StandardWatchEventKinds.ENTRY_CREATE, StandardWatchEventKinds.ENTRY_MODIFY, StandardWatchEventKinds.ENTRY_DELETE};
         WatchKey newWatchKey = dir.register(newWatchService, kinds);
         watchService = newWatchService;
         watchKey = newWatchKey;
         thread = KotlinDefaults.thread(false, true, null, "seraph-plugin-watcher", 0, () -> {
            PluginDirectoryWatcher watcher = pluginDirectoryWatcher;

            Object outcome;
            try {
               watcher.watchLoop(newWatchService);
               outcome = KotlinInterop.constructResult(Unit.INSTANCE);
            } catch (Throwable throwable) {
               outcome = KotlinInterop.constructResult(ResultKt.createFailure(throwable));
            }

            Throwable failure = KotlinInterop.exceptionOrNullResult(outcome);
            if (failure != null) {
               SeraphInitializer.getLogger().error("Plugin directory watcher stopped unexpectedly", failure);
            }

            return Unit.INSTANCE;
         }, 21, null);
         result = KotlinInterop.constructResult(Unit.INSTANCE);
      } catch (Throwable throwable) {
         result = KotlinInterop.constructResult(ResultKt.createFailure(throwable));
      }

      Throwable startFailure = KotlinInterop.exceptionOrNullResult(result);
      if (startFailure != null) {
         SeraphInitializer.getLogger().error("Failed to start plugin directory watcher", startFailure);
      }
   }

   public final synchronized void stop() {
      if (scheduledFuture != null) {
         scheduledFuture.cancel(false);
      }

      scheduledFuture = null;
      if (watchKey != null) {
         watchKey.cancel();
      }

      watchKey = null;

      try {
         Unit unit;
         if (watchService != null) {
            watchService.close();
            unit = Unit.INSTANCE;
         } else {
            unit = null;
         }

         KotlinInterop.constructResult(unit);
      } catch (Throwable throwable) {
         KotlinInterop.constructResult(ResultKt.createFailure(throwable));
      }

      watchService = null;
      if (thread != null) {
         thread.interrupt();
      }

      thread = null;
   }

   @SneakyThrows
   private final void watchLoop(WatchService watchService) {
      while (!Thread.currentThread().isInterrupted()) {
         WatchKey watchKey = watchService.take();
         Iterable iterable = watchKey.pollEvents();
         ArrayList changedNames = new ArrayList();

         for (Object event : iterable) {
            WatchEvent watchEvent = (WatchEvent)event;
            Object context = watchEvent.context();
            context = context != null ? context.toString() : null;
            if (context != null) {
               String changedName = (String)context;
               changedNames.add(changedName);
            }
         }

         iterable = changedNames;
         changedNames = new ArrayList();

         for (Object element : iterable) {
            String changedFile = (String)element;
            if (KotlinDefaults.endsWith(changedFile, ".js", false, 2, null)) {
               changedNames.add(element);
            }
         }

         List changedScripts = CollectionsKt.distinct(changedNames);
         watchKey.reset();
         if (!changedScripts.isEmpty()) {
            Iterable scripts = changedScripts;
            changedNames = new ArrayList();
            ArrayList reloadableScripts = new ArrayList();

            for (Object script : scripts) {
               String fileName = (String)script;
               if (KotlinDefaults.endsWith(fileName, ".mod.js", false, 2, null) && PluginManager.INSTANCE.isModuleLoaded(fileName)) {
                  changedNames.add(script);
               } else {
                  reloadableScripts.add(script);
               }
            }

            Pair partitioned = new Pair<>(changedNames, reloadableScripts);
            List loadedModuleScripts = (List)partitioned.component1();
            List pluginScripts = (List)partitioned.component2();
            if (!loadedModuleScripts.isEmpty()) {
               SeraphInitializer.getLogger()
                  .info(
                     "Ignoring a change to "
                        + KotlinDefaults.joinToString(loadedModuleScripts, ", ", null, null, 0, null, null, 62, null)
                        + "; loaded modules need a restart"
                  );
               ChatUtil.getMinecraft()
                  .addScheduledTask(
                     () -> ChatUtil.sendMessage(
                        "§e" + KotlinDefaults.joinToString(loadedModuleScripts, ", ", null, null, 0, null, null, 62, null) + " changed. Restart the client to load it."
                     )
                  );
            }

            if (!pluginScripts.isEmpty()) {
               this.scheduleReload();
            }
         }
      }
   }

   private final synchronized void scheduleReload() {
      if (scheduledFuture != null) {
         scheduledFuture.cancel(false);
      }

      scheduledFuture = scheduledExecutorService.schedule(
         () -> ChatUtil.getMinecraft().addScheduledTask(() -> PluginManager.INSTANCE.reload()), 500L, TimeUnit.MILLISECONDS
      );
   }
}
