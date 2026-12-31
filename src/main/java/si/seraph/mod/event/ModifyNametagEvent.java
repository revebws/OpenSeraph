package si.seraph.mod.event;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.minecraft.entity.player.EntityPlayer;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class ModifyNametagEvent extends Event {
   @NotNull
   private final EntityPlayer player;
   @NotNull
   private String prefix;
   @NotNull
   private String suffix;

   public ModifyNametagEvent(@NotNull EntityPlayer player, @NotNull String prefix, @NotNull String suffix) {
      super(false, 1, null);
      this.player = player;
      this.prefix = prefix;
      this.suffix = suffix;
   }

   public ModifyNametagEvent(EntityPlayer entityPlayer, String prefix, String suffix, int mask, DefaultConstructorMarker defaultConstructorMarker) {
      this(entityPlayer, ((mask & 2) != 0) ? "" : prefix, ((mask & 4) != 0) ? "" : suffix);
   }

   @NotNull
   public final EntityPlayer getPlayer() {
      return this.player;
   }

   @NotNull
   public final String getPrefix() {
      return this.prefix;
   }

   public final void setPrefix(@NotNull String value) {
      this.prefix = value;
   }

   @NotNull
   public final String getSuffix() {
      return this.suffix;
   }

   public final void setSuffix(@NotNull String value) {
      this.suffix = value;
   }

   @NotNull
   public final EntityPlayer component1() {
      return this.player;
   }

   @NotNull
   public final String component2() {
      return this.prefix;
   }

   @NotNull
   public final String component3() {
      return this.suffix;
   }

   @NotNull
   public final ModifyNametagEvent copy(@NotNull EntityPlayer player, @NotNull String prefix, @NotNull String suffix) {
      return new ModifyNametagEvent(player, prefix, suffix);
   }

   @NotNull
   @Override
   public String toString() {
      return "ModifyNametagEvent(player=" + this.player + ", prefix=" + this.prefix + ", suffix=" + this.suffix + ')';
   }

   @Override
   public int hashCode() {
      int hash = this.player.hashCode();
      hash = hash * 31 + this.prefix.hashCode();
      return hash * 31 + this.suffix.hashCode();
   }

   @Override
   public boolean equals(@Nullable Object other) {
      if (this == other) {
         return true;
      } else if (!(other instanceof ModifyNametagEvent)) {
         return false;
      } else {
         ModifyNametagEvent modifyNametagEvent = (ModifyNametagEvent)other;
         if (!Intrinsics.areEqual(this.player, modifyNametagEvent.player)) {
            return false;
         } else {
            return Intrinsics.areEqual(this.prefix, modifyNametagEvent.prefix) && Intrinsics.areEqual(this.suffix, modifyNametagEvent.suffix);
         }
      }
   }
}
