package si.seraph.mod.event.invoke;

import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;

import kotlin.jvm.functions.Function1;
import lombok.SneakyThrows;
import org.jetbrains.annotations.NotNull;

import si.seraph.mod.util.KotlinInterop;

final class Java9LookupFactory {
   private Java9LookupFactory() {
   }

   @NotNull
   @SneakyThrows
   static Function1<Class<?>, Lookup> create() {
      Lookup lookup = MethodHandles.lookup();
      Class[] parameterTypes = new Class[]{Lookup.class};
      MethodType methodType = MethodType.methodType(Lookup.class, Class.class, parameterTypes);
      MethodHandle methodHandle = lookup.findStatic(MethodHandles.class, "privateLookupIn", methodType);
      return it -> KotlinInterop.unchecked(() -> (Lookup)methodHandle.invokeExact((Class)it, (Lookup)lookup));
   }
}
