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
public final class WebsocketAnticheatChecks {
   @NotNull
   public static final WebsocketAnticheatChecksCompanion Companion = new WebsocketAnticheatChecksCompanion(null);
   private final boolean autoblock;
   private final boolean legitScaffold;
   private final boolean noBreakDelay;
   private final boolean ignoreNpcs;

   public WebsocketAnticheatChecks(boolean autoblock, boolean legitScaffold, boolean noBreakDelay, boolean ignoreNpcs) {
      this.autoblock = autoblock;
      this.legitScaffold = legitScaffold;
      this.noBreakDelay = noBreakDelay;
      this.ignoreNpcs = ignoreNpcs;
   }

   public WebsocketAnticheatChecks(boolean autoblock, boolean legitScaffold, boolean noBreakDelay, boolean ignoreNpcs, int mask, DefaultConstructorMarker defaultConstructorMarker) {
      this((mask & 1) != 0 || autoblock, (mask & 2) == 0 && legitScaffold, (mask & 4) == 0 && noBreakDelay, (mask & 8) != 0 || ignoreNpcs);
   }

   public final boolean isAutoblock() {
      return this.autoblock;
   }

   public final boolean isLegitScaffold() {
      return this.legitScaffold;
   }

   public final boolean isNoBreakDelay() {
      return this.noBreakDelay;
   }

   public final boolean isIgnoreNpcs() {
      return this.ignoreNpcs;
   }

   public final boolean component1() {
      return this.autoblock;
   }

   public final boolean component2() {
      return this.legitScaffold;
   }

   public final boolean component3() {
      return this.noBreakDelay;
   }

   public final boolean component4() {
      return this.ignoreNpcs;
   }

   @NotNull
   public final WebsocketAnticheatChecks copy(boolean autoblock, boolean legitScaffold, boolean noBreakDelay, boolean ignoreNpcs) {
      return new WebsocketAnticheatChecks(autoblock, legitScaffold, noBreakDelay, ignoreNpcs);
   }

   @NotNull
   @Override
   public String toString() {
      return "WebsocketAnticheatChecks(autoblock="
         + this.autoblock
         + ", legitScaffold="
         + this.legitScaffold
         + ", noBreakDelay="
         + this.noBreakDelay
         + ", ignoreNpcs="
         + this.ignoreNpcs
         + ')';
   }

   @Override
   public int hashCode() {
      int hash = Boolean.hashCode(this.autoblock);
      hash = hash * 31 + Boolean.hashCode(this.legitScaffold);
      hash = hash * 31 + Boolean.hashCode(this.noBreakDelay);
      return hash * 31 + Boolean.hashCode(this.ignoreNpcs);
   }

   @Override
   public boolean equals(@Nullable Object other) {
      if (this == other) {
         return true;
      } else if (!(other instanceof WebsocketAnticheatChecks)) {
         return false;
      } else {
         WebsocketAnticheatChecks websocketAnticheatChecks = (WebsocketAnticheatChecks)other;
         if (this.autoblock != websocketAnticheatChecks.autoblock) {
            return false;
         } else if (this.legitScaffold != websocketAnticheatChecks.legitScaffold) {
            return false;
         } else {
            return this.noBreakDelay == websocketAnticheatChecks.noBreakDelay && this.ignoreNpcs == websocketAnticheatChecks.ignoreNpcs;
         }
      }
   }

   @JvmStatic
   public static final void writeSelf(WebsocketAnticheatChecks websocketAnticheatChecks, CompositeEncoder compositeEncoder, SerialDescriptor serialDescriptor) {
      if (compositeEncoder.shouldEncodeElementDefault(serialDescriptor, 0) || !websocketAnticheatChecks.autoblock) {
         compositeEncoder.encodeBooleanElement(serialDescriptor, 0, websocketAnticheatChecks.autoblock);
      }

      if (compositeEncoder.shouldEncodeElementDefault(serialDescriptor, 1) || websocketAnticheatChecks.legitScaffold) {
         compositeEncoder.encodeBooleanElement(serialDescriptor, 1, websocketAnticheatChecks.legitScaffold);
      }

      if (compositeEncoder.shouldEncodeElementDefault(serialDescriptor, 2) || websocketAnticheatChecks.noBreakDelay) {
         compositeEncoder.encodeBooleanElement(serialDescriptor, 2, websocketAnticheatChecks.noBreakDelay);
      }

      if (compositeEncoder.shouldEncodeElementDefault(serialDescriptor, 3) || !websocketAnticheatChecks.ignoreNpcs) {
         compositeEncoder.encodeBooleanElement(serialDescriptor, 3, websocketAnticheatChecks.ignoreNpcs);
      }
   }

   public WebsocketAnticheatChecks(
      int mask, boolean autoblock, boolean legitScaffold, boolean noBreakDelay, boolean ignoreNpcs, SerializationConstructorMarker serializationConstructorMarker
   ) {
      super();
      if ((0 & mask) != 0) {
         PluginExceptionsKt.throwMissingFieldException(mask, 0, WebsocketAnticheatChecksSerializer.INSTANCE.getDescriptor());
      }

      if ((mask & 1) == 0) {
         this.autoblock = true;
      } else {
         this.autoblock = autoblock;
      }

      if ((mask & 2) == 0) {
         this.legitScaffold = false;
      } else {
         this.legitScaffold = legitScaffold;
      }

      if ((mask & 4) == 0) {
         this.noBreakDelay = false;
      } else {
         this.noBreakDelay = noBreakDelay;
      }

      if ((mask & 8) == 0) {
         this.ignoreNpcs = true;
      } else {
         this.ignoreNpcs = ignoreNpcs;
      }
   }

   public WebsocketAnticheatChecks() {
      this(false, false, false, false, 15, null);
   }
}
