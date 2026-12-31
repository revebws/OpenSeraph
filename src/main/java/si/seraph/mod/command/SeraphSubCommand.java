package si.seraph.mod.command;

import java.util.List;

import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public abstract class SeraphSubCommand {
   @Nullable
   private final String name;
   @Nullable
   private final String alias;
   @Nullable
   private final String usage;
   private final boolean hidden;
   @Nullable
   private final String description;

   private SeraphSubCommand(String name, String alias, String usage, boolean hidden, String description) {
      this.name = name;
      this.alias = alias;
      this.usage = usage;
      this.hidden = hidden;
      this.description = description;
   }

   public SeraphSubCommand(String name, String alias, String usage, boolean hidden, String description, int mask, DefaultConstructorMarker defaultConstructorMarker) {
      this(
         ((mask & 1) != 0) ? null : name,
         ((mask & 2) != 0) ? null : alias,
         ((mask & 4) != 0) ? null : usage,
         (mask & 8) == 0 && hidden,
         ((mask & 16) != 0) ? null : description,
         null
      );
   }

   @Nullable
   public final String getName() {
      return this.name;
   }

   @Nullable
   public final String getAlias() {
      return this.alias;
   }

   @Nullable
   public final String getUsage() {
      return this.usage;
   }

   public final boolean isHidden() {
      return this.hidden;
   }

   @Nullable
   public final String getDescription() {
      return this.description;
   }

   @NotNull
   public abstract CommandResult execute(@NotNull List<String> args);

   @Nullable
   public List<String> tabComplete(@NotNull List<String> args) {
      return null;
   }

   public SeraphSubCommand(String name, String alias, String usage, boolean hidden, String description, DefaultConstructorMarker defaultConstructorMarker) {
      this(name, alias, usage, hidden, description);
   }
}
