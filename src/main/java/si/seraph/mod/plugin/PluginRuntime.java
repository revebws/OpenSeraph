package si.seraph.mod.plugin;

import java.util.Set;

import kotlin.collections.SetsKt;
import org.jetbrains.annotations.NotNull;
import org.mozilla.javascript.ContextFactory;

public final class PluginRuntime {
   @NotNull
   public static final String MODULE_SUFFIX = ".mod.js";
   @NotNull
   private static final ContextFactory contextFactory = new PluginContextFactory();
   @NotNull
   private static final Set<String> knownEvents;

   @NotNull
   public static final ContextFactory getContextFactory() {
      return contextFactory;
   }

   public static final Set access$getKNOWN_EVENTS$p() {
      return knownEvents;
   }

   static {
      String[] eventNames = new String[]{
         "actionBar",
         "serverMod",
         "anticheatFlag",
         "blockUpdate",
         "chat",
         "entityVelocity",
         "packet",
         "particleSpawn",
         "playerDeath",
         "playerInteract",
         "playerJoin",
         "playerLeave",
         "playerMove",
         "playerRespawn",
         "renderOverlay",
         "scoreboardObjective",
         "soundPlay",
         "tick",
         "title",
         "windowClose",
         "windowOpen",
         "worldUnload"
      };
      knownEvents = SetsKt.setOf(eventNames);
   }
}
