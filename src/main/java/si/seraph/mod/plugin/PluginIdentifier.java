package si.seraph.mod.plugin;

import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

public abstract class PluginIdentifier<T> {
   @NotNull
   private final String identifier;

   private PluginIdentifier(String identifier) {
      this.identifier = identifier;
   }

   @NotNull
   public final String getIdentifier() {
      return this.identifier;
   }

   public PluginIdentifier(String identifier, DefaultConstructorMarker defaultConstructorMarker) {
      this(identifier);
   }
}
