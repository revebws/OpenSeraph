package si.seraph.mod.config;

import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmField;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.SerializationStrategy;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.CompositeEncoder;
import kotlinx.serialization.internal.PluginExceptionsKt;
import kotlinx.serialization.internal.SerializationConstructorMarker;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Serializable
public final class WebsocketModeColumns {
   @NotNull
   public static final WebsocketModeColumnsCompanion Companion = new WebsocketModeColumnsCompanion(null);
   @NotNull
   private final WebsocketColumnsGroup<WebsocketBedwarsColumns> bw;
   @NotNull
   private final WebsocketColumnsGroup<WebsocketSkywarsColumns> sw;
   @NotNull
   private final WebsocketColumnsGroup<WebsocketDuelsColumns> duels;
   @JvmField
   @NotNull
   private static final Lazy<KSerializer<Object>>[] childSerializerCache;

   public WebsocketModeColumns(
      @NotNull WebsocketColumnsGroup<WebsocketBedwarsColumns> bw,
      @NotNull WebsocketColumnsGroup<WebsocketSkywarsColumns> sw,
      @NotNull WebsocketColumnsGroup<WebsocketDuelsColumns> duels
   ) {
      this.bw = bw;
      this.sw = sw;
      this.duels = duels;
   }

   public WebsocketModeColumns(
      WebsocketColumnsGroup websocketColumnsGroup,
      WebsocketColumnsGroup sw,
      WebsocketColumnsGroup duels,
      int mask,
      DefaultConstructorMarker defaultConstructorMarker
   ) {
      this(
         ((mask & 1) != 0) ? new WebsocketColumnsGroup<>(
            CollectionsKt.listOf(new String[]{"stars", "name", "hp", "finals", "fkdr", "wins", "wlr", "beds", "bblr", "ping", "tags", "ws", "kdr"}), new WebsocketBedwarsColumns(null, null, null, null, null, null, null, null, null, null, null, 2047, null)
         ) : websocketColumnsGroup,
         ((mask & 2) != 0) ? new WebsocketColumnsGroup<>(
            CollectionsKt.listOf(new String[]{"level", "name", "hp", "wins", "kills", "kdr", "wlr", "ping", "tags"}), new WebsocketSkywarsColumns(null, null, null, null, null, null, null, null, null, 511, null)
         ) : sw,
         ((mask & 4) != 0) ? new WebsocketColumnsGroup<>(
            CollectionsKt.listOf(new String[]{"name", "hp", "wins", "kills", "kdr", "wlr", "ping", "tags"}), new WebsocketDuelsColumns(null, null, null, null, null, null, null, null, 255, null)
         ) : duels
      );
   }

   @NotNull
   public final WebsocketColumnsGroup<WebsocketBedwarsColumns> getBw() {
      return this.bw;
   }

   @NotNull
   public final WebsocketColumnsGroup<WebsocketSkywarsColumns> getSw() {
      return this.sw;
   }

   @NotNull
   public final WebsocketColumnsGroup<WebsocketDuelsColumns> getDuels() {
      return this.duels;
   }

   @NotNull
   public final WebsocketColumnsGroup<WebsocketBedwarsColumns> component1() {
      return this.bw;
   }

   @NotNull
   public final WebsocketColumnsGroup<WebsocketSkywarsColumns> component2() {
      return this.sw;
   }

   @NotNull
   public final WebsocketColumnsGroup<WebsocketDuelsColumns> component3() {
      return this.duels;
   }

   @NotNull
   public final WebsocketModeColumns copy(
      @NotNull WebsocketColumnsGroup<WebsocketBedwarsColumns> bw,
      @NotNull WebsocketColumnsGroup<WebsocketSkywarsColumns> sw,
      @NotNull WebsocketColumnsGroup<WebsocketDuelsColumns> duels
   ) {
      return new WebsocketModeColumns(bw, sw, duels);
   }

   @NotNull
   @Override
   public String toString() {
      return "WebsocketModeColumns(bw=" + this.bw + ", sw=" + this.sw + ", duels=" + this.duels + ')';
   }

   @Override
   public int hashCode() {
      int hash = this.bw.hashCode();
      hash = hash * 31 + this.sw.hashCode();
      return hash * 31 + this.duels.hashCode();
   }

   @Override
   public boolean equals(@Nullable Object other) {
      if (this == other) {
         return true;
      } else if (!(other instanceof WebsocketModeColumns)) {
         return false;
      } else {
         WebsocketModeColumns websocketModeColumns = (WebsocketModeColumns)other;
         if (!Intrinsics.areEqual(this.bw, websocketModeColumns.bw)) {
            return false;
         } else {
            return Intrinsics.areEqual(this.sw, websocketModeColumns.sw) && Intrinsics.areEqual(this.duels, websocketModeColumns.duels);
         }
      }
   }

   @JvmStatic
   public static final void writeSelf(WebsocketModeColumns websocketModeColumns, CompositeEncoder compositeEncoder, SerialDescriptor serialDescriptor) {
      Lazy[] serializers = childSerializerCache;
      boolean shouldEncode;
      if (compositeEncoder.shouldEncodeElementDefault(serialDescriptor, 0)) {
         shouldEncode = true;
      } else {
         WebsocketColumnsGroup websocketColumnsGroup = websocketModeColumns.bw;
         String[] bedwarsDefaultColumns = new String[]{"stars", "name", "hp", "finals", "fkdr", "wins", "wlr", "beds", "bblr", "ping", "tags", "ws", "kdr"};
         shouldEncode = !Intrinsics.areEqual(
            websocketColumnsGroup,
            new WebsocketColumnsGroup<>(
               CollectionsKt.listOf(bedwarsDefaultColumns), new WebsocketBedwarsColumns(null, null, null, null, null, null, null, null, null, null, null, 2047, null)
            )
         );
      }

      if (shouldEncode) {
         compositeEncoder.encodeSerializableElement(
            serialDescriptor, 0, (SerializationStrategy<? super WebsocketColumnsGroup<WebsocketBedwarsColumns>>)serializers[0].getValue(), websocketModeColumns.bw
         );
      }

      if (compositeEncoder.shouldEncodeElementDefault(serialDescriptor, 1)) {
         shouldEncode = true;
      } else {
         WebsocketColumnsGroup sw = websocketModeColumns.sw;
         String[] skywarsDefaultColumns = new String[]{"level", "name", "hp", "wins", "kills", "kdr", "wlr", "ping", "tags"};
         shouldEncode = !Intrinsics.areEqual(
            sw,
            new WebsocketColumnsGroup<>(
               CollectionsKt.listOf(skywarsDefaultColumns), new WebsocketSkywarsColumns(null, null, null, null, null, null, null, null, null, 511, null)
            )
         );
      }

      if (shouldEncode) {
         compositeEncoder.encodeSerializableElement(
            serialDescriptor, 1, (SerializationStrategy<? super WebsocketColumnsGroup<WebsocketSkywarsColumns>>)serializers[1].getValue(), websocketModeColumns.sw
         );
      }

      if (compositeEncoder.shouldEncodeElementDefault(serialDescriptor, 2)) {
         shouldEncode = true;
      } else {
         WebsocketColumnsGroup duels = websocketModeColumns.duels;
         String[] duelsDefaultColumns = new String[]{"name", "hp", "wins", "kills", "kdr", "wlr", "ping", "tags"};
         shouldEncode = !Intrinsics.areEqual(
            duels,
            new WebsocketColumnsGroup<>(CollectionsKt.listOf(duelsDefaultColumns), new WebsocketDuelsColumns(null, null, null, null, null, null, null, null, 255, null))
         );
      }

      if (shouldEncode) {
         compositeEncoder.encodeSerializableElement(
            serialDescriptor, 2, (SerializationStrategy<? super WebsocketColumnsGroup<WebsocketDuelsColumns>>)serializers[2].getValue(), websocketModeColumns.duels
         );
      }
   }

   public WebsocketModeColumns(
      int mask, WebsocketColumnsGroup bw, WebsocketColumnsGroup sw, WebsocketColumnsGroup duels, SerializationConstructorMarker serializationConstructorMarker
   ) {
      super();
      if ((0 & mask) != 0) {
         PluginExceptionsKt.throwMissingFieldException(mask, 0, WebsocketModeColumnsSerializer.INSTANCE.getDescriptor());
      }

      if ((mask & 1) == 0) {
         String[] bedwarsDefaultColumns = new String[]{"stars", "name", "hp", "finals", "fkdr", "wins", "wlr", "beds", "bblr", "ping", "tags", "ws", "kdr"};
         this.bw = new WebsocketColumnsGroup<>(
            CollectionsKt.listOf(bedwarsDefaultColumns), new WebsocketBedwarsColumns(null, null, null, null, null, null, null, null, null, null, null, 2047, null)
         );
      } else {
         this.bw = bw;
      }

      if ((mask & 2) == 0) {
         String[] skywarsDefaultColumns = new String[]{"level", "name", "hp", "wins", "kills", "kdr", "wlr", "ping", "tags"};
         this.sw = new WebsocketColumnsGroup<>(
            CollectionsKt.listOf(skywarsDefaultColumns), new WebsocketSkywarsColumns(null, null, null, null, null, null, null, null, null, 511, null)
         );
      } else {
         this.sw = sw;
      }

      if ((mask & 4) == 0) {
         String[] duelsDefaultColumns = new String[]{"name", "hp", "wins", "kills", "kdr", "wlr", "ping", "tags"};
         this.duels = new WebsocketColumnsGroup<>(
            CollectionsKt.listOf(duelsDefaultColumns), new WebsocketDuelsColumns(null, null, null, null, null, null, null, null, 255, null)
         );
      } else {
         this.duels = duels;
      }
   }

   public WebsocketModeColumns() {
      this(null, null, null, 7, null);
   }

   public static final Lazy[] getChildSerializerCache() {
      return childSerializerCache;
   }

   static {
      Lazy[] serializers = new Lazy[]{
         LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, () -> WebsocketColumnsGroup.Companion.serializer(WebsocketBedwarsColumnsSerializer.INSTANCE)),
         LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, () -> WebsocketColumnsGroup.Companion.serializer(WebsocketSkywarsColumnsSerializer.INSTANCE)),
         LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, () -> WebsocketColumnsGroup.Companion.serializer(WebsocketDuelsColumnsSerializer.INSTANCE))
      };
      childSerializerCache = serializers;
   }
}
