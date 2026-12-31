package si.seraph.mod.feature;

import java.util.HashSet;
import java.util.Map.Entry;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.CompletionStage;

import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import net.hypixel.data.type.GameType;
import net.hypixel.data.type.ServerType;
import net.minecraft.client.network.NetworkPlayerInfo;
import net.minecraft.util.EnumChatFormatting;
import org.apache.logging.log4j.Logger;
import org.jetbrains.annotations.NotNull;

import si.seraph.mod.Seraph;
import si.seraph.mod.SeraphInitializer;
import si.seraph.mod.api.ApiClient;
import si.seraph.mod.api.BlacklistDataSource;
import si.seraph.mod.api.HypixelData;
import si.seraph.mod.api.HypixelDataSource;
import si.seraph.mod.api.PlayerCache;
import si.seraph.mod.command.StatsCommand;
import si.seraph.mod.event.ClientTickEvent;
import si.seraph.mod.event.Subscribe;
import si.seraph.mod.event.WorldUnloadEvent;
import si.seraph.mod.overlay.PlayerData;
import si.seraph.mod.settings.SettingsView;
import si.seraph.mod.util.AsyncStates;
import si.seraph.mod.util.BedwarsPrestige;
import si.seraph.mod.util.BedwarsPrestigeCompanion;
import si.seraph.mod.util.ChatUtil;
import si.seraph.mod.util.ColorPalette;
import si.seraph.mod.util.GameModeInfo;
import si.seraph.mod.util.SkinTextureDecoder;
import si.seraph.mod.util.SoundPlayer;
import si.seraph.mod.util.TextUtil;

public final class HypixelLocationTracker {
   @NotNull
   private final HashSet<UUID> checkedPlayers = new HashSet<>();
   @NotNull
   private Object sessionToken = new Object();
   private int tickCounter;

   @NotNull
   public final HashSet<UUID> getCheckedPlayers() {
      return this.checkedPlayers;
   }

   private final GameModeInfo getGameModeInfo() {
      return Seraph.INSTANCE.getGameModeInfo();
   }

   private final SettingsView getSettingsView() {
      return Seraph.INSTANCE.getSettingsView();
   }

   @Subscribe
   public final void onWorldUnload(@NotNull WorldUnloadEvent event) {
      this.checkedPlayers.clear();
      this.sessionToken = new Object();
      this.tickCounter = 0;
   }

   @Subscribe
   public final void onClientTick(@NotNull ClientTickEvent event) {
      int tick = this.tickCounter++;
      if (tick % 10 == 0) {
         if (this.getGameModeInfo().isOnHypixel()) {
            Object currentSession = this.sessionToken;

            for (Object info : ChatUtil.getPlayerInfos(ChatUtil.getMinecraft())) {
               NetworkPlayerInfo networkPlayerInfo = (NetworkPlayerInfo)info;
               UUID uUID = networkPlayerInfo.getGameProfile().getId();
               if (!Intrinsics.areEqual(uUID, ChatUtil.getMinecraft().thePlayer.getUniqueID())
                  && (!GameModeInfo.isInLobby$default(Seraph.INSTANCE.getGameModeInfo(), null, 1, null) || !ChatUtil.isNpc(networkPlayerInfo))
                  && networkPlayerInfo.getPlayerTeam() != null
                  && this.checkedPlayers.add(uUID)) {
                  String playerName = ChatUtil.getMinecraft().ingameGUI.getTabList().getPlayerName(networkPlayerInfo);
                  if (uUID.version() == 4) {
                     Seraph.INSTANCE.getSeraphWebSocketClient().requestPlayer(uUID, true);
                     this.checkBlacklist(uUID, currentSession, playerName, "WORLD");
                  } else if (uUID.version() == 1
                     && Seraph.INSTANCE.getSettingsView().isNicknameAlertsInLobbies()
                     && Seraph.INSTANCE.getSettingsView().isNicknameAlerts()
                     && GameModeInfo.isInLobby$default(Seraph.INSTANCE.getGameModeInfo(), null, 1, null)) {
                     String message = this.formatNickAlert("lobby", playerName, "");
                     ChatUtil.sendMessage(message);
                     AutoTextFeature.INSTANCE.queueMessage(message);
                     if (this.getSettingsView().isBlacklistAlertsPlaySound()) {
                        SoundPlayer.play$default(SoundPlayer.INSTANCE, Seraph.INSTANCE.getSettingsView().getBlacklistAlertsSound(), 0.0F, 0.0F, 6, null);
                     }
                  }

                  if (ChatUtil.isNicked(networkPlayerInfo)) {
                     String nameOrId = SkinTextureDecoder.INSTANCE.resolveNick(networkPlayerInfo.getGameProfile()).component2();
                     String realNameSuffix = nameOrId != null
                        ? "§r" + Seraph.INSTANCE.getSettingsView().getPrimaryColor() + " -> " + EnumChatFormatting.YELLOW + nameOrId
                        : "";

                     if (Seraph.INSTANCE.getSettingsView().isNicknameAlerts()) {
                        String message = this.formatNickAlert("game", playerName, realNameSuffix);
                        ChatUtil.sendMessage(message);
                        AutoTextFeature.INSTANCE.queueMessage(message);
                     }

                     if (nameOrId != null) {
                        CompletableFuture completableFuture = ChatUtil.supplyAsync(Seraph.INSTANCE, () -> {
                           Pair lookup = ApiClient.INSTANCE.resolveProfile(nameOrId);
                           if (lookup != null) {
                              UUID resolvedId = (UUID)lookup.getSecond();
                              if (resolvedId != null) {
                                 return resolvedId;
                              }
                           }

                           throw new IllegalStateException(("Failed to fetch uuid for denicked player " + nameOrId).toString());
                        });
                        Function1 fetchStats = uuid -> PlayerCache.INSTANCE.get((UUID)uuid, HypixelDataSource.INSTANCE);
                        ChatUtil.thenAcceptOnMainThread(
                           completableFuture.thenCompose(id -> (CompletionStage<HypixelData>)fetchStats.invoke(id)),
                           hypixelData -> {
                              if (!Intrinsics.areEqual(currentSession, this.sessionToken)) {
                                 return Unit.INSTANCE;
                              } else if (((HypixelData)hypixelData).getError() != null) {
                                 Logger logger = SeraphInitializer.getLogger();
                                 Object[] logArgs = new Object[]{nameOrId, ((HypixelData)hypixelData).getError()};
                                 logger.warn("Could not fetch hypixel data for the denicked {}: {}", logArgs);
                                 return Unit.INSTANCE;
                              } else {
                                 ServerType serverType = Seraph.INSTANCE.getGameModeInfo().getServerType();
                                 String message;
                                 if (serverType == GameType.BEDWARS) {
                                    message = ((HypixelData)hypixelData).getRankPrefix()
                                       + nameOrId
                                       + ' '
                                       + BedwarsPrestigeCompanion.formatWithSchemeDefault(
                                          BedwarsPrestige.Companion, ((HypixelData)hypixelData).getStars(), ((HypixelData)hypixelData).getActivePrestige(), ((HypixelData)hypixelData).getActiveStar(), null, 8, null
                                       )
                                       + "§r§7 | §fFKDR: "
                                       + StatsCommand.INSTANCE.formatStat(ColorPalette.INSTANCE.getCommandRatioRules(), ((HypixelData)hypixelData).getFinalKills(), ((HypixelData)hypixelData).getFinalDeaths());
                                 } else if (serverType == GameType.SKYWARS) {
                                    message = ((HypixelData)hypixelData).getRankPrefix()
                                       + nameOrId
                                       + ' '
                                       + ((HypixelData)hypixelData).getFormattedSkywarsLevel()
                                       + "§r§7 | §fKDR: "
                                       + StatsCommand.INSTANCE.formatStat(ColorPalette.INSTANCE.getCommandRatioRules(), ((HypixelData)hypixelData).getSkywarsKills(), ((HypixelData)hypixelData).getSkywarsDeaths());
                                 } else if (serverType == GameType.DUELS) {
                                    message = ((HypixelData)hypixelData).getRankPrefix()
                                       + nameOrId
                                       + "§r§7 | §fWLR: "
                                       + StatsCommand.INSTANCE.formatStat(ColorPalette.INSTANCE.getCommandRatioRules(), ((HypixelData)hypixelData).getDuelsWins(), ((HypixelData)hypixelData).getDuelsLosses());
                                 } else {
                                    message = ((HypixelData)hypixelData).getRankPrefix() + nameOrId;
                                 }

                                 ChatUtil.sendMessage(message);
                                 AutoTextFeature.INSTANCE.queueMessage(message);
                                 return Unit.INSTANCE;
                              }
                           }
                        );
                     }
                  }
               }
            }

            Map overlayPlayers = Seraph.INSTANCE.getOverlayManager().getTrackedPlayers();

            for (Entry entry : (Iterable<Entry>)overlayPlayers.entrySet()) {
               PlayerData playerData = (PlayerData)entry.getValue();
               checkOverlayPlayer(this, currentSession, playerData);
            }

            overlayPlayers = Seraph.INSTANCE.getOverlayManager().getManualPlayers();

            for (Entry entry1 : (Iterable<Entry>)overlayPlayers.entrySet()) {
               PlayerData playerData = (PlayerData)entry1.getValue();
               checkOverlayPlayer(this, currentSession, playerData);
            }
         }
      }
   }

   private final String formatNickAlert(String location, String playerName, String realName) {
      Pair[] pairs = new Pair[]{
         TuplesKt.to("location", location),
         TuplesKt.to("player", playerName),
         TuplesKt.to("real_name", realName),
         TuplesKt.to("primary", String.valueOf(Seraph.INSTANCE.getSettingsView().getPrimaryColor())),
         TuplesKt.to("accent", String.valueOf(Seraph.INSTANCE.getSettingsView().getAccentColor()))
      };
      return TextUtil.fillPlaceholders(Seraph.INSTANCE.getSettingsView().getNicknameAlertMessage(), MapsKt.mapOf(pairs));
   }

   public final void checkBlacklist(@NotNull UUID id, @NotNull Object currentSession, @NotNull String playerName, @NotNull String source) {
      ChatUtil.thenAcceptOnMainThread(
         PlayerCache.INSTANCE.get(id, BlacklistDataSource.INSTANCE),
         seraphBlacklistData -> {
            if (!Intrinsics.areEqual(currentSession, this.sessionToken) || seraphBlacklistData == null) {
               return Unit.INSTANCE;
            } else if (!this.getSettingsView().isBlacklistAlerts()) {
               return Unit.INSTANCE;
            } else if (!this.getSettingsView().isBlacklistAlertsTeammate() && ChatUtil.isTeammate(playerName)) {
               return Unit.INSTANCE;
            } else if (!this.getSettingsView().isBlacklistAlertsInLobbies()
               && this.getGameModeInfo().getLobbyName() != null
               && !Intrinsics.areEqual(source, "OVERLAY")) {
               return Unit.INSTANCE;
            } else {
               if (seraphBlacklistData.isVerified() || !this.getSettingsView().isBlacklistAlertsVerifiedOnly()) {
                  AutoTextFeature.INSTANCE.queueMessage(ChatUtil.getStrippedText(ChatUtil.sendBlacklistAlert(playerName, seraphBlacklistData)));
               }

               if (this.getSettingsView().isBlacklistAlertsPlaySound()) {
                  SoundPlayer.play$default(SoundPlayer.INSTANCE, Seraph.INSTANCE.getSettingsView().getBlacklistAlertsSound(), 0.0F, 0.0F, 6, null);
               }

               return Unit.INSTANCE;
            }
         }
      );
   }

   private static final void checkOverlayPlayer(HypixelLocationTracker hypixelLocationTracker, Object currentSession, PlayerData playerData) {
      UUID resolvedId = AsyncStates.getOrNull(playerData.getUuid());
      if (resolvedId != null) {
         UUID uUID = resolvedId;
         if (hypixelLocationTracker.checkedPlayers.add(uUID)) {
            hypixelLocationTracker.checkBlacklist(uUID, currentSession, playerData.getName(), "OVERLAY");
         }
      }
   }
}
