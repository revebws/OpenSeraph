package si.seraph.mod.plugin;

import java.util.Collection;
import java.util.Iterator;
import java.util.Locale;
import java.util.UUID;

import com.mojang.authlib.GameProfile;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;
import net.minecraft.client.network.NetHandlerPlayClient;
import net.minecraft.client.network.NetworkPlayerInfo;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import si.seraph.mod.util.ChatUtil;
import si.seraph.mod.util.KotlinInterop;

public final class PlayerIdResolver {
   @Nullable
   public static final UUID resolvePlayerId(@NotNull String nameOrId) {
      try {
         return UUID.fromString(nameOrId);
      } catch (Throwable throwable) {
         KotlinInterop.constructResult(ResultKt.createFailure(throwable));
         String lowerName = nameOrId.toLowerCase(Locale.ROOT);
         NetHandlerPlayClient netHandlerPlayClient = ChatUtil.getMinecraft().getNetHandler();
         if (netHandlerPlayClient != null) {
            Collection playerInfoMap = netHandlerPlayClient.getPlayerInfoMap();
            if (playerInfoMap != null) {
               Iterable iterable = playerInfoMap;
               Iterator iterator = iterable.iterator();

               NetworkPlayerInfo networkPlayerInfo;
               while (true) {
                  if (!iterator.hasNext()) {
                     networkPlayerInfo = null;
                     break;
                  }

                  String name;

                  Object entry;
                  label33: {
                     entry = iterator.next();
                     NetworkPlayerInfo playerInfo = (NetworkPlayerInfo)entry;
                     GameProfile gameProfile = playerInfo.getGameProfile();
                     if (gameProfile != null) {
                        String gameProfileName = gameProfile.getName();
                        if (gameProfileName != null) {
                           name = gameProfileName.toLowerCase(Locale.ROOT);
                           break label33;
                        }
                     }

                     name = null;
                  }

                  if (Intrinsics.areEqual(name, lowerName)) {
                     networkPlayerInfo = (NetworkPlayerInfo)entry;
                     break;
                  }
               }
               if (networkPlayerInfo != null) {
                  GameProfile gameProfile = networkPlayerInfo.getGameProfile();
                  if (gameProfile != null) {
                     return gameProfile.getId();
                  }
               }
            }
         }

         return null;
      }
   }
}
