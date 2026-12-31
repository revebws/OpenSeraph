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
public final class WebsocketOverlayTimers {
   @NotNull
   public static final WebsocketOverlayTimersCompanion Companion = new WebsocketOverlayTimersCompanion(null);
   private final boolean showTimers;
   private final boolean compactTimers;

   public WebsocketOverlayTimers(boolean showTimers, boolean compactTimers) {
      this.showTimers = showTimers;
      this.compactTimers = compactTimers;
   }

   public WebsocketOverlayTimers(boolean showTimers, boolean compactTimers, int mask, DefaultConstructorMarker defaultConstructorMarker) {
      this((mask & 1) != 0 || showTimers, (mask & 2) == 0 && compactTimers);
   }

   public final boolean isShowTimers() {
      return this.showTimers;
   }

   public final boolean isCompactTimers() {
      return this.compactTimers;
   }

   public final boolean component1() {
      return this.showTimers;
   }

   public final boolean component2() {
      return this.compactTimers;
   }

   @NotNull
   public final WebsocketOverlayTimers copy(boolean showTimers, boolean compactTimers) {
      return new WebsocketOverlayTimers(showTimers, compactTimers);
   }

   @NotNull
   @Override
   public String toString() {
      return "WebsocketOverlayTimers(showTimers=" + this.showTimers + ", compactTimers=" + this.compactTimers + ')';
   }

   @Override
   public int hashCode() {
      int hash = Boolean.hashCode(this.showTimers);
      return hash * 31 + Boolean.hashCode(this.compactTimers);
   }

   @Override
   public boolean equals(@Nullable Object other) {
      if (this == other) {
         return true;
      } else if (!(other instanceof WebsocketOverlayTimers)) {
         return false;
      } else {
         WebsocketOverlayTimers websocketOverlayTimers = (WebsocketOverlayTimers)other;
         return this.showTimers == websocketOverlayTimers.showTimers && this.compactTimers == websocketOverlayTimers.compactTimers;
      }
   }

   @JvmStatic
   public static final void writeSelf(WebsocketOverlayTimers websocketOverlayTimers, CompositeEncoder compositeEncoder, SerialDescriptor serialDescriptor) {
      if (compositeEncoder.shouldEncodeElementDefault(serialDescriptor, 0) || !websocketOverlayTimers.showTimers) {
         compositeEncoder.encodeBooleanElement(serialDescriptor, 0, websocketOverlayTimers.showTimers);
      }

      if (compositeEncoder.shouldEncodeElementDefault(serialDescriptor, 1) || websocketOverlayTimers.compactTimers) {
         compositeEncoder.encodeBooleanElement(serialDescriptor, 1, websocketOverlayTimers.compactTimers);
      }
   }

   public WebsocketOverlayTimers(int mask, boolean showTimers, boolean compactTimers, SerializationConstructorMarker serializationConstructorMarker) {
      super();
      if ((0 & mask) != 0) {
         PluginExceptionsKt.throwMissingFieldException(mask, 0, WebsocketOverlayTimersSerializer.INSTANCE.getDescriptor());
      }

      if ((mask & 1) == 0) {
         this.showTimers = true;
      } else {
         this.showTimers = showTimers;
      }

      if ((mask & 2) == 0) {
         this.compactTimers = false;
      } else {
         this.compactTimers = compactTimers;
      }
   }

   public WebsocketOverlayTimers() {
      this(false, false, 3, null);
   }
}
