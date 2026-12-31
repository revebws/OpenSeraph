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
public final class WebsocketAutotextEntry {
   @NotNull
   public static final WebsocketAutotextEntryCompanion Companion = new WebsocketAutotextEntryCompanion(null);
   @NotNull
   private final String alias;
   @NotNull
   private final String text;
   private final int keybind;

   public WebsocketAutotextEntry(@NotNull String alias, @NotNull String text, int keybind) {
      this.alias = alias;
      this.text = text;
      this.keybind = keybind;
   }

   public WebsocketAutotextEntry(String alias, String text, int keybind, int mask, DefaultConstructorMarker defaultConstructorMarker) {
      this(((mask & 1) != 0) ? "" : alias, ((mask & 2) != 0) ? "" : text, ((mask & 4) != 0) ? 0 : keybind);
   }

   @NotNull
   public final String getAlias() {
      return this.alias;
   }

   @NotNull
   public final String getText() {
      return this.text;
   }

   public final int getKeybind() {
      return this.keybind;
   }

   @NotNull
   public final String component1() {
      return this.alias;
   }

   @NotNull
   public final String component2() {
      return this.text;
   }

   public final int component3() {
      return this.keybind;
   }

   @NotNull
   public final WebsocketAutotextEntry copy(@NotNull String alias, @NotNull String text, int keybind) {
      return new WebsocketAutotextEntry(alias, text, keybind);
   }

   @NotNull
   @Override
   public String toString() {
      return "WebsocketAutotextEntry(alias=" + this.alias + ", text=" + this.text + ", keybind=" + this.keybind + ')';
   }

   @Override
   public int hashCode() {
      int hash = this.alias.hashCode();
      hash = hash * 31 + this.text.hashCode();
      return hash * 31 + Integer.hashCode(this.keybind);
   }

   @Override
   public boolean equals(@Nullable Object other) {
      if (this == other) {
         return true;
      } else if (!(other instanceof WebsocketAutotextEntry)) {
         return false;
      } else {
         WebsocketAutotextEntry websocketAutotextEntry = (WebsocketAutotextEntry)other;
         if (!Intrinsics.areEqual(this.alias, websocketAutotextEntry.alias)) {
            return false;
         } else {
            return Intrinsics.areEqual(this.text, websocketAutotextEntry.text) && this.keybind == websocketAutotextEntry.keybind;
         }
      }
   }

   @JvmStatic
   public static final void writeSelf(WebsocketAutotextEntry websocketAutotextEntry, CompositeEncoder compositeEncoder, SerialDescriptor serialDescriptor) {
      if (compositeEncoder.shouldEncodeElementDefault(serialDescriptor, 0) || !Intrinsics.areEqual(websocketAutotextEntry.alias, "")) {
         compositeEncoder.encodeStringElement(serialDescriptor, 0, websocketAutotextEntry.alias);
      }

      if (compositeEncoder.shouldEncodeElementDefault(serialDescriptor, 1) || !Intrinsics.areEqual(websocketAutotextEntry.text, "")) {
         compositeEncoder.encodeStringElement(serialDescriptor, 1, websocketAutotextEntry.text);
      }

      if (compositeEncoder.shouldEncodeElementDefault(serialDescriptor, 2) || websocketAutotextEntry.keybind != 0) {
         compositeEncoder.encodeIntElement(serialDescriptor, 2, websocketAutotextEntry.keybind);
      }
   }

   public WebsocketAutotextEntry(int mask, String alias, String text, int keybind, SerializationConstructorMarker serializationConstructorMarker) {
      super();
      if ((0 & mask) != 0) {
         PluginExceptionsKt.throwMissingFieldException(mask, 0, WebsocketAutotextEntrySerializer.INSTANCE.getDescriptor());
      }

      if ((mask & 1) == 0) {
         this.alias = "";
      } else {
         this.alias = alias;
      }

      if ((mask & 2) == 0) {
         this.text = "";
      } else {
         this.text = text;
      }

      if ((mask & 4) == 0) {
         this.keybind = 0;
      } else {
         this.keybind = keybind;
      }
   }

   public WebsocketAutotextEntry() {
      this(null, null, 0, 7, null);
   }
}
