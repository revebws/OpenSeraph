package si.seraph.mod.util;

import org.jetbrains.annotations.NotNull;

public final class UserFacingException extends RuntimeException {
   @NotNull
   private final String userMessage;

   public UserFacingException(@NotNull String userMessage) {
      super(userMessage);
      this.userMessage = userMessage;
   }

   @NotNull
   public final String getUserMessage() {
      return this.userMessage;
   }
}
