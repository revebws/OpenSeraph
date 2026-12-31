package si.seraph.mod.api;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class RequestResponse<T> {
   private final int responseCode;
   @NotNull
   private final String responseMessage;
   private final T body;

   public RequestResponse(int responseCode, @NotNull String responseMessage, T body) {
      this.responseCode = responseCode;
      this.responseMessage = responseMessage;
      this.body = body;
   }

   public final int getResponseCode() {
      return this.responseCode;
   }

   @NotNull
   public final String getResponseMessage() {
      return this.responseMessage;
   }

   public final T getBody() {
      return this.body;
   }

   public final int component1() {
      return this.responseCode;
   }

   @NotNull
   public final String component2() {
      return this.responseMessage;
   }

   public final T component3() {
      return this.body;
   }

   @NotNull
   public final RequestResponse<T> copy(int responseCode, @NotNull String responseMessage, T body) {
      return new RequestResponse<>(responseCode, responseMessage, body);
   }

   @NotNull
   @Override
   public String toString() {
      return "RequestResponse(responseCode=" + this.responseCode + ", responseMessage=" + this.responseMessage + ", body=" + this.body + ')';
   }

   @Override
   public int hashCode() {
      int hash = Integer.hashCode(this.responseCode);
      hash = hash * 31 + this.responseMessage.hashCode();
      return hash * 31 + (this.body == null ? 0 : this.body.hashCode());
   }

   @Override
   public boolean equals(@Nullable Object other) {
      if (this == other) {
         return true;
      } else if (!(other instanceof RequestResponse)) {
         return false;
      } else {
         RequestResponse requestResponse = (RequestResponse)other;
         if (this.responseCode != requestResponse.responseCode) {
            return false;
         } else {
            return Intrinsics.areEqual(this.responseMessage, requestResponse.responseMessage) && Intrinsics.areEqual(this.body, requestResponse.body);
         }
      }
   }
}
