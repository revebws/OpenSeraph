package si.seraph.mod.feature;

import lombok.SneakyThrows;
import net.minecraft.util.IChatComponent;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import si.seraph.mod.event.RenderHudPostEvent;
import si.seraph.mod.event.RenderTabListEvent;
import si.seraph.mod.event.Subscribe;
import si.seraph.mod.util.TabCompletionHelper;

public final class BetterTabFeature {
   @Nullable
   private Object savedHeader = UnsetMarker.INSTANCE;
   @Nullable
   private Object savedFooter = UnsetMarker.INSTANCE;

   @Nullable
   public final Object getSavedHeader() {
      return this.savedHeader;
   }

   public final void setSavedHeader(@Nullable Object header) {
      this.savedHeader = header;
   }

   @Nullable
   public final Object getSavedFooter() {
      return this.savedFooter;
   }

   public final void setSavedFooter(@Nullable Object footer) {
      this.savedFooter = footer;
   }

   @Subscribe(
      priority = 1000
   )
   @SneakyThrows
   public final void onRenderTabList(@NotNull RenderTabListEvent event) {
      if (SettingsAccess.settings().isBetterTab()) {
         this.savedFooter = TabCompletionHelper.INSTANCE.getFooterField().get(event.getGuiPlayerTabOverlay());
         this.savedHeader = TabCompletionHelper.INSTANCE.getHeaderField().get(event.getGuiPlayerTabOverlay());
         event.getGuiPlayerTabOverlay().resetFooterHeader();
      }
   }

   @Subscribe
   public final void onRenderHudPost(@NotNull RenderHudPostEvent event) {
      if (this.savedHeader != UnsetMarker.INSTANCE) {
         event.getGuiPlayerTabOverlay().setHeader((IChatComponent)this.savedHeader);
         this.savedHeader = UnsetMarker.INSTANCE;
      }

      if (this.savedFooter != UnsetMarker.INSTANCE) {
         event.getGuiPlayerTabOverlay().setFooter((IChatComponent)this.savedFooter);
         this.savedFooter = UnsetMarker.INSTANCE;
      }
   }
}
