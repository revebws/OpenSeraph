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
public final class WebsocketNicknameAlerts {
   @NotNull
   public static final WebsocketNicknameAlertsCompanion Companion = new WebsocketNicknameAlertsCompanion(null);
   private final boolean nicknameAlerts;
   private final boolean nicknameAlertsLobbies;
   @NotNull
   private final String nicknameAlertMessage;

   public WebsocketNicknameAlerts(boolean nicknameAlerts, boolean nicknameAlertsLobbies, @NotNull String nicknameAlertMessage) {
      this.nicknameAlerts = nicknameAlerts;
      this.nicknameAlertsLobbies = nicknameAlertsLobbies;
      this.nicknameAlertMessage = nicknameAlertMessage;
   }

   public WebsocketNicknameAlerts(boolean nicknameAlerts, boolean nicknameAlertsLobbies, String nicknameAlertMessage, int mask, DefaultConstructorMarker defaultConstructorMarker) {
      this(
         (mask & 1) != 0 || nicknameAlerts,
         (mask & 2) == 0 && nicknameAlertsLobbies,
         ((mask & 4) != 0) ? "Nicked player in {{location}}: {{player}} {{real_name}}" : nicknameAlertMessage
      );
   }

   public final boolean isNicknameAlerts() {
      return this.nicknameAlerts;
   }

   public final boolean isNicknameAlertsLobbies() {
      return this.nicknameAlertsLobbies;
   }

   @NotNull
   public final String getNicknameAlertMessage() {
      return this.nicknameAlertMessage;
   }

   public final boolean component1() {
      return this.nicknameAlerts;
   }

   public final boolean component2() {
      return this.nicknameAlertsLobbies;
   }

   @NotNull
   public final String component3() {
      return this.nicknameAlertMessage;
   }

   @NotNull
   public final WebsocketNicknameAlerts copy(boolean nicknameAlerts, boolean nicknameAlertsLobbies, @NotNull String nicknameAlertMessage) {
      return new WebsocketNicknameAlerts(nicknameAlerts, nicknameAlertsLobbies, nicknameAlertMessage);
   }

   @NotNull
   @Override
   public String toString() {
      return "WebsocketNicknameAlerts(nicknameAlerts="
         + this.nicknameAlerts
         + ", nicknameAlertsLobbies="
         + this.nicknameAlertsLobbies
         + ", nicknameAlertMessage="
         + this.nicknameAlertMessage
         + ')';
   }

   @Override
   public int hashCode() {
      int hash = Boolean.hashCode(this.nicknameAlerts);
      hash = hash * 31 + Boolean.hashCode(this.nicknameAlertsLobbies);
      return hash * 31 + this.nicknameAlertMessage.hashCode();
   }

   @Override
   public boolean equals(@Nullable Object other) {
      if (this == other) {
         return true;
      } else if (!(other instanceof WebsocketNicknameAlerts)) {
         return false;
      } else {
         WebsocketNicknameAlerts websocketNicknameAlerts = (WebsocketNicknameAlerts)other;
         if (this.nicknameAlerts != websocketNicknameAlerts.nicknameAlerts) {
            return false;
         } else {
            return this.nicknameAlertsLobbies == websocketNicknameAlerts.nicknameAlertsLobbies && Intrinsics.areEqual(this.nicknameAlertMessage, websocketNicknameAlerts.nicknameAlertMessage);
         }
      }
   }

   @JvmStatic
   public static final void writeSelf(WebsocketNicknameAlerts websocketNicknameAlerts, CompositeEncoder compositeEncoder, SerialDescriptor serialDescriptor) {
      if (compositeEncoder.shouldEncodeElementDefault(serialDescriptor, 0) || !websocketNicknameAlerts.nicknameAlerts) {
         compositeEncoder.encodeBooleanElement(serialDescriptor, 0, websocketNicknameAlerts.nicknameAlerts);
      }

      if (compositeEncoder.shouldEncodeElementDefault(serialDescriptor, 1) || websocketNicknameAlerts.nicknameAlertsLobbies) {
         compositeEncoder.encodeBooleanElement(serialDescriptor, 1, websocketNicknameAlerts.nicknameAlertsLobbies);
      }

      if (compositeEncoder.shouldEncodeElementDefault(serialDescriptor, 2) || !Intrinsics.areEqual(websocketNicknameAlerts.nicknameAlertMessage, "Nicked player in {{location}}: {{player}} {{real_name}}")) {
         compositeEncoder.encodeStringElement(serialDescriptor, 2, websocketNicknameAlerts.nicknameAlertMessage);
      }
   }

   public WebsocketNicknameAlerts(
      int mask, boolean nicknameAlerts, boolean nicknameAlertsLobbies, String nicknameAlertMessage, SerializationConstructorMarker serializationConstructorMarker
   ) {
      super();
      if ((0 & mask) != 0) {
         PluginExceptionsKt.throwMissingFieldException(mask, 0, WebsocketNicknameAlertsSerializer.INSTANCE.getDescriptor());
      }

      if ((mask & 1) == 0) {
         this.nicknameAlerts = true;
      } else {
         this.nicknameAlerts = nicknameAlerts;
      }

      if ((mask & 2) == 0) {
         this.nicknameAlertsLobbies = false;
      } else {
         this.nicknameAlertsLobbies = nicknameAlertsLobbies;
      }

      if ((mask & 4) == 0) {
         this.nicknameAlertMessage = "Nicked player in {{location}}: {{player}} {{real_name}}";
      } else {
         this.nicknameAlertMessage = nicknameAlertMessage;
      }
   }

   public WebsocketNicknameAlerts() {
      this(false, false, null, 7, null);
   }
}
