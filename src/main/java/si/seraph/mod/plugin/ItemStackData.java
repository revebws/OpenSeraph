package si.seraph.mod.plugin;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@PluginNamedType(
   name = "itemStack",
   type = ItemStackData.class
)
public final class ItemStackData {
   private final int slot;
   @NotNull
   private final String displayName;
   private final int size;
   private final int maxStackSize;
   @NotNull
   private final String unlocalizedName;

   public ItemStackData(int slot, @NotNull String displayName, int size, int maxStackSize, @NotNull String unlocalizedName) {
      this.slot = slot;
      this.displayName = displayName;
      this.size = size;
      this.maxStackSize = maxStackSize;
      this.unlocalizedName = unlocalizedName;
   }

   public final int getSlot() {
      return this.slot;
   }

   @NotNull
   public final String getDisplayName() {
      return this.displayName;
   }

   public final int getSize() {
      return this.size;
   }

   public final int getMaxStackSize() {
      return this.maxStackSize;
   }

   @NotNull
   public final String getUnlocalizedName() {
      return this.unlocalizedName;
   }

   public final int component1() {
      return this.slot;
   }

   @NotNull
   public final String component2() {
      return this.displayName;
   }

   public final int component3() {
      return this.size;
   }

   public final int component4() {
      return this.maxStackSize;
   }

   @NotNull
   public final String component5() {
      return this.unlocalizedName;
   }

   @NotNull
   public final ItemStackData copy(int slot, @NotNull String displayName, int size, int maxStackSize, @NotNull String unlocalizedName) {
      return new ItemStackData(slot, displayName, size, maxStackSize, unlocalizedName);
   }

   @NotNull
   @Override
   public String toString() {
      return "ItemStackData(slot="
         + this.slot
         + ", displayName="
         + this.displayName
         + ", size="
         + this.size
         + ", maxStackSize="
         + this.maxStackSize
         + ", unlocalizedName="
         + this.unlocalizedName
         + ')';
   }

   @Override
   public int hashCode() {
      int hash = Integer.hashCode(this.slot);
      hash = hash * 31 + this.displayName.hashCode();
      hash = hash * 31 + Integer.hashCode(this.size);
      hash = hash * 31 + Integer.hashCode(this.maxStackSize);
      return hash * 31 + this.unlocalizedName.hashCode();
   }

   @Override
   public boolean equals(@Nullable Object other) {
      if (this == other) {
         return true;
      } else if (!(other instanceof ItemStackData)) {
         return false;
      } else {
         ItemStackData itemStackData = (ItemStackData)other;
         if (this.slot != itemStackData.slot) {
            return false;
         } else if (!Intrinsics.areEqual(this.displayName, itemStackData.displayName)) {
            return false;
         } else if (this.size != itemStackData.size) {
            return false;
         } else {
            return this.maxStackSize == itemStackData.maxStackSize && Intrinsics.areEqual(this.unlocalizedName, itemStackData.unlocalizedName);
         }
      }
   }
}
