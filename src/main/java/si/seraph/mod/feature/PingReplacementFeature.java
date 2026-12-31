package si.seraph.mod.feature;

import java.util.LinkedHashMap;
import java.util.Map;
import java.util.UUID;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import net.hypixel.data.type.GameType;
import org.apache.commons.lang3.mutable.MutableInt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import si.seraph.mod.Seraph;
import si.seraph.mod.SeraphInitializer;
import si.seraph.mod.api.Data;
import si.seraph.mod.api.PingData;
import si.seraph.mod.api.PingDataSource;
import si.seraph.mod.api.PlayerCache;
import si.seraph.mod.event.Subscribe;
import si.seraph.mod.event.WorldUnloadEvent;
import si.seraph.mod.util.ChatUtil;
import si.seraph.mod.util.GameModeInfo;

public final class PingReplacementFeature {
   @NotNull
   public static final PingReplacementFeature INSTANCE = new PingReplacementFeature();
   @NotNull
   private static final Map<UUID, MutableInt> pingByPlayer = new LinkedHashMap<>();

   private PingReplacementFeature() {
   }

   @NotNull
   public final Map<UUID, MutableInt> getPingByPlayer() {
      return pingByPlayer;
   }

   @Subscribe
   public final void onWorldUnload(@NotNull WorldUnloadEvent event) {
      pingByPlayer.clear();
   }

   @Nullable
   public final Integer getPing(@NotNull UUID id) {
      GameModeInfo gameModeInfo = Seraph.INSTANCE.getGameModeInfo();
      if (gameModeInfo.isOnHypixel()
         && gameModeInfo.getLobbyName() == null
         && gameModeInfo.getServerType() instanceof GameType
         && gameModeInfo.getServerType() != GameType.BEDWARS
         && Seraph.INSTANCE.getSettingsView().isReplacePingData()) {
         Map cache = pingByPlayer;
         Function1 fetchPing = it -> {
            MutableInt mutableInt = new MutableInt(-1);
            ChatUtil.thenAcceptOnMainThread(PlayerCache.INSTANCE.get(id, PingDataSource.INSTANCE), seraphPingData -> {
               MutableInt target;
               Integer averagePing;
               label18: {
                  MutableInt fallbackTarget;
                  if (seraphPingData == null) {
                     fallbackTarget = mutableInt;
                  } else {
                     Data data = seraphPingData.getData();
                     if (data == null) {
                        fallbackTarget = mutableInt;
                     } else {
                        PingData pingData = data.getToday();
                        if (pingData != null) {
                           averagePing = pingData.getAvg();
                           target = mutableInt;
                           break label18;
                        }

                        fallbackTarget = mutableInt;
                     }
                  }

                  averagePing = null;
                  target = fallbackTarget;
               }

               target.setValue(averagePing.intValue());
               return Unit.INSTANCE;
            }).exceptionally(throwable -> {
               SeraphInitializer.getLogger().error(throwable);
               return null;
            });
            return mutableInt;
         };
         return ((MutableInt)cache.computeIfAbsent(id, key -> (MutableInt)fetchPing.invoke(key))).intValue();
      } else {
         return null;
      }
   }
}
