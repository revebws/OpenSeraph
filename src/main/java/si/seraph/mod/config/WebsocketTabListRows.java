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
public final class WebsocketTabListRows {
   @NotNull
   public static final WebsocketTabListRowsCompanion Companion = new WebsocketTabListRowsCompanion(null);
   private final boolean showPlayerHeads;
   private final boolean showPingBars;

   public WebsocketTabListRows(boolean showPlayerHeads, boolean showPingBars) {
      this.showPlayerHeads = showPlayerHeads;
      this.showPingBars = showPingBars;
   }

   public WebsocketTabListRows(boolean showPlayerHeads, boolean showPingBars, int mask, DefaultConstructorMarker defaultConstructorMarker) {
      this((mask & 1) != 0 || showPlayerHeads, (mask & 2) == 0 && showPingBars);
   }

   public final boolean isShowPlayerHeads() {
      return this.showPlayerHeads;
   }

   public final boolean isShowPingBars() {
      return this.showPingBars;
   }

   public final boolean component1() {
      return this.showPlayerHeads;
   }

   public final boolean component2() {
      return this.showPingBars;
   }

   @NotNull
   public final WebsocketTabListRows copy(boolean showPlayerHeads, boolean showPingBars) {
      return new WebsocketTabListRows(showPlayerHeads, showPingBars);
   }

   @NotNull
   @Override
   public String toString() {
      return "WebsocketTabListRows(showPlayerHeads=" + this.showPlayerHeads + ", showPingBars=" + this.showPingBars + ')';
   }

   @Override
   public int hashCode() {
      int hash = Boolean.hashCode(this.showPlayerHeads);
      return hash * 31 + Boolean.hashCode(this.showPingBars);
   }

   @Override
   public boolean equals(@Nullable Object other) {
      if (this == other) {
         return true;
      } else if (!(other instanceof WebsocketTabListRows)) {
         return false;
      } else {
         WebsocketTabListRows websocketTabListRows = (WebsocketTabListRows)other;
         return this.showPlayerHeads == websocketTabListRows.showPlayerHeads && this.showPingBars == websocketTabListRows.showPingBars;
      }
   }

   @JvmStatic
   public static final void writeSelf(WebsocketTabListRows websocketTabListRows, CompositeEncoder compositeEncoder, SerialDescriptor serialDescriptor) {
      if (compositeEncoder.shouldEncodeElementDefault(serialDescriptor, 0) || !websocketTabListRows.showPlayerHeads) {
         compositeEncoder.encodeBooleanElement(serialDescriptor, 0, websocketTabListRows.showPlayerHeads);
      }

      if (compositeEncoder.shouldEncodeElementDefault(serialDescriptor, 1) || websocketTabListRows.showPingBars) {
         compositeEncoder.encodeBooleanElement(serialDescriptor, 1, websocketTabListRows.showPingBars);
      }
   }

   public WebsocketTabListRows(int mask, boolean showPlayerHeads, boolean showPingBars, SerializationConstructorMarker serializationConstructorMarker) {
      super();
      if ((0 & mask) != 0) {
         PluginExceptionsKt.throwMissingFieldException(mask, 0, WebsocketTabListRowsSerializer.INSTANCE.getDescriptor());
      }

      if ((mask & 1) == 0) {
         this.showPlayerHeads = true;
      } else {
         this.showPlayerHeads = showPlayerHeads;
      }

      if ((mask & 2) == 0) {
         this.showPingBars = false;
      } else {
         this.showPingBars = showPingBars;
      }
   }

   public WebsocketTabListRows() {
      this(false, false, 3, null);
   }
}
