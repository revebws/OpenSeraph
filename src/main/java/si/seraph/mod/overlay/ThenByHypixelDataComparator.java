package si.seraph.mod.overlay;

import java.util.Comparator;

import si.seraph.mod.api.HypixelData;
import si.seraph.mod.util.AsyncStates;

public final class ThenByHypixelDataComparator implements Comparator {
   final Comparator comparator;
   final Comparator hypixelComparator;

   public ThenByHypixelDataComparator(Comparator comparator, Comparator hypixelComparator) {
      this.comparator = comparator;
      this.hypixelComparator = hypixelComparator;
   }

   @Override
   public final int compare(Object first, Object second) {
      int primaryOrder = this.comparator.compare(first, second);
      int order;
      if (primaryOrder != 0) {
         order = primaryOrder;
      } else {
         PlayerData playerData = (PlayerData)first;
         Comparator comparatorx = this.hypixelComparator;
         HypixelData firstData = AsyncStates.getOrNull(playerData.getHypixelData());
         playerData = (PlayerData)second;
         HypixelData hypixelData = firstData;
         HypixelData secondData = AsyncStates.getOrNull(playerData.getHypixelData());
         order = comparatorx.compare(hypixelData, secondData);
      }

      return order;
   }
}
