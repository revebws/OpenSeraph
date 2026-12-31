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
public final class WebsocketOverlay {
   @NotNull
   public static final WebsocketOverlayCompanion Companion = new WebsocketOverlayCompanion(null);
   @NotNull
   private final WebsocketOverlayGeneral general;
   @NotNull
   private final WebsocketModeSpecifics modes;
   @NotNull
   private final WebsocketModeColumns columns;
   @NotNull
   private final WebsocketTabList tablist;

   public WebsocketOverlay(
      @NotNull WebsocketOverlayGeneral general, @NotNull WebsocketModeSpecifics modes, @NotNull WebsocketModeColumns columns, @NotNull WebsocketTabList tablist
   ) {
      this.general = general;
      this.modes = modes;
      this.columns = columns;
      this.tablist = tablist;
   }

   public WebsocketOverlay(
      WebsocketOverlayGeneral websocketOverlayGeneral,
      WebsocketModeSpecifics websocketModeSpecifics,
      WebsocketModeColumns websocketModeColumns,
      WebsocketTabList websocketTabList,
      int mask,
      DefaultConstructorMarker defaultConstructorMarker
   ) {
      this(
         ((mask & 1) != 0) ? new WebsocketOverlayGeneral(null, null, null, null, null, 31, null) : websocketOverlayGeneral,
         ((mask & 2) != 0) ? new WebsocketModeSpecifics(null, null, null, 7, null) : websocketModeSpecifics,
         ((mask & 4) != 0) ? new WebsocketModeColumns(null, null, null, 7, null) : websocketModeColumns,
         ((mask & 8) != 0) ? new WebsocketTabList(null, null, null, 7, null) : websocketTabList
      );
   }

   @NotNull
   public final WebsocketOverlayGeneral getGeneral() {
      return this.general;
   }

   @NotNull
   public final WebsocketModeSpecifics getModes() {
      return this.modes;
   }

   @NotNull
   public final WebsocketModeColumns getColumns() {
      return this.columns;
   }

   @NotNull
   public final WebsocketTabList getTablist() {
      return this.tablist;
   }

   @NotNull
   public final WebsocketOverlayGeneral component1() {
      return this.general;
   }

   @NotNull
   public final WebsocketModeSpecifics component2() {
      return this.modes;
   }

   @NotNull
   public final WebsocketModeColumns component3() {
      return this.columns;
   }

   @NotNull
   public final WebsocketTabList component4() {
      return this.tablist;
   }

   @NotNull
   public final WebsocketOverlay copy(
      @NotNull WebsocketOverlayGeneral general, @NotNull WebsocketModeSpecifics modes, @NotNull WebsocketModeColumns columns, @NotNull WebsocketTabList tablist
   ) {
      return new WebsocketOverlay(general, modes, columns, tablist);
   }

   @NotNull
   @Override
   public String toString() {
      return "WebsocketOverlay(general=" + this.general + ", modes=" + this.modes + ", columns=" + this.columns + ", tablist=" + this.tablist + ')';
   }

   @Override
   public int hashCode() {
      int hash = this.general.hashCode();
      hash = hash * 31 + this.modes.hashCode();
      hash = hash * 31 + this.columns.hashCode();
      return hash * 31 + this.tablist.hashCode();
   }

   @Override
   public boolean equals(@Nullable Object other) {
      if (this == other) {
         return true;
      } else if (!(other instanceof WebsocketOverlay)) {
         return false;
      } else {
         WebsocketOverlay websocketOverlay = (WebsocketOverlay)other;
         if (!Intrinsics.areEqual(this.general, websocketOverlay.general)) {
            return false;
         } else if (!Intrinsics.areEqual(this.modes, websocketOverlay.modes)) {
            return false;
         } else {
            return Intrinsics.areEqual(this.columns, websocketOverlay.columns) && Intrinsics.areEqual(this.tablist, websocketOverlay.tablist);
         }
      }
   }

   @JvmStatic
   public static final void writeSelf(WebsocketOverlay websocketOverlay, CompositeEncoder compositeEncoder, SerialDescriptor serialDescriptor) {
      if (compositeEncoder.shouldEncodeElementDefault(serialDescriptor, 0) || !Intrinsics.areEqual(websocketOverlay.general, new WebsocketOverlayGeneral(null, null, null, null, null, 31, null))) {
         compositeEncoder.encodeSerializableElement(serialDescriptor, 0, OverlayConfigGrouping.INSTANCE, websocketOverlay.general);
      }

      if (compositeEncoder.shouldEncodeElementDefault(serialDescriptor, 1) || !Intrinsics.areEqual(websocketOverlay.modes, new WebsocketModeSpecifics(null, null, null, 7, null))) {
         compositeEncoder.encodeSerializableElement(serialDescriptor, 1, WebsocketModeSpecificsSerializer.INSTANCE, websocketOverlay.modes);
      }

      if (compositeEncoder.shouldEncodeElementDefault(serialDescriptor, 2) || !Intrinsics.areEqual(websocketOverlay.columns, new WebsocketModeColumns(null, null, null, 7, null))) {
         compositeEncoder.encodeSerializableElement(serialDescriptor, 2, WebsocketModeColumnsSerializer.INSTANCE, websocketOverlay.columns);
      }

      if (compositeEncoder.shouldEncodeElementDefault(serialDescriptor, 3) || !Intrinsics.areEqual(websocketOverlay.tablist, new WebsocketTabList(null, null, null, 7, null))) {
         compositeEncoder.encodeSerializableElement(serialDescriptor, 3, HudConfigGrouping.INSTANCE, websocketOverlay.tablist);
      }
   }

   public WebsocketOverlay(
      int mask,
      WebsocketOverlayGeneral general,
      WebsocketModeSpecifics modes,
      WebsocketModeColumns columns,
      WebsocketTabList tablist,
      SerializationConstructorMarker serializationConstructorMarker
   ) {
      super();
      if ((0 & mask) != 0) {
         PluginExceptionsKt.throwMissingFieldException(mask, 0, WebsocketOverlaySerializer.INSTANCE.getDescriptor());
      }

      if ((mask & 1) == 0) {
         this.general = new WebsocketOverlayGeneral(null, null, null, null, null, 31, null);
      } else {
         this.general = general;
      }

      if ((mask & 2) == 0) {
         this.modes = new WebsocketModeSpecifics(null, null, null, 7, null);
      } else {
         this.modes = modes;
      }

      if ((mask & 4) == 0) {
         this.columns = new WebsocketModeColumns(null, null, null, 7, null);
      } else {
         this.columns = columns;
      }

      if ((mask & 8) == 0) {
         this.tablist = new WebsocketTabList(null, null, null, 7, null);
      } else {
         this.tablist = tablist;
      }
   }

   public WebsocketOverlay() {
      this(null, null, null, null, 15, null);
   }
}
