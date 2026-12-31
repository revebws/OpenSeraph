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
public final class WebsocketTags {
   @NotNull
   public static final WebsocketTagsCompanion Companion = new WebsocketTagsCompanion(null);
   @NotNull
   private final WebsocketTagDisplay display;
   @NotNull
   private final WebsocketBlacklistAlerts blacklist;
   @NotNull
   private final WebsocketNicknameAlerts nickname;
   @NotNull
   private final WebsocketPartyChatAlerts party;

   public WebsocketTags(
      @NotNull WebsocketTagDisplay display,
      @NotNull WebsocketBlacklistAlerts blacklist,
      @NotNull WebsocketNicknameAlerts nickname,
      @NotNull WebsocketPartyChatAlerts party
   ) {
      this.display = display;
      this.blacklist = blacklist;
      this.nickname = nickname;
      this.party = party;
   }

   public WebsocketTags(
      WebsocketTagDisplay websocketTagDisplay,
      WebsocketBlacklistAlerts websocketBlacklistAlerts,
      WebsocketNicknameAlerts websocketNicknameAlerts,
      WebsocketPartyChatAlerts websocketPartyChatAlerts,
      int mask,
      DefaultConstructorMarker defaultConstructorMarker
   ) {
      this(
         ((mask & 1) != 0) ? new WebsocketTagDisplay(false, 1, null) : websocketTagDisplay,
         ((mask & 2) != 0) ? new WebsocketBlacklistAlerts(false, false, false, null, false, false, null, 127, null) : websocketBlacklistAlerts,
         ((mask & 4) != 0) ? new WebsocketNicknameAlerts(false, false, null, 7, null) : websocketNicknameAlerts,
         ((mask & 8) != 0) ? new WebsocketPartyChatAlerts(false, null, 0, 0, 15, null) : websocketPartyChatAlerts
      );
   }

   @NotNull
   public final WebsocketTagDisplay getDisplay() {
      return this.display;
   }

   @NotNull
   public final WebsocketBlacklistAlerts getBlacklist() {
      return this.blacklist;
   }

   @NotNull
   public final WebsocketNicknameAlerts getNickname() {
      return this.nickname;
   }

   @NotNull
   public final WebsocketPartyChatAlerts getParty() {
      return this.party;
   }

   @NotNull
   public final WebsocketTagDisplay component1() {
      return this.display;
   }

   @NotNull
   public final WebsocketBlacklistAlerts component2() {
      return this.blacklist;
   }

   @NotNull
   public final WebsocketNicknameAlerts component3() {
      return this.nickname;
   }

   @NotNull
   public final WebsocketPartyChatAlerts component4() {
      return this.party;
   }

   @NotNull
   public final WebsocketTags copy(
      @NotNull WebsocketTagDisplay display,
      @NotNull WebsocketBlacklistAlerts blacklist,
      @NotNull WebsocketNicknameAlerts nickname,
      @NotNull WebsocketPartyChatAlerts party
   ) {
      return new WebsocketTags(display, blacklist, nickname, party);
   }

   @NotNull
   @Override
   public String toString() {
      return "WebsocketTags(display=" + this.display + ", blacklist=" + this.blacklist + ", nickname=" + this.nickname + ", party=" + this.party + ')';
   }

   @Override
   public int hashCode() {
      int hash = this.display.hashCode();
      hash = hash * 31 + this.blacklist.hashCode();
      hash = hash * 31 + this.nickname.hashCode();
      return hash * 31 + this.party.hashCode();
   }

   @Override
   public boolean equals(@Nullable Object other) {
      if (this == other) {
         return true;
      } else if (!(other instanceof WebsocketTags)) {
         return false;
      } else {
         WebsocketTags websocketTags = (WebsocketTags)other;
         if (!Intrinsics.areEqual(this.display, websocketTags.display)) {
            return false;
         } else if (!Intrinsics.areEqual(this.blacklist, websocketTags.blacklist)) {
            return false;
         } else {
            return Intrinsics.areEqual(this.nickname, websocketTags.nickname) && Intrinsics.areEqual(this.party, websocketTags.party);
         }
      }
   }

   @JvmStatic
   public static final void writeSelf(WebsocketTags websocketTags, CompositeEncoder compositeEncoder, SerialDescriptor serialDescriptor) {
      if (compositeEncoder.shouldEncodeElementDefault(serialDescriptor, 0) || !Intrinsics.areEqual(websocketTags.display, new WebsocketTagDisplay(false, 1, null))) {
         compositeEncoder.encodeSerializableElement(serialDescriptor, 0, WebsocketTagDisplaySerializer.INSTANCE, websocketTags.display);
      }

      if (compositeEncoder.shouldEncodeElementDefault(serialDescriptor, 1) || !Intrinsics.areEqual(websocketTags.blacklist, new WebsocketBlacklistAlerts(false, false, false, null, false, false, null, 127, null))) {
         compositeEncoder.encodeSerializableElement(serialDescriptor, 1, WebsocketBlacklistAlertsSerializer.INSTANCE, websocketTags.blacklist);
      }

      if (compositeEncoder.shouldEncodeElementDefault(serialDescriptor, 2) || !Intrinsics.areEqual(websocketTags.nickname, new WebsocketNicknameAlerts(false, false, null, 7, null))) {
         compositeEncoder.encodeSerializableElement(serialDescriptor, 2, WebsocketNicknameAlertsSerializer.INSTANCE, websocketTags.nickname);
      }

      if (compositeEncoder.shouldEncodeElementDefault(serialDescriptor, 3) || !Intrinsics.areEqual(websocketTags.party, new WebsocketPartyChatAlerts(false, null, 0, 0, 15, null))) {
         compositeEncoder.encodeSerializableElement(serialDescriptor, 3, WebsocketPartyChatAlertsSerializer.INSTANCE, websocketTags.party);
      }
   }

   public WebsocketTags(
      int mask,
      WebsocketTagDisplay display,
      WebsocketBlacklistAlerts blacklist,
      WebsocketNicknameAlerts nickname,
      WebsocketPartyChatAlerts party,
      SerializationConstructorMarker serializationConstructorMarker
   ) {
      super();
      if ((0 & mask) != 0) {
         PluginExceptionsKt.throwMissingFieldException(mask, 0, WebsocketTagsSerializer.INSTANCE.getDescriptor());
      }

      if ((mask & 1) == 0) {
         this.display = new WebsocketTagDisplay(false, 1, null);
      } else {
         this.display = display;
      }

      if ((mask & 2) == 0) {
         this.blacklist = new WebsocketBlacklistAlerts(false, false, false, null, false, false, null, 127, null);
      } else {
         this.blacklist = blacklist;
      }

      if ((mask & 4) == 0) {
         this.nickname = new WebsocketNicknameAlerts(false, false, null, 7, null);
      } else {
         this.nickname = nickname;
      }

      if ((mask & 8) == 0) {
         this.party = new WebsocketPartyChatAlerts(false, null, 0, 0, 15, null);
      } else {
         this.party = party;
      }
   }

   public WebsocketTags() {
      this(null, null, null, null, 15, null);
   }
}
