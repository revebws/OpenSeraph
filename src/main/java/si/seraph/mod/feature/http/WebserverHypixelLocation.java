package si.seraph.mod.feature.http;

import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.CompositeEncoder;
import kotlinx.serialization.internal.PluginExceptionsKt;
import kotlinx.serialization.internal.SerializationConstructorMarker;
import kotlinx.serialization.internal.StringSerializer;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Serializable
public final class WebserverHypixelLocation {
   @NotNull
   public static final WebserverHypixelLocationCompanion Companion = new WebserverHypixelLocationCompanion(null);
   @Nullable
   private final String serverType;
   @Nullable
   private final String lobbyName;
   @Nullable
   private final String mode;

   public WebserverHypixelLocation(@Nullable String serverType, @Nullable String lobbyName, @Nullable String mode) {
      this.serverType = serverType;
      this.lobbyName = lobbyName;
      this.mode = mode;
   }

   @Nullable
   public final String getServerType() {
      return this.serverType;
   }

   @Nullable
   public final String getLobbyName() {
      return this.lobbyName;
   }

   @Nullable
   public final String getMode() {
      return this.mode;
   }

   @Nullable
   public final String component1() {
      return this.serverType;
   }

   @Nullable
   public final String component2() {
      return this.lobbyName;
   }

   @Nullable
   public final String component3() {
      return this.mode;
   }

   @NotNull
   public final WebserverHypixelLocation copy(@Nullable String serverType, @Nullable String lobbyName, @Nullable String mode) {
      return new WebserverHypixelLocation(serverType, lobbyName, mode);
   }

   @NotNull
   @Override
   public String toString() {
      return "WebserverHypixelLocation(serverType=" + this.serverType + ", lobbyName=" + this.lobbyName + ", mode=" + this.mode + ')';
   }

   @Override
   public int hashCode() {
      int hash = this.serverType == null ? 0 : this.serverType.hashCode();
      hash = hash * 31 + (this.lobbyName == null ? 0 : this.lobbyName.hashCode());
      return hash * 31 + (this.mode == null ? 0 : this.mode.hashCode());
   }

   @Override
   public boolean equals(@Nullable Object other) {
      if (this == other) {
         return true;
      } else if (!(other instanceof WebserverHypixelLocation)) {
         return false;
      } else {
         WebserverHypixelLocation webserverHypixelLocation = (WebserverHypixelLocation)other;
         if (!Intrinsics.areEqual(this.serverType, webserverHypixelLocation.serverType)) {
            return false;
         } else {
            return Intrinsics.areEqual(this.lobbyName, webserverHypixelLocation.lobbyName) && Intrinsics.areEqual(this.mode, webserverHypixelLocation.mode);
         }
      }
   }

   @JvmStatic
   public static final void writeSelf(WebserverHypixelLocation webserverHypixelLocation, CompositeEncoder compositeEncoder, SerialDescriptor serialDescriptor) {
      compositeEncoder.encodeNullableSerializableElement(serialDescriptor, 0, StringSerializer.INSTANCE, webserverHypixelLocation.serverType);
      compositeEncoder.encodeNullableSerializableElement(serialDescriptor, 1, StringSerializer.INSTANCE, webserverHypixelLocation.lobbyName);
      compositeEncoder.encodeNullableSerializableElement(serialDescriptor, 2, StringSerializer.INSTANCE, webserverHypixelLocation.mode);
   }

   public WebserverHypixelLocation(int mask, String serverType, String lobbyName, String mode, SerializationConstructorMarker serializationConstructorMarker) {
      super();
      if (7 != (7 & mask)) {
         PluginExceptionsKt.throwMissingFieldException(mask, 7, WebserverHypixelLocationSerializer.INSTANCE.getDescriptor());
      }

      this.serverType = serverType;
      this.lobbyName = lobbyName;
      this.mode = mode;
   }
}
