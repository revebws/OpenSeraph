package si.seraph.mod.util;

import java.util.Locale;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentLinkedQueue;

import com.mojang.authlib.GameProfile;
import com.mojang.authlib.properties.Property;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.io.encoding.Base64;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.serialization.json.Json;
import org.jetbrains.annotations.NotNull;

import si.seraph.mod.SeraphInitializer;
import si.seraph.mod.overlay.DenickCache;

public final class SkinTextureDecoder {
   @NotNull
   public static final SkinTextureDecoder INSTANCE = new SkinTextureDecoder();
   @NotNull
   private static final Json json = KotlinDefaults.Json(null, JsonScope -> {
      JsonScope.setIgnoreUnknownKeys(true);
      return Unit.INSTANCE;
   }, 1, null);
   @NotNull
   private static final ConcurrentHashMap<String, DenickCache> denickCacheByName = new ConcurrentHashMap<>();
   @NotNull
   private static final ConcurrentLinkedQueue<String> nickedNames = new ConcurrentLinkedQueue<>();

   private SkinTextureDecoder() {
   }

   @NotNull
   public final ConcurrentHashMap<String, DenickCache> getDenickCacheByName() {
      return denickCacheByName;
   }

   @NotNull
   public final ConcurrentLinkedQueue<String> getNickedNames() {
      return nickedNames;
   }

   @NotNull
   public final Pair<Boolean, String> resolveNick(@NotNull GameProfile profile) {
      String name = profile.getName().toLowerCase(Locale.ROOT);
      DenickCache denickCache = denickCacheByName.get(name);
      boolean isNick;
      String realName;
      if (denickCache != null) {
         isNick = denickCache.isNick();
         realName = denickCache.getRealName();
      } else {
         Pair decoded = this.decodeSkinOwner(profile);
         isNick = (Boolean)decoded.getFirst();
         realName = (String)decoded.getSecond();
         if (realName != null) {
            denickCacheByName.put(name, new DenickCache(name, isNick, realName));
         }

         if (isNick) {
            nickedNames.add(name);
         }
      }

      return TuplesKt.to(isNick, realName);
   }

   private final Pair<Boolean, String> decodeSkinOwner(GameProfile gameProfile) {
      Property property1 = CollectionsKt.singleOrNull(gameProfile.getProperties().get("textures"));
      if (property1 == null) {
         return TuplesKt.to(false, null);
      } else {
         Property property = property1;

         Object result;
         try {
            String texturesJson = StringsKt.decodeToString(KotlinDefaults.decode(Base64.Default, property.getValue(), 0, 0, 6, null));
            Json decoderJson = json;
            decoderJson.getSerializersModule();
            result = KotlinInterop.constructResult(decoderJson.decodeFromString(TexturesPayload.Companion.serializer(), texturesJson));
         } catch (Throwable throwable) {
            result = KotlinInterop.constructResult(ResultKt.createFailure(throwable));
         }

         Throwable failure = KotlinInterop.exceptionOrNullResult(result);
         if (failure == null) {
            TexturesPayload texturesPayload = (TexturesPayload)result;
            return SpecialPlayers.getSkinOwnerNames().contains(texturesPayload.getProfileName())
               ? TuplesKt.to(true, null)
               : (
                  !Intrinsics.areEqual(texturesPayload.getProfileName(), gameProfile.getName())
                     ? TuplesKt.to(true, texturesPayload.getProfileName())
                     : TuplesKt.to(false, null)
               );
         } else {
            result = failure;
            SeraphInitializer.getLogger().error("Failed to decode skin textures payload for " + gameProfile, (Throwable)result);
            return TuplesKt.to(false, null);
         }
      }
   }

   public final void clearCache() {
      nickedNames.clear();
      denickCacheByName.clear();
   }
}
