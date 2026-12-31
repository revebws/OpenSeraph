package si.seraph.mod.settings;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class HttpServerRoutes {
   private final boolean playerCache;
   private final boolean location;

   public HttpServerRoutes(boolean playerCache, boolean location) {
      this.playerCache = playerCache;
      this.location = location;
   }

   public final boolean isPlayerCache() {
      return this.playerCache;
   }

   public final boolean isLocation() {
      return this.location;
   }

   public final boolean component1() {
      return this.playerCache;
   }

   public final boolean component2() {
      return this.location;
   }

   @NotNull
   public final HttpServerRoutes copy(boolean playerCache, boolean location) {
      return new HttpServerRoutes(playerCache, location);
   }

   @NotNull
   @Override
   public String toString() {
      return "HttpServerRoutes(playerCache=" + this.playerCache + ", location=" + this.location + ')';
   }

   @Override
   public int hashCode() {
      int hash = Boolean.hashCode(this.playerCache);
      return hash * 31 + Boolean.hashCode(this.location);
   }

   @Override
   public boolean equals(@Nullable Object other) {
      if (this == other) {
         return true;
      } else if (!(other instanceof HttpServerRoutes)) {
         return false;
      } else {
         HttpServerRoutes httpServerRoutes = (HttpServerRoutes)other;
         return this.playerCache == httpServerRoutes.playerCache && this.location == httpServerRoutes.location;
      }
   }
}
