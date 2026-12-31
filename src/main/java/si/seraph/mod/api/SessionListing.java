package si.seraph.mod.api;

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
final class SessionListing {
   @NotNull
   public static final SessionListingCompanion Companion = new SessionListingCompanion(null);
   @NotNull
   private final List<SeraphSessionSummary> sessions;
   @JvmField
   @NotNull
   private static final Lazy<KSerializer<Object>>[] childSerializerCache;

   public SessionListing(@NotNull List<SeraphSessionSummary> sessions) {
      this.sessions = sessions;
   }

   public SessionListing(List sessions, int mask, DefaultConstructorMarker defaultConstructorMarker) {
      this(((mask & 1) != 0) ? CollectionsKt.emptyList() : sessions);
   }

   @NotNull
   public final List<SeraphSessionSummary> getSessions() {
      return this.sessions;
   }

   @NotNull
   public final List<SeraphSessionSummary> component1() {
      return this.sessions;
   }

   @NotNull
   public final SessionListing copy(@NotNull List<SeraphSessionSummary> sessions) {
      return new SessionListing(sessions);
   }

   @NotNull
   @Override
   public String toString() {
      return "SessionListing(sessions=" + this.sessions + ')';
   }

   @Override
   public int hashCode() {
      return this.sessions.hashCode();
   }

   @Override
   public boolean equals(@Nullable Object other) {
      if (this == other) {
         return true;
      } else if (!(other instanceof SessionListing)) {
         return false;
      } else {
         SessionListing sessionListing = (SessionListing)other;
         return Intrinsics.areEqual(this.sessions, sessionListing.sessions);
      }
   }

   @JvmStatic
   public static final void writeSelf(SessionListing sessionListing, CompositeEncoder compositeEncoder, SerialDescriptor serialDescriptor) {
      Lazy[] serializers = childSerializerCache;
      if (compositeEncoder.shouldEncodeElementDefault(serialDescriptor, 0) || !Intrinsics.areEqual(sessionListing.sessions, CollectionsKt.emptyList())) {
         compositeEncoder.encodeSerializableElement(
            serialDescriptor, 0, (SerializationStrategy<? super List<SeraphSessionSummary>>)serializers[0].getValue(), sessionListing.sessions
         );
      }
   }

   public SessionListing(int mask, List sessions, SerializationConstructorMarker serializationConstructorMarker) {
      super();
      if ((0 & mask) != 0) {
         PluginExceptionsKt.throwMissingFieldException(mask, 0, SessionListingSerializer.INSTANCE.getDescriptor());
      }

      if ((mask & 1) == 0) {
         this.sessions = CollectionsKt.emptyList();
      } else {
         this.sessions = sessions;
      }
   }

   public SessionListing() {
      this(null, 1, null);
   }

   public static final Lazy[] getChildSerializerCache() {
      return childSerializerCache;
   }

   static {
      Lazy[] serializers = new Lazy[]{LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, () -> new ArrayListSerializer<>(SeraphSessionSummarySerializer.INSTANCE))};
      childSerializerCache = serializers;
   }
}
