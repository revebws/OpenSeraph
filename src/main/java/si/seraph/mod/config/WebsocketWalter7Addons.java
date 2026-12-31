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
import net.minecraft.util.EnumChatFormatting;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Serializable
public final class WebsocketWalter7Addons {
   @NotNull
   public static final WebsocketWalter7AddonsCompanion Companion = new WebsocketWalter7AddonsCompanion(null);
   private final boolean removeParticles;
   private final int nickGeneratorKeybind;
   @NotNull
   private final Set<AlertDisplayType> outOfArrowsReminderMode;
   private final boolean blockDroppingProtection;
   private final boolean betterTab;
   @NotNull
   private final Set<AlertDisplayType> miningFatigueNotifierMode;
   private final boolean showDistanceShot;
   @NotNull
   private final Set<AlertDisplayType> jumpBoostReminderMode;
   @NotNull
   private final String outOfArrowsReminderSound;
   @NotNull
   private final String jumpBoostReminderSound;
   @NotNull
   private final String miningFatigueNotifierSound;
   private final boolean muteOwnSteps;
   @NotNull
   private final Set<WebsocketEnumColourRule> distanceShotColour;
   @JvmField
   @NotNull
   private static final Lazy<KSerializer<Object>>[] childSerializerCache;

   public WebsocketWalter7Addons(
      boolean removeParticles,
      int nickGeneratorKeybind,
      @NotNull Set<? extends AlertDisplayType> outOfArrowsReminderMode,
      boolean blockDroppingProtection,
      boolean betterTab,
      @NotNull Set<? extends AlertDisplayType> miningFatigueNotifierMode,
      boolean showDistanceShot,
      @NotNull Set<? extends AlertDisplayType> jumpBoostReminderMode,
      @NotNull String outOfArrowsReminderSound,
      @NotNull String jumpBoostReminderSound,
      @NotNull String miningFatigueNotifierSound,
      boolean muteOwnSteps,
      @NotNull Set<WebsocketEnumColourRule> distanceShotColour
   ) {
      this.removeParticles = removeParticles;
      this.nickGeneratorKeybind = nickGeneratorKeybind;
      this.outOfArrowsReminderMode = (Set)outOfArrowsReminderMode;
      this.blockDroppingProtection = blockDroppingProtection;
      this.betterTab = betterTab;
      this.miningFatigueNotifierMode = (Set)miningFatigueNotifierMode;
      this.showDistanceShot = showDistanceShot;
      this.jumpBoostReminderMode = (Set)jumpBoostReminderMode;
      this.outOfArrowsReminderSound = outOfArrowsReminderSound;
      this.jumpBoostReminderSound = jumpBoostReminderSound;
      this.miningFatigueNotifierSound = miningFatigueNotifierSound;
      this.muteOwnSteps = muteOwnSteps;
      this.distanceShotColour = distanceShotColour;
   }

   public WebsocketWalter7Addons(
      boolean removeParticles,
      int nickGeneratorKeybind,
      Set outOfArrowsReminderMode,
      boolean blockDroppingProtection,
      boolean betterTab,
      Set miningFatigueNotifierMode,
      boolean showDistanceShot,
      Set jumpBoostReminderMode,
      String outOfArrowsReminderSound,
      String jumpBoostReminderSound,
      String miningFatigueNotifierSound,
      boolean muteOwnSteps,
      Set distanceShotColour,
      int mask,
      DefaultConstructorMarker defaultConstructorMarker
   ) {
      this(
         (mask & 1) == 0 && removeParticles,
         ((mask & 2) != 0) ? 0 : nickGeneratorKeybind,
         ((mask & 4) != 0) ? SetsKt.emptySet() : outOfArrowsReminderMode,
         (mask & 8) != 0 || blockDroppingProtection,
         (mask & 16) == 0 && betterTab,
         ((mask & 32) != 0) ? SetsKt.emptySet() : miningFatigueNotifierMode,
         (mask & 64) != 0 || showDistanceShot,
         ((mask & 128) != 0) ? SetsKt.emptySet() : jumpBoostReminderMode,
         ((mask & 256) != 0) ? "random.bow" : outOfArrowsReminderSound,
         ((mask & 512) != 0) ? "mob.rabbit.death" : jumpBoostReminderSound,
         ((mask & 1024) != 0) ? "note.pling" : miningFatigueNotifierSound,
         (mask & 2048) != 0 || muteOwnSteps,
         ((mask & 4096) != 0) ? SetsKt.setOf(new WebsocketEnumColourRule[]{ new WebsocketEnumColourRule("1", ThresholdOperator.LTE, 5, EnumChatFormatting.GRAY.getFriendlyName(), true), new WebsocketEnumColourRule("2", ThresholdOperator.LTE, 15, EnumChatFormatting.YELLOW.getFriendlyName(), true), new WebsocketEnumColourRule("3", ThresholdOperator.LTE, 30, EnumChatFormatting.AQUA.getFriendlyName(), true), new WebsocketEnumColourRule("4", ThresholdOperator.LTE, 500, EnumChatFormatting.LIGHT_PURPLE.getFriendlyName(), true) }) : distanceShotColour
      );
   }

   public final boolean isRemoveParticles() {
      return this.removeParticles;
   }

   public final int getNickGeneratorKeybind() {
      return this.nickGeneratorKeybind;
   }

   @NotNull
   public final Set<AlertDisplayType> getOutOfArrowsReminderMode() {
      return this.outOfArrowsReminderMode;
   }

   public final boolean isBlockDroppingProtection() {
      return this.blockDroppingProtection;
   }

   public final boolean isBetterTab() {
      return this.betterTab;
   }

   @NotNull
   public final Set<AlertDisplayType> getMiningFatigueNotifierMode() {
      return this.miningFatigueNotifierMode;
   }

   public final boolean isShowDistanceShot() {
      return this.showDistanceShot;
   }

   @NotNull
   public final Set<AlertDisplayType> getJumpBoostReminderMode() {
      return this.jumpBoostReminderMode;
   }

   @NotNull
   public final String getOutOfArrowsReminderSound() {
      return this.outOfArrowsReminderSound;
   }

   @NotNull
   public final String getJumpBoostReminderSound() {
      return this.jumpBoostReminderSound;
   }

   @NotNull
   public final String getMiningFatigueNotifierSound() {
      return this.miningFatigueNotifierSound;
   }

   public final boolean isMuteOwnSteps() {
      return this.muteOwnSteps;
   }

   @NotNull
   public final Set<WebsocketEnumColourRule> getDistanceShotColour() {
      return this.distanceShotColour;
   }

   public final boolean component1() {
      return this.removeParticles;
   }

   public final int component2() {
      return this.nickGeneratorKeybind;
   }

   @NotNull
   public final Set<AlertDisplayType> component3() {
      return this.outOfArrowsReminderMode;
   }

   public final boolean component4() {
      return this.blockDroppingProtection;
   }

   public final boolean component5() {
      return this.betterTab;
   }

   @NotNull
   public final Set<AlertDisplayType> component6() {
      return this.miningFatigueNotifierMode;
   }

   public final boolean component7() {
      return this.showDistanceShot;
   }

   @NotNull
   public final Set<AlertDisplayType> component8() {
      return this.jumpBoostReminderMode;
   }

   @NotNull
   public final String component9() {
      return this.outOfArrowsReminderSound;
   }

   @NotNull
   public final String component10() {
      return this.jumpBoostReminderSound;
   }

   @NotNull
   public final String component11() {
      return this.miningFatigueNotifierSound;
   }

   public final boolean component12() {
      return this.muteOwnSteps;
   }

   @NotNull
   public final Set<WebsocketEnumColourRule> component13() {
      return this.distanceShotColour;
   }

   @NotNull
   public final WebsocketWalter7Addons copy(
      boolean removeParticles,
      int nickGeneratorKeybind,
      @NotNull Set<? extends AlertDisplayType> outOfArrowsReminderMode,
      boolean blockDroppingProtection,
      boolean betterTab,
      @NotNull Set<? extends AlertDisplayType> miningFatigueNotifierMode,
      boolean showDistanceShot,
      @NotNull Set<? extends AlertDisplayType> jumpBoostReminderMode,
      @NotNull String outOfArrowsReminderSound,
      @NotNull String jumpBoostReminderSound,
      @NotNull String miningFatigueNotifierSound,
      boolean muteOwnSteps,
      @NotNull Set<WebsocketEnumColourRule> distanceShotColour
   ) {
      return new WebsocketWalter7Addons(
         removeParticles,
         nickGeneratorKeybind,
         outOfArrowsReminderMode,
         blockDroppingProtection,
         betterTab,
         miningFatigueNotifierMode,
         showDistanceShot,
         jumpBoostReminderMode,
         outOfArrowsReminderSound,
         jumpBoostReminderSound,
         miningFatigueNotifierSound,
         muteOwnSteps,
         distanceShotColour
      );
   }

   @NotNull
   @Override
   public String toString() {
      StringBuilder stringBuilder = new StringBuilder();
      stringBuilder.append("WebsocketWalter7Addons(removeParticles=")
         .append(this.removeParticles)
         .append(", nickGeneratorKeybind=")
         .append(this.nickGeneratorKeybind)
         .append(", outOfArrowsReminderMode=")
         .append(this.outOfArrowsReminderMode)
         .append(", blockDroppingProtection=")
         .append(this.blockDroppingProtection)
         .append(", betterTab=")
         .append(this.betterTab)
         .append(", miningFatigueNotifierMode=")
         .append(this.miningFatigueNotifierMode)
         .append(", showDistanceShot=")
         .append(this.showDistanceShot)
         .append(", jumpBoostReminderMode=")
         .append(this.jumpBoostReminderMode)
         .append(", outOfArrowsReminderSound=")
         .append(this.outOfArrowsReminderSound)
         .append(", jumpBoostReminderSound=")
         .append(this.jumpBoostReminderSound)
         .append(", miningFatigueNotifierSound=")
         .append(this.miningFatigueNotifierSound)
         .append(", muteOwnSteps=");
      stringBuilder.append(this.muteOwnSteps).append(", distanceShotColour=").append(this.distanceShotColour).append(')');
      return stringBuilder.toString();
   }

   @Override
   public int hashCode() {
      int hash = Boolean.hashCode(this.removeParticles);
      hash = hash * 31 + Integer.hashCode(this.nickGeneratorKeybind);
      hash = hash * 31 + this.outOfArrowsReminderMode.hashCode();
      hash = hash * 31 + Boolean.hashCode(this.blockDroppingProtection);
      hash = hash * 31 + Boolean.hashCode(this.betterTab);
      hash = hash * 31 + this.miningFatigueNotifierMode.hashCode();
      hash = hash * 31 + Boolean.hashCode(this.showDistanceShot);
      hash = hash * 31 + this.jumpBoostReminderMode.hashCode();
      hash = hash * 31 + this.outOfArrowsReminderSound.hashCode();
      hash = hash * 31 + this.jumpBoostReminderSound.hashCode();
      hash = hash * 31 + this.miningFatigueNotifierSound.hashCode();
      hash = hash * 31 + Boolean.hashCode(this.muteOwnSteps);
      return hash * 31 + this.distanceShotColour.hashCode();
   }

   @Override
   public boolean equals(@Nullable Object other) {
      if (this == other) {
         return true;
      } else if (!(other instanceof WebsocketWalter7Addons)) {
         return false;
      } else {
         WebsocketWalter7Addons websocketWalter7Addons = (WebsocketWalter7Addons)other;
         if (this.removeParticles != websocketWalter7Addons.removeParticles) {
            return false;
         } else if (this.nickGeneratorKeybind != websocketWalter7Addons.nickGeneratorKeybind) {
            return false;
         } else if (!Intrinsics.areEqual(this.outOfArrowsReminderMode, websocketWalter7Addons.outOfArrowsReminderMode)) {
            return false;
         } else if (this.blockDroppingProtection != websocketWalter7Addons.blockDroppingProtection) {
            return false;
         } else if (this.betterTab != websocketWalter7Addons.betterTab) {
            return false;
         } else if (!Intrinsics.areEqual(this.miningFatigueNotifierMode, websocketWalter7Addons.miningFatigueNotifierMode)) {
            return false;
         } else if (this.showDistanceShot != websocketWalter7Addons.showDistanceShot) {
            return false;
         } else if (!Intrinsics.areEqual(this.jumpBoostReminderMode, websocketWalter7Addons.jumpBoostReminderMode)) {
            return false;
         } else if (!Intrinsics.areEqual(this.outOfArrowsReminderSound, websocketWalter7Addons.outOfArrowsReminderSound)) {
            return false;
         } else if (!Intrinsics.areEqual(this.jumpBoostReminderSound, websocketWalter7Addons.jumpBoostReminderSound)) {
            return false;
         } else if (!Intrinsics.areEqual(this.miningFatigueNotifierSound, websocketWalter7Addons.miningFatigueNotifierSound)) {
            return false;
         } else {
            return this.muteOwnSteps == websocketWalter7Addons.muteOwnSteps && Intrinsics.areEqual(this.distanceShotColour, websocketWalter7Addons.distanceShotColour);
         }
      }
   }

   @JvmStatic
   public static final void writeSelf(WebsocketWalter7Addons websocketWalter7Addons, CompositeEncoder compositeEncoder, SerialDescriptor serialDescriptor) {
      Lazy[] serializers = childSerializerCache;
      if (compositeEncoder.shouldEncodeElementDefault(serialDescriptor, 0) || websocketWalter7Addons.removeParticles) {
         compositeEncoder.encodeBooleanElement(serialDescriptor, 0, websocketWalter7Addons.removeParticles);
      }

      if (compositeEncoder.shouldEncodeElementDefault(serialDescriptor, 1) || websocketWalter7Addons.nickGeneratorKeybind != 0) {
         compositeEncoder.encodeIntElement(serialDescriptor, 1, websocketWalter7Addons.nickGeneratorKeybind);
      }

      if (compositeEncoder.shouldEncodeElementDefault(serialDescriptor, 2) || !Intrinsics.areEqual(websocketWalter7Addons.outOfArrowsReminderMode, SetsKt.emptySet())) {
         compositeEncoder.encodeSerializableElement(
            serialDescriptor, 2, (SerializationStrategy<? super Set<AlertDisplayType>>)serializers[2].getValue(), websocketWalter7Addons.outOfArrowsReminderMode
         );
      }

      if (compositeEncoder.shouldEncodeElementDefault(serialDescriptor, 3) || !websocketWalter7Addons.blockDroppingProtection) {
         compositeEncoder.encodeBooleanElement(serialDescriptor, 3, websocketWalter7Addons.blockDroppingProtection);
      }

      if (compositeEncoder.shouldEncodeElementDefault(serialDescriptor, 4) || websocketWalter7Addons.betterTab) {
         compositeEncoder.encodeBooleanElement(serialDescriptor, 4, websocketWalter7Addons.betterTab);
      }

      if (compositeEncoder.shouldEncodeElementDefault(serialDescriptor, 5) || !Intrinsics.areEqual(websocketWalter7Addons.miningFatigueNotifierMode, SetsKt.emptySet())) {
         compositeEncoder.encodeSerializableElement(
            serialDescriptor, 5, (SerializationStrategy<? super Set<AlertDisplayType>>)serializers[5].getValue(), websocketWalter7Addons.miningFatigueNotifierMode
         );
      }

      if (compositeEncoder.shouldEncodeElementDefault(serialDescriptor, 6) || !websocketWalter7Addons.showDistanceShot) {
         compositeEncoder.encodeBooleanElement(serialDescriptor, 6, websocketWalter7Addons.showDistanceShot);
      }

      if (compositeEncoder.shouldEncodeElementDefault(serialDescriptor, 7) || !Intrinsics.areEqual(websocketWalter7Addons.jumpBoostReminderMode, SetsKt.emptySet())) {
         compositeEncoder.encodeSerializableElement(
            serialDescriptor, 7, (SerializationStrategy<? super Set<AlertDisplayType>>)serializers[7].getValue(), websocketWalter7Addons.jumpBoostReminderMode
         );
      }

      if (compositeEncoder.shouldEncodeElementDefault(serialDescriptor, 8) || !Intrinsics.areEqual(websocketWalter7Addons.outOfArrowsReminderSound, "random.bow")) {
         compositeEncoder.encodeStringElement(serialDescriptor, 8, websocketWalter7Addons.outOfArrowsReminderSound);
      }

      if (compositeEncoder.shouldEncodeElementDefault(serialDescriptor, 9) || !Intrinsics.areEqual(websocketWalter7Addons.jumpBoostReminderSound, "mob.rabbit.death")) {
         compositeEncoder.encodeStringElement(serialDescriptor, 9, websocketWalter7Addons.jumpBoostReminderSound);
      }

      if (compositeEncoder.shouldEncodeElementDefault(serialDescriptor, 10) || !Intrinsics.areEqual(websocketWalter7Addons.miningFatigueNotifierSound, "note.pling")) {
         compositeEncoder.encodeStringElement(serialDescriptor, 10, websocketWalter7Addons.miningFatigueNotifierSound);
      }

      if (compositeEncoder.shouldEncodeElementDefault(serialDescriptor, 11) || !websocketWalter7Addons.muteOwnSteps) {
         compositeEncoder.encodeBooleanElement(serialDescriptor, 11, websocketWalter7Addons.muteOwnSteps);
      }

      boolean shouldEncode;
      if (compositeEncoder.shouldEncodeElementDefault(serialDescriptor, 12)) {
         shouldEncode = true;
      } else {
         Set distanceShotColour = websocketWalter7Addons.distanceShotColour;
         WebsocketEnumColourRule[] websocketEnumColourRules = new WebsocketEnumColourRule[]{
            new WebsocketEnumColourRule("1", ThresholdOperator.LTE, 5, EnumChatFormatting.GRAY.getFriendlyName(), true),
            new WebsocketEnumColourRule("2", ThresholdOperator.LTE, 15, EnumChatFormatting.YELLOW.getFriendlyName(), true),
            new WebsocketEnumColourRule("3", ThresholdOperator.LTE, 30, EnumChatFormatting.AQUA.getFriendlyName(), true),
            new WebsocketEnumColourRule("4", ThresholdOperator.LTE, 500, EnumChatFormatting.LIGHT_PURPLE.getFriendlyName(), true)
         };
         shouldEncode = !Intrinsics.areEqual(distanceShotColour, SetsKt.setOf(websocketEnumColourRules));
      }

      if (shouldEncode) {
         compositeEncoder.encodeSerializableElement(
            serialDescriptor, 12, (SerializationStrategy<? super Set<WebsocketEnumColourRule>>)serializers[12].getValue(), websocketWalter7Addons.distanceShotColour
         );
      }
   }

   public WebsocketWalter7Addons(
      int mask,
      boolean removeParticles,
      int nickGeneratorKeybind,
      Set outOfArrowsReminderMode,
      boolean blockDroppingProtection,
      boolean betterTab,
      Set miningFatigueNotifierMode,
      boolean showDistanceShot,
      Set jumpBoostReminderMode,
      String outOfArrowsReminderSound,
      String jumpBoostReminderSound,
      String miningFatigueNotifierSound,
      boolean muteOwnSteps,
      Set distanceShotColour,
      SerializationConstructorMarker serializationConstructorMarker
   ) {
      super();
      if ((0 & mask) != 0) {
         PluginExceptionsKt.throwMissingFieldException(mask, 0, WebsocketWalter7AddonsSerializer.INSTANCE.getDescriptor());
      }

      if ((mask & 1) == 0) {
         this.removeParticles = false;
      } else {
         this.removeParticles = removeParticles;
      }

      if ((mask & 2) == 0) {
         this.nickGeneratorKeybind = 0;
      } else {
         this.nickGeneratorKeybind = nickGeneratorKeybind;
      }

      if ((mask & 4) == 0) {
         this.outOfArrowsReminderMode = SetsKt.emptySet();
      } else {
         this.outOfArrowsReminderMode = outOfArrowsReminderMode;
      }

      if ((mask & 8) == 0) {
         this.blockDroppingProtection = true;
      } else {
         this.blockDroppingProtection = blockDroppingProtection;
      }

      if ((mask & 16) == 0) {
         this.betterTab = false;
      } else {
         this.betterTab = betterTab;
      }

      if ((mask & 32) == 0) {
         this.miningFatigueNotifierMode = SetsKt.emptySet();
      } else {
         this.miningFatigueNotifierMode = miningFatigueNotifierMode;
      }

      if ((mask & 64) == 0) {
         this.showDistanceShot = true;
      } else {
         this.showDistanceShot = showDistanceShot;
      }

      if ((mask & 128) == 0) {
         this.jumpBoostReminderMode = SetsKt.emptySet();
      } else {
         this.jumpBoostReminderMode = jumpBoostReminderMode;
      }

      if ((mask & 256) == 0) {
         this.outOfArrowsReminderSound = "random.bow";
      } else {
         this.outOfArrowsReminderSound = outOfArrowsReminderSound;
      }

      if ((mask & 512) == 0) {
         this.jumpBoostReminderSound = "mob.rabbit.death";
      } else {
         this.jumpBoostReminderSound = jumpBoostReminderSound;
      }

      if ((mask & 1024) == 0) {
         this.miningFatigueNotifierSound = "note.pling";
      } else {
         this.miningFatigueNotifierSound = miningFatigueNotifierSound;
      }

      if ((mask & 2048) == 0) {
         this.muteOwnSteps = true;
      } else {
         this.muteOwnSteps = muteOwnSteps;
      }

      if ((mask & 4096) == 0) {
         WebsocketEnumColourRule[] websocketEnumColourRules = new WebsocketEnumColourRule[]{
            new WebsocketEnumColourRule("1", ThresholdOperator.LTE, 5, EnumChatFormatting.GRAY.getFriendlyName(), true),
            new WebsocketEnumColourRule("2", ThresholdOperator.LTE, 15, EnumChatFormatting.YELLOW.getFriendlyName(), true),
            new WebsocketEnumColourRule("3", ThresholdOperator.LTE, 30, EnumChatFormatting.AQUA.getFriendlyName(), true),
            new WebsocketEnumColourRule("4", ThresholdOperator.LTE, 500, EnumChatFormatting.LIGHT_PURPLE.getFriendlyName(), true)
         };
         this.distanceShotColour = SetsKt.setOf(websocketEnumColourRules);
      } else {
         this.distanceShotColour = distanceShotColour;
      }
   }

   public WebsocketWalter7Addons() {
      this(false, 0, null, false, false, null, false, null, null, null, null, false, null, 8191, null);
   }

   public static final Lazy[] getChildSerializerCache() {
      return childSerializerCache;
   }

   static {
      Lazy[] serializers = new Lazy[]{
         null,
         null,
         LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, () -> new LinkedHashSetSerializer<>(AlertDisplayType.Companion.serializer())),
         null,
         null,
         LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, () -> new LinkedHashSetSerializer<>(AlertDisplayType.Companion.serializer())),
         null,
         LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, () -> new LinkedHashSetSerializer<>(AlertDisplayType.Companion.serializer())),
         null,
         null,
         null,
         null,
         LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, () -> new LinkedHashSetSerializer<>(WebsocketEnumColourRuleSerializer.INSTANCE))
      };
      childSerializerCache = serializers;
   }
}
