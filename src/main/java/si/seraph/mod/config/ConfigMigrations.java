package si.seraph.mod.config;

import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.ListIterator;
import java.util.Locale;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Set;

import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;
import net.minecraft.util.EnumChatFormatting;
import org.apache.logging.log4j.Logger;
import org.jetbrains.annotations.NotNull;

import si.seraph.mod.SeraphInitializer;
import si.seraph.mod.feature.AliasExpander;
import si.seraph.mod.overlay.OverlayColumn;
import si.seraph.mod.overlay.OverlayColumns;
import si.seraph.mod.rule.ParseContext;
import si.seraph.mod.rule.RuleEvaluator;
import si.seraph.mod.settings.AutotextEntry;
import si.seraph.mod.settings.BedwarsColors;
import si.seraph.mod.settings.ColorConfig;
import si.seraph.mod.settings.ColorConfigRule;
import si.seraph.mod.settings.ColorSettings;
import si.seraph.mod.settings.ComparisonOperator;
import si.seraph.mod.settings.DuelsColors;
import si.seraph.mod.settings.HighlightRule;
import si.seraph.mod.settings.HttpServerConfig;
import si.seraph.mod.settings.HttpServerRoutes;
import si.seraph.mod.settings.NotifierMode;
import si.seraph.mod.settings.OverlayModeSettings;
import si.seraph.mod.settings.SettingsView;
import si.seraph.mod.settings.SkywarsColors;
import si.seraph.mod.settings.TabListConfig;
import si.seraph.mod.settings.TextAlignment;
import si.seraph.mod.util.KotlinDefaults;
import si.seraph.mod.util.KotlinInterop;
import si.seraph.mod.util.TextUtil;

public final class ConfigMigrations {
   private static final List<String> splitTabLines(String source) {
      CharSequence normalizedText = KotlinDefaults.replace(source, "\\n", "\n", false, 4, null);
      char[] delimiters = new char[]{'\n'};
      Iterable iterable = KotlinDefaults.split(normalizedText, delimiters, false, 0, 6, null);
      normalizedText = null;
      ArrayList translatedLines = new ArrayList(CollectionsKt.collectionSizeOrDefault(iterable, 10));

      for (Object rawLine : iterable) {
         String line = (String)rawLine;
         translatedLines.add(TextUtil.translateColorCodes(line));
      }

      List lines = translatedLines;
      if (!lines.isEmpty()) {
         ListIterator listIterator = lines.listIterator(lines.size());

         while (listIterator.hasPrevious()) {
            String trailingLine = (String)listIterator.previous();
            if (!StringsKt.isBlank(trailingLine)) {
               return CollectionsKt.take(lines, listIterator.nextIndex() + 1);
            }
         }
      }

      return CollectionsKt.emptyList();
   }

   private static final TabListConfig toTabListConfig(WebsocketTabList websocketTabList) {
      return new TabListConfig(
         websocketTabList.getHeader().isShowServerHeader(),
         websocketTabList.getHeader().isShowServerFooter(),
         splitTabLines(websocketTabList.getHeader().getCustomHeader()),
         splitTabLines(websocketTabList.getHeader().getCustomFooter()),
         websocketTabList.getRows().isShowPlayerHeads(),
         websocketTabList.getRows().isShowPingBars(),
         RangesKt.coerceAtLeast(websocketTabList.getLayout().getMaxRowsPerColumn(), 0),
         RangesKt.coerceAtLeast(websocketTabList.getLayout().getMaxColumns(), 0),
         RangesKt.coerceIn(websocketTabList.getLayout().getColumnGap(), 0, 20),
         RangesKt.coerceIn(websocketTabList.getLayout().getRowGap(), 0, 20),
         RangesKt.coerceIn(websocketTabList.getLayout().getPadding(), 0, 20)
      );
   }

   private static final ComparisonOperator toComparisonOperator(ThresholdOperator thresholdOperator) {
      ComparisonOperator comparisonOperator;
      switch (ThresholdOperatorSwitchMap.ordinalMap[thresholdOperator.ordinal()]) {
         case 1:
            comparisonOperator = ComparisonOperator.GTE;
            break;
         case 2:
            comparisonOperator = ComparisonOperator.LTE;
            break;
         default:
            throw new NoWhenBranchMatchedException();
      }

      return comparisonOperator;
   }

   private static final ColorConfigRule toColorConfigRule(WebsocketColorRule websocketColorRule) {
      return new ColorConfigRule(toComparisonOperator(websocketColorRule.getOp()), websocketColorRule.getNumber(), websocketColorRule.getColor());
   }

   private static final ColorConfig toColorConfig(WebsocketColorConfig websocketColorConfig) {
      Iterable rules = websocketColorConfig.getRules();
      int defaultColor = websocketColorConfig.getDefaultColor();
      ArrayList convertedRules = new ArrayList(CollectionsKt.collectionSizeOrDefault(rules, 10));

      for (Object rawRule : rules) {
         WebsocketColorRule websocketColorRule = (WebsocketColorRule)rawRule;
         convertedRules.add(toColorConfigRule(websocketColorRule));
      }

      List colorRules = convertedRules;
      return new ColorConfig(defaultColor, colorRules);
   }

   private static final Object parseHighlightRule(WebsocketHighlightRule websocketHighlightRule, Map<String, ? extends OverlayColumn> columns) {

      Object parseResult;
      try {
         parseResult = KotlinInterop.constructResult(
            new HighlightRule(RuleEvaluator.parseCondition(websocketHighlightRule.getCondition(), new ParseContext(columns)), websocketHighlightRule.getColor())
         );
      } catch (Throwable throwable) {
         parseResult = KotlinInterop.constructResult(ResultKt.createFailure(throwable));
      }

      return parseResult;
   }

   private static final BedwarsColors toBedwarsColors(WebsocketBedwarsColumns websocketBedwarsColumns) {
      ColorConfig colorConfig = toColorConfig(websocketBedwarsColumns.getPingColors());
      ColorConfig healthColors = toColorConfig(websocketBedwarsColumns.getHealthColors());
      ColorConfig winsColors = toColorConfig(websocketBedwarsColumns.getWinsColors());
      ColorConfig winstreakColors = toColorConfig(websocketBedwarsColumns.getWinstreakColors());
      ColorConfig bblrColors = toColorConfig(websocketBedwarsColumns.getBblrColors());
      ColorConfig wlrColors = toColorConfig(websocketBedwarsColumns.getWlrColors());
      ColorConfig bedsColors = toColorConfig(websocketBedwarsColumns.getBedsColors());
      ColorConfig finalsColors = toColorConfig(websocketBedwarsColumns.getFinalsColors());
      ColorConfig kdrColors = toColorConfig(websocketBedwarsColumns.getKdrColors());
      ColorConfig fkdrColors = toColorConfig(websocketBedwarsColumns.getFkdrColors());
      ColorConfig nwLevelColors = toColorConfig(websocketBedwarsColumns.getNwLevelColors());
      return new BedwarsColors(
         winsColors,
         winstreakColors,
         bblrColors,
         wlrColors,
         bedsColors,
         finalsColors,
         kdrColors,
         fkdrColors,
         colorConfig,
         healthColors,
         nwLevelColors
      );
   }

   private static final SkywarsColors toSkywarsColors(WebsocketSkywarsColumns websocketSkywarsColumns) {
      ColorConfig colorConfig = toColorConfig(websocketSkywarsColumns.getPingColors());
      ColorConfig healthColors = toColorConfig(websocketSkywarsColumns.getHealthColors());
      ColorConfig winsColors = toColorConfig(websocketSkywarsColumns.getWinsColors());
      ColorConfig winstreakColors = toColorConfig(websocketSkywarsColumns.getWinstreakColors());
      ColorConfig killsColors = toColorConfig(websocketSkywarsColumns.getKillsColors());
      ColorConfig kdrColors = toColorConfig(websocketSkywarsColumns.getKdrColors());
      ColorConfig wlrColors = toColorConfig(websocketSkywarsColumns.getWlrColors());
      ColorConfig levelColors = toColorConfig(websocketSkywarsColumns.getLevelColors());
      ColorConfig nwLevelColors = toColorConfig(websocketSkywarsColumns.getNwLevelColors());
      return new SkywarsColors(winsColors, winstreakColors, killsColors, kdrColors, wlrColors, levelColors, colorConfig, healthColors, nwLevelColors);
   }

   private static final DuelsColors toDuelsColors(WebsocketDuelsColumns websocketDuelsColumns) {
      ColorConfig colorConfig = toColorConfig(websocketDuelsColumns.getPingColors());
      ColorConfig healthColors = toColorConfig(websocketDuelsColumns.getHealthColors());
      ColorConfig winsColors = toColorConfig(websocketDuelsColumns.getWinsColors());
      ColorConfig winstreakColors = toColorConfig(websocketDuelsColumns.getWinstreakColors());
      ColorConfig killsColors = toColorConfig(websocketDuelsColumns.getKillsColors());
      ColorConfig kdrColors = toColorConfig(websocketDuelsColumns.getKdrColors());
      ColorConfig wlrColors = toColorConfig(websocketDuelsColumns.getWlrColors());
      ColorConfig nwLevelColors = toColorConfig(websocketDuelsColumns.getNwLevelColors());
      return new DuelsColors(winsColors, winstreakColors, killsColors, kdrColors, wlrColors, colorConfig, healthColors, nwLevelColors);
   }

   private static final <C extends ColorSettings> OverlayModeSettings<C> toModeSettings(
      WebsocketModeSpecificOverlay websocketModeSpecificOverlay,
      List<String> columnNames,
      C colorSettings,
      Map<String, ? extends OverlayColumn> availableColumns,
      List<? extends OverlayColumn> compactColumns,
      TabListConfig tabListConfig
   ) {
      boolean isModeEnabled = websocketModeSpecificOverlay.isEnabled();
      TabListConfig modeTabList = websocketModeSpecificOverlay.isTablistOverride() ? toTabListConfig(websocketModeSpecificOverlay.getTablist()) : tabListConfig;
      boolean isCompact = websocketModeSpecificOverlay.isCompactMode();
      int compactModeStat = websocketModeSpecificOverlay.getCompactModeStat();
      Object selectedColumn;
      if (0 <= compactModeStat && compactModeStat < compactColumns.size()) {
         selectedColumn = compactColumns.get(compactModeStat);
      } else {
         boolean savedCompact = isCompact;
         TabListConfig savedTabList = modeTabList;
         boolean savedEnabled = isModeEnabled;
         OverlayColumn overlayColumn = CollectionsKt.first(compactColumns);
         isModeEnabled = savedEnabled;
         modeTabList = savedTabList;
         isCompact = savedCompact;
         selectedColumn = overlayColumn;
      }

      selectedColumn = (OverlayColumn)selectedColumn;
      Iterable iterable = websocketModeSpecificOverlay.getHighlightRules();
      OverlayColumn compactModeColumn = (OverlayColumn)selectedColumn;
      boolean compactMode = isCompact;
      TabListConfig tabList = modeTabList;
      boolean enabled = isModeEnabled;
      ArrayList parsedRules = new ArrayList();

      for (Object rawRule : iterable) {
         WebsocketHighlightRule websocketHighlightRule = (WebsocketHighlightRule)rawRule;
         HighlightRule parsedRule;
         if (!websocketHighlightRule.isEnabled()) {
            parsedRule = null;
         } else {
            Object result = parseHighlightRule(websocketHighlightRule, availableColumns);
            Throwable parseError = KotlinInterop.exceptionOrNullResult(result);
            if (parseError != null) {
               Throwable throwable = parseError;
               Logger logger = SeraphInitializer.getLogger();
               Object[] logArgs = new Object[]{websocketHighlightRule.getCondition(), throwable};
               logger.error("Failed to parse highlight rule: {}", logArgs);
            }

            parsedRule = (HighlightRule)(KotlinInterop.getOrNull(result));
         }

         if (parsedRule != null) {
            HighlightRule highlightRule = parsedRule;
            parsedRules.add(highlightRule);
         }
      }

      List highlightRules = parsedRules;
      iterable = columnNames;
      parsedRules = new ArrayList();

      for (Object rawName : iterable) {
         String columnName = (String)rawName;
         OverlayColumn column = (OverlayColumn)availableColumns.get(columnName.toLowerCase(Locale.ROOT));
         if (column != null) {
            OverlayColumn foundColumn = column;
            parsedRules.add(foundColumn);
         }
      }

      List columns = parsedRules;
      return new OverlayModeSettings<>(enabled, tabList, compactMode, compactModeColumn, highlightRules, columns, colorSettings);
   }

   private static final NotifierMode toNotifierMode(Set<? extends AlertDisplayType> displayTypes) {
      return new NotifierMode(displayTypes.contains(AlertDisplayType.Sound), displayTypes.contains(AlertDisplayType.Title), displayTypes.contains(AlertDisplayType.Chat));
   }

   @NotNull
   public static final SettingsView toSettingsView(@NotNull WebsocketConfig receiver) {
      WebsocketModeSpecifics websocketModeSpecifics = receiver.getOverlay().getModes();
      WebsocketModeColumns websocketModeColumns = receiver.getOverlay().getColumns();
      TabListConfig tabListConfig = toTabListConfig(receiver.getOverlay().getTablist());
      BedwarsColors bedwarsColors = toBedwarsColors(websocketModeColumns.getBw().getColors());
      SkywarsColors skywarsColors = toSkywarsColors(websocketModeColumns.getSw().getColors());
      DuelsColors duelsColors = toDuelsColors(websocketModeColumns.getDuels().getColors());
      String hypixelApiKey = receiver.getApi().getHypixelApiKey();
      String hypixelCustomProxy = receiver.getApi().getHypixelCustomProxy();
      boolean useSeraphPlayerCache = receiver.getApi().isUseSeraphPlayerCache();
      byte overlayAlpha = KotlinInterop.constructUByte(
         (byte)MathKt.roundToInt(RangesKt.coerceIn(receiver.getOverlay().getGeneral().getAppearance().getBgOpacity(), 0.0F, 255.0F))
      );
      int autoRefreshAttempts = RangesKt.coerceIn(receiver.getOverlay().getGeneral().getData().getAutoRefreshAttempts(), 0, 10);
      String anchorName = receiver.getOverlay().getGeneral().getPlacement().getAnchor().toLowerCase(Locale.ROOT);
      TextAlignment textAlignment = Intrinsics.areEqual(anchorName, "left")
         ? TextAlignment.LEFT
         : (Intrinsics.areEqual(anchorName, "right") ? TextAlignment.RIGHT : TextAlignment.CENTRE);
      int offsetX = receiver.getOverlay().getGeneral().getPlacement().getOffsetX();
      int offsetY = receiver.getOverlay().getGeneral().getPlacement().getOffsetY();
      float overlayScale = RangesKt.coerceIn(receiver.getOverlay().getGeneral().getPlacement().getScale(), 0.5F, 2.0F);
      OverlayModeSettings overlayModeSettings = toModeSettings(
         websocketModeSpecifics.getBw(),
         websocketModeColumns.getBw().getColumnsFormat(),
         bedwarsColors,
         OverlayColumns.INSTANCE.getBedwarsColumnsById(),
         OverlayColumns.INSTANCE.getBedwarsColumns(),
         tabListConfig
      );
      OverlayModeSettings skywarsOverlay = toModeSettings(
         websocketModeSpecifics.getSw(),
         websocketModeColumns.getSw().getColumnsFormat(),
         skywarsColors,
         OverlayColumns.INSTANCE.getSkywarsColumnsById(),
         OverlayColumns.INSTANCE.getSkywarsColumns(),
         tabListConfig
      );
      OverlayModeSettings duelsOverlay = toModeSettings(
         websocketModeSpecifics.getDuels(),
         websocketModeColumns.getDuels().getColumnsFormat(),
         duelsColors,
         OverlayColumns.INSTANCE.getDuelsColumnsById(),
         OverlayColumns.INSTANCE.getDuelsColumns(),
         tabListConfig
      );
      boolean highlightSnipers = receiver.getOverlay().getGeneral().getHighlighting().isHighlightSnipers();
      boolean highlightPlayers = receiver.getOverlay().getGeneral().getHighlighting().isHighlightPlayers();
      boolean highlightSelf = receiver.getOverlay().getGeneral().getHighlighting().isHighlightSelf();
      int sniperHighlightColor = receiver.getOverlay().getGeneral().getHighlighting().getSniperHighlightColor();
      CharSequence customCubelifyApiUrls = receiver.getOverlay().getGeneral().getData().getCustomCubelifyApiUrls();
      char[] delimiters = new char[]{','};
      Iterable iterable = KotlinDefaults.split(customCubelifyApiUrls, delimiters, false, 0, 6, null);
      ArrayList trimmedUrls = new ArrayList(CollectionsKt.collectionSizeOrDefault(iterable, 10));

      for (Object rawUrl : iterable) {
         String url = (String)rawUrl;
         trimmedUrls.add(StringsKt.trim(url).toString());
      }

      ArrayList allUrls = trimmedUrls;
      trimmedUrls = new ArrayList();

      for (Object candidate : allUrls) {
         String candidateUrl = (String)candidate;
         if (candidateUrl.length() > 0) {
            trimmedUrls.add(candidate);
         }
      }

      List customCubelifyApis = trimmedUrls;
      boolean legacyNetworkCompatibility = receiver.getMisc().getGeneral().getClient().isLegacyNetworkCompatibility();
      boolean autoblock = receiver.getAnticheat().getChecks().isAutoblock();
      boolean legitScaffold = receiver.getAnticheat().getChecks().isLegitScaffold();
      boolean noBreakDelay = receiver.getAnticheat().getChecks().isNoBreakDelay();
      boolean ignoreNpcs = receiver.getAnticheat().getChecks().isIgnoreNpcs();
      boolean flagPlaySound = receiver.getAnticheat().getAlerts().isFlagPlaySound();
      String flagSound = receiver.getAnticheat().getAlerts().getFlagSound();
      String flagMessage = receiver.getAnticheat().getAlerts().getFlagMessage();
      int autoblockThreshold = receiver.getAnticheat().getThresholds().getAutoblockThreshold();
      int legitScaffoldThreshold = receiver.getAnticheat().getThresholds().getLegitScaffoldThreshold();
      int noBreakDelayThreshold = receiver.getAnticheat().getThresholds().getNoBreakDelayThreshold();
      int noBreakDelayStreak = RangesKt.coerceIn(receiver.getAnticheat().getThresholds().getNoBreakDelayStreak(), 1, 20);
      int noBreakDelayCooldown = RangesKt.coerceIn(receiver.getAnticheat().getThresholds().getNoBreakDelayCooldown(), 0, 1200);
      boolean useMiddleClickInBedwarsGuis = receiver.getMisc().getGeneral().getBedwars().isUseMiddleClickInBedwarsGuis();
      boolean replacePingData = receiver.getMisc().getGeneral().getClient().isReplacePingData();
      boolean autoWho = receiver.getMisc().getGeneral().getChat().isAutoWho();
      boolean bedwarsHitboxes = receiver.getMisc().getGeneral().getBedwars().isBedwarsHitboxes();
      boolean missingTrapReminder = receiver.getMisc().getGeneral().getReminders().isMissingTrapReminder();
      boolean shoutTimer = receiver.getMisc().getGeneral().getReminders().isShoutTimer();
      int shoutTimerSeconds = RangesKt.coerceIn(receiver.getMisc().getGeneral().getReminders().getShoutTimerSeconds(), 1, 3600);
      String chatPrefix = receiver.getMisc().getGeneral().getChat().getChatPrefix();
      int missingTrapReminderSeconds = RangesKt.coerceIn(receiver.getMisc().getGeneral().getReminders().getMissingTrapReminderSeconds(), 1, 600);
      boolean autotextEnabled = receiver.getMisc().getGeneral().getAutotext().isAutotextEnabled();
      boolean autotextHypixelOnly = receiver.getMisc().getGeneral().getAutotext().isAutotextHypixelOnly();
      List autotext = toAutotextEntries(receiver.getMisc().getGeneral().getAutotext().getAutotextEntries());
      int openConfigKeybind = receiver.getMisc().getGeneral().getKeybinds().getOpenConfigKeybind();
      int recheckKeybind = receiver.getMisc().getGeneral().getKeybinds().getRecheckKeybind();
      int clearPlayersKeybind = receiver.getMisc().getGeneral().getKeybinds().getClearPlayersKeybind();
      int toggleOverlayKeybind = receiver.getMisc().getGeneral().getKeybinds().getToggleOverlayKeybind();
      boolean randomizedAutoGg = receiver.getMisc().getGeneral().getChat().isRandomizedAutoGg();
      NotifierMode notifierMode = toNotifierMode(receiver.getMisc().getGeneral().getReminders().getMagicMilkReminderMode());
      String magicMilkReminderSound = receiver.getMisc().getGeneral().getReminders().getMagicMilkReminderSound();
      boolean autoSafeList = receiver.getMisc().getGeneral().getBedwars().isAutoSafeList();
      NotifierMode jumpBoostReminderMode = toNotifierMode(receiver.getMisc().getWalter7Addons().getJumpBoostReminderMode());
      String jumpBoostReminderSound = receiver.getMisc().getWalter7Addons().getJumpBoostReminderSound();
      NotifierMode miningFatigueNotifierMode = toNotifierMode(receiver.getMisc().getWalter7Addons().getMiningFatigueNotifierMode());
      String miningFatigueNotifierSound = receiver.getMisc().getWalter7Addons().getMiningFatigueNotifierSound();
      NotifierMode outOfArrowsReminderMode = toNotifierMode(receiver.getMisc().getWalter7Addons().getOutOfArrowsReminderMode());
      String outOfArrowsReminderSound = receiver.getMisc().getWalter7Addons().getOutOfArrowsReminderSound();
      boolean removeParticles = receiver.getMisc().getWalter7Addons().isRemoveParticles();
      boolean blockDroppingProtection = receiver.getMisc().getWalter7Addons().isBlockDroppingProtection();
      boolean showDistanceShot = receiver.getMisc().getWalter7Addons().isShowDistanceShot();
      Set distanceShotColour = receiver.getMisc().getWalter7Addons().getDistanceShotColour();
      boolean betterTab = receiver.getMisc().getWalter7Addons().isBetterTab();
      boolean muteOwnSteps = receiver.getMisc().getWalter7Addons().isMuteOwnSteps();
      boolean tradeIndicator = receiver.getMisc().getGeneral().getBedwars().isTradeIndicator();
      boolean patpatModToggle = receiver.getMisc().getGeneral().getClient().isPatpatModToggle();
      int nickGeneratorKeybind = receiver.getMisc().getWalter7Addons().getNickGeneratorKeybind();
      int patKeybind = receiver.getMisc().getGeneral().getKeybinds().getPatKeybind();
      boolean blacklistAlerts = receiver.getTags().getBlacklist().isBlacklistAlerts();
      boolean alertsInPartyChat = receiver.getTags().getParty().isAlertsInPartyChat();
      int partyChatIntervalSeconds = RangesKt.coerceIn(receiver.getTags().getParty().getPartyChatIntervalSeconds(), 1, 60);
      CharSequence trimmedCommand = StringsKt.trim(receiver.getTags().getParty().getPartyChatCommand()).toString();
      String partyChatCommand = (String)(StringsKt.isBlank(trimmedCommand) ? "/pc" : trimmedCommand);
      int ba = RangesKt.coerceIn(receiver.getTags().getParty().getPartyChatQueueLimit(), 1, 20);
      String blacklistAlertMessage = receiver.getTags().getBlacklist().getBlacklistAlertMessage();
      String nicknameAlertMessage = receiver.getTags().getNickname().getNicknameAlertMessage();
      boolean onlyAlertOnVerifiedReports = receiver.getTags().getBlacklist().isOnlyAlertOnVerifiedReports();
      boolean blacklistAlertsPlaySound = receiver.getTags().getBlacklist().isBlacklistAlertsPlaySound();
      String blacklistAlertsSound = receiver.getTags().getBlacklist().getBlacklistAlertsSound();
      boolean blacklistAlertsTeammates = receiver.getTags().getBlacklist().isBlacklistAlertsTeammates();
      boolean blacklistAlertsLobbies = receiver.getTags().getBlacklist().isBlacklistAlertsLobbies();
      boolean nicknameAlertsLobbies = receiver.getTags().getNickname().isNicknameAlertsLobbies();
      boolean displaysTagMdiIcons = receiver.getTags().getDisplay().isDisplaysTagMdiIcons();
      boolean nicknameAlerts = receiver.getTags().getNickname().isNicknameAlerts();
      boolean duelsPerformance = receiver.getMisc().getGeneral().getClient().isDuelsPerformance();

      for (Object primaryEntry : ConfigMigrationsSwitchMap.enumEntries) {
         EnumChatFormatting primaryOption = (EnumChatFormatting)primaryEntry;
         if (Intrinsics.areEqual(String.valueOf(primaryOption), receiver.getMisc().getColors().getPrimary())) {
            EnumChatFormatting enumChatFormatting = (EnumChatFormatting)primaryEntry;

            for (Object accentEntry : ConfigMigrationsSwitchMap.enumEntries) {
               EnumChatFormatting accentOption = (EnumChatFormatting)accentEntry;
               if (Intrinsics.areEqual(String.valueOf(accentOption), receiver.getMisc().getColors().getAccent())) {
                  EnumChatFormatting accentColor = (EnumChatFormatting)accentEntry;
                  boolean showTimers = receiver.getOverlay().getGeneral().getTimers().isShowTimers();
                  boolean compactTimers = receiver.getOverlay().getGeneral().getTimers().isCompactTimers();
                  boolean showInLobbies = receiver.getOverlay().getGeneral().getAppearance().isShowInLobbies();
                  boolean hideHitboxForSelf = receiver.getMisc().getGeneral().getBedwars().isHideHitboxForSelf();
                  boolean muteLobbyPortalSounds = receiver.getMisc().getGeneral().getClient().isMuteLobbyPortalSounds();
                  boolean cleanChat = receiver.getMisc().getGeneral().getChat().isCleanChat();
                  boolean fixReplayAutocomplete = receiver.getMisc().getGeneral().getReplay().isFixReplayAutocomplete();
                  boolean addAutoWhoInReplay = receiver.getMisc().getGeneral().getReplay().isAddAutoWhoInReplay();
                  boolean copyReplayLink = receiver.getMisc().getGeneral().getReplay().isCopyReplayLink();
                  boolean showCapeOnNickSkin = receiver.getMisc().getGeneral().getClient().isShowCapeOnNickSkin();
                  boolean showNicknameNextToRealUser = receiver.getMisc().getGeneral().getClient().isShowNicknameNextToRealUser();
                  HttpServerConfig httpServerConfig = new HttpServerConfig(
                     receiver.getMisc().getGeneral().getHttpServer().isHttpServerEnabled(),
                     receiver.getMisc().getGeneral().getHttpServer().getHttpServerPort(),
                     receiver.getMisc().getGeneral().getClient().isMergerEnabled(),
                     new HttpServerRoutes(
                        receiver.getMisc().getGeneral().getHttpServer().isHttpPlayerCacheRouteEnabled(),
                        receiver.getMisc().getGeneral().getHttpServer().isHttpLocationRouteEnabled()
                     )
                  );
                  WebsocketExperiments websocketExperiments = receiver.getExperiments();
                  return new SettingsView(
                     hypixelApiKey,
                     hypixelCustomProxy,
                     autotextEnabled,
                     autotextHypixelOnly,
                     autotext,
                     useSeraphPlayerCache,
                     httpServerConfig,
                     overlayAlpha,
                     autoRefreshAttempts,
                     textAlignment,
                     offsetX,
                     offsetY,
                     overlayScale,
                     tabListConfig,
                     overlayModeSettings,
                     skywarsOverlay,
                     duelsOverlay,
                     highlightSnipers,
                     highlightPlayers,
                     highlightSelf,
                     sniperHighlightColor,
                     customCubelifyApis,
                     legacyNetworkCompatibility,
                     autoblock,
                     legitScaffold,
                     noBreakDelay,
                     ignoreNpcs,
                     flagPlaySound,
                     flagSound,
                     flagMessage,
                     autoblockThreshold,
                     legitScaffoldThreshold,
                     noBreakDelayThreshold,
                     noBreakDelayStreak,
                     noBreakDelayCooldown,
                     useMiddleClickInBedwarsGuis,
                     replacePingData,
                     autoWho,
                     bedwarsHitboxes,
                     missingTrapReminder,
                     shoutTimer,
                     shoutTimerSeconds,
                     chatPrefix,
                     missingTrapReminderSeconds,
                     openConfigKeybind,
                     recheckKeybind,
                     clearPlayersKeybind,
                     toggleOverlayKeybind,
                     randomizedAutoGg,
                     autoSafeList,
                     notifierMode,
                     magicMilkReminderSound,
                     jumpBoostReminderMode,
                     jumpBoostReminderSound,
                     miningFatigueNotifierMode,
                     miningFatigueNotifierSound,
                     outOfArrowsReminderMode,
                     outOfArrowsReminderSound,
                     removeParticles,
                     blockDroppingProtection,
                     showDistanceShot,
                     distanceShotColour,
                     betterTab,
                     muteOwnSteps,
                     tradeIndicator,
                     patpatModToggle,
                     nickGeneratorKeybind,
                     patKeybind,
                     blacklistAlerts,
                     alertsInPartyChat,
                     partyChatIntervalSeconds,
                     partyChatCommand,
                     ba,
                     blacklistAlertMessage,
                     nicknameAlertMessage,
                     onlyAlertOnVerifiedReports,
                     blacklistAlertsPlaySound,
                     blacklistAlertsTeammates,
                     blacklistAlertsSound,
                     blacklistAlertsLobbies,
                     nicknameAlertsLobbies,
                     displaysTagMdiIcons,
                     duelsPerformance,
                     enumChatFormatting,
                     accentColor,
                     showTimers,
                     compactTimers,
                     showInLobbies,
                     hideHitboxForSelf,
                     muteLobbyPortalSounds,
                     cleanChat,
                     fixReplayAutocomplete,
                     addAutoWhoInReplay,
                     copyReplayLink,
                     showCapeOnNickSkin,
                     showNicknameNextToRealUser,
                     nicknameAlerts,
                     websocketExperiments,
                     null
                  );
               }
            }

            throw new NoSuchElementException("Collection contains no element matching the predicate.");
         }
      }

      throw new NoSuchElementException("Collection contains no element matching the predicate.");
   }

   @NotNull
   public static final List<AutotextEntry> toAutotextEntries(@NotNull List<WebsocketAutotextEntry> receiver) {
      Set seenAliases = new LinkedHashSet();
      Iterable iterable = receiver;
      ArrayList entries = new ArrayList();

      for (Object rawEntry : iterable) {
         WebsocketAutotextEntry websocketAutotextEntry = (WebsocketAutotextEntry)rawEntry;
         String alias = AliasExpander.normalizeAlias(websocketAutotextEntry.getAlias());
         String message = StringsKt.trim(websocketAutotextEntry.getText()).toString();
         AutotextEntry autotextEntry1 = message.length() == 0
            ? null
            : (
               alias.length() == 0 && websocketAutotextEntry.getKeybind() == 0
                  ? null
                  : (alias.length() > 0 && !seenAliases.add(alias) ? null : new AutotextEntry(alias, message, websocketAutotextEntry.getKeybind()))
            );
         if (autotextEntry1 != null) {
            AutotextEntry autotextEntry = autotextEntry1;
            entries.add(autotextEntry);
         }
      }

      return entries;
   }
}
