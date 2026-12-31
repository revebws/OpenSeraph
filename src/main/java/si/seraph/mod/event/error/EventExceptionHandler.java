package si.seraph.mod.event.error;

import org.jetbrains.annotations.NotNull;

import si.seraph.mod.event.Event;

public interface EventExceptionHandler {
   void handle(@NotNull Exception exception, @NotNull Event event);
}
