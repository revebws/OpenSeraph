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
public final class WebsocketTabList {
   @NotNull
   public static final WebsocketTabListCompanion Companion = new WebsocketTabListCompanion(null);
   @NotNull
   private final WebsocketTabListHeader header;
   @NotNull
   private final WebsocketTabListRows rows;
   @NotNull
   private final WebsocketTabListLayout layout;

   public WebsocketTabList(@NotNull WebsocketTabListHeader header, @NotNull WebsocketTabListRows rows, @NotNull WebsocketTabListLayout layout) {
      this.header = header;
      this.rows = rows;
      this.layout = layout;
   }

   public WebsocketTabList(
      WebsocketTabListHeader websocketTabListHeader,
      WebsocketTabListRows websocketTabListRows,
      WebsocketTabListLayout websocketTabListLayout,
      int mask,
      DefaultConstructorMarker defaultConstructorMarker
   ) {
      this(
         ((mask & 1) != 0) ? new WebsocketTabListHeader(false, false, null, null, 15, null) : websocketTabListHeader,
         ((mask & 2) != 0) ? new WebsocketTabListRows(false, false, 3, null) : websocketTabListRows,
         ((mask & 4) != 0) ? new WebsocketTabListLayout(0, 0, 0, 0, 0, 31, (DefaultConstructorMarker)null) : websocketTabListLayout
      );
   }

   @NotNull
   public final WebsocketTabListHeader getHeader() {
      return this.header;
   }

   @NotNull
   public final WebsocketTabListRows getRows() {
      return this.rows;
   }

   @NotNull
   public final WebsocketTabListLayout getLayout() {
      return this.layout;
   }

   @NotNull
   public final WebsocketTabListHeader component1() {
      return this.header;
   }

   @NotNull
   public final WebsocketTabListRows component2() {
      return this.rows;
   }

   @NotNull
   public final WebsocketTabListLayout component3() {
      return this.layout;
   }

   @NotNull
   public final WebsocketTabList copy(@NotNull WebsocketTabListHeader header, @NotNull WebsocketTabListRows rows, @NotNull WebsocketTabListLayout layout) {
      return new WebsocketTabList(header, rows, layout);
   }

   @NotNull
   @Override
   public String toString() {
      return "WebsocketTabList(header=" + this.header + ", rows=" + this.rows + ", layout=" + this.layout + ')';
   }

   @Override
   public int hashCode() {
      int hash = this.header.hashCode();
      hash = hash * 31 + this.rows.hashCode();
      return hash * 31 + this.layout.hashCode();
   }

   @Override
   public boolean equals(@Nullable Object other) {
      if (this == other) {
         return true;
      } else if (!(other instanceof WebsocketTabList)) {
         return false;
      } else {
         WebsocketTabList websocketTabList = (WebsocketTabList)other;
         if (!Intrinsics.areEqual(this.header, websocketTabList.header)) {
            return false;
         } else {
            return Intrinsics.areEqual(this.rows, websocketTabList.rows) && Intrinsics.areEqual(this.layout, websocketTabList.layout);
         }
      }
   }

   @JvmStatic
   public static final void writeSelf(WebsocketTabList websocketTabList, CompositeEncoder compositeEncoder, SerialDescriptor serialDescriptor) {
      if (compositeEncoder.shouldEncodeElementDefault(serialDescriptor, 0) || !Intrinsics.areEqual(websocketTabList.header, new WebsocketTabListHeader(false, false, null, null, 15, null))) {
         compositeEncoder.encodeSerializableElement(serialDescriptor, 0, WebsocketTabListHeaderSerializer.INSTANCE, websocketTabList.header);
      }

      if (compositeEncoder.shouldEncodeElementDefault(serialDescriptor, 1) || !Intrinsics.areEqual(websocketTabList.rows, new WebsocketTabListRows(false, false, 3, null))) {
         compositeEncoder.encodeSerializableElement(serialDescriptor, 1, WebsocketTabListRowsSerializer.INSTANCE, websocketTabList.rows);
      }

      if (compositeEncoder.shouldEncodeElementDefault(serialDescriptor, 2) || !Intrinsics.areEqual(websocketTabList.layout, new WebsocketTabListLayout(0, 0, 0, 0, 0, 31, (DefaultConstructorMarker)null))) {
         compositeEncoder.encodeSerializableElement(serialDescriptor, 2, WebsocketTabListLayoutSerializer.INSTANCE, websocketTabList.layout);
      }
   }

   public WebsocketTabList(
      int mask,
      WebsocketTabListHeader header,
      WebsocketTabListRows rows,
      WebsocketTabListLayout layout,
      SerializationConstructorMarker serializationConstructorMarker
   ) {
      super();
      if ((0 & mask) != 0) {
         PluginExceptionsKt.throwMissingFieldException(mask, 0, WebsocketTabListSerializer.INSTANCE.getDescriptor());
      }

      if ((mask & 1) == 0) {
         this.header = new WebsocketTabListHeader(false, false, null, null, 15, null);
      } else {
         this.header = header;
      }

      if ((mask & 2) == 0) {
         this.rows = new WebsocketTabListRows(false, false, 3, null);
      } else {
         this.rows = rows;
      }

      if ((mask & 4) == 0) {
         this.layout = new WebsocketTabListLayout(0, 0, 0, 0, 0, 31, (DefaultConstructorMarker)null);
      } else {
         this.layout = layout;
      }
   }

   public WebsocketTabList() {
      this(null, null, null, 7, null);
   }
}
