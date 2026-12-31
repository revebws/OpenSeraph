package si.seraph.mod.api;

import java.util.List;

import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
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
import kotlinx.serialization.internal.SerializationConstructorMarker;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Serializable
public final class CustomTagResponse {
   @NotNull
   public static final CustomTagResponseCompanion Companion = new CustomTagResponseCompanion(null);
   @Nullable
   private final List<CustomTagSchema> tags;
   @JvmField
   @NotNull
   private static final Lazy<KSerializer<Object>>[] childSerializerCache;
   private static final String TO_STRING_PREFIX = "CustomTagResponse(tags=";

   public CustomTagResponse(@Nullable List<CustomTagSchema> tags) {
      this.tags = tags;
   }

   public CustomTagResponse(List tags, int mask, DefaultConstructorMarker defaultConstructorMarker) {
      this(((mask & 1) != 0) ? null : tags);
   }

   @Nullable
   public final List<CustomTagSchema> getTags() {
      return this.tags;
   }

   @Nullable
   public final List<CustomTagSchema> component1() {
      return this.tags;
   }

   @NotNull
   public final CustomTagResponse copy(@Nullable List<CustomTagSchema> tags) {
      return new CustomTagResponse(tags);
   }

   @NotNull
   @Override
   public String toString() {
      return TO_STRING_PREFIX + this.tags + ')';
   }

   @Override
   public int hashCode() {
      return this.tags == null ? 0 : this.tags.hashCode();
   }

   @Override
   public boolean equals(@Nullable Object other) {
      if (this == other) {
         return true;
      } else if (!(other instanceof CustomTagResponse)) {
         return false;
      } else {
         CustomTagResponse customTagResponse = (CustomTagResponse)other;
         return Intrinsics.areEqual(this.tags, customTagResponse.tags);
      }
   }

   @JvmStatic
   public static final void writeSelf(CustomTagResponse customTagResponse, CompositeEncoder compositeEncoder, SerialDescriptor serialDescriptor) {
      Lazy[] serializers = childSerializerCache;
      if (compositeEncoder.shouldEncodeElementDefault(serialDescriptor, 0) || customTagResponse.tags != null) {
         compositeEncoder.encodeNullableSerializableElement(
            serialDescriptor, 0, (SerializationStrategy<? super List<CustomTagSchema>>)serializers[0].getValue(), customTagResponse.tags
         );
      }
   }

   public CustomTagResponse(int mask, List tags, SerializationConstructorMarker serializationConstructorMarker) {
      super();
      if ((0 & mask) != 0) {
         PluginExceptionsKt.throwMissingFieldException(mask, 0, CustomTagResponseSerializer.INSTANCE.getDescriptor());
      }

      if ((mask & 1) == 0) {
         this.tags = null;
      } else {
         this.tags = tags;
      }
   }

   public CustomTagResponse() {
      this(null, 1, null);
   }

   public static final Lazy[] getChildSerializerCache() {
      return childSerializerCache;
   }

   static {
      Lazy[] serializers = new Lazy[]{LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, () -> new ArrayListSerializer<>(CustomTagSchemaSerializer.INSTANCE))};
      childSerializerCache = serializers;
   }
}
