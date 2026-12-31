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
public final class WebsocketConfig {
   @NotNull
   public static final WebsocketConfigCompanion Companion = new WebsocketConfigCompanion(null);
   @NotNull
   private final WebsocketAnticheat anticheat;
   @NotNull
   private final WebsocketOverlay overlay;
   @NotNull
   private final WebsocketApiConfig api;
   @NotNull
   private final WebsocketMisc misc;
   @NotNull
   private final WebsocketTags tags;
   @NotNull
   private final WebsocketExperiments experiments;
   @NotNull
   private final WebsocketPlugins plugins;

   public WebsocketConfig(
      @NotNull WebsocketAnticheat anticheat,
      @NotNull WebsocketOverlay overlay,
      @NotNull WebsocketApiConfig api,
      @NotNull WebsocketMisc misc,
      @NotNull WebsocketTags tags,
      @NotNull WebsocketExperiments experiments,
      @NotNull WebsocketPlugins plugins
   ) {
      this.anticheat = anticheat;
      this.overlay = overlay;
      this.api = api;
      this.misc = misc;
      this.tags = tags;
      this.experiments = experiments;
      this.plugins = plugins;
   }

   public WebsocketConfig(
      WebsocketAnticheat websocketAnticheat,
      WebsocketOverlay websocketOverlay,
      WebsocketApiConfig websocketApiConfig,
      WebsocketMisc websocketMisc,
      WebsocketTags websocketTags,
      WebsocketExperiments websocketExperiments,
      WebsocketPlugins websocketPlugins,
      int mask,
      DefaultConstructorMarker defaultConstructorMarker
   ) {
      this(
         ((mask & 1) != 0) ? new WebsocketAnticheat(null, null, null, 7, null) : websocketAnticheat,
         ((mask & 2) != 0) ? new WebsocketOverlay(null, null, null, null, 15, null) : websocketOverlay,
         ((mask & 4) != 0) ? new WebsocketApiConfig(null, null, false, 7, null) : websocketApiConfig,
         ((mask & 8) != 0) ? new WebsocketMisc(null, null, null, 7, null) : websocketMisc,
         ((mask & 16) != 0) ? new WebsocketTags(null, null, null, null, 15, null) : websocketTags,
         ((mask & 32) != 0) ? new WebsocketExperiments(false, false, false, 7, null) : websocketExperiments,
         ((mask & 64) != 0) ? new WebsocketPlugins(false, null, 3, null) : websocketPlugins
      );
   }

   @NotNull
   public final WebsocketAnticheat getAnticheat() {
      return this.anticheat;
   }

   @NotNull
   public final WebsocketOverlay getOverlay() {
      return this.overlay;
   }

   @NotNull
   public final WebsocketApiConfig getApi() {
      return this.api;
   }

   @NotNull
   public final WebsocketMisc getMisc() {
      return this.misc;
   }

   @NotNull
   public final WebsocketTags getTags() {
      return this.tags;
   }

   @NotNull
   public final WebsocketExperiments getExperiments() {
      return this.experiments;
   }

   @NotNull
   public final WebsocketPlugins getPlugins() {
      return this.plugins;
   }

   @NotNull
   public final WebsocketAnticheat component1() {
      return this.anticheat;
   }

   @NotNull
   public final WebsocketOverlay component2() {
      return this.overlay;
   }

   @NotNull
   public final WebsocketApiConfig component3() {
      return this.api;
   }

   @NotNull
   public final WebsocketMisc component4() {
      return this.misc;
   }

   @NotNull
   public final WebsocketTags component5() {
      return this.tags;
   }

   @NotNull
   public final WebsocketExperiments component6() {
      return this.experiments;
   }

   @NotNull
   public final WebsocketPlugins component7() {
      return this.plugins;
   }

   @NotNull
   public final WebsocketConfig copy(
      @NotNull WebsocketAnticheat anticheat,
      @NotNull WebsocketOverlay overlay,
      @NotNull WebsocketApiConfig api,
      @NotNull WebsocketMisc misc,
      @NotNull WebsocketTags tags,
      @NotNull WebsocketExperiments experiments,
      @NotNull WebsocketPlugins plugins
   ) {
      return new WebsocketConfig(anticheat, overlay, api, misc, tags, experiments, plugins);
   }

   public static WebsocketConfig copy$default(
      WebsocketConfig websocketConfig,
      WebsocketAnticheat websocketAnticheat,
      WebsocketOverlay websocketOverlay,
      WebsocketApiConfig websocketApiConfig,
      WebsocketMisc websocketMisc,
      WebsocketTags websocketTags,
      WebsocketExperiments websocketExperiments,
      WebsocketPlugins websocketPlugins,
      int mask,
      Object unused
   ) {
      if ((mask & 1) != 0) {
         websocketAnticheat = websocketConfig.anticheat;
      }

      if ((mask & 2) != 0) {
         websocketOverlay = websocketConfig.overlay;
      }

      if ((mask & 4) != 0) {
         websocketApiConfig = websocketConfig.api;
      }

      if ((mask & 8) != 0) {
         websocketMisc = websocketConfig.misc;
      }

      if ((mask & 16) != 0) {
         websocketTags = websocketConfig.tags;
      }

      if ((mask & 32) != 0) {
         websocketExperiments = websocketConfig.experiments;
      }

      if ((mask & 64) != 0) {
         websocketPlugins = websocketConfig.plugins;
      }

      return websocketConfig.copy(
         websocketAnticheat, websocketOverlay, websocketApiConfig, websocketMisc, websocketTags, websocketExperiments, websocketPlugins
      );
   }

   @NotNull
   @Override
   public String toString() {
      return "WebsocketConfig(anticheat="
         + this.anticheat
         + ", overlay="
         + this.overlay
         + ", api="
         + this.api
         + ", misc="
         + this.misc
         + ", tags="
         + this.tags
         + ", experiments="
         + this.experiments
         + ", plugins="
         + this.plugins
         + ')';
   }

   @Override
   public int hashCode() {
      int hash = this.anticheat.hashCode();
      hash = hash * 31 + this.overlay.hashCode();
      hash = hash * 31 + this.api.hashCode();
      hash = hash * 31 + this.misc.hashCode();
      hash = hash * 31 + this.tags.hashCode();
      hash = hash * 31 + this.experiments.hashCode();
      return hash * 31 + this.plugins.hashCode();
   }

   @Override
   public boolean equals(@Nullable Object other) {
      if (this == other) {
         return true;
      } else if (!(other instanceof WebsocketConfig)) {
         return false;
      } else {
         WebsocketConfig websocketConfig = (WebsocketConfig)other;
         if (!Intrinsics.areEqual(this.anticheat, websocketConfig.anticheat)) {
            return false;
         } else if (!Intrinsics.areEqual(this.overlay, websocketConfig.overlay)) {
            return false;
         } else if (!Intrinsics.areEqual(this.api, websocketConfig.api)) {
            return false;
         } else if (!Intrinsics.areEqual(this.misc, websocketConfig.misc)) {
            return false;
         } else if (!Intrinsics.areEqual(this.tags, websocketConfig.tags)) {
            return false;
         } else {
            return Intrinsics.areEqual(this.experiments, websocketConfig.experiments) && Intrinsics.areEqual(this.plugins, websocketConfig.plugins);
         }
      }
   }

   @JvmStatic
   public static final void writeSelf(WebsocketConfig websocketConfig, CompositeEncoder compositeEncoder, SerialDescriptor serialDescriptor) {
      if (compositeEncoder.shouldEncodeElementDefault(serialDescriptor, 0) || !Intrinsics.areEqual(websocketConfig.anticheat, new WebsocketAnticheat(null, null, null, 7, null))) {
         compositeEncoder.encodeSerializableElement(serialDescriptor, 0, AnticheatConfigGrouping.INSTANCE, websocketConfig.anticheat);
      }

      if (compositeEncoder.shouldEncodeElementDefault(serialDescriptor, 1) || !Intrinsics.areEqual(websocketConfig.overlay, new WebsocketOverlay(null, null, null, null, 15, null))) {
         compositeEncoder.encodeSerializableElement(serialDescriptor, 1, WebsocketOverlaySerializer.INSTANCE, websocketConfig.overlay);
      }

      if (compositeEncoder.shouldEncodeElementDefault(serialDescriptor, 2) || !Intrinsics.areEqual(websocketConfig.api, new WebsocketApiConfig(null, null, false, 7, null))) {
         compositeEncoder.encodeSerializableElement(serialDescriptor, 2, WebsocketApiConfigSerializer.INSTANCE, websocketConfig.api);
      }

      if (compositeEncoder.shouldEncodeElementDefault(serialDescriptor, 3) || !Intrinsics.areEqual(websocketConfig.misc, new WebsocketMisc(null, null, null, 7, null))) {
         compositeEncoder.encodeSerializableElement(serialDescriptor, 3, WebsocketMiscSerializer.INSTANCE, websocketConfig.misc);
      }

      if (compositeEncoder.shouldEncodeElementDefault(serialDescriptor, 4) || !Intrinsics.areEqual(websocketConfig.tags, new WebsocketTags(null, null, null, null, 15, null))) {
         compositeEncoder.encodeSerializableElement(serialDescriptor, 4, AlertConfigGrouping.INSTANCE, websocketConfig.tags);
      }

      if (compositeEncoder.shouldEncodeElementDefault(serialDescriptor, 5) || !Intrinsics.areEqual(websocketConfig.experiments, new WebsocketExperiments(false, false, false, 7, null))) {
         compositeEncoder.encodeSerializableElement(serialDescriptor, 5, WebsocketExperimentsSerializer.INSTANCE, websocketConfig.experiments);
      }

      if (compositeEncoder.shouldEncodeElementDefault(serialDescriptor, 6) || !Intrinsics.areEqual(websocketConfig.plugins, new WebsocketPlugins(false, null, 3, null))) {
         compositeEncoder.encodeSerializableElement(serialDescriptor, 6, WebsocketPluginsSerializer.INSTANCE, websocketConfig.plugins);
      }
   }

   public WebsocketConfig(
      int mask,
      WebsocketAnticheat anticheat,
      WebsocketOverlay overlay,
      WebsocketApiConfig api,
      WebsocketMisc misc,
      WebsocketTags tags,
      WebsocketExperiments experiments,
      WebsocketPlugins plugins,
      SerializationConstructorMarker serializationConstructorMarker
   ) {
      super();
      if ((0 & mask) != 0) {
         PluginExceptionsKt.throwMissingFieldException(mask, 0, WebsocketConfigSerializer.INSTANCE.getDescriptor());
      }

      if ((mask & 1) == 0) {
         this.anticheat = new WebsocketAnticheat(null, null, null, 7, null);
      } else {
         this.anticheat = anticheat;
      }

      if ((mask & 2) == 0) {
         this.overlay = new WebsocketOverlay(null, null, null, null, 15, null);
      } else {
         this.overlay = overlay;
      }

      if ((mask & 4) == 0) {
         this.api = new WebsocketApiConfig(null, null, false, 7, null);
      } else {
         this.api = api;
      }

      if ((mask & 8) == 0) {
         this.misc = new WebsocketMisc(null, null, null, 7, null);
      } else {
         this.misc = misc;
      }

      if ((mask & 16) == 0) {
         this.tags = new WebsocketTags(null, null, null, null, 15, null);
      } else {
         this.tags = tags;
      }

      if ((mask & 32) == 0) {
         this.experiments = new WebsocketExperiments(false, false, false, 7, null);
      } else {
         this.experiments = experiments;
      }

      if ((mask & 64) == 0) {
         this.plugins = new WebsocketPlugins(false, null, 3, null);
      } else {
         this.plugins = plugins;
      }
   }

   public WebsocketConfig() {
      this(null, null, null, null, null, null, null, 127, null);
   }
}
