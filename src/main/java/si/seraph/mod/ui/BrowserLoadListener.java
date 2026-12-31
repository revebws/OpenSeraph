package si.seraph.mod.ui;

import io.github.nilsen84.ultralight.UltralightLoadListener;

public final class BrowserLoadListener implements UltralightLoadListener {
   final UltralightManager ultralightManager;

   BrowserLoadListener(UltralightManager ultralightManager) {
      this.ultralightManager = ultralightManager;
   }

   @Override
   public void onDOMReady(String url) {
      this.ultralightManager.setDomReady(true);
   }
}
