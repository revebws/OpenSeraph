package si.seraph.mod.network;

import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map.Entry;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import org.jetbrains.annotations.NotNull;

import si.seraph.mod.SeraphInitializer;
import si.seraph.mod.util.KotlinInterop;

public final class PlayerBatchSender {
   @NotNull
   public static final PlayerBatchSenderCompanion Companion = new PlayerBatchSenderCompanion(null);
   @NotNull
   private final ScheduledExecutorService scheduler;
   @NotNull
   private final Function1<OutgoingMessage, Unit> send;
   @NotNull
   private final Object lock;
   @NotNull
   private final LinkedHashMap<Shape, LinkedHashSet<UUID>> pendingBatches;
   private boolean flushScheduled;
   public static final int MAX_BATCH_SIZE = 128;

   public PlayerBatchSender(@NotNull ScheduledExecutorService scheduler, @NotNull Function1<? super OutgoingMessage, Unit> send) {
      this.scheduler = scheduler;
      this.send = (Function1)send;
      this.lock = new Object();
      this.pendingBatches = new LinkedHashMap<>();
   }

   public final void enqueue(@NotNull UUID id, boolean dontReply, @NotNull List<String> options) {
      Object monitor = this.lock;
      boolean batchFull;
      synchronized (monitor) {
         Map batches = this.pendingBatches;
         Shape shape = new Shape(dontReply, options);
         Object existing = batches.get(shape);
         Object batch;
         if (existing == null) {
            LinkedHashSet newBatch = new LinkedHashSet();
            batches.put(shape, newBatch);
            batch = newBatch;
         } else {
            batch = existing;
         }

         LinkedHashSet playerIds = (LinkedHashSet)batch;
         playerIds.add(id);
         batchFull = playerIds.size() >= 128;
      }

      if (batchFull) {
         this.flush();
      } else {
         this.scheduleFlush();
      }
   }

   public static void enqueue$default(PlayerBatchSender playerBatchSender, UUID uuid, boolean dontReply, List options, int mask, Object unused) {
      if ((mask & 2) != 0) {
         dontReply = false;
      }

      if ((mask & 4) != 0) {
         options = CollectionsKt.emptyList();
      }

      playerBatchSender.enqueue(uuid, dontReply, options);
   }

   public final void flush() {
      Object monitor = this.lock;
      LinkedHashMap drained;
      synchronized (monitor) {
         this.flushScheduled = false;
         if (this.pendingBatches.isEmpty()) {
            return;
         }

         LinkedHashMap snapshot = new LinkedHashMap<>(this.pendingBatches);
         this.pendingBatches.clear();
         drained = snapshot;
      }

      Map batchesToSend = drained;

      for (Entry entry : (Iterable<Entry>)batchesToSend.entrySet()) {
         Shape shape = (Shape)entry.getKey();
         LinkedHashSet playerIds = (LinkedHashSet)entry.getValue();

         for (Object chunk : CollectionsKt.chunked(playerIds, 128)) {
            List ids = (List)chunk;
            this.send.invoke(this.buildFetchMessage(shape, ids));
         }
      }
   }

   public final void clear() {
      Object monitor = this.lock;
      synchronized (monitor) {
         this.pendingBatches.clear();
      }
   }

   private final void scheduleFlush() {
      Object result = this.lock;
      synchronized (result) {
         if (this.flushScheduled) {
            return;
         }

         this.flushScheduled = true;
      }

      PlayerBatchSender playerBatchSender = this;

      try {
         result = playerBatchSender;
         result = KotlinInterop.constructResult(playerBatchSender.scheduler.schedule(() -> playerBatchSender.flush(), 60L, TimeUnit.MILLISECONDS));
      } catch (Throwable throwable) {
         result = KotlinInterop.constructResult(ResultKt.createFailure(throwable));
      }

      Throwable failure = KotlinInterop.exceptionOrNullResult(result);
      if (failure != null) {
         Object monitor = this.lock;
         synchronized (monitor) {
            this.flushScheduled = false;
         }

         SeraphInitializer.getLogger().warn("Could not schedule a player batch, sending it straight away", failure);
         this.flush();
      }
   }

   private final OutgoingMessage buildFetchMessage(Shape shape, List<UUID> ids) {
      return ids.size() == 1
         ? new PlayerFetch(CollectionsKt.first(ids), shape.isDontReply(), shape.getOptions(), 0, 8, null)
         : new PlayersFetch(ids, shape.isDontReply(), shape.getOptions(), 0, 8, null);
   }
}
