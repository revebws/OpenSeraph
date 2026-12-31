package si.seraph.mod.plugin;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@PluginNamedType(
   name = "user",
   type = PlayerConnectionData.class
)
public final class PlayerConnectionData {
   @NotNull
   private final String uuid;
   @Nullable
   private final String name;

   public PlayerConnectionData(@NotNull String uuid, @Nullable String name) {
      this.uuid = uuid;
      this.name = name;
   }

   @NotNull
   public final String getUuid() {
      return this.uuid;
   }

   @Nullable
   public final String getName() {
      return this.name;
   }

   @NotNull
   public final String component1() {
      return this.uuid;
   }

   @Nullable
   public final String component2() {
      return this.name;
   }

   @NotNull
   public final PlayerConnectionData copy(@NotNull String uuid, @Nullable String name) {
      return new PlayerConnectionData(uuid, name);
   }

   @NotNull
   @Override
   public String toString() {
      return "PlayerConnectionData(uuid=" + this.uuid + ", name=" + this.name + ')';
   }

   @Override
   public int hashCode() {
      int hash = this.uuid.hashCode();
      return hash * 31 + (this.name == null ? 0 : this.name.hashCode());
   }

   @Override
   public boolean equals(@Nullable Object other) {
      if (this == other) {
         return true;
      } else if (!(other instanceof PlayerConnectionData)) {
         return false;
      } else {
         PlayerConnectionData playerConnectionData = (PlayerConnectionData)other;
         return Intrinsics.areEqual(this.uuid, playerConnectionData.uuid) && Intrinsics.areEqual(this.name, playerConnectionData.name);
      }
   }
}
