package si.seraph.mod.event.invoke;

import java.lang.invoke.MethodHandles.Lookup;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function1;
import org.jetbrains.annotations.NotNull;

public enum JavaVersionLookup {
   JAVA_8 {
      @NotNull
      @Override
      public Function1<Class<?>, Lookup> createLookupFactory() {
         return Java8LookupFactory.create();
      }
   },
   JAVA_9 {
      @NotNull
      @Override
      public Function1<Class<?>, Lookup> createLookupFactory() {
         return Java9LookupFactory.create();
      }
   };

   private static final JavaVersionLookup[] javaVersionLookups = createEntries();
   private static final EnumEntries enumEntries = EnumEntriesKt.enumEntries(javaVersionLookups);

   private JavaVersionLookup() {
   }

   @NotNull
   public abstract Function1<Class<?>, Lookup> createLookupFactory();

   @NotNull
   public static EnumEntries<JavaVersionLookup> getEnumEntries() {
      return enumEntries;
   }

   private static final JavaVersionLookup[] createEntries() {
      return new JavaVersionLookup[]{JAVA_8, JAVA_9};
   }

}
