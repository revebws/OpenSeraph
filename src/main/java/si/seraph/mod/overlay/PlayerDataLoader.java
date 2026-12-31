package si.seraph.mod.overlay;

import java.util.UUID;
import java.util.concurrent.CompletableFuture;

import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import si.seraph.mod.Seraph;
import si.seraph.mod.api.ApiClient;
import si.seraph.mod.command.NicknamedPlayer;
import si.seraph.mod.util.BiConsumerAdapter;
import si.seraph.mod.util.ChatUtil;
import si.seraph.mod.util.FutureUtil;
import si.seraph.mod.util.KotlinInterop;

public final class PlayerDataLoader {
   @NotNull
   public final PlayerData load(
      @NotNull String name,
      @NotNull PlayerIdSource id,
      @Nullable InGamePlayerData inGamePlayerData,
      @Nullable NicknamedPlayer nicknamedPlayer,
      boolean blocking,
      @Nullable Function1<? super PlayerData, Unit> callback
   ) {
      CompletableFuture lookupFuture = null;
      PlayerData playerData = new PlayerData(name, null, null, null, null, null, null, null, nicknamedPlayer, null, inGamePlayerData, false, 2814, null);
      CompletableFuture completableFuture;
      if (id instanceof Trusted) {
         completableFuture = CompletableFuture.completedFuture(((Trusted)id).getId());
      } else if (id instanceof NickResolved) {
         completableFuture = CompletableFuture.completedFuture(((NickResolved)id).getId());
      } else if (Intrinsics.areEqual(id, NickedPlayerId.INSTANCE)) {
         completableFuture = FutureUtil.failedFuture(new OverlayFetchException());
      } else {
         if (!Intrinsics.areEqual(id, LookupPlayerId.INSTANCE)) {
            throw new NoWhenBranchMatchedException();
         }

         lookupFuture = ChatUtil.supplyAsync(Seraph.INSTANCE, () -> ApiClient.INSTANCE.resolveProfile(name));
         Function1 extractUuid = lookup -> {
            if (lookup != null) {
               UUID uUID = (UUID)((Pair)lookup).getSecond();
               if (uUID != null) {
                  return uUID;
               }
            }

            throw KotlinInterop.sneakyThrow(new PlayerLookupException());
         };
         completableFuture = lookupFuture.thenApply(lookup -> (UUID)extractUuid.invoke(lookup));
      }

      Function2 onUuidResolved = new UuidResolvedCallback(playerData, callback, blocking, name);
      completableFuture.whenCompleteAsync(new BiConsumerAdapter(onUuidResolved), Seraph.INSTANCE.getExecutorService());
      return playerData;
   }

   public static PlayerData load$default(
      PlayerDataLoader playerDataLoader,
      String name,
      PlayerIdSource playerIdSource,
      InGamePlayerData inGamePlayerData,
      NicknamedPlayer nicknamedPlayer,
      boolean blocking,
      Function1 callback,
      int mask,
      Object unused
   ) {
      if ((mask & 16) != 0) {
         blocking = false;
      }

      if ((mask & 32) != 0) {
         callback = null;
      }

      return playerDataLoader.load(name, playerIdSource, inGamePlayerData, nicknamedPlayer, blocking, callback);
   }
}
