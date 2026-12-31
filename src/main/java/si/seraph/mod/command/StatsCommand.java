package si.seraph.mod.command;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.UUID;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.CompletionStage;

import kotlin.KotlinNothingValueException;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.text.StringsKt;
import net.hypixel.data.type.GameType;
import net.hypixel.data.type.ServerType;
import net.minecraft.client.network.NetworkPlayerInfo;
import net.minecraft.util.EnumChatFormatting;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import si.seraph.mod.Seraph;
import si.seraph.mod.SeraphInitializer;
import si.seraph.mod.api.ApiClient;
import si.seraph.mod.api.ApiException;
import si.seraph.mod.api.Data;
import si.seraph.mod.api.HttpErrorFormatter;
import si.seraph.mod.api.HypixelData;
import si.seraph.mod.api.PingData;
import si.seraph.mod.api.SeraphPingData;
import si.seraph.mod.overlay.PlayerData;
import si.seraph.mod.overlay.PlayerDataLoader;
import si.seraph.mod.overlay.Trusted;
import si.seraph.mod.util.AsyncState;
import si.seraph.mod.util.AsyncStates;
import si.seraph.mod.util.BedwarsPrestige;
import si.seraph.mod.util.BedwarsPrestigeCompanion;
import si.seraph.mod.util.ChatUtil;
import si.seraph.mod.util.ColorPalette;
import si.seraph.mod.util.ColourRule;
import si.seraph.mod.util.Done;
import si.seraph.mod.util.FutureUtil;
import si.seraph.mod.util.KotlinDefaults;
import si.seraph.mod.util.PaginationUtil;
import si.seraph.mod.util.SkinTextureDecoder;
import si.seraph.mod.util.TextUtil;
import si.seraph.mod.util.UserFacingException;

public final class StatsCommand extends SeraphSubCommand {
   @NotNull
   public static final StatsCommand INSTANCE = new StatsCommand();
   @NotNull
   private static final List<GameType> supportedGameTypes;

   private StatsCommand() {
      super("stats", "ss", "<player> <gameMode?>", false, null, 24, null);
   }

   @Nullable
   @Override
   public List<String> tabComplete(@NotNull List<String> args) {
      List listx;
      switch (args.size()) {
         case 1:
            listx = TabCompletion.filterByPrefix(args, ChatUtil.getOtherPlayerNames());
            break;
         case 2:
            Iterable iterable = supportedGameTypes;
            ArrayList possibilities = new ArrayList(CollectionsKt.collectionSizeOrDefault(iterable, 10));

            for (Object element : iterable) {
               GameType gameType = (GameType)element;
               possibilities.add(gameType.getDatabaseName());
            }

            listx = TabCompletion.filterByPrefix(args, possibilities);
            break;
         default:
            listx = null;
      }

      return listx;
   }

   @NotNull
   @Override
   public CommandResult execute(@NotNull List<String> args) {
      String nameArgument = CollectionsKt.firstOrNull(args);
      if (nameArgument == null) {
         return CommandResult.WRONG_USAGE;
      } else {
         String nameOrId = nameArgument;
         Iterable enumEntries = StatsCommandSwitchMap.enumEntries;
         Iterator iterator = enumEntries.iterator();

         Object match;
         while (true) {
            if (iterator.hasNext()) {
               Object element = iterator.next();
               GameType gameType = (GameType)element;
               if (!StringsKt.equals(gameType.getDatabaseName(), CollectionsKt.getOrNull(args, 1), true)) {
                  continue;
               }

               match = element;
               break;
            }

            match = null;
            break;
         }

         GameType requestedGameType = (GameType)match;
         ServerType resolvedServerType;
         if ((GameType)match == null) {
            ServerType currentServerType = Seraph.INSTANCE.getGameModeInfo().getServerType();
            if (currentServerType == null) {
               return CommandResult.WRONG_USAGE;
            }

            resolvedServerType = currentServerType;
         } else {
            resolvedServerType = requestedGameType;
         }

         ServerType serverType = resolvedServerType;
         CompletableFuture playerLookup = ChatUtil.supplyAsync(Seraph.INSTANCE, () -> {
            Pair apiMatch = ApiClient.INSTANCE.resolveProfile(nameOrId);
            if (apiMatch != null) {
               return apiMatch;
            } else {
               Iterable iterable = ChatUtil.getPlayerInfos(ChatUtil.getMinecraft());
               Iterator tabIterator = iterable.iterator();

               Object tabMatch;
               while (true) {
                  if (!tabIterator.hasNext()) {
                     tabMatch = null;
                     break;
                  }

                  Object element = tabIterator.next();
                  NetworkPlayerInfo networkPlayerInfo = (NetworkPlayerInfo)element;
                  if (StringsKt.equals(networkPlayerInfo.getGameProfile().getName(), nameOrId, true) && ChatUtil.isNicked(networkPlayerInfo)) {
                     tabMatch = element;
                     break;
                  }
               }

               NetworkPlayerInfo matchedInfo = (NetworkPlayerInfo)tabMatch;
               if ((NetworkPlayerInfo)tabMatch != null) {
                  NetworkPlayerInfo playerInfo = matchedInfo;
                  Pair nickInfo = SkinTextureDecoder.INSTANCE.resolveNick(playerInfo.getGameProfile());
                  boolean isNicked = (Boolean)nickInfo.component1();
                  String skinOwnerName = (String)nickInfo.component2();
                  if (isNicked && skinOwnerName != null) {
                     Pair skinOwner = ApiClient.INSTANCE.resolveProfile(skinOwnerName);
                     if (skinOwner != null) {
                        return skinOwner;
                     } else {
                        FutureUtil.failWithUserError("Could not find a player with the name \"" + nameOrId + '"');
                        throw new KotlinNothingValueException();
                     }
                  } else {
                     FutureUtil.failWithUserError("Could not find a player with the name \"" + nameOrId + '"');
                     throw new KotlinNothingValueException();
                  }
               } else {
                  FutureUtil.failWithUserError("Could not find a player with the name \"" + nameOrId + '"');
                  throw new KotlinNothingValueException();
               }
            }
         });
         Function1 fetchPlayerData = pair -> {
            PlayerDataLoader playerDataLoader = new PlayerDataLoader();
            CompletableFuture playerDataFuture = new CompletableFuture();
            playerDataLoader.load((String)((Pair)pair).getFirst(), new Trusted((UUID)((Pair)pair).getSecond()), null, null, true, it -> {
               playerDataFuture.complete(it);
               return Unit.INSTANCE;
            });
            return playerDataFuture;
         };
         CompletableFuture playerDataStage = playerLookup.thenCompose(resolved -> (CompletionStage)fetchPlayerData.invoke(resolved));
         Function1 formatStats = playerData -> {
            String summary;
            if (serverType == GameType.BEDWARS) {
               summary = INSTANCE.formatBedwarsStats((PlayerData)playerData);
            } else if (serverType == GameType.SKYWARS) {
               summary = INSTANCE.formatSkywarsStats((PlayerData)playerData);
            } else {
               if (serverType != GameType.DUELS) {
                  FutureUtil.failWithUserError("Invalid game mode: " + serverType);
                  throw new KotlinNothingValueException();
               }

               summary = INSTANCE.formatDuelsStats((PlayerData)playerData);
            }

            return summary;
         };
         CompletableFuture completableFuture = playerDataStage.<String>thenApply(loaded -> (String)formatStats.invoke(loaded)).exceptionally(throwable -> {
            Throwable cause = ((Throwable)throwable).getCause();
            Throwable rootCause = cause != null ? cause : (Throwable)throwable;

            SeraphInitializer.getLogger().error("Error fetching player data", (Throwable)throwable);
            String errorText;
            if (rootCause instanceof UserFacingException) {
               errorText = ((UserFacingException)rootCause).getUserMessage();
            } else if (rootCause instanceof ApiException) {
               String apiMessage = ((ApiException)rootCause).getMessage();
               if (apiMessage != null) {
                  errorText = apiMessage;
               } else {
                  errorText = HttpErrorFormatter.describe$default(((ApiException)rootCause).getStatusCode(), null, null, 6, null);
               }
            } else {
               StringBuilder errorBuilder = new StringBuilder().append("Error: ");
               String rawMessage = rootCause.getMessage();
               StringBuilder messageBuilder;
               String sanitizedMessage;
               if (rawMessage == null) {
                  StringBuilder stringBuilder = errorBuilder;
                  sanitizedMessage = null;
                  messageBuilder = stringBuilder;
               } else {
                  sanitizedMessage = KotlinDefaults.replace(rawMessage, "hpp.seraph.si", "seraph.proxy", false, 4, null);
                  messageBuilder = errorBuilder;
               }

               errorText = messageBuilder.append(sanitizedMessage).toString();
            }

            return errorText;
         });
         ChatUtil.thenAcceptOnMainThread(completableFuture, message -> {
            String token = "developer.hypixel.net";
            if (KotlinDefaults.contains((String)message, token, false, 2, null)) {
               ChatUtil.sendComponent(PaginationUtil.linkifyToken((String)message, token, "https://" + token));
            } else {
               ChatUtil.sendMessage((String)message);
            }

            return Unit.INSTANCE;
         });
         return CommandResult.OK;
      }
   }

   @NotNull
   public final String formatStat(@NotNull List<ColourRule> rule, int numerator, int denominator) {
      return denominator == 0
         ? ColorPalette.INSTANCE.getColorCode(numerator, rule) + TextUtil.formatNumber(numerator)
         : ColorPalette.INSTANCE.getColorCode(numerator / denominator, rule) + TextUtil.formatNumber(TextUtil.safeDivide(numerator, denominator));
   }

   public static String formatStat$default(StatsCommand statsCommand, List rule, int numerator, int denominator, int mask, Object unused) {
      if ((mask & 4) != 0) {
         denominator = 0;
      }

      return statsCommand.formatStat(rule, numerator, denominator);
   }

   private final String formatNameWithPing(HypixelData hypixelData, String playerName, SeraphPingData seraphPingData) {
      if (seraphPingData != null) {
         Data data = seraphPingData.getData();
         if (data != null) {
            PingData pingData = data.getToday();
            if (pingData != null) {
               int avg = pingData.getAvg();
               return hypixelData.getRankPrefix() + playerName + EnumChatFormatting.RESET + " (" + avg + "ms)";
            }
         }
      }

      int unknownPing = 0;
      return hypixelData.getRankPrefix() + playerName + EnumChatFormatting.RESET + " (" + unknownPing + "ms)";
   }

   private final String formatBedwarsStats(PlayerData playerData) {
      boolean isCompact = false;
      String separator = EnumChatFormatting.DARK_GRAY + " | ";
      HypixelData loadedStats = AsyncStates.getOrNull(playerData.getHypixelData());
      if (loadedStats != null) {
         HypixelData hypixelData = loadedStats;
         AsyncState asyncState = playerData.getSeraphPingDataState();
         SeraphPingData seraphPingData = (SeraphPingData)(asyncState instanceof Done ? ((Done)asyncState).getValue() : null);
         String[] lines = new String[]{
            BedwarsPrestigeCompanion.formatWithSchemeDefault(BedwarsPrestige.Companion, hypixelData.getStars(), hypixelData.getActivePrestige(), hypixelData.getActiveStar(), null, 8, null)
               + ' '
               + this.formatNameWithPing(hypixelData, playerData.getName(), seraphPingData),
            EnumChatFormatting.WHITE
               + "FK: "
               + formatStat$default(this, ColorPalette.INSTANCE.getWinCountRules(), hypixelData.getFinalKills(), 0, 4, null)
               + separator
               + EnumChatFormatting.WHITE
               + "FD: "
               + formatStat$default(this, ColorPalette.INSTANCE.getDeathCountRules(), hypixelData.getFinalDeaths(), 0, 4, null)
               + separator
               + EnumChatFormatting.WHITE
               + "W: "
               + formatStat$default(this, ColorPalette.INSTANCE.getWinCountRules(), hypixelData.getBedwarsWins(), 0, 4, null)
               + separator
               + EnumChatFormatting.WHITE
               + "BB: "
               + formatStat$default(this, ColorPalette.INSTANCE.getWinCountRules(), hypixelData.getBedsBroken(), 0, 4, null),
            EnumChatFormatting.WHITE
               + "FKDR: "
               + this.formatStat(ColorPalette.INSTANCE.getCommandRatioRules(), hypixelData.getFinalKills(), hypixelData.getFinalDeaths())
               + separator
               + EnumChatFormatting.WHITE
               + "WLR: "
               + this.formatStat(ColorPalette.INSTANCE.getCommandRatioRules(), hypixelData.getBedwarsWins(), hypixelData.getBedwarsLosses())
               + separator
               + EnumChatFormatting.WHITE
               + "BBLR: "
               + this.formatStat(ColorPalette.INSTANCE.getCommandRatioRules(), hypixelData.getBedsBroken(), hypixelData.getBedsLost())
         };
         return KotlinDefaults.joinToString(CollectionsKt.listOf(lines), "\n", null, null, 0, null, null, 62, null);
      } else {
         return "Error: Could not fetch Hypixel data for " + playerData.getName() + ", you might need a new Hypixel API Key";
      }
   }

   private final String formatSkywarsStats(PlayerData playerData) {
      boolean isCompact = false;
      String separator = EnumChatFormatting.DARK_GRAY + " | ";
      HypixelData loadedStats = AsyncStates.getOrNull(playerData.getHypixelData());
      if (loadedStats != null) {
         HypixelData hypixelData = loadedStats;
         AsyncState asyncState = playerData.getSeraphPingDataState();
         SeraphPingData seraphPingData = (SeraphPingData)(asyncState instanceof Done ? ((Done)asyncState).getValue() : null);
         String[] lines = new String[]{
            hypixelData.getFormattedSkywarsLevel() + ' ' + this.formatNameWithPing(hypixelData, playerData.getName(), seraphPingData),
            EnumChatFormatting.WHITE
               + "K: "
               + formatStat$default(this, ColorPalette.INSTANCE.getWinCountRules(), hypixelData.getSkywarsKills(), 0, 4, null)
               + separator
               + EnumChatFormatting.WHITE
               + "D: "
               + formatStat$default(this, ColorPalette.INSTANCE.getDeathCountRules(), hypixelData.getSkywarsDeaths(), 0, 4, null)
               + separator
               + EnumChatFormatting.WHITE
               + "W: "
               + formatStat$default(this, ColorPalette.INSTANCE.getWinCountRules(), hypixelData.getSkywarsWins(), 0, 4, null)
               + separator
               + EnumChatFormatting.WHITE
               + "WS: "
               + formatStat$default(this, ColorPalette.INSTANCE.getWinstreakRules(), hypixelData.getSkywarsWinstreak(), 0, 4, null),
            EnumChatFormatting.WHITE
               + "KDR: "
               + this.formatStat(ColorPalette.INSTANCE.getCommandRatioRules(), hypixelData.getSkywarsKills(), hypixelData.getSkywarsDeaths())
               + separator
               + EnumChatFormatting.WHITE
               + "WLR: "
               + this.formatStat(ColorPalette.INSTANCE.getCommandRatioRules(), hypixelData.getSkywarsWins(), hypixelData.getSkywarsLosses())
         };
         return KotlinDefaults.joinToString(CollectionsKt.listOf(lines), "\n", null, null, 0, null, null, 62, null);
      } else {
         return "Error: Could not fetch Hypixel data for " + playerData.getName() + ", you might need a new Hypixel API Key";
      }
   }

   private final String formatDuelsStats(PlayerData playerData) {
      boolean isCompact = false;
      String separator = EnumChatFormatting.DARK_GRAY + " | ";
      HypixelData loadedStats = AsyncStates.getOrNull(playerData.getHypixelData());
      if (loadedStats != null) {
         HypixelData hypixelData = loadedStats;
         AsyncState asyncState = playerData.getSeraphPingDataState();
         SeraphPingData seraphPingData = (SeraphPingData)(asyncState instanceof Done ? ((Done)asyncState).getValue() : null);
         String[] lines = new String[]{
            this.formatNameWithPing(hypixelData, playerData.getName(), seraphPingData),
            EnumChatFormatting.WHITE
               + "K: "
               + formatStat$default(this, ColorPalette.INSTANCE.getWinCountRules(), hypixelData.getDuelsKills(), 0, 4, null)
               + separator
               + EnumChatFormatting.WHITE
               + "D: "
               + formatStat$default(this, ColorPalette.INSTANCE.getDeathCountRules(), hypixelData.getDuelsDeaths(), 0, 4, null)
               + separator
               + EnumChatFormatting.WHITE
               + "W: "
               + formatStat$default(this, ColorPalette.INSTANCE.getWinCountRules(), hypixelData.getDuelsWins(), 0, 4, null)
               + separator
               + EnumChatFormatting.WHITE
               + "WS: "
               + formatStat$default(this, ColorPalette.INSTANCE.getWinstreakRules(), hypixelData.getDuelsWinstreak(), 0, 4, null),
            EnumChatFormatting.WHITE
               + "KDR: "
               + this.formatStat(ColorPalette.INSTANCE.getCommandRatioRules(), hypixelData.getDuelsKills(), hypixelData.getDuelsDeaths())
               + separator
               + EnumChatFormatting.WHITE
               + "WLR: "
               + this.formatStat(ColorPalette.INSTANCE.getCommandRatioRules(), hypixelData.getDuelsWins(), hypixelData.getDuelsLosses())
         };
         return KotlinDefaults.joinToString(CollectionsKt.listOf(lines), "\n", null, null, 0, null, null, 62, null);
      } else {
         return "Error: Could not fetch Hypixel data for " + playerData.getName() + ", you might need a new Hypixel API Key";
      }
   }

   static {
      GameType[] gameTypes = new GameType[]{GameType.BEDWARS, GameType.SKYWARS, GameType.DUELS};
      supportedGameTypes = CollectionsKt.listOf(gameTypes);
   }
}
