package si.seraph.mod.feature.anticheat;

import java.util.LinkedHashMap;
import java.util.Map;

import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.JvmField;
import kotlin.ranges.RangesKt;
import net.minecraft.entity.player.EntityPlayer;
import org.jetbrains.annotations.NotNull;

import si.seraph.mod.Seraph;
import si.seraph.mod.plugin.PluginAnticheatRegistry;
import si.seraph.mod.plugin.PluginContext;
import si.seraph.mod.plugin.RegisteredAnticheatCheck;

public final class AnticheatManager {
   @JvmField
   public int primaryCounter;
   @JvmField
   public int secondaryCounter;
   @JvmField
   @NotNull
   public AnticheatPlayerState anticheatPlayerState;
   @NotNull
   private final Map<AnticheatCheckType, AnticheatCheck> checks;
   @NotNull
   private final Map<String, AnticheatCheck> pluginChecks;
   private boolean autoBlockFlagged;

   public AnticheatManager() {
      super();
      Object unused = null;
      this.anticheatPlayerState = new AnticheatPlayerState();
      Iterable enumEntries = AnticheatCheckType.getEnumEntries();
      Map checksByType = new LinkedHashMap(RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault(enumEntries, 10)), 16));

      for (Object entry : enumEntries) {
         AnticheatCheckType anticheatCheckType = (AnticheatCheckType)entry;
         AnticheatCheck anticheatCheck = anticheatCheckType.getCallback().invoke();
         checksByType.put(entry, anticheatCheck);
      }

      this.checks = checksByType;
      this.pluginChecks = new LinkedHashMap<>();
   }

   public final boolean isAutoBlockFlagged() {
      return this.autoBlockFlagged;
   }

   public final void setAutoBlockFlagged(boolean autoBlockFlagged) {
      this.autoBlockFlagged = autoBlockFlagged;
   }

   public final void update(@NotNull EntityPlayer player) {
      this.anticheatPlayerState.updateFrom(player);

      for (AnticheatCheckType anticheatCheckType : AnticheatCheckType.getEnumEntries()) {
         AnticheatCheck anticheatCheck = MapsKt.getValue(this.checks, anticheatCheckType);
         if (anticheatCheckType.getEnabledCheck().invoke(Seraph.INSTANCE.getSettingsView())) {
            anticheatCheck.update(player);
         } else {
            anticheatCheck.reset();
         }
      }

      for (RegisteredAnticheatCheck registeredAnticheatCheck : PluginAnticheatRegistry.INSTANCE.entries()) {
         Map checkCache = this.pluginChecks;
         String registeredAnticheatCheckId = registeredAnticheatCheck.getId();
         Object existing = checkCache.get(registeredAnticheatCheckId);
         Object resolved;
         if (existing == null) {
            AnticheatCheck anticheatCheck = registeredAnticheatCheck.getFactory().invoke();
            checkCache.put(registeredAnticheatCheckId, anticheatCheck);
            resolved = anticheatCheck;
         } else {
            resolved = existing;
         }

         AnticheatCheck pluginCheck = (AnticheatCheck)resolved;
         if (PluginContext.INSTANCE.isPluginEnabled(registeredAnticheatCheck.getPluginName())) {
            pluginCheck.update(player);
         } else {
            pluginCheck.reset();
         }
      }
   }

   public final boolean isFlagged(@NotNull AnticheatCheckType type) {
      return MapsKt.getValue(this.checks, type).isFlagged();
   }

   public final void reset(@NotNull AnticheatCheckType type) {
      MapsKt.getValue(this.checks, type).reset();
   }

   public final boolean isPluginCheckFlagged(@NotNull String id) {
      AnticheatCheck anticheatCheck = this.pluginChecks.get(id);
      return anticheatCheck != null && anticheatCheck.isFlagged();
   }

   public final void resetPluginCheck(@NotNull String id) {
      AnticheatCheck anticheatCheck = this.pluginChecks.get(id);
      if (anticheatCheck != null) {
         anticheatCheck.reset();
      }
   }
}
