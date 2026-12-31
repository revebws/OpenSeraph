package si.seraph.mod.asm;

import java.util.NoSuchElementException;

import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import net.minecraft.network.Packet;
import net.minecraft.network.play.INetHandlerPlayClient;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.objectweb.asm.Type;
import org.objectweb.asm.tree.ClassNode;
import org.objectweb.asm.tree.LabelNode;
import org.objectweb.asm.tree.MethodNode;

import si.seraph.mod.platform.ClientType;

public final class S00PacketKeepAliveTransformer extends ClassHook {
   @NotNull
   public static final S00PacketKeepAliveTransformerCompanion Companion = new S00PacketKeepAliveTransformerCompanion(null);

   public S00PacketKeepAliveTransformer() {
      super(
         new String[]{
         "net/minecraft/network/play/server/S00PacketKeepAlive",
         "net/minecraft/network/play/server/S01PacketJoinGame",
         "net/minecraft/network/play/server/S02PacketChat",
         "net/minecraft/network/play/server/S03PacketTimeUpdate",
         "net/minecraft/network/play/server/S04PacketEntityEquipment",
         "net/minecraft/network/play/server/S05PacketSpawnPosition",
         "net/minecraft/network/play/server/S06PacketUpdateHealth",
         "net/minecraft/network/play/server/S07PacketRespawn",
         "net/minecraft/network/play/server/S08PacketPlayerPosLook",
         "net/minecraft/network/play/server/S09PacketHeldItemChange",
         "net/minecraft/network/play/server/S0APacketUseBed",
         "net/minecraft/network/play/server/S0BPacketAnimation",
         "net/minecraft/network/play/server/S0CPacketSpawnPlayer",
         "net/minecraft/network/play/server/S0DPacketCollectItem",
         "net/minecraft/network/play/server/S0EPacketSpawnObject",
         "net/minecraft/network/play/server/S0FPacketSpawnMob",
         "net/minecraft/network/play/server/S10PacketSpawnPainting",
         "net/minecraft/network/play/server/S11PacketSpawnExperienceOrb",
         "net/minecraft/network/play/server/S12PacketEntityVelocity",
         "net/minecraft/network/play/server/S13PacketDestroyEntities",
         "net/minecraft/network/play/server/S14PacketEntity",
         "net/minecraft/network/play/server/S18PacketEntityTeleport",
         "net/minecraft/network/play/server/S19PacketEntityHeadLook",
         "net/minecraft/network/play/server/S19PacketEntityStatus",
         "net/minecraft/network/play/server/S1BPacketEntityAttach",
         "net/minecraft/network/play/server/S1CPacketEntityMetadata",
         "net/minecraft/network/play/server/S1DPacketEntityEffect",
         "net/minecraft/network/play/server/S1EPacketRemoveEntityEffect",
         "net/minecraft/network/play/server/S1FPacketSetExperience",
         "net/minecraft/network/play/server/S20PacketEntityProperties",
         "net/minecraft/network/play/server/S21PacketChunkData",
         "net/minecraft/network/play/server/S22PacketMultiBlockChange",
         "net/minecraft/network/play/server/S23PacketBlockChange",
         "net/minecraft/network/play/server/S24PacketBlockAction",
         "net/minecraft/network/play/server/S25PacketBlockBreakAnim",
         "net/minecraft/network/play/server/S26PacketMapChunkBulk",
         "net/minecraft/network/play/server/S27PacketExplosion",
         "net/minecraft/network/play/server/S28PacketEffect",
         "net/minecraft/network/play/server/S29PacketSoundEffect",
         "net/minecraft/network/play/server/S2APacketParticles",
         "net/minecraft/network/play/server/S2BPacketChangeGameState",
         "net/minecraft/network/play/server/S2CPacketSpawnGlobalEntity",
         "net/minecraft/network/play/server/S2DPacketOpenWindow",
         "net/minecraft/network/play/server/S2EPacketCloseWindow",
         "net/minecraft/network/play/server/S2FPacketSetSlot",
         "net/minecraft/network/play/server/S30PacketWindowItems",
         "net/minecraft/network/play/server/S31PacketWindowProperty",
         "net/minecraft/network/play/server/S32PacketConfirmTransaction",
         "net/minecraft/network/play/server/S33PacketUpdateSign",
         "net/minecraft/network/play/server/S34PacketMaps",
         "net/minecraft/network/play/server/S35PacketUpdateTileEntity",
         "net/minecraft/network/play/server/S36PacketSignEditorOpen",
         "net/minecraft/network/play/server/S37PacketStatistics",
         "net/minecraft/network/play/server/S38PacketPlayerListItem",
         "net/minecraft/network/play/server/S39PacketPlayerAbilities",
         "net/minecraft/network/play/server/S3APacketTabComplete",
         "net/minecraft/network/play/server/S3BPacketScoreboardObjective",
         "net/minecraft/network/play/server/S3CPacketUpdateScore",
         "net/minecraft/network/play/server/S3DPacketDisplayScoreboard",
         "net/minecraft/network/play/server/S3EPacketTeams",
         "net/minecraft/network/play/server/S3FPacketCustomPayload",
         "net/minecraft/network/play/server/S40PacketDisconnect",
         "net/minecraft/network/play/server/S41PacketServerDifficulty",
         "net/minecraft/network/play/server/S42PacketCombatEvent",
         "net/minecraft/network/play/server/S43PacketCamera",
         "net/minecraft/network/play/server/S44PacketWorldBorder",
         "net/minecraft/network/play/server/S45PacketTitle",
         "net/minecraft/network/play/server/S46PacketSetCompressionLevel",
         "net/minecraft/network/play/server/S47PacketPlayerListHeaderFooter",
         "net/minecraft/network/play/server/S48PacketResourcePackSend",
         "net/minecraft/network/play/server/S49PacketUpdateEntityNBT"
      }
      );
   }

   @Override
   public void transform(@NotNull ClassNode cn, @NotNull ClientType client) {
      Iterable methods = cn.methods;
      Object match = null;
      boolean found = false;

      for (Object candidate : methods) {
         MethodNode methodNode = (MethodNode)candidate;
         if (Intrinsics.areEqual(methodNode.desc, "(Lnet/minecraft/network/play/INetHandlerPlayClient;)V")) {
            if (found) {
               throw new IllegalArgumentException("Collection contains more than one matching element.");
            }

            match = candidate;
            found = true;
         }
      }

      if (!found) {
         throw new NoSuchElementException("Collection contains no element matching the predicate.");
      } else {
         MethodNode methodNode = (MethodNode)match;
         methodNode.instructions
            .insert(
               AsmExtensions.buildInsnList(
                  asmScope -> {
                     asmScope.aload(1);
                     asmScope.aload(0);
                     asmScope.invokestatic(
                        Type.getInternalName(S00PacketKeepAliveTransformer.class),
                        "onProcessPacket",
                        "(Lnet/minecraft/network/play/INetHandlerPlayClient;Lnet/minecraft/network/Packet;)Lnet/minecraft/network/Packet;"
                     );
                     asmScope.dup();
                     LabelNode labelNode = new LabelNode();
                     asmScope.ifnonnull(labelNode);
                     asmScope.pop();
                     asmScope.return_();
                     asmScope.add(labelNode);
                     asmScope.frameSame1("net/minecraft/network/Packet");
                     asmScope.checkcast(cn.name);
                     asmScope.astore(0);
                     return Unit.INSTANCE;
                  }
               )
            );
      }
   }

   @JvmStatic
   @Nullable
   public static final Packet<?> onProcessPacket(@NotNull INetHandlerPlayClient iNetHandlerPlayClient, @NotNull Packet<?> packet) {
      return Companion.onProcessPacket(iNetHandlerPlayClient, packet);
   }
}
