package si.seraph.mod.event;

import kotlin.jvm.internal.Intrinsics;
import net.minecraft.client.gui.GuiScreen;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class DisplayGuiScreenEvent extends CancellableEvent {
   @Nullable
   private final GuiScreen current;
   @Nullable
   private final GuiScreen newScreen;

   public DisplayGuiScreenEvent(@Nullable GuiScreen current, @Nullable GuiScreen newScreen) {
      super(false, 1, null);
      this.current = current;
      this.newScreen = newScreen;
   }

   @Nullable
   public final GuiScreen getCurrent() {
      return this.current;
   }

   @Nullable
   public final GuiScreen getNewScreen() {
      return this.newScreen;
   }

   @Nullable
   public final GuiScreen component1() {
      return this.current;
   }

   @Nullable
   public final GuiScreen component2() {
      return this.newScreen;
   }

   @NotNull
   public final DisplayGuiScreenEvent copy(@Nullable GuiScreen guiScreen, @Nullable GuiScreen newScreen) {
      return new DisplayGuiScreenEvent(guiScreen, newScreen);
   }

   @NotNull
   @Override
   public String toString() {
      return "DisplayGuiScreenEvent(current=" + this.current + ", new=" + this.newScreen + ')';
   }

   @Override
   public int hashCode() {
      int hash = this.current == null ? 0 : this.current.hashCode();
      return hash * 31 + (this.newScreen == null ? 0 : this.newScreen.hashCode());
   }

   @Override
   public boolean equals(@Nullable Object other) {
      if (this == other) {
         return true;
      } else if (!(other instanceof DisplayGuiScreenEvent)) {
         return false;
      } else {
         DisplayGuiScreenEvent displayGuiScreenEvent = (DisplayGuiScreenEvent)other;
         return Intrinsics.areEqual(this.current, displayGuiScreenEvent.current) && Intrinsics.areEqual(this.newScreen, displayGuiScreenEvent.newScreen);
      }
   }
}
