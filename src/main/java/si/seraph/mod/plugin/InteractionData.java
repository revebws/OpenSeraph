package si.seraph.mod.plugin;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@PluginNamedType(
   name = "interact",
   type = InteractionData.class
)
public final class InteractionData {
   private final int entityId;
   @NotNull
   private final String action;

   public InteractionData(int entityId, @NotNull String action) {
      this.entityId = entityId;
      this.action = action;
   }

   public final int getEntityId() {
      return this.entityId;
   }

   @NotNull
   public final String getAction() {
      return this.action;
   }

   public final int component1() {
      return this.entityId;
   }

   @NotNull
   public final String component2() {
      return this.action;
   }

   @NotNull
   public final InteractionData copy(int entityId, @NotNull String action) {
      return new InteractionData(entityId, action);
   }

   @NotNull
   @Override
   public String toString() {
      return "InteractionData(entityId=" + this.entityId + ", action=" + this.action + ')';
   }

   @Override
   public int hashCode() {
      int hash = Integer.hashCode(this.entityId);
      return hash * 31 + this.action.hashCode();
   }

   @Override
   public boolean equals(@Nullable Object other) {
      if (this == other) {
         return true;
      } else if (!(other instanceof InteractionData)) {
         return false;
      } else {
         InteractionData interactionData = (InteractionData)other;
         return this.entityId == interactionData.entityId && Intrinsics.areEqual(this.action, interactionData.action);
      }
   }
}
