package si.seraph.mod.feature;

import java.util.HashMap;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicReference;

import com.mojang.authlib.GameProfile;
import com.mojang.authlib.minecraft.MinecraftProfileTexture.Type;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import net.minecraft.client.entity.EntityPlayerSP;
import net.minecraft.util.ResourceLocation;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import si.seraph.mod.Seraph;
import si.seraph.mod.event.GetLocationCapeEvent;
import si.seraph.mod.event.Subscribe;
import si.seraph.mod.util.ChatUtil;

public final class NickCapeFeature {
   @NotNull
   public static final NickCapeFeature INSTANCE = new NickCapeFeature();
   @NotNull
   private static final HashMap<UUID, AtomicReference<ResourceLocation>> capesByProfileId = new HashMap<>();

   private NickCapeFeature() {
   }

   @NotNull
   public final HashMap<UUID, AtomicReference<ResourceLocation>> getCapesByProfileId() {
      return capesByProfileId;
   }

   @Subscribe
   public final void onGetLocationCape(@NotNull GetLocationCapeEvent event) {
      if (event.getLoc() == null) {
         UUID skinOwnerId = event.getInfo().getGameProfile().getId();
         EntityPlayerSP entityPlayerSP = ChatUtil.getMinecraft().thePlayer;
         UUID comparedOwnerId;
         UUID localPlayerId;
         if (entityPlayerSP == null) {
            UUID uUID = skinOwnerId;
            localPlayerId = null;
            comparedOwnerId = uUID;
         } else {
            localPlayerId = entityPlayerSP.getUniqueID();
            comparedOwnerId = skinOwnerId;
         }

         if (Intrinsics.areEqual(comparedOwnerId, localPlayerId) && Seraph.INSTANCE.getSettingsView().isShowCapeOnNickSkin()) {
            event.setLoc(this.getOwnCape());
         }
      }
   }

   @Nullable
   public final ResourceLocation getOwnCape() {
      GameProfile gameProfile = ChatUtil.getMinecraft().getSession().getProfile();
      if (gameProfile.getId() == null) {
         return null;
      } else {
         HashMap cache = capesByProfileId;
         Function1 loadCape = it -> {
            AtomicReference capeReference = new AtomicReference(null);
            ChatUtil.getMinecraft().getSkinManager().loadProfileTextures(gameProfile, (type, resourceLocation, minecraftProfileTexture) -> {
               if (type == Type.CAPE) {
                  capeReference.set(resourceLocation);
               }
            }, true);
            return capeReference;
         };
         return (ResourceLocation)((AtomicReference)cache.computeIfAbsent(gameProfile.getId(), key -> (AtomicReference<ResourceLocation>)loadCape.invoke(key))).get();
      }
   }
}
