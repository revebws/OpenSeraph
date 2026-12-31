package si.seraph.mod.plugin;

import java.util.List;

import kotlin.jvm.JvmOverloads;
import net.minecraft.client.entity.EntityPlayerSP;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import si.seraph.mod.feature.DistanceFeature;
import si.seraph.mod.util.ChatUtil;

public final class PluginWorldTextApi {
   @NotNull
   private final PluginModule pluginContext;

   public PluginWorldTextApi(@NotNull PluginModule pluginContext) {
      this.pluginContext = pluginContext;
   }

   private final boolean canRender() {
      return PluginContext.INSTANCE.isAllowed(this.pluginContext.getModuleName(), "render");
   }

   @JvmOverloads
   public final boolean set(@NotNull String name, double x, double y, double z, long colour) {
      return this.canRender() && PluginHudRegistry.INSTANCE.set(this.pluginContext.getModuleName(), name, x, y, z, (int)colour);
   }

   public static boolean set$default(PluginWorldTextApi pluginWorldTextApi, String name, double x, double y, double z, long colour, int mask, Object unused) {
      if ((mask & 16) != 0) {
         colour = 4294967295L;
      }

      return pluginWorldTextApi.set(name, x, y, z, colour);
   }

   public final boolean remove(@NotNull String name) {
      return PluginHudRegistry.INSTANCE.remove(this.pluginContext.getModuleName(), name);
   }

   public final void clear() {
      PluginHudRegistry.INSTANCE.clear(this.pluginContext.getModuleName());
   }

   @NotNull
   public final List<String> list() {
      return PluginHudRegistry.INSTANCE.names(this.pluginContext.getModuleName());
   }

   public final boolean setPosition(int x, int y) {
      if (!this.canRender()) {
         return false;
      } else {
         PluginHudRegistry.INSTANCE.anchor(x, y);
         return true;
      }
   }

   public final double distanceTo(@NotNull String name) {
      Waypoint foundWaypoint = PluginHudRegistry.INSTANCE.get(this.pluginContext.getModuleName(), name);
      if (foundWaypoint == null) {
         return -1.0;
      } else {
         Waypoint waypoint = foundWaypoint;
         EntityPlayerSP thePlayer = ChatUtil.getMinecraft().thePlayer;
         if (thePlayer == null) {
            return -1.0;
         } else {
            EntityPlayerSP entityPlayerSP = thePlayer;
            return DistanceFeature.distanceBetween(entityPlayerSP.posX, entityPlayerSP.posY, entityPlayerSP.posZ, waypoint.getX(), waypoint.getY(), waypoint.getZ());
         }
      }
   }

   @Nullable
   public final String directionTo(@NotNull String name) {
      Waypoint foundWaypoint = PluginHudRegistry.INSTANCE.get(this.pluginContext.getModuleName(), name);
      if (foundWaypoint == null) {
         return null;
      } else {
         Waypoint waypoint = foundWaypoint;
         EntityPlayerSP thePlayer = ChatUtil.getMinecraft().thePlayer;
         if (thePlayer == null) {
            return null;
         } else {
            EntityPlayerSP entityPlayerSP = thePlayer;
            return DistanceFeature.getCompassDirection(waypoint.getX() - entityPlayerSP.posX, waypoint.getZ() - entityPlayerSP.posZ);
         }
      }
   }

   @JvmOverloads
   public final boolean set(@NotNull String name, double x, double y, double z) {
      return set$default(this, name, x, y, z, 0L, 16, null);
   }
}
