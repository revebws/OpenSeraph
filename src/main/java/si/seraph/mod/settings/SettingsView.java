package si.seraph.mod.settings;

import java.util.List;
import java.util.Set;

import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.minecraft.util.EnumChatFormatting;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import si.seraph.mod.config.WebsocketEnumColourRule;
import si.seraph.mod.config.WebsocketExperiments;
import si.seraph.mod.util.KotlinInterop;

public final class SettingsView {
   @NotNull
   private final String hypixelApiKey;
   @NotNull
   private final String hypixelCustomProxy;
   private final boolean autotextEnabled;
   private final boolean autotextHypixelOnly;
   @NotNull
   private final List<AutotextEntry> autotext;
   private final boolean useSeraphPlayerCache;
   @NotNull
   private final HttpServerConfig httpServer;
   private final byte overlayAlpha;
   private final int autoRefreshAttempts;
   @NotNull
   private final TextAlignment overlayAnchor;
   private final int overlayOffsetX;
   private final int overlayOffsetY;
   private final float overlayScale;
   @NotNull
   private final TabListConfig tabList;
   @NotNull
   private final OverlayModeSettings<BedwarsColors> bedwarsOverlay;
   @NotNull
   private final OverlayModeSettings<SkywarsColors> skywarsOverlay;
   @NotNull
   private final OverlayModeSettings<DuelsColors> duelsOverlay;
   private final boolean highlightSnipers;
   private final boolean highlightPlayers;
   private final boolean highlightSelf;
   private final int sniperHighlightColor;
   @NotNull
   private final List<String> customCubelifyApis;
   private final boolean legacyNetworkCompatibility;
   private final boolean autoBlockCheck;
   private final boolean legitScaffoldCheck;
   private final boolean noBreakDelayCheck;
   private final boolean anticheatIgnoreNpcs;
   private final boolean anticheatFlagPlaySound;
   @NotNull
   private final String anticheatFlagSound;
   @NotNull
   private final String anticheatFlagMessage;
   private final int autoBlockThreshold;
   private final int legitScaffoldThreshold;
   private final int noBreakDelayThreshold;
   private final int noBreakDelayStreak;
   private final int noBreakDelayCooldown;
   private final boolean useMiddleClickInBwGuis;
   private final boolean replacePingData;
   private final boolean autoWho;
   private final boolean bedwarsHitboxes;
   private final boolean missingTrapReminder;
   private final boolean shoutTimer;
   private final int shoutTimerSeconds;
   @NotNull
   private final String chatPrefix;
   private final int missingTrapReminderSeconds;
   private final int openConfigKeyCode;
   private final int recheckKeyCode;
   private final int clearPlayersKeyCode;
   private final int toggleOverlayKeyCode;
   private final boolean randomizedAutoGG;
   private final boolean autoSafeList;
   @NotNull
   private final NotifierMode magicMilkTimerMode;
   @NotNull
   private final String magicMilkTimerSound;
   @NotNull
   private final NotifierMode jumpBoostReminderMode;
   @NotNull
   private final String jumpBoostReminderSound;
   @NotNull
   private final NotifierMode miningFatigueNotifierMode;
   @NotNull
   private final String miningFatigueNotifierSound;
   @NotNull
   private final NotifierMode outOfArrowsReminderMode;
   @NotNull
   private final String outOfArrowsReminderSound;
   private final boolean removeParticles;
   private final boolean blockDropProtection;
   private final boolean showDistanceShot;
   @NotNull
   private final Set<WebsocketEnumColourRule> distanceShotColour;
   private final boolean betterTab;
   private final boolean muteOwnSteps;
   private final boolean tradeIndicator;
   private final boolean patpatModToggle;
   private final int nickKeyCode;
   private final int patKeyCode;
   private final boolean blacklistAlerts;
   private final boolean alertsInPartyChat;
   private final int partyChatIntervalSeconds;
   @NotNull
   private final String partyChatCommand;
   private final int partyChatQueueLimit;
   @NotNull
   private final String blacklistAlertMessage;
   @NotNull
   private final String nicknameAlertMessage;
   private final boolean blacklistAlertsVerifiedOnly;
   private final boolean blacklistAlertsPlaySound;
   private final boolean blacklistAlertsTeammate;
   @NotNull
   private final String blacklistAlertsSound;
   private final boolean blacklistAlertsInLobbies;
   private final boolean nicknameAlertsInLobbies;
   private final boolean mdiIconRendering;
   private final boolean duelsPerformance;
   @NotNull
   private final EnumChatFormatting primaryColor;
   @NotNull
   private final EnumChatFormatting accentColor;
   private final boolean showTimers;
   private final boolean compactTimers;
   private final boolean overlayInLobbies;
   private final boolean hideHitboxForSelf;
   private final boolean muteLobbyPortalSounds;
   private final boolean cleanChat;
   private final boolean fixReplayAutoComplete;
   private final boolean addAutoWhoInReplay;
   private final boolean copyReplayLink;
   private final boolean showCapeOnNickSkin;
   private final boolean showNicknameNextToRealUser;
   private final boolean nicknameAlerts;
   @NotNull
   private final WebsocketExperiments experiments;

   private SettingsView(
      String hypixelApiKey,
      String hypixelCustomProxy,
      boolean autotextEnabled,
      boolean autotextHypixelOnly,
      List<AutotextEntry> autotext,
      boolean useSeraphPlayerCache,
      HttpServerConfig httpServer,
      byte overlayAlpha,
      int autoRefreshAttempts,
      TextAlignment overlayAnchor,
      int overlayOffsetX,
      int overlayOffsetY,
      float overlayScale,
      TabListConfig tabList,
      OverlayModeSettings<BedwarsColors> bedwarsOverlay,
      OverlayModeSettings<SkywarsColors> skywarsOverlay,
      OverlayModeSettings<DuelsColors> duelsOverlay,
      boolean highlightSnipers,
      boolean highlightPlayers,
      boolean highlightSelf,
      int sniperHighlightColor,
      List<String> customCubelifyApis,
      boolean legacyNetworkCompatibility,
      boolean autoBlockCheck,
      boolean legitScaffoldCheck,
      boolean noBreakDelayCheck,
      boolean anticheatIgnoreNpcs,
      boolean anticheatFlagPlaySound,
      String anticheatFlagSound,
      String anticheatFlagMessage,
      int autoBlockThreshold,
      int legitScaffoldThreshold,
      int noBreakDelayThreshold,
      int noBreakDelayStreak,
      int noBreakDelayCooldown,
      boolean useMiddleClickInBwGuis,
      boolean replacePingData,
      boolean autoWho,
      boolean bedwarsHitboxes,
      boolean missingTrapReminder,
      boolean shoutTimer,
      int shoutTimerSeconds,
      String chatPrefix,
      int missingTrapReminderSeconds,
      int openConfigKeyCode,
      int recheckKeyCode,
      int clearPlayersKeyCode,
      int toggleOverlayKeyCode,
      boolean randomizedAutoGG,
      boolean autoSafeList,
      NotifierMode magicMilkTimerMode,
      String magicMilkTimerSound,
      NotifierMode jumpBoostReminderMode,
      String jumpBoostReminderSound,
      NotifierMode miningFatigueNotifierMode,
      String miningFatigueNotifierSound,
      NotifierMode outOfArrowsReminderMode,
      String outOfArrowsReminderSound,
      boolean removeParticles,
      boolean blockDropProtection,
      boolean showDistanceShot,
      Set<WebsocketEnumColourRule> distanceShotColour,
      boolean betterTab,
      boolean muteOwnSteps,
      boolean tradeIndicator,
      boolean patpatModToggle,
      int nickKeyCode,
      int patKeyCode,
      boolean blacklistAlerts,
      boolean alertsInPartyChat,
      int partyChatIntervalSeconds,
      String partyChatCommand,
      int partyChatQueueLimit,
      String blacklistAlertMessage,
      String nicknameAlertMessage,
      boolean blacklistAlertsVerifiedOnly,
      boolean blacklistAlertsPlaySound,
      boolean blacklistAlertsTeammate,
      String blacklistAlertsSound,
      boolean blacklistAlertsInLobbies,
      boolean nicknameAlertsInLobbies,
      boolean mdiIconRendering,
      boolean duelsPerformance,
      EnumChatFormatting primaryColor,
      EnumChatFormatting accentColor,
      boolean showTimers,
      boolean compactTimers,
      boolean overlayInLobbies,
      boolean hideHitboxForSelf,
      boolean muteLobbyPortalSounds,
      boolean cleanChat,
      boolean fixReplayAutoComplete,
      boolean addAutoWhoInReplay,
      boolean copyReplayLink,
      boolean showCapeOnNickSkin,
      boolean showNicknameNextToRealUser,
      boolean nicknameAlerts,
      WebsocketExperiments experiments
   ) {
      this.hypixelApiKey = hypixelApiKey;
      this.hypixelCustomProxy = hypixelCustomProxy;
      this.autotextEnabled = autotextEnabled;
      this.autotextHypixelOnly = autotextHypixelOnly;
      this.autotext = autotext;
      this.useSeraphPlayerCache = useSeraphPlayerCache;
      this.httpServer = httpServer;
      this.overlayAlpha = overlayAlpha;
      this.autoRefreshAttempts = autoRefreshAttempts;
      this.overlayAnchor = overlayAnchor;
      this.overlayOffsetX = overlayOffsetX;
      this.overlayOffsetY = overlayOffsetY;
      this.overlayScale = overlayScale;
      this.tabList = tabList;
      this.bedwarsOverlay = bedwarsOverlay;
      this.skywarsOverlay = skywarsOverlay;
      this.duelsOverlay = duelsOverlay;
      this.highlightSnipers = highlightSnipers;
      this.highlightPlayers = highlightPlayers;
      this.highlightSelf = highlightSelf;
      this.sniperHighlightColor = sniperHighlightColor;
      this.customCubelifyApis = customCubelifyApis;
      this.legacyNetworkCompatibility = legacyNetworkCompatibility;
      this.autoBlockCheck = autoBlockCheck;
      this.legitScaffoldCheck = legitScaffoldCheck;
      this.noBreakDelayCheck = noBreakDelayCheck;
      this.anticheatIgnoreNpcs = anticheatIgnoreNpcs;
      this.anticheatFlagPlaySound = anticheatFlagPlaySound;
      this.anticheatFlagSound = anticheatFlagSound;
      this.anticheatFlagMessage = anticheatFlagMessage;
      this.autoBlockThreshold = autoBlockThreshold;
      this.legitScaffoldThreshold = legitScaffoldThreshold;
      this.noBreakDelayThreshold = noBreakDelayThreshold;
      this.noBreakDelayStreak = noBreakDelayStreak;
      this.noBreakDelayCooldown = noBreakDelayCooldown;
      this.useMiddleClickInBwGuis = useMiddleClickInBwGuis;
      this.replacePingData = replacePingData;
      this.autoWho = autoWho;
      this.bedwarsHitboxes = bedwarsHitboxes;
      this.missingTrapReminder = missingTrapReminder;
      this.shoutTimer = shoutTimer;
      this.shoutTimerSeconds = shoutTimerSeconds;
      this.chatPrefix = chatPrefix;
      this.missingTrapReminderSeconds = missingTrapReminderSeconds;
      this.openConfigKeyCode = openConfigKeyCode;
      this.recheckKeyCode = recheckKeyCode;
      this.clearPlayersKeyCode = clearPlayersKeyCode;
      this.toggleOverlayKeyCode = toggleOverlayKeyCode;
      this.randomizedAutoGG = randomizedAutoGG;
      this.autoSafeList = autoSafeList;
      this.magicMilkTimerMode = magicMilkTimerMode;
      this.magicMilkTimerSound = magicMilkTimerSound;
      this.jumpBoostReminderMode = jumpBoostReminderMode;
      this.jumpBoostReminderSound = jumpBoostReminderSound;
      this.miningFatigueNotifierMode = miningFatigueNotifierMode;
      this.miningFatigueNotifierSound = miningFatigueNotifierSound;
      this.outOfArrowsReminderMode = outOfArrowsReminderMode;
      this.outOfArrowsReminderSound = outOfArrowsReminderSound;
      this.removeParticles = removeParticles;
      this.blockDropProtection = blockDropProtection;
      this.showDistanceShot = showDistanceShot;
      this.distanceShotColour = distanceShotColour;
      this.betterTab = betterTab;
      this.muteOwnSteps = muteOwnSteps;
      this.tradeIndicator = tradeIndicator;
      this.patpatModToggle = patpatModToggle;
      this.nickKeyCode = nickKeyCode;
      this.patKeyCode = patKeyCode;
      this.blacklistAlerts = blacklistAlerts;
      this.alertsInPartyChat = alertsInPartyChat;
      this.partyChatIntervalSeconds = partyChatIntervalSeconds;
      this.partyChatCommand = partyChatCommand;
      this.partyChatQueueLimit = partyChatQueueLimit;
      this.blacklistAlertMessage = blacklistAlertMessage;
      this.nicknameAlertMessage = nicknameAlertMessage;
      this.blacklistAlertsVerifiedOnly = blacklistAlertsVerifiedOnly;
      this.blacklistAlertsPlaySound = blacklistAlertsPlaySound;
      this.blacklistAlertsTeammate = blacklistAlertsTeammate;
      this.blacklistAlertsSound = blacklistAlertsSound;
      this.blacklistAlertsInLobbies = blacklistAlertsInLobbies;
      this.nicknameAlertsInLobbies = nicknameAlertsInLobbies;
      this.mdiIconRendering = mdiIconRendering;
      this.duelsPerformance = duelsPerformance;
      this.primaryColor = primaryColor;
      this.accentColor = accentColor;
      this.showTimers = showTimers;
      this.compactTimers = compactTimers;
      this.overlayInLobbies = overlayInLobbies;
      this.hideHitboxForSelf = hideHitboxForSelf;
      this.muteLobbyPortalSounds = muteLobbyPortalSounds;
      this.cleanChat = cleanChat;
      this.fixReplayAutoComplete = fixReplayAutoComplete;
      this.addAutoWhoInReplay = addAutoWhoInReplay;
      this.copyReplayLink = copyReplayLink;
      this.showCapeOnNickSkin = showCapeOnNickSkin;
      this.showNicknameNextToRealUser = showNicknameNextToRealUser;
      this.nicknameAlerts = nicknameAlerts;
      this.experiments = experiments;
   }

   public SettingsView(
      String hypixelApiKey,
      String hypixelCustomProxy,
      boolean autotextEnabled,
      boolean autotextHypixelOnly,
      List autotext,
      boolean useSeraphPlayerCache,
      HttpServerConfig httpServerConfig,
      byte overlayAlpha,
      int autoRefreshAttempts,
      TextAlignment textAlignment,
      int overlayOffsetX,
      int overlayOffsetY,
      float overlayScale,
      TabListConfig tabListConfig,
      OverlayModeSettings overlayModeSettings,
      OverlayModeSettings skywarsOverlay,
      OverlayModeSettings duelsOverlay,
      boolean highlightSnipers,
      boolean highlightPlayers,
      boolean highlightSelf,
      int sniperHighlightColor,
      List customCubelifyApis,
      boolean legacyNetworkCompatibility,
      boolean autoBlockCheck,
      boolean legitScaffoldCheck,
      boolean noBreakDelayCheck,
      boolean anticheatIgnoreNpcs,
      boolean anticheatFlagPlaySound,
      String anticheatFlagSound,
      String anticheatFlagMessage,
      int autoBlockThreshold,
      int legitScaffoldThreshold,
      int noBreakDelayThreshold,
      int noBreakDelayStreak,
      int noBreakDelayCooldown,
      boolean useMiddleClickInBwGuis,
      boolean replacePingData,
      boolean autoWho,
      boolean bedwarsHitboxes,
      boolean missingTrapReminder,
      boolean shoutTimer,
      int shoutTimerSeconds,
      String chatPrefix,
      int missingTrapReminderSeconds,
      int openConfigKeyCode,
      int recheckKeyCode,
      int clearPlayersKeyCode,
      int toggleOverlayKeyCode,
      boolean randomizedAutoGG,
      boolean autoSafeList,
      NotifierMode notifierMode,
      String magicMilkTimerSound,
      NotifierMode jumpBoostReminderMode,
      String jumpBoostReminderSound,
      NotifierMode miningFatigueNotifierMode,
      String miningFatigueNotifierSound,
      NotifierMode outOfArrowsReminderMode,
      String outOfArrowsReminderSound,
      boolean removeParticles,
      boolean blockDropProtection,
      boolean showDistanceShot,
      Set distanceShotColour,
      boolean betterTab,
      boolean muteOwnSteps,
      boolean tradeIndicator,
      boolean patpatModToggle,
      int nickKeyCode,
      int patKeyCode,
      boolean blacklistAlerts,
      boolean alertsInPartyChat,
      int partyChatIntervalSeconds,
      String partyChatCommand,
      int partyChatQueueLimit,
      String blacklistAlertMessage,
      String nicknameAlertMessage,
      boolean blacklistAlertsVerifiedOnly,
      boolean blacklistAlertsPlaySound,
      boolean blacklistAlertsTeammate,
      String blacklistAlertsSound,
      boolean blacklistAlertsInLobbies,
      boolean nicknameAlertsInLobbies,
      boolean mdiIconRendering,
      boolean duelsPerformance,
      EnumChatFormatting enumChatFormatting,
      EnumChatFormatting accentColor,
      boolean showTimers,
      boolean compactTimers,
      boolean overlayInLobbies,
      boolean hideHitboxForSelf,
      boolean muteLobbyPortalSounds,
      boolean cleanChat,
      boolean fixReplayAutoComplete,
      boolean addAutoWhoInReplay,
      boolean copyReplayLink,
      boolean showCapeOnNickSkin,
      boolean showNicknameNextToRealUser,
      boolean nicknameAlerts,
      WebsocketExperiments websocketExperiments,
      int firstMask,
      int secondMask,
      int thirdMask,
      int mask,
      DefaultConstructorMarker defaultConstructorMarker
   ) {
      this(
         hypixelApiKey,
         hypixelCustomProxy,
         (firstMask & 4) != 0 || autotextEnabled,
         (firstMask & 8) != 0 || autotextHypixelOnly,
         ((firstMask & 16) != 0) ? CollectionsKt.emptyList() : autotext,
         (firstMask & 32) == 0 && useSeraphPlayerCache,
         httpServerConfig,
         ((firstMask & 128) != 0) ? -1 : overlayAlpha,
         autoRefreshAttempts,
         textAlignment,
         overlayOffsetX,
         overlayOffsetY,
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
         autoBlockCheck,
         legitScaffoldCheck,
         noBreakDelayCheck,
         anticheatIgnoreNpcs,
         anticheatFlagPlaySound,
         anticheatFlagSound,
         anticheatFlagMessage,
         autoBlockThreshold,
         legitScaffoldThreshold,
         noBreakDelayThreshold,
         noBreakDelayStreak,
         noBreakDelayCooldown,
         useMiddleClickInBwGuis,
         replacePingData,
         autoWho,
         bedwarsHitboxes,
         missingTrapReminder,
         shoutTimer,
         shoutTimerSeconds,
         chatPrefix,
         missingTrapReminderSeconds,
         openConfigKeyCode,
         recheckKeyCode,
         clearPlayersKeyCode,
         toggleOverlayKeyCode,
         randomizedAutoGG,
         autoSafeList,
         notifierMode,
         magicMilkTimerSound,
         jumpBoostReminderMode,
         jumpBoostReminderSound,
         miningFatigueNotifierMode,
         miningFatigueNotifierSound,
         outOfArrowsReminderMode,
         outOfArrowsReminderSound,
         removeParticles,
         blockDropProtection,
         showDistanceShot,
         distanceShotColour,
         betterTab,
         muteOwnSteps,
         tradeIndicator,
         patpatModToggle,
         nickKeyCode,
         patKeyCode,
         blacklistAlerts,
         alertsInPartyChat,
         partyChatIntervalSeconds,
         partyChatCommand,
         partyChatQueueLimit,
         blacklistAlertMessage,
         nicknameAlertMessage,
         blacklistAlertsVerifiedOnly,
         blacklistAlertsPlaySound,
         blacklistAlertsTeammate,
         blacklistAlertsSound,
         blacklistAlertsInLobbies,
         nicknameAlertsInLobbies,
         mdiIconRendering,
         duelsPerformance,
         enumChatFormatting,
         accentColor,
         showTimers,
         compactTimers,
         overlayInLobbies,
         hideHitboxForSelf,
         muteLobbyPortalSounds,
         cleanChat,
         fixReplayAutoComplete,
         addAutoWhoInReplay,
         copyReplayLink,
         showCapeOnNickSkin,
         showNicknameNextToRealUser,
         nicknameAlerts,
         ((mask & 2) != 0) ? new WebsocketExperiments(false, false, false, 7, null) : websocketExperiments,
         null
      );
   }

   @NotNull
   public final String getHypixelApiKey() {
      return this.hypixelApiKey;
   }

   @NotNull
   public final String getHypixelCustomProxy() {
      return this.hypixelCustomProxy;
   }

   public final boolean isAutotextEnabled() {
      return this.autotextEnabled;
   }

   public final boolean isAutotextHypixelOnly() {
      return this.autotextHypixelOnly;
   }

   @NotNull
   public final List<AutotextEntry> getAutotext() {
      return this.autotext;
   }

   public final boolean isUseSeraphPlayerCache() {
      return this.useSeraphPlayerCache;
   }

   @NotNull
   public final HttpServerConfig getHttpServer() {
      return this.httpServer;
   }

   public final byte getOverlayAlpha() {
      return this.overlayAlpha;
   }

   public final int getAutoRefreshAttempts() {
      return this.autoRefreshAttempts;
   }

   @NotNull
   public final TextAlignment getOverlayAnchor() {
      return this.overlayAnchor;
   }

   public final int getOverlayOffsetX() {
      return this.overlayOffsetX;
   }

   public final int getOverlayOffsetY() {
      return this.overlayOffsetY;
   }

   public final float getOverlayScale() {
      return this.overlayScale;
   }

   @NotNull
   public final TabListConfig getTabList() {
      return this.tabList;
   }

   @NotNull
   public final OverlayModeSettings<BedwarsColors> getBedwarsOverlay() {
      return this.bedwarsOverlay;
   }

   @NotNull
   public final OverlayModeSettings<SkywarsColors> getSkywarsOverlay() {
      return this.skywarsOverlay;
   }

   @NotNull
   public final OverlayModeSettings<DuelsColors> getDuelsOverlay() {
      return this.duelsOverlay;
   }

   public final boolean isHighlightSnipers() {
      return this.highlightSnipers;
   }

   public final boolean isHighlightPlayers() {
      return this.highlightPlayers;
   }

   public final boolean isHighlightSelf() {
      return this.highlightSelf;
   }

   public final int getSniperHighlightColor() {
      return this.sniperHighlightColor;
   }

   @NotNull
   public final List<String> getCustomCubelifyApis() {
      return this.customCubelifyApis;
   }

   public final boolean isLegacyNetworkCompatibility() {
      return this.legacyNetworkCompatibility;
   }

   public final boolean isAutoBlockCheck() {
      return this.autoBlockCheck;
   }

   public final boolean isLegitScaffoldCheck() {
      return this.legitScaffoldCheck;
   }

   public final boolean isNoBreakDelayCheck() {
      return this.noBreakDelayCheck;
   }

   public final boolean isAnticheatIgnoreNpcs() {
      return this.anticheatIgnoreNpcs;
   }

   public final boolean isAnticheatFlagPlaySound() {
      return this.anticheatFlagPlaySound;
   }

   @NotNull
   public final String getAnticheatFlagSound() {
      return this.anticheatFlagSound;
   }

   @NotNull
   public final String getAnticheatFlagMessage() {
      return this.anticheatFlagMessage;
   }

   public final int getAutoBlockThreshold() {
      return this.autoBlockThreshold;
   }

   public final int getLegitScaffoldThreshold() {
      return this.legitScaffoldThreshold;
   }

   public final int getNoBreakDelayThreshold() {
      return this.noBreakDelayThreshold;
   }

   public final int getNoBreakDelayStreak() {
      return this.noBreakDelayStreak;
   }

   public final int getNoBreakDelayCooldown() {
      return this.noBreakDelayCooldown;
   }

   public final boolean isUseMiddleClickInBwGuis() {
      return this.useMiddleClickInBwGuis;
   }

   public final boolean isReplacePingData() {
      return this.replacePingData;
   }

   public final boolean isAutoWho() {
      return this.autoWho;
   }

   public final boolean isBedwarsHitboxes() {
      return this.bedwarsHitboxes;
   }

   public final boolean isMissingTrapReminder() {
      return this.missingTrapReminder;
   }

   public final boolean isShoutTimer() {
      return this.shoutTimer;
   }

   public final int getShoutTimerSeconds() {
      return this.shoutTimerSeconds;
   }

   @NotNull
   public final String getChatPrefix() {
      return this.chatPrefix;
   }

   public final int getMissingTrapReminderSeconds() {
      return this.missingTrapReminderSeconds;
   }

   public final int getOpenConfigKeyCode() {
      return this.openConfigKeyCode;
   }

   public final int getRecheckKeyCode() {
      return this.recheckKeyCode;
   }

   public final int getClearPlayersKeyCode() {
      return this.clearPlayersKeyCode;
   }

   public final int getToggleOverlayKeyCode() {
      return this.toggleOverlayKeyCode;
   }

   public final boolean isRandomizedAutoGG() {
      return this.randomizedAutoGG;
   }

   public final boolean isAutoSafeList() {
      return this.autoSafeList;
   }

   @NotNull
   public final NotifierMode getMagicMilkTimerMode() {
      return this.magicMilkTimerMode;
   }

   @NotNull
   public final String getMagicMilkTimerSound() {
      return this.magicMilkTimerSound;
   }

   @NotNull
   public final NotifierMode getJumpBoostReminderMode() {
      return this.jumpBoostReminderMode;
   }

   @NotNull
   public final String getJumpBoostReminderSound() {
      return this.jumpBoostReminderSound;
   }

   @NotNull
   public final NotifierMode getMiningFatigueNotifierMode() {
      return this.miningFatigueNotifierMode;
   }

   @NotNull
   public final String getMiningFatigueNotifierSound() {
      return this.miningFatigueNotifierSound;
   }

   @NotNull
   public final NotifierMode getOutOfArrowsReminderMode() {
      return this.outOfArrowsReminderMode;
   }

   @NotNull
   public final String getOutOfArrowsReminderSound() {
      return this.outOfArrowsReminderSound;
   }

   public final boolean isRemoveParticles() {
      return this.removeParticles;
   }

   public final boolean isBlockDropProtection() {
      return this.blockDropProtection;
   }

   public final boolean isShowDistanceShot() {
      return this.showDistanceShot;
   }

   @NotNull
   public final Set<WebsocketEnumColourRule> getDistanceShotColour() {
      return this.distanceShotColour;
   }

   public final boolean isBetterTab() {
      return this.betterTab;
   }

   public final boolean isMuteOwnSteps() {
      return this.muteOwnSteps;
   }

   public final boolean isTradeIndicator() {
      return this.tradeIndicator;
   }

   public final boolean isPatpatModToggle() {
      return this.patpatModToggle;
   }

   public final int getNickKeyCode() {
      return this.nickKeyCode;
   }

   public final int getPatKeyCode() {
      return this.patKeyCode;
   }

   public final boolean isBlacklistAlerts() {
      return this.blacklistAlerts;
   }

   public final boolean isAlertsInPartyChat() {
      return this.alertsInPartyChat;
   }

   public final int getPartyChatIntervalSeconds() {
      return this.partyChatIntervalSeconds;
   }

   @NotNull
   public final String getPartyChatCommand() {
      return this.partyChatCommand;
   }

   public final int getPartyChatQueueLimit() {
      return this.partyChatQueueLimit;
   }

   @NotNull
   public final String getBlacklistAlertMessage() {
      return this.blacklistAlertMessage;
   }

   @NotNull
   public final String getNicknameAlertMessage() {
      return this.nicknameAlertMessage;
   }

   public final boolean isBlacklistAlertsVerifiedOnly() {
      return this.blacklistAlertsVerifiedOnly;
   }

   public final boolean isBlacklistAlertsPlaySound() {
      return this.blacklistAlertsPlaySound;
   }

   public final boolean isBlacklistAlertsTeammate() {
      return this.blacklistAlertsTeammate;
   }

   @NotNull
   public final String getBlacklistAlertsSound() {
      return this.blacklistAlertsSound;
   }

   public final boolean isBlacklistAlertsInLobbies() {
      return this.blacklistAlertsInLobbies;
   }

   public final boolean isNicknameAlertsInLobbies() {
      return this.nicknameAlertsInLobbies;
   }

   public final boolean isMdiIconRendering() {
      return this.mdiIconRendering;
   }

   public final boolean isDuelsPerformance() {
      return this.duelsPerformance;
   }

   @NotNull
   public final EnumChatFormatting getPrimaryColor() {
      return this.primaryColor;
   }

   @NotNull
   public final EnumChatFormatting getAccentColor() {
      return this.accentColor;
   }

   public final boolean isShowTimers() {
      return this.showTimers;
   }

   public final boolean isCompactTimers() {
      return this.compactTimers;
   }

   public final boolean isOverlayInLobbies() {
      return this.overlayInLobbies;
   }

   public final boolean isHideHitboxForSelf() {
      return this.hideHitboxForSelf;
   }

   public final boolean isMuteLobbyPortalSounds() {
      return this.muteLobbyPortalSounds;
   }

   public final boolean isCleanChat() {
      return this.cleanChat;
   }

   public final boolean isFixReplayAutoComplete() {
      return this.fixReplayAutoComplete;
   }

   public final boolean isAddAutoWhoInReplay() {
      return this.addAutoWhoInReplay;
   }

   public final boolean isCopyReplayLink() {
      return this.copyReplayLink;
   }

   public final boolean isShowCapeOnNickSkin() {
      return this.showCapeOnNickSkin;
   }

   public final boolean isShowNicknameNextToRealUser() {
      return this.showNicknameNextToRealUser;
   }

   public final boolean isNicknameAlerts() {
      return this.nicknameAlerts;
   }

   @NotNull
   public final WebsocketExperiments getExperiments() {
      return this.experiments;
   }

   @NotNull
   public final String component1() {
      return this.hypixelApiKey;
   }

   @NotNull
   public final String component2() {
      return this.hypixelCustomProxy;
   }

   public final boolean component3() {
      return this.autotextEnabled;
   }

   public final boolean component4() {
      return this.autotextHypixelOnly;
   }

   @NotNull
   public final List<AutotextEntry> component5() {
      return this.autotext;
   }

   public final boolean component6() {
      return this.useSeraphPlayerCache;
   }

   @NotNull
   public final HttpServerConfig component7() {
      return this.httpServer;
   }

   public final byte component8() {
      return this.overlayAlpha;
   }

   public final int component9() {
      return this.autoRefreshAttempts;
   }

   @NotNull
   public final TextAlignment component10() {
      return this.overlayAnchor;
   }

   public final int component11() {
      return this.overlayOffsetX;
   }

   public final int component12() {
      return this.overlayOffsetY;
   }

   public final float component13() {
      return this.overlayScale;
   }

   @NotNull
   public final TabListConfig component14() {
      return this.tabList;
   }

   @NotNull
   public final OverlayModeSettings<BedwarsColors> component15() {
      return this.bedwarsOverlay;
   }

   @NotNull
   public final OverlayModeSettings<SkywarsColors> component16() {
      return this.skywarsOverlay;
   }

   @NotNull
   public final OverlayModeSettings<DuelsColors> component17() {
      return this.duelsOverlay;
   }

   public final boolean component18() {
      return this.highlightSnipers;
   }

   public final boolean component19() {
      return this.highlightPlayers;
   }

   public final boolean component20() {
      return this.highlightSelf;
   }

   public final int component21() {
      return this.sniperHighlightColor;
   }

   @NotNull
   public final List<String> component22() {
      return this.customCubelifyApis;
   }

   public final boolean component23() {
      return this.legacyNetworkCompatibility;
   }

   public final boolean component24() {
      return this.autoBlockCheck;
   }

   public final boolean component25() {
      return this.legitScaffoldCheck;
   }

   public final boolean component26() {
      return this.noBreakDelayCheck;
   }

   public final boolean component27() {
      return this.anticheatIgnoreNpcs;
   }

   public final boolean component28() {
      return this.anticheatFlagPlaySound;
   }

   @NotNull
   public final String component29() {
      return this.anticheatFlagSound;
   }

   @NotNull
   public final String component30() {
      return this.anticheatFlagMessage;
   }

   public final int component31() {
      return this.autoBlockThreshold;
   }

   public final int component32() {
      return this.legitScaffoldThreshold;
   }

   public final int component33() {
      return this.noBreakDelayThreshold;
   }

   public final int component34() {
      return this.noBreakDelayStreak;
   }

   public final int component35() {
      return this.noBreakDelayCooldown;
   }

   public final boolean component36() {
      return this.useMiddleClickInBwGuis;
   }

   public final boolean component37() {
      return this.replacePingData;
   }

   public final boolean component38() {
      return this.autoWho;
   }

   public final boolean component39() {
      return this.bedwarsHitboxes;
   }

   public final boolean component40() {
      return this.missingTrapReminder;
   }

   public final boolean component41() {
      return this.shoutTimer;
   }

   public final int component42() {
      return this.shoutTimerSeconds;
   }

   @NotNull
   public final String component43() {
      return this.chatPrefix;
   }

   public final int component44() {
      return this.missingTrapReminderSeconds;
   }

   public final int component45() {
      return this.openConfigKeyCode;
   }

   public final int component46() {
      return this.recheckKeyCode;
   }

   public final int component47() {
      return this.clearPlayersKeyCode;
   }

   public final int component48() {
      return this.toggleOverlayKeyCode;
   }

   public final boolean component49() {
      return this.randomizedAutoGG;
   }

   public final boolean component50() {
      return this.autoSafeList;
   }

   @NotNull
   public final NotifierMode component51() {
      return this.magicMilkTimerMode;
   }

   @NotNull
   public final String component52() {
      return this.magicMilkTimerSound;
   }

   @NotNull
   public final NotifierMode component53() {
      return this.jumpBoostReminderMode;
   }

   @NotNull
   public final String component54() {
      return this.jumpBoostReminderSound;
   }

   @NotNull
   public final NotifierMode component55() {
      return this.miningFatigueNotifierMode;
   }

   @NotNull
   public final String component56() {
      return this.miningFatigueNotifierSound;
   }

   @NotNull
   public final NotifierMode component57() {
      return this.outOfArrowsReminderMode;
   }

   @NotNull
   public final String component58() {
      return this.outOfArrowsReminderSound;
   }

   public final boolean component59() {
      return this.removeParticles;
   }

   public final boolean component60() {
      return this.blockDropProtection;
   }

   public final boolean component61() {
      return this.showDistanceShot;
   }

   @NotNull
   public final Set<WebsocketEnumColourRule> component62() {
      return this.distanceShotColour;
   }

   public final boolean component63() {
      return this.betterTab;
   }

   public final boolean component64() {
      return this.muteOwnSteps;
   }

   public final boolean component65() {
      return this.tradeIndicator;
   }

   public final boolean component66() {
      return this.patpatModToggle;
   }

   public final int component67() {
      return this.nickKeyCode;
   }

   public final int component68() {
      return this.patKeyCode;
   }

   public final boolean component69() {
      return this.blacklistAlerts;
   }

   public final boolean component70() {
      return this.alertsInPartyChat;
   }

   public final int component71() {
      return this.partyChatIntervalSeconds;
   }

   @NotNull
   public final String component72() {
      return this.partyChatCommand;
   }

   public final int component73() {
      return this.partyChatQueueLimit;
   }

   @NotNull
   public final String component74() {
      return this.blacklistAlertMessage;
   }

   @NotNull
   public final String component75() {
      return this.nicknameAlertMessage;
   }

   public final boolean component76() {
      return this.blacklistAlertsVerifiedOnly;
   }

   public final boolean component77() {
      return this.blacklistAlertsPlaySound;
   }

   public final boolean component78() {
      return this.blacklistAlertsTeammate;
   }

   @NotNull
   public final String component79() {
      return this.blacklistAlertsSound;
   }

   public final boolean component80() {
      return this.blacklistAlertsInLobbies;
   }

   public final boolean component81() {
      return this.nicknameAlertsInLobbies;
   }

   public final boolean component82() {
      return this.mdiIconRendering;
   }

   public final boolean component83() {
      return this.duelsPerformance;
   }

   @NotNull
   public final EnumChatFormatting component84() {
      return this.primaryColor;
   }

   @NotNull
   public final EnumChatFormatting component85() {
      return this.accentColor;
   }

   public final boolean component86() {
      return this.showTimers;
   }

   public final boolean component87() {
      return this.compactTimers;
   }

   public final boolean component88() {
      return this.overlayInLobbies;
   }

   public final boolean component89() {
      return this.hideHitboxForSelf;
   }

   public final boolean component90() {
      return this.muteLobbyPortalSounds;
   }

   public final boolean component91() {
      return this.cleanChat;
   }

   public final boolean component92() {
      return this.fixReplayAutoComplete;
   }

   public final boolean component93() {
      return this.addAutoWhoInReplay;
   }

   public final boolean component94() {
      return this.copyReplayLink;
   }

   public final boolean component95() {
      return this.showCapeOnNickSkin;
   }

   public final boolean component96() {
      return this.showNicknameNextToRealUser;
   }

   public final boolean component97() {
      return this.nicknameAlerts;
   }

   @NotNull
   public final WebsocketExperiments component98() {
      return this.experiments;
   }

   @NotNull
   public final SettingsView copy(
      @NotNull String hypixelApiKey,
      @NotNull String hypixelCustomProxy,
      boolean autotextEnabled,
      boolean autotextHypixelOnly,
      @NotNull List<AutotextEntry> autotext,
      boolean useSeraphPlayerCache,
      @NotNull HttpServerConfig httpServer,
      byte overlayAlpha,
      int autoRefreshAttempts,
      @NotNull TextAlignment overlayAnchor,
      int overlayOffsetX,
      int overlayOffsetY,
      float overlayScale,
      @NotNull TabListConfig tabList,
      @NotNull OverlayModeSettings<BedwarsColors> bedwarsOverlay,
      @NotNull OverlayModeSettings<SkywarsColors> skywarsOverlay,
      @NotNull OverlayModeSettings<DuelsColors> duelsOverlay,
      boolean highlightSnipers,
      boolean highlightPlayers,
      boolean highlightSelf,
      int sniperHighlightColor,
      @NotNull List<String> customCubelifyApis,
      boolean legacyNetworkCompatibility,
      boolean autoBlockCheck,
      boolean legitScaffoldCheck,
      boolean noBreakDelayCheck,
      boolean anticheatIgnoreNpcs,
      boolean anticheatFlagPlaySound,
      @NotNull String anticheatFlagSound,
      @NotNull String anticheatFlagMessage,
      int autoBlockThreshold,
      int legitScaffoldThreshold,
      int noBreakDelayThreshold,
      int noBreakDelayStreak,
      int noBreakDelayCooldown,
      boolean useMiddleClickInBwGuis,
      boolean replacePingData,
      boolean autoWho,
      boolean bedwarsHitboxes,
      boolean missingTrapReminder,
      boolean shoutTimer,
      int shoutTimerSeconds,
      @NotNull String chatPrefix,
      int missingTrapReminderSeconds,
      int openConfigKeyCode,
      int recheckKeyCode,
      int clearPlayersKeyCode,
      int toggleOverlayKeyCode,
      boolean randomizedAutoGG,
      boolean autoSafeList,
      @NotNull NotifierMode magicMilkTimerMode,
      @NotNull String magicMilkTimerSound,
      @NotNull NotifierMode jumpBoostReminderMode,
      @NotNull String jumpBoostReminderSound,
      @NotNull NotifierMode miningFatigueNotifierMode,
      @NotNull String miningFatigueNotifierSound,
      @NotNull NotifierMode outOfArrowsReminderMode,
      @NotNull String outOfArrowsReminderSound,
      boolean removeParticles,
      boolean blockDropProtection,
      boolean showDistanceShot,
      @NotNull Set<WebsocketEnumColourRule> distanceShotColour,
      boolean betterTab,
      boolean muteOwnSteps,
      boolean tradeIndicator,
      boolean patpatModToggle,
      int nickKeyCode,
      int patKeyCode,
      boolean blacklistAlerts,
      boolean alertsInPartyChat,
      int partyChatIntervalSeconds,
      @NotNull String partyChatCommand,
      int partyChatQueueLimit,
      @NotNull String blacklistAlertMessage,
      @NotNull String nicknameAlertMessage,
      boolean blacklistAlertsVerifiedOnly,
      boolean blacklistAlertsPlaySound,
      boolean blacklistAlertsTeammate,
      @NotNull String blacklistAlertsSound,
      boolean blacklistAlertsInLobbies,
      boolean nicknameAlertsInLobbies,
      boolean mdiIconRendering,
      boolean duelsPerformance,
      @NotNull EnumChatFormatting primaryColor,
      @NotNull EnumChatFormatting accentColor,
      boolean showTimers,
      boolean compactTimers,
      boolean overlayInLobbies,
      boolean hideHitboxForSelf,
      boolean muteLobbyPortalSounds,
      boolean cleanChat,
      boolean fixReplayAutoComplete,
      boolean addAutoWhoInReplay,
      boolean copyReplayLink,
      boolean showCapeOnNickSkin,
      boolean showNicknameNextToRealUser,
      boolean nicknameAlerts,
      @NotNull WebsocketExperiments experiments
   ) {
      return new SettingsView(
         hypixelApiKey,
         hypixelCustomProxy,
         autotextEnabled,
         autotextHypixelOnly,
         autotext,
         useSeraphPlayerCache,
         httpServer,
         overlayAlpha,
         autoRefreshAttempts,
         overlayAnchor,
         overlayOffsetX,
         overlayOffsetY,
         overlayScale,
         tabList,
         bedwarsOverlay,
         skywarsOverlay,
         duelsOverlay,
         highlightSnipers,
         highlightPlayers,
         highlightSelf,
         sniperHighlightColor,
         customCubelifyApis,
         legacyNetworkCompatibility,
         autoBlockCheck,
         legitScaffoldCheck,
         noBreakDelayCheck,
         anticheatIgnoreNpcs,
         anticheatFlagPlaySound,
         anticheatFlagSound,
         anticheatFlagMessage,
         autoBlockThreshold,
         legitScaffoldThreshold,
         noBreakDelayThreshold,
         noBreakDelayStreak,
         noBreakDelayCooldown,
         useMiddleClickInBwGuis,
         replacePingData,
         autoWho,
         bedwarsHitboxes,
         missingTrapReminder,
         shoutTimer,
         shoutTimerSeconds,
         chatPrefix,
         missingTrapReminderSeconds,
         openConfigKeyCode,
         recheckKeyCode,
         clearPlayersKeyCode,
         toggleOverlayKeyCode,
         randomizedAutoGG,
         autoSafeList,
         magicMilkTimerMode,
         magicMilkTimerSound,
         jumpBoostReminderMode,
         jumpBoostReminderSound,
         miningFatigueNotifierMode,
         miningFatigueNotifierSound,
         outOfArrowsReminderMode,
         outOfArrowsReminderSound,
         removeParticles,
         blockDropProtection,
         showDistanceShot,
         distanceShotColour,
         betterTab,
         muteOwnSteps,
         tradeIndicator,
         patpatModToggle,
         nickKeyCode,
         patKeyCode,
         blacklistAlerts,
         alertsInPartyChat,
         partyChatIntervalSeconds,
         partyChatCommand,
         partyChatQueueLimit,
         blacklistAlertMessage,
         nicknameAlertMessage,
         blacklistAlertsVerifiedOnly,
         blacklistAlertsPlaySound,
         blacklistAlertsTeammate,
         blacklistAlertsSound,
         blacklistAlertsInLobbies,
         nicknameAlertsInLobbies,
         mdiIconRendering,
         duelsPerformance,
         primaryColor,
         accentColor,
         showTimers,
         compactTimers,
         overlayInLobbies,
         hideHitboxForSelf,
         muteLobbyPortalSounds,
         cleanChat,
         fixReplayAutoComplete,
         addAutoWhoInReplay,
         copyReplayLink,
         showCapeOnNickSkin,
         showNicknameNextToRealUser,
         nicknameAlerts,
         experiments,
         null
      );
   }

   @NotNull
   @Override
   public String toString() {
      StringBuilder stringBuilder = new StringBuilder();
      stringBuilder.append("Config(hypixelApiKey=")
         .append(this.hypixelApiKey)
         .append(", hypixelCustomProxy=")
         .append(this.hypixelCustomProxy)
         .append(", autotextEnabled=")
         .append(this.autotextEnabled)
         .append(", autotextHypixelOnly=")
         .append(this.autotextHypixelOnly)
         .append(", autotext=")
         .append(this.autotext)
         .append(", useSeraphPlayerCache=")
         .append(this.useSeraphPlayerCache)
         .append(", httpServer=")
         .append(this.httpServer)
         .append(", overlayAlpha=")
         .append(KotlinInterop.toStringUByte(this.overlayAlpha))
         .append(", autoRefreshAttempts=")
         .append(this.autoRefreshAttempts)
         .append(", overlayAnchor=")
         .append(this.overlayAnchor)
         .append(", overlayOffsetX=")
         .append(this.overlayOffsetX)
         .append(", overlayOffsetY=");
      stringBuilder.append(this.overlayOffsetY)
         .append(", overlayScale=")
         .append(this.overlayScale)
         .append(", tabList=")
         .append(this.tabList)
         .append(", bedwarsOverlay=")
         .append(this.bedwarsOverlay)
         .append(", skywarsOverlay=")
         .append(this.skywarsOverlay)
         .append(", duelsOverlay=")
         .append(this.duelsOverlay)
         .append(", highlightSnipers=")
         .append(this.highlightSnipers)
         .append(", highlightPlayers=")
         .append(this.highlightPlayers)
         .append(", highlightSelf=")
         .append(this.highlightSelf)
         .append(", sniperHighlightColor=")
         .append(this.sniperHighlightColor)
         .append(", customCubelifyApis=")
         .append(this.customCubelifyApis)
         .append(", legacyNetworkCompatibility=")
         .append(this.legacyNetworkCompatibility);
      stringBuilder.append(", autoBlockCheck=")
         .append(this.autoBlockCheck)
         .append(", legitScaffoldCheck=")
         .append(this.legitScaffoldCheck)
         .append(", noBreakDelayCheck=")
         .append(this.noBreakDelayCheck)
         .append(", anticheatIgnoreNpcs=")
         .append(this.anticheatIgnoreNpcs)
         .append(", anticheatFlagPlaySound=")
         .append(this.anticheatFlagPlaySound)
         .append(", anticheatFlagSound=")
         .append(this.anticheatFlagSound)
         .append(", anticheatFlagMessage=")
         .append(this.anticheatFlagMessage)
         .append(", autoBlockThreshold=")
         .append(this.autoBlockThreshold)
         .append(", legitScaffoldThreshold=")
         .append(this.legitScaffoldThreshold)
         .append(", noBreakDelayThreshold=")
         .append(this.noBreakDelayThreshold)
         .append(", noBreakDelayStreak=")
         .append(this.noBreakDelayStreak)
         .append(", noBreakDelayCooldown=");
      stringBuilder.append(this.noBreakDelayCooldown)
         .append(", useMiddleClickInBwGuis=")
         .append(this.useMiddleClickInBwGuis)
         .append(", replacePingData=")
         .append(this.replacePingData)
         .append(", autoWho=")
         .append(this.autoWho)
         .append(", bedwarsHitboxes=")
         .append(this.bedwarsHitboxes)
         .append(", missingTrapReminder=")
         .append(this.missingTrapReminder)
         .append(", shoutTimer=")
         .append(this.shoutTimer)
         .append(", shoutTimerSeconds=")
         .append(this.shoutTimerSeconds)
         .append(", chatPrefix=")
         .append(this.chatPrefix)
         .append(", missingTrapReminderSeconds=")
         .append(this.missingTrapReminderSeconds)
         .append(", openConfigKeyCode=")
         .append(this.openConfigKeyCode)
         .append(", recheckKeyCode=")
         .append(this.recheckKeyCode);
      stringBuilder.append(", clearPlayersKeyCode=")
         .append(this.clearPlayersKeyCode)
         .append(", toggleOverlayKeyCode=")
         .append(this.toggleOverlayKeyCode)
         .append(", randomizedAutoGG=")
         .append(this.randomizedAutoGG)
         .append(", autoSafeList=")
         .append(this.autoSafeList)
         .append(", magicMilkTimerMode=")
         .append(this.magicMilkTimerMode)
         .append(", magicMilkTimerSound=")
         .append(this.magicMilkTimerSound)
         .append(", jumpBoostReminderMode=")
         .append(this.jumpBoostReminderMode)
         .append(", jumpBoostReminderSound=")
         .append(this.jumpBoostReminderSound)
         .append(", miningFatigueNotifierMode=")
         .append(this.miningFatigueNotifierMode)
         .append(", miningFatigueNotifierSound=")
         .append(this.miningFatigueNotifierSound)
         .append(", outOfArrowsReminderMode=")
         .append(this.outOfArrowsReminderMode)
         .append(", outOfArrowsReminderSound=");
      stringBuilder.append(this.outOfArrowsReminderSound)
         .append(", removeParticles=")
         .append(this.removeParticles)
         .append(", blockDropProtection=")
         .append(this.blockDropProtection)
         .append(", showDistanceShot=")
         .append(this.showDistanceShot)
         .append(", distanceShotColour=")
         .append(this.distanceShotColour)
         .append(", betterTab=")
         .append(this.betterTab)
         .append(", muteOwnSteps=")
         .append(this.muteOwnSteps)
         .append(", tradeIndicator=")
         .append(this.tradeIndicator)
         .append(", patpatModToggle=")
         .append(this.patpatModToggle)
         .append(", nickKeyCode=")
         .append(this.nickKeyCode)
         .append(", patKeyCode=")
         .append(this.patKeyCode)
         .append(", blacklistAlerts=")
         .append(this.blacklistAlerts);
      stringBuilder.append(", alertsInPartyChat=")
         .append(this.alertsInPartyChat)
         .append(", partyChatIntervalSeconds=")
         .append(this.partyChatIntervalSeconds)
         .append(", partyChatCommand=")
         .append(this.partyChatCommand)
         .append(", partyChatQueueLimit=")
         .append(this.partyChatQueueLimit)
         .append(", blacklistAlertMessage=")
         .append(this.blacklistAlertMessage)
         .append(", nicknameAlertMessage=")
         .append(this.nicknameAlertMessage)
         .append(", blacklistAlertsVerifiedOnly=")
         .append(this.blacklistAlertsVerifiedOnly)
         .append(", blacklistAlertsPlaySound=")
         .append(this.blacklistAlertsPlaySound)
         .append(", blacklistAlertsTeammate=")
         .append(this.blacklistAlertsTeammate)
         .append(", blacklistAlertsSound=")
         .append(this.blacklistAlertsSound)
         .append(", blacklistAlertsInLobbies=")
         .append(this.blacklistAlertsInLobbies)
         .append(", nicknameAlertsInLobbies=");
      stringBuilder.append(this.nicknameAlertsInLobbies)
         .append(", mdiIconRendering=")
         .append(this.mdiIconRendering)
         .append(", duelsPerformance=")
         .append(this.duelsPerformance)
         .append(", primaryColor=")
         .append(this.primaryColor)
         .append(", accentColor=")
         .append(this.accentColor)
         .append(", showTimers=")
         .append(this.showTimers)
         .append(", compactTimers=")
         .append(this.compactTimers)
         .append(", overlayInLobbies=")
         .append(this.overlayInLobbies)
         .append(", hideHitboxForSelf=")
         .append(this.hideHitboxForSelf)
         .append(", muteLobbyPortalSounds=")
         .append(this.muteLobbyPortalSounds)
         .append(", cleanChat=")
         .append(this.cleanChat)
         .append(", fixReplayAutoComplete=")
         .append(this.fixReplayAutoComplete);
      stringBuilder.append(", addAutoWhoInReplay=")
         .append(this.addAutoWhoInReplay)
         .append(", copyReplayLink=")
         .append(this.copyReplayLink)
         .append(", showCapeOnNickSkin=")
         .append(this.showCapeOnNickSkin)
         .append(", showNicknameNextToRealUser=")
         .append(this.showNicknameNextToRealUser)
         .append(", nicknameAlerts=")
         .append(this.nicknameAlerts)
         .append(", experiments=")
         .append(this.experiments)
         .append(')');
      return stringBuilder.toString();
   }

   @Override
   public int hashCode() {
      int hash = this.hypixelApiKey.hashCode();
      hash = hash * 31 + this.hypixelCustomProxy.hashCode();
      hash = hash * 31 + Boolean.hashCode(this.autotextEnabled);
      hash = hash * 31 + Boolean.hashCode(this.autotextHypixelOnly);
      hash = hash * 31 + this.autotext.hashCode();
      hash = hash * 31 + Boolean.hashCode(this.useSeraphPlayerCache);
      hash = hash * 31 + this.httpServer.hashCode();
      hash = hash * 31 + KotlinInterop.hashCodeUByte(this.overlayAlpha);
      hash = hash * 31 + Integer.hashCode(this.autoRefreshAttempts);
      hash = hash * 31 + this.overlayAnchor.hashCode();
      hash = hash * 31 + Integer.hashCode(this.overlayOffsetX);
      hash = hash * 31 + Integer.hashCode(this.overlayOffsetY);
      hash = hash * 31 + Float.hashCode(this.overlayScale);
      hash = hash * 31 + this.tabList.hashCode();
      hash = hash * 31 + this.bedwarsOverlay.hashCode();
      hash = hash * 31 + this.skywarsOverlay.hashCode();
      hash = hash * 31 + this.duelsOverlay.hashCode();
      hash = hash * 31 + Boolean.hashCode(this.highlightSnipers);
      hash = hash * 31 + Boolean.hashCode(this.highlightPlayers);
      hash = hash * 31 + Boolean.hashCode(this.highlightSelf);
      hash = hash * 31 + Integer.hashCode(this.sniperHighlightColor);
      hash = hash * 31 + this.customCubelifyApis.hashCode();
      hash = hash * 31 + Boolean.hashCode(this.legacyNetworkCompatibility);
      hash = hash * 31 + Boolean.hashCode(this.autoBlockCheck);
      hash = hash * 31 + Boolean.hashCode(this.legitScaffoldCheck);
      hash = hash * 31 + Boolean.hashCode(this.noBreakDelayCheck);
      hash = hash * 31 + Boolean.hashCode(this.anticheatIgnoreNpcs);
      hash = hash * 31 + Boolean.hashCode(this.anticheatFlagPlaySound);
      hash = hash * 31 + this.anticheatFlagSound.hashCode();
      hash = hash * 31 + this.anticheatFlagMessage.hashCode();
      hash = hash * 31 + Integer.hashCode(this.autoBlockThreshold);
      hash = hash * 31 + Integer.hashCode(this.legitScaffoldThreshold);
      hash = hash * 31 + Integer.hashCode(this.noBreakDelayThreshold);
      hash = hash * 31 + Integer.hashCode(this.noBreakDelayStreak);
      hash = hash * 31 + Integer.hashCode(this.noBreakDelayCooldown);
      hash = hash * 31 + Boolean.hashCode(this.useMiddleClickInBwGuis);
      hash = hash * 31 + Boolean.hashCode(this.replacePingData);
      hash = hash * 31 + Boolean.hashCode(this.autoWho);
      hash = hash * 31 + Boolean.hashCode(this.bedwarsHitboxes);
      hash = hash * 31 + Boolean.hashCode(this.missingTrapReminder);
      hash = hash * 31 + Boolean.hashCode(this.shoutTimer);
      hash = hash * 31 + Integer.hashCode(this.shoutTimerSeconds);
      hash = hash * 31 + this.chatPrefix.hashCode();
      hash = hash * 31 + Integer.hashCode(this.missingTrapReminderSeconds);
      hash = hash * 31 + Integer.hashCode(this.openConfigKeyCode);
      hash = hash * 31 + Integer.hashCode(this.recheckKeyCode);
      hash = hash * 31 + Integer.hashCode(this.clearPlayersKeyCode);
      hash = hash * 31 + Integer.hashCode(this.toggleOverlayKeyCode);
      hash = hash * 31 + Boolean.hashCode(this.randomizedAutoGG);
      hash = hash * 31 + Boolean.hashCode(this.autoSafeList);
      hash = hash * 31 + this.magicMilkTimerMode.hashCode();
      hash = hash * 31 + this.magicMilkTimerSound.hashCode();
      hash = hash * 31 + this.jumpBoostReminderMode.hashCode();
      hash = hash * 31 + this.jumpBoostReminderSound.hashCode();
      hash = hash * 31 + this.miningFatigueNotifierMode.hashCode();
      hash = hash * 31 + this.miningFatigueNotifierSound.hashCode();
      hash = hash * 31 + this.outOfArrowsReminderMode.hashCode();
      hash = hash * 31 + this.outOfArrowsReminderSound.hashCode();
      hash = hash * 31 + Boolean.hashCode(this.removeParticles);
      hash = hash * 31 + Boolean.hashCode(this.blockDropProtection);
      hash = hash * 31 + Boolean.hashCode(this.showDistanceShot);
      hash = hash * 31 + this.distanceShotColour.hashCode();
      hash = hash * 31 + Boolean.hashCode(this.betterTab);
      hash = hash * 31 + Boolean.hashCode(this.muteOwnSteps);
      hash = hash * 31 + Boolean.hashCode(this.tradeIndicator);
      hash = hash * 31 + Boolean.hashCode(this.patpatModToggle);
      hash = hash * 31 + Integer.hashCode(this.nickKeyCode);
      hash = hash * 31 + Integer.hashCode(this.patKeyCode);
      hash = hash * 31 + Boolean.hashCode(this.blacklistAlerts);
      hash = hash * 31 + Boolean.hashCode(this.alertsInPartyChat);
      hash = hash * 31 + Integer.hashCode(this.partyChatIntervalSeconds);
      hash = hash * 31 + this.partyChatCommand.hashCode();
      hash = hash * 31 + Integer.hashCode(this.partyChatQueueLimit);
      hash = hash * 31 + this.blacklistAlertMessage.hashCode();
      hash = hash * 31 + this.nicknameAlertMessage.hashCode();
      hash = hash * 31 + Boolean.hashCode(this.blacklistAlertsVerifiedOnly);
      hash = hash * 31 + Boolean.hashCode(this.blacklistAlertsPlaySound);
      hash = hash * 31 + Boolean.hashCode(this.blacklistAlertsTeammate);
      hash = hash * 31 + this.blacklistAlertsSound.hashCode();
      hash = hash * 31 + Boolean.hashCode(this.blacklistAlertsInLobbies);
      hash = hash * 31 + Boolean.hashCode(this.nicknameAlertsInLobbies);
      hash = hash * 31 + Boolean.hashCode(this.mdiIconRendering);
      hash = hash * 31 + Boolean.hashCode(this.duelsPerformance);
      hash = hash * 31 + this.primaryColor.hashCode();
      hash = hash * 31 + this.accentColor.hashCode();
      hash = hash * 31 + Boolean.hashCode(this.showTimers);
      hash = hash * 31 + Boolean.hashCode(this.compactTimers);
      hash = hash * 31 + Boolean.hashCode(this.overlayInLobbies);
      hash = hash * 31 + Boolean.hashCode(this.hideHitboxForSelf);
      hash = hash * 31 + Boolean.hashCode(this.muteLobbyPortalSounds);
      hash = hash * 31 + Boolean.hashCode(this.cleanChat);
      hash = hash * 31 + Boolean.hashCode(this.fixReplayAutoComplete);
      hash = hash * 31 + Boolean.hashCode(this.addAutoWhoInReplay);
      hash = hash * 31 + Boolean.hashCode(this.copyReplayLink);
      hash = hash * 31 + Boolean.hashCode(this.showCapeOnNickSkin);
      hash = hash * 31 + Boolean.hashCode(this.showNicknameNextToRealUser);
      hash = hash * 31 + Boolean.hashCode(this.nicknameAlerts);
      return hash * 31 + this.experiments.hashCode();
   }

   @Override
   public boolean equals(@Nullable Object other) {
      if (this == other) {
         return true;
      } else if (!(other instanceof SettingsView)) {
         return false;
      } else {
         SettingsView settingsView = (SettingsView)other;
         if (!Intrinsics.areEqual(this.hypixelApiKey, settingsView.hypixelApiKey)) {
            return false;
         } else if (!Intrinsics.areEqual(this.hypixelCustomProxy, settingsView.hypixelCustomProxy)) {
            return false;
         } else if (this.autotextEnabled != settingsView.autotextEnabled) {
            return false;
         } else if (this.autotextHypixelOnly != settingsView.autotextHypixelOnly) {
            return false;
         } else if (!Intrinsics.areEqual(this.autotext, settingsView.autotext)) {
            return false;
         } else if (this.useSeraphPlayerCache != settingsView.useSeraphPlayerCache) {
            return false;
         } else if (!Intrinsics.areEqual(this.httpServer, settingsView.httpServer)) {
            return false;
         } else if (this.overlayAlpha != settingsView.overlayAlpha) {
            return false;
         } else if (this.autoRefreshAttempts != settingsView.autoRefreshAttempts) {
            return false;
         } else if (this.overlayAnchor != settingsView.overlayAnchor) {
            return false;
         } else if (this.overlayOffsetX != settingsView.overlayOffsetX) {
            return false;
         } else if (this.overlayOffsetY != settingsView.overlayOffsetY) {
            return false;
         } else if (Float.compare(this.overlayScale, settingsView.overlayScale) != 0) {
            return false;
         } else if (!Intrinsics.areEqual(this.tabList, settingsView.tabList)) {
            return false;
         } else if (!Intrinsics.areEqual(this.bedwarsOverlay, settingsView.bedwarsOverlay)) {
            return false;
         } else if (!Intrinsics.areEqual(this.skywarsOverlay, settingsView.skywarsOverlay)) {
            return false;
         } else if (!Intrinsics.areEqual(this.duelsOverlay, settingsView.duelsOverlay)) {
            return false;
         } else if (this.highlightSnipers != settingsView.highlightSnipers) {
            return false;
         } else if (this.highlightPlayers != settingsView.highlightPlayers) {
            return false;
         } else if (this.highlightSelf != settingsView.highlightSelf) {
            return false;
         } else if (this.sniperHighlightColor != settingsView.sniperHighlightColor) {
            return false;
         } else if (!Intrinsics.areEqual(this.customCubelifyApis, settingsView.customCubelifyApis)) {
            return false;
         } else if (this.legacyNetworkCompatibility != settingsView.legacyNetworkCompatibility) {
            return false;
         } else if (this.autoBlockCheck != settingsView.autoBlockCheck) {
            return false;
         } else if (this.legitScaffoldCheck != settingsView.legitScaffoldCheck) {
            return false;
         } else if (this.noBreakDelayCheck != settingsView.noBreakDelayCheck) {
            return false;
         } else if (this.anticheatIgnoreNpcs != settingsView.anticheatIgnoreNpcs) {
            return false;
         } else if (this.anticheatFlagPlaySound != settingsView.anticheatFlagPlaySound) {
            return false;
         } else if (!Intrinsics.areEqual(this.anticheatFlagSound, settingsView.anticheatFlagSound)) {
            return false;
         } else if (!Intrinsics.areEqual(this.anticheatFlagMessage, settingsView.anticheatFlagMessage)) {
            return false;
         } else if (this.autoBlockThreshold != settingsView.autoBlockThreshold) {
            return false;
         } else if (this.legitScaffoldThreshold != settingsView.legitScaffoldThreshold) {
            return false;
         } else if (this.noBreakDelayThreshold != settingsView.noBreakDelayThreshold) {
            return false;
         } else if (this.noBreakDelayStreak != settingsView.noBreakDelayStreak) {
            return false;
         } else if (this.noBreakDelayCooldown != settingsView.noBreakDelayCooldown) {
            return false;
         } else if (this.useMiddleClickInBwGuis != settingsView.useMiddleClickInBwGuis) {
            return false;
         } else if (this.replacePingData != settingsView.replacePingData) {
            return false;
         } else if (this.autoWho != settingsView.autoWho) {
            return false;
         } else if (this.bedwarsHitboxes != settingsView.bedwarsHitboxes) {
            return false;
         } else if (this.missingTrapReminder != settingsView.missingTrapReminder) {
            return false;
         } else if (this.shoutTimer != settingsView.shoutTimer) {
            return false;
         } else if (this.shoutTimerSeconds != settingsView.shoutTimerSeconds) {
            return false;
         } else if (!Intrinsics.areEqual(this.chatPrefix, settingsView.chatPrefix)) {
            return false;
         } else if (this.missingTrapReminderSeconds != settingsView.missingTrapReminderSeconds) {
            return false;
         } else if (this.openConfigKeyCode != settingsView.openConfigKeyCode) {
            return false;
         } else if (this.recheckKeyCode != settingsView.recheckKeyCode) {
            return false;
         } else if (this.clearPlayersKeyCode != settingsView.clearPlayersKeyCode) {
            return false;
         } else if (this.toggleOverlayKeyCode != settingsView.toggleOverlayKeyCode) {
            return false;
         } else if (this.randomizedAutoGG != settingsView.randomizedAutoGG) {
            return false;
         } else if (this.autoSafeList != settingsView.autoSafeList) {
            return false;
         } else if (!Intrinsics.areEqual(this.magicMilkTimerMode, settingsView.magicMilkTimerMode)) {
            return false;
         } else if (!Intrinsics.areEqual(this.magicMilkTimerSound, settingsView.magicMilkTimerSound)) {
            return false;
         } else if (!Intrinsics.areEqual(this.jumpBoostReminderMode, settingsView.jumpBoostReminderMode)) {
            return false;
         } else if (!Intrinsics.areEqual(this.jumpBoostReminderSound, settingsView.jumpBoostReminderSound)) {
            return false;
         } else if (!Intrinsics.areEqual(this.miningFatigueNotifierMode, settingsView.miningFatigueNotifierMode)) {
            return false;
         } else if (!Intrinsics.areEqual(this.miningFatigueNotifierSound, settingsView.miningFatigueNotifierSound)) {
            return false;
         } else if (!Intrinsics.areEqual(this.outOfArrowsReminderMode, settingsView.outOfArrowsReminderMode)) {
            return false;
         } else if (!Intrinsics.areEqual(this.outOfArrowsReminderSound, settingsView.outOfArrowsReminderSound)) {
            return false;
         } else if (this.removeParticles != settingsView.removeParticles) {
            return false;
         } else if (this.blockDropProtection != settingsView.blockDropProtection) {
            return false;
         } else if (this.showDistanceShot != settingsView.showDistanceShot) {
            return false;
         } else if (!Intrinsics.areEqual(this.distanceShotColour, settingsView.distanceShotColour)) {
            return false;
         } else if (this.betterTab != settingsView.betterTab) {
            return false;
         } else if (this.muteOwnSteps != settingsView.muteOwnSteps) {
            return false;
         } else if (this.tradeIndicator != settingsView.tradeIndicator) {
            return false;
         } else if (this.patpatModToggle != settingsView.patpatModToggle) {
            return false;
         } else if (this.nickKeyCode != settingsView.nickKeyCode) {
            return false;
         } else if (this.patKeyCode != settingsView.patKeyCode) {
            return false;
         } else if (this.blacklistAlerts != settingsView.blacklistAlerts) {
            return false;
         } else if (this.alertsInPartyChat != settingsView.alertsInPartyChat) {
            return false;
         } else if (this.partyChatIntervalSeconds != settingsView.partyChatIntervalSeconds) {
            return false;
         } else if (!Intrinsics.areEqual(this.partyChatCommand, settingsView.partyChatCommand)) {
            return false;
         } else if (this.partyChatQueueLimit != settingsView.partyChatQueueLimit) {
            return false;
         } else if (!Intrinsics.areEqual(this.blacklistAlertMessage, settingsView.blacklistAlertMessage)) {
            return false;
         } else if (!Intrinsics.areEqual(this.nicknameAlertMessage, settingsView.nicknameAlertMessage)) {
            return false;
         } else if (this.blacklistAlertsVerifiedOnly != settingsView.blacklistAlertsVerifiedOnly) {
            return false;
         } else if (this.blacklistAlertsPlaySound != settingsView.blacklistAlertsPlaySound) {
            return false;
         } else if (this.blacklistAlertsTeammate != settingsView.blacklistAlertsTeammate) {
            return false;
         } else if (!Intrinsics.areEqual(this.blacklistAlertsSound, settingsView.blacklistAlertsSound)) {
            return false;
         } else if (this.blacklistAlertsInLobbies != settingsView.blacklistAlertsInLobbies) {
            return false;
         } else if (this.nicknameAlertsInLobbies != settingsView.nicknameAlertsInLobbies) {
            return false;
         } else if (this.mdiIconRendering != settingsView.mdiIconRendering) {
            return false;
         } else if (this.duelsPerformance != settingsView.duelsPerformance) {
            return false;
         } else if (this.primaryColor != settingsView.primaryColor) {
            return false;
         } else if (this.accentColor != settingsView.accentColor) {
            return false;
         } else if (this.showTimers != settingsView.showTimers) {
            return false;
         } else if (this.compactTimers != settingsView.compactTimers) {
            return false;
         } else if (this.overlayInLobbies != settingsView.overlayInLobbies) {
            return false;
         } else if (this.hideHitboxForSelf != settingsView.hideHitboxForSelf) {
            return false;
         } else if (this.muteLobbyPortalSounds != settingsView.muteLobbyPortalSounds) {
            return false;
         } else if (this.cleanChat != settingsView.cleanChat) {
            return false;
         } else if (this.fixReplayAutoComplete != settingsView.fixReplayAutoComplete) {
            return false;
         } else if (this.addAutoWhoInReplay != settingsView.addAutoWhoInReplay) {
            return false;
         } else if (this.copyReplayLink != settingsView.copyReplayLink) {
            return false;
         } else if (this.showCapeOnNickSkin != settingsView.showCapeOnNickSkin) {
            return false;
         } else if (this.showNicknameNextToRealUser != settingsView.showNicknameNextToRealUser) {
            return false;
         } else {
            return this.nicknameAlerts == settingsView.nicknameAlerts && Intrinsics.areEqual(this.experiments, settingsView.experiments);
         }
      }
   }

   public SettingsView(
      String hypixelApiKey,
      String hypixelCustomProxy,
      boolean autotextEnabled,
      boolean autotextHypixelOnly,
      List autotext,
      boolean useSeraphPlayerCache,
      HttpServerConfig httpServerConfig,
      byte overlayAlpha,
      int autoRefreshAttempts,
      TextAlignment textAlignment,
      int overlayOffsetX,
      int overlayOffsetY,
      float overlayScale,
      TabListConfig tabListConfig,
      OverlayModeSettings overlayModeSettings,
      OverlayModeSettings skywarsOverlay,
      OverlayModeSettings duelsOverlay,
      boolean highlightSnipers,
      boolean highlightPlayers,
      boolean highlightSelf,
      int sniperHighlightColor,
      List customCubelifyApis,
      boolean legacyNetworkCompatibility,
      boolean autoBlockCheck,
      boolean legitScaffoldCheck,
      boolean noBreakDelayCheck,
      boolean anticheatIgnoreNpcs,
      boolean anticheatFlagPlaySound,
      String anticheatFlagSound,
      String anticheatFlagMessage,
      int autoBlockThreshold,
      int legitScaffoldThreshold,
      int noBreakDelayThreshold,
      int noBreakDelayStreak,
      int noBreakDelayCooldown,
      boolean useMiddleClickInBwGuis,
      boolean replacePingData,
      boolean autoWho,
      boolean bedwarsHitboxes,
      boolean missingTrapReminder,
      boolean shoutTimer,
      int shoutTimerSeconds,
      String chatPrefix,
      int missingTrapReminderSeconds,
      int openConfigKeyCode,
      int recheckKeyCode,
      int clearPlayersKeyCode,
      int toggleOverlayKeyCode,
      boolean randomizedAutoGG,
      boolean autoSafeList,
      NotifierMode notifierMode,
      String magicMilkTimerSound,
      NotifierMode jumpBoostReminderMode,
      String jumpBoostReminderSound,
      NotifierMode miningFatigueNotifierMode,
      String miningFatigueNotifierSound,
      NotifierMode outOfArrowsReminderMode,
      String outOfArrowsReminderSound,
      boolean removeParticles,
      boolean blockDropProtection,
      boolean showDistanceShot,
      Set distanceShotColour,
      boolean betterTab,
      boolean muteOwnSteps,
      boolean tradeIndicator,
      boolean patpatModToggle,
      int nickKeyCode,
      int patKeyCode,
      boolean blacklistAlerts,
      boolean alertsInPartyChat,
      int partyChatIntervalSeconds,
      String partyChatCommand,
      int partyChatQueueLimit,
      String blacklistAlertMessage,
      String nicknameAlertMessage,
      boolean blacklistAlertsVerifiedOnly,
      boolean blacklistAlertsPlaySound,
      boolean blacklistAlertsTeammate,
      String blacklistAlertsSound,
      boolean blacklistAlertsInLobbies,
      boolean nicknameAlertsInLobbies,
      boolean mdiIconRendering,
      boolean duelsPerformance,
      EnumChatFormatting enumChatFormatting,
      EnumChatFormatting accentColor,
      boolean showTimers,
      boolean compactTimers,
      boolean overlayInLobbies,
      boolean hideHitboxForSelf,
      boolean muteLobbyPortalSounds,
      boolean cleanChat,
      boolean fixReplayAutoComplete,
      boolean addAutoWhoInReplay,
      boolean copyReplayLink,
      boolean showCapeOnNickSkin,
      boolean showNicknameNextToRealUser,
      boolean nicknameAlerts,
      WebsocketExperiments websocketExperiments,
      DefaultConstructorMarker defaultConstructorMarker
   ) {
      this(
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
         overlayOffsetX,
         overlayOffsetY,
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
         autoBlockCheck,
         legitScaffoldCheck,
         noBreakDelayCheck,
         anticheatIgnoreNpcs,
         anticheatFlagPlaySound,
         anticheatFlagSound,
         anticheatFlagMessage,
         autoBlockThreshold,
         legitScaffoldThreshold,
         noBreakDelayThreshold,
         noBreakDelayStreak,
         noBreakDelayCooldown,
         useMiddleClickInBwGuis,
         replacePingData,
         autoWho,
         bedwarsHitboxes,
         missingTrapReminder,
         shoutTimer,
         shoutTimerSeconds,
         chatPrefix,
         missingTrapReminderSeconds,
         openConfigKeyCode,
         recheckKeyCode,
         clearPlayersKeyCode,
         toggleOverlayKeyCode,
         randomizedAutoGG,
         autoSafeList,
         notifierMode,
         magicMilkTimerSound,
         jumpBoostReminderMode,
         jumpBoostReminderSound,
         miningFatigueNotifierMode,
         miningFatigueNotifierSound,
         outOfArrowsReminderMode,
         outOfArrowsReminderSound,
         removeParticles,
         blockDropProtection,
         showDistanceShot,
         distanceShotColour,
         betterTab,
         muteOwnSteps,
         tradeIndicator,
         patpatModToggle,
         nickKeyCode,
         patKeyCode,
         blacklistAlerts,
         alertsInPartyChat,
         partyChatIntervalSeconds,
         partyChatCommand,
         partyChatQueueLimit,
         blacklistAlertMessage,
         nicknameAlertMessage,
         blacklistAlertsVerifiedOnly,
         blacklistAlertsPlaySound,
         blacklistAlertsTeammate,
         blacklistAlertsSound,
         blacklistAlertsInLobbies,
         nicknameAlertsInLobbies,
         mdiIconRendering,
         duelsPerformance,
         enumChatFormatting,
         accentColor,
         showTimers,
         compactTimers,
         overlayInLobbies,
         hideHitboxForSelf,
         muteLobbyPortalSounds,
         cleanChat,
         fixReplayAutoComplete,
         addAutoWhoInReplay,
         copyReplayLink,
         showCapeOnNickSkin,
         showNicknameNextToRealUser,
         nicknameAlerts,
         websocketExperiments
      );
   }
}
