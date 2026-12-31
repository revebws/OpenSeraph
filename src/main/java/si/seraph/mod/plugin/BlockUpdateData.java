package si.seraph.mod.plugin;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@PluginNamedType(
   name = "blockUpdate",
   type = BlockUpdateData.class
)
public final class BlockUpdateData {
   private final int x;
   private final int y;
   private final int z;
   @NotNull
   private final String blockRegistryName;

   public BlockUpdateData(int x, int y, int z, @NotNull String blockRegistryName) {
      this.x = x;
      this.y = y;
      this.z = z;
      this.blockRegistryName = blockRegistryName;
   }

   public final int getX() {
      return this.x;
   }

   public final int getY() {
      return this.y;
   }

   public final int getZ() {
      return this.z;
   }

   @NotNull
   public final String getBlockRegistryName() {
      return this.blockRegistryName;
   }

   public final int component1() {
      return this.x;
   }

   public final int component2() {
      return this.y;
   }

   public final int component3() {
      return this.z;
   }

   @NotNull
   public final String component4() {
      return this.blockRegistryName;
   }

   @NotNull
   public final BlockUpdateData copy(int x, int y, int z, @NotNull String blockRegistryName) {
      return new BlockUpdateData(x, y, z, blockRegistryName);
   }

   @NotNull
   @Override
   public String toString() {
      return "BlockUpdateData(x=" + this.x + ", y=" + this.y + ", z=" + this.z + ", blockRegistryName=" + this.blockRegistryName + ')';
   }

   @Override
   public int hashCode() {
      int hash = Integer.hashCode(this.x);
      hash = hash * 31 + Integer.hashCode(this.y);
      hash = hash * 31 + Integer.hashCode(this.z);
      return hash * 31 + this.blockRegistryName.hashCode();
   }

   @Override
   public boolean equals(@Nullable Object other) {
      if (this == other) {
         return true;
      } else if (!(other instanceof BlockUpdateData)) {
         return false;
      } else {
         BlockUpdateData blockUpdateData = (BlockUpdateData)other;
         if (this.x != blockUpdateData.x) {
            return false;
         } else if (this.y != blockUpdateData.y) {
            return false;
         } else {
            return this.z == blockUpdateData.z && Intrinsics.areEqual(this.blockRegistryName, blockUpdateData.blockRegistryName);
         }
      }
   }
}
