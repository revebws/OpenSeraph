package si.seraph.mod.util;

import java.awt.Color;
import java.awt.Graphics2D;
import java.awt.Image;
import java.awt.SystemTray;
import java.awt.TrayIcon.MessageType;
import java.awt.TrayIcon;
import java.awt.image.BufferedImage;

import kotlin.ResultKt;
import kotlin.Unit;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import si.seraph.mod.SeraphInitializer;

public final class SystemTrayManager {
   @NotNull
   public static final SystemTrayManager INSTANCE = new SystemTrayManager();
   @Nullable
   private static TrayIcon trayIcon;

   private SystemTrayManager() {
   }

   public final boolean isSupported() {
      return SystemTray.isSupported();
   }

   public final synchronized boolean createTrayIcon(@NotNull String tooltip) {
      if (!this.isSupported()) {
         return false;
      } else if (trayIcon != null) {
         return true;
      } else {
         SystemTrayManager systemTrayManager = this;

         SystemTrayManager manager;
         Object result;
         try {
            manager = systemTrayManager;
            TrayIcon createdIcon = new TrayIcon(manager.createIconImage(), tooltip);
            createdIcon.setImageAutoSize(true);
            SystemTray.getSystemTray().add(createdIcon);
            trayIcon = createdIcon;
            result = KotlinInterop.constructResult(true);
         } catch (Throwable throwable) {
            result = KotlinInterop.constructResult(ResultKt.createFailure(throwable));
         }

         Throwable failure = KotlinInterop.exceptionOrNullResult(result);
         if (failure != null) {
            Throwable error = failure;
            SeraphInitializer.getLogger().error("Failed to create system tray icon", error);
         }

         Boolean fallback = false;
         return (Boolean)(KotlinInterop.isFailureResult(result) ? fallback : result);
      }
   }

   public static boolean createTrayIcon$default(SystemTrayManager systemTrayManager, String tooltip, int mask, Object unused) {
      if ((mask & 1) != 0) {
         tooltip = "Seraph";
      }

      return systemTrayManager.createTrayIcon(tooltip);
   }

   public final synchronized void removeTrayIcon() {
      if (trayIcon != null) {
         TrayIcon existingIcon = trayIcon;

         try {
            SystemTray.getSystemTray().remove(existingIcon);
            KotlinInterop.constructResult(Unit.INSTANCE);
         } catch (Throwable throwable) {
            KotlinInterop.constructResult(ResultKt.createFailure(throwable));
         }

         trayIcon = null;
      }
   }

   public final synchronized void setTooltip(@NotNull String tooltip) {
      if (trayIcon != null) {
         trayIcon.setToolTip(tooltip);
      }
   }

   public final synchronized void showNotification(@NotNull String title, @NotNull String message, @NotNull MessageType type) {
      if (createTrayIcon$default(this, null, 1, null)) {
         Object result;
         try {
            Unit unit;
            if (trayIcon != null) {
               trayIcon.displayMessage(title, message, type);
               unit = Unit.INSTANCE;
            } else {
               unit = null;
            }

            result = KotlinInterop.constructResult(unit);
         } catch (Throwable throwable) {
            result = KotlinInterop.constructResult(ResultKt.createFailure(throwable));
         }

         Throwable failure = KotlinInterop.exceptionOrNullResult(result);
         if (failure != null) {
            SeraphInitializer.getLogger().error("Failed to display toast notification", failure);
         }
      }
   }

   private final Image createIconImage() {
      byte iconSize = 16;
      BufferedImage bufferedImage = new BufferedImage(iconSize, iconSize, 2);
      Graphics2D graphics2D = bufferedImage.createGraphics();
      graphics2D.setColor(new Color(91, 140, 255));
      graphics2D.fillRoundRect(0, 0, iconSize, iconSize, 4, 4);
      graphics2D.dispose();
      return bufferedImage;
   }
}
