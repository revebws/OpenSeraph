package si.seraph.mod.feature;

import java.util.ArrayList;
import java.util.List;

import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.ranges.RangesKt;
import net.minecraft.client.entity.EntityPlayerSP;
import net.minecraft.client.gui.ScaledResolution;
import org.jetbrains.annotations.NotNull;

import si.seraph.mod.event.RenderTickPostEvent;
import si.seraph.mod.event.Subscribe;
import si.seraph.mod.plugin.PluginHudRegistry;
import si.seraph.mod.plugin.Waypoint;
import si.seraph.mod.util.ChatUtil;

public final class WaypointHudFeature {
   @NotNull
   public static final WaypointHudFeature INSTANCE = new WaypointHudFeature();
   private static final String LABEL_SEPARATOR = " §7";

   private WaypointHudFeature() {
   }

   @Subscribe
   public final void onRenderTick(@NotNull RenderTickPostEvent event) {
      EntityPlayerSP thePlayer = ChatUtil.getMinecraft().thePlayer;
      if (thePlayer != null) {
         EntityPlayerSP entityPlayerSP = thePlayer;
         if (ChatUtil.getMinecraft().currentScreen == null) {
            List waypoints = PluginHudRegistry.INSTANCE.active();
            if (!waypoints.isEmpty()) {
               Iterable iterable = waypoints;
               ArrayList waypointDistances = new ArrayList(CollectionsKt.collectionSizeOrDefault(iterable, 10));

               for (Object item : iterable) {
                  Waypoint waypoint = (Waypoint)item;
                  waypointDistances.add(
                     TuplesKt.to(
                        waypoint,
                        DistanceFeature.distanceBetween(
                           entityPlayerSP.posX, entityPlayerSP.posY, entityPlayerSP.posZ, waypoint.getX(), waypoint.getY(), waypoint.getZ()
                        )
                     )
                  );
               }

               iterable = waypointDistances;
               iterable = CollectionsKt.sortedWith(iterable, new ByDistanceComparator());
               waypointDistances = new ArrayList(CollectionsKt.collectionSizeOrDefault(iterable, 10));

               for (Object entry : iterable) {
                  Pair waypointEntry = (Pair)entry;
                  Waypoint waypoint = (Waypoint)waypointEntry.component1();
                  double distance = ((Number)waypointEntry.component2()).doubleValue();
                  String direction = DistanceFeature.getCompassDirection(waypoint.getX() - entityPlayerSP.posX, waypoint.getZ() - entityPlayerSP.posZ);
                  waypointDistances.add(TuplesKt.to(waypoint.getColour(), waypoint.getName() + LABEL_SEPARATOR + DistanceFeature.formatDistance(distance) + ' ' + direction));
               }

               List hudLines = waypointDistances;
               ScaledResolution scaledResolution = new ScaledResolution(ChatUtil.getMinecraft());
               int y = RangesKt.coerceIn(PluginHudRegistry.INSTANCE.getAnchorY(), 0, scaledResolution.getScaledHeight() - hudLines.size() * 10);

               for (Pair line : (Iterable<Pair>)hudLines) {
                  int color = ((Number)line.component1()).intValue();
                  String label = (String)line.component2();
                  ChatUtil.getMinecraft().fontRendererObj.drawStringWithShadow(label, PluginHudRegistry.INSTANCE.getAnchorX(), y, color);
                  y += 10;
               }
            }
         }
      }
   }
}
