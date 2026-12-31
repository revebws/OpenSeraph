package si.seraph.mod.overlay.hud;

import kotlin.jvm.internal.PropertyReference1Impl;

import si.seraph.mod.settings.SettingsView;

final class BedwarsSettingsReference extends PropertyReference1Impl {
   public static final BedwarsSettingsReference INSTANCE = new BedwarsSettingsReference();

   BedwarsSettingsReference() {
      super(SettingsView.class, "bedwarsOverlay", "getBedwarsOverlay()Lsi/seraph/B/P/e;", 0);
   }

   @Override
   public Object get(Object settings) {
      return ((SettingsView)settings).getBedwarsOverlay();
   }
}
