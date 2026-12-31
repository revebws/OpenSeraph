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
public final class WebsocketMisc {
   @NotNull
   public static final WebsocketMiscCompanion Companion = new WebsocketMiscCompanion(null);
   @NotNull
   private final WebsocketColors colors;
   @NotNull
   private final WebsocketMiscGeneral general;
   @NotNull
   private final WebsocketWalter7Addons walter7Addons;

   public WebsocketMisc(@NotNull WebsocketColors colors, @NotNull WebsocketMiscGeneral general, @NotNull WebsocketWalter7Addons walter7Addons) {
      this.colors = colors;
      this.general = general;
      this.walter7Addons = walter7Addons;
   }

   public WebsocketMisc(
      WebsocketColors websocketColors,
      WebsocketMiscGeneral websocketMiscGeneral,
      WebsocketWalter7Addons websocketWalter7Addons,
      int mask,
      DefaultConstructorMarker defaultConstructorMarker
   ) {
      this(
         ((mask & 1) != 0) ? new WebsocketColors(null, null, 3, null) : websocketColors,
         ((mask & 2) != 0) ? new WebsocketMiscGeneral(null, null, null, null, null, null, null, null, 255, null) : websocketMiscGeneral,
         ((mask & 4) != 0) ? new WebsocketWalter7Addons(false, 0, null, false, false, null, false, null, null, null, null, false, null, 8191, null) : websocketWalter7Addons
      );
   }

   @NotNull
   public final WebsocketColors getColors() {
      return this.colors;
   }

   @NotNull
   public final WebsocketMiscGeneral getGeneral() {
      return this.general;
   }

   @NotNull
   public final WebsocketWalter7Addons getWalter7Addons() {
      return this.walter7Addons;
   }

   @NotNull
   public final WebsocketColors component1() {
      return this.colors;
   }

   @NotNull
   public final WebsocketMiscGeneral component2() {
      return this.general;
   }

   @NotNull
   public final WebsocketWalter7Addons component3() {
      return this.walter7Addons;
   }

   @NotNull
   public final WebsocketMisc copy(@NotNull WebsocketColors colors, @NotNull WebsocketMiscGeneral general, @NotNull WebsocketWalter7Addons walter7Addons) {
      return new WebsocketMisc(colors, general, walter7Addons);
   }

   @NotNull
   @Override
   public String toString() {
      return "WebsocketMisc(colors=" + this.colors + ", general=" + this.general + ", walter7Addons=" + this.walter7Addons + ')';
   }

   @Override
   public int hashCode() {
      int hash = this.colors.hashCode();
      hash = hash * 31 + this.general.hashCode();
      return hash * 31 + this.walter7Addons.hashCode();
   }

   @Override
   public boolean equals(@Nullable Object other) {
      if (this == other) {
         return true;
      } else if (!(other instanceof WebsocketMisc)) {
         return false;
      } else {
         WebsocketMisc websocketMisc = (WebsocketMisc)other;
         if (!Intrinsics.areEqual(this.colors, websocketMisc.colors)) {
            return false;
         } else {
            return Intrinsics.areEqual(this.general, websocketMisc.general) && Intrinsics.areEqual(this.walter7Addons, websocketMisc.walter7Addons);
         }
      }
   }

   @JvmStatic
   public static final void writeSelf(WebsocketMisc websocketMisc, CompositeEncoder compositeEncoder, SerialDescriptor serialDescriptor) {
      if (compositeEncoder.shouldEncodeElementDefault(serialDescriptor, 0) || !Intrinsics.areEqual(websocketMisc.colors, new WebsocketColors(null, null, 3, null))) {
         compositeEncoder.encodeSerializableElement(serialDescriptor, 0, WebsocketColorsSerializer.INSTANCE, websocketMisc.colors);
      }

      if (compositeEncoder.shouldEncodeElementDefault(serialDescriptor, 1) || !Intrinsics.areEqual(websocketMisc.general, new WebsocketMiscGeneral(null, null, null, null, null, null, null, null, 255, null))) {
         compositeEncoder.encodeSerializableElement(serialDescriptor, 1, GeneralConfigGrouping.INSTANCE, websocketMisc.general);
      }

      if (compositeEncoder.shouldEncodeElementDefault(serialDescriptor, 2) || !Intrinsics.areEqual(
            websocketMisc.walter7Addons, new WebsocketWalter7Addons(false, 0, null, false, false, null, false, null, null, null, null, false, null, 8191, null)
         )) {
         compositeEncoder.encodeSerializableElement(serialDescriptor, 2, WebsocketWalter7AddonsSerializer.INSTANCE, websocketMisc.walter7Addons);
      }
   }

   public WebsocketMisc(
      int mask,
      WebsocketColors colors,
      WebsocketMiscGeneral general,
      WebsocketWalter7Addons walter7Addons,
      SerializationConstructorMarker serializationConstructorMarker
   ) {
      super();
      if ((0 & mask) != 0) {
         PluginExceptionsKt.throwMissingFieldException(mask, 0, WebsocketMiscSerializer.INSTANCE.getDescriptor());
      }

      if ((mask & 1) == 0) {
         this.colors = new WebsocketColors(null, null, 3, null);
      } else {
         this.colors = colors;
      }

      if ((mask & 2) == 0) {
         this.general = new WebsocketMiscGeneral(null, null, null, null, null, null, null, null, 255, null);
      } else {
         this.general = general;
      }

      if ((mask & 4) == 0) {
         this.walter7Addons = new WebsocketWalter7Addons(false, 0, null, false, false, null, false, null, null, null, null, false, null, 8191, null);
      } else {
         this.walter7Addons = walter7Addons;
      }
   }

   public WebsocketMisc() {
      this(null, null, null, 7, null);
   }
}
