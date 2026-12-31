package si.seraph.mod.settings;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class HttpServerConfig {
   private final boolean enabled;
   private final int port;
   private final boolean mergerRouteEnabled;
   @NotNull
   private final HttpServerRoutes routes;

   public HttpServerConfig(boolean enabled, int port, boolean mergerRouteEnabled, @NotNull HttpServerRoutes routes) {
      this.enabled = enabled;
      this.port = port;
      this.mergerRouteEnabled = mergerRouteEnabled;
      this.routes = routes;
   }

   public final boolean isEnabled() {
      return this.enabled;
   }

   public final int getPort() {
      return this.port;
   }

   public final boolean isMergerRouteEnabled() {
      return this.mergerRouteEnabled;
   }

   @NotNull
   public final HttpServerRoutes getRoutes() {
      return this.routes;
   }

   public final boolean component1() {
      return this.enabled;
   }

   public final int component2() {
      return this.port;
   }

   public final boolean component3() {
      return this.mergerRouteEnabled;
   }

   @NotNull
   public final HttpServerRoutes component4() {
      return this.routes;
   }

   @NotNull
   public final HttpServerConfig copy(boolean enabled, int port, boolean mergerRouteEnabled, @NotNull HttpServerRoutes routes) {
      return new HttpServerConfig(enabled, port, mergerRouteEnabled, routes);
   }

   @NotNull
   @Override
   public String toString() {
      return "HttpServerConfig(enabled="
         + this.enabled
         + ", port="
         + this.port
         + ", mergerRouteEnabled="
         + this.mergerRouteEnabled
         + ", routes="
         + this.routes
         + ')';
   }

   @Override
   public int hashCode() {
      int hash = Boolean.hashCode(this.enabled);
      hash = hash * 31 + Integer.hashCode(this.port);
      hash = hash * 31 + Boolean.hashCode(this.mergerRouteEnabled);
      return hash * 31 + this.routes.hashCode();
   }

   @Override
   public boolean equals(@Nullable Object other) {
      if (this == other) {
         return true;
      } else if (!(other instanceof HttpServerConfig)) {
         return false;
      } else {
         HttpServerConfig httpServerConfig = (HttpServerConfig)other;
         if (this.enabled != httpServerConfig.enabled) {
            return false;
         } else if (this.port != httpServerConfig.port) {
            return false;
         } else {
            return this.mergerRouteEnabled == httpServerConfig.mergerRouteEnabled && Intrinsics.areEqual(this.routes, httpServerConfig.routes);
         }
      }
   }
}
