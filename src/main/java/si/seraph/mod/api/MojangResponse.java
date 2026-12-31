package si.seraph.mod.api;

import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.uuid.Uuid;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.CompositeEncoder;
import kotlinx.serialization.internal.PluginExceptionsKt;
import kotlinx.serialization.internal.SerializationConstructorMarker;
import kotlinx.serialization.internal.UuidSerializer;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Serializable
public final class MojangResponse {
   @NotNull
   public static final MojangResponseCompanion Companion = new MojangResponseCompanion(null);
   @NotNull
   private final String name;
   @NotNull
   private final Uuid id;

   public MojangResponse(@NotNull String name, @NotNull Uuid id) {
      this.name = name;
      this.id = id;
   }

   @NotNull
   public final String getName() {
      return this.name;
   }

   @NotNull
   public final Uuid getId() {
      return this.id;
   }

   @NotNull
   public final String component1() {
      return this.name;
   }

   @NotNull
   public final Uuid component2() {
      return this.id;
   }

   @NotNull
   public final MojangResponse copy(@NotNull String name, @NotNull Uuid id) {
      return new MojangResponse(name, id);
   }

   @NotNull
   @Override
   public String toString() {
      return "MojangResponse(name=" + this.name + ", id=" + this.id + ')';
   }

   @Override
   public int hashCode() {
      int hash = this.name.hashCode();
      return hash * 31 + this.id.hashCode();
   }

   @Override
   public boolean equals(@Nullable Object other) {
      if (this == other) {
         return true;
      } else if (!(other instanceof MojangResponse)) {
         return false;
      } else {
         MojangResponse mojangResponse = (MojangResponse)other;
         return Intrinsics.areEqual(this.name, mojangResponse.name) && Intrinsics.areEqual(this.id, mojangResponse.id);
      }
   }

   @JvmStatic
   public static final void writeSelf(MojangResponse mojangResponse, CompositeEncoder compositeEncoder, SerialDescriptor serialDescriptor) {
      compositeEncoder.encodeStringElement(serialDescriptor, 0, mojangResponse.name);
      compositeEncoder.encodeSerializableElement(serialDescriptor, 1, UuidSerializer.INSTANCE, mojangResponse.id);
   }

   public MojangResponse(int mask, String name, Uuid id, SerializationConstructorMarker serializationConstructorMarker) {
      super();
      if (3 != (3 & mask)) {
         PluginExceptionsKt.throwMissingFieldException(mask, 3, MojangResponseSerializer.INSTANCE.getDescriptor());
      }

      this.name = name;
      this.id = id;
   }
}
