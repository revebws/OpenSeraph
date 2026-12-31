package si.seraph.mod.event;

import java.util.Comparator;

import kotlin.comparisons.ComparisonsKt;

public final class EventBusComparator implements Comparator {
   @Override
   public final int compare(Object first, Object second) {
      EventListener eventListener = (EventListener)second;
      Comparable priority = eventListener.getPriority();
      eventListener = (EventListener)first;
      Comparable otherPriority = priority;
      return ComparisonsKt.compareValues(otherPriority, eventListener.getPriority());
   }
}
