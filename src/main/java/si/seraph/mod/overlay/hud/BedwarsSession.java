package si.seraph.mod.overlay.hud;

import java.util.LinkedHashMap;
import java.util.Map;
import java.util.UUID;

import kotlin.jvm.internal.Intrinsics;
import kotlin.text.MatchGroup;
import kotlin.text.MatchGroupCollection;
import kotlin.text.MatchResult;
import kotlin.text.Regex;
import net.minecraft.client.multiplayer.WorldClient;
import net.minecraft.client.network.NetHandlerPlayClient;
import net.minecraft.client.network.NetworkPlayerInfo;
import net.minecraft.network.play.server.S02PacketChat;
import net.minecraft.scoreboard.ScorePlayerTeam;
import net.minecraft.scoreboard.Scoreboard;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import si.seraph.mod.Seraph;
import si.seraph.mod.event.ClientTickEvent;
import si.seraph.mod.event.PacketReceiveEvent;
import si.seraph.mod.event.Subscribe;
import si.seraph.mod.overlay.Bedwars;
import si.seraph.mod.overlay.ModeOverlay;
import si.seraph.mod.overlay.PlayerData;
import si.seraph.mod.overlay.PlayerDataExtensions;
import si.seraph.mod.util.BedwarsTeam;
import si.seraph.mod.util.BedwarsTeamCompanion;
import si.seraph.mod.util.ChatUtil;
import si.seraph.mod.util.GeneratorTimings;
import si.seraph.mod.util.GeneratorTimingsCompanion;
import si.seraph.mod.util.KotlinDefaults;

public final class BedwarsSession implements OverlaySession {
   @NotNull
   public static final BedwarsSessionCompanion companion = new BedwarsSessionCompanion(null);
   @Nullable
   private final String serverMode;
   public GameData value;
   @NotNull
   private final OverlayGameMode overlayGameMode;
   @NotNull
   private final Map<UUID, BedwarsTeam> cachedTeams;
   @NotNull
   private static final Regex chatMessagePattern = new Regex("^(?:(?:§\\w)*\\[[^\\s\\]]+](?:§\\w)* )?(?:§\\w)*(\\w+)(?:§\\w)*: [^§]*(?:§r)?$");

   public BedwarsSession(@Nullable String serverMode) {
      this.serverMode = serverMode;
      this.overlayGameMode = OverlayGameMode.Bedwars;
      this.cachedTeams = new LinkedHashMap<>();
   }

   @Nullable
   public final String getServerMode() {
      return this.serverMode;
   }

   @NotNull
   public final GameData getGame() {
      if (this.value != null) {
         return this.value;
      } else {
         Intrinsics.throwUninitializedPropertyAccessException("game");
         return null;
      }
   }

   public final void setValue(@NotNull GameData value) {
      this.value = value;
   }

   @NotNull
   @Override
   public OverlayGameMode getOverlayGameMode() {
      return this.overlayGameMode;
   }

   @Override
   public void collectPlayers(@NotNull PlayerCollector cb) {
      if (this.value != null && Seraph.INSTANCE.getGameModeInfo().getMode() != null) {
         WorldClient worldClient = ChatUtil.getMinecraft().theWorld;
         if (worldClient == null) {
            return;
         }

         Scoreboard worldScoreboard = worldClient.getScoreboard();
         if (worldScoreboard == null) {
            return;
         }

         Scoreboard scoreboard = worldScoreboard;

         for (NetworkPlayerInfo networkPlayerInfo : ChatUtil.getPlayerInfos(ChatUtil.getMinecraft())) {
            UUID uUID = networkPlayerInfo.getGameProfile().getId();
            ScorePlayerTeam scorePlayerTeam = scoreboard.getPlayersTeam(networkPlayerInfo.getGameProfile().getName());
            BedwarsTeam scoreboardTeam;
            if (scorePlayerTeam != null) {
               BedwarsTeamCompanion bedwarsTeamCompanion = BedwarsTeam.Companion;
               scoreboardTeam = bedwarsTeamCompanion.findByPrefix(scorePlayerTeam);
            } else {
               scoreboardTeam = null;
            }

            BedwarsTeam bedwarsTeam = scoreboardTeam;
            if (bedwarsTeam != null) {
               this.cachedTeams.put(uUID, bedwarsTeam);
            }

            BedwarsTeam knownTeam = bedwarsTeam;
            if (bedwarsTeam == null) {
               knownTeam = this.cachedTeams.get(uUID);
               if (knownTeam == null) {
                  continue;
               }
            }

            BedwarsTeam team = knownTeam;
            cb.addPlayer(networkPlayerInfo, new Bedwars(team));
         }
      } else if (Seraph.INSTANCE.getGameModeInfo().getMode() != null
         && KotlinDefaults.contains(Seraph.INSTANCE.getGameModeInfo().getMode(), "PRACTICE", false, 2, null)) {
         NetworkPlayerInfo networkPlayerInfo = ChatUtil.getMinecraft().getNetHandler().getPlayerInfo(ChatUtil.getMinecraft().thePlayer.getName());
         if (networkPlayerInfo != null) {
            cb.addPlayer(networkPlayerInfo, null);
         }
      }
   }

   @Subscribe
   public final void onClientTick(@NotNull ClientTickEvent event) {
      if (this.value == null && Intrinsics.areEqual(ChatUtil.getSidebarObjectiveName(), "BForeboard")) {
         GeneratorTimings parsedTimings;
         if (this.serverMode != null) {
            String mode = this.serverMode;
            GeneratorTimingsCompanion generatorTimingsCompanion = GeneratorTimings.Companion;
            parsedTimings = generatorTimingsCompanion.forMode(mode);
         } else {
            parsedTimings = null;
         }

         GeneratorTimings generatorTimings = parsedTimings;
         this.setValue(new GameData(generatorTimings));
      }
   }

   private final boolean isInsideBoldText(String text, int endIndex) {
      CharSequence precedingText = text.subSequence(0, endIndex);
      return KotlinDefaults.lastIndexOf(precedingText, "§l", 0, false, 6, null) > KotlinDefaults.lastIndexOf(precedingText, "§r", 0, false, 6, null);
   }

   @Subscribe
   public final void onPacketReceive(@NotNull PacketReceiveEvent event) {
      if (event.getPacket() instanceof S02PacketChat && this.value == null && Seraph.INSTANCE.getSettingsView().getBedwarsOverlay().isEnabled()) {
         String formattedText = ((S02PacketChat)event.getPacket()).getChatComponent().getFormattedText();
         MatchResult matchResult = chatMessagePattern.matchEntire(formattedText);
         if (matchResult == null) {
            return;
         }

         MatchGroupCollection groups = matchResult.getGroups();
         if (groups == null) {
            return;
         }

         MatchGroupCollection matchGroupCollection = groups;
         MatchGroup nameGroup = matchGroupCollection.get(1);
         if (nameGroup == null) {
            return;
         }

         MatchGroup matchGroup = nameGroup;
         if (!this.isInsideBoldText(formattedText, matchGroup.getRange().getFirst()) && !Seraph.INSTANCE.getOverlayManager().hasPlayer(matchGroup.getValue())) {
            Seraph.INSTANCE.getOverlayManager().addPlayer(matchGroup.getValue(), null);
         }
      }
   }

   @Override
   public boolean isActive() {
      return this.value != null;
   }

   @NotNull
   @Override
   public ModeOverlay decorateOverlay(@NotNull ModeOverlay overlay) {
      return new GeneratorTimerOverlay(overlay, this);
   }

   @Override
   public boolean shouldDisplay(@NotNull PlayerData player) {
      return this.value == null || PlayerDataExtensions.isInTabList(player) || this.isNameInTabList(player.getName());
   }

   private final boolean isNameInTabList(String playerName) {
      NetHandlerPlayClient netHandlerPlayClient = ChatUtil.getMinecraft().getNetHandler();
      return (netHandlerPlayClient != null ? netHandlerPlayClient.getPlayerInfo(playerName) : null) != null;
   }

   public static final Regex accessChatMessagePattern() {
      return chatMessagePattern;
   }
}
