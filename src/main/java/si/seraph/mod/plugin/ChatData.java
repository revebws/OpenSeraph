package si.seraph.mod.plugin;

import kotlin.jvm.JvmName;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@PluginNamedType(
   name = "chat",
   type = ChatData.class
)
public final class ChatData {
   @NotNull
   private final String message;
   @NotNull
   private final String formatted;
   private final boolean isSystem;

   public ChatData(@NotNull String message, @NotNull String formatted, boolean isSystem) {
      this.message = message;
      this.formatted = formatted;
      this.isSystem = isSystem;
   }

   @NotNull
   public final String getMessage() {
      return this.message;
   }

   @NotNull
   public final String getFormatted() {
      return this.formatted;
   }

   @JvmName(
      name = "getIsSystem"
   )
   public final boolean getIsSystem() {
      return this.isSystem;
   }

   @NotNull
   public final String component1() {
      return this.message;
   }

   @NotNull
   public final String component2() {
      return this.formatted;
   }

   public final boolean component3() {
      return this.isSystem;
   }

   @NotNull
   public final ChatData copy(@NotNull String message, @NotNull String formatted, boolean isSystem) {
      return new ChatData(message, formatted, isSystem);
   }

   @NotNull
   @Override
   public String toString() {
      return "ChatData(message=" + this.message + ", formatted=" + this.formatted + ", isSystem=" + this.isSystem + ')';
   }

   @Override
   public int hashCode() {
      int hash = this.message.hashCode();
      hash = hash * 31 + this.formatted.hashCode();
      return hash * 31 + Boolean.hashCode(this.isSystem);
   }

   @Override
   public boolean equals(@Nullable Object other) {
      if (this == other) {
         return true;
      } else if (!(other instanceof ChatData)) {
         return false;
      } else {
         ChatData chatData = (ChatData)other;
         if (!Intrinsics.areEqual(this.message, chatData.message)) {
            return false;
         } else {
            return Intrinsics.areEqual(this.formatted, chatData.formatted) && this.isSystem == chatData.isSystem;
         }
      }
   }
}
