package si.seraph.mod.network;

import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.json.JsonClassDiscriminator;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class JsonClassDiscriminatorImpl implements JsonClassDiscriminator {
   private final String discriminator;

   public JsonClassDiscriminatorImpl(@NotNull String discriminator) {
      this.discriminator = discriminator;
   }

   @Override
   public final String discriminator() {
      return this.discriminator;
   }

   @Override
   public final boolean equals(@Nullable Object other) {
      if (!(other instanceof JsonClassDiscriminator)) {
         return false;
      } else {
         JsonClassDiscriminator jsonClassDiscriminator = (JsonClassDiscriminator)other;
         return Intrinsics.areEqual(this.discriminator(), jsonClassDiscriminator.discriminator());
      }
   }

   @Override
   public final int hashCode() {
      return "discriminator".hashCode() * 127 ^ this.discriminator.hashCode();
   }

   @NotNull
   @Override
   public final String toString() {
      return "@kotlinx.serialization.json.JsonClassDiscriminator(discriminator=" + this.discriminator + ')';
   }

   @Override
   public final Class annotationType() {
      return JsonClassDiscriminator.class;
   }
}
