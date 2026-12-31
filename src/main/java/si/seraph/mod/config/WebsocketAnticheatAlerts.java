package si.seraph.mod.config;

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
public final class WebsocketAnticheatAlerts {
   @NotNull
   public static final WebsocketAnticheatAlertsCompanion Companion = new WebsocketAnticheatAlertsCompanion(null);
   private final boolean flagPlaySound;
   @NotNull
   private final String flagSound;
   @NotNull
   private final String flagMessage;

   public WebsocketAnticheatAlerts(boolean flagPlaySound, @NotNull String flagSound, @NotNull String flagMessage) {
      this.flagPlaySound = flagPlaySound;
      this.flagSound = flagSound;
      this.flagMessage = flagMessage;
   }

   public WebsocketAnticheatAlerts(boolean flagPlaySound, String flagSound, String flagMessage, int mask, DefaultConstructorMarker defaultConstructorMarker) {
      this(
         (mask & 1) == 0 && flagPlaySound,
         ((mask & 2) != 0) ? "note.pling" : flagSound,
         ((mask & 4) != 0) ? "{{player}} flags for {{flag}}" : flagMessage
      );
   }

   public final boolean isFlagPlaySound() {
      return this.flagPlaySound;
   }

   @NotNull
   public final String getFlagSound() {
      return this.flagSound;
   }

   @NotNull
   public final String getFlagMessage() {
      return this.flagMessage;
   }

   public final boolean component1() {
      return this.flagPlaySound;
   }

   @NotNull
   public final String component2() {
      return this.flagSound;
   }

   @NotNull
   public final String component3() {
      return this.flagMessage;
   }

   @NotNull
   public final WebsocketAnticheatAlerts copy(boolean flagPlaySound, @NotNull String flagSound, @NotNull String flagMessage) {
      return new WebsocketAnticheatAlerts(flagPlaySound, flagSound, flagMessage);
   }

   @NotNull
   @Override
   public String toString() {
      return "WebsocketAnticheatAlerts(flagPlaySound=" + this.flagPlaySound + ", flagSound=" + this.flagSound + ", flagMessage=" + this.flagMessage + ')';
   }

   @Override
   public int hashCode() {
      int hash = Boolean.hashCode(this.flagPlaySound);
      hash = hash * 31 + this.flagSound.hashCode();
      return hash * 31 + this.flagMessage.hashCode();
   }

   @Override
   public boolean equals(@Nullable Object other) {
      if (this == other) {
         return true;
      } else if (!(other instanceof WebsocketAnticheatAlerts)) {
         return false;
      } else {
         WebsocketAnticheatAlerts websocketAnticheatAlerts = (WebsocketAnticheatAlerts)other;
         if (this.flagPlaySound != websocketAnticheatAlerts.flagPlaySound) {
            return false;
         } else {
            return Intrinsics.areEqual(this.flagSound, websocketAnticheatAlerts.flagSound) && Intrinsics.areEqual(this.flagMessage, websocketAnticheatAlerts.flagMessage);
         }
      }
   }

   @JvmStatic
   public static final void writeSelf(WebsocketAnticheatAlerts websocketAnticheatAlerts, CompositeEncoder compositeEncoder, SerialDescriptor serialDescriptor) {
      if (compositeEncoder.shouldEncodeElementDefault(serialDescriptor, 0) || websocketAnticheatAlerts.flagPlaySound) {
         compositeEncoder.encodeBooleanElement(serialDescriptor, 0, websocketAnticheatAlerts.flagPlaySound);
      }

      if (compositeEncoder.shouldEncodeElementDefault(serialDescriptor, 1) || !Intrinsics.areEqual(websocketAnticheatAlerts.flagSound, "note.pling")) {
         compositeEncoder.encodeStringElement(serialDescriptor, 1, websocketAnticheatAlerts.flagSound);
      }

      if (compositeEncoder.shouldEncodeElementDefault(serialDescriptor, 2) || !Intrinsics.areEqual(websocketAnticheatAlerts.flagMessage, "{{player}} flags for {{flag}}")) {
         compositeEncoder.encodeStringElement(serialDescriptor, 2, websocketAnticheatAlerts.flagMessage);
      }
   }

   public WebsocketAnticheatAlerts(
      int mask, boolean flagPlaySound, String flagSound, String flagMessage, SerializationConstructorMarker serializationConstructorMarker
   ) {
      super();
      if ((0 & mask) != 0) {
         PluginExceptionsKt.throwMissingFieldException(mask, 0, WebsocketAnticheatAlertsSerializer.INSTANCE.getDescriptor());
      }

      if ((mask & 1) == 0) {
         this.flagPlaySound = false;
      } else {
         this.flagPlaySound = flagPlaySound;
      }

      if ((mask & 2) == 0) {
         this.flagSound = "note.pling";
      } else {
         this.flagSound = flagSound;
      }

      if ((mask & 4) == 0) {
         this.flagMessage = "{{player}} flags for {{flag}}";
      } else {
         this.flagMessage = flagMessage;
      }
   }

   public WebsocketAnticheatAlerts() {
      this(false, null, null, 7, null);
   }
}
