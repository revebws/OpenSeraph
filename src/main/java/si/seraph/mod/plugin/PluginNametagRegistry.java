package si.seraph.mod.plugin;

import java.util.Map.Entry;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;

import com.mojang.authlib.GameProfile;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import si.seraph.mod.event.ModifyNametagEvent;
import si.seraph.mod.event.Subscribe;

public final class PluginNametagRegistry {
   @NotNull
   public static final PluginNametagRegistry INSTANCE = new PluginNametagRegistry();
   @NotNull
   private static final ConcurrentHashMap<String, ConcurrentHashMap<UUID, Decoration>> decorationsByPlugin = new ConcurrentHashMap<>();

   private PluginNametagRegistry() {
   }

   public final void set(@NotNull String pluginName, @NotNull UUID id, @Nullable String prefix2, @Nullable String suffix2) {
      ConcurrentMap pluginMap = decorationsByPlugin;
      Map playerDecorations = (Map)pluginMap.get(pluginName);
      if (playerDecorations == null) {
         ConcurrentHashMap newDecorations = new ConcurrentHashMap();
         playerDecorations = (Map)pluginMap.putIfAbsent(pluginName, newDecorations);
         if (playerDecorations == null) {
            playerDecorations = newDecorations;
         }
      }

      ConcurrentHashMap decorations = (ConcurrentHashMap)playerDecorations;
      CharSequence prefixChars = prefix2;
      if (prefixChars == null || prefixChars.length() == 0) {
         CharSequence suffixChars = suffix2;
         if (suffixChars == null || suffixChars.length() == 0) {
            decorations.remove(id);
            return;
         }
      }

      playerDecorations = decorations;
      String prefixOrEmpty = prefix2;
      if (prefix2 == null) {
         prefixOrEmpty = "";
      }

      String suffixOrEmpty = suffix2;
      if (suffix2 == null) {
         suffixOrEmpty = "";
      }

      String suffix = suffixOrEmpty;
      String prefix = prefixOrEmpty;
      playerDecorations.put(id, new Decoration(prefix, suffix));
   }

   public final void clear(@NotNull String pluginName, @NotNull UUID id) {
      ConcurrentHashMap decorations = decorationsByPlugin.get(pluginName);
      if (decorations != null) {
         Decoration decoration = (Decoration)decorations.remove(id);
      }
   }

   public final void clear(@NotNull String pluginName) {
      decorationsByPlugin.remove(pluginName);
   }

   public final void clearAll() {
      decorationsByPlugin.clear();
   }

   @Subscribe
   public final void onModifyNametag(@NotNull ModifyNametagEvent event) {
      if (!decorationsByPlugin.isEmpty()) {
         GameProfile gameProfile = event.getPlayer().getGameProfile();
         if (gameProfile != null) {
            UUID gameProfileId = gameProfile.getId();
            if (gameProfileId != null) {
               UUID uUID = gameProfileId;

               for (Entry entry : decorationsByPlugin.entrySet()) {
                  String pluginName = (String)entry.getKey();
                  ConcurrentHashMap decorations = (ConcurrentHashMap)entry.getValue();
                  if (!decorations.isEmpty() && PluginContext.INSTANCE.isPluginEnabled(pluginName)) {
                     Decoration foundDecoration = (Decoration)decorations.get(uUID);
                     if (foundDecoration != null) {
                        Decoration decoration = foundDecoration;
                        if (decoration.getPrefix().length() > 0) {
                           event.setPrefix(event.getPrefix() + decoration.getPrefix());
                        }

                        if (decoration.getSuffix().length() > 0) {
                           event.setSuffix(event.getSuffix() + decoration.getSuffix());
                        }
                     }
                  }
               }

               return;
            }
         }
      }
   }
}
