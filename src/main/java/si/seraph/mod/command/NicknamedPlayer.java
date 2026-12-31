package si.seraph.mod.command;

import java.util.UUID;

import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.JvmField;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.SerializationStrategy;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.CompositeEncoder;
import kotlinx.serialization.internal.PluginExceptionsKt;
import kotlinx.serialization.internal.SerializationConstructorMarker;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import si.seraph.mod.util.UuidSerializer;

@Serializable
public final class NicknamedPlayer {
   @NotNull
   public static final NicknamedPlayerCompanion Companion = new NicknamedPlayerCompanion(null);
   @NotNull
   private final UUID playerId;
   @NotNull
   private final String playerName;
   @NotNull
   private final String nick;
   private final boolean permanent;
   @JvmField
   @NotNull
   private static final Lazy<KSerializer<Object>>[] childSerializerCache;

   public NicknamedPlayer(@NotNull UUID playerId, @NotNull String playerName, @NotNull String nick, boolean permanent) {
      this.playerId = playerId;
      this.playerName = playerName;
      this.nick = nick;
      this.permanent = permanent;
   }

   public NicknamedPlayer(UUID uuid, String playerName, String nick, boolean permanent, int mask, DefaultConstructorMarker defaultConstructorMarker) {
      this(uuid, playerName, nick, (mask & 8) == 0 && permanent);
   }

   @NotNull
   public final UUID getPlayerId() {
      return this.playerId;
   }

   @NotNull
   public final String getPlayerName() {
      return this.playerName;
   }

   @NotNull
   public final String getNick() {
      return this.nick;
   }

   public final boolean isPermanent() {
      return this.permanent;
   }

   @NotNull
   public final UUID component1() {
      return this.playerId;
   }

   @NotNull
   public final String component2() {
      return this.playerName;
   }

   @NotNull
   public final String component3() {
      return this.nick;
   }

   public final boolean component4() {
      return this.permanent;
   }

   @NotNull
   public final NicknamedPlayer copy(@NotNull UUID playerId, @NotNull String playerName, @NotNull String nick, boolean permanent) {
      return new NicknamedPlayer(playerId, playerName, nick, permanent);
   }

   @NotNull
   @Override
   public String toString() {
      return "NicknamedPlayer(playerId=" + this.playerId + ", playerName=" + this.playerName + ", nick=" + this.nick + ", permanent=" + this.permanent + ')';
   }

   @Override
   public int hashCode() {
      int hash = this.playerId.hashCode();
      hash = hash * 31 + this.playerName.hashCode();
      hash = hash * 31 + this.nick.hashCode();
      return hash * 31 + Boolean.hashCode(this.permanent);
   }

   @Override
   public boolean equals(@Nullable Object other) {
      if (this == other) {
         return true;
      } else if (!(other instanceof NicknamedPlayer)) {
         return false;
      } else {
         NicknamedPlayer nicknamedPlayer = (NicknamedPlayer)other;
         if (!Intrinsics.areEqual(this.playerId, nicknamedPlayer.playerId)) {
            return false;
         } else if (!Intrinsics.areEqual(this.playerName, nicknamedPlayer.playerName)) {
            return false;
         } else {
            return Intrinsics.areEqual(this.nick, nicknamedPlayer.nick) && this.permanent == nicknamedPlayer.permanent;
         }
      }
   }

   @JvmStatic
   public static final void writeSelf(NicknamedPlayer nicknamedPlayer, CompositeEncoder compositeEncoder, SerialDescriptor serialDescriptor) {
      Lazy[] serializers = childSerializerCache;
      compositeEncoder.encodeSerializableElement(serialDescriptor, 0, (SerializationStrategy<? super UUID>)serializers[0].getValue(), nicknamedPlayer.playerId);
      compositeEncoder.encodeStringElement(serialDescriptor, 1, nicknamedPlayer.playerName);
      compositeEncoder.encodeStringElement(serialDescriptor, 2, nicknamedPlayer.nick);
      if (compositeEncoder.shouldEncodeElementDefault(serialDescriptor, 3) || nicknamedPlayer.permanent) {
         compositeEncoder.encodeBooleanElement(serialDescriptor, 3, nicknamedPlayer.permanent);
      }
   }

   public NicknamedPlayer(
      int mask, UUID playerId, String playerName, String nick, boolean permanent, SerializationConstructorMarker serializationConstructorMarker
   ) {
      super();
      if (7 != (7 & mask)) {
         PluginExceptionsKt.throwMissingFieldException(mask, 7, NicknamedPlayerSerializer.INSTANCE.getDescriptor());
      }

      this.playerId = playerId;
      this.playerName = playerName;
      this.nick = nick;
      if ((mask & 8) == 0) {
         this.permanent = false;
      } else {
         this.permanent = permanent;
      }
   }

   public static final Lazy[] getChildSerializerCache() {
      return childSerializerCache;
   }

   static {
      Lazy[] serializers = new Lazy[]{LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, () -> new UuidSerializer()), null, null, null};
      childSerializerCache = serializers;
   }
}
