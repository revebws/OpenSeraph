package si.seraph.mod.event.invoke;

import org.jetbrains.annotations.NotNull;

import si.seraph.mod.event.Event;
import si.seraph.mod.util.AsmHook;

public interface InvokerFactory {
   @AsmHook
   void invoke(@NotNull Event event);
}
