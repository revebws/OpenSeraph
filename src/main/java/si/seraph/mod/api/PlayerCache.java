package si.seraph.mod.api;

import java.util.UUID;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ConcurrentHashMap;

import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

import si.seraph.mod.Seraph;
import si.seraph.mod.event.HypixelLocationUpdateEvent;
import si.seraph.mod.event.ServerDisconnectEvent;
import si.seraph.mod.event.Subscribe;
import si.seraph.mod.event.WorldUnloadEvent;
import si.seraph.mod.util.BiConsumerAdapter;
import si.seraph.mod.util.ChatUtil;
import si.seraph.mod.util.LazyValue;

public final class PlayerCache {
   @NotNull
   public static final PlayerCache INSTANCE = new PlayerCache();
   @NotNull
   private static final ConcurrentHashMap<Pair<PlayerDataSource<?>, UUID>, CompletableFuture<?>> cachedRequests = new ConcurrentHashMap<>();
   @NotNull
   private static final LazyValue lazyValue = new LazyValue();

   private PlayerCache() {
   }

   private final boolean isOnHypixel() {
      return Seraph.INSTANCE.isInitialized() && Seraph.INSTANCE.getGameModeInfo().isOnHypixel();
   }

   @NotNull
   public final <T> CompletableFuture<T> get(@NotNull UUID uuid, @NotNull PlayerDataSource<? extends T> key) {
      Pair cacheKey = TuplesKt.to(key, uuid);
      ConcurrentHashMap requests = cachedRequests;
      Function1 startFetch = it -> {
         CompletableFuture completableFuture = ChatUtil.supplyAsync(Seraph.INSTANCE, () -> (T)key.fetch(uuid));
         Function2 callback = new EvictFailedFetchCallback(cacheKey);
         CompletableFuture trackedFuture = completableFuture.whenCompleteAsync(new BiConsumerAdapter(callback), Seraph.INSTANCE.getExecutorService());
         Function1 evictIfRejected = fetched -> {
            Intrinsics.checkNotNull(key, "null cannot be cast to non-null type si.seraph.mod.api.CacheKey<kotlin.Any?>");
            if (((PlayerDataSource)key).shouldEvict(fetched)) {
               cachedRequests.remove(cacheKey);
            }

            return fetched;
         };
         return trackedFuture.thenApply(completed -> evictIfRejected.invoke(completed));
      };
      Object ifAbsent = requests.computeIfAbsent(cacheKey, missingKey -> (CompletableFuture)startFetch.invoke(missingKey));
      Intrinsics.checkNotNull(ifAbsent, "null cannot be cast to non-null type java.util.concurrent.CompletableFuture<T of si.seraph.mod.api.PlayerCache.get>");
      return (CompletableFuture<T>)ifAbsent;
   }

   @Subscribe
   public final void onLocationUpdate(@NotNull HypixelLocationUpdateEvent event) {
      if (lazyValue.updateIfChanged(Seraph.INSTANCE.getGameModeInfo().getHypixelLocation())) {
         cachedRequests.clear();
      }
   }

   @Subscribe
   public final void onWorldUnload(@NotNull WorldUnloadEvent event) {
      if (!this.isOnHypixel()) {
         lazyValue.reset();
         cachedRequests.clear();
      }
   }

   @Subscribe
   public final void onServerDisconnect(@NotNull ServerDisconnectEvent event) {
      lazyValue.reset();
      cachedRequests.clear();
   }

   public static final ConcurrentHashMap getCachedRequests() {
      return cachedRequests;
   }
}
