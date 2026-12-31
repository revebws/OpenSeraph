package si.seraph.mod.util;

import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import si.seraph.mod.overlay.OverlayCell;
import si.seraph.mod.overlay.TextCell;

public final class AsyncStates {
   public static final <T> T getOrElse(@NotNull AsyncState<? extends T> receiver, @NotNull Function0<? extends T> fallback) {
      return (T)(receiver instanceof Done ? ((Done)receiver).getValue() : fallback.invoke());
   }

   @NotNull
   public static final <T, R> AsyncState<R> map(@NotNull AsyncState<? extends T> receiver, @NotNull Function1<? super T, ? extends R> transform) {
      AsyncState asyncState;
      if (receiver instanceof Done) {
         asyncState = new Done<>(((Function1)transform).invoke(((Done)receiver).getValue()));
      } else if (receiver instanceof Loading) {
         asyncState = Loading.INSTANCE;
      } else {
         if (!(receiver instanceof Error)) {
            throw new NoWhenBranchMatchedException();
         }

         asyncState = new Error(((Error)receiver).getError());
      }

      return asyncState;
   }

   @Nullable
   public static final <T> T getOrNull(@NotNull AsyncState<? extends T> receiver) {
      return (T)((receiver instanceof Done ? (Done)receiver : null) != null ? (receiver instanceof Done ? (Done)receiver : null).getValue() : null);
   }

   public static final <T> T getOrDefault(@NotNull AsyncState<? extends T> receiver, T fallback) {
      return (T)(receiver instanceof Done ? ((Done)receiver).getValue() : fallback);
   }

   public static final <T, R> R fold(
      @NotNull AsyncState<? extends T> receiver,
      @NotNull Function1<? super T, ? extends R> onDone,
      @NotNull Function1<? super Throwable, ? extends R> onError,
      @NotNull Function0<? extends R> onFetching
   ) {
      Object folded;
      if (receiver instanceof Done) {
         folded = ((Function1)onDone).invoke(((Done)receiver).getValue());
      } else if (receiver instanceof Error) {
         folded = onError.invoke(((Error)receiver).getError());
      } else {
         if (!(receiver instanceof Loading)) {
            throw new NoWhenBranchMatchedException();
         }

         folded = onFetching.invoke();
      }

      return (R)folded;
   }

   @NotNull
   public static final <T> AsyncState<T> fromResult(@NotNull Object result) {
      Throwable failure = KotlinInterop.exceptionOrNullResult(result);
      AsyncState asyncState;
      if (failure == null) {
         asyncState = new Done<>(result);
      } else {
         Throwable throwable = failure;
         asyncState = new Error(throwable);
      }

      return asyncState;
   }

   public static final <T> boolean isDoneAnd(@NotNull AsyncState<? extends T> receiver, @NotNull Function1<? super T, Boolean> predicate) {
      return receiver instanceof Done && (Boolean)((Function1)predicate).invoke(((Done)receiver).getValue());
   }

   public static final <T> boolean isErrorAnd(@NotNull AsyncState<? extends T> receiver, @NotNull Function1<? super Throwable, Boolean> predicate) {
      return receiver instanceof Error && predicate.invoke(((Error)receiver).getError());
   }

   @NotNull
   public static final <T> OverlayCell toCell(
      @NotNull AsyncState<? extends T> receiver,
      @NotNull String errorText,
      @NotNull String loadingText,
      @NotNull Function1<? super T, ? extends OverlayCell> onDone
   ) {
      OverlayCell overlayCell;
      if (receiver instanceof Loading) {
         overlayCell = new TextCell(loadingText, 0, 2, null);
      } else if (receiver instanceof Error) {
         overlayCell = new TextCell(errorText, -5592406);
      } else {
         if (!(receiver instanceof Done)) {
            throw new NoWhenBranchMatchedException();
         }

         overlayCell = (OverlayCell)((Function1)onDone).invoke(((Done)receiver).getValue());
      }

      return overlayCell;
   }

   @Nullable
   public static final <T> Double toSortValue(@NotNull AsyncState<? extends T> receiver, @NotNull Function1<? super T, Double> onDone) {
      Double sortValue;
      if (receiver instanceof Loading) {
         sortValue = 0.0;
      } else if (receiver instanceof Error) {
         sortValue = null;
      } else {
         if (!(receiver instanceof Done)) {
            throw new NoWhenBranchMatchedException();
         }

         sortValue = (Double)((Function1)onDone).invoke(((Done)receiver).getValue());
      }

      return sortValue;
   }
}
