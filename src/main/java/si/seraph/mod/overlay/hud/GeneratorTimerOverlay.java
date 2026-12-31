package si.seraph.mod.overlay.hud;

import java.util.List;

import kotlin.ResultKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import net.minecraft.util.IChatComponent;

import si.seraph.mod.Seraph;
import si.seraph.mod.api.HypixelData;
import si.seraph.mod.overlay.ModeOverlay;
import si.seraph.mod.overlay.OverlayCell;
import si.seraph.mod.overlay.OverlayColumn;
import si.seraph.mod.overlay.PlayerData;
import si.seraph.mod.overlay.TextCell;
import si.seraph.mod.util.ChatUtil;
import si.seraph.mod.util.GeneratorTimings;
import si.seraph.mod.util.KotlinDefaults;
import si.seraph.mod.util.KotlinInterop;
import si.seraph.mod.util.State;
import si.seraph.mod.util.TabCompletionHelper;

public final class GeneratorTimerOverlay implements ModeOverlay {
   private final ModeOverlay modeOverlay;
   final BedwarsSession session;

   GeneratorTimerOverlay(ModeOverlay modeOverlay, BedwarsSession session) {
      this.session = session;
      this.modeOverlay = modeOverlay;
   }

   @Override
   public List<OverlayCell> getHeaderCells() {
      if (!Seraph.INSTANCE.getSettingsView().isShowTimers()) {
         return CollectionsKt.emptyList();
      } else if (this.session.value == null) {
         return CollectionsKt.emptyList();
      } else {
         GeneratorTimings timings = this.session.getGame().getTimings();
         if (timings != null) {
            GeneratorTimings generatorTimings = timings;
            State state = GeneratorTimings.getState$default(generatorTimings, 0L, 1, null);
            String timerText = Seraph.INSTANCE.getSettingsView().isCompactTimers()
               ? "§aE(§f"
                  + state.getEmeraldCount()
                  + "§a): §7"
                  + state.getEmeraldTimer()
                  + " §bD(§f"
                  + state.getDiamondCount()
                  + "§b): §7"
                  + state.getDiamondTimer()
               : "§aEmeralds (§f"
                  + state.getEmeraldCount()
                  + "§a): §7"
                  + state.getEmeraldTimer()
                  + "  §bDiamonds (§f"
                  + state.getDiamondCount()
                  + "§b): §7"
                  + state.getDiamondTimer();

            Object defaultConstructorMarker = null;
            byte defaultsMask = 2;
            byte color = 0;
            return CollectionsKt.listOf(new TextCell(timerText, color, defaultsMask, (DefaultConstructorMarker)defaultConstructorMarker));
         } else {
            return CollectionsKt.emptyList();
         }
      }
   }

   @Override
   public List<OverlayCell> getFooterCells() {
      if (this.session.value == null) {
         return CollectionsKt.emptyList();
      } else {
         IChatComponent iChatComponent;
         if (Seraph.INSTANCE.getSettingsView().isBetterTab()) {
            Object capturedFooter = Seraph.INSTANCE.getWalter7AddonsFeature().getBetterTabFeature().getSavedFooter();
            if (capturedFooter instanceof IChatComponent) {
               iChatComponent = (IChatComponent)capturedFooter;
            } else {
               iChatComponent = null;
            }
         } else {
            Object result;
            try {
               Object rawFooter = TabCompletionHelper.INSTANCE.getFooterField().get(ChatUtil.getMinecraft().ingameGUI.getTabList());
               IChatComponent value = rawFooter instanceof IChatComponent ? (IChatComponent)rawFooter : null;

               result = KotlinInterop.constructResult(value);
            } catch (Throwable throwable) {
               result = KotlinInterop.constructResult(ResultKt.createFailure(throwable));
            }

            Object footerResult = KotlinInterop.getOrNull(result);

            iChatComponent = (IChatComponent)footerResult;
         }

         String footerFirstLine;
         label57: {
            if (iChatComponent != null) {
               String formattedText = iChatComponent.getFormattedText();
               if (formattedText != null) {
                  footerFirstLine = KotlinDefaults.substringBefore(formattedText, '\n', null, 2, null);
                  break label57;
               }
            }

            footerFirstLine = null;
         }

         CharSequence footerChars = footerFirstLine;
         return (!(footerChars != null && footerChars.length() != 0)) ? CollectionsKt.emptyList() : CollectionsKt.listOf(new TextCell(footerFirstLine, 0, 2, null));
      }
   }

   @Override
   public List<OverlayCell> getCompactHeaderCells() {
      return this.getHeaderCells();
   }

   @Override
   public List<OverlayColumn> getColumns() {
      return this.modeOverlay.getColumns();
   }

   @Override
   public List<OverlayCell> getCompactFooterCells() {
      return this.modeOverlay.getCompactFooterCells();
   }

   @Override
   public String formatNamePrefix(HypixelData hypixel) {
      return this.modeOverlay.formatNamePrefix(hypixel);
   }

   @Override
   public OverlayCell createCompactStatCell(PlayerData player) {
      return this.modeOverlay.createCompactStatCell(player);
   }

   @Override
   public OverlayCell createHealthCell(PlayerData data, OverlayGameMode mode) {
      return this.modeOverlay.createHealthCell(data, mode);
   }
}
