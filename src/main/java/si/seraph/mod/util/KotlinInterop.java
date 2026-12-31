package si.seraph.mod.util;

import kotlin.Result;
import kotlin.ResultKt;

/** Java equivalents of the members of Kotlin value classes, whose real names are not legal in Java. */
public final class KotlinInterop {
   private KotlinInterop() {
   }

   public static Object constructResult(Object value) {
      return value;
   }

   public static boolean isFailureResult(Object result) {
      return exceptionOrNullResult(result) != null;
   }

   public static boolean isSuccessResult(Object result) {
      return !isFailureResult(result);
   }

   public static Object getOrNull(Object result) {
      return isFailureResult(result) ? null : result;
   }

   public static Throwable exceptionOrNullResult(Object result) {
      try {
         ResultKt.throwOnFailure(result);
         return null;
      } catch (Throwable throwable) {
         return throwable;
      }
   }

   /** Boxes a raw result into {@link Result}, as Kotlin does when a Result is returned as a plain object. */
   public static Result boxResult(Object value) {
      try {
         return (Result)Result.class.getMethod("box-impl", Object.class).invoke(null, value);
      } catch (ReflectiveOperationException exception) {
         throw new IllegalStateException(exception);
      }
   }

   public static byte constructUByte(byte value) {
      return value;
   }

   public static int constructUInt(int value) {
      return value;
   }

   public static int hashCodeUByte(byte value) {
      return Byte.hashCode(value);
   }

   public static String toStringUByte(byte value) {
      return Integer.toString(value & 255);
   }

   /** Something that may throw any exception; Kotlin has no checked exceptions, Java lambdas do. */
   @FunctionalInterface
   public interface ThrowingSupplier<T> {
      T get() throws Throwable;
   }

   @lombok.SneakyThrows
   public static <T> T unchecked(ThrowingSupplier<T> supplier) {
      return supplier.get();
   }

   /** Rethrows any exception without declaring it. Use as {@code throw KotlinInterop.sneakyThrow(e)}. */
   public static RuntimeException sneakyThrow(Throwable throwable) {
      throw KotlinInterop.<RuntimeException>uncheckedCast(throwable);
   }

   private static <E extends Throwable> E uncheckedCast(Throwable throwable) throws E {
      throw (E)throwable;
   }
}
