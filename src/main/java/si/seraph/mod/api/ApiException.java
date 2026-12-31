package si.seraph.mod.api;

import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.Nullable;

public final class ApiException extends RuntimeException {
   private final int statusCode;

   public ApiException(int statusCode, @Nullable String message, @Nullable String url) {
      super((message == null) ? HttpErrorFormatter.describe$default(statusCode, null, url, 2, null) : (message));
      this.statusCode = statusCode;
   }

   public ApiException(int statusCode, String message, String url, int mask, DefaultConstructorMarker defaultConstructorMarker) {
      this(statusCode, ((mask & 2) != 0) ? null : message, ((mask & 4) != 0) ? null : url);
   }

   public final int getStatusCode() {
      return this.statusCode;
   }
}
