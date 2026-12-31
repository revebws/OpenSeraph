package si.seraph.mod.overlay.hud;

import java.util.Comparator;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import si.seraph.mod.Seraph;
import si.seraph.mod.overlay.ModeOverlay;
import si.seraph.mod.overlay.PlayerData;
import si.seraph.mod.settings.OverlayModeSettings;
import si.seraph.mod.settings.SettingsView;

public enum OverlayGameMode {
   Bedwars(BedwarsSettingsReference.INSTANCE, OverlayComparators.INSTANCE.getComparator()) {
      private final BedwarsModeOverlay bedwarsOverlay = new BedwarsModeOverlay(this);

      @NotNull
      @Override
      public BedwarsModeOverlay getModeOverlay() {
         return this.bedwarsOverlay;
      }
   },
   Duels(DuelsSettingsReference.INSTANCE, null, 2, null),
   Skywars(SkywarsSettingsReference.INSTANCE, OverlayComparators.INSTANCE.getSkywarsComparator());

   @NotNull
   private final Function1<SettingsView, OverlayModeSettings<?>> callback;
   @Nullable
   private final Comparator<PlayerData> comparator;
   @NotNull
   private final ModeOverlay defaultOverlay;
   private static final OverlayGameMode[] overlayGameModes = buildValues();
   private static final EnumEntries enumEntries = EnumEntriesKt.enumEntries(overlayGameModes);

   private OverlayGameMode(Function1<? super SettingsView, ? extends OverlayModeSettings<?>> callback, Comparator<PlayerData> comparator) {
      this.callback = (Function1)callback;
      this.comparator = comparator;
      this.defaultOverlay = new ConfiguredModeOverlay(this);
   }

   OverlayGameMode(Function1 callback, Comparator comparator, int mask, DefaultConstructorMarker defaultConstructorMarker) {
      this(callback, ((mask & 2) != 0) ? null : comparator);
   }

   /** The implementation shared by every mode, even when a constant overrides {@link #getModeOverlay()}. */
   final ModeOverlay getDefaultOverlay() {
      return this.defaultOverlay;
   }

   @Nullable
   public final Comparator<PlayerData> getComparator() {
      return this.comparator;
   }

   @NotNull
   public ModeOverlay getModeOverlay() {
      return this.defaultOverlay;
   }

   @NotNull
   public final OverlayModeSettings<?> getOverlayModeSettings() {
      return this.callback.invoke(Seraph.INSTANCE.getSettingsView());
   }

   @NotNull
   public static EnumEntries<OverlayGameMode> getEnumEntries() {
      return enumEntries;
   }

   private static final OverlayGameMode[] buildValues() {
      return new OverlayGameMode[]{Bedwars, Duels, Skywars};
   }

}
