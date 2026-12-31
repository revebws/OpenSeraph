package si.seraph.mod.api;

import java.util.HashMap;
import java.util.Iterator;
import java.util.Map.Entry;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import lombok.SneakyThrows;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import si.seraph.mod.Seraph;
import si.seraph.mod.SeraphInitializer;

public final class BlacklistBatcher {
   @NotNull
   public static final BlacklistBatcher INSTANCE = new BlacklistBatcher();
   @NotNull
   private static final ConcurrentHashMap<UUID, CompletableFuture<SeraphBlacklistData>> pendingLookups = new ConcurrentHashMap<>();
   private static final ScheduledExecutorService scheduledExecutorService = Executors.newSingleThreadScheduledExecutor(task -> {
      Thread thread = new Thread(task, "seraph-blacklist-batcher");
      thread.setDaemon(true);
      return thread;
   });
   @NotNull
   private static final Object lock = new Object();
   private static boolean flushScheduled;

   private BlacklistBatcher() {
   }

   @NotNull
   public final CompletableFuture<SeraphBlacklistData> request(@NotNull UUID id) {
      ConcurrentHashMap pending = pendingLookups;
      Function1 createFuture = it -> new CompletableFuture();
      CompletableFuture completableFuture = (CompletableFuture)pending.computeIfAbsent(id, key -> (CompletableFuture)createFuture.invoke(key));
      if (pendingLookups.size() >= 64) {
         this.flush();
      } else {
         this.scheduleFlush();
      }

      return completableFuture;
   }

   @Nullable
   @SneakyThrows
   public final SeraphBlacklistData lookupBlocking(@NotNull UUID id) {
      return this.request(id).get(20L, TimeUnit.SECONDS);
   }

   private final void scheduleFlush() {
      label33: {
         Object currentLock = lock;
         synchronized (currentLock) {
            if (!flushScheduled) {
               flushScheduled = true;
               break label33;
            }
         }

         return;
      }

      scheduledExecutorService.schedule(() -> INSTANCE.flush(), 60L, TimeUnit.MILLISECONDS);
   }

   private final void flush() {
      Object currentLock = lock;
      synchronized (currentLock) {
         flushScheduled = false;
      }

      Map batch = this.drainBatch();
      if (!batch.isEmpty()) {
         Seraph.INSTANCE.getExecutorService().submit(() -> {
            try {
               Map blacklistById = ApiClient.INSTANCE.fetchBlacklistBulk(CollectionsKt.toList(batch.keySet()));

               for (Entry entry1 : (Iterable<Entry>)batch.entrySet()) {
                  UUID uUID = (UUID)entry1.getKey();
                  CompletableFuture completableFuture = (CompletableFuture)entry1.getValue();
                  completableFuture.complete(blacklistById.get(uUID));
               }
            } catch (Throwable throwable) {
               SeraphInitializer.getLogger().error("Failed to look up a batch of blacklisted players", throwable);

               for (Entry failedEntry : (Iterable<Entry>)batch.entrySet()) {
                  CompletableFuture completableFuture = (CompletableFuture)failedEntry.getValue();
                  completableFuture.completeExceptionally(throwable);
               }
            }
         });
         if (!pendingLookups.isEmpty()) {
            this.scheduleFlush();
         }
      }
   }

   private final Map<UUID, CompletableFuture<SeraphBlacklistData>> drainBatch() {
      Object ignored = null;
      HashMap drained = new HashMap();
      Iterator iterator = pendingLookups.entrySet().iterator();

      while (iterator.hasNext() && drained.size() < 64) {
         Entry pendingEntry = (Entry)iterator.next();
         drained.put(pendingEntry.getKey(), pendingEntry.getValue());
         iterator.remove();
      }

      return drained;
   }
}
