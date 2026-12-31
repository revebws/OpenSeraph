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
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Serializable
public final class WebsocketReminders {
   @NotNull
   public static final WebsocketRemindersCompanion Companion = new WebsocketRemindersCompanion(null);
   private final boolean magicMilkTimer;
   @NotNull
   private final Set<AlertDisplayType> magicMilkReminderMode;
   @NotNull
   private final String magicMilkReminderSound;
   private final boolean missingTrapReminder;
   private final int missingTrapReminderSeconds;
   private final boolean shoutTimer;
   private final int shoutTimerSeconds;
   @JvmField
   @NotNull
   private static final Lazy<KSerializer<Object>>[] childSerializerCache;

   public WebsocketReminders(
      boolean magicMilkTimer,
      @NotNull Set<? extends AlertDisplayType> magicMilkReminderMode,
      @NotNull String magicMilkReminderSound,
      boolean missingTrapReminder,
      int missingTrapReminderSeconds,
      boolean shoutTimer,
      int shoutTimerSeconds
   ) {
      this.magicMilkTimer = magicMilkTimer;
      this.magicMilkReminderMode = (Set)magicMilkReminderMode;
      this.magicMilkReminderSound = magicMilkReminderSound;
      this.missingTrapReminder = missingTrapReminder;
      this.missingTrapReminderSeconds = missingTrapReminderSeconds;
      this.shoutTimer = shoutTimer;
      this.shoutTimerSeconds = shoutTimerSeconds;
   }

   public WebsocketReminders(
      boolean magicMilkTimer, Set magicMilkReminderMode, String magicMilkReminderSound, boolean missingTrapReminder, int missingTrapReminderSeconds, boolean shoutTimer, int shoutTimerSeconds, int mask, DefaultConstructorMarker defaultConstructorMarker
   ) {
      this(
         (mask & 1) != 0 || magicMilkTimer,
         ((mask & 2) != 0) ? SetsKt.emptySet() : magicMilkReminderMode,
         ((mask & 4) != 0) ? "note.pling" : magicMilkReminderSound,
         (mask & 8) != 0 || missingTrapReminder,
         ((mask & 16) != 0) ? 30 : missingTrapReminderSeconds,
         (mask & 32) == 0 && shoutTimer,
         ((mask & 64) != 0) ? 60 : shoutTimerSeconds
      );
   }

   public final boolean isMagicMilkTimer() {
      return this.magicMilkTimer;
   }

   @NotNull
   public final Set<AlertDisplayType> getMagicMilkReminderMode() {
      return this.magicMilkReminderMode;
   }

   @NotNull
   public final String getMagicMilkReminderSound() {
      return this.magicMilkReminderSound;
   }

   public final boolean isMissingTrapReminder() {
      return this.missingTrapReminder;
   }

   public final int getMissingTrapReminderSeconds() {
      return this.missingTrapReminderSeconds;
   }

   public final boolean isShoutTimer() {
      return this.shoutTimer;
   }

   public final int getShoutTimerSeconds() {
      return this.shoutTimerSeconds;
   }

   public final boolean component1() {
      return this.magicMilkTimer;
   }

   @NotNull
   public final Set<AlertDisplayType> component2() {
      return this.magicMilkReminderMode;
   }

   @NotNull
   public final String component3() {
      return this.magicMilkReminderSound;
   }

   public final boolean component4() {
      return this.missingTrapReminder;
   }

   public final int component5() {
      return this.missingTrapReminderSeconds;
   }

   public final boolean component6() {
      return this.shoutTimer;
   }

   public final int component7() {
      return this.shoutTimerSeconds;
   }

   @NotNull
   public final WebsocketReminders copy(
      boolean magicMilkTimer,
      @NotNull Set<? extends AlertDisplayType> magicMilkReminderMode,
      @NotNull String magicMilkReminderSound,
      boolean missingTrapReminder,
      int missingTrapReminderSeconds,
      boolean shoutTimer,
      int shoutTimerSeconds
   ) {
      return new WebsocketReminders(magicMilkTimer, magicMilkReminderMode, magicMilkReminderSound, missingTrapReminder, missingTrapReminderSeconds, shoutTimer, shoutTimerSeconds);
   }

   @NotNull
   @Override
   public String toString() {
      return "WebsocketReminders(magicMilkTimer="
         + this.magicMilkTimer
         + ", magicMilkReminderMode="
         + this.magicMilkReminderMode
         + ", magicMilkReminderSound="
         + this.magicMilkReminderSound
         + ", missingTrapReminder="
         + this.missingTrapReminder
         + ", missingTrapReminderSeconds="
         + this.missingTrapReminderSeconds
         + ", shoutTimer="
         + this.shoutTimer
         + ", shoutTimerSeconds="
         + this.shoutTimerSeconds
         + ')';
   }

   @Override
   public int hashCode() {
      int hash = Boolean.hashCode(this.magicMilkTimer);
      hash = hash * 31 + this.magicMilkReminderMode.hashCode();
      hash = hash * 31 + this.magicMilkReminderSound.hashCode();
      hash = hash * 31 + Boolean.hashCode(this.missingTrapReminder);
      hash = hash * 31 + Integer.hashCode(this.missingTrapReminderSeconds);
      hash = hash * 31 + Boolean.hashCode(this.shoutTimer);
      return hash * 31 + Integer.hashCode(this.shoutTimerSeconds);
   }

   @Override
   public boolean equals(@Nullable Object other) {
      if (this == other) {
         return true;
      } else if (!(other instanceof WebsocketReminders)) {
         return false;
      } else {
         WebsocketReminders websocketReminders = (WebsocketReminders)other;
         if (this.magicMilkTimer != websocketReminders.magicMilkTimer) {
            return false;
         } else if (!Intrinsics.areEqual(this.magicMilkReminderMode, websocketReminders.magicMilkReminderMode)) {
            return false;
         } else if (!Intrinsics.areEqual(this.magicMilkReminderSound, websocketReminders.magicMilkReminderSound)) {
            return false;
         } else if (this.missingTrapReminder != websocketReminders.missingTrapReminder) {
            return false;
         } else if (this.missingTrapReminderSeconds != websocketReminders.missingTrapReminderSeconds) {
            return false;
         } else {
            return this.shoutTimer == websocketReminders.shoutTimer && this.shoutTimerSeconds == websocketReminders.shoutTimerSeconds;
         }
      }
   }

   @JvmStatic
   public static final void writeSelf(WebsocketReminders websocketReminders, CompositeEncoder compositeEncoder, SerialDescriptor serialDescriptor) {
      Lazy[] serializers = childSerializerCache;
      if (compositeEncoder.shouldEncodeElementDefault(serialDescriptor, 0) || !websocketReminders.magicMilkTimer) {
         compositeEncoder.encodeBooleanElement(serialDescriptor, 0, websocketReminders.magicMilkTimer);
      }

      if (compositeEncoder.shouldEncodeElementDefault(serialDescriptor, 1) || !Intrinsics.areEqual(websocketReminders.magicMilkReminderMode, SetsKt.emptySet())) {
         compositeEncoder.encodeSerializableElement(
            serialDescriptor, 1, (SerializationStrategy<? super Set<AlertDisplayType>>)serializers[1].getValue(), websocketReminders.magicMilkReminderMode
         );
      }

      if (compositeEncoder.shouldEncodeElementDefault(serialDescriptor, 2) || !Intrinsics.areEqual(websocketReminders.magicMilkReminderSound, "note.pling")) {
         compositeEncoder.encodeStringElement(serialDescriptor, 2, websocketReminders.magicMilkReminderSound);
      }

      if (compositeEncoder.shouldEncodeElementDefault(serialDescriptor, 3) || !websocketReminders.missingTrapReminder) {
         compositeEncoder.encodeBooleanElement(serialDescriptor, 3, websocketReminders.missingTrapReminder);
      }

      if (compositeEncoder.shouldEncodeElementDefault(serialDescriptor, 4) || websocketReminders.missingTrapReminderSeconds != 30) {
         compositeEncoder.encodeIntElement(serialDescriptor, 4, websocketReminders.missingTrapReminderSeconds);
      }

      if (compositeEncoder.shouldEncodeElementDefault(serialDescriptor, 5) || websocketReminders.shoutTimer) {
         compositeEncoder.encodeBooleanElement(serialDescriptor, 5, websocketReminders.shoutTimer);
      }

      if (compositeEncoder.shouldEncodeElementDefault(serialDescriptor, 6) || websocketReminders.shoutTimerSeconds != 60) {
         compositeEncoder.encodeIntElement(serialDescriptor, 6, websocketReminders.shoutTimerSeconds);
      }
   }

   public WebsocketReminders(
      int mask,
      boolean magicMilkTimer,
      Set magicMilkReminderMode,
      String magicMilkReminderSound,
      boolean missingTrapReminder,
      int missingTrapReminderSeconds,
      boolean shoutTimer,
      int shoutTimerSeconds,
      SerializationConstructorMarker serializationConstructorMarker
   ) {
      super();
      if ((0 & mask) != 0) {
         PluginExceptionsKt.throwMissingFieldException(mask, 0, WebsocketRemindersSerializer.INSTANCE.getDescriptor());
      }

      if ((mask & 1) == 0) {
         this.magicMilkTimer = true;
      } else {
         this.magicMilkTimer = magicMilkTimer;
      }

      if ((mask & 2) == 0) {
         this.magicMilkReminderMode = SetsKt.emptySet();
      } else {
         this.magicMilkReminderMode = magicMilkReminderMode;
      }

      if ((mask & 4) == 0) {
         this.magicMilkReminderSound = "note.pling";
      } else {
         this.magicMilkReminderSound = magicMilkReminderSound;
      }

      if ((mask & 8) == 0) {
         this.missingTrapReminder = true;
      } else {
         this.missingTrapReminder = missingTrapReminder;
      }

      if ((mask & 16) == 0) {
         this.missingTrapReminderSeconds = 30;
      } else {
         this.missingTrapReminderSeconds = missingTrapReminderSeconds;
      }

      if ((mask & 32) == 0) {
         this.shoutTimer = false;
      } else {
         this.shoutTimer = shoutTimer;
      }

      if ((mask & 64) == 0) {
         this.shoutTimerSeconds = 60;
      } else {
         this.shoutTimerSeconds = shoutTimerSeconds;
      }
   }

   public WebsocketReminders() {
      this(false, null, null, false, 0, false, 0, 127, null);
   }

   public static final Lazy[] getChildSerializerCache() {
      return childSerializerCache;
   }

   static {
      Lazy[] serializers = new Lazy[]{
         null,
         LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, () -> new LinkedHashSetSerializer<>(AlertDisplayType.Companion.serializer())),
         null,
         null,
         null,
         null,
         null
      };
      childSerializerCache = serializers;
   }
}
