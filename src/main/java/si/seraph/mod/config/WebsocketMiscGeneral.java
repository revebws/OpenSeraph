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
public final class WebsocketMiscGeneral {
   @NotNull
   public static final WebsocketMiscGeneralCompanion Companion = new WebsocketMiscGeneralCompanion(null);
   @NotNull
   private final WebsocketKeybinds keybinds;
   @NotNull
   private final WebsocketAutotext autotext;
   @NotNull
   private final WebsocketReminders reminders;
   @NotNull
   private final WebsocketBedwarsExtras bedwars;
   @NotNull
   private final WebsocketChatExtras chat;
   @NotNull
   private final WebsocketReplayExtras replay;
   @NotNull
   private final WebsocketHttpServer httpServer;
   @NotNull
   private final WebsocketClientExtras client;

   public WebsocketMiscGeneral(
      @NotNull WebsocketKeybinds keybinds,
      @NotNull WebsocketAutotext autotext,
      @NotNull WebsocketReminders reminders,
      @NotNull WebsocketBedwarsExtras bedwars,
      @NotNull WebsocketChatExtras chat,
      @NotNull WebsocketReplayExtras replay,
      @NotNull WebsocketHttpServer httpServer,
      @NotNull WebsocketClientExtras client
   ) {
      this.keybinds = keybinds;
      this.autotext = autotext;
      this.reminders = reminders;
      this.bedwars = bedwars;
      this.chat = chat;
      this.replay = replay;
      this.httpServer = httpServer;
      this.client = client;
   }

   public WebsocketMiscGeneral(
      WebsocketKeybinds websocketKeybinds,
      WebsocketAutotext websocketAutotext,
      WebsocketReminders websocketReminders,
      WebsocketBedwarsExtras websocketBedwarsExtras,
      WebsocketChatExtras websocketChatExtras,
      WebsocketReplayExtras websocketReplayExtras,
      WebsocketHttpServer websocketHttpServer,
      WebsocketClientExtras websocketClientExtras,
      int mask,
      DefaultConstructorMarker defaultConstructorMarker
   ) {
      this(
         ((mask & 1) != 0) ? new WebsocketKeybinds(0, 0, 0, 0, 0, 31, (DefaultConstructorMarker)null) : websocketKeybinds,
         ((mask & 2) != 0) ? new WebsocketAutotext(false, false, null, 7, null) : websocketAutotext,
         ((mask & 4) != 0) ? new WebsocketReminders(false, null, null, false, 0, false, 0, 127, null) : websocketReminders,
         ((mask & 8) != 0) ? new WebsocketBedwarsExtras(false, false, false, false, false, 31, null) : websocketBedwarsExtras,
         ((mask & 16) != 0) ? new WebsocketChatExtras(null, false, false, false, 15, null) : websocketChatExtras,
         ((mask & 32) != 0) ? new WebsocketReplayExtras(false, false, false, 7, null) : websocketReplayExtras,
         ((mask & 64) != 0) ? new WebsocketHttpServer(false, 0, false, false, 15, null) : websocketHttpServer,
         ((mask & 128) != 0) ? new WebsocketClientExtras(false, false, false, false, false, false, false, false, 255, null) : websocketClientExtras
      );
   }

   @NotNull
   public final WebsocketKeybinds getKeybinds() {
      return this.keybinds;
   }

   @NotNull
   public final WebsocketAutotext getAutotext() {
      return this.autotext;
   }

   @NotNull
   public final WebsocketReminders getReminders() {
      return this.reminders;
   }

   @NotNull
   public final WebsocketBedwarsExtras getBedwars() {
      return this.bedwars;
   }

   @NotNull
   public final WebsocketChatExtras getChat() {
      return this.chat;
   }

   @NotNull
   public final WebsocketReplayExtras getReplay() {
      return this.replay;
   }

   @NotNull
   public final WebsocketHttpServer getHttpServer() {
      return this.httpServer;
   }

   @NotNull
   public final WebsocketClientExtras getClient() {
      return this.client;
   }

   @NotNull
   public final WebsocketKeybinds component1() {
      return this.keybinds;
   }

   @NotNull
   public final WebsocketAutotext component2() {
      return this.autotext;
   }

   @NotNull
   public final WebsocketReminders component3() {
      return this.reminders;
   }

   @NotNull
   public final WebsocketBedwarsExtras component4() {
      return this.bedwars;
   }

   @NotNull
   public final WebsocketChatExtras component5() {
      return this.chat;
   }

   @NotNull
   public final WebsocketReplayExtras component6() {
      return this.replay;
   }

   @NotNull
   public final WebsocketHttpServer component7() {
      return this.httpServer;
   }

   @NotNull
   public final WebsocketClientExtras component8() {
      return this.client;
   }

   @NotNull
   public final WebsocketMiscGeneral copy(
      @NotNull WebsocketKeybinds keybinds,
      @NotNull WebsocketAutotext autotext,
      @NotNull WebsocketReminders reminders,
      @NotNull WebsocketBedwarsExtras bedwars,
      @NotNull WebsocketChatExtras chat,
      @NotNull WebsocketReplayExtras replay,
      @NotNull WebsocketHttpServer httpServer,
      @NotNull WebsocketClientExtras client
   ) {
      return new WebsocketMiscGeneral(keybinds, autotext, reminders, bedwars, chat, replay, httpServer, client);
   }

   @NotNull
   @Override
   public String toString() {
      return "WebsocketMiscGeneral(keybinds="
         + this.keybinds
         + ", autotext="
         + this.autotext
         + ", reminders="
         + this.reminders
         + ", bedwars="
         + this.bedwars
         + ", chat="
         + this.chat
         + ", replay="
         + this.replay
         + ", httpServer="
         + this.httpServer
         + ", client="
         + this.client
         + ')';
   }

   @Override
   public int hashCode() {
      int hash = this.keybinds.hashCode();
      hash = hash * 31 + this.autotext.hashCode();
      hash = hash * 31 + this.reminders.hashCode();
      hash = hash * 31 + this.bedwars.hashCode();
      hash = hash * 31 + this.chat.hashCode();
      hash = hash * 31 + this.replay.hashCode();
      hash = hash * 31 + this.httpServer.hashCode();
      return hash * 31 + this.client.hashCode();
   }

   @Override
   public boolean equals(@Nullable Object other) {
      if (this == other) {
         return true;
      } else if (!(other instanceof WebsocketMiscGeneral)) {
         return false;
      } else {
         WebsocketMiscGeneral websocketMiscGeneral = (WebsocketMiscGeneral)other;
         if (!Intrinsics.areEqual(this.keybinds, websocketMiscGeneral.keybinds)) {
            return false;
         } else if (!Intrinsics.areEqual(this.autotext, websocketMiscGeneral.autotext)) {
            return false;
         } else if (!Intrinsics.areEqual(this.reminders, websocketMiscGeneral.reminders)) {
            return false;
         } else if (!Intrinsics.areEqual(this.bedwars, websocketMiscGeneral.bedwars)) {
            return false;
         } else if (!Intrinsics.areEqual(this.chat, websocketMiscGeneral.chat)) {
            return false;
         } else if (!Intrinsics.areEqual(this.replay, websocketMiscGeneral.replay)) {
            return false;
         } else {
            return Intrinsics.areEqual(this.httpServer, websocketMiscGeneral.httpServer) && Intrinsics.areEqual(this.client, websocketMiscGeneral.client);
         }
      }
   }

   @JvmStatic
   public static final void writeSelf(WebsocketMiscGeneral websocketMiscGeneral, CompositeEncoder compositeEncoder, SerialDescriptor serialDescriptor) {
      if (compositeEncoder.shouldEncodeElementDefault(serialDescriptor, 0) || !Intrinsics.areEqual(websocketMiscGeneral.keybinds, new WebsocketKeybinds(0, 0, 0, 0, 0, 31, (DefaultConstructorMarker)null))) {
         compositeEncoder.encodeSerializableElement(serialDescriptor, 0, WebsocketKeybindsSerializer.INSTANCE, websocketMiscGeneral.keybinds);
      }

      if (compositeEncoder.shouldEncodeElementDefault(serialDescriptor, 1) || !Intrinsics.areEqual(websocketMiscGeneral.autotext, new WebsocketAutotext(false, false, null, 7, null))) {
         compositeEncoder.encodeSerializableElement(serialDescriptor, 1, WebsocketAutotextSerializer.INSTANCE, websocketMiscGeneral.autotext);
      }

      if (compositeEncoder.shouldEncodeElementDefault(serialDescriptor, 2) || !Intrinsics.areEqual(websocketMiscGeneral.reminders, new WebsocketReminders(false, null, null, false, 0, false, 0, 127, null))) {
         compositeEncoder.encodeSerializableElement(serialDescriptor, 2, WebsocketRemindersSerializer.INSTANCE, websocketMiscGeneral.reminders);
      }

      if (compositeEncoder.shouldEncodeElementDefault(serialDescriptor, 3) || !Intrinsics.areEqual(websocketMiscGeneral.bedwars, new WebsocketBedwarsExtras(false, false, false, false, false, 31, null))) {
         compositeEncoder.encodeSerializableElement(serialDescriptor, 3, WebsocketBedwarsExtrasSerializer.INSTANCE, websocketMiscGeneral.bedwars);
      }

      if (compositeEncoder.shouldEncodeElementDefault(serialDescriptor, 4) || !Intrinsics.areEqual(websocketMiscGeneral.chat, new WebsocketChatExtras(null, false, false, false, 15, null))) {
         compositeEncoder.encodeSerializableElement(serialDescriptor, 4, WebsocketChatExtrasSerializer.INSTANCE, websocketMiscGeneral.chat);
      }

      if (compositeEncoder.shouldEncodeElementDefault(serialDescriptor, 5) || !Intrinsics.areEqual(websocketMiscGeneral.replay, new WebsocketReplayExtras(false, false, false, 7, null))) {
         compositeEncoder.encodeSerializableElement(serialDescriptor, 5, WebsocketReplayExtrasSerializer.INSTANCE, websocketMiscGeneral.replay);
      }

      if (compositeEncoder.shouldEncodeElementDefault(serialDescriptor, 6) || !Intrinsics.areEqual(websocketMiscGeneral.httpServer, new WebsocketHttpServer(false, 0, false, false, 15, null))) {
         compositeEncoder.encodeSerializableElement(serialDescriptor, 6, WebsocketHttpServerSerializer.INSTANCE, websocketMiscGeneral.httpServer);
      }

      if (compositeEncoder.shouldEncodeElementDefault(serialDescriptor, 7) || !Intrinsics.areEqual(websocketMiscGeneral.client, new WebsocketClientExtras(false, false, false, false, false, false, false, false, 255, null))) {
         compositeEncoder.encodeSerializableElement(serialDescriptor, 7, WebsocketClientExtrasSerializer.INSTANCE, websocketMiscGeneral.client);
      }
   }

   public WebsocketMiscGeneral(
      int mask,
      WebsocketKeybinds keybinds,
      WebsocketAutotext autotext,
      WebsocketReminders reminders,
      WebsocketBedwarsExtras bedwars,
      WebsocketChatExtras chat,
      WebsocketReplayExtras replay,
      WebsocketHttpServer httpServer,
      WebsocketClientExtras client,
      SerializationConstructorMarker serializationConstructorMarker
   ) {
      super();
      if ((0 & mask) != 0) {
         PluginExceptionsKt.throwMissingFieldException(mask, 0, WebsocketMiscGeneralSerializer.INSTANCE.getDescriptor());
      }

      if ((mask & 1) == 0) {
         this.keybinds = new WebsocketKeybinds(0, 0, 0, 0, 0, 31, (DefaultConstructorMarker)null);
      } else {
         this.keybinds = keybinds;
      }

      if ((mask & 2) == 0) {
         this.autotext = new WebsocketAutotext(false, false, null, 7, null);
      } else {
         this.autotext = autotext;
      }

      if ((mask & 4) == 0) {
         this.reminders = new WebsocketReminders(false, null, null, false, 0, false, 0, 127, null);
      } else {
         this.reminders = reminders;
      }

      if ((mask & 8) == 0) {
         this.bedwars = new WebsocketBedwarsExtras(false, false, false, false, false, 31, null);
      } else {
         this.bedwars = bedwars;
      }

      if ((mask & 16) == 0) {
         this.chat = new WebsocketChatExtras(null, false, false, false, 15, null);
      } else {
         this.chat = chat;
      }

      if ((mask & 32) == 0) {
         this.replay = new WebsocketReplayExtras(false, false, false, 7, null);
      } else {
         this.replay = replay;
      }

      if ((mask & 64) == 0) {
         this.httpServer = new WebsocketHttpServer(false, 0, false, false, 15, null);
      } else {
         this.httpServer = httpServer;
      }

      if ((mask & 128) == 0) {
         this.client = new WebsocketClientExtras(false, false, false, false, false, false, false, false, 255, null);
      } else {
         this.client = client;
      }
   }

   public WebsocketMiscGeneral() {
      this(null, null, null, null, null, null, null, null, 255, null);
   }
}
