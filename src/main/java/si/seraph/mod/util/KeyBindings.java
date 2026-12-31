package si.seraph.mod.util;

import java.util.ArrayList;
import java.util.List;

import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import net.minecraft.client.settings.KeyBinding;
import org.jetbrains.annotations.NotNull;

import si.seraph.mod.Seraph;
import si.seraph.mod.event.ConfigUpdateEvent;
import si.seraph.mod.event.Subscribe;
import si.seraph.mod.settings.AutotextEntry;

public final class KeyBindings {
   @NotNull
   private final KeyBinding keyBinding = new KeyBinding("", 0, "key.categories.misc");
   @NotNull
   private final KeyBinding patKey = new KeyBinding("", 0, "key.categories.misc");
   @NotNull
   private final KeyBinding openConfigKey = new KeyBinding("", 0, "key.categories.misc");
   @NotNull
   private final KeyBinding recheckKey = new KeyBinding("", 0, "key.categories.misc");
   @NotNull
   private final KeyBinding clearPlayersKey = new KeyBinding("", 0, "key.categories.misc");
   @NotNull
   private final KeyBinding toggleOverlayKey = new KeyBinding("", 0, "key.categories.misc");
   @NotNull
   private List<? extends Pair<? extends KeyBinding, AutotextEntry>> autotextBindings = CollectionsKt.emptyList();

   public KeyBindings() {
      this.reloadKeyBindings();
   }

   @NotNull
   public final KeyBinding getKeyBinding() {
      return this.keyBinding;
   }

   @NotNull
   public final KeyBinding getPatKey() {
      return this.patKey;
   }

   @NotNull
   public final KeyBinding getOpenConfigKey() {
      return this.openConfigKey;
   }

   @NotNull
   public final KeyBinding getRecheckKey() {
      return this.recheckKey;
   }

   @NotNull
   public final KeyBinding getClearPlayersKey() {
      return this.clearPlayersKey;
   }

   @NotNull
   public final KeyBinding getToggleOverlayKey() {
      return this.toggleOverlayKey;
   }

   @NotNull
   public final List<Pair<KeyBinding, AutotextEntry>> getList() {
      return (List<Pair<KeyBinding, AutotextEntry>>)this.autotextBindings;
   }

   private final void reloadKeyBindings() {
      this.keyBinding.setKeyCode(Seraph.INSTANCE.getSettingsView().getNickKeyCode());
      Object unusedObject = null;
      this.patKey.setKeyCode(Seraph.INSTANCE.getSettingsView().getPatKeyCode());
      this.openConfigKey.setKeyCode(Seraph.INSTANCE.getSettingsView().getOpenConfigKeyCode());
      this.recheckKey.setKeyCode(Seraph.INSTANCE.getSettingsView().getRecheckKeyCode());
      this.clearPlayersKey.setKeyCode(Seraph.INSTANCE.getSettingsView().getClearPlayersKeyCode());
      this.toggleOverlayKey.setKeyCode(Seraph.INSTANCE.getSettingsView().getToggleOverlayKeyCode());
      Iterable autotext = Seraph.INSTANCE.getSettingsView().getAutotext();
      ArrayList boundEntries = new ArrayList();

      for (Object element : autotext) {
         AutotextEntry autotextEntry = (AutotextEntry)element;
         if (autotextEntry.getKeybind() != 0) {
            boundEntries.add(element);
         }
      }

      autotext = boundEntries;
      boundEntries = new ArrayList(CollectionsKt.collectionSizeOrDefault(autotext, 10));

      for (Object entryElement : autotext) {
         AutotextEntry autotextEntry1 = (AutotextEntry)entryElement;
         boundEntries.add(TuplesKt.to(new KeyBinding("", autotextEntry1.getKeybind(), "key.categories.misc"), autotextEntry1));
      }

      this.autotextBindings = boundEntries;
      KeyBinding.resetKeyBindingArrayAndHash();
   }

   @Subscribe
   public final void onConfigUpdate(@NotNull ConfigUpdateEvent event) {
      this.reloadKeyBindings();
   }
}
