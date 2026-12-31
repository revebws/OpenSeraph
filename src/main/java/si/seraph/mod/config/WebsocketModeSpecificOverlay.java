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
public final class WebsocketModeSpecificOverlay {
   @NotNull
   public static final WebsocketModeSpecificOverlayCompanion Companion = new WebsocketModeSpecificOverlayCompanion(null);
   private final boolean enabled;
   @NotNull
   private final List<WebsocketHighlightRule> highlightRules;
   private final boolean compactMode;
   private final int compactModeStat;
   private final boolean tablistOverride;
   @NotNull
   private final WebsocketTabList tablist;
   @JvmField
   @NotNull
   private static final Lazy<KSerializer<Object>>[] childSerializerCache;

   public WebsocketModeSpecificOverlay(
      boolean enabled,
      @NotNull List<WebsocketHighlightRule> highlightRules,
      boolean compactMode,
      int compactModeStat,
      boolean tablistOverride,
      @NotNull WebsocketTabList tablist
   ) {
      this.enabled = enabled;
      this.highlightRules = highlightRules;
      this.compactMode = compactMode;
      this.compactModeStat = compactModeStat;
      this.tablistOverride = tablistOverride;
      this.tablist = tablist;
   }

   public WebsocketModeSpecificOverlay(
      boolean enabled,
      List highlightRules,
      boolean compactMode,
      int compactModeStat,
      boolean tablistOverride,
      WebsocketTabList websocketTabList,
      int mask,
      DefaultConstructorMarker defaultConstructorMarker
   ) {
      this(
         (mask & 1) != 0 || enabled,
         ((mask & 2) != 0) ? CollectionsKt.emptyList() : highlightRules,
         (mask & 4) == 0 && compactMode,
         ((mask & 8) != 0) ? 3 : compactModeStat,
         (mask & 16) == 0 && tablistOverride,
         ((mask & 32) != 0) ? new WebsocketTabList(null, null, null, 7, null) : websocketTabList
      );
   }

   public final boolean isEnabled() {
      return this.enabled;
   }

   @NotNull
   public final List<WebsocketHighlightRule> getHighlightRules() {
      return this.highlightRules;
   }

   public final boolean isCompactMode() {
      return this.compactMode;
   }

   public final int getCompactModeStat() {
      return this.compactModeStat;
   }

   public final boolean isTablistOverride() {
      return this.tablistOverride;
   }

   @NotNull
   public final WebsocketTabList getTablist() {
      return this.tablist;
   }

   public final boolean component1() {
      return this.enabled;
   }

   @NotNull
   public final List<WebsocketHighlightRule> component2() {
      return this.highlightRules;
   }

   public final boolean component3() {
      return this.compactMode;
   }

   public final int component4() {
      return this.compactModeStat;
   }

   public final boolean component5() {
      return this.tablistOverride;
   }

   @NotNull
   public final WebsocketTabList component6() {
      return this.tablist;
   }

   @NotNull
   public final WebsocketModeSpecificOverlay copy(
      boolean enabled, @NotNull List<WebsocketHighlightRule> highlightRules, boolean compactMode, int compactModeStat, boolean tablistOverride, @NotNull WebsocketTabList tablist
   ) {
      return new WebsocketModeSpecificOverlay(enabled, highlightRules, compactMode, compactModeStat, tablistOverride, tablist);
   }

   @NotNull
   @Override
   public String toString() {
      return "WebsocketModeSpecificOverlay(enabled="
         + this.enabled
         + ", highlightRules="
         + this.highlightRules
         + ", compactMode="
         + this.compactMode
         + ", compactModeStat="
         + this.compactModeStat
         + ", tablistOverride="
         + this.tablistOverride
         + ", tablist="
         + this.tablist
         + ')';
   }

   @Override
   public int hashCode() {
      int hash = Boolean.hashCode(this.enabled);
      hash = hash * 31 + this.highlightRules.hashCode();
      hash = hash * 31 + Boolean.hashCode(this.compactMode);
      hash = hash * 31 + Integer.hashCode(this.compactModeStat);
      hash = hash * 31 + Boolean.hashCode(this.tablistOverride);
      return hash * 31 + this.tablist.hashCode();
   }

   @Override
   public boolean equals(@Nullable Object other) {
      if (this == other) {
         return true;
      } else if (!(other instanceof WebsocketModeSpecificOverlay)) {
         return false;
      } else {
         WebsocketModeSpecificOverlay websocketModeSpecificOverlay = (WebsocketModeSpecificOverlay)other;
         if (this.enabled != websocketModeSpecificOverlay.enabled) {
            return false;
         } else if (!Intrinsics.areEqual(this.highlightRules, websocketModeSpecificOverlay.highlightRules)) {
            return false;
         } else if (this.compactMode != websocketModeSpecificOverlay.compactMode) {
            return false;
         } else if (this.compactModeStat != websocketModeSpecificOverlay.compactModeStat) {
            return false;
         } else {
            return this.tablistOverride == websocketModeSpecificOverlay.tablistOverride && Intrinsics.areEqual(this.tablist, websocketModeSpecificOverlay.tablist);
         }
      }
   }

   @JvmStatic
   public static final void writeSelf(
      WebsocketModeSpecificOverlay websocketModeSpecificOverlay, CompositeEncoder compositeEncoder, SerialDescriptor serialDescriptor
   ) {
      Lazy[] serializers = childSerializerCache;
      if (compositeEncoder.shouldEncodeElementDefault(serialDescriptor, 0) || !websocketModeSpecificOverlay.enabled) {
         compositeEncoder.encodeBooleanElement(serialDescriptor, 0, websocketModeSpecificOverlay.enabled);
      }

      if (compositeEncoder.shouldEncodeElementDefault(serialDescriptor, 1) || !Intrinsics.areEqual(websocketModeSpecificOverlay.highlightRules, CollectionsKt.emptyList())) {
         compositeEncoder.encodeSerializableElement(
            serialDescriptor, 1, (SerializationStrategy<? super List<WebsocketHighlightRule>>)serializers[1].getValue(), websocketModeSpecificOverlay.highlightRules
         );
      }

      if (compositeEncoder.shouldEncodeElementDefault(serialDescriptor, 2) || websocketModeSpecificOverlay.compactMode) {
         compositeEncoder.encodeBooleanElement(serialDescriptor, 2, websocketModeSpecificOverlay.compactMode);
      }

      if (compositeEncoder.shouldEncodeElementDefault(serialDescriptor, 3) || websocketModeSpecificOverlay.compactModeStat != 3) {
         compositeEncoder.encodeIntElement(serialDescriptor, 3, websocketModeSpecificOverlay.compactModeStat);
      }

      if (compositeEncoder.shouldEncodeElementDefault(serialDescriptor, 4) || websocketModeSpecificOverlay.tablistOverride) {
         compositeEncoder.encodeBooleanElement(serialDescriptor, 4, websocketModeSpecificOverlay.tablistOverride);
      }

      if (compositeEncoder.shouldEncodeElementDefault(serialDescriptor, 5) || !Intrinsics.areEqual(websocketModeSpecificOverlay.tablist, new WebsocketTabList(null, null, null, 7, null))) {
         compositeEncoder.encodeSerializableElement(serialDescriptor, 5, HudConfigGrouping.INSTANCE, websocketModeSpecificOverlay.tablist);
      }
   }

   public WebsocketModeSpecificOverlay(
      int mask,
      boolean enabled,
      List highlightRules,
      boolean compactMode,
      int compactModeStat,
      boolean tablistOverride,
      WebsocketTabList tablist,
      SerializationConstructorMarker serializationConstructorMarker
   ) {
      super();
      if ((0 & mask) != 0) {
         PluginExceptionsKt.throwMissingFieldException(mask, 0, WebsocketModeSpecificOverlaySerializer.INSTANCE.getDescriptor());
      }

      if ((mask & 1) == 0) {
         this.enabled = true;
      } else {
         this.enabled = enabled;
      }

      if ((mask & 2) == 0) {
         this.highlightRules = CollectionsKt.emptyList();
      } else {
         this.highlightRules = highlightRules;
      }

      if ((mask & 4) == 0) {
         this.compactMode = false;
      } else {
         this.compactMode = compactMode;
      }

      if ((mask & 8) == 0) {
         this.compactModeStat = 3;
      } else {
         this.compactModeStat = compactModeStat;
      }

      if ((mask & 16) == 0) {
         this.tablistOverride = false;
      } else {
         this.tablistOverride = tablistOverride;
      }

      if ((mask & 32) == 0) {
         this.tablist = new WebsocketTabList(null, null, null, 7, null);
      } else {
         this.tablist = tablist;
      }
   }

   public WebsocketModeSpecificOverlay() {
      this(false, null, false, 0, false, null, 63, null);
   }

   public static final Lazy[] getChildSerializerCache() {
      return childSerializerCache;
   }

   static {
      Lazy[] serializers = new Lazy[]{
         null,
         LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, () -> new ArrayListSerializer<>(WebsocketHighlightRuleSerializer.INSTANCE)),
         null,
         null,
         null,
         null
      };
      childSerializerCache = serializers;
   }
}
