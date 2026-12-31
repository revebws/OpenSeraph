package si.seraph.mod.event.invoke;

import java.lang.invoke.MethodHandles.Lookup;
import java.lang.invoke.MethodHandles;
import java.lang.reflect.Field;

import kotlin.jvm.functions.Function1;
import lombok.SneakyThrows;
import org.jetbrains.annotations.NotNull;

import si.seraph.mod.util.KotlinInterop;

final class Java8LookupFactory {
   private Java8LookupFactory() {
   }

   @NotNull
   @SneakyThrows
   static Function1<Class<?>, Lookup> create() {
      Field field = Lookup.class.getDeclaredField("allowedModes");
      field.setAccessible(true);
      return it -> {
         Lookup lookup = MethodHandles.lookup();
         KotlinInterop.unchecked(() -> {
            field.setInt(lookup, -1);
            return null;
         });
         return lookup.in(it);
      };
   }
}
