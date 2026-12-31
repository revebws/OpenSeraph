package si.seraph.mod.plugin;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class AuditEntry {
   @NotNull
   private final String pluginName;
   @NotNull
   private final String permission;
   private final long timestamp;

   public AuditEntry(@NotNull String pluginName, @NotNull String permission, long timestamp) {
      this.pluginName = pluginName;
      this.permission = permission;
      this.timestamp = timestamp;
   }

   @NotNull
   public final String getPluginName() {
      return this.pluginName;
   }

   @NotNull
   public final String getPermission() {
      return this.permission;
   }

   public final long getTimestamp() {
      return this.timestamp;
   }

   @NotNull
   public final String component1() {
      return this.pluginName;
   }

   @NotNull
   public final String component2() {
      return this.permission;
   }

   public final long component3() {
      return this.timestamp;
   }

   @NotNull
   public final AuditEntry copy(@NotNull String pluginName, @NotNull String permission, long timestamp) {
      return new AuditEntry(pluginName, permission, timestamp);
   }

   @NotNull
   @Override
   public String toString() {
      return "AuditEntry(pluginName=" + this.pluginName + ", permission=" + this.permission + ", timestamp=" + this.timestamp + ')';
   }

   @Override
   public int hashCode() {
      int hash = this.pluginName.hashCode();
      hash = hash * 31 + this.permission.hashCode();
      return hash * 31 + Long.hashCode(this.timestamp);
   }

   @Override
   public boolean equals(@Nullable Object other) {
      if (this == other) {
         return true;
      } else if (!(other instanceof AuditEntry)) {
         return false;
      } else {
         AuditEntry auditEntry = (AuditEntry)other;
         if (!Intrinsics.areEqual(this.pluginName, auditEntry.pluginName)) {
            return false;
         } else {
            return Intrinsics.areEqual(this.permission, auditEntry.permission) && this.timestamp == auditEntry.timestamp;
         }
      }
   }
}
