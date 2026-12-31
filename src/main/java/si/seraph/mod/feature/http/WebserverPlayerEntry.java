package si.seraph.mod.feature.http;

import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.uuid.Uuid;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.CompositeEncoder;
import kotlinx.serialization.internal.PluginExceptionsKt;
import kotlinx.serialization.internal.SerializationConstructorMarker;
import kotlinx.serialization.internal.StringSerializer;
import kotlinx.serialization.internal.UuidSerializer;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Serializable
public final class WebserverPlayerEntry {
   @NotNull
   public static final WebserverPlayerEntryCompanion Companion = new WebserverPlayerEntryCompanion(null);
   @NotNull
   private final Uuid id;
   @NotNull
   private final String name;
   @Nullable
   private final String displayName;

   public WebserverPlayerEntry(@NotNull Uuid id, @NotNull String name, @Nullable String displayName) {
      this.id = id;
      this.name = name;
      this.displayName = displayName;
   }

   public WebserverPlayerEntry(Uuid uuid, String name, String displayName, int mask, DefaultConstructorMarker defaultConstructorMarker) {
      this(uuid, name, ((mask & 4) != 0) ? null : displayName);
   }

   @NotNull
   public final Uuid getId() {
      return this.id;
   }

   @NotNull
   public final String getName() {
      return this.name;
   }

   @Nullable
   public final String getDisplayName() {
      return this.displayName;
   }

   @NotNull
   public final Uuid component1() {
      return this.id;
   }

   @NotNull
   public final String component2() {
      return this.name;
   }

   @Nullable
   public final String component3() {
      return this.displayName;
   }

   @NotNull
   public final WebserverPlayerEntry copy(@NotNull Uuid id, @NotNull String name, @Nullable String displayName) {
      return new WebserverPlayerEntry(id, name, displayName);
   }

   @NotNull
   @Override
   public String toString() {
      return "WebserverPlayerEntry(id=" + this.id + ", name=" + this.name + ", displayName=" + this.displayName + ')';
   }

   @Override
   public int hashCode() {
      int hash = this.id.hashCode();
      hash = hash * 31 + this.name.hashCode();
      return hash * 31 + (this.displayName == null ? 0 : this.displayName.hashCode());
   }

   @Override
   public boolean equals(@Nullable Object other) {
      if (this == other) {
         return true;
      } else if (!(other instanceof WebserverPlayerEntry)) {
         return false;
      } else {
         WebserverPlayerEntry webserverPlayerEntry = (WebserverPlayerEntry)other;
         if (!Intrinsics.areEqual(this.id, webserverPlayerEntry.id)) {
            return false;
         } else {
            return Intrinsics.areEqual(this.name, webserverPlayerEntry.name) && Intrinsics.areEqual(this.displayName, webserverPlayerEntry.displayName);
         }
      }
   }

   @JvmStatic
   public static final void writeSelf(WebserverPlayerEntry webserverPlayerEntry, CompositeEncoder compositeEncoder, SerialDescriptor serialDescriptor) {
      compositeEncoder.encodeSerializableElement(serialDescriptor, 0, UuidSerializer.INSTANCE, webserverPlayerEntry.id);
      compositeEncoder.encodeStringElement(serialDescriptor, 1, webserverPlayerEntry.name);
      if (compositeEncoder.shouldEncodeElementDefault(serialDescriptor, 2) || webserverPlayerEntry.displayName != null) {
         compositeEncoder.encodeNullableSerializableElement(serialDescriptor, 2, StringSerializer.INSTANCE, webserverPlayerEntry.displayName);
      }
   }

   public WebserverPlayerEntry(int mask, Uuid id, String name, String displayName, SerializationConstructorMarker serializationConstructorMarker) {
      super();
      if (3 != (3 & mask)) {
         PluginExceptionsKt.throwMissingFieldException(mask, 3, WebserverPlayerEntrySerializer.INSTANCE.getDescriptor());
      }

      this.id = id;
      this.name = name;
      if ((mask & 4) == 0) {
         this.displayName = null;
      } else {
         this.displayName = displayName;
      }
   }
}
