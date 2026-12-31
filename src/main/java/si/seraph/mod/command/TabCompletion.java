package si.seraph.mod.command;

import java.util.ArrayList;
import java.util.List;

import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.collections.CollectionsKt;
import kotlin.text.StringsKt;
import net.minecraft.command.CommandHandler;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class TabCompletion {
   @NotNull
   private static final Lazy subCommands = LazyKt.lazy(
      () -> {
         SeraphSubCommand[] seraphSubCommands = new SeraphSubCommand[]{
            HelpCommand.INSTANCE,
            StatsCommand.INSTANCE,
            PreviewCommand.INSTANCE,
            BlacklistCommand.INSTANCE,
            FindCapeCommand.INSTANCE,
            AddPlayerCommand.INSTANCE,
            RemovePlayerCommand.INSTANCE,
            ClearPlayersCommand.INSTANCE,
            RecheckCommand.INSTANCE,
            RequeueCommand.INSTANCE,
            CheckCommand.INSTANCE,
            ConfigCommand.INSTANCE,
            FastReportCommand.INSTANCE,
            MigrateConfigCommand.INSTANCE,
            DebugCommand.INSTANCE,
            RemapCommand.INSTANCE,
            PluginReloadCommand.INSTANCE,
            AccountCommand.INSTANCE,
            ApiKeyCommand.INSTANCE,
            LoginCommand.INSTANCE,
            LogoutCommand.INSTANCE,
            SessionsCommand.INSTANCE
         };
         return CollectionsKt.listOf(seraphSubCommands);
      }
   );

   @Nullable
   public static final List<String> filterByPrefix(@NotNull List<String> args, @NotNull Iterable<String> possibilities) {
      String lastArgument = CollectionsKt.lastOrNull(args);
      if (lastArgument == null) {
         return null;
      } else {
         String prefix = lastArgument;
         ArrayList matches = new ArrayList();

         for (Object element : possibilities) {
            String candidate = (String)element;
            if (StringsKt.startsWith(candidate, prefix, true)) {
               matches.add(element);
            }
         }

         return matches;
      }
   }

   private static final List<SeraphSubCommand> getSubCommands() {
      Lazy lazyCommands = subCommands;
      return (List<SeraphSubCommand>)lazyCommands.getValue();
   }

   public static final void registerCommands(@NotNull CommandHandler handler) {
      handler.registerCommand(SeraphCommand.INSTANCE);

      for (SeraphSubCommand seraphSubCommand : getSubCommands()) {
         if (seraphSubCommand.getAlias() != null) {
            String usageSuffix;
            StringBuilder usageBuilder;
            label17: {
               usageBuilder = new StringBuilder().append('/').append(seraphSubCommand.getAlias());
               usageSuffix = seraphSubCommand.getUsage();
               if (usageSuffix != null) {
                  String usageArguments = usageSuffix;
                  StringBuilder stringBuilder = usageBuilder;
                  usageSuffix = ' ' + usageArguments;
                  usageBuilder = stringBuilder;
                  if (usageSuffix != null) {
                     break label17;
                  }
               }

               usageSuffix = "";
            }

            String fullUsage = usageBuilder.append(usageSuffix).toString();
            handler.registerCommand(new SeraphCommandHandler(seraphSubCommand, fullUsage));
         }
      }
   }

   public static final List getAllSubCommands() {
      return getSubCommands();
   }
}
