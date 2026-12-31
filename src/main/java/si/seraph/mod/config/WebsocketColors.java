package si.seraph.mod.config;

import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.CompositeEncoder;
import kotlinx.serialization.internal.PluginExceptionsKt;
import kotlinx.serialization.internal.SerializationConstructorMarker;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Serializable
public final class WebsocketColors {
   @NotNull
   public static final WebsocketColorsCompanion Companion = new WebsocketColorsCompanion(null);
   @NotNull
   private final String primary;
   @NotNull
   private final String accent;

   public WebsocketColors(@NotNull String primary, @NotNull String accent) {
      this.primary = primary;
      this.accent = accent;
   }

   public WebsocketColors(String primary, String accent, int mask, DefaultConstructorMarker defaultConstructorMarker) {
      this(((mask & 1) != 0) ? "§f" : primary, ((mask & 2) != 0) ? "§b" : accent);
   }

   @NotNull
   public final String getPrimary() {
      return this.primary;
   }

   @NotNull
   public final String getAccent() {
      return this.accent;
   }

   @NotNull
   public final String component1() {
      return this.primary;
   }

   @NotNull
   public final String component2() {
      return this.accent;
   }

   @NotNull
   public final WebsocketColors copy(@NotNull String primary, @NotNull String accent) {
      return new WebsocketColors(primary, accent);
   }

   @NotNull
   @Override
   public String toString() {
      return "WebsocketColors(primary=" + this.primary + ", accent=" + this.accent + ')';
   }

   @Override
   public int hashCode() {
      int hash = this.primary.hashCode();
      return hash * 31 + this.accent.hashCode();
   }

   @Override
   public boolean equals(@Nullable Object other) {
      if (this == other) {
         return true;
      } else if (!(other instanceof WebsocketColors)) {
         return false;
      } else {
         WebsocketColors websocketColors = (WebsocketColors)other;
         return Intrinsics.areEqual(this.primary, websocketColors.primary) && Intrinsics.areEqual(this.accent, websocketColors.accent);
      }
   }

   @JvmStatic
   public static final void writeSelf(WebsocketColors websocketColors, CompositeEncoder compositeEncoder, SerialDescriptor serialDescriptor) {
      if (compositeEncoder.shouldEncodeElementDefault(serialDescriptor, 0) || !Intrinsics.areEqual(websocketColors.primary, "§f")) {
         compositeEncoder.encodeStringElement(serialDescriptor, 0, websocketColors.primary);
      }

      if (compositeEncoder.shouldEncodeElementDefault(serialDescriptor, 1) || !Intrinsics.areEqual(websocketColors.accent, "§b")) {
         compositeEncoder.encodeStringElement(serialDescriptor, 1, websocketColors.accent);
      }
   }

   public WebsocketColors(int mask, String primary, String accent, SerializationConstructorMarker serializationConstructorMarker) {
      super();
      if ((0 & mask) != 0) {
         PluginExceptionsKt.throwMissingFieldException(mask, 0, WebsocketColorsSerializer.INSTANCE.getDescriptor());
      }

      if ((mask & 1) == 0) {
         this.primary = "§f";
      } else {
         this.primary = primary;
      }

      if ((mask & 2) == 0) {
         this.accent = "§b";
      } else {
         this.accent = accent;
      }
   }

   public WebsocketColors() {
      this(null, null, 3, null);
   }
}
