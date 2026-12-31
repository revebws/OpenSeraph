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
import kotlinx.serialization.internal.SerializationConstructorMarker;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Serializable
public final class WebsocketAutotext {
   @NotNull
   public static final WebsocketAutotextCompanion Companion = new WebsocketAutotextCompanion(null);
   private final boolean autotextEnabled;
   private final boolean autotextHypixelOnly;
   @NotNull
   private final List<WebsocketAutotextEntry> autotextEntries;
   @JvmField
   @NotNull
   private static final Lazy<KSerializer<Object>>[] childSerializerCache;

   public WebsocketAutotext(boolean autotextEnabled, boolean autotextHypixelOnly, @NotNull List<WebsocketAutotextEntry> autotextEntries) {
      this.autotextEnabled = autotextEnabled;
      this.autotextHypixelOnly = autotextHypixelOnly;
      this.autotextEntries = autotextEntries;
   }

   public WebsocketAutotext(boolean autotextEnabled, boolean autotextHypixelOnly, List autotextEntries, int mask, DefaultConstructorMarker defaultConstructorMarker) {
      this((mask & 1) != 0 || autotextEnabled, (mask & 2) != 0 || autotextHypixelOnly, ((mask & 4) != 0) ? CollectionsKt.emptyList() : autotextEntries);
   }

   public final boolean isAutotextEnabled() {
      return this.autotextEnabled;
   }

   public final boolean isAutotextHypixelOnly() {
      return this.autotextHypixelOnly;
   }

   @NotNull
   public final List<WebsocketAutotextEntry> getAutotextEntries() {
      return this.autotextEntries;
   }

   public final boolean component1() {
      return this.autotextEnabled;
   }

   public final boolean component2() {
      return this.autotextHypixelOnly;
   }

   @NotNull
   public final List<WebsocketAutotextEntry> component3() {
      return this.autotextEntries;
   }

   @NotNull
   public final WebsocketAutotext copy(boolean autotextEnabled, boolean autotextHypixelOnly, @NotNull List<WebsocketAutotextEntry> autotextEntries) {
      return new WebsocketAutotext(autotextEnabled, autotextHypixelOnly, autotextEntries);
   }

   @NotNull
   @Override
   public String toString() {
      return "WebsocketAutotext(autotextEnabled="
         + this.autotextEnabled
         + ", autotextHypixelOnly="
         + this.autotextHypixelOnly
         + ", autotextEntries="
         + this.autotextEntries
         + ')';
   }

   @Override
   public int hashCode() {
      int hash = Boolean.hashCode(this.autotextEnabled);
      hash = hash * 31 + Boolean.hashCode(this.autotextHypixelOnly);
      return hash * 31 + this.autotextEntries.hashCode();
   }

   @Override
   public boolean equals(@Nullable Object other) {
      if (this == other) {
         return true;
      } else if (!(other instanceof WebsocketAutotext)) {
         return false;
      } else {
         WebsocketAutotext websocketAutotext = (WebsocketAutotext)other;
         if (this.autotextEnabled != websocketAutotext.autotextEnabled) {
            return false;
         } else {
            return this.autotextHypixelOnly == websocketAutotext.autotextHypixelOnly && Intrinsics.areEqual(this.autotextEntries, websocketAutotext.autotextEntries);
         }
      }
   }

   @JvmStatic
   public static final void writeSelf(WebsocketAutotext websocketAutotext, CompositeEncoder compositeEncoder, SerialDescriptor serialDescriptor) {
      Lazy[] serializers = childSerializerCache;
      if (compositeEncoder.shouldEncodeElementDefault(serialDescriptor, 0) || !websocketAutotext.autotextEnabled) {
         compositeEncoder.encodeBooleanElement(serialDescriptor, 0, websocketAutotext.autotextEnabled);
      }

      if (compositeEncoder.shouldEncodeElementDefault(serialDescriptor, 1) || !websocketAutotext.autotextHypixelOnly) {
         compositeEncoder.encodeBooleanElement(serialDescriptor, 1, websocketAutotext.autotextHypixelOnly);
      }

      if (compositeEncoder.shouldEncodeElementDefault(serialDescriptor, 2) || !Intrinsics.areEqual(websocketAutotext.autotextEntries, CollectionsKt.emptyList())) {
         compositeEncoder.encodeSerializableElement(
            serialDescriptor, 2, (SerializationStrategy<? super List<WebsocketAutotextEntry>>)serializers[2].getValue(), websocketAutotext.autotextEntries
         );
      }
   }

   public WebsocketAutotext(
      int mask, boolean autotextEnabled, boolean autotextHypixelOnly, List autotextEntries, SerializationConstructorMarker serializationConstructorMarker
   ) {
      super();
      if ((0 & mask) != 0) {
         PluginExceptionsKt.throwMissingFieldException(mask, 0, WebsocketAutotextSerializer.INSTANCE.getDescriptor());
      }

      if ((mask & 1) == 0) {
         this.autotextEnabled = true;
      } else {
         this.autotextEnabled = autotextEnabled;
      }

      if ((mask & 2) == 0) {
         this.autotextHypixelOnly = true;
      } else {
         this.autotextHypixelOnly = autotextHypixelOnly;
      }

      if ((mask & 4) == 0) {
         this.autotextEntries = CollectionsKt.emptyList();
      } else {
         this.autotextEntries = autotextEntries;
      }
   }

   public WebsocketAutotext() {
      this(false, false, null, 7, null);
   }

   public static final Lazy[] getChildSerializerCache() {
      return childSerializerCache;
   }

   static {
      Lazy[] serializers = new Lazy[]{
         null, null, LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, () -> new ArrayListSerializer<>(WebsocketAutotextEntrySerializer.INSTANCE))
      };
      childSerializerCache = serializers;
   }
}
