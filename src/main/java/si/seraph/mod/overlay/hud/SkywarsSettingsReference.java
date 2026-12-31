package si.seraph.mod.overlay.hud;

import kotlin.jvm.internal.PropertyReference1Impl;

import si.seraph.mod.settings.SettingsView;

final class SkywarsSettingsReference extends PropertyReference1Impl {
   public static final SkywarsSettingsReference INSTANCE = new SkywarsSettingsReference();

   SkywarsSettingsReference() {
      super(SettingsView.class, "skywarsOverlay", "getSkywarsOverlay()Lsi/seraph/B/P/e;", 0);
   }

   @Override
   public Object get(Object settings) {
      return ((SettingsView)settings).getSkywarsOverlay();
   }
}
