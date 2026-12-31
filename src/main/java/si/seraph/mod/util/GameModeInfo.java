package si.seraph.mod.util;

import java.util.ArrayList;
import java.util.List;
import java.util.Map.Entry;
import java.util.Map;
import java.util.UUID;

import io.netty.buffer.ByteBuf;
import io.netty.buffer.Unpooled;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.optionals.OptionalsKt;
import net.hypixel.data.type.GameType;
import net.hypixel.data.type.ServerType;
import net.hypixel.modapi.HypixelModAPI;
import net.hypixel.modapi.packet.impl.clientbound.ClientboundPartyInfoPacket.PartyMember;
import net.hypixel.modapi.packet.impl.clientbound.ClientboundPartyInfoPacket.PartyRole;
import net.hypixel.modapi.packet.impl.clientbound.ClientboundPartyInfoPacket;
import net.hypixel.modapi.packet.impl.clientbound.event.ClientboundLocationPacket;
import net.hypixel.modapi.packet.impl.serverbound.ServerboundPartyInfoPacket;
import net.hypixel.modapi.serializer.PacketSerializer;
import net.minecraft.client.network.NetHandlerPlayClient;
import net.minecraft.network.PacketBuffer;
import net.minecraft.network.play.client.C17PacketCustomPayload;
import net.minecraft.network.play.server.S3FPacketCustomPayload;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import si.seraph.mod.Seraph;
import si.seraph.mod.SeraphInitializer;
import si.seraph.mod.event.BedwarsScoreboardReadyEvent;
import si.seraph.mod.event.ClientTickEvent;
import si.seraph.mod.event.HypixelLocationUpdateEvent;
import si.seraph.mod.event.PacketReceiveEvent;
import si.seraph.mod.event.PartyInfoUpdateEvent;
import si.seraph.mod.event.ServerDisconnectEvent;
import si.seraph.mod.event.Subscribe;

public final class GameModeInfo {
   @Nullable
   private NetHandlerPlayClient netHandlerPlayClient = ChatUtil.getMinecraft().getNetHandler();
   @Nullable
   private ServerType serverType;
   @Nullable
   private String lobbyName;
   @Nullable
   private String mode;
   @Nullable
   private String lastMode;
   @Nullable
   private GameType gameType;
   private boolean bedwarsGameStarted;
   @NotNull
   private PartyInfo partyInfo = new PartyInfo(false, null, CollectionsKt.emptyList());

   public GameModeInfo() {
      HypixelModAPI.getInstance().setPacketSender(hypixelPacket -> {
         if (this.netHandlerPlayClient == null) {
            return false;
         } else {
            NetHandlerPlayClient netHandlerPlayClientx = this.netHandlerPlayClient;
            if (!netHandlerPlayClientx.getNetworkManager().isChannelOpen()) {
               this.netHandlerPlayClient = null;
               return false;
            } else {
               PacketBuffer packetBuffer = new PacketBuffer(Unpooled.buffer());
               PacketSerializer packetSerializer = new PacketSerializer(packetBuffer);
               hypixelPacket.write(packetSerializer);
               netHandlerPlayClientx.addToSendQueue(new C17PacketCustomPayload(hypixelPacket.getIdentifier(), packetBuffer));
               return true;
            }
         }
      });
      HypixelModAPI.getInstance().subscribeToEventPacket(ClientboundLocationPacket.class);
      HypixelModAPI.getInstance().createHandler(ClientboundLocationPacket.class, clientboundLocationPacket -> {
         this.bedwarsGameStarted = false;
         this.serverType = OptionalsKt.getOrNull(clientboundLocationPacket.getServerType());
         this.lobbyName = OptionalsKt.getOrNull(clientboundLocationPacket.getLobbyName());
         this.mode = OptionalsKt.getOrNull(clientboundLocationPacket.getMode());
         if (this.mode != null && this.serverType != GameType.REPLAY) {
            this.lastMode = this.mode;
            ServerType serverType = this.serverType;
            this.gameType = serverType instanceof GameType ? (GameType)serverType : null;
         }

         Seraph.INSTANCE.getEventBus().post(new HypixelLocationUpdateEvent());
         this.requestPartyInfo();
      });
      HypixelModAPI.getInstance().createHandler(ClientboundPartyInfoPacket.class, clientboundPartyInfoPacket -> {
         UUID uUID = OptionalsKt.getOrNull(clientboundPartyInfoPacket.getLeader());
         Map memberMap = clientboundPartyInfoPacket.getMemberMap();
         boolean inParty = clientboundPartyInfoPacket.isInParty();
         ArrayList memberInfos = new ArrayList(memberMap.size());

         for (Entry memberEntry : (Iterable<Entry>)memberMap.entrySet()) {
            UUID uuid;
            String roleName;
            label16: {
               uuid = (UUID)memberEntry.getKey();
               PartyMember partyMember = (PartyMember)memberEntry.getValue();
               PartyRole partyRole = partyMember.getRole();
               if (partyRole != null) {
                  roleName = partyRole.name();
                  if (roleName != null) {
                     break label16;
                  }
               }

               roleName = "MEMBER";
            }

            String role = roleName;
            memberInfos.add(new PartyMemberInfo(uuid, role));
         }

         List members = memberInfos;
         this.partyInfo = new PartyInfo(inParty, uUID, members);
         Seraph.INSTANCE.getEventBus().post(new PartyInfoUpdateEvent());
      });
   }

   @Nullable
   public final ServerType getServerType() {
      return this.serverType;
   }

   @Nullable
   public final String getLobbyName() {
      return this.lobbyName;
   }

   @Nullable
   public final String getMode() {
      return this.mode;
   }

   @Nullable
   public final String getLastMode() {
      return this.lastMode;
   }

   @Nullable
   public final GameType getGameType() {
      return this.gameType;
   }

   public final boolean isBedwarsGameStarted() {
      return this.bedwarsGameStarted;
   }

   public final boolean isOnHypixel() {
      return this.serverType != null;
   }

   @NotNull
   public final HypixelLocation getHypixelLocation() {
      return new HypixelLocation(this.serverType, this.lobbyName, this.mode);
   }

   public final boolean isInReplay() {
      return this.serverType == GameType.REPLAY;
   }

   @NotNull
   public final PartyInfo getPartyInfo() {
      return this.partyInfo;
   }

   public final boolean requestPartyInfo() {
      Object result;
      try {
         result = KotlinInterop.constructResult(HypixelModAPI.getInstance().sendPacket(new ServerboundPartyInfoPacket()));
      } catch (Throwable throwable) {
         result = KotlinInterop.constructResult(ResultKt.createFailure(throwable));
      }

      Boolean fallback = false;
      return (Boolean)(KotlinInterop.isFailureResult(result) ? fallback : result);
   }

   public final boolean isInGame() {
      return this.serverType instanceof GameType && this.serverType != GameType.REPLAY && this.lobbyName == null;
   }

   public final boolean isOnPvpServer() {
      GameType[] gameTypes = new GameType[]{GameType.BEDWARS, GameType.SKYWARS, GameType.REPLAY, GameType.DUELS};
      List pvpGameTypes = CollectionsKt.listOf(gameTypes);
      return this.serverType instanceof GameType && CollectionsKt.contains(pvpGameTypes, this.serverType);
   }

   public final boolean isInGameOrReplay() {
      return this.isInGame() || this.isPlaying(GameType.REPLAY);
   }

   public final boolean isPlaying(@NotNull GameType game) {
      return this.serverType == game && this.lobbyName == null;
   }

   public final boolean isInLobby(@Nullable GameType gameType) {
      return this.lobbyName != null && (gameType == null || this.serverType == gameType);
   }

   public static boolean isInLobby$default(GameModeInfo gameModeInfo, GameType gameType, int mask, Object unused) {
      if ((mask & 1) != 0) {
         gameType = null;
      }

      return gameModeInfo.isInLobby(gameType);
   }

   @Subscribe
   public final void onServerDisconnect(@NotNull ServerDisconnectEvent event) {
      this.serverType = null;
      this.lobbyName = null;
      this.mode = null;
      this.bedwarsGameStarted = false;
   }

   @Subscribe(
      priority = 1000
   )
   public final void onClientTick(@NotNull ClientTickEvent event) {
      if (Intrinsics.areEqual(ChatUtil.getSidebarObjectiveName(), "BForeboard")
         && this.isPlaying(GameType.BEDWARS)
         && this.mode != null
         && (
            KotlinDefaults.startsWith(this.mode, "BEDWARS_EIGHT_", false, 2, null)
               || KotlinDefaults.startsWith(this.mode, "BEDWARS_FOUR_", false, 2, null)
               || Intrinsics.areEqual(this.mode, "BEDWARS_TWO_ONE_DUELS")
               || Intrinsics.areEqual(this.mode, "BEDWARS_TWO_ONE_DUELS_RUSH")
         )
         && !this.bedwarsGameStarted) {
         this.bedwarsGameStarted = true;
         Seraph.INSTANCE.getEventBus().post(new BedwarsScoreboardReadyEvent());
      }
   }

   @Subscribe
   public final void onPacketReceive(@NotNull PacketReceiveEvent event) {
      if (event.getPacket() instanceof S3FPacketCustomPayload) {
         ByteBuf byteBuf = ((S3FPacketCustomPayload)event.getPacket()).getBufferData().duplicate();
         byteBuf.resetReaderIndex();
         this.netHandlerPlayClient = event.getNetHandler();

         try {
            HypixelModAPI.getInstance().handle(((S3FPacketCustomPayload)event.getPacket()).getChannelName(), new PacketSerializer(byteBuf));
         } catch (Exception exception) {
            SeraphInitializer.getLogger().error(exception);
         }
      }
   }
}
