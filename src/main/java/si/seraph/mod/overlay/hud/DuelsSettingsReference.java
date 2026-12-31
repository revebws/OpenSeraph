package si.seraph.mod.overlay.hud;

import kotlin.jvm.internal.PropertyReference1Impl;

import si.seraph.mod.settings.SettingsView;

final class DuelsSettingsReference extends PropertyReference1Impl {
   public static final DuelsSettingsReference INSTANCE = new DuelsSettingsReference();

   DuelsSettingsReference() {
      super(SettingsView.class, "duelsOverlay", "getDuelsOverlay()Lsi/seraph/B/P/e;", 0);
   }

   @Override
   public Object get(Object settings) {
      return ((SettingsView)settings).getDuelsOverlay();
   }
}
