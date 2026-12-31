package si.seraph.mod.api;

import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.CompositeEncoder;
import kotlinx.serialization.internal.PluginExceptionsKt;
import kotlinx.serialization.internal.SerializationConstructorMarker;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Serializable
public final class GuildResponseEnvelope {
   @NotNull
   public static final GuildResponseEnvelopeCompanion Companion = new GuildResponseEnvelopeCompanion(null);
   @Nullable
   private final GuildResponse guild;
   private static final String TO_STRING_PREFIX = "GuildResponse(guild=";

   public GuildResponseEnvelope(@Nullable GuildResponse guild) {
      this.guild = guild;
   }

   public GuildResponseEnvelope(GuildResponse guildResponse, int mask, DefaultConstructorMarker defaultConstructorMarker) {
      this(((mask & 1) != 0) ? null : guildResponse);
   }

   @Nullable
   public final GuildResponse getGuild() {
      return this.guild;
   }

   @Nullable
   public final GuildResponse component1() {
      return this.guild;
   }

   @NotNull
   public final GuildResponseEnvelope copy(@Nullable GuildResponse guildResponse) {
      return new GuildResponseEnvelope(guildResponse);
   }

   @NotNull
   @Override
   public String toString() {
      return TO_STRING_PREFIX + this.guild + ')';
   }

   @Override
   public int hashCode() {
      return this.guild == null ? 0 : this.guild.hashCode();
   }

   @Override
   public boolean equals(@Nullable Object other) {
      if (this == other) {
         return true;
      } else if (!(other instanceof GuildResponseEnvelope)) {
         return false;
      } else {
         GuildResponseEnvelope guildResponseEnvelope = (GuildResponseEnvelope)other;
         return Intrinsics.areEqual(this.guild, guildResponseEnvelope.guild);
      }
   }

   @JvmStatic
   public static final void writeSelf(GuildResponseEnvelope guildResponseEnvelope, CompositeEncoder compositeEncoder, SerialDescriptor serialDescriptor) {
      if (compositeEncoder.shouldEncodeElementDefault(serialDescriptor, 0) || guildResponseEnvelope.guild != null) {
         compositeEncoder.encodeNullableSerializableElement(serialDescriptor, 0, GuildResponseSerializer.INSTANCE, guildResponseEnvelope.guild);
      }
   }

   public GuildResponseEnvelope(int mask, GuildResponse guild, SerializationConstructorMarker serializationConstructorMarker) {
      super();
      if ((0 & mask) != 0) {
         PluginExceptionsKt.throwMissingFieldException(mask, 0, GuildResponseEnvelopeSerializer.INSTANCE.getDescriptor());
      }

      if ((mask & 1) == 0) {
         this.guild = null;
      } else {
         this.guild = guild;
      }
   }

   public GuildResponseEnvelope() {
      this(null, 1, null);
   }
}
