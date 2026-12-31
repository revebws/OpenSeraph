package si.seraph.mod.config;

import java.util.List;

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
import kotlinx.serialization.internal.ArrayListSerializer;
import kotlinx.serialization.internal.PluginExceptionsKt;
import kotlinx.serialization.internal.PluginGeneratedSerialDescriptor;
import kotlinx.serialization.internal.SerializationConstructorMarker;
import kotlinx.serialization.internal.StringSerializer;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Serializable
public final class WebsocketColumnsGroup<T> {
   @NotNull
   public static final WebsocketColumnsGroupCompanion Companion = new WebsocketColumnsGroupCompanion(null);
   @NotNull
   private final List<String> columnsFormat;
   private final T colors;
   @JvmField
   @NotNull
   private static final Lazy<KSerializer<Object>>[] childSerializerCache;
   @JvmField
   @NotNull
   private static final SerialDescriptor serialDescriptor;

   public WebsocketColumnsGroup(@NotNull List<String> columnsFormat, T colors) {
      this.columnsFormat = columnsFormat;
      this.colors = colors;
   }

   public WebsocketColumnsGroup(List columnsFormat, Object colors, int mask, DefaultConstructorMarker defaultConstructorMarker) {
      this(((mask & 1) != 0) ? CollectionsKt.emptyList() : columnsFormat, (T)colors);
   }

   @NotNull
   public final List<String> getColumnsFormat() {
      return this.columnsFormat;
   }

   public final T getColors() {
      return this.colors;
   }

   @NotNull
   public final List<String> component1() {
      return this.columnsFormat;
   }

   public final T component2() {
      return this.colors;
   }

   @NotNull
   public final WebsocketColumnsGroup<T> copy(@NotNull List<String> columnsFormat, T colors) {
      return new WebsocketColumnsGroup<>(columnsFormat, colors);
   }

   @NotNull
   @Override
   public String toString() {
      return "WebsocketColumnsGroup(columnsFormat=" + this.columnsFormat + ", colors=" + this.colors + ')';
   }

   @Override
   public int hashCode() {
      int hash = this.columnsFormat.hashCode();
      return hash * 31 + (this.colors == null ? 0 : this.colors.hashCode());
   }

   @Override
   public boolean equals(@Nullable Object other) {
      if (this == other) {
         return true;
      } else if (!(other instanceof WebsocketColumnsGroup)) {
         return false;
      } else {
         WebsocketColumnsGroup websocketColumnsGroup = (WebsocketColumnsGroup)other;
         return Intrinsics.areEqual(this.columnsFormat, websocketColumnsGroup.columnsFormat) && Intrinsics.areEqual(this.colors, websocketColumnsGroup.colors);
      }
   }

   @JvmStatic
   public static final void writeSelf(
      WebsocketColumnsGroup websocketColumnsGroup, CompositeEncoder compositeEncoder, SerialDescriptor serialDescriptor, KSerializer kSerializer
   ) {
      Lazy[] serializers = childSerializerCache;
      if (compositeEncoder.shouldEncodeElementDefault(serialDescriptor, 0) || !Intrinsics.areEqual(websocketColumnsGroup.columnsFormat, CollectionsKt.emptyList())) {
         compositeEncoder.encodeSerializableElement(
            serialDescriptor, 0, (SerializationStrategy)serializers[0].getValue(), websocketColumnsGroup.columnsFormat
         );
      }

      compositeEncoder.encodeSerializableElement(serialDescriptor, 1, kSerializer, websocketColumnsGroup.colors);
   }

   public WebsocketColumnsGroup(int mask, List columnsFormat, Object colors, SerializationConstructorMarker serializationConstructorMarker) {
      super();
      if (2 != (2 & mask)) {
         PluginExceptionsKt.throwMissingFieldException(mask, 2, serialDescriptor);
      }

      if ((mask & 1) == 0) {
         this.columnsFormat = CollectionsKt.emptyList();
      } else {
         this.columnsFormat = columnsFormat;
      }

      this.colors = (T)colors;
   }

   public static final Lazy[] getChildSerializerCache() {
      return childSerializerCache;
   }

   static {
      Lazy[] serializers = new Lazy[]{LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, () -> new ArrayListSerializer<>(StringSerializer.INSTANCE)), null};
      childSerializerCache = serializers;
      PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = new PluginGeneratedSerialDescriptor("si.seraph.B.V.N", null, 2);
      pluginGeneratedSerialDescriptor.addElement("columns_format", true);
      pluginGeneratedSerialDescriptor.addElement("colors", false);
      serialDescriptor = pluginGeneratedSerialDescriptor;
   }
}
