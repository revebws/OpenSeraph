package si.seraph.mod.util;

import java.util.Iterator;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.minecraft.scoreboard.ScorePlayerTeam;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class BedwarsTeamCompanion {
   private BedwarsTeamCompanion() {
   }

   @Nullable
   public final BedwarsTeam findByPrefix(@NotNull ScorePlayerTeam scoreTeam) {
      Iterable enumEntries = BedwarsTeam.getEnumEntries();
      Iterator iterator = enumEntries.iterator();

      Object matched;
      while (true) {
         if (iterator.hasNext()) {
            Object candidate = iterator.next();
            BedwarsTeam bedwarsTeam = (BedwarsTeam)candidate;
            if (!KotlinDefaults.contains(scoreTeam.getColorPrefix(), bedwarsTeam.getEnumChatFormatting().toString(), false, 2, null)) {
               continue;
            }

            matched = candidate;
            break;
         }

         matched = null;
         break;
      }

      return (BedwarsTeam)matched;
   }

   @Nullable
   public final BedwarsTeam findByPrefixOrWhite(@NotNull ScorePlayerTeam scoreTeam) {
      Iterable enumEntries = BedwarsTeam.getEnumEntries();
      Iterator iterator = enumEntries.iterator();

      Object matched;
      while (true) {
         if (iterator.hasNext()) {
            Object candidate = iterator.next();
            BedwarsTeam bedwarsTeam = (BedwarsTeam)candidate;
            if (Intrinsics.areEqual(scoreTeam.getColorPrefix(), "")) {
               return BedwarsTeam.WHITE;
            }

            if (!KotlinDefaults.contains(scoreTeam.getColorPrefix(), bedwarsTeam.getEnumChatFormatting().toString(), false, 2, null)) {
               continue;
            }

            matched = candidate;
            break;
         }

         matched = null;
         break;
      }

      return (BedwarsTeam)matched;
   }

   public BedwarsTeamCompanion(DefaultConstructorMarker defaultConstructorMarker) {
      this();
   }
}
