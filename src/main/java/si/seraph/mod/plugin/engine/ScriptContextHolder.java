package si.seraph.mod.plugin.engine;

import kotlin.jvm.functions.Function1;

final class ScriptContextHolder implements Function1 {
   public static final ScriptContextHolder INSTANCE = new ScriptContextHolder();

   public final Void invoke(String specifier) {
      return null;
   }

   @Override
   public Object invoke(Object specifier) {
      return this.invoke((String)specifier);
   }
}
