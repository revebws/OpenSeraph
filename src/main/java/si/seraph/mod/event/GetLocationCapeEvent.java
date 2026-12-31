package si.seraph.mod.event;

import kotlin.jvm.internal.Intrinsics;
import net.minecraft.client.network.NetworkPlayerInfo;
import net.minecraft.util.ResourceLocation;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class GetLocationCapeEvent extends Event {
   @NotNull
   private final NetworkPlayerInfo info;
   @Nullable
   private ResourceLocation loc;

   public GetLocationCapeEvent(@NotNull NetworkPlayerInfo info, @Nullable ResourceLocation loc) {
      super(false, 1, null);
      this.info = info;
      this.loc = loc;
   }

   @NotNull
   public final NetworkPlayerInfo getInfo() {
      return this.info;
   }

   @Nullable
   public final ResourceLocation getLoc() {
      return this.loc;
   }

   public final void setLoc(@Nullable ResourceLocation resourceLocation) {
      this.loc = resourceLocation;
   }

   @NotNull
   public final NetworkPlayerInfo component1() {
      return this.info;
   }

   @Nullable
   public final ResourceLocation component2() {
      return this.loc;
   }

   @NotNull
   public final GetLocationCapeEvent copy(@NotNull NetworkPlayerInfo info, @Nullable ResourceLocation resourceLocation) {
      return new GetLocationCapeEvent(info, resourceLocation);
   }

   @NotNull
   @Override
   public String toString() {
      return "GetLocationCapeEvent(info=" + this.info + ", loc=" + this.loc + ')';
   }

   @Override
   public int hashCode() {
      int hash = this.info.hashCode();
      return hash * 31 + (this.loc == null ? 0 : this.loc.hashCode());
   }

   @Override
   public boolean equals(@Nullable Object other) {
      if (this == other) {
         return true;
      } else if (!(other instanceof GetLocationCapeEvent)) {
         return false;
      } else {
         GetLocationCapeEvent getLocationCapeEvent = (GetLocationCapeEvent)other;
         return Intrinsics.areEqual(this.info, getLocationCapeEvent.info) && Intrinsics.areEqual(this.loc, getLocationCapeEvent.loc);
      }
   }
}
