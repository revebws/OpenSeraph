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
public final class WebsocketBlacklistAlerts {
   @NotNull
   public static final WebsocketBlacklistAlertsCompanion Companion = new WebsocketBlacklistAlertsCompanion(null);
   private final boolean blacklistAlerts;
   private final boolean onlyAlertOnVerifiedReports;
   private final boolean blacklistAlertsPlaySound;
   @NotNull
   private final String blacklistAlertsSound;
   private final boolean blacklistAlertsTeammates;
   private final boolean blacklistAlertsLobbies;
   @NotNull
   private final String blacklistAlertMessage;

   public WebsocketBlacklistAlerts(
      boolean blacklistAlerts,
      boolean onlyAlertOnVerifiedReports,
      boolean blacklistAlertsPlaySound,
      @NotNull String blacklistAlertsSound,
      boolean blacklistAlertsTeammates,
      boolean blacklistAlertsLobbies,
      @NotNull String blacklistAlertMessage
   ) {
      this.blacklistAlerts = blacklistAlerts;
      this.onlyAlertOnVerifiedReports = onlyAlertOnVerifiedReports;
      this.blacklistAlertsPlaySound = blacklistAlertsPlaySound;
      this.blacklistAlertsSound = blacklistAlertsSound;
      this.blacklistAlertsTeammates = blacklistAlertsTeammates;
      this.blacklistAlertsLobbies = blacklistAlertsLobbies;
      this.blacklistAlertMessage = blacklistAlertMessage;
   }

   public WebsocketBlacklistAlerts(
      boolean blacklistAlerts,
      boolean onlyAlertOnVerifiedReports,
      boolean blacklistAlertsPlaySound,
      String blacklistAlertsSound,
      boolean blacklistAlertsTeammates,
      boolean blacklistAlertsLobbies,
      String blacklistAlertMessage,
      int mask,
      DefaultConstructorMarker defaultConstructorMarker
   ) {
      this(
         (mask & 1) != 0 || blacklistAlerts,
         (mask & 2) != 0 || onlyAlertOnVerifiedReports,
         (mask & 4) == 0 && blacklistAlertsPlaySound,
         ((mask & 8) != 0) ? "note.pling" : blacklistAlertsSound,
         (mask & 16) != 0 || blacklistAlertsTeammates,
         (mask & 32) == 0 && blacklistAlertsLobbies,
         ((mask & 64) != 0) ? "{{player}}&r{{primary}}{{verified}} is &c&lblacklisted&r{{primary}} for {{accent}}{{type}}: {{reason}}&f ({{age}})" : blacklistAlertMessage
      );
   }

   public final boolean isBlacklistAlerts() {
      return this.blacklistAlerts;
   }

   public final boolean isOnlyAlertOnVerifiedReports() {
      return this.onlyAlertOnVerifiedReports;
   }

   public final boolean isBlacklistAlertsPlaySound() {
      return this.blacklistAlertsPlaySound;
   }

   @NotNull
   public final String getBlacklistAlertsSound() {
      return this.blacklistAlertsSound;
   }

   public final boolean isBlacklistAlertsTeammates() {
      return this.blacklistAlertsTeammates;
   }

   public final boolean isBlacklistAlertsLobbies() {
      return this.blacklistAlertsLobbies;
   }

   @NotNull
   public final String getBlacklistAlertMessage() {
      return this.blacklistAlertMessage;
   }

   public final boolean component1() {
      return this.blacklistAlerts;
   }

   public final boolean component2() {
      return this.onlyAlertOnVerifiedReports;
   }

   public final boolean component3() {
      return this.blacklistAlertsPlaySound;
   }

   @NotNull
   public final String component4() {
      return this.blacklistAlertsSound;
   }

   public final boolean component5() {
      return this.blacklistAlertsTeammates;
   }

   public final boolean component6() {
      return this.blacklistAlertsLobbies;
   }

   @NotNull
   public final String component7() {
      return this.blacklistAlertMessage;
   }

   @NotNull
   public final WebsocketBlacklistAlerts copy(
      boolean blacklistAlerts, boolean onlyAlertOnVerifiedReports, boolean blacklistAlertsPlaySound, @NotNull String blacklistAlertsSound, boolean blacklistAlertsTeammates, boolean blacklistAlertsLobbies, @NotNull String blacklistAlertMessage
   ) {
      return new WebsocketBlacklistAlerts(blacklistAlerts, onlyAlertOnVerifiedReports, blacklistAlertsPlaySound, blacklistAlertsSound, blacklistAlertsTeammates, blacklistAlertsLobbies, blacklistAlertMessage);
   }

   @NotNull
   @Override
   public String toString() {
      return "WebsocketBlacklistAlerts(blacklistAlerts="
         + this.blacklistAlerts
         + ", onlyAlertOnVerifiedReports="
         + this.onlyAlertOnVerifiedReports
         + ", blacklistAlertsPlaySound="
         + this.blacklistAlertsPlaySound
         + ", blacklistAlertsSound="
         + this.blacklistAlertsSound
         + ", blacklistAlertsTeammates="
         + this.blacklistAlertsTeammates
         + ", blacklistAlertsLobbies="
         + this.blacklistAlertsLobbies
         + ", blacklistAlertMessage="
         + this.blacklistAlertMessage
         + ')';
   }

   @Override
   public int hashCode() {
      int hash = Boolean.hashCode(this.blacklistAlerts);
      hash = hash * 31 + Boolean.hashCode(this.onlyAlertOnVerifiedReports);
      hash = hash * 31 + Boolean.hashCode(this.blacklistAlertsPlaySound);
      hash = hash * 31 + this.blacklistAlertsSound.hashCode();
      hash = hash * 31 + Boolean.hashCode(this.blacklistAlertsTeammates);
      hash = hash * 31 + Boolean.hashCode(this.blacklistAlertsLobbies);
      return hash * 31 + this.blacklistAlertMessage.hashCode();
   }

   @Override
   public boolean equals(@Nullable Object other) {
      if (this == other) {
         return true;
      } else if (!(other instanceof WebsocketBlacklistAlerts)) {
         return false;
      } else {
         WebsocketBlacklistAlerts websocketBlacklistAlerts = (WebsocketBlacklistAlerts)other;
         if (this.blacklistAlerts != websocketBlacklistAlerts.blacklistAlerts) {
            return false;
         } else if (this.onlyAlertOnVerifiedReports != websocketBlacklistAlerts.onlyAlertOnVerifiedReports) {
            return false;
         } else if (this.blacklistAlertsPlaySound != websocketBlacklistAlerts.blacklistAlertsPlaySound) {
            return false;
         } else if (!Intrinsics.areEqual(this.blacklistAlertsSound, websocketBlacklistAlerts.blacklistAlertsSound)) {
            return false;
         } else if (this.blacklistAlertsTeammates != websocketBlacklistAlerts.blacklistAlertsTeammates) {
            return false;
         } else {
            return this.blacklistAlertsLobbies == websocketBlacklistAlerts.blacklistAlertsLobbies && Intrinsics.areEqual(this.blacklistAlertMessage, websocketBlacklistAlerts.blacklistAlertMessage);
         }
      }
   }

   @JvmStatic
   public static final void writeSelf(WebsocketBlacklistAlerts websocketBlacklistAlerts, CompositeEncoder compositeEncoder, SerialDescriptor serialDescriptor) {
      if (compositeEncoder.shouldEncodeElementDefault(serialDescriptor, 0) || !websocketBlacklistAlerts.blacklistAlerts) {
         compositeEncoder.encodeBooleanElement(serialDescriptor, 0, websocketBlacklistAlerts.blacklistAlerts);
      }

      if (compositeEncoder.shouldEncodeElementDefault(serialDescriptor, 1) || !websocketBlacklistAlerts.onlyAlertOnVerifiedReports) {
         compositeEncoder.encodeBooleanElement(serialDescriptor, 1, websocketBlacklistAlerts.onlyAlertOnVerifiedReports);
      }

      if (compositeEncoder.shouldEncodeElementDefault(serialDescriptor, 2) || websocketBlacklistAlerts.blacklistAlertsPlaySound) {
         compositeEncoder.encodeBooleanElement(serialDescriptor, 2, websocketBlacklistAlerts.blacklistAlertsPlaySound);
      }

      if (compositeEncoder.shouldEncodeElementDefault(serialDescriptor, 3) || !Intrinsics.areEqual(websocketBlacklistAlerts.blacklistAlertsSound, "note.pling")) {
         compositeEncoder.encodeStringElement(serialDescriptor, 3, websocketBlacklistAlerts.blacklistAlertsSound);
      }

      if (compositeEncoder.shouldEncodeElementDefault(serialDescriptor, 4) || !websocketBlacklistAlerts.blacklistAlertsTeammates) {
         compositeEncoder.encodeBooleanElement(serialDescriptor, 4, websocketBlacklistAlerts.blacklistAlertsTeammates);
      }

      if (compositeEncoder.shouldEncodeElementDefault(serialDescriptor, 5) || websocketBlacklistAlerts.blacklistAlertsLobbies) {
         compositeEncoder.encodeBooleanElement(serialDescriptor, 5, websocketBlacklistAlerts.blacklistAlertsLobbies);
      }

      if (compositeEncoder.shouldEncodeElementDefault(serialDescriptor, 6) || !Intrinsics.areEqual(
            websocketBlacklistAlerts.blacklistAlertMessage,
            "{{player}}&r{{primary}}{{verified}} is &c&lblacklisted&r{{primary}} for {{accent}}{{type}}: {{reason}}&f ({{age}})"
         )) {
         compositeEncoder.encodeStringElement(serialDescriptor, 6, websocketBlacklistAlerts.blacklistAlertMessage);
      }
   }

   public WebsocketBlacklistAlerts(
      int mask,
      boolean blacklistAlerts,
      boolean onlyAlertOnVerifiedReports,
      boolean blacklistAlertsPlaySound,
      String blacklistAlertsSound,
      boolean blacklistAlertsTeammates,
      boolean blacklistAlertsLobbies,
      String blacklistAlertMessage,
      SerializationConstructorMarker serializationConstructorMarker
   ) {
      super();
      if ((0 & mask) != 0) {
         PluginExceptionsKt.throwMissingFieldException(mask, 0, WebsocketBlacklistAlertsSerializer.INSTANCE.getDescriptor());
      }

      if ((mask & 1) == 0) {
         this.blacklistAlerts = true;
      } else {
         this.blacklistAlerts = blacklistAlerts;
      }

      if ((mask & 2) == 0) {
         this.onlyAlertOnVerifiedReports = true;
      } else {
         this.onlyAlertOnVerifiedReports = onlyAlertOnVerifiedReports;
      }

      if ((mask & 4) == 0) {
         this.blacklistAlertsPlaySound = false;
      } else {
         this.blacklistAlertsPlaySound = blacklistAlertsPlaySound;
      }

      if ((mask & 8) == 0) {
         this.blacklistAlertsSound = "note.pling";
      } else {
         this.blacklistAlertsSound = blacklistAlertsSound;
      }

      if ((mask & 16) == 0) {
         this.blacklistAlertsTeammates = true;
      } else {
         this.blacklistAlertsTeammates = blacklistAlertsTeammates;
      }

      if ((mask & 32) == 0) {
         this.blacklistAlertsLobbies = false;
      } else {
         this.blacklistAlertsLobbies = blacklistAlertsLobbies;
      }

      if ((mask & 64) == 0) {
         this.blacklistAlertMessage = "{{player}}&r{{primary}}{{verified}} is &c&lblacklisted&r{{primary}} for {{accent}}{{type}}: {{reason}}&f ({{age}})";
      } else {
         this.blacklistAlertMessage = blacklistAlertMessage;
      }
   }

   public WebsocketBlacklistAlerts() {
      this(false, false, false, null, false, false, null, 127, null);
   }
}
