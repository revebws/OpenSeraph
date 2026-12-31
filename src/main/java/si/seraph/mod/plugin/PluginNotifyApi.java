package si.seraph.mod.plugin;

import kotlin.jvm.JvmOverloads;
import net.minecraft.client.gui.GuiIngame;
import org.jetbrains.annotations.NotNull;

import si.seraph.mod.util.ChatUtil;
import si.seraph.mod.util.SoundPlayer;

public final class PluginNotifyApi {
   @NotNull
   private final PluginModule pluginContext;

   public PluginNotifyApi(@NotNull PluginModule pluginContext) {
      this.pluginContext = pluginContext;
   }

   private final boolean canNotify() {
      return PluginContext.INSTANCE.isAllowed(this.pluginContext.getModuleName(), "notify");
   }

   @JvmOverloads
   public final void title(@NotNull String title, @NotNull String subtitle, int stay, int fadeIn, int fadeOut) {
      if (this.canNotify()) {
         ChatUtil.getMinecraft().addScheduledTask(() -> ChatUtil.showTitle(title, subtitle, stay, fadeIn, fadeOut));
      }
   }

   public static void title$default(PluginNotifyApi pluginNotifyApi, String title, String subtitle, int stay, int fadeIn, int fadeOut, int mask, Object unused) {
      if ((mask & 2) != 0) {
         subtitle = "";
      }

      if ((mask & 4) != 0) {
         stay = 60;
      }

      if ((mask & 8) != 0) {
         fadeIn = 0;
      }

      if ((mask & 16) != 0) {
         fadeOut = 0;
      }

      pluginNotifyApi.title(title, subtitle, stay, fadeIn, fadeOut);
   }

   public final void actionBar(@NotNull String message) {
      if (this.canNotify()) {
         ChatUtil.getMinecraft().addScheduledTask(() -> {
            GuiIngame guiIngame = ChatUtil.getMinecraft().ingameGUI;
            if (guiIngame != null) {
               guiIngame.setRecordPlaying(message, false);
            }
         });
      }
   }

   @JvmOverloads
   public final void sound(@NotNull String name, float volume, float pitch) {
      if (this.canNotify()) {
         SoundPlayer.INSTANCE.play(name, volume, pitch);
      }
   }

   public static void sound$default(PluginNotifyApi pluginNotifyApi, String name, float volume, float pitch, int mask, Object unused) {
      if ((mask & 2) != 0) {
         volume = 1.0F;
      }

      if ((mask & 4) != 0) {
         pitch = 1.0F;
      }

      pluginNotifyApi.sound(name, volume, pitch);
   }

   @JvmOverloads
   public final void title(@NotNull String title, @NotNull String subtitle, int stay, int fadeIn) {
      title$default(this, title, subtitle, stay, fadeIn, 0, 16, null);
   }

   @JvmOverloads
   public final void title(@NotNull String title, @NotNull String subtitle, int stay) {
      title$default(this, title, subtitle, stay, 0, 0, 24, null);
   }

   @JvmOverloads
   public final void title(@NotNull String title, @NotNull String subtitle) {
      title$default(this, title, subtitle, 0, 0, 0, 28, null);
   }

   @JvmOverloads
   public final void title(@NotNull String title) {
      title$default(this, title, null, 0, 0, 0, 30, null);
   }

   @JvmOverloads
   public final void sound(@NotNull String name, float volume) {
      sound$default(this, name, volume, 0.0F, 4, null);
   }

   @JvmOverloads
   public final void sound(@NotNull String name) {
      sound$default(this, name, 0.0F, 0.0F, 6, null);
   }
}
