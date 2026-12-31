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
public final class WebsocketExperiments {
   @NotNull
   public static final WebsocketExperimentsCompanion Companion = new WebsocketExperimentsCompanion(null);
   private final boolean playerAlertImplementation;
   private final boolean noBreakDelayImplementation;
   private final boolean useSeraphSocket;

   public WebsocketExperiments(boolean playerAlertImplementation, boolean noBreakDelayImplementation, boolean useSeraphSocket) {
      this.playerAlertImplementation = playerAlertImplementation;
      this.noBreakDelayImplementation = noBreakDelayImplementation;
      this.useSeraphSocket = useSeraphSocket;
   }

   public WebsocketExperiments(boolean playerAlertImplementation, boolean noBreakDelayImplementation, boolean useSeraphSocket, int mask, DefaultConstructorMarker defaultConstructorMarker) {
      this((mask & 1) == 0 && playerAlertImplementation, (mask & 2) == 0 && noBreakDelayImplementation, (mask & 4) != 0 || useSeraphSocket);
   }

   public final boolean isPlayerAlertImplementation() {
      return this.playerAlertImplementation;
   }

   public final boolean isNoBreakDelayImplementation() {
      return this.noBreakDelayImplementation;
   }

   public final boolean isUseSeraphSocket() {
      return this.useSeraphSocket;
   }

   public final boolean component1() {
      return this.playerAlertImplementation;
   }

   public final boolean component2() {
      return this.noBreakDelayImplementation;
   }

   public final boolean component3() {
      return this.useSeraphSocket;
   }

   @NotNull
   public final WebsocketExperiments copy(boolean playerAlertImplementation, boolean noBreakDelayImplementation, boolean useSeraphSocket) {
      return new WebsocketExperiments(playerAlertImplementation, noBreakDelayImplementation, useSeraphSocket);
   }

   @NotNull
   @Override
   public String toString() {
      return "WebsocketExperiments(playerAlertImplementation="
         + this.playerAlertImplementation
         + ", noBreakDelayImplementation="
         + this.noBreakDelayImplementation
         + ", useSeraphSocket="
         + this.useSeraphSocket
         + ')';
   }

   @Override
   public int hashCode() {
      int hash = Boolean.hashCode(this.playerAlertImplementation);
      hash = hash * 31 + Boolean.hashCode(this.noBreakDelayImplementation);
      return hash * 31 + Boolean.hashCode(this.useSeraphSocket);
   }

   @Override
   public boolean equals(@Nullable Object other) {
      if (this == other) {
         return true;
      } else if (!(other instanceof WebsocketExperiments)) {
         return false;
      } else {
         WebsocketExperiments websocketExperiments = (WebsocketExperiments)other;
         if (this.playerAlertImplementation != websocketExperiments.playerAlertImplementation) {
            return false;
         } else {
            return this.noBreakDelayImplementation == websocketExperiments.noBreakDelayImplementation && this.useSeraphSocket == websocketExperiments.useSeraphSocket;
         }
      }
   }

   @JvmStatic
   public static final void writeSelf(WebsocketExperiments websocketExperiments, CompositeEncoder compositeEncoder, SerialDescriptor serialDescriptor) {
      if (compositeEncoder.shouldEncodeElementDefault(serialDescriptor, 0) || websocketExperiments.playerAlertImplementation) {
         compositeEncoder.encodeBooleanElement(serialDescriptor, 0, websocketExperiments.playerAlertImplementation);
      }

      if (compositeEncoder.shouldEncodeElementDefault(serialDescriptor, 1) || websocketExperiments.noBreakDelayImplementation) {
         compositeEncoder.encodeBooleanElement(serialDescriptor, 1, websocketExperiments.noBreakDelayImplementation);
      }

      if (compositeEncoder.shouldEncodeElementDefault(serialDescriptor, 2) || !websocketExperiments.useSeraphSocket) {
         compositeEncoder.encodeBooleanElement(serialDescriptor, 2, websocketExperiments.useSeraphSocket);
      }
   }

   public WebsocketExperiments(
      int mask,
      boolean playerAlertImplementation,
      boolean noBreakDelayImplementation,
      boolean useSeraphSocket,
      SerializationConstructorMarker serializationConstructorMarker
   ) {
      super();
      if ((0 & mask) != 0) {
         PluginExceptionsKt.throwMissingFieldException(mask, 0, WebsocketExperimentsSerializer.INSTANCE.getDescriptor());
      }

      if ((mask & 1) == 0) {
         this.playerAlertImplementation = false;
      } else {
         this.playerAlertImplementation = playerAlertImplementation;
      }

      if ((mask & 2) == 0) {
         this.noBreakDelayImplementation = false;
      } else {
         this.noBreakDelayImplementation = noBreakDelayImplementation;
      }

      if ((mask & 4) == 0) {
         this.useSeraphSocket = true;
      } else {
         this.useSeraphSocket = useSeraphSocket;
      }
   }

   public WebsocketExperiments() {
      this(false, false, false, 7, null);
   }
}
