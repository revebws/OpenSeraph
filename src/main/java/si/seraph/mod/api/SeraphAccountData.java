package si.seraph.mod.api;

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
public final class SeraphAccountData {
   @NotNull
   public static final SeraphAccountDataCompanion Companion = new SeraphAccountDataCompanion(null);
   @NotNull
   private final String owner;
   @NotNull
   private final String discordId;
   @NotNull
   private final String apiKey;
   @NotNull
   private final String keyType;
   private final boolean isEnabled;
   @NotNull
   private final String hypixelApiKey;
   @NotNull
   private final String manageUrl;

   public SeraphAccountData(
      @NotNull String owner,
      @NotNull String discordId,
      @NotNull String apiKey,
      @NotNull String keyType,
      boolean isEnabled,
      @NotNull String hypixelApiKey,
      @NotNull String manageUrl
   ) {
      this.owner = owner;
      this.discordId = discordId;
      this.apiKey = apiKey;
      this.keyType = keyType;
      this.isEnabled = isEnabled;
      this.hypixelApiKey = hypixelApiKey;
      this.manageUrl = manageUrl;
   }

   public SeraphAccountData(
      String owner, String discordId, String apiKey, String keyType, boolean isEnabled, String hypixelApiKey, String manageUrl, int mask, DefaultConstructorMarker defaultConstructorMarker
   ) {
      this(
         ((mask & 1) != 0) ? "" : owner,
         ((mask & 2) != 0) ? "" : discordId,
         ((mask & 4) != 0) ? "" : apiKey,
         ((mask & 8) != 0) ? "" : keyType,
         (mask & 16) != 0 || isEnabled,
         ((mask & 32) != 0) ? "" : hypixelApiKey,
         ((mask & 64) != 0) ? "" : manageUrl
      );
   }

   @NotNull
   public final String getOwner() {
      return this.owner;
   }

   @NotNull
   public final String getDiscordId() {
      return this.discordId;
   }

   @NotNull
   public final String getApiKey() {
      return this.apiKey;
   }

   @NotNull
   public final String getKeyType() {
      return this.keyType;
   }

   public final boolean isEnabled() {
      return this.isEnabled;
   }

   @NotNull
   public final String getHypixelApiKey() {
      return this.hypixelApiKey;
   }

   @NotNull
   public final String getManageUrl() {
      return this.manageUrl;
   }

   @NotNull
   public final String component1() {
      return this.owner;
   }

   @NotNull
   public final String component2() {
      return this.discordId;
   }

   @NotNull
   public final String component3() {
      return this.apiKey;
   }

   @NotNull
   public final String component4() {
      return this.keyType;
   }

   public final boolean component5() {
      return this.isEnabled;
   }

   @NotNull
   public final String component6() {
      return this.hypixelApiKey;
   }

   @NotNull
   public final String component7() {
      return this.manageUrl;
   }

   @NotNull
   public final SeraphAccountData copy(
      @NotNull String owner,
      @NotNull String discordId,
      @NotNull String apiKey,
      @NotNull String keyType,
      boolean isEnabled,
      @NotNull String hypixelApiKey,
      @NotNull String manageUrl
   ) {
      return new SeraphAccountData(owner, discordId, apiKey, keyType, isEnabled, hypixelApiKey, manageUrl);
   }

   @NotNull
   @Override
   public String toString() {
      return "SeraphAccountData(owner="
         + this.owner
         + ", discordId="
         + this.discordId
         + ", apiKey="
         + this.apiKey
         + ", keyType="
         + this.keyType
         + ", isEnabled="
         + this.isEnabled
         + ", hypixelApiKey="
         + this.hypixelApiKey
         + ", manageUrl="
         + this.manageUrl
         + ')';
   }

   @Override
   public int hashCode() {
      int hash = this.owner.hashCode();
      hash = hash * 31 + this.discordId.hashCode();
      hash = hash * 31 + this.apiKey.hashCode();
      hash = hash * 31 + this.keyType.hashCode();
      hash = hash * 31 + Boolean.hashCode(this.isEnabled);
      hash = hash * 31 + this.hypixelApiKey.hashCode();
      return hash * 31 + this.manageUrl.hashCode();
   }

   @Override
   public boolean equals(@Nullable Object other) {
      if (this == other) {
         return true;
      } else if (!(other instanceof SeraphAccountData)) {
         return false;
      } else {
         SeraphAccountData seraphAccountData = (SeraphAccountData)other;
         if (!Intrinsics.areEqual(this.owner, seraphAccountData.owner)) {
            return false;
         } else if (!Intrinsics.areEqual(this.discordId, seraphAccountData.discordId)) {
            return false;
         } else if (!Intrinsics.areEqual(this.apiKey, seraphAccountData.apiKey)) {
            return false;
         } else if (!Intrinsics.areEqual(this.keyType, seraphAccountData.keyType)) {
            return false;
         } else if (this.isEnabled != seraphAccountData.isEnabled) {
            return false;
         } else {
            return Intrinsics.areEqual(this.hypixelApiKey, seraphAccountData.hypixelApiKey) && Intrinsics.areEqual(this.manageUrl, seraphAccountData.manageUrl);
         }
      }
   }

   @JvmStatic
   public static final void writeSelf(SeraphAccountData seraphAccountData, CompositeEncoder compositeEncoder, SerialDescriptor serialDescriptor) {
      if (compositeEncoder.shouldEncodeElementDefault(serialDescriptor, 0) || !Intrinsics.areEqual(seraphAccountData.owner, "")) {
         compositeEncoder.encodeStringElement(serialDescriptor, 0, seraphAccountData.owner);
      }

      if (compositeEncoder.shouldEncodeElementDefault(serialDescriptor, 1) || !Intrinsics.areEqual(seraphAccountData.discordId, "")) {
         compositeEncoder.encodeStringElement(serialDescriptor, 1, seraphAccountData.discordId);
      }

      if (compositeEncoder.shouldEncodeElementDefault(serialDescriptor, 2) || !Intrinsics.areEqual(seraphAccountData.apiKey, "")) {
         compositeEncoder.encodeStringElement(serialDescriptor, 2, seraphAccountData.apiKey);
      }

      if (compositeEncoder.shouldEncodeElementDefault(serialDescriptor, 3) || !Intrinsics.areEqual(seraphAccountData.keyType, "")) {
         compositeEncoder.encodeStringElement(serialDescriptor, 3, seraphAccountData.keyType);
      }

      if (compositeEncoder.shouldEncodeElementDefault(serialDescriptor, 4) || !seraphAccountData.isEnabled) {
         compositeEncoder.encodeBooleanElement(serialDescriptor, 4, seraphAccountData.isEnabled);
      }

      if (compositeEncoder.shouldEncodeElementDefault(serialDescriptor, 5) || !Intrinsics.areEqual(seraphAccountData.hypixelApiKey, "")) {
         compositeEncoder.encodeStringElement(serialDescriptor, 5, seraphAccountData.hypixelApiKey);
      }

      if (compositeEncoder.shouldEncodeElementDefault(serialDescriptor, 6) || !Intrinsics.areEqual(seraphAccountData.manageUrl, "")) {
         compositeEncoder.encodeStringElement(serialDescriptor, 6, seraphAccountData.manageUrl);
      }
   }

   public SeraphAccountData(
      int mask,
      String owner,
      String discordId,
      String apiKey,
      String keyType,
      boolean isEnabled,
      String hypixelApiKey,
      String manageUrl,
      SerializationConstructorMarker serializationConstructorMarker
   ) {
      super();
      if ((0 & mask) != 0) {
         PluginExceptionsKt.throwMissingFieldException(mask, 0, SeraphAccountDataSerializer.INSTANCE.getDescriptor());
      }

      if ((mask & 1) == 0) {
         this.owner = "";
      } else {
         this.owner = owner;
      }

      if ((mask & 2) == 0) {
         this.discordId = "";
      } else {
         this.discordId = discordId;
      }

      if ((mask & 4) == 0) {
         this.apiKey = "";
      } else {
         this.apiKey = apiKey;
      }

      if ((mask & 8) == 0) {
         this.keyType = "";
      } else {
         this.keyType = keyType;
      }

      if ((mask & 16) == 0) {
         this.isEnabled = true;
      } else {
         this.isEnabled = isEnabled;
      }

      if ((mask & 32) == 0) {
         this.hypixelApiKey = "";
      } else {
         this.hypixelApiKey = hypixelApiKey;
      }

      if ((mask & 64) == 0) {
         this.manageUrl = "";
      } else {
         this.manageUrl = manageUrl;
      }
   }

   public SeraphAccountData() {
      this(null, null, null, null, false, null, null, 127, null);
   }
}
