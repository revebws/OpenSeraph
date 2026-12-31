package si.seraph.mod.asm;

import java.util.UUID;

import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.minecraft.client.network.NetworkPlayerInfo;
import net.minecraft.util.ResourceLocation;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import si.seraph.mod.Seraph;
import si.seraph.mod.event.GetLocationCapeEvent;
import si.seraph.mod.feature.PingReplacementFeature;

public final class NetworkPlayerInfoTransformerCompanion {
   private static final String GET_ID_EXPRESSION = "getId(...)";

   private NetworkPlayerInfoTransformerCompanion() {
   }

   @JvmStatic
   @Nullable
   public final Integer onGetResponseTime(@NotNull NetworkPlayerInfo playerInfo) {
      if (!Seraph.INSTANCE.isInitialized()) {
         return null;
      } else {
         PingReplacementFeature pingReplacementFeature = PingReplacementFeature.INSTANCE;
         UUID uUID = playerInfo.getGameProfile().getId();
         Intrinsics.checkNotNullExpressionValue(uUID, GET_ID_EXPRESSION);
         return pingReplacementFeature.getPing(uUID);
      }
   }

   @JvmStatic
   @Nullable
   public final ResourceLocation onGetLocationCape(@NotNull NetworkPlayerInfo info, @Nullable ResourceLocation resourceLocation) {
      GetLocationCapeEvent getLocationCapeEvent = new GetLocationCapeEvent(info, resourceLocation);
      Seraph.INSTANCE.getEventBus().post(getLocationCapeEvent);
      return getLocationCapeEvent.getLoc();
   }

   public NetworkPlayerInfoTransformerCompanion(DefaultConstructorMarker defaultConstructorMarker) {
      this();
   }
}
