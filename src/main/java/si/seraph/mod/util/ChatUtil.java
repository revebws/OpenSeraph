package si.seraph.mod.util;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.UUID;
import java.util.concurrent.CompletableFuture;
import java.util.function.BiConsumer;
import java.util.function.Consumer;

import com.mojang.authlib.GameProfile;
import io.sentry.Sentry;
import kotlin.Pair;
import kotlin.Result;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.sequences.Sequence;
import kotlin.sequences.SequencesKt;
import kotlin.text.StringsKt;
import net.hypixel.data.type.GameType;
import net.hypixel.data.type.ServerType;
import net.minecraft.client.Minecraft;
import net.minecraft.client.entity.EntityPlayerSP;
import net.minecraft.client.gui.GuiIngame;
import net.minecraft.client.multiplayer.WorldClient;
import net.minecraft.client.network.NetHandlerPlayClient;
import net.minecraft.client.network.NetworkPlayerInfo;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.event.HoverEvent.Action;
import net.minecraft.event.HoverEvent;
import net.minecraft.network.play.server.S02PacketChat;
import net.minecraft.scoreboard.ScoreObjective;
import net.minecraft.scoreboard.ScorePlayerTeam;
import net.minecraft.scoreboard.Scoreboard;
import net.minecraft.util.ChatComponentText;
import net.minecraft.util.ChatStyle;
import net.minecraft.util.EnumChatFormatting;
import net.minecraft.util.IChatComponent;
import net.minecraft.util.Session;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import si.seraph.mod.Seraph;
import si.seraph.mod.SeraphInitializer;
import si.seraph.mod.api.SeraphBlacklistData;

public final class ChatUtil {
   @NotNull
   public static final EnumChatFormatting primaryColor() {
      return Seraph.INSTANCE.getSettingsView().getPrimaryColor();
   }

   @NotNull
   public static final EnumChatFormatting accentColor() {
      return Seraph.INSTANCE.getSettingsView().getAccentColor();
   }

   @NotNull
   public static final String chatPrefix() {
      String chatPrefix = Seraph.INSTANCE.getSettingsView().getChatPrefix();
      Pair[] pairs = new Pair[]{TuplesKt.to("primary", String.valueOf(primaryColor())), TuplesKt.to("accent", String.valueOf(accentColor()))};
      return TextUtil.fillPlaceholders(chatPrefix, MapsKt.mapOf(pairs));
   }

   public static final void sendMessage(@NotNull String message) {
      EntityPlayerSP entityPlayerSP = Minecraft.getMinecraft().thePlayer;
      if (entityPlayerSP != null) {
         entityPlayerSP.addChatMessage(new ChatComponentText(chatPrefix() + KotlinDefaults.replace(message, "\n", '\n' + chatPrefix(), false, 4, null)));
      }
   }

   public static final void sendComponent(@NotNull IChatComponent component) {
      EntityPlayerSP entityPlayerSP = Minecraft.getMinecraft().thePlayer;
      if (entityPlayerSP != null) {
         entityPlayerSP.addChatMessage(new ChatComponentText(chatPrefix()).appendSibling(component));
      }
   }

   @NotNull
   public static final List<String> getOtherPlayerNames() {
      NetHandlerPlayClient netHandlerPlayClient = getMinecraft().getNetHandler();
      if (netHandlerPlayClient != null) {
         Collection playerInfoMap = netHandlerPlayClient.getPlayerInfoMap();
         if (playerInfoMap != null) {
            Collection playerInfos = playerInfoMap;
            EntityPlayerSP thePlayer = getMinecraft().thePlayer;
            if (thePlayer == null) {
               return CollectionsKt.emptyList();
            }

            EntityPlayerSP entityPlayerSP = thePlayer;
            Iterable iterable = playerInfos;
            ArrayList collected = new ArrayList();

            for (Object element : iterable) {
               NetworkPlayerInfo networkPlayerInfo = (NetworkPlayerInfo)element;
               boolean isOtherPlayer = networkPlayerInfo.getGameProfile() != null
                  && !isNpc(networkPlayerInfo)
                  && !Intrinsics.areEqual(networkPlayerInfo.getGameProfile(), entityPlayerSP.getGameProfile());

               if (isOtherPlayer) {
                  collected.add(element);
               }
            }

            iterable = collected;
            collected = new ArrayList(CollectionsKt.collectionSizeOrDefault(iterable, 10));

            for (Object playerElement : iterable) {
               NetworkPlayerInfo networkPlayerInfo = (NetworkPlayerInfo)playerElement;
               collected.add(stripFormatting(networkPlayerInfo.getGameProfile().getName()));
            }

            return collected;
         }
      }

      return CollectionsKt.emptyList();
   }

   @NotNull
   public static final String getStrippedText(@NotNull IChatComponent receiver) {
      return stripFormatting(receiver.getUnformattedText());
   }

   public static final void showTitle(@NotNull String title, @NotNull String subtitle, int stayTicks, int fadeInTicks, int fadeOutTicks) {
      GuiIngame guiIngame = getMinecraft().ingameGUI;
      if (guiIngame != null) {
         guiIngame.displayTitle(title, subtitle, fadeInTicks, stayTicks, fadeOutTicks);
      }
   }

   public static void showTitle$default(String self, String subtitle, int stayTicks, int fadeInTicks, int fadeOutTicks, int mask, Object unused) {
      if ((mask & 4) != 0) {
         stayTicks = 100;
      }

      if ((mask & 8) != 0) {
         fadeInTicks = 0;
      }

      if ((mask & 16) != 0) {
         fadeOutTicks = 0;
      }

      showTitle(self, subtitle, stayTicks, fadeInTicks, fadeOutTicks);
   }

   public static final boolean isChatMessage(@NotNull S02PacketChat receiver) {
      return !(receiver.getType() != 1 && receiver.getType() != 0);
   }

   @NotNull
   public static final Minecraft getMinecraft() {
      return Minecraft.getMinecraft();
   }

   @NotNull
   public static final IChatComponent sendBlacklistAlert(@NotNull String displayName, @NotNull SeraphBlacklistData blacklist) {
      CharSequence updatedReportBy = blacklist.getUpdatedReportBy();
      String reporter = !(!(updatedReportBy != null && !StringsKt.isBlank(updatedReportBy))) ? blacklist.getUpdatedReportBy() : blacklist.getReportBy();

      String blacklistAlertMessage = Seraph.INSTANCE.getSettingsView().getBlacklistAlertMessage();
      Pair[] pairs = new Pair[8];
      pairs[0] = TuplesKt.to("player", displayName);
      String verifiedTemplate;
      Pair[] verifiedPairs;
      byte verifiedIndex;
      String verifiedKey;
      String verifiedMark;
      if (!blacklist.isVerified()) {
         String unverifiedKey = "verified";
         byte unverifiedIndex = 1;
         String unverifiedTemplate = blacklistAlertMessage;
         verifiedMark = "";
         verifiedKey = unverifiedKey;
         verifiedIndex = unverifiedIndex;
         verifiedPairs = pairs;
         verifiedTemplate = unverifiedTemplate;
      } else {
         verifiedMark = "" + ' ' + EnumChatFormatting.GREEN + '✔' + primaryColor();
         verifiedKey = "verified";
         verifiedIndex = 1;
         verifiedPairs = pairs;
         verifiedTemplate = blacklistAlertMessage;
      }

      verifiedPairs[verifiedIndex] = TuplesKt.to(verifiedKey, verifiedMark);
      String reportType = blacklist.getReportType();
      String typeTemplate;
      Pair[] typePairs;
      byte typeIndex;
      String typeKey;
      String typeText;
      if (reportType != null) {
         typeText = reportType;
         typeKey = "type";
         typeIndex = 2;
         typePairs = pairs;
         typeTemplate = verifiedTemplate;
      } else {
         typeText = "";
         typeKey = "type";
         typeIndex = 2;
         typePairs = pairs;
         typeTemplate = verifiedTemplate;
      }

      typePairs[typeIndex] = TuplesKt.to(typeKey, typeText);
      reportType = blacklist.getUpdatedReportReason();
      String reasonTemplate;
      Pair[] reasonPairs;
      byte reasonIndex;
      String reasonKey;
      String rawReason;
      if (reportType != null) {
         rawReason = reportType;
         reasonKey = "reason";
         reasonIndex = 3;
         reasonPairs = pairs;
         reasonTemplate = typeTemplate;
      } else {
         rawReason = blacklist.getReason();
         reasonKey = "reason";
         reasonIndex = 3;
         reasonPairs = pairs;
         reasonTemplate = typeTemplate;
      }

      String filledReasonTemplate;
      Pair[] filledReasonPairs;
      byte filledReasonIndex;
      String filledReasonKey;
      String reasonText;
      if (rawReason != null) {
         reasonText = rawReason;
         filledReasonKey = reasonKey;
         filledReasonIndex = reasonIndex;
         filledReasonPairs = reasonPairs;
         filledReasonTemplate = reasonTemplate;
      } else {
         reasonText = "";
         filledReasonKey = reasonKey;
         filledReasonIndex = reasonIndex;
         filledReasonPairs = reasonPairs;
         filledReasonTemplate = reasonTemplate;
      }

      filledReasonPairs[filledReasonIndex] = TuplesKt.to(filledReasonKey, reasonText);
      String reporterTemplate;
      Pair[] reporterPairs;
      byte reporterIndex;
      String reporterKey;
      String reporterText;
      if (reporter != null) {
         reporterText = reporter;
         reporterKey = "reporter";
         reporterIndex = 4;
         reporterPairs = pairs;
         reporterTemplate = filledReasonTemplate;
      } else {
         reporterText = "";
         reporterKey = "reporter";
         reporterIndex = 4;
         reporterPairs = pairs;
         reporterTemplate = filledReasonTemplate;
      }

      reporterPairs[reporterIndex] = TuplesKt.to(reporterKey, reporterText);
      Long updatedAt = blacklist.getUpdatedAt();
      String ageTemplate;
      Pair[] agePairs;
      byte ageIndex;
      String ageKey;
      long reportTime;
      if (updatedAt == null) {
         String addedAgeKey = "age";
         byte addedAgeIndex = 5;
         reportTime = blacklist.getTimeadded();
         ageKey = addedAgeKey;
         ageIndex = addedAgeIndex;
         agePairs = pairs;
         ageTemplate = reporterTemplate;
      } else {
         reportTime = updatedAt;
         ageKey = "age";
         ageIndex = 5;
         agePairs = pairs;
         ageTemplate = reporterTemplate;
      }

      agePairs[ageIndex] = TuplesKt.to(ageKey, TextUtil.formatTimeAgo(reportTime));
      pairs[6] = TuplesKt.to("primary", String.valueOf(primaryColor()));
      pairs[7] = TuplesKt.to("accent", String.valueOf(accentColor()));
      String alertText = TextUtil.fillPlaceholders(ageTemplate, MapsKt.mapOf(pairs));
      ChatComponentText chatComponentText = new ChatComponentText(alertText);
      CharSequence hoverReporter = reporter;
      if (!(!(hoverReporter != null && !StringsKt.isBlank(hoverReporter)))) {
         ChatStyle chatStyle = new ChatStyle();
         chatStyle.setChatHoverEvent(
            new HoverEvent(Action.SHOW_TEXT, new ChatComponentText(EnumChatFormatting.WHITE + "Blacklisted by: " + EnumChatFormatting.GREEN + reporter))
         );
         chatComponentText.setChatStyle(chatStyle);
      }

      sendComponent(chatComponentText);
      return chatComponentText;
   }

   @NotNull
   public static final <T> CompletableFuture<Void> thenAcceptOnMainThread(@NotNull CompletableFuture<T> receiver, @NotNull Function1<? super T, Unit> action) {
      Consumer completionHandler = completed -> ((Function1)action).invoke(completed);
      Minecraft minecraft = getMinecraft();
      return receiver.thenAcceptAsync(completionHandler, task -> minecraft.addScheduledTask(task));
   }

   @NotNull
   public static final <T> CompletableFuture<T> whenCompleteOnMainThread(@NotNull CompletableFuture<T> receiver, @NotNull Function1<? super Result<? extends T>, Unit> callback) {
      Function2 completionHandler = new MainThreadCompletionCallback(callback);
      BiConsumer biConsumer = new BiConsumerAdapter(completionHandler);
      Minecraft minecraft = getMinecraft();
      return receiver.whenCompleteAsync(biConsumer, new MainThreadExecutor(minecraft));
   }

   @NotNull
   public static final <T> CompletableFuture<T> whenCompleteOnExecutor(@NotNull CompletableFuture<T> receiver, @NotNull Function1<? super Result<? extends T>, Unit> callback) {
      Function2 completionHandler = new ExecutorCompletionCallback(callback);
      return receiver.whenCompleteAsync(new BiConsumerAdapter(completionHandler), Seraph.INSTANCE.getExecutorService());
   }

   @NotNull
   public static final <T> CompletableFuture<T> reportErrors(@NotNull CompletableFuture<T> receiver) {
      Function2 errorReporter = (completed, throwable) -> {
         if (throwable != null) {
            Sentry.captureException((Throwable)throwable);
            SeraphInitializer.getLogger().error("Exception in Future: " + throwable.getClass().getSimpleName());
         }

         return Unit.INSTANCE;
      };
      return receiver.whenComplete((completed, error) -> errorReporter.invoke(completed, error));
   }

   @NotNull
   public static final <T> CompletableFuture<T> supplyAsync(@NotNull Seraph receiver, @NotNull Function0<? extends T> supplier) {
      return CompletableFuture.supplyAsync(() -> (T)supplier.invoke(), receiver.getExecutorService());
   }

   public static final boolean isNpc(@NotNull NetworkPlayerInfo receiver) {
      Integer[] integers = new Integer[]{1, 4};
      return !ArraysKt.contains(integers, Integer.valueOf(receiver.getGameProfile().getId().version()));
   }

   public static final boolean isNicked(@NotNull NetworkPlayerInfo receiver) {
      return receiver.getGameProfile().getId().version() == 1;
   }

   public static final boolean isNpc(@NotNull EntityPlayer receiver) {
      Integer[] integers = new Integer[]{1, 4};
      return !ArraysKt.contains(integers, Integer.valueOf(receiver.getUniqueID().version()));
   }

   @Nullable
   public static final String getSidebarObjectiveName() {
      WorldClient worldClient = getMinecraft().theWorld;
      if (worldClient != null) {
         Scoreboard scoreboard = worldClient.getScoreboard();
         if (scoreboard != null) {
            ScoreObjective scoreObjective = scoreboard.getObjectiveInDisplaySlot(1);
            if (scoreObjective != null) {
               return scoreObjective.getName();
            }
         }
      }

      return null;
   }

   @Nullable
   public static final UUID getSessionUuid() {
      Session session = getMinecraft().getSession();
      if (session != null) {
         GameProfile gameProfile = session.getProfile();
         if (gameProfile != null) {
            return gameProfile.getId();
         }
      }

      return null;
   }

   @NotNull
   public static final String stripFormatting(@NotNull String receiver) {
      return EnumChatFormatting.getTextWithoutFormattingCodes(receiver);
   }

   @NotNull
   public static final Collection<NetworkPlayerInfo> getPlayerInfos(@NotNull Minecraft receiver) {
      NetHandlerPlayClient netHandlerPlayClient = receiver.getNetHandler();
      if (netHandlerPlayClient != null) {
         Collection playerInfoMap = netHandlerPlayClient.getPlayerInfoMap();
         if (playerInfoMap != null) {
            return playerInfoMap;
         }
      }

      return CollectionsKt.emptyList();
   }

   @NotNull
   public static final Sequence<NetworkPlayerInfo> withoutNpcs(@NotNull Collection<? extends NetworkPlayerInfo> receiver) {
      return SequencesKt.filterNot(CollectionsKt.asSequence(receiver), it -> isNpc(it));
   }

   public static final boolean isTeammate(@NotNull String name) {
      if (!Seraph.INSTANCE.getGameModeInfo().isInGame()) {
         return false;
      } else {
         ServerType serverType = Seraph.INSTANCE.getGameModeInfo().getServerType();
         if (serverType != GameType.SKYWARS && serverType != GameType.DUELS && serverType != GameType.BEDWARS) {
            return false;
         } else {
            EntityPlayerSP thePlayer = getMinecraft().thePlayer;
            if (thePlayer == null) {
               return false;
            } else {
               EntityPlayerSP entityPlayerSP = thePlayer;
               WorldClient worldClient = getMinecraft().theWorld;
               if (worldClient != null) {
                  Scoreboard worldScoreboard = worldClient.getScoreboard();
                  if (worldScoreboard != null) {
                     Scoreboard scoreboard = worldScoreboard;
                     ScorePlayerTeam playersTeam = scoreboard.getPlayersTeam(entityPlayerSP.getName());
                     if (playersTeam != null) {
                        ScorePlayerTeam scorePlayerTeam = playersTeam;
                        ScorePlayerTeam foundOtherTeam = scoreboard.getPlayersTeam(name);
                        if (foundOtherTeam == null) {
                           return false;
                        }

                        ScorePlayerTeam otherTeam = foundOtherTeam;
                        return scorePlayerTeam.getColorPrefix() != null
                           && Intrinsics.areEqual(scorePlayerTeam.getColorPrefix(), otherTeam.getColorPrefix());
                     }

                     return false;
                  }
               }

               return false;
            }
         }
      }
   }
}
