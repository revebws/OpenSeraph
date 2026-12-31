package si.seraph.mod.forge.compat;

import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;

class VanillaHudCompat {
   private static final MethodHandle methodHandle;

   static boolean isToggleMode() {
      if (methodHandle == null) {
         return false;
      } else {
         try {
            return (boolean)methodHandle.invokeExact();
         } catch (Throwable throwable) {
            return false;
         }
      }
   }

   static {
      MethodHandle handle = null;

      try {
         Class clazz = Class.forName("org.polyfrost.vanillahud.hud.TabList$TabHud");
         handle = MethodHandles.lookup().findStatic(clazz, "seraph$isToggleMode", MethodType.methodType(boolean.class));
      } catch (Throwable throwable) {
      }

      methodHandle = handle;
   }
}
