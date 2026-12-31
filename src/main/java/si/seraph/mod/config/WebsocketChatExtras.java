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
public final class WebsocketChatExtras {
   @NotNull
   public static final WebsocketChatExtrasCompanion Companion = new WebsocketChatExtrasCompanion(null);
   @NotNull
   private final String chatPrefix;
   private final boolean cleanChat;
   private final boolean autoWho;
   private final boolean randomizedAutoGg;

   public WebsocketChatExtras(@NotNull String chatPrefix, boolean cleanChat, boolean autoWho, boolean randomizedAutoGg) {
      this.chatPrefix = chatPrefix;
      this.cleanChat = cleanChat;
      this.autoWho = autoWho;
      this.randomizedAutoGg = randomizedAutoGg;
   }

   public WebsocketChatExtras(String chatPrefix, boolean cleanChat, boolean autoWho, boolean randomizedAutoGg, int mask, DefaultConstructorMarker defaultConstructorMarker) {
      this(
         ((mask & 1) != 0) ? "{{primary}}[{{accent}}S{{primary}}] " : chatPrefix,
         (mask & 2) == 0 && cleanChat,
         (mask & 4) != 0 || autoWho,
         ((mask & 8) != 0 || randomizedAutoGg)
      );
   }

   @NotNull
   public final String getChatPrefix() {
      return this.chatPrefix;
   }

   public final boolean isCleanChat() {
      return this.cleanChat;
   }

   public final boolean isAutoWho() {
      return this.autoWho;
   }

   public final boolean isRandomizedAutoGg() {
      return this.randomizedAutoGg;
   }

   @NotNull
   public final String component1() {
      return this.chatPrefix;
   }

   public final boolean component2() {
      return this.cleanChat;
   }

   public final boolean component3() {
      return this.autoWho;
   }

   public final boolean component4() {
      return this.randomizedAutoGg;
   }

   @NotNull
   public final WebsocketChatExtras copy(@NotNull String chatPrefix, boolean cleanChat, boolean autoWho, boolean randomizedAutoGg) {
      return new WebsocketChatExtras(chatPrefix, cleanChat, autoWho, randomizedAutoGg);
   }

   @NotNull
   @Override
   public String toString() {
      return "WebsocketChatExtras(chatPrefix="
         + this.chatPrefix
         + ", cleanChat="
         + this.cleanChat
         + ", autoWho="
         + this.autoWho
         + ", randomizedAutoGg="
         + this.randomizedAutoGg
         + ')';
   }

   @Override
   public int hashCode() {
      int hash = this.chatPrefix.hashCode();
      hash = hash * 31 + Boolean.hashCode(this.cleanChat);
      hash = hash * 31 + Boolean.hashCode(this.autoWho);
      return hash * 31 + Boolean.hashCode(this.randomizedAutoGg);
   }

   @Override
   public boolean equals(@Nullable Object other) {
      if (this == other) {
         return true;
      } else if (!(other instanceof WebsocketChatExtras)) {
         return false;
      } else {
         WebsocketChatExtras websocketChatExtras = (WebsocketChatExtras)other;
         if (!Intrinsics.areEqual(this.chatPrefix, websocketChatExtras.chatPrefix)) {
            return false;
         } else if (this.cleanChat != websocketChatExtras.cleanChat) {
            return false;
         } else {
            return this.autoWho == websocketChatExtras.autoWho && this.randomizedAutoGg == websocketChatExtras.randomizedAutoGg;
         }
      }
   }

   @JvmStatic
   public static final void writeSelf(WebsocketChatExtras websocketChatExtras, CompositeEncoder compositeEncoder, SerialDescriptor serialDescriptor) {
      if (compositeEncoder.shouldEncodeElementDefault(serialDescriptor, 0) || !Intrinsics.areEqual(websocketChatExtras.chatPrefix, "{{primary}}[{{accent}}S{{primary}}] ")) {
         compositeEncoder.encodeStringElement(serialDescriptor, 0, websocketChatExtras.chatPrefix);
      }

      if (compositeEncoder.shouldEncodeElementDefault(serialDescriptor, 1) || websocketChatExtras.cleanChat) {
         compositeEncoder.encodeBooleanElement(serialDescriptor, 1, websocketChatExtras.cleanChat);
      }

      if (compositeEncoder.shouldEncodeElementDefault(serialDescriptor, 2) || !websocketChatExtras.autoWho) {
         compositeEncoder.encodeBooleanElement(serialDescriptor, 2, websocketChatExtras.autoWho);
      }

      if (compositeEncoder.shouldEncodeElementDefault(serialDescriptor, 3) || !websocketChatExtras.randomizedAutoGg) {
         compositeEncoder.encodeBooleanElement(serialDescriptor, 3, websocketChatExtras.randomizedAutoGg);
      }
   }

   public WebsocketChatExtras(
      int mask, String chatPrefix, boolean cleanChat, boolean autoWho, boolean randomizedAutoGg, SerializationConstructorMarker serializationConstructorMarker
   ) {
      super();
      if ((0 & mask) != 0) {
         PluginExceptionsKt.throwMissingFieldException(mask, 0, WebsocketChatExtrasSerializer.INSTANCE.getDescriptor());
      }

      if ((mask & 1) == 0) {
         this.chatPrefix = "{{primary}}[{{accent}}S{{primary}}] ";
      } else {
         this.chatPrefix = chatPrefix;
      }

      if ((mask & 2) == 0) {
         this.cleanChat = false;
      } else {
         this.cleanChat = cleanChat;
      }

      if ((mask & 4) == 0) {
         this.autoWho = true;
      } else {
         this.autoWho = autoWho;
      }

      if ((mask & 8) == 0) {
         this.randomizedAutoGg = true;
      } else {
         this.randomizedAutoGg = randomizedAutoGg;
      }
   }

   public WebsocketChatExtras() {
      this(null, false, false, false, 15, null);
   }
}
