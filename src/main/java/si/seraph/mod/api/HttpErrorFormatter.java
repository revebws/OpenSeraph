package si.seraph.mod.api;

import java.util.Collection;
import java.util.List;

import kotlin.NoWhenBranchMatchedException;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import si.seraph.mod.Seraph;
import si.seraph.mod.util.KotlinDefaults;

public final class HttpErrorFormatter {
   private static final ApiKeySource sourceOf(String url) {
      ApiKeySource apiKeySource;
      if (url == null) {
         apiKeySource = ApiKeySource.SERAPH;
      } else if (!StringsKt.isBlank(Seraph.INSTANCE.getSettingsView().getHypixelCustomProxy())
         && KotlinDefaults.contains(url, Seraph.INSTANCE.getSettingsView().getHypixelCustomProxy(), false, 2, null)) {
         apiKeySource = ApiKeySource.HYPIXEL_PROXY;
      } else if (KotlinDefaults.contains(url, ".hypixel.net", false, 2, null)) {
         apiKeySource = ApiKeySource.HYPIXEL;
      } else {
         List<String> customCubelifyApis = Seraph.INSTANCE.getSettingsView().getCustomCubelifyApis();
         boolean matchesCustomApi;
         if ((Object)customCubelifyApis instanceof Collection && ((Collection)customCubelifyApis).isEmpty()) {
            matchesCustomApi = false;
         } else {
            label68: {
               for (Object customApi : customCubelifyApis) {
                  String customApiUrl = (String)customApi;
                  if (!StringsKt.isBlank(customApiUrl)
                     && KotlinDefaults.contains(
                        url, KotlinDefaults.substringBefore(KotlinDefaults.substringBefore(customApiUrl, '?', null, 2, null), '{', null, 2, null), false, 2, null
                     )) {
                     matchesCustomApi = true;
                     break label68;
                  }
               }

               matchesCustomApi = false;
            }
         }

         apiKeySource = matchesCustomApi ? ApiKeySource.CUSTOM : ApiKeySource.SERAPH;
      }

      return apiKeySource;
   }

   @NotNull
   public static final String describe(int statusCode, @Nullable String fallbackMessage, @Nullable String url) {
      ApiKeySource apiKeySource = sourceOf(url);
      String message;
      switch (HttpErrorFormatterSwitchMap.ordinalMap[apiKeySource.ordinal()]) {
         case 1:
            message = "Invalid Hypixel API key - generate one at developer.hypixel.net";
            break;
         case 2:
            message = "Your custom Hypixel proxy rejected the request - check the proxy URL/key in your API settings";
            break;
         case 3:
            message = "Your custom API rejected the request - check its URL and key or contact its developer";
            break;
         case 4:
            message = "Access denied (403) - your Seraph session may have expired, try re-logging";
            break;
         default:
            throw new NoWhenBranchMatchedException();
      }

      String rejectionMessage = message;
      if (statusCode == 400) {
         message = "Bad request (400)";
      } else if (statusCode == 401 || statusCode == 403) {
         message = rejectionMessage;
      } else if (statusCode == 404) {
         message = "Not found (404)";
      } else if (statusCode == 408) {
         message = "The request timed out (408) - try again";
      } else if (statusCode == 429) {
         message = "You're being rate limited (429) - wait a moment and try again";
      } else if (500 <= statusCode && statusCode < 600) {
         message = "Seraph or Hypixel is having issues (server error " + statusCode + ") - try again shortly";
      } else {
         message = fallbackMessage;
         if (fallbackMessage == null) {
            message = "Request failed (HTTP " + statusCode + ')';
         }
      }

      return message;
   }

   public static String describe$default(int self, String fallbackMessage, String url, int mask, Object unused) {
      if ((mask & 2) != 0) {
         fallbackMessage = null;
      }

      if ((mask & 4) != 0) {
         url = null;
      }

      return describe(self, fallbackMessage, url);
   }
}
