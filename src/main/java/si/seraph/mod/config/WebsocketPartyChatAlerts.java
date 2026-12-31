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
public final class WebsocketPartyChatAlerts {
   @NotNull
   public static final WebsocketPartyChatAlertsCompanion Companion = new WebsocketPartyChatAlertsCompanion(null);
   private final boolean alertsInPartyChat;
   @NotNull
   private final String partyChatCommand;
   private final int partyChatIntervalSeconds;
   private final int partyChatQueueLimit;

   public WebsocketPartyChatAlerts(boolean alertsInPartyChat, @NotNull String partyChatCommand, int partyChatIntervalSeconds, int partyChatQueueLimit) {
      this.alertsInPartyChat = alertsInPartyChat;
      this.partyChatCommand = partyChatCommand;
      this.partyChatIntervalSeconds = partyChatIntervalSeconds;
      this.partyChatQueueLimit = partyChatQueueLimit;
   }

   public WebsocketPartyChatAlerts(boolean alertsInPartyChat, String partyChatCommand, int partyChatIntervalSeconds, int partyChatQueueLimit, int mask, DefaultConstructorMarker defaultConstructorMarker) {
      this((mask & 1) == 0 && alertsInPartyChat, ((mask & 2) != 0) ? "/pc" : partyChatCommand, ((mask & 4) != 0) ? 2 : partyChatIntervalSeconds, ((mask & 8) != 0) ? 5 : partyChatQueueLimit);
   }

   public final boolean isAlertsInPartyChat() {
      return this.alertsInPartyChat;
   }

   @NotNull
   public final String getPartyChatCommand() {
      return this.partyChatCommand;
   }

   public final int getPartyChatIntervalSeconds() {
      return this.partyChatIntervalSeconds;
   }

   public final int getPartyChatQueueLimit() {
      return this.partyChatQueueLimit;
   }

   public final boolean component1() {
      return this.alertsInPartyChat;
   }

   @NotNull
   public final String component2() {
      return this.partyChatCommand;
   }

   public final int component3() {
      return this.partyChatIntervalSeconds;
   }

   public final int component4() {
      return this.partyChatQueueLimit;
   }

   @NotNull
   public final WebsocketPartyChatAlerts copy(boolean alertsInPartyChat, @NotNull String partyChatCommand, int partyChatIntervalSeconds, int partyChatQueueLimit) {
      return new WebsocketPartyChatAlerts(alertsInPartyChat, partyChatCommand, partyChatIntervalSeconds, partyChatQueueLimit);
   }

   @NotNull
   @Override
   public String toString() {
      return "WebsocketPartyChatAlerts(alertsInPartyChat="
         + this.alertsInPartyChat
         + ", partyChatCommand="
         + this.partyChatCommand
         + ", partyChatIntervalSeconds="
         + this.partyChatIntervalSeconds
         + ", partyChatQueueLimit="
         + this.partyChatQueueLimit
         + ')';
   }

   @Override
   public int hashCode() {
      int hash = Boolean.hashCode(this.alertsInPartyChat);
      hash = hash * 31 + this.partyChatCommand.hashCode();
      hash = hash * 31 + Integer.hashCode(this.partyChatIntervalSeconds);
      return hash * 31 + Integer.hashCode(this.partyChatQueueLimit);
   }

   @Override
   public boolean equals(@Nullable Object other) {
      if (this == other) {
         return true;
      } else if (!(other instanceof WebsocketPartyChatAlerts)) {
         return false;
      } else {
         WebsocketPartyChatAlerts websocketPartyChatAlerts = (WebsocketPartyChatAlerts)other;
         if (this.alertsInPartyChat != websocketPartyChatAlerts.alertsInPartyChat) {
            return false;
         } else if (!Intrinsics.areEqual(this.partyChatCommand, websocketPartyChatAlerts.partyChatCommand)) {
            return false;
         } else {
            return this.partyChatIntervalSeconds == websocketPartyChatAlerts.partyChatIntervalSeconds && this.partyChatQueueLimit == websocketPartyChatAlerts.partyChatQueueLimit;
         }
      }
   }

   @JvmStatic
   public static final void writeSelf(WebsocketPartyChatAlerts websocketPartyChatAlerts, CompositeEncoder compositeEncoder, SerialDescriptor serialDescriptor) {
      if (compositeEncoder.shouldEncodeElementDefault(serialDescriptor, 0) || websocketPartyChatAlerts.alertsInPartyChat) {
         compositeEncoder.encodeBooleanElement(serialDescriptor, 0, websocketPartyChatAlerts.alertsInPartyChat);
      }

      if (compositeEncoder.shouldEncodeElementDefault(serialDescriptor, 1) || !Intrinsics.areEqual(websocketPartyChatAlerts.partyChatCommand, "/pc")) {
         compositeEncoder.encodeStringElement(serialDescriptor, 1, websocketPartyChatAlerts.partyChatCommand);
      }

      if (compositeEncoder.shouldEncodeElementDefault(serialDescriptor, 2) || websocketPartyChatAlerts.partyChatIntervalSeconds != 2) {
         compositeEncoder.encodeIntElement(serialDescriptor, 2, websocketPartyChatAlerts.partyChatIntervalSeconds);
      }

      if (compositeEncoder.shouldEncodeElementDefault(serialDescriptor, 3) || websocketPartyChatAlerts.partyChatQueueLimit != 5) {
         compositeEncoder.encodeIntElement(serialDescriptor, 3, websocketPartyChatAlerts.partyChatQueueLimit);
      }
   }

   public WebsocketPartyChatAlerts(
      int mask,
      boolean alertsInPartyChat,
      String partyChatCommand,
      int partyChatIntervalSeconds,
      int partyChatQueueLimit,
      SerializationConstructorMarker serializationConstructorMarker
   ) {
      super();
      if ((0 & mask) != 0) {
         PluginExceptionsKt.throwMissingFieldException(mask, 0, WebsocketPartyChatAlertsSerializer.INSTANCE.getDescriptor());
      }

      if ((mask & 1) == 0) {
         this.alertsInPartyChat = false;
      } else {
         this.alertsInPartyChat = alertsInPartyChat;
      }

      if ((mask & 2) == 0) {
         this.partyChatCommand = "/pc";
      } else {
         this.partyChatCommand = partyChatCommand;
      }

      if ((mask & 4) == 0) {
         this.partyChatIntervalSeconds = 2;
      } else {
         this.partyChatIntervalSeconds = partyChatIntervalSeconds;
      }

      if ((mask & 8) == 0) {
         this.partyChatQueueLimit = 5;
      } else {
         this.partyChatQueueLimit = partyChatQueueLimit;
      }
   }

   public WebsocketPartyChatAlerts() {
      this(false, null, 0, 0, 15, null);
   }
}
