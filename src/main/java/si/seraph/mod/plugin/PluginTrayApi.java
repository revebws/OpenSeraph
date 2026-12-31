package si.seraph.mod.plugin;

import java.awt.TrayIcon.MessageType;
import java.util.Locale;

import kotlin.jvm.JvmOverloads;
import org.jetbrains.annotations.NotNull;

import si.seraph.mod.util.SystemTrayManager;

public final class PluginTrayApi {
   @NotNull
   private final PluginModule pluginContext;

   public PluginTrayApi(@NotNull PluginModule pluginContext) {
      this.pluginContext = pluginContext;
   }

   private final boolean canUseTray() {
      return PluginContext.INSTANCE.isAllowed(this.pluginContext.getModuleName(), "tray");
   }

   public final boolean isSupported() {
      return SystemTrayManager.INSTANCE.isSupported();
   }

   @JvmOverloads
   public final boolean show(@NotNull String tooltip) {
      return this.canUseTray() && SystemTrayManager.INSTANCE.createTrayIcon(tooltip);
   }

   public static boolean show$default(PluginTrayApi pluginTrayApi, String tooltip, int mask, Object unused) {
      if ((mask & 1) != 0) {
         tooltip = "Seraph";
      }

      return pluginTrayApi.show(tooltip);
   }

   public final void hide() {
      if (this.canUseTray()) {
         SystemTrayManager.INSTANCE.removeTrayIcon();
      }
   }

   public final void setTooltip(@NotNull String tooltip) {
      if (this.canUseTray()) {
         SystemTrayManager.INSTANCE.setTooltip(tooltip);
      }
   }

   @JvmOverloads
   public final void notify(@NotNull String title, @NotNull String message, @NotNull String type) {
      if (this.canUseTray()) {
         MessageType parsedType;
         label25: {
            String typeName = type.toLowerCase(Locale.ROOT);
            switch (typeName) {
               case "none":
                  parsedType = MessageType.NONE;
                  break label25;
                  
               case "error":
                  parsedType = MessageType.ERROR;
                  break label25;
                  
               case "warning":
                  parsedType = MessageType.WARNING;
                  break label25;
            }

            parsedType = MessageType.INFO;
         }

         MessageType messageType = parsedType;
         SystemTrayManager.INSTANCE.showNotification(title, message, messageType);
      }
   }

   public static void notify$default(PluginTrayApi pluginTrayApi, String title, String message, String type, int mask, Object unused) {
      if ((mask & 4) != 0) {
         type = "info";
      }

      pluginTrayApi.notify(title, message, type);
   }

   @JvmOverloads
   public final boolean show() {
      return show$default(this, null, 1, null);
   }

   @JvmOverloads
   public final void notify(@NotNull String title, @NotNull String message) {
      notify$default(this, title, message, null, 4, null);
   }
}
