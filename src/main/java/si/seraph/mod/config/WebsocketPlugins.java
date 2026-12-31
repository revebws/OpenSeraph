package si.seraph.mod.config;

import java.util.Set;

import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.collections.SetsKt;
import kotlin.jvm.JvmField;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.SerializationStrategy;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.CompositeEncoder;
import kotlinx.serialization.internal.LinkedHashSetSerializer;
import kotlinx.serialization.internal.PluginExceptionsKt;
import kotlinx.serialization.internal.SerializationConstructorMarker;
import kotlinx.serialization.internal.StringSerializer;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Serializable
public final class WebsocketPlugins {
   @NotNull
   public static final WebsocketPluginsCompanion Companion = new WebsocketPluginsCompanion(null);
   private final boolean masterEnabled;
   @NotNull
   private final Set<String> enabledPlugins;
   @JvmField
   @NotNull
   private static final Lazy<KSerializer<Object>>[] childSerializerCache;

   public WebsocketPlugins(boolean masterEnabled, @NotNull Set<String> enabledPlugins) {
      this.masterEnabled = masterEnabled;
      this.enabledPlugins = enabledPlugins;
   }

   public WebsocketPlugins(boolean masterEnabled, Set enabledPlugins, int mask, DefaultConstructorMarker defaultConstructorMarker) {
      this((mask & 1) == 0 && masterEnabled, ((mask & 2) != 0) ? SetsKt.emptySet() : enabledPlugins);
   }

   public final boolean isMasterEnabled() {
      return this.masterEnabled;
   }

   @NotNull
   public final Set<String> getEnabledPlugins() {
      return this.enabledPlugins;
   }

   public final boolean component1() {
      return this.masterEnabled;
   }

   @NotNull
   public final Set<String> component2() {
      return this.enabledPlugins;
   }

   @NotNull
   public final WebsocketPlugins copy(boolean masterEnabled, @NotNull Set<String> enabledPlugins) {
      return new WebsocketPlugins(masterEnabled, enabledPlugins);
   }

   public static WebsocketPlugins copy$default(WebsocketPlugins websocketPlugins, boolean masterEnabled, Set enabledPlugins, int mask, Object unused) {
      if ((mask & 1) != 0) {
         masterEnabled = websocketPlugins.masterEnabled;
      }

      if ((mask & 2) != 0) {
         enabledPlugins = websocketPlugins.enabledPlugins;
      }

      return websocketPlugins.copy(masterEnabled, enabledPlugins);
   }

   @NotNull
   @Override
   public String toString() {
      return "WebsocketPlugins(masterEnabled=" + this.masterEnabled + ", enabledPlugins=" + this.enabledPlugins + ')';
   }

   @Override
   public int hashCode() {
      int hash = Boolean.hashCode(this.masterEnabled);
      return hash * 31 + this.enabledPlugins.hashCode();
   }

   @Override
   public boolean equals(@Nullable Object other) {
      if (this == other) {
         return true;
      } else if (!(other instanceof WebsocketPlugins)) {
         return false;
      } else {
         WebsocketPlugins websocketPlugins = (WebsocketPlugins)other;
         return this.masterEnabled == websocketPlugins.masterEnabled && Intrinsics.areEqual(this.enabledPlugins, websocketPlugins.enabledPlugins);
      }
   }

   @JvmStatic
   public static final void writeSelf(WebsocketPlugins websocketPlugins, CompositeEncoder compositeEncoder, SerialDescriptor serialDescriptor) {
      Lazy[] serializers = childSerializerCache;
      if (compositeEncoder.shouldEncodeElementDefault(serialDescriptor, 0) || websocketPlugins.masterEnabled) {
         compositeEncoder.encodeBooleanElement(serialDescriptor, 0, websocketPlugins.masterEnabled);
      }

      if (compositeEncoder.shouldEncodeElementDefault(serialDescriptor, 1) || !Intrinsics.areEqual(websocketPlugins.enabledPlugins, SetsKt.emptySet())) {
         compositeEncoder.encodeSerializableElement(
            serialDescriptor, 1, (SerializationStrategy<? super Set<String>>)serializers[1].getValue(), websocketPlugins.enabledPlugins
         );
      }
   }

   public WebsocketPlugins(int mask, boolean masterEnabled, Set enabledPlugins, SerializationConstructorMarker serializationConstructorMarker) {
      super();
      if ((0 & mask) != 0) {
         PluginExceptionsKt.throwMissingFieldException(mask, 0, WebsocketPluginsSerializer.INSTANCE.getDescriptor());
      }

      if ((mask & 1) == 0) {
         this.masterEnabled = false;
      } else {
         this.masterEnabled = masterEnabled;
      }

      if ((mask & 2) == 0) {
         this.enabledPlugins = SetsKt.emptySet();
      } else {
         this.enabledPlugins = enabledPlugins;
      }
   }

   public WebsocketPlugins() {
      this(false, null, 3, null);
   }

   public static final Lazy[] getChildSerializerCache() {
      return childSerializerCache;
   }

   static {
      Lazy[] serializers = new Lazy[]{null, LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, () -> new LinkedHashSetSerializer<>(StringSerializer.INSTANCE))};
      childSerializerCache = serializers;
   }
}
