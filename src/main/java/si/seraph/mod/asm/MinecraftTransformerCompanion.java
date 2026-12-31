package si.seraph.mod.asm;

import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiScreen;
import net.minecraft.client.multiplayer.WorldClient;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import si.seraph.mod.Seraph;
import si.seraph.mod.event.ClientTickEvent;
import si.seraph.mod.event.ClientTickPostEvent;
import si.seraph.mod.event.DisplayGuiScreenEvent;
import si.seraph.mod.event.Event;
import si.seraph.mod.event.EventBus;
import si.seraph.mod.event.WorldUnloadEvent;

public final class MinecraftTransformerCompanion {

   private MinecraftTransformerCompanion() {
   }

   @JvmStatic
   public final void onTick() {
      Seraph.INSTANCE.getEventBus().post(new ClientTickEvent());
   }

   @JvmStatic
   public final void onTickPost() {
      Seraph.INSTANCE.getEventBus().post(new ClientTickPostEvent());
   }

   @JvmStatic
   public final void onWorldUnload(@Nullable WorldClient worldClient) {
      Seraph.INSTANCE.getEventBus().post(new WorldUnloadEvent(worldClient));
   }

   @JvmStatic
   public final boolean onDisplayGuiScreen(@NotNull Minecraft minecraft, @Nullable GuiScreen guiScreen) {
      DisplayGuiScreenEvent displayGuiScreenEvent = new DisplayGuiScreenEvent(minecraft.currentScreen, guiScreen);
      EventBus eventBus = Seraph.INSTANCE.getEventBus();
      Event event = displayGuiScreenEvent;
      eventBus.post(event);
      return displayGuiScreenEvent.isCancelled();
   }

   public MinecraftTransformerCompanion(DefaultConstructorMarker defaultConstructorMarker) {
      this();
   }
}
