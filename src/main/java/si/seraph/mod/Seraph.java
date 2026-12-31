package si.seraph.mod;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import net.minecraft.client.entity.EntityPlayerSP;
import net.minecraft.network.NetworkManager;
import net.minecraft.network.play.server.S38PacketPlayerListItem.AddPlayerData;
import net.minecraft.network.play.server.S38PacketPlayerListItem;
import org.jetbrains.annotations.NotNull;

import si.seraph.mod.api.PlayerCache;
import si.seraph.mod.command.TabCompletion;
import si.seraph.mod.config.WebsocketConfig;
import si.seraph.mod.event.BedwarsScoreboardReadyEvent;
import si.seraph.mod.event.ClientTickEvent;
import si.seraph.mod.event.EventBus;
import si.seraph.mod.event.HypixelLocationUpdateEvent;
import si.seraph.mod.event.PacketReceiveEvent;
import si.seraph.mod.event.PlaySoundEvent;
import si.seraph.mod.event.PlayerListEntryEvent;
import si.seraph.mod.event.RenderEntityEvent;
import si.seraph.mod.event.ServerDisconnectEvent;
import si.seraph.mod.event.Subscribe;
import si.seraph.mod.event.WorldUnloadEvent;
import si.seraph.mod.event.invoke.LambdaInvokerFactory;
import si.seraph.mod.feature.AnticheatAlertFeature;
import si.seraph.mod.feature.AutoSafelistFeature;
import si.seraph.mod.feature.AutoTextFeature;
import si.seraph.mod.feature.BedwarsChatCleaner;
import si.seraph.mod.feature.BedwarsHitboxFeature;
import si.seraph.mod.feature.BedwarsShopHelper;
import si.seraph.mod.feature.DuelsPerformanceFeature;
import si.seraph.mod.feature.GameEndDetector;
import si.seraph.mod.feature.HypixelLocationTracker;
import si.seraph.mod.feature.InternalChatSender;
import si.seraph.mod.feature.MagicMilkWarningFeature;
import si.seraph.mod.feature.NickCapeFeature;
import si.seraph.mod.feature.OverlayToggleFeature;
import si.seraph.mod.feature.PartyMessageListener;
import si.seraph.mod.feature.PingReplacementFeature;
import si.seraph.mod.feature.ServerFeatureRules;
import si.seraph.mod.feature.ShoutCooldownFeature;
import si.seraph.mod.feature.TntTimerFeature;
import si.seraph.mod.feature.TrapReminderFeature;
import si.seraph.mod.feature.Walter7AddonsFeature;
import si.seraph.mod.feature.WaypointHudFeature;
import si.seraph.mod.feature.chat.BridgeOverlayFeature;
import si.seraph.mod.feature.chat.PartyOnlineTracker;
import si.seraph.mod.feature.chat.ReplayMessageFeature;
import si.seraph.mod.feature.chat.ReplayTabCompleteFeature;
import si.seraph.mod.feature.http.LocalHttpServer;
import si.seraph.mod.feature.render.PatAnimationRenderer;
import si.seraph.mod.feature.render.PatTargetTracker;
import si.seraph.mod.network.SeraphWebSocketClient;
import si.seraph.mod.overlay.OverlayManager;
import si.seraph.mod.platform.ClientPlatform;
import si.seraph.mod.plugin.PluginNametagRegistry;
import si.seraph.mod.resource.ClientLogos;
import si.seraph.mod.resource.MaterialIconFont;
import si.seraph.mod.settings.SettingsView;
import si.seraph.mod.ui.SeraphConfigScreen;
import si.seraph.mod.ui.UltralightManager;
import si.seraph.mod.util.BuildInfoLoader;
import si.seraph.mod.util.ChatUtil;
import si.seraph.mod.util.GameModeInfo;
import si.seraph.mod.util.KeyBindings;
import si.seraph.mod.util.LazyValue;
import si.seraph.mod.util.SoundPlayer;
import si.seraph.mod.util.TabCompletionHelper;

public final class Seraph {
   @NotNull
   public static final Seraph INSTANCE = new Seraph();
   @NotNull
   private static final EventBus eventBus = new EventBus(
      new LambdaInvokerFactory(), (error, ev) -> SeraphInitializer.getLogger().error("Exception in event handler for " + ev, error), false, 4, null
   );
   @NotNull
   private static final ExecutorService executorService = Executors.newWorkStealingPool(Math.max(64, Runtime.getRuntime().availableProcessors() * 2));
   public static ClientPlatform clientPlatform;
   public static SettingsView settingsView;
   public static WebsocketConfig websocketConfig;
   public static SeraphWebSocketClient seraphWebSocketClient;
   public static UltralightManager ultralightManager;
   public static KeyBindings keyBindings;
   public static GameModeInfo gameModeInfo;
   public static OverlayManager overlayManager;
   public static BedwarsHitboxFeature value;
   public static Walter7AddonsFeature walter7AddonsFeature;
   @NotNull
   private static final LazyValue lazyValue = new LazyValue();
   private static long clientTicks;
   private static boolean initialized;
   private static boolean configScreenRequested;
   private static String[] texts;

   private Seraph() {
   }

   @NotNull
   public final EventBus getEventBus() {
      return eventBus;
   }

   @NotNull
   public final ExecutorService getExecutorService() {
      return executorService;
   }

   @NotNull
   public final ClientPlatform getClientPlatform() {
      if (clientPlatform != null) {
         return clientPlatform;
      } else {
         Intrinsics.throwUninitializedPropertyAccessException("platform");
         return null;
      }
   }

   public final void setClientPlatform(@NotNull ClientPlatform value) {
      clientPlatform = value;
   }

   @NotNull
   public final SettingsView getSettingsView() {
      if (settingsView != null) {
         return settingsView;
      } else {
         Intrinsics.throwUninitializedPropertyAccessException("config");
         return null;
      }
   }

   public final void setSettingsView(@NotNull SettingsView value) {
      settingsView = value;
   }

   @NotNull
   public final WebsocketConfig getWebsocketConfig() {
      if (websocketConfig != null) {
         return websocketConfig;
      } else {
         Intrinsics.throwUninitializedPropertyAccessException("wsConfig");
         return null;
      }
   }

   public final void setWebsocketConfig(@NotNull WebsocketConfig value) {
      websocketConfig = value;
   }

   @NotNull
   public final SeraphWebSocketClient getSeraphWebSocketClient() {
      if (seraphWebSocketClient != null) {
         return seraphWebSocketClient;
      } else {
         Intrinsics.throwUninitializedPropertyAccessException("seraphModWebsocket");
         return null;
      }
   }

   public final void setSeraphWebSocketClient(@NotNull SeraphWebSocketClient value) {
      seraphWebSocketClient = value;
   }

   @NotNull
   public final UltralightManager getUltralightManager() {
      if (ultralightManager != null) {
         return ultralightManager;
      } else {
         Intrinsics.throwUninitializedPropertyAccessException("ultralightManager");
         return null;
      }
   }

   public final void setUltralightManager(@NotNull UltralightManager value) {
      ultralightManager = value;
   }

   @NotNull
   public final KeyBindings getKeyBindings() {
      if (keyBindings != null) {
         return keyBindings;
      } else {
         Intrinsics.throwUninitializedPropertyAccessException("keybindings");
         return null;
      }
   }

   public final void setKeyBindings(@NotNull KeyBindings value) {
      keyBindings = value;
   }

   @NotNull
   public final GameModeInfo getGameModeInfo() {
      if (gameModeInfo != null) {
         return gameModeInfo;
      } else {
         Intrinsics.throwUninitializedPropertyAccessException("hypixelManager");
         return null;
      }
   }

   public final void setGameModeInfo(@NotNull GameModeInfo value) {
      gameModeInfo = value;
   }

   @NotNull
   public final OverlayManager getOverlayManager() {
      if (overlayManager != null) {
         return overlayManager;
      } else {
         Intrinsics.throwUninitializedPropertyAccessException("overlay");
         return null;
      }
   }

   public final void setOverlayManager(@NotNull OverlayManager value) {
      overlayManager = value;
   }

   @NotNull
   public final BedwarsHitboxFeature getHitboxFeature() {
      if (value != null) {
         return value;
      } else {
         Intrinsics.throwUninitializedPropertyAccessException("hitboxes");
         return null;
      }
   }

   public final void setValue(@NotNull BedwarsHitboxFeature value) {
      Seraph.value = value;
   }

   @NotNull
   public final Walter7AddonsFeature getWalter7AddonsFeature() {
      if (walter7AddonsFeature != null) {
         return walter7AddonsFeature;
      } else {
         Intrinsics.throwUninitializedPropertyAccessException("walter7Addons");
         return null;
      }
   }

   public final void setWalter7AddonsFeature(@NotNull Walter7AddonsFeature value) {
      walter7AddonsFeature = value;
   }

   public final long getClientTicks() {
      return clientTicks;
   }

   public final boolean isInitialized() {
      return initialized;
   }

   public final boolean isConfigScreenRequested() {
      return configScreenRequested;
   }

   public final void setConfigScreenRequested(boolean requested) {
      configScreenRequested = requested;
   }

   public final void initialize(@NotNull ClientPlatform platform) {
      this.setClientPlatform(platform);
      TabCompletionHelper.INSTANCE.initFields();
      SeraphInitializer.getLogger().info("Initialised ReflectionUtil");
      MaterialIconFont.init();
      SeraphInitializer.getLogger().info("Initialised MaterialIcons");
      ClientLogos.load();
      SeraphInitializer.getLogger().info("Initialised TextureRegistry");
      TabCompletion.registerCommands(platform.getCommandHandler());
      SeraphInitializer.getLogger().info("Registered Seraph commands");
      Object[] listeners = new Object[36];
      GameModeInfo value = new GameModeInfo();
      byte slot = 0;
      INSTANCE.setGameModeInfo(value);
      listeners[slot] = value;
      OverlayManager overlayManagerx = new OverlayManager();
      slot = 1;
      INSTANCE.setOverlayManager(overlayManagerx);
      listeners[slot] = overlayManagerx;
      BedwarsHitboxFeature hitboxFeature = new BedwarsHitboxFeature();
      slot = 2;
      INSTANCE.setValue(hitboxFeature);
      listeners[slot] = hitboxFeature;
      Walter7AddonsFeature addonsFeature = new Walter7AddonsFeature();
      slot = 3;
      INSTANCE.setWalter7AddonsFeature(addonsFeature);
      listeners[slot] = addonsFeature;
      KeyBindings createdKeyBindings = new KeyBindings();
      slot = 4;
      INSTANCE.setKeyBindings(createdKeyBindings);
      listeners[slot] = createdKeyBindings;
      UltralightManager ultralightManagerx = new UltralightManager();
      slot = 5;
      Object unused = null;
      INSTANCE.setUltralightManager(ultralightManagerx);
      listeners[slot] = ultralightManagerx;
      listeners[6] = this;
      listeners[7] = new AnticheatAlertFeature();
      listeners[8] = new GameEndDetector();
      listeners[9] = new TrapReminderFeature();
      listeners[10] = new ShoutCooldownFeature();
      listeners[11] = new MagicMilkWarningFeature();
      listeners[12] = new AutoSafelistFeature();
      listeners[13] = new HypixelLocationTracker();
      listeners[14] = AutoTextFeature.INSTANCE;
      listeners[15] = new OverlayToggleFeature();
      listeners[16] = PluginNametagRegistry.INSTANCE;
      listeners[17] = PartyMessageListener.INSTANCE;
      listeners[18] = PingReplacementFeature.INSTANCE;
      listeners[19] = new DuelsPerformanceFeature();
      listeners[20] = ReplayTabCompleteFeature.INSTANCE;
      listeners[21] = PartyOnlineTracker.INSTANCE;
      listeners[22] = ReplayMessageFeature.INSTANCE;
      listeners[23] = BridgeOverlayFeature.INSTANCE;
      listeners[24] = BedwarsShopHelper.INSTANCE;
      listeners[25] = NickCapeFeature.INSTANCE;
      listeners[26] = PlayerCache.INSTANCE;
      listeners[27] = BedwarsChatCleaner.INSTANCE;
      listeners[28] = ServerFeatureRules.INSTANCE;
      listeners[29] = WaypointHudFeature.INSTANCE;
      listeners[30] = InternalChatSender.INSTANCE;
      listeners[31] = SoundPlayer.INSTANCE;
      listeners[32] = PatTargetTracker.INSTANCE;
      listeners[33] = PatAnimationRenderer.INSTANCE;
      listeners[34] = new TntTimerFeature();
      listeners[35] = LocalHttpServer.INSTANCE;
      Iterable iterable = CollectionsKt.listOf(listeners);
      EventBus bus = eventBus;

      for (Object listener : iterable) {
         bus.register(listener);
      }

      SeraphInitializer.getLogger().info("Registered event handlers");
      initialized = true;
      SeraphInitializer.getLogger().info("Initialised Seraph " + BuildInfoLoader.getBuildInfo().getVersion());
      LocalHttpServer.INSTANCE.applyConfig(this.getSettingsView());
   }

   @Subscribe
   public final void onClientTick(@NotNull ClientTickEvent event) {
      clientTicks++;
      if (configScreenRequested) {
         configScreenRequested = false;
         ChatUtil.getMinecraft().displayGuiScreen(new SeraphConfigScreen(this.getUltralightManager()));
      }
   }

   @Subscribe
   public final void onScoreboardReady(@NotNull BedwarsScoreboardReadyEvent event) {
      if (this.getSettingsView().isAutoWho()) {
         ChatUtil.getMinecraft().thePlayer.sendChatMessage("/who");
      }
   }

   @Subscribe
   public final void onRenderEntity(@NotNull RenderEntityEvent event) {
      if (Intrinsics.areEqual(event.getEntity(), ChatUtil.getMinecraft().thePlayer) && this.getSettingsView().isHideHitboxForSelf()) {
         event.setHideDebugBox(true);
      }
   }

   @Subscribe
   public final void onPlaySound(@NotNull PlaySoundEvent event) {
      if (this.getSettingsView().isMuteLobbyPortalSounds()
         && this.getGameModeInfo().getLobbyName() != null
         && Intrinsics.areEqual(event.getSound().getSoundLocation().getResourcePath(), "portal.portal")) {
         event.setCancelled(true);
      }
   }

   @Subscribe
   public final void onWorldUnload(@NotNull WorldUnloadEvent event) {
      if (event.getWorldClient() == null) {
         boolean disconnected;
         label25: {
            EntityPlayerSP entityPlayerSP = ChatUtil.getMinecraft().thePlayer;
            if (entityPlayerSP != null && entityPlayerSP.sendQueue != null) {
               NetworkManager networkManager = entityPlayerSP.sendQueue.getNetworkManager();
               if (networkManager != null) {
                  disconnected = !networkManager.isChannelOpen();
                  break label25;
               }
            }

            disconnected = false;
         }

         if (disconnected) {
            eventBus.post(new ServerDisconnectEvent());
         }
      }

      if (!this.getGameModeInfo().isOnHypixel()) {
         lazyValue.reset();
         this.getSeraphWebSocketClient().clearCaches();
      }
   }

   @Subscribe
   public final void onLocationUpdate(@NotNull HypixelLocationUpdateEvent event) {
      if (lazyValue.updateIfChanged(this.getGameModeInfo().getHypixelLocation())) {
         this.getSeraphWebSocketClient().clearCaches();
      }
   }

   @Subscribe
   public final void onPacketReceive(@NotNull PacketReceiveEvent event) {
      if (event.getPacket() instanceof S38PacketPlayerListItem) {
         if (!((S38PacketPlayerListItem)event.getPacket()).getEntries().isEmpty()) {
            for (AddPlayerData addPlayerData : ((S38PacketPlayerListItem)event.getPacket()).getEntries()) {
               if (addPlayerData.getProfile() != null && addPlayerData.getProfile().getId() != null) {
                  PlayerListEntryEvent playerListEntryEvent = new PlayerListEntryEvent(
                     addPlayerData.getProfile().getName(), ((S38PacketPlayerListItem)event.getPacket()).getAction(), addPlayerData.getProfile().getId()
                  );
                  eventBus.post(playerListEntryEvent);
               }
            }
         }
      }
   }

   static {
      short unusedConstant = 22011;
   }

   public static void setTexts(String[] texts) {
      Seraph.texts = texts;
   }

   public static String[] getTexts() {
      return texts;
   }
}
