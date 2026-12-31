package si.seraph.mod.overlay.hud;

import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.UUID;

import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import net.hypixel.data.type.GameType;
import net.minecraft.client.multiplayer.WorldClient;
import net.minecraft.client.network.NetworkPlayerInfo;
import net.minecraft.scoreboard.ScorePlayerTeam;
import net.minecraft.scoreboard.Scoreboard;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import si.seraph.mod.Seraph;
import si.seraph.mod.event.ClientTickEvent;
import si.seraph.mod.event.Subscribe;
import si.seraph.mod.overlay.Bedwars;
import si.seraph.mod.overlay.Duels;
import si.seraph.mod.overlay.PlayerData;
import si.seraph.mod.overlay.Skywars;
import si.seraph.mod.util.BedwarsTeam;
import si.seraph.mod.util.ChatUtil;
import si.seraph.mod.util.KotlinDefaults;

public final class DuelsStatsOverlay implements OverlaySession {
   private boolean modeDetected;
   @NotNull
   private final HashSet<String> seenNames = new HashSet<>();
   @NotNull
   private final Map<UUID, CachedTeam> cachedTeams = new LinkedHashMap<>();
   @Nullable
   private OverlayGameMode overlayGameMode;

   public final boolean isModeDetected() {
      return this.modeDetected;
   }

   public final void setModeDetected(boolean modeDetected) {
      this.modeDetected = modeDetected;
   }

   @Subscribe
   public final void onClientTick(@NotNull ClientTickEvent event) {
      if (!this.modeDetected) {
         if (Seraph.INSTANCE.getGameModeInfo().isPlaying(GameType.REPLAY)) {
            List sidebarLines = SidebarUtil.getSidebarLines();
            if (!sidebarLines.isEmpty()) {
               for (String line : (Iterable<String>)sidebarLines) {
                  if (KotlinDefaults.contains(line, "SkyWars", false, 2, null)) {
                     this.setOverlayGameMode(OverlayGameMode.Skywars);
                  } else if (KotlinDefaults.contains(line, "Bed Wars", false, 2, null)) {
                     this.setOverlayGameMode(OverlayGameMode.Bedwars);
                  } else if (KotlinDefaults.contains(line, "Duels", false, 2, null)) {
                     this.setOverlayGameMode(OverlayGameMode.Duels);
                  }
               }

               if (this.getOverlayGameMode() != null) {
                  this.modeDetected = true;
               }
            }
         }
      }
   }

   @Override
   public void collectPlayers(@NotNull PlayerCollector cb) {
      OverlayGameMode overlayGameMode = this.getOverlayGameMode();
      if (overlayGameMode != null) {
         OverlayGameMode gameMode = overlayGameMode;
         WorldClient worldClient = ChatUtil.getMinecraft().theWorld;
         if (worldClient != null) {
            Scoreboard worldScoreboard = worldClient.getScoreboard();
            if (worldScoreboard != null) {
               Scoreboard scoreboard = worldScoreboard;
               this.seenNames.clear();

               for (NetworkPlayerInfo networkPlayerInfo : ChatUtil.getPlayerInfos(ChatUtil.getMinecraft())) {
                  if (!Intrinsics.areEqual(networkPlayerInfo.getGameProfile().getId(), ChatUtil.getSessionUuid())) {
                     UUID uUID = networkPlayerInfo.getGameProfile().getId();
                     ScorePlayerTeam scorePlayerTeam = scoreboard.getPlayersTeam(networkPlayerInfo.getGameProfile().getName());
                     CachedTeam teamInfo;
                     if (scorePlayerTeam != null) {
                        BedwarsTeam bedwarsTeam = BedwarsTeam.Companion.findByPrefixOrWhite(scorePlayerTeam);
                        String colorPrefix = scorePlayerTeam.getColorPrefix();
                        String colorSuffix = scorePlayerTeam.getColorSuffix();
                        BedwarsTeam bedwars;
                        String prefix;
                        String suffix;
                        if (colorSuffix != null) {
                           suffix = colorSuffix;
                           prefix = colorPrefix;
                           bedwars = bedwarsTeam;
                        } else {
                           suffix = "";
                           prefix = colorPrefix;
                           bedwars = bedwarsTeam;
                        }

                        CachedTeam cachedTeam = new CachedTeam(bedwars, prefix, suffix);
                        this.cachedTeams.put(uUID, cachedTeam);
                        teamInfo = cachedTeam;
                     } else {
                        teamInfo = this.cachedTeams.get(uUID);
                     }

                     StringBuilder nameWithSuffix;
                     String suffixText;
                     label66: {
                        StringBuilder nameBuilder = new StringBuilder().append(networkPlayerInfo.getGameProfile().getName());
                        StringBuilder stringBuilder;
                        if (teamInfo == null) {
                           stringBuilder = nameBuilder;
                        } else {
                           String colorSuffix = teamInfo.getColorSuffix();
                           if (colorSuffix != null) {
                              suffixText = colorSuffix;
                              nameWithSuffix = nameBuilder;
                              break label66;
                           }

                           stringBuilder = nameBuilder;
                        }

                        suffixText = "";
                        nameWithSuffix = stringBuilder;
                     }

                     String formattedName = ChatUtil.stripFormatting(nameWithSuffix.append(suffixText).toString());
                     if (this.seenNames.add(formattedName.toLowerCase(Locale.ROOT))) {
                        switch (DuelsStatsOverlaySwitchMap.ordinalMap[gameMode.ordinal()]) {
                           case 1:
                              if (teamInfo != null) {
                                 BedwarsTeam bedwars = teamInfo.getBedwars();
                                 if (bedwars != null) {
                                    BedwarsTeam bedwarsTeam = bedwars;
                                    cb.addPlayer(formattedName, networkPlayerInfo, new Bedwars(bedwarsTeam));
                                 }
                              }
                              break;
                           case 2:
                              PlayerCollector playerCollector;
                              String skywarsName;
                              NetworkPlayerInfo skywarsInfo;
                              String teamPrefix;
                              if (teamInfo == null) {
                                 teamPrefix = null;
                                 skywarsInfo = networkPlayerInfo;
                                 skywarsName = formattedName;
                                 playerCollector = cb;
                              } else {
                                 teamPrefix = teamInfo.getColorPrefix();
                                 skywarsInfo = networkPlayerInfo;
                                 skywarsName = formattedName;
                                 playerCollector = cb;
                              }

                              playerCollector.addPlayer(skywarsName, skywarsInfo, new Skywars(teamPrefix));
                              break;
                           case 3:
                              PlayerCollector duelsCollector;
                              String duelsName;
                              NetworkPlayerInfo duelsInfo;
                              String duelsPrefix;
                              if (teamInfo == null) {
                                 duelsPrefix = null;
                                 duelsInfo = networkPlayerInfo;
                                 duelsName = formattedName;
                                 duelsCollector = cb;
                              } else {
                                 duelsPrefix = teamInfo.getColorPrefix();
                                 duelsInfo = networkPlayerInfo;
                                 duelsName = formattedName;
                                 duelsCollector = cb;
                              }

                              duelsCollector.addPlayer(duelsName, duelsInfo, new Duels(duelsPrefix));
                              break;
                           default:
                              throw new NoWhenBranchMatchedException();
                        }
                     }
                  }
               }

               return;
            }
         }
      }
   }

   @Override
   public boolean shouldDisplay(@NotNull PlayerData player) {
      return this.seenNames.contains(player.getName().toLowerCase(Locale.ROOT));
   }

   @Override
   public boolean isActive() {
      return this.getOverlayGameMode() != null;
   }

   @Nullable
   @Override
   public OverlayGameMode getOverlayGameMode() {
      return this.overlayGameMode;
   }

   public void setOverlayGameMode(@Nullable OverlayGameMode overlayGameMode) {
      this.overlayGameMode = overlayGameMode;
   }
}
