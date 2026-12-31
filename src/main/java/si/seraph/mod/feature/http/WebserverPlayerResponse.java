package si.seraph.mod.feature.http;

import java.util.List;

import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.JvmField;
import kotlin.jvm.JvmStatic;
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
public final class WebserverPlayerResponse {
   @NotNull
   public static final WebserverPlayerResponseCompanion Companion = new WebserverPlayerResponseCompanion(null);
   @NotNull
   private final List<WebserverPlayerEntry> players;
   @JvmField
   @NotNull
   private static final Lazy<KSerializer<Object>>[] childSerializerCache;

   public WebserverPlayerResponse(@NotNull List<WebserverPlayerEntry> players) {
      this.players = players;
   }

   @NotNull
   public final List<WebserverPlayerEntry> getPlayers() {
      return this.players;
   }

   @NotNull
   public final List<WebserverPlayerEntry> component1() {
      return this.players;
   }

   @NotNull
   public final WebserverPlayerResponse copy(@NotNull List<WebserverPlayerEntry> players) {
      return new WebserverPlayerResponse(players);
   }

   @NotNull
   @Override
   public String toString() {
      return "WebserverPlayerResponse(players=" + this.players + ')';
   }

   @Override
   public int hashCode() {
      return this.players.hashCode();
   }

   @Override
   public boolean equals(@Nullable Object other) {
      if (this == other) {
         return true;
      } else if (!(other instanceof WebserverPlayerResponse)) {
         return false;
      } else {
         WebserverPlayerResponse webserverPlayerResponse = (WebserverPlayerResponse)other;
         return Intrinsics.areEqual(this.players, webserverPlayerResponse.players);
      }
   }

   @JvmStatic
   public static final void writeSelf(WebserverPlayerResponse webserverPlayerResponse, CompositeEncoder compositeEncoder, SerialDescriptor serialDescriptor) {
      Lazy[] serializers = childSerializerCache;
      compositeEncoder.encodeSerializableElement(
         serialDescriptor, 0, (SerializationStrategy<? super List<WebserverPlayerEntry>>)serializers[0].getValue(), webserverPlayerResponse.players
      );
   }

   public WebserverPlayerResponse(int mask, List players, SerializationConstructorMarker serializationConstructorMarker) {
      super();
      if (1 != (1 & mask)) {
         PluginExceptionsKt.throwMissingFieldException(mask, 1, WebserverPlayerResponseSerializer.INSTANCE.getDescriptor());
      }

      this.players = players;
   }

   public static final Lazy[] getChildSerializerCache() {
      return childSerializerCache;
   }

   static {
      Lazy[] serializers = new Lazy[]{LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, () -> new ArrayListSerializer<>(WebserverPlayerEntrySerializer.INSTANCE))};
      childSerializerCache = serializers;
   }
}
