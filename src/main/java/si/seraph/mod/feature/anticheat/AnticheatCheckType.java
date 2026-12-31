package si.seraph.mod.feature.anticheat;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import si.seraph.mod.settings.SettingsView;

public enum AnticheatCheckType {
   AUTO_BLOCK("Autoblock", "AUTOBLOCK", "bc", () -> new AutoBlockCheck(), it -> it.isAutoBlockCheck()),
   LEGIT_SCAFFOLD("Legit Scaffold", "LEGIT_SCAFFOLD", "cc", () -> new LegitScaffoldCheck(), it -> it.isLegitScaffoldCheck()),
   NO_BREAK_DELAY("No Break Delay", "NO_BREAK_DELAY", null, () -> new NoBreakDelayCheck(), it -> it.isNoBreakDelayCheck());

   @NotNull
   private final String displayName;
   @NotNull
   private final String flagId;
   @Nullable
   private final String blacklistCode;
   @NotNull
   private final Function0<AnticheatCheck> callback;
   @NotNull
   private final Function1<SettingsView, Boolean> enabledCheck;
   private static final AnticheatCheckType[] anticheatCheckTypes = createEntries();
   private static final EnumEntries enumEntries = EnumEntriesKt.enumEntries(anticheatCheckTypes);

   private AnticheatCheckType(
      String displayName, String flagId, String blacklistCode, Function0<? extends AnticheatCheck> callback, Function1<? super SettingsView, Boolean> enabledCheck
   ) {
      this.displayName = displayName;
      this.flagId = flagId;
      this.blacklistCode = blacklistCode;
      this.callback = (Function0)callback;
      this.enabledCheck = (Function1)enabledCheck;
   }

   @NotNull
   public final String getDisplayName() {
      return this.displayName;
   }

   @NotNull
   public final String getFlagId() {
      return this.flagId;
   }

   @Nullable
   public final String getBlacklistCode() {
      return this.blacklistCode;
   }

   @NotNull
   public final Function0<AnticheatCheck> getCallback() {
      return this.callback;
   }

   @NotNull
   public final Function1<SettingsView, Boolean> getEnabledCheck() {
      return this.enabledCheck;
   }

   @NotNull
   public static EnumEntries<AnticheatCheckType> getEnumEntries() {
      return enumEntries;
   }

   private static final AnticheatCheckType[] createEntries() {
      return new AnticheatCheckType[]{AUTO_BLOCK, LEGIT_SCAFFOLD, NO_BREAK_DELAY};
   }
}
