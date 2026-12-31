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
public final class WebsocketOverlayAppearance {
   @NotNull
   public static final WebsocketOverlayAppearanceCompanion Companion = new WebsocketOverlayAppearanceCompanion(null);
   private final float bgOpacity;
   private final boolean showInLobbies;

   public WebsocketOverlayAppearance(float bgOpacity, boolean showInLobbies) {
      this.bgOpacity = bgOpacity;
      this.showInLobbies = showInLobbies;
   }

   public WebsocketOverlayAppearance(float bgOpacity, boolean showInLobbies, int mask, DefaultConstructorMarker defaultConstructorMarker) {
      this(((mask & 1) != 0) ? 128.0F : bgOpacity, (mask & 2) == 0 && showInLobbies);
   }

   public final float getBgOpacity() {
      return this.bgOpacity;
   }

   public final boolean isShowInLobbies() {
      return this.showInLobbies;
   }

   public final float component1() {
      return this.bgOpacity;
   }

   public final boolean component2() {
      return this.showInLobbies;
   }

   @NotNull
   public final WebsocketOverlayAppearance copy(float bgOpacity, boolean showInLobbies) {
      return new WebsocketOverlayAppearance(bgOpacity, showInLobbies);
   }

   @NotNull
   @Override
   public String toString() {
      return "WebsocketOverlayAppearance(bgOpacity=" + this.bgOpacity + ", showInLobbies=" + this.showInLobbies + ')';
   }

   @Override
   public int hashCode() {
      int hash = Float.hashCode(this.bgOpacity);
      return hash * 31 + Boolean.hashCode(this.showInLobbies);
   }

   @Override
   public boolean equals(@Nullable Object other) {
      if (this == other) {
         return true;
      } else if (!(other instanceof WebsocketOverlayAppearance)) {
         return false;
      } else {
         WebsocketOverlayAppearance websocketOverlayAppearance = (WebsocketOverlayAppearance)other;
         return Float.compare(this.bgOpacity, websocketOverlayAppearance.bgOpacity) == 0 && this.showInLobbies == websocketOverlayAppearance.showInLobbies;
      }
   }

   @JvmStatic
   public static final void writeSelf(
      WebsocketOverlayAppearance websocketOverlayAppearance, CompositeEncoder compositeEncoder, SerialDescriptor serialDescriptor
   ) {
      if (compositeEncoder.shouldEncodeElementDefault(serialDescriptor, 0) || Float.compare(websocketOverlayAppearance.bgOpacity, 128.0F) != 0) {
         compositeEncoder.encodeFloatElement(serialDescriptor, 0, websocketOverlayAppearance.bgOpacity);
      }

      if (compositeEncoder.shouldEncodeElementDefault(serialDescriptor, 1) || websocketOverlayAppearance.showInLobbies) {
         compositeEncoder.encodeBooleanElement(serialDescriptor, 1, websocketOverlayAppearance.showInLobbies);
      }
   }

   public WebsocketOverlayAppearance(int mask, float bgOpacity, boolean showInLobbies, SerializationConstructorMarker serializationConstructorMarker) {
      super();
      if ((0 & mask) != 0) {
         PluginExceptionsKt.throwMissingFieldException(mask, 0, WebsocketOverlayAppearanceSerializer.INSTANCE.getDescriptor());
      }

      if ((mask & 1) == 0) {
         this.bgOpacity = 128.0F;
      } else {
         this.bgOpacity = bgOpacity;
      }

      if ((mask & 2) == 0) {
         this.showInLobbies = false;
      } else {
         this.showInLobbies = showInLobbies;
      }
   }

   public WebsocketOverlayAppearance() {
      this(0.0F, false, 3, null);
   }
}
