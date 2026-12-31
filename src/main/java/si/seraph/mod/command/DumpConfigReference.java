package si.seraph.mod.command;

import java.util.List;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;

final class DumpConfigReference extends FunctionReferenceImpl implements Function1 {
   DumpConfigReference(Object receiver) {
      super(1, receiver, DebugCommand.class, "dumpConfig", "dumpConfig(Ljava/util/List;)Lsi/seraph/mod/command/CommandResult;", 0);
   }

   public final CommandResult invoke(Object args) {
      return ((DebugCommand)this.receiver).dumpConfig((List<String>)args);
   }
}
