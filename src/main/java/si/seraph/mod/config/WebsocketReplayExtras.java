package si.seraph.mod.config;

import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.CompositeEncoder;
import kotlinx.serialization.internal.PluginExceptionsKt;
import kotlinx.serialization.internal.SerializationConstructorMarker;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Serializable
public final class WebsocketReplayExtras {
   @NotNull
   public static final WebsocketReplayExtrasCompanion Companion = new WebsocketReplayExtrasCompanion(null);
   private final boolean fixReplayAutocomplete;
   private final boolean addAutoWhoInReplay;
   private final boolean copyReplayLink;

   public WebsocketReplayExtras(boolean fixReplayAutocomplete, boolean addAutoWhoInReplay, boolean copyReplayLink) {
      this.fixReplayAutocomplete = fixReplayAutocomplete;
      this.addAutoWhoInReplay = addAutoWhoInReplay;
      this.copyReplayLink = copyReplayLink;
   }

   public WebsocketReplayExtras(boolean fixReplayAutocomplete, boolean addAutoWhoInReplay, boolean copyReplayLink, int mask, DefaultConstructorMarker defaultConstructorMarker) {
      this((mask & 1) == 0 && fixReplayAutocomplete, (mask & 2) != 0 || addAutoWhoInReplay, (mask & 4) == 0 && copyReplayLink);
   }

   public final boolean isFixReplayAutocomplete() {
      return this.fixReplayAutocomplete;
   }

   public final boolean isAddAutoWhoInReplay() {
      return this.addAutoWhoInReplay;
   }

   public final boolean isCopyReplayLink() {
      return this.copyReplayLink;
   }

   public final boolean component1() {
      return this.fixReplayAutocomplete;
   }

   public final boolean component2() {
      return this.addAutoWhoInReplay;
   }

   public final boolean component3() {
      return this.copyReplayLink;
   }

   @NotNull
   public final WebsocketReplayExtras copy(boolean fixReplayAutocomplete, boolean addAutoWhoInReplay, boolean copyReplayLink) {
      return new WebsocketReplayExtras(fixReplayAutocomplete, addAutoWhoInReplay, copyReplayLink);
   }

   @NotNull
   @Override
   public String toString() {
      return "WebsocketReplayExtras(fixReplayAutocomplete="
         + this.fixReplayAutocomplete
         + ", addAutoWhoInReplay="
         + this.addAutoWhoInReplay
         + ", copyReplayLink="
         + this.copyReplayLink
         + ')';
   }

   @Override
   public int hashCode() {
      int hash = Boolean.hashCode(this.fixReplayAutocomplete);
      hash = hash * 31 + Boolean.hashCode(this.addAutoWhoInReplay);
      return hash * 31 + Boolean.hashCode(this.copyReplayLink);
   }

   @Override
   public boolean equals(@Nullable Object other) {
      if (this == other) {
         return true;
      } else if (!(other instanceof WebsocketReplayExtras)) {
         return false;
      } else {
         WebsocketReplayExtras websocketReplayExtras = (WebsocketReplayExtras)other;
         if (this.fixReplayAutocomplete != websocketReplayExtras.fixReplayAutocomplete) {
            return false;
         } else {
            return this.addAutoWhoInReplay == websocketReplayExtras.addAutoWhoInReplay && this.copyReplayLink == websocketReplayExtras.copyReplayLink;
         }
      }
   }

   @JvmStatic
   public static final void writeSelf(WebsocketReplayExtras websocketReplayExtras, CompositeEncoder compositeEncoder, SerialDescriptor serialDescriptor) {
      if (compositeEncoder.shouldEncodeElementDefault(serialDescriptor, 0) || websocketReplayExtras.fixReplayAutocomplete) {
         compositeEncoder.encodeBooleanElement(serialDescriptor, 0, websocketReplayExtras.fixReplayAutocomplete);
      }

      if (compositeEncoder.shouldEncodeElementDefault(serialDescriptor, 1) || !websocketReplayExtras.addAutoWhoInReplay) {
         compositeEncoder.encodeBooleanElement(serialDescriptor, 1, websocketReplayExtras.addAutoWhoInReplay);
      }

      if (compositeEncoder.shouldEncodeElementDefault(serialDescriptor, 2) || websocketReplayExtras.copyReplayLink) {
         compositeEncoder.encodeBooleanElement(serialDescriptor, 2, websocketReplayExtras.copyReplayLink);
      }
   }

   public WebsocketReplayExtras(
      int mask, boolean fixReplayAutocomplete, boolean addAutoWhoInReplay, boolean copyReplayLink, SerializationConstructorMarker serializationConstructorMarker
   ) {
      super();
      if ((0 & mask) != 0) {
         PluginExceptionsKt.throwMissingFieldException(mask, 0, WebsocketReplayExtrasSerializer.INSTANCE.getDescriptor());
      }

      if ((mask & 1) == 0) {
         this.fixReplayAutocomplete = false;
      } else {
         this.fixReplayAutocomplete = fixReplayAutocomplete;
      }

      if ((mask & 2) == 0) {
         this.addAutoWhoInReplay = true;
      } else {
         this.addAutoWhoInReplay = addAutoWhoInReplay;
      }

      if ((mask & 4) == 0) {
         this.copyReplayLink = false;
      } else {
         this.copyReplayLink = copyReplayLink;
      }
   }

   public WebsocketReplayExtras() {
      this(false, false, false, 7, null);
   }
}
