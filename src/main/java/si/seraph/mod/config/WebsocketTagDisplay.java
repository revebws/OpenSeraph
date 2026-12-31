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
public final class WebsocketTagDisplay {
   @NotNull
   public static final WebsocketTagDisplayCompanion Companion = new WebsocketTagDisplayCompanion(null);
   private final boolean displaysTagMdiIcons;
   private static final String TO_STRING_PREFIX = "WebsocketTagDisplay(displaysTagMdiIcons=";

   public WebsocketTagDisplay(boolean displaysTagMdiIcons) {
      this.displaysTagMdiIcons = displaysTagMdiIcons;
   }

   public WebsocketTagDisplay(boolean displaysTagMdiIcons, int mask, DefaultConstructorMarker defaultConstructorMarker) {
      this((mask & 1) != 0 || displaysTagMdiIcons);
   }

   public final boolean isDisplaysTagMdiIcons() {
      return this.displaysTagMdiIcons;
   }

   public final boolean component1() {
      return this.displaysTagMdiIcons;
   }

   @NotNull
   public final WebsocketTagDisplay copy(boolean displaysTagMdiIcons) {
      return new WebsocketTagDisplay(displaysTagMdiIcons);
   }

   @NotNull
   @Override
   public String toString() {
      return TO_STRING_PREFIX + this.displaysTagMdiIcons + ')';
   }

   @Override
   public int hashCode() {
      return Boolean.hashCode(this.displaysTagMdiIcons);
   }

   @Override
   public boolean equals(@Nullable Object other) {
      if (this == other) {
         return true;
      } else if (!(other instanceof WebsocketTagDisplay)) {
         return false;
      } else {
         WebsocketTagDisplay websocketTagDisplay = (WebsocketTagDisplay)other;
         return this.displaysTagMdiIcons == websocketTagDisplay.displaysTagMdiIcons;
      }
   }

   @JvmStatic
   public static final void writeSelf(WebsocketTagDisplay websocketTagDisplay, CompositeEncoder compositeEncoder, SerialDescriptor serialDescriptor) {
      if (compositeEncoder.shouldEncodeElementDefault(serialDescriptor, 0) || !websocketTagDisplay.displaysTagMdiIcons) {
         compositeEncoder.encodeBooleanElement(serialDescriptor, 0, websocketTagDisplay.displaysTagMdiIcons);
      }
   }

   public WebsocketTagDisplay(int mask, boolean displaysTagMdiIcons, SerializationConstructorMarker serializationConstructorMarker) {
      super();
      if ((0 & mask) != 0) {
         PluginExceptionsKt.throwMissingFieldException(mask, 0, WebsocketTagDisplaySerializer.INSTANCE.getDescriptor());
      }

      if ((mask & 1) == 0) {
         this.displaysTagMdiIcons = true;
      } else {
         this.displaysTagMdiIcons = displaysTagMdiIcons;
      }
   }

   public WebsocketTagDisplay() {
      this(false, 1, null);
   }
}
