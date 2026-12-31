package si.seraph.mod.ui;

import io.github.nilsen84.ultralight.UltralightViewListener.MessageLevel;
import io.github.nilsen84.ultralight.UltralightViewListener;
import org.apache.logging.log4j.Logger;

import si.seraph.mod.SeraphInitializer;

public final class BrowserViewListener implements UltralightViewListener {
   BrowserViewListener() {
   }

   @Override
   public void onAddConsoleMessage(MessageLevel level, String message, int lineNumber, int columnNumber, String sourceId) {
      Logger logger = SeraphInitializer.getLogger();
      Object[] logArgs = new Object[]{level, message};
      logger.info("console.log: {}: {}", logArgs);
   }
}
