package si.seraph.mod.settings;

import kotlin.NoWhenBranchMatchedException;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;

public final class SettingsExtensions {
   public static final boolean isDisabled(@NotNull NotifierMode receiver) {
      return !receiver.isSound() && !receiver.isTitle() && !receiver.isMessage();
   }

   public static final boolean hasApiAccess(@NotNull SettingsView receiver) {
      return !StringsKt.isBlank(receiver.getHypixelApiKey()) || !StringsKt.isBlank(receiver.getHypixelCustomProxy());
   }

   public static final int colorFor(@NotNull ColorConfig receiver, @NotNull Number stat) {
      double statValue = stat.doubleValue();

      for (ColorConfigRule colorConfigRule : receiver.getRules()) {
         boolean matches;
         switch (ComparisonOperatorSwitchMap.ordinalMap[colorConfigRule.getOp().ordinal()]) {
            case 1:
               matches = statValue <= colorConfigRule.getNumber();
               break;
            case 2:
               matches = statValue >= colorConfigRule.getNumber();
               break;
            default:
               throw new NoWhenBranchMatchedException();
         }

         if (matches) {
            return colorConfigRule.getColor();
         }
      }

      return receiver.getDefaultColor();
   }
}
