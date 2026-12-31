package si.seraph.mod.plugin;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@PluginNamedType(
   name = "window",
   type = WindowData.class
)
public final class WindowData {
   private final int windowId;
   @NotNull
   private final String title;
   private final int slots;

   public WindowData(int windowId, @NotNull String title, int slots) {
      this.windowId = windowId;
      this.title = title;
      this.slots = slots;
   }

   public final int getWindowId() {
      return this.windowId;
   }

   @NotNull
   public final String getTitle() {
      return this.title;
   }

   public final int getSlots() {
      return this.slots;
   }

   public final int component1() {
      return this.windowId;
   }

   @NotNull
   public final String component2() {
      return this.title;
   }

   public final int component3() {
      return this.slots;
   }

   @NotNull
   public final WindowData copy(int windowId, @NotNull String title, int slots) {
      return new WindowData(windowId, title, slots);
   }

   @NotNull
   @Override
   public String toString() {
      return "WindowData(windowId=" + this.windowId + ", title=" + this.title + ", slots=" + this.slots + ')';
   }

   @Override
   public int hashCode() {
      int hash = Integer.hashCode(this.windowId);
      hash = hash * 31 + this.title.hashCode();
      return hash * 31 + Integer.hashCode(this.slots);
   }

   @Override
   public boolean equals(@Nullable Object other) {
      if (this == other) {
         return true;
      } else if (!(other instanceof WindowData)) {
         return false;
      } else {
         WindowData windowData = (WindowData)other;
         if (this.windowId != windowData.windowId) {
            return false;
         } else {
            return Intrinsics.areEqual(this.title, windowData.title) && this.slots == windowData.slots;
         }
      }
   }
}
