package si.seraph.mod.feature;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;

import kotlin.ResultKt;
import kotlin.collections.SetsKt;
import net.minecraft.client.network.NetHandlerPlayClient;
import net.minecraft.network.Packet;
import net.minecraft.network.play.server.S3FPacketCustomPayload;
import org.apache.logging.log4j.Logger;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import si.seraph.mod.SeraphInitializer;
import si.seraph.mod.event.PacketReceiveEvent;
import si.seraph.mod.event.Subscribe;
import si.seraph.mod.util.ChatUtil;
import si.seraph.mod.util.KotlinDefaults;
import si.seraph.mod.util.KotlinInterop;

public final class ServerFeatureRules {
   @NotNull
   public static final ServerFeatureRules INSTANCE = new ServerFeatureRules();
   @Nullable
   private static NetHandlerPlayClient netHandlerPlayClient;
   @NotNull
   private static Set<String> announcedFeatures = SetsKt.emptySet();

   private ServerFeatureRules() {
   }

   @Subscribe
   public final void onPacketReceive(@NotNull PacketReceiveEvent event) {
      Packet packet = event.getPacket();
      if (packet instanceof S3FPacketCustomPayload) {
         if (ClientChannelListener.getChannels(ClientChannelListener.getClientType()).contains(((S3FPacketCustomPayload)packet).getChannelName())) {
            if (netHandlerPlayClient != event.getNetHandler()) {
               netHandlerPlayClient = event.getNetHandler();
               announcedFeatures = SetsKt.emptySet();
            }

            Object result;
            try {
               result = KotlinInterop.constructResult(ClientChannelListener.readPayload((S3FPacketCustomPayload)packet));
            } catch (Throwable throwable) {
               result = KotlinInterop.constructResult(ResultKt.createFailure(throwable));
            }

            Throwable failure = KotlinInterop.exceptionOrNullResult(result);
            if (failure == null) {
               byte[] payloadBytes = (byte[])result;
               if ((byte[])result != null) {
                  byte[] payload = payloadBytes;
                  this.announceDisabledFeatures(
                     ((S3FPacketCustomPayload)packet).getChannelName(), ClientChannelListener.getDisabledFeatures(((S3FPacketCustomPayload)packet).getChannelName(), payload)
                  );
               }
            } else {
               result = failure;
               Logger logger = SeraphInitializer.getLogger();
               Object[] logArgs = new Object[]{((S3FPacketCustomPayload)packet).getChannelName(), result};
               logger.warn("Could not read a {} payload", logArgs);
            }
         }
      }
   }

   private final void announceDisabledFeatures(String channel, List<String> features) {
      Iterable iterable = features;
      ArrayList newFeatures = new ArrayList();

      for (Object item : iterable) {
         String feature = (String)item;
         if (!announcedFeatures.contains(feature)) {
            newFeatures.add(item);
         }
      }

      List unannounced = newFeatures;
      if (!unannounced.isEmpty()) {
         announcedFeatures = SetsKt.plus(announcedFeatures, unannounced);
         String resolvedClientName = ClientChannelListener.getClientName(channel);
         if (resolvedClientName != null) {
            String clientName = resolvedClientName;
            ChatUtil.sendMessage(
               "§eThis server has switched off "
                  + unannounced.size()
                  + ' '
                  + clientName
                  + ' '
                  + (unannounced.size() == 1 ? "feature" : "features")
                  + ": §f"
                  + KotlinDefaults.joinToString(unannounced, "§7, §f", null, null, 0, null, null, 62, null)
            );
            ChatUtil.sendMessage("§7The server asked your client to do that when you joined. Seraph is only telling you about it.");
         }
      }
   }
}
