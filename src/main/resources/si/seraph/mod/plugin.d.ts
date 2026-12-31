/**
 * Seraph Plugin Definitions - DO NOT EDIT
 * @release {version}
 * @author Seraph
 * @url https://seraph.si
 * @discord https://discord.gg/seraph
 **/


interface ChatData {
    readonly message: string;
    readonly formatted: string;
    readonly isSystem: boolean;
}

/**
 * The text a server put above the hotbar, handed to the "actionBar" event.
 * Hypixel writes timers, counters and pickup messages there, so this fires
 * many times a second in a game: keep the listener cheap. Returning `false`
 * hides the line from the client.
 */
interface ActionBarData {
    readonly message: string;
    readonly formatted: string;
}

/**
 * Data a server pushed to Lunar or Badlion for one of that client's own mods,
 * handed to the "serverMod" event. `mod` is the wire name the client uses
 * ("waypoints", "tntTime", "teamMarker" on Badlion; "waypoint", "server_rule",
 * "mod_setting" on Lunar) and `payload` is the JSON it carried, as text.
 *
 * Only the channel belonging to the running client is read, so a plugin on
 * Forge never sees this event. Nothing is sent back: this is what the server
 * said, not a way to say it.
 *
 * @example
 * events.on("serverMod", (data) => {
 *     if (data.mod !== "waypoints") return;
 *     const payload = JSON.parse(data.payload);
 *     console.log(data.client + " sent " + payload.waypoints.length + " waypoints");
 * });
 */
interface ServerModData {
    readonly client: string;
    readonly mod: string;
    readonly payload: string;
}

interface MovementData {
    readonly x: number;
    readonly y: number;
    readonly z: number;
    readonly yaw: number;
    readonly pitch: number;
}

interface BlockUpdateData {
    readonly x: number;
    readonly y: number;
    readonly z: number;
    readonly blockRegistryName: string;
}

interface PlayerConnectionData {
    readonly uuid: string;
    readonly name: string | null;
}

interface InteractionData {
    readonly entityId: number;
    readonly action: "SLEEP" | string;
}

interface EntityVelocityData {
    readonly entityId: number;
    readonly motionX: number;
    readonly motionY: number;
    readonly motionZ: number;
}

interface SoundData {
    readonly name: string;
    readonly x: number;
    readonly y: number;
    readonly z: number;
    readonly volume: number;
    readonly pitch: number;
}

interface ParticleData {
    readonly name: string;
    readonly x: number;
    readonly y: number;
    readonly z: number;
    readonly count: number;
}

interface WindowData {
    readonly windowId: number;
    readonly title: string;
    readonly slots: number;
}

interface ScoreboardObjectiveData {
    readonly name: string;
    readonly value: string;
    readonly type: string;
    readonly mode: number;
}

interface JavaClass {
    getName(): string;
    getSimpleName(): string;
}

interface JavaEnum<T extends string = string> {
    name(): T;
    ordinal(): number;
    toString(): string;
}

interface JavaCollection<T> {
    size(): number;
    isEmpty(): boolean;
    contains(value: T): boolean;
    toArray(): T[];
}

interface JavaList<T> extends JavaCollection<T> {
    get(index: number): T;
    indexOf(value: T): number;
}

interface JavaMap<K, V> {
    size(): number;
    isEmpty(): boolean;
    get(key: K): V | null;
    containsKey(key: K): boolean;
    keySet(): JavaCollection<K>;
    values(): JavaCollection<V>;
}

interface JavaUUID {
    toString(): string;
}

interface GameProfile {
    getId(): JavaUUID;
    getName(): string;
    isComplete(): boolean;
}

interface IChatComponent {
    getUnformattedText(): string;
    getUnformattedTextForChat(): string;
    getFormattedText(): string;
    getSiblings(): JavaList<IChatComponent>;
    appendText(text: string): IChatComponent;
    createCopy(): IChatComponent;
}

interface BlockPos {
    getX(): number;
    getY(): number;
    getZ(): number;
    toLong(): number;
}

interface NBTTagCompound {
    hasKey(key: string): boolean;
    getString(key: string): string;
    getInteger(key: string): number;
    getDouble(key: string): number;
    getBoolean(key: string): boolean;
    getKeySet(): JavaCollection<string>;
}

interface ItemStack {
    stackSize: number;
    getDisplayName(): string;
    getUnlocalizedName(): string;
    getItemDamage(): number;
    getMaxStackSize(): number;
    hasTagCompound(): boolean;
    getTagCompound(): NBTTagCompound;
}

interface PacketBuffer {
    readableBytes(): number;
    readByte(): number;
    readInt(): number;
    readStringFromBuffer(maxLength: number): string;
    array(): number[];
}

/**
 * A packet the server sent this client, handed to the "packet" event exactly as
 * Minecraft built it. Its accessors are Java methods rather than plain fields,
 * so read a value with getX() rather than .x, and remember that the listener
 * runs on the network thread for every packet the client receives.
 */
interface ServerPacket {
    getClass(): JavaClass;
}

/**
 * What the "packet" event actually hands a listener: a packet of an unknown
 * type, which allows any member so that an unnarrowed script still compiles.
 * Narrow it with {@link EventsModule.isPacket} to get the real signatures.
 */
interface UnknownPacket extends ServerPacket {
    [member: string]: any;
}

interface S00PacketKeepAlive extends ServerPacket {
    func_149134_c(): number;
}

interface S01PacketJoinGame extends ServerPacket {
    getEntityId(): number;
    isHardcoreMode(): boolean;
    getGameType(): JavaEnum<"NOT_SET" | "SURVIVAL" | "CREATIVE" | "ADVENTURE" | "SPECTATOR">;
    getDimension(): number;
    getDifficulty(): JavaEnum<"PEACEFUL" | "EASY" | "NORMAL" | "HARD">;
    getMaxPlayers(): number;
    getWorldType(): any;
    isReducedDebugInfo(): boolean;
}

interface S02PacketChat extends ServerPacket {
    getChatComponent(): IChatComponent;
    isChat(): boolean;
    getType(): number;
}

interface S03PacketTimeUpdate extends ServerPacket {
    getTotalWorldTime(): number;
    getWorldTime(): number;
}

interface S04PacketEntityEquipment extends ServerPacket {
    getItemStack(): ItemStack;
    getEntityID(): number;
    getEquipmentSlot(): number;
}

interface S05PacketSpawnPosition extends ServerPacket {
    getSpawnPos(): BlockPos;
}

interface S06PacketUpdateHealth extends ServerPacket {
    getHealth(): number;
    getFoodLevel(): number;
    getSaturationLevel(): number;
}

interface S07PacketRespawn extends ServerPacket {
    getDimensionID(): number;
    getDifficulty(): JavaEnum<"PEACEFUL" | "EASY" | "NORMAL" | "HARD">;
    getGameType(): JavaEnum<"NOT_SET" | "SURVIVAL" | "CREATIVE" | "ADVENTURE" | "SPECTATOR">;
    getWorldType(): any;
}

interface S08PacketPlayerPosLook extends ServerPacket {
    getX(): number;
    getY(): number;
    getZ(): number;
    getYaw(): number;
    getPitch(): number;
    func_179834_f(): JavaCollection<JavaEnum<"X" | "Y" | "Z" | "Y_ROT" | "X_ROT">>;
}

interface S09PacketHeldItemChange extends ServerPacket {
    getHeldItemHotbarIndex(): number;
}

interface S0APacketUseBed extends ServerPacket {
    getPlayer(world: any): any;
    getBedPosition(): BlockPos;
}

interface S0BPacketAnimation extends ServerPacket {
    getEntityID(): number;
    getAnimationType(): number;
}

interface S0CPacketSpawnPlayer extends ServerPacket {
    func_148944_c(): JavaList<any>;
    getEntityID(): number;
    getPlayer(): JavaUUID;
    getX(): number;
    getY(): number;
    getZ(): number;
    getYaw(): number;
    getPitch(): number;
    getCurrentItemID(): number;
}

interface S0DPacketCollectItem extends ServerPacket {
    getCollectedItemEntityID(): number;
    getEntityID(): number;
}

interface S0EPacketSpawnObject extends ServerPacket {
    getEntityID(): number;
    getX(): number;
    getY(): number;
    getZ(): number;
    getSpeedX(): number;
    getSpeedY(): number;
    getSpeedZ(): number;
    getPitch(): number;
    getYaw(): number;
    getType(): number;
    func_149009_m(): number;
    setX(index: number): void;
    setY(index: number): void;
    setZ(index: number): void;
    setSpeedX(index: number): void;
    setSpeedY(index: number): void;
    setSpeedZ(index: number): void;
    func_149002_g(index: number): void;
}

interface S0FPacketSpawnMob extends ServerPacket {
    func_149027_c(): JavaList<any>;
    getEntityID(): number;
    getEntityType(): number;
    getX(): number;
    getY(): number;
    getZ(): number;
    getVelocityX(): number;
    getVelocityY(): number;
    getVelocityZ(): number;
    getYaw(): number;
    getPitch(): number;
    getHeadPitch(): number;
}

interface S10PacketSpawnPainting extends ServerPacket {
    getEntityID(): number;
    getPosition(): BlockPos;
    getFacing(): JavaEnum<"DOWN" | "UP" | "NORTH" | "SOUTH" | "WEST" | "EAST">;
    getTitle(): string;
}

interface S11PacketSpawnExperienceOrb extends ServerPacket {
    getEntityID(): number;
    getX(): number;
    getY(): number;
    getZ(): number;
    getXPValue(): number;
}

interface S12PacketEntityVelocity extends ServerPacket {
    getEntityID(): number;
    getMotionX(): number;
    getMotionY(): number;
    getMotionZ(): number;
}

interface S13PacketDestroyEntities extends ServerPacket {
    getEntityIDs(): number[];
}

interface S14PacketEntity extends ServerPacket {
    getEntity(world: any): any;
    func_149062_c(): number;
    func_149061_d(): number;
    func_149064_e(): number;
    func_149066_f(): number;
    func_149063_g(): number;
    func_149060_h(): boolean;
    getOnGround(): boolean;
}

interface S15PacketEntityRelMove extends S14PacketEntity {}

interface S16PacketEntityLook extends S14PacketEntity {}

interface S17PacketEntityLookMove extends S14PacketEntity {}

interface S18PacketEntityTeleport extends ServerPacket {
    getEntityId(): number;
    getX(): number;
    getY(): number;
    getZ(): number;
    getYaw(): number;
    getPitch(): number;
    getOnGround(): boolean;
}

interface S19PacketEntityHeadLook extends ServerPacket {
    getEntity(world: any): any;
    getYaw(): number;
}

interface S19PacketEntityStatus extends ServerPacket {
    getEntity(world: any): any;
    getOpCode(): number;
}

interface S1BPacketEntityAttach extends ServerPacket {
    getLeash(): number;
    getEntityId(): number;
    getVehicleEntityId(): number;
}

interface S1CPacketEntityMetadata extends ServerPacket {
    func_149376_c(): JavaList<any>;
    getEntityId(): number;
}

interface S1DPacketEntityEffect extends ServerPacket {
    func_149429_c(): boolean;
    getEntityId(): number;
    getEffectId(): number;
    getAmplifier(): number;
    getDuration(): number;
    func_179707_f(): boolean;
}

interface S1EPacketRemoveEntityEffect extends ServerPacket {
    getEntityId(): number;
    getEffectId(): number;
}

interface S1FPacketSetExperience extends ServerPacket {
    func_149397_c(): number;
    getTotalExperience(): number;
    getLevel(): number;
}

interface S20PacketEntityProperties extends ServerPacket {
    getEntityId(): number;
    func_149441_d(): JavaList<AttributeSnapshot>;
}

interface S21PacketChunkData extends ServerPacket {
    getExtractedDataBytes(): number[];
    getChunkX(): number;
    getChunkZ(): number;
    getExtractedSize(): number;
    func_149274_i(): boolean;
}

interface S22PacketMultiBlockChange extends ServerPacket {
    getChangedBlocks(): BlockUpdateData[];
}

interface S23PacketBlockChange extends ServerPacket {
    getBlockState(): any;
    getBlockPosition(): BlockPos;
}

interface S24PacketBlockAction extends ServerPacket {
    getBlockPosition(): BlockPos;
    getData1(): number;
    getData2(): number;
    getBlockType(): any;
}

interface S25PacketBlockBreakAnim extends ServerPacket {
    getBreakerId(): number;
    getPosition(): BlockPos;
    getProgress(): number;
}

interface S26PacketMapChunkBulk extends ServerPacket {
    getChunkX(index: number): number;
    getChunkZ(index: number): number;
    getChunkCount(): number;
    getChunkBytes(index: number): number[];
    getChunkSize(index: number): number;
}

interface S27PacketExplosion extends ServerPacket {
    func_149149_c(): number;
    func_149144_d(): number;
    func_149147_e(): number;
    getX(): number;
    getY(): number;
    getZ(): number;
    getStrength(): number;
    getAffectedBlockPositions(): JavaList<BlockPos>;
}

interface S28PacketEffect extends ServerPacket {
    isSoundServerwide(): boolean;
    getSoundType(): number;
    getSoundData(): number;
    getSoundPos(): BlockPos;
}

interface S29PacketSoundEffect extends ServerPacket {
    getSoundName(): string;
    getX(): number;
    getY(): number;
    getZ(): number;
    getVolume(): number;
    getPitch(): number;
}

interface S2APacketParticles extends ServerPacket {
    getParticleType(): JavaEnum;
    isLongDistance(): boolean;
    getXCoordinate(): number;
    getYCoordinate(): number;
    getZCoordinate(): number;
    getXOffset(): number;
    getYOffset(): number;
    getZOffset(): number;
    getParticleSpeed(): number;
    getParticleCount(): number;
    getParticleArgs(): number[];
}

interface S2BPacketChangeGameState extends ServerPacket {
    getGameState(): number;
    func_149137_d(): number;
}

interface S2CPacketSpawnGlobalEntity extends ServerPacket {
    func_149052_c(): number;
    func_149051_d(): number;
    func_149050_e(): number;
    func_149049_f(): number;
    func_149053_g(): number;
}

interface S2DPacketOpenWindow extends ServerPacket {
    getWindowId(): number;
    getGuiId(): string;
    getWindowTitle(): IChatComponent;
    getSlotCount(): number;
    getEntityId(): number;
    hasSlots(): boolean;
}

interface S2EPacketCloseWindow extends ServerPacket {}

interface S2FPacketSetSlot extends ServerPacket {
    func_149175_c(): number;
    func_149173_d(): number;
    func_149174_e(): ItemStack;
}

interface S30PacketWindowItems extends ServerPacket {
    func_148911_c(): number;
    getItemStacks(): ItemStack[];
}

interface S31PacketWindowProperty extends ServerPacket {
    getWindowId(): number;
    getVarIndex(): number;
    getVarValue(): number;
}

interface S32PacketConfirmTransaction extends ServerPacket {
    getWindowId(): number;
    getActionNumber(): number;
    func_148888_e(): boolean;
}

interface S33PacketUpdateSign extends ServerPacket {
    getPos(): BlockPos;
    getLines(): IChatComponent[];
}

interface S34PacketMaps extends ServerPacket {
    getMapId(): number;
    setMapdataTo(mapData: any): void;
}

interface S35PacketUpdateTileEntity extends ServerPacket {
    getPos(): BlockPos;
    getTileEntityType(): number;
    getNbtCompound(): NBTTagCompound;
}

interface S36PacketSignEditorOpen extends ServerPacket {
    getSignPosition(): BlockPos;
}

interface S37PacketStatistics extends ServerPacket {
    func_148974_c(): JavaMap<any, number>;
}

interface S38PacketPlayerListItem extends ServerPacket {
    getEntries(): JavaList<AddPlayerData>;
    getAction(): JavaEnum<"ADD_PLAYER" | "UPDATE_GAME_MODE" | "UPDATE_LATENCY" | "UPDATE_DISPLAY_NAME" | "REMOVE_PLAYER">;
}

interface S39PacketPlayerAbilities extends ServerPacket {
    isInvulnerable(): boolean;
    setInvulnerable(flag: boolean): void;
    isFlying(): boolean;
    setFlying(flag: boolean): void;
    isAllowFlying(): boolean;
    setAllowFlying(flag: boolean): void;
    isCreativeMode(): boolean;
    setCreativeMode(flag: boolean): void;
    getFlySpeed(): number;
    setFlySpeed(value: number): void;
    getWalkSpeed(): number;
    setWalkSpeed(value: number): void;
}

interface S3APacketTabComplete extends ServerPacket {
    func_149630_c(): string[];
}

interface S3BPacketScoreboardObjective extends ServerPacket {
    func_149339_c(): string;
    func_149337_d(): string;
    func_149338_e(): number;
    func_179817_d(): JavaEnum<"INTEGER" | "HEARTS">;
}

interface S3CPacketUpdateScore extends ServerPacket {
    getPlayerName(): string;
    getObjectiveName(): string;
    getScoreValue(): number;
    getScoreAction(): JavaEnum<"CHANGE" | "REMOVE">;
}

interface S3DPacketDisplayScoreboard extends ServerPacket {
    func_149371_c(): number;
    func_149370_d(): string;
}

interface S3EPacketTeams extends ServerPacket {
    getName(): string;
    getDisplayName(): string;
    getPrefix(): string;
    getSuffix(): string;
    getPlayers(): JavaCollection<string>;
    getAction(): number;
    getFriendlyFlags(): number;
    getColor(): number;
    getNameTagVisibility(): string;
}

interface S3FPacketCustomPayload extends ServerPacket {
    getChannelName(): string;
    getBufferData(): PacketBuffer;
}

interface S40PacketDisconnect extends ServerPacket {
    getReason(): IChatComponent;
}

interface S41PacketServerDifficulty extends ServerPacket {
    isDifficultyLocked(): boolean;
    getDifficulty(): JavaEnum<"PEACEFUL" | "EASY" | "NORMAL" | "HARD">;
}

interface S42PacketCombatEvent extends ServerPacket {
    eventType: JavaEnum<"ENTER_COMBAT" | "END_COMBAT" | "ENTITY_DIED">;
    field_179774_b: number;
    field_179775_c: number;
    field_179772_d: number;
    deathMessage: string;
}

interface S43PacketCamera extends ServerPacket {
    entityId: number;
    getEntity(world: any): any;
}

interface S44PacketWorldBorder extends ServerPacket {
    func_179788_a(border: any): void;
}

interface S45PacketTitle extends ServerPacket {
    getType(): JavaEnum<"TITLE" | "SUBTITLE" | "TIMES" | "CLEAR" | "RESET">;
    getMessage(): IChatComponent;
    getFadeInTime(): number;
    getDisplayTime(): number;
    getFadeOutTime(): number;
}

interface S46PacketSetCompressionLevel extends ServerPacket {
    getThreshold(): number;
}

interface S47PacketPlayerListHeaderFooter extends ServerPacket {
    getHeader(): IChatComponent;
    getFooter(): IChatComponent;
}

interface S48PacketResourcePackSend extends ServerPacket {
    getURL(): string;
    getHash(): string;
}

interface S49PacketUpdateEntityNBT extends ServerPacket {
    getTagCompound(): NBTTagCompound;
    getEntity(world: any): any;
}

interface AddPlayerData {
    getProfile(): GameProfile;
    getPing(): number;
    getGameMode(): JavaEnum<"NOT_SET" | "SURVIVAL" | "CREATIVE" | "ADVENTURE" | "SPECTATOR">;
    getDisplayName(): IChatComponent;
}

interface BlockUpdateData {
    getPos(): BlockPos;
    func_180089_b(): number;
    getBlockState(): any;
}

interface AttributeSnapshot {
    func_151409_a(): string;
    func_151410_b(): number;
    func_151408_c(): JavaCollection<any>;
}

interface ExtractedChunkData {
    data: number[];
    dataSize: number;
}

interface ServerPacketMap {
    S00PacketKeepAlive: S00PacketKeepAlive;
    S01PacketJoinGame: S01PacketJoinGame;
    S02PacketChat: S02PacketChat;
    S03PacketTimeUpdate: S03PacketTimeUpdate;
    S04PacketEntityEquipment: S04PacketEntityEquipment;
    S05PacketSpawnPosition: S05PacketSpawnPosition;
    S06PacketUpdateHealth: S06PacketUpdateHealth;
    S07PacketRespawn: S07PacketRespawn;
    S08PacketPlayerPosLook: S08PacketPlayerPosLook;
    S09PacketHeldItemChange: S09PacketHeldItemChange;
    S0APacketUseBed: S0APacketUseBed;
    S0BPacketAnimation: S0BPacketAnimation;
    S0CPacketSpawnPlayer: S0CPacketSpawnPlayer;
    S0DPacketCollectItem: S0DPacketCollectItem;
    S0EPacketSpawnObject: S0EPacketSpawnObject;
    S0FPacketSpawnMob: S0FPacketSpawnMob;
    S10PacketSpawnPainting: S10PacketSpawnPainting;
    S11PacketSpawnExperienceOrb: S11PacketSpawnExperienceOrb;
    S12PacketEntityVelocity: S12PacketEntityVelocity;
    S13PacketDestroyEntities: S13PacketDestroyEntities;
    S14PacketEntity: S14PacketEntity;
    S15PacketEntityRelMove: S15PacketEntityRelMove;
    S16PacketEntityLook: S16PacketEntityLook;
    S17PacketEntityLookMove: S17PacketEntityLookMove;
    S18PacketEntityTeleport: S18PacketEntityTeleport;
    S19PacketEntityHeadLook: S19PacketEntityHeadLook;
    S19PacketEntityStatus: S19PacketEntityStatus;
    S1BPacketEntityAttach: S1BPacketEntityAttach;
    S1CPacketEntityMetadata: S1CPacketEntityMetadata;
    S1DPacketEntityEffect: S1DPacketEntityEffect;
    S1EPacketRemoveEntityEffect: S1EPacketRemoveEntityEffect;
    S1FPacketSetExperience: S1FPacketSetExperience;
    S20PacketEntityProperties: S20PacketEntityProperties;
    S21PacketChunkData: S21PacketChunkData;
    S22PacketMultiBlockChange: S22PacketMultiBlockChange;
    S23PacketBlockChange: S23PacketBlockChange;
    S24PacketBlockAction: S24PacketBlockAction;
    S25PacketBlockBreakAnim: S25PacketBlockBreakAnim;
    S26PacketMapChunkBulk: S26PacketMapChunkBulk;
    S27PacketExplosion: S27PacketExplosion;
    S28PacketEffect: S28PacketEffect;
    S29PacketSoundEffect: S29PacketSoundEffect;
    S2APacketParticles: S2APacketParticles;
    S2BPacketChangeGameState: S2BPacketChangeGameState;
    S2CPacketSpawnGlobalEntity: S2CPacketSpawnGlobalEntity;
    S2DPacketOpenWindow: S2DPacketOpenWindow;
    S2EPacketCloseWindow: S2EPacketCloseWindow;
    S2FPacketSetSlot: S2FPacketSetSlot;
    S30PacketWindowItems: S30PacketWindowItems;
    S31PacketWindowProperty: S31PacketWindowProperty;
    S32PacketConfirmTransaction: S32PacketConfirmTransaction;
    S33PacketUpdateSign: S33PacketUpdateSign;
    S34PacketMaps: S34PacketMaps;
    S35PacketUpdateTileEntity: S35PacketUpdateTileEntity;
    S36PacketSignEditorOpen: S36PacketSignEditorOpen;
    S37PacketStatistics: S37PacketStatistics;
    S38PacketPlayerListItem: S38PacketPlayerListItem;
    S39PacketPlayerAbilities: S39PacketPlayerAbilities;
    S3APacketTabComplete: S3APacketTabComplete;
    S3BPacketScoreboardObjective: S3BPacketScoreboardObjective;
    S3CPacketUpdateScore: S3CPacketUpdateScore;
    S3DPacketDisplayScoreboard: S3DPacketDisplayScoreboard;
    S3EPacketTeams: S3EPacketTeams;
    S3FPacketCustomPayload: S3FPacketCustomPayload;
    S40PacketDisconnect: S40PacketDisconnect;
    S41PacketServerDifficulty: S41PacketServerDifficulty;
    S42PacketCombatEvent: S42PacketCombatEvent;
    S43PacketCamera: S43PacketCamera;
    S44PacketWorldBorder: S44PacketWorldBorder;
    S45PacketTitle: S45PacketTitle;
    S46PacketSetCompressionLevel: S46PacketSetCompressionLevel;
    S47PacketPlayerListHeaderFooter: S47PacketPlayerListHeaderFooter;
    S48PacketResourcePackSend: S48PacketResourcePackSend;
    S49PacketUpdateEntityNBT: S49PacketUpdateEntityNBT;
}

/** Simple class name of every server packet, as {@link EventsModule.isPacket} expects it. */
type ServerPacketName = keyof ServerPacketMap;

declare namespace ClientEvent {
    const Chat: unique symbol;
    const Packet: unique symbol;
    const WorldUnload: unique symbol;
    const Tick: unique symbol;
    const PlayerMove: unique symbol;
}

interface RequestResponse<T = Record<string, any>> {
    readonly responseCode: number;
    readonly responseMessage: string;
    readonly body: T | null;
}

type EventMap = {
    "chat": ChatData;
    "actionBar": ActionBarData;
    "serverMod": ServerModData;
    "packet": UnknownPacket;
    "worldUnload": void;
    "tick": void;
    "playerMove": MovementData;
    "blockUpdate": BlockUpdateData;
    "playerJoin": PlayerConnectionData;
    "playerLeave": PlayerConnectionData;
    "playerDeath": string;
    "playerRespawn": string;
    "playerInteract": InteractionData;
    "entityVelocity": EntityVelocityData;
    "soundPlay": SoundData;
    "particleSpawn": ParticleData;
    "windowOpen": WindowData;
    "windowClose": void;
    "scoreboardObjective": ScoreboardObjectiveData;
    "title": [string, string];
    "renderOverlay": void;
};

interface ChatModule {
    createBuilder(): ChatBuilder;

    addChatMessage(msg: string | ChatBuilder | null): void;

    sendChatMessage(msg: string | null): void;
}

interface ConsoleModule {
    log(msg: string | null): void;

    warn(msg: string | null): void;

    error(msg: string | null): void;

    info(msg: string | null): void;
}

interface EventsModule {
    on(event: typeof ClientEvent.Chat, callback: (data: ChatData) => void): number;

    on(event: typeof ClientEvent.Packet, callback: (packet: UnknownPacket) => void): number;

    on(event: typeof ClientEvent.WorldUnload, callback: () => void): number;

    on(event: typeof ClientEvent.Tick, callback: () => void): number;

    on(event: typeof ClientEvent.PlayerMove, callback: (data: MovementData) => void): number;

    /**
     * Listens for an event, returning an id that {@link off} can remove it with.
     *
     * Returning `false` from a "chat", "actionBar" or "packet" listener stops
     * that message or packet reaching the rest of the client, which is how a
     * plugin hides a line or drops a packet. Every other event ignores what a
     * listener returns.
     *
     * @example
     * events.on("chat", (event) => {
     *     if (event.message.includes("spam")) return false;
     * });
     */
    on<K extends keyof EventMap>(name: K, callback: (data: EventMap[K]) => void): number;

    /**
     * Listens for an event, returning an id that {@link off} can remove it with.
     *
     * An unrecognised event name is accepted but warned about in the log, since
     * nothing would ever fire it. Returning `false` cancels the event where the
     * event can be cancelled, which is "chat", "actionBar" and "packet".
     */
    on(name: string, callback: (...args: any[]) => void): number;

    /**
     * Stops a listener added by {@link on}, reporting whether one was removed.
     *
     * A script does not usually need this, because reloading clears its
     * listeners. A module does: it stays loaded for the life of the client, so
     * anything it registers conditionally should be removed the same way.
     *
     * @example
     * let watching = -1;
     *
     * exports.enable = () => {
     *     watching = events.on("chat", onChat);
     * };
     *
     * exports.disable = () => {
     *     events.off(watching);
     * };
     */
    off(id: number): boolean;

    registerCommand(name: string, callback: CommandCallback, tabComplete?: TabCompleteFn): void;

    registerCommand(name: string, submenus: CommandSubmenuMap, tabComplete?: TabCompleteFn): void;

    /**
     * Narrows the players currently in the tab list down to those matching the argument
     * being typed, ready to return straight from a tab-complete callback. Pass the args
     * the callback receives, in which case the last entry is the one being completed, or
     * a bare prefix string.
     *
     * events.registerCommand("mycmd", run, function (args) { return events.completePlayers(args); });
     */
    completePlayers(args: string[] | string): string[];

    /**
     * Narrows a packet from the "packet" event to one of the types in
     * {@link ServerPacketMap}, matched on its simple class name, so the rest of
     * the branch sees the real accessors rather than an unknown packet.
     *
     * @example
     * events.on("packet", (packet) => {
     *     if (events.isPacket(packet, "S02PacketChat")) {
     *         console.log(packet.getChatComponent().getUnformattedText());
     *     }
     * });
     */
    isPacket<K extends ServerPacketName>(packet: unknown, name: K): packet is ServerPacketMap[K];
}

interface PlayerAPIModule {
    getName(): string;

    getDisplayName(): string;

    getUUID(): string;

    getHealth(): number;

    getMaxHealth(): number;

    getFoodLevel(): number;

    getAir(): number;

    getExperienceProgress(): number;

    getExperienceLevel(): number;

    getPosX(): number;

    getPosY(): number;

    getPosZ(): number;

    isSprinting(): boolean;

    isSneaking(): boolean;

    isOnGround(): boolean;

    isBlocking(): boolean;

    swingItem(): void;

    respawn(): void;

    getInventory(): any | null;

    getCurrentItemName(): string;

    clickWindow(slotId: number, clickedButton: number, mode: number): void;

    closeContainer(): void;

    dropHeldItem(dropAll: boolean): void;

    getInventoryItems(): ItemStackData[];

    lookAt(x: number, y: number, z: number): void;

    getHeldItemSlot(): number;

    setHeldItemSlot(slot: number): void;

    getArmorItems(): ItemStackData[];

    getItemInSlot(slot: number): ItemStackData | null;

    isSlotEmpty(slot: number): boolean;
}

interface WorldAPIModule {
    getName(): string;

    getTime(): number;

    isRaining(): boolean;

    isThundering(): boolean;

    getDifficulty(): "PEACEFUL" | "EASY" | "NORMAL" | "HARD";

    getBlockAt(x: number, y: number, z: number): string;

    getPlayersInWorld(): { name: string, uuid: string }[];

    /**
     * Names of the players currently listed in tab, excluding NPCs and yourself - the
     * same set Seraph's own commands complete against.
     */
    getPlayerNames(): string[];

    getEntities(): EntityData[];

    getClosestEntity(range: number): EntityData | null;

    getEntityById(id: number): EntityData | null;

    attackEntity(id: number): void;

    interactEntity(id: number): void;

    getScoreboard(): {
        getTitle(): string;
        getLines(): string[];
    }
}

interface RenderAPIModule {
    getScreenWidth(): number;

    getScreenHeight(): number;

    getTextWidth(text: string): number;

    drawText(text: string, x: number, y: number, color: number, shadow?: boolean): void;

    drawRect(x: number, y: number, width: number, height: number, color: number): void;
}

interface StorageAPIModule {
    get<T = any>(key: string): T | null;

    set(key: string, value: any): void;

    has(key: string): boolean;

    remove(key: string): void;

    keys(): string[];

    clear(): void;

    save(): void;
}

interface SeraphPromise<T> {
    then<R = T>(onFulfilled?: ((value: T) => R | SeraphPromise<R>) | null, onRejected?: ((reason: any) => R | SeraphPromise<R>) | null): SeraphPromise<R>;

    catch<R = T>(onRejected: (reason: any) => R | SeraphPromise<R>): SeraphPromise<R>;

    finally(onFinally: () => void): SeraphPromise<T>;
}

interface HttpAPIModule {
    /**
     * Performs an HTTP request. If a callback is provided, it will be invoked with the response.
     * If omitted, a SeraphPromise is returned that resolves with the response or rejects with an error message.
     */
    fetch(
        url: string,
        method?: "GET" | "POST" | "PUT" | "DELETE",
        body?: Record<string, any> | string | null,
        properties?: Record<string, string> | null,
        callback?: (response: RequestResponse) => void
    ): SeraphPromise<RequestResponse> | void;
}

interface SchedulerModule {
    /** Runs the callback once after the delay. Returns an id for {@link clear}. */
    setTimeout(callback: () => void, delayMs: number): number;

    /** Runs the callback repeatedly. Returns an id for {@link clear}. */
    setInterval(callback: () => void, intervalMs: number): number;

    /**
     * Runs the callback on a five field cron schedule, aligned to the wall clock.
     *
     * The fields are minute, hour, day of month, month and day of week, and each
     * accepts a number, a `*`, a `first-last` range, a comma separated list and a
     * `/step` suffix. Months and days may also be named, e.g. `jan` or `mon`, and
     * both `0` and `7` mean Sunday. When both the day of month and the day of week
     * are restricted the callback runs when either matches, as cron traditionally
     * behaves.
     *
     * Returns an id for {@link clear}, or -1 if the expression could not be read.
     *
     * @example
     * cron("0 * * * *", () => chat.addChatMessage("on the hour"));
     * cron("&#42;/15 9-17 * * mon-fri", () => chat.addChatMessage("quarter hour, working day"));
     */
    cron(expression: string, callback: () => void): number;

    /** Stops the timer with the given id, reporting whether one was still running. */
    clear(id: number): boolean;

    /** Stops every timer this plugin has started. */
    clearAll(): void;
}

interface InputModule {
    /** Whether the named key is currently held, e.g. "F", "LSHIFT", "SPACE". */
    isKeyDown(keyName: string): boolean;
}

interface TextModule {
    /** Translates & colour and style codes into the section signs Minecraft renders. */
    colour(text: string | null): string;

    /** Alias of colour, for plugins written with the American spelling. */
    color(text: string | null): string;

    /** Strips every colour and style code out of the text. */
    strip(text: string | null): string;

    /** Groups a number the way the overlay does, e.g. 12,345.67. Not an abbreviation. */
    formatNumber(value: number): string;

}

interface StatsPlayer {
    name: string;
    uuid: string;

    /** Everything else is the raw Hypixel player object. */
    [key: string]: any;
}

interface StatsAPIModule {
    /**
     * Resolves a name or id to its account. Resolves to null when there is no such
     * account. Requires the "network" permission and counts against the same rate
     * limit as http.fetch.
     */
    getUuid(nameOrId: string): SeraphPromise<{ name: string, uuid: string } | null>;

    getUuid(nameOrId: string, callback: (result: { name: string, uuid: string } | null) => void): void;

    /**
     * Fetches a player's Hypixel profile through Seraph's own API layer, so the lookup
     * shares the mod's caching and proxy handling. Rejects if Hypixel returns an error.
     */
    getPlayer(nameOrId: string): SeraphPromise<StatsPlayer | null>;

    getPlayer(nameOrId: string, callback: (player: StatsPlayer | null) => void): void;
}

interface NametagModule {
    /** Adds a prefix and/or suffix to a player's nametag. Accepts a name or a UUID. */
    set(nameOrId: string, prefix?: string | null, suffix?: string | null): boolean;

    setPrefix(nameOrId: string, prefix: string | null): boolean;

    setSuffix(nameOrId: string, suffix: string | null): boolean;

    /** Removes this plugin's decoration from that player. */
    clear(nameOrId: string): boolean;

    /** Removes every decoration this plugin has added. */
    clearAll(): void;
}

/**
 * Columns this plugin adds to the stats overlay, filled from wherever the
 * plugin gets its data. A column is registered once and then given a value per
 * player: the overlay draws whatever was last set for that player and leaves
 * the cell blank for anyone with nothing. Nothing is fetched for you, so a
 * plugin backed by its own API asks for a player when it sees one and sets the
 * cell when the answer comes back.
 *
 * Needs the "render" permission. The columns are added after the ones the user
 * configured, and every one of them goes when the plugin unloads.
 *
 * @example
 * overlay.addColumn("MMR");
 *
 * events.on("playerJoin", (joined) => {
 *     http.fetch("https://my.api/mmr/" + joined.uuid).then((response) => {
 *         overlay.setColumn("MMR", joined.uuid, "§b" + response.body.mmr);
 *     });
 * });
 */
interface OverlayModule {
    /** Adds a column under this heading. False if the plugin already added it. */
    addColumn(label: string): boolean;

    /** Removes the column along with everything set in it. */
    removeColumn(label: string): boolean;

    /**
     * Sets what one player's cell shows in that column, colour codes and all.
     * Null or an empty string blanks the cell. Takes a name or a UUID, and is
     * false when the player is not in the tab list or the column was never
     * added.
     */
    setColumn(label: string, nameOrId: string, text?: string | null): boolean;

    /** Reads back what this plugin last set for that player, or null. */
    getColumn(label: string, nameOrId: string): string | null;

    /** Blanks every cell in the column while keeping the column itself. */
    clearColumn(label: string): boolean;

    /** Removes every column this plugin added. */
    clearColumns(): void;

    /** The headings this plugin has added, in alphabetical order. */
    columns(): string[];
}

/**
 * Which client Seraph is running inside. Seraph injects into Lunar, Badlion
 * and Forge alike, so a plugin that touches anything client specific should
 * ask here first rather than assume.
 *
 * @example
 * if (platform.isBadlion()) {
 *     chat.addChatMessage("Badlion detected");
 * }
 */
interface PlatformModule {
    /** "Lunar", "Badlion", "Forge", or "Unknown" before Seraph has finished starting. */
    getClient(): string;

    isLunar(): boolean;

    isBadlion(): boolean;

    isForge(): boolean;

    /** Case insensitive comparison against {@link getClient}. */
    isClient(name: string): boolean;
}

/**
 * Waypoints Seraph draws on the HUD, listed nearest first with the distance
 * and the compass direction to each. Unlike Lunar's and Badlion's own
 * waypoints these are Seraph's, so they render the same on every client a
 * plugin might be running under.
 *
 * Needs the "render" permission, and a plugin's waypoints go when it unloads.
 *
 * @example
 * waypoints.set("Diamonds", 214, 12, -388, 0xFF55FFFF);
 *
 * events.on("tick", () => {
 *     if (waypoints.distanceTo("Diamonds") < 8) waypoints.remove("Diamonds");
 * });
 */
interface WaypointModule {
    /** Adds or moves a waypoint. The colour is ARGB and defaults to white. */
    set(name: string, x: number, y: number, z: number, colour?: number): boolean;

    remove(name: string): boolean;

    /** Removes every waypoint this plugin added. */
    clear(): void;

    /** The names this plugin has set, in alphabetical order. */
    list(): string[];

    /** Moves the on-screen list. Shared by every plugin, so the last call wins. */
    setPosition(x: number, y: number): boolean;

    /** Blocks between the player and that waypoint, or -1 if it is not set. */
    distanceTo(name: string): number;

    /** "N", "NE", "E" ... or null if the waypoint is not set. */
    directionTo(name: string): string | null;
}

interface PartyMember {
    uuid: string;
    role: "LEADER" | "MOD" | "MEMBER";
}

interface PartyModule {
    isInParty(): boolean;

    /** UUID of the party leader, or null when not in a party. */
    getLeader(): string | null;

    getMembers(): PartyMember[];

    getSize(): number;

    getRole(nameOrId: string): "LEADER" | "MOD" | "MEMBER" | null;

    isLeader(nameOrId: string): boolean;

    /**
     * Asks Hypixel for fresh party information. It arrives asynchronously, so the getters
     * above reflect it a moment later. Returns whether the request could be sent.
     */
    refresh(): boolean;
}

interface HudModule {
    /** Times are in ticks; 20 ticks is a second. */
    title(title: string, subtitle?: string, stay?: number, fadeIn?: number, fadeOut?: number): void;

    actionBar(text: string): void;

    sound(name: string, volume?: number, pitch?: number): void;
}

interface MovementModule {
    getYaw(): number;

    getPitch(): number;

    getMotionX(): number;

    getMotionY(): number;

    getMotionZ(): number;

    /** Horizontal speed in blocks per tick. */
    getSpeed(): number;

    isMoving(): boolean;

    isSprinting(): boolean;

    isSneaking(): boolean;

    isOnGround(): boolean;

    isInWater(): boolean;

    setRotation(yaw: number, pitch: number): void;

    setMotion(x: number, y: number, z: number): void;

    setSprinting(sprinting: boolean): void;

    setSneaking(sneaking: boolean): void;
}

type PluginPermission = "chat" | "commands" | "player" | "world" | "network" | "storage" | "render" | "anticheat" | "tray" | "notify";

interface PluginMetadata {
    name: string;
    displayName?: string;
    version?: string;
    author?: string;
    description?: string;
    config?: Record<string, any>;
    /**
     * List of permissions this plugin requests. Users see this list before
     * enabling the plugin, and any gated API call is rejected unless it was
     * declared here and the plugin has been explicitly enabled.
     */
    permissions?: PluginPermission[];

    /**
     * Names of other plugins this one needs, as they appear in their own
     * `declareModule` call.
     *
     * Everything listed here is loaded first, so a dependency's exports are
     * already available by the time this plugin runs. If one of them is absent
     * or disabled this plugin is skipped and the reason is logged, rather than
     * failing part way through. Plugins that depend on each other in a circle
     * are all still loaded, but the order between them is arbitrary and the
     * circle is reported.
     *
     * @example
     * declareModule({ name: "stats-hud", dependsOn: ["stats-core"] });
     * const core = require("stats-core");
     */
    dependsOn?: string[];

    /**
     * Config keys whose values are hidden in the Seraph menu, drawn as dots with
     * an eye button beside them that shows and hides the real value, in the same
     * way as the API key field.
     *
     * Use it for anything that should not be read over a shoulder or caught in a
     * screen share, such as a webhook URL or a token. Nothing else changes: the
     * value is still stored, saved and read through `config` as normal, so this
     * is a guard against an accident rather than a way of keeping a secret from
     * whoever is at the keyboard.
     *
     * A key that is not part of `config` is simply ignored, and a hidden field is
     * still editable while it is masked.
     *
     * @example
     * declareModule({
     *     name: "webhook-relay",
     *     config: { webhook: "", delay: 20 },
     *     secrets: ["webhook"]
     * });
     */
    secrets?: string[];
}

/*
 * You can use this to access the plugin config.
 * The returned map is live and will update when the config is changed.
 * Use the global config object to access the plugin config.
 */
interface PluginConfigAPI {
    [key: string]: any;
}

interface EntityData {
    readonly id: number;
    readonly name: string;
    readonly type: string;
    readonly x: number;
    readonly y: number;
    readonly z: number;
    readonly health: number;
    readonly maxHealth: number;
    readonly isDead: boolean;
}

interface ItemStackData {
    readonly slot: number;
    readonly displayName: string;
    readonly size: number;
    readonly maxStackSize: number;
    readonly unlocalizedName: string;
}

interface AnticheatPlayerData {
    readonly uuid: string;
    readonly name: string;
    readonly posX: number;
    readonly posY: number;
    readonly posZ: number;
    readonly motionX: number;
    readonly motionY: number;
    readonly motionZ: number;
    readonly rotationYaw: number;
    readonly rotationPitch: number;
    readonly isSneaking: boolean;
    readonly isSprinting: boolean;
    readonly isSwingInProgress: boolean;
    readonly onGround: boolean;
    readonly heldItemName: string;
}

interface AnticheatAPIModule {
    /**
     * Registers a custom anti-cheat check. `tickFn` is called once per
     * tick for every observed player; return `true` to flag them, in
     * which case the built-in flag message/report pipeline is used.
     * Requires the "anticheat" permission.
     */
    registerCheck(
        name: string,
        tickFn: (data: AnticheatPlayerData) => boolean,
        userFriendlyName?: string,
        blacklistCode?: string
    ): void;

    unregisterCheck(name: string): void;

    /**
     * Called whenever any check (built-in or plugin-registered) flags a
     * player, so plugins can hook into the anti-cheat pipeline.
     */
    onFlag(callback: (uuid: string, checkId: string, userFriendlyName: string) => void): void;
}

interface TrayAPIModule {
    /** Whether the OS supports a system tray on this platform. */
    readonly isSupported: boolean;

    /**
     * Shows the Seraph tray icon, creating it if needed. Returns `false`
     * if the system tray isn't supported. Requires the "tray" permission.
     */
    show(tooltip?: string): boolean;

    /** Removes the tray icon, if currently shown. */
    hide(): void;

    /** Updates the tooltip of the currently shown tray icon. */
    setTooltip(tooltip: string): void;

    /**
     * Displays a native OS toast/balloon notification from the tray
     * icon, showing it first if it isn't already visible.
     */
    notify(title: string, message: string, type?: "info" | "warning" | "error" | "none"): void;
}

type CommandCallback = ((args: string[]) => void) & { tabComplete?: TabCompleteFn };

type TabCompleteFn = (args: string[]) => string[];

interface CommandSubmenuMap {
    [subcommand: string]: CommandCallback;
}

interface ChatBuilder {
    text(text: string): ChatBuilder;

    color(colorChar: string): ChatBuilder;

    bold(): ChatBuilder;

    italic(): ChatBuilder;

    underline(): ChatBuilder;

    strikethrough(): ChatBuilder;

    hoverText(text: string): ChatBuilder;

    clickCommand(command: string): ChatBuilder;

    clickUrl(url: string): ChatBuilder;

    clickSuggest(text: string): ChatBuilder;
}

declare function declareModule(metadata: PluginMetadata): void;

declare function savePluginConfig(): void;

declare function setTimeout(callback: () => void, delayMs: number): number;

declare function setInterval(callback: () => void, intervalMs: number): number;

declare function clearTimeout(id: number): boolean;

declare function clearInterval(id: number): boolean;

/**
 * Runs the callback on a five field cron schedule. See {@link SchedulerModule.cron}
 * for the accepted syntax. Returns an id for {@link clearCron}.
 */
declare function cron(expression: string, callback: () => void): number;

declare function clearCron(id: number): boolean;

/**
 * Loads another file, or another plugin.
 *
 * A specifier that matches the name of a loaded `.mod.js` module returns that
 * module's exports, so plugins can build on one another; declare it in
 * `dependsOn` so it is guaranteed to have loaded first. Anything else is
 * treated as a path relative to the requiring file, with or without the `.js`
 * suffix.
 */
declare function require(specifier: string): any;

interface PluginModule {
    exports: any;
}

/**
 * The lifecycle a file named `<name>.mod.js` may export.
 *
 * A `.mod.js` file is treated as a module rather than a loose script: it is
 * compiled to bytecode instead of being interpreted, which is far quicker for
 * work that runs every tick or every frame.
 *
 * Because it is loaded like a mod, a module is **not hot swapped**. It loads
 * once per session and stays for the life of the client: editing the file does
 * not reload it, and neither the watcher nor `/plugin` will swap it out. Both
 * tell you a restart is needed instead. Ordinary `.js` scripts keep reloading
 * as before, and they reload around any running modules, which stay up.
 *
 * `enable` runs once the file has been evaluated. `disable` runs when the client
 * shuts down, which is where anything that outlives the game, such as a written
 * file or an open connection, should be closed.
 *
 * The runaway guard covers a module as well as a script, so a loop that never
 * ends is stopped rather than hanging the client, and the counting it needs
 * costs a compiled module nothing worth measuring.
 *
 * @example
 * let handle = -1;
 *
 * exports.enable = () => {
 *     handle = cron("&#42;/5 * * * *", () => chat.addChatMessage("still here"));
 * };
 *
 * exports.disable = () => {
 *     clearCron(handle);
 * };
 */
interface ModuleLifecycle {
    enable?(): void;
    disable?(): void;
}

declare const module: PluginModule;
declare const exports: any;
declare const __filename: string;
declare const __dirname: string;

declare const config: PluginConfigAPI;
declare const chat: ChatModule;
declare const console: ConsoleModule;
declare const events: EventsModule;
declare const player: PlayerAPIModule;
declare const world: WorldAPIModule;
declare const http: HttpAPIModule;
declare const render: RenderAPIModule;
declare const anticheat: AnticheatAPIModule;
declare const tray: TrayAPIModule;
declare const storage: StorageAPIModule;
declare const scheduler: SchedulerModule;
declare const input: InputModule;
declare const platform: PlatformModule;
declare const waypoints: WaypointModule;
declare const text: TextModule;
declare const stats: StatsAPIModule;
declare const nametags: NametagModule;
declare const overlay: OverlayModule;
declare const party: PartyModule;
declare const hud: HudModule;
declare const movement: MovementModule;
