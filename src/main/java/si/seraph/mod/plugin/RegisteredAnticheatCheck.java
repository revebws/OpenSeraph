package si.seraph.mod.plugin;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import si.seraph.mod.feature.anticheat.AnticheatCheck;

public final class RegisteredAnticheatCheck {
   @NotNull
   private final String id;
   @NotNull
   private final String pluginName;
   @NotNull
   private final String userFriendlyName;
   @Nullable
   private final String blacklistCode;
   @NotNull
   private final Function0<AnticheatCheck> factory;

   public RegisteredAnticheatCheck(
      @NotNull String id,
      @NotNull String pluginName,
      @NotNull String userFriendlyName,
      @Nullable String blacklistCode,
      @NotNull Function0<? extends AnticheatCheck> factory
   ) {
      this.id = id;
      this.pluginName = pluginName;
      this.userFriendlyName = userFriendlyName;
      this.blacklistCode = blacklistCode;
      this.factory = (Function0)factory;
   }

   @NotNull
   public final String getId() {
      return this.id;
   }

   @NotNull
   public final String getPluginName() {
      return this.pluginName;
   }

   @NotNull
   public final String getUserFriendlyName() {
      return this.userFriendlyName;
   }

   @Nullable
   public final String getBlacklistCode() {
      return this.blacklistCode;
   }

   @NotNull
   public final Function0<AnticheatCheck> getFactory() {
      return this.factory;
   }

   @NotNull
   public final String component1() {
      return this.id;
   }

   @NotNull
   public final String component2() {
      return this.pluginName;
   }

   @NotNull
   public final String component3() {
      return this.userFriendlyName;
   }

   @Nullable
   public final String component4() {
      return this.blacklistCode;
   }

   @NotNull
   public final Function0<AnticheatCheck> component5() {
      return this.factory;
   }

   @NotNull
   public final RegisteredAnticheatCheck copy(
      @NotNull String id,
      @NotNull String pluginName,
      @NotNull String userFriendlyName,
      @Nullable String blacklistCode,
      @NotNull Function0<? extends AnticheatCheck> factory
   ) {
      return new RegisteredAnticheatCheck(id, pluginName, userFriendlyName, blacklistCode, factory);
   }

   @NotNull
   @Override
   public String toString() {
      return "RegisteredAnticheatCheck(id="
         + this.id
         + ", pluginName="
         + this.pluginName
         + ", userFriendlyName="
         + this.userFriendlyName
         + ", blacklistCode="
         + this.blacklistCode
         + ", factory="
         + this.factory
         + ')';
   }

   @Override
   public int hashCode() {
      int hash = this.id.hashCode();
      hash = hash * 31 + this.pluginName.hashCode();
      hash = hash * 31 + this.userFriendlyName.hashCode();
      hash = hash * 31 + (this.blacklistCode == null ? 0 : this.blacklistCode.hashCode());
      return hash * 31 + this.factory.hashCode();
   }

   @Override
   public boolean equals(@Nullable Object other) {
      if (this == other) {
         return true;
      } else if (!(other instanceof RegisteredAnticheatCheck)) {
         return false;
      } else {
         RegisteredAnticheatCheck registeredAnticheatCheck = (RegisteredAnticheatCheck)other;
         if (!Intrinsics.areEqual(this.id, registeredAnticheatCheck.id)) {
            return false;
         } else if (!Intrinsics.areEqual(this.pluginName, registeredAnticheatCheck.pluginName)) {
            return false;
         } else if (!Intrinsics.areEqual(this.userFriendlyName, registeredAnticheatCheck.userFriendlyName)) {
            return false;
         } else {
            return Intrinsics.areEqual(this.blacklistCode, registeredAnticheatCheck.blacklistCode) && Intrinsics.areEqual(this.factory, registeredAnticheatCheck.factory);
         }
      }
   }
}
