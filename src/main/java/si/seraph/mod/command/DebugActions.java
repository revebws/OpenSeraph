package si.seraph.mod.command;

import java.util.Map;

import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.reflect.KFunction;
import org.jetbrains.annotations.NotNull;

public final class DebugActions {
   @NotNull
   private static final Map<String, KFunction<CommandResult>> actions = (Map)MapsKt.mapOf(
      TuplesKt.to("dumpconfig", new DumpConfigReference(DebugCommand.INSTANCE))
   );

   public static final Map getActions() {
      return actions;
   }
}
