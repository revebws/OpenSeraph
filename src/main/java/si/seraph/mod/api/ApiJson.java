package si.seraph.mod.api;

import java.io.InputStream;
import java.net.HttpURLConnection;

import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.io.CloseableKt;
import kotlinx.serialization.json.Json;
import org.jetbrains.annotations.NotNull;

import si.seraph.mod.util.KotlinDefaults;
import si.seraph.mod.util.KotlinInterop;

public final class ApiJson {
   @NotNull
   private static final Json json = KotlinDefaults.Json(null, JsonScope -> {
      JsonScope.setIgnoreUnknownKeys(true);
      JsonScope.setCoerceInputValues(true);
      return Unit.INSTANCE;
   }, 1, null);

   @NotNull
   public static final Json getJson() {
      return json;
   }

   public static final void drainResponse(@NotNull HttpURLConnection receiver) {

      try {
         int responseCode = receiver.getResponseCode();
         InputStream inputStream = (200 <= responseCode && responseCode < 300) ? receiver.getInputStream() : receiver.getErrorStream();
         Unit unit;
         if (inputStream != null) {
            InputStream responseStream = inputStream;
            Throwable throwable = null;

            try {
               InputStream stream = responseStream;
               byte[] buffer = new byte[4096];

               while (stream.read(buffer) != -1) {
               }
            } catch (Throwable readError) {
               throwable = readError;
               throw readError;
            } finally {
               CloseableKt.closeFinally(responseStream, throwable);
            }

            unit = Unit.INSTANCE;
         } else {
            unit = null;
         }

         KotlinInterop.constructResult(unit);
      } catch (Throwable throwable) {
         KotlinInterop.constructResult(ResultKt.createFailure(throwable));
      }
   }
}
