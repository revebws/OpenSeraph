package si.seraph.mod.forge;

import net.minecraft.client.Minecraft;
import net.minecraft.scoreboard.Scoreboard;
import net.minecraftforge.client.event.RenderGameOverlayEvent.ElementType;
import net.minecraftforge.client.event.RenderGameOverlayEvent.Post;
import net.minecraftforge.client.event.RenderGameOverlayEvent;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.fml.common.Mod.EventHandler;
import net.minecraftforge.fml.common.Mod.Instance;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.common.event.FMLInitializationEvent;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;

import si.seraph.mod.Seraph;
import si.seraph.mod.SeraphInitializer;
import si.seraph.mod.event.RenderHudPostEvent;
import si.seraph.mod.event.RenderTabListEvent;
import si.seraph.mod.forge.compat.ForceDisableTransformer;

@Mod(
   modid = "seraph",
   useMetadata = true
)
public class ForgeEventBridge {
   @Instance
   public static ForgeEventBridge INSTANCE;

   @EventHandler
   public void onInit(FMLInitializationEvent fMLInitializationEvent) {
      try {
         SeraphInitializer.start(FatalErrorHandler.INSTANCE);
         MinecraftForge.EVENT_BUS.register(this);
      } catch (Throwable throwable) {
         throw throwable;
      }
   }

   @SubscribeEvent
   public void onRenderOverlayPre(RenderGameOverlayEvent renderGameOverlayEvent) {
      if (renderGameOverlayEvent.type == ElementType.PLAYER_LIST) {
         if (ForceDisableTransformer.isToggleMode() && Seraph.INSTANCE.getOverlayManager().shouldRenderOverlay()) {
            renderGameOverlayEvent.setCanceled(true);
            return;
         }

         Scoreboard scoreboard = Minecraft.getMinecraft().theWorld.getScoreboard();
         RenderTabListEvent renderTabListEvent = new RenderTabListEvent(
            renderGameOverlayEvent.resolution.getScaledWidth(),
            scoreboard,
            scoreboard.getObjectiveInDisplaySlot(0),
            Minecraft.getMinecraft().ingameGUI.getTabList()
         );
         Seraph.INSTANCE.getEventBus().post(renderTabListEvent);
         if (renderTabListEvent.isCancelled()) {
            renderGameOverlayEvent.setCanceled(true);
         }
      }
   }

   @SubscribeEvent
   public void onRenderOverlayPost(Post post) {
      if (post.type == ElementType.ALL) {
         ForceDisableTransformer.updateToggleState();
         if (ForceDisableTransformer.isTabToggled()) {
            Scoreboard scoreboard = Minecraft.getMinecraft().theWorld.getScoreboard();
            RenderTabListEvent renderTabListEvent = new RenderTabListEvent(
               post.resolution.getScaledWidth(), scoreboard, scoreboard.getObjectiveInDisplaySlot(0), Minecraft.getMinecraft().ingameGUI.getTabList()
            );
            Seraph.INSTANCE.getEventBus().post(renderTabListEvent);
         }

         Seraph.INSTANCE.getEventBus().post(new RenderHudPostEvent(Minecraft.getMinecraft().ingameGUI.getTabList()));
      }
   }
}
