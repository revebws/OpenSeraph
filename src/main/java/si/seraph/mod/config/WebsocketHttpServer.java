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
public final class WebsocketHttpServer {
   @NotNull
   public static final WebsocketHttpServerCompanion Companion = new WebsocketHttpServerCompanion(null);
   private final boolean httpServerEnabled;
   private final int httpServerPort;
   private final boolean httpPlayerCacheRouteEnabled;
   private final boolean httpLocationRouteEnabled;

   public WebsocketHttpServer(boolean httpServerEnabled, int httpServerPort, boolean httpPlayerCacheRouteEnabled, boolean httpLocationRouteEnabled) {
      this.httpServerEnabled = httpServerEnabled;
      this.httpServerPort = httpServerPort;
      this.httpPlayerCacheRouteEnabled = httpPlayerCacheRouteEnabled;
      this.httpLocationRouteEnabled = httpLocationRouteEnabled;
   }

   public WebsocketHttpServer(boolean httpServerEnabled, int httpServerPort, boolean httpPlayerCacheRouteEnabled, boolean httpLocationRouteEnabled, int mask, DefaultConstructorMarker defaultConstructorMarker) {
      this((mask & 1) != 0 || httpServerEnabled, ((mask & 2) != 0) ? 3005 : httpServerPort, (mask & 4) != 0 || httpPlayerCacheRouteEnabled, (mask & 8) != 0 || httpLocationRouteEnabled);
   }

   public final boolean isHttpServerEnabled() {
      return this.httpServerEnabled;
   }

   public final int getHttpServerPort() {
      return this.httpServerPort;
   }

   public final boolean isHttpPlayerCacheRouteEnabled() {
      return this.httpPlayerCacheRouteEnabled;
   }

   public final boolean isHttpLocationRouteEnabled() {
      return this.httpLocationRouteEnabled;
   }

   public final boolean component1() {
      return this.httpServerEnabled;
   }

   public final int component2() {
      return this.httpServerPort;
   }

   public final boolean component3() {
      return this.httpPlayerCacheRouteEnabled;
   }

   public final boolean component4() {
      return this.httpLocationRouteEnabled;
   }

   @NotNull
   public final WebsocketHttpServer copy(boolean httpServerEnabled, int httpServerPort, boolean httpPlayerCacheRouteEnabled, boolean httpLocationRouteEnabled) {
      return new WebsocketHttpServer(httpServerEnabled, httpServerPort, httpPlayerCacheRouteEnabled, httpLocationRouteEnabled);
   }

   @NotNull
   @Override
   public String toString() {
      return "WebsocketHttpServer(httpServerEnabled="
         + this.httpServerEnabled
         + ", httpServerPort="
         + this.httpServerPort
         + ", httpPlayerCacheRouteEnabled="
         + this.httpPlayerCacheRouteEnabled
         + ", httpLocationRouteEnabled="
         + this.httpLocationRouteEnabled
         + ')';
   }

   @Override
   public int hashCode() {
      int hash = Boolean.hashCode(this.httpServerEnabled);
      hash = hash * 31 + Integer.hashCode(this.httpServerPort);
      hash = hash * 31 + Boolean.hashCode(this.httpPlayerCacheRouteEnabled);
      return hash * 31 + Boolean.hashCode(this.httpLocationRouteEnabled);
   }

   @Override
   public boolean equals(@Nullable Object other) {
      if (this == other) {
         return true;
      } else if (!(other instanceof WebsocketHttpServer)) {
         return false;
      } else {
         WebsocketHttpServer websocketHttpServer = (WebsocketHttpServer)other;
         if (this.httpServerEnabled != websocketHttpServer.httpServerEnabled) {
            return false;
         } else if (this.httpServerPort != websocketHttpServer.httpServerPort) {
            return false;
         } else {
            return this.httpPlayerCacheRouteEnabled == websocketHttpServer.httpPlayerCacheRouteEnabled && this.httpLocationRouteEnabled == websocketHttpServer.httpLocationRouteEnabled;
         }
      }
   }

   @JvmStatic
   public static final void writeSelf(WebsocketHttpServer websocketHttpServer, CompositeEncoder compositeEncoder, SerialDescriptor serialDescriptor) {
      if (compositeEncoder.shouldEncodeElementDefault(serialDescriptor, 0) || !websocketHttpServer.httpServerEnabled) {
         compositeEncoder.encodeBooleanElement(serialDescriptor, 0, websocketHttpServer.httpServerEnabled);
      }

      if (compositeEncoder.shouldEncodeElementDefault(serialDescriptor, 1) || websocketHttpServer.httpServerPort != 3005) {
         compositeEncoder.encodeIntElement(serialDescriptor, 1, websocketHttpServer.httpServerPort);
      }

      if (compositeEncoder.shouldEncodeElementDefault(serialDescriptor, 2) || !websocketHttpServer.httpPlayerCacheRouteEnabled) {
         compositeEncoder.encodeBooleanElement(serialDescriptor, 2, websocketHttpServer.httpPlayerCacheRouteEnabled);
      }

      if (compositeEncoder.shouldEncodeElementDefault(serialDescriptor, 3) || !websocketHttpServer.httpLocationRouteEnabled) {
         compositeEncoder.encodeBooleanElement(serialDescriptor, 3, websocketHttpServer.httpLocationRouteEnabled);
      }
   }

   public WebsocketHttpServer(
      int mask,
      boolean httpServerEnabled,
      int httpServerPort,
      boolean httpPlayerCacheRouteEnabled,
      boolean httpLocationRouteEnabled,
      SerializationConstructorMarker serializationConstructorMarker
   ) {
      super();
      if ((0 & mask) != 0) {
         PluginExceptionsKt.throwMissingFieldException(mask, 0, WebsocketHttpServerSerializer.INSTANCE.getDescriptor());
      }

      if ((mask & 1) == 0) {
         this.httpServerEnabled = true;
      } else {
         this.httpServerEnabled = httpServerEnabled;
      }

      if ((mask & 2) == 0) {
         this.httpServerPort = 3005;
      } else {
         this.httpServerPort = httpServerPort;
      }

      if ((mask & 4) == 0) {
         this.httpPlayerCacheRouteEnabled = true;
      } else {
         this.httpPlayerCacheRouteEnabled = httpPlayerCacheRouteEnabled;
      }

      if ((mask & 8) == 0) {
         this.httpLocationRouteEnabled = true;
      } else {
         this.httpLocationRouteEnabled = httpLocationRouteEnabled;
      }
   }

   public WebsocketHttpServer() {
      this(false, 0, false, false, 15, null);
   }
}
