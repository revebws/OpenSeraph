package si.seraph.mod.util;

import java.util.Map;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.CompletionException;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Ref.BooleanRef;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class FutureUtil {
   @NotNull
   public static final Void failWithUserError(@NotNull String msg) {
      throw new UserFacingException(msg);
   }

   @NotNull
   public static final <T> CompletableFuture<T> failedFuture(@NotNull Throwable cause) {
      CompletableFuture completableFuture = new CompletableFuture();
      completableFuture.completeExceptionally(cause);
      return completableFuture;
   }

   @NotNull
   public static final Throwable unwrapCompletion(@NotNull Throwable receiver) {
      CompletionException completionException = receiver instanceof CompletionException ? (CompletionException)receiver : null;
      if (completionException != null) {
         Throwable throwable = completionException.getCause();
         if (throwable != null) {
            return throwable;
         }
      }

      return receiver;
   }

   @Nullable
   public static final <T> T produceIf(boolean condition, @NotNull Function0<? extends T> producer) {
      return (T)(condition ? producer.invoke() : null);
   }

   public static final <K, V> boolean computeIfAbsentTracked(@NotNull Map<K, V> receiver, K key, @NotNull Function0<? extends V> value) {
      BooleanRef booleanRef = new BooleanRef();
      Function1 callback = new ComputeTrackingFunction(booleanRef, value);
      receiver.computeIfAbsent(key, new FunctionAdapter(callback));
      return booleanRef.element;
   }
}
