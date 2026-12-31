package si.seraph.mod.config;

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
public final class WebsocketApiConfig {
   @NotNull
   public static final WebsocketApiConfigCompanion Companion = new WebsocketApiConfigCompanion(null);
   @NotNull
   private final String hypixelApiKey;
   @NotNull
   private final String hypixelCustomProxy;
   private final boolean useSeraphPlayerCache;

   public WebsocketApiConfig(@NotNull String hypixelApiKey, @NotNull String hypixelCustomProxy, boolean useSeraphPlayerCache) {
      this.hypixelApiKey = hypixelApiKey;
      this.hypixelCustomProxy = hypixelCustomProxy;
      this.useSeraphPlayerCache = useSeraphPlayerCache;
   }

   public WebsocketApiConfig(String hypixelApiKey, String hypixelCustomProxy, boolean useSeraphPlayerCache, int mask, DefaultConstructorMarker defaultConstructorMarker) {
      this(((mask & 1) != 0) ? "" : hypixelApiKey, ((mask & 2) != 0) ? "" : hypixelCustomProxy, (mask & 4) == 0 && useSeraphPlayerCache);
   }

   @NotNull
   public final String getHypixelApiKey() {
      return this.hypixelApiKey;
   }

   @NotNull
   public final String getHypixelCustomProxy() {
      return this.hypixelCustomProxy;
   }

   public final boolean isUseSeraphPlayerCache() {
      return this.useSeraphPlayerCache;
   }

   @NotNull
   public final String component1() {
      return this.hypixelApiKey;
   }

   @NotNull
   public final String component2() {
      return this.hypixelCustomProxy;
   }

   public final boolean component3() {
      return this.useSeraphPlayerCache;
   }

   @NotNull
   public final WebsocketApiConfig copy(@NotNull String hypixelApiKey, @NotNull String hypixelCustomProxy, boolean useSeraphPlayerCache) {
      return new WebsocketApiConfig(hypixelApiKey, hypixelCustomProxy, useSeraphPlayerCache);
   }

   public static WebsocketApiConfig copy$default(WebsocketApiConfig websocketApiConfig, String hypixelApiKey, String hypixelCustomProxy, boolean useSeraphPlayerCache, int mask, Object unused) {
      if ((mask & 1) != 0) {
         hypixelApiKey = websocketApiConfig.hypixelApiKey;
      }

      if ((mask & 2) != 0) {
         hypixelCustomProxy = websocketApiConfig.hypixelCustomProxy;
      }

      if ((mask & 4) != 0) {
         useSeraphPlayerCache = websocketApiConfig.useSeraphPlayerCache;
      }

      return websocketApiConfig.copy(hypixelApiKey, hypixelCustomProxy, useSeraphPlayerCache);
   }

   @NotNull
   @Override
   public String toString() {
      return "WebsocketApiConfig(hypixelApiKey="
         + this.hypixelApiKey
         + ", hypixelCustomProxy="
         + this.hypixelCustomProxy
         + ", useSeraphPlayerCache="
         + this.useSeraphPlayerCache
         + ')';
   }

   @Override
   public int hashCode() {
      int hash = this.hypixelApiKey.hashCode();
      hash = hash * 31 + this.hypixelCustomProxy.hashCode();
      return hash * 31 + Boolean.hashCode(this.useSeraphPlayerCache);
   }

   @Override
   public boolean equals(@Nullable Object other) {
      if (this == other) {
         return true;
      } else if (!(other instanceof WebsocketApiConfig)) {
         return false;
      } else {
         WebsocketApiConfig websocketApiConfig = (WebsocketApiConfig)other;
         if (!Intrinsics.areEqual(this.hypixelApiKey, websocketApiConfig.hypixelApiKey)) {
            return false;
         } else {
            return Intrinsics.areEqual(this.hypixelCustomProxy, websocketApiConfig.hypixelCustomProxy) && this.useSeraphPlayerCache == websocketApiConfig.useSeraphPlayerCache;
         }
      }
   }

   @JvmStatic
   public static final void writeSelf(WebsocketApiConfig websocketApiConfig, CompositeEncoder compositeEncoder, SerialDescriptor serialDescriptor) {
      if (compositeEncoder.shouldEncodeElementDefault(serialDescriptor, 0) || !Intrinsics.areEqual(websocketApiConfig.hypixelApiKey, "")) {
         compositeEncoder.encodeStringElement(serialDescriptor, 0, websocketApiConfig.hypixelApiKey);
      }

      if (compositeEncoder.shouldEncodeElementDefault(serialDescriptor, 1) || !Intrinsics.areEqual(websocketApiConfig.hypixelCustomProxy, "")) {
         compositeEncoder.encodeStringElement(serialDescriptor, 1, websocketApiConfig.hypixelCustomProxy);
      }

      if (compositeEncoder.shouldEncodeElementDefault(serialDescriptor, 2) || websocketApiConfig.useSeraphPlayerCache) {
         compositeEncoder.encodeBooleanElement(serialDescriptor, 2, websocketApiConfig.useSeraphPlayerCache);
      }
   }

   public WebsocketApiConfig(
      int mask, String hypixelApiKey, String hypixelCustomProxy, boolean useSeraphPlayerCache, SerializationConstructorMarker serializationConstructorMarker
   ) {
      super();
      if ((0 & mask) != 0) {
         PluginExceptionsKt.throwMissingFieldException(mask, 0, WebsocketApiConfigSerializer.INSTANCE.getDescriptor());
      }

      if ((mask & 1) == 0) {
         this.hypixelApiKey = "";
      } else {
         this.hypixelApiKey = hypixelApiKey;
      }

      if ((mask & 2) == 0) {
         this.hypixelCustomProxy = "";
      } else {
         this.hypixelCustomProxy = hypixelCustomProxy;
      }

      if ((mask & 4) == 0) {
         this.useSeraphPlayerCache = false;
      } else {
         this.useSeraphPlayerCache = useSeraphPlayerCache;
      }
   }

   public WebsocketApiConfig() {
      this(null, null, false, 7, null);
   }
}
