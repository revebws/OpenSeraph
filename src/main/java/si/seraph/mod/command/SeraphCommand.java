package si.seraph.mod.command;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.text.StringsKt;
import lombok.SneakyThrows;
import net.minecraft.command.CommandBase;
import net.minecraft.command.ICommandSender;
import net.minecraft.command.WrongUsageException;
import net.minecraft.util.BlockPos;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

final class SeraphCommand extends CommandBase {
   @NotNull
   public static final SeraphCommand INSTANCE = new SeraphCommand();

   private SeraphCommand() {
   }

   @NotNull
   @Override
   public String getCommandName() {
      return "seraph";
   }

   @Override
   public int getRequiredPermissionLevel() {
      return 0;
   }

   @NotNull
   @Override
   public String getCommandUsage(@Nullable ICommandSender iCommandSender) {
      return "/seraph help";
   }

   @Override
   @SneakyThrows
   public void processCommand(@Nullable ICommandSender iCommandSender, @NotNull String[] args) {
      if (args.length == 0) {
         HelpCommand.INSTANCE.execute(CollectionsKt.emptyList());
      } else {
         Iterable iterable = TabCompletion.getAllSubCommands();
         Iterator iterator = iterable.iterator();

         Object match;
         while (true) {
            if (iterator.hasNext()) {
               Object element = iterator.next();
               SeraphSubCommand candidate = (SeraphSubCommand)element;
               if (!StringsKt.equals(candidate.getName(), args[0], true)) {
                  continue;
               }

               match = element;
               break;
            }

            match = null;
            break;
         }

         SeraphSubCommand seraphSubCommand = (SeraphSubCommand)match;
         if (seraphSubCommand == null) {
            HelpCommand.INSTANCE.execute(CollectionsKt.emptyList());
         } else {
            switch (SeraphCommandSwitchMap.ordinalMap[seraphSubCommand.execute(ArraysKt.drop(args, 1)).ordinal()]) {
               case 1:
                  return;
               case 2:
                  StringBuilder stringBuilder = new StringBuilder();
                  stringBuilder.append("/seraph " + seraphSubCommand.getName());
                  if (seraphSubCommand.getUsage() != null) {
                     stringBuilder.append(' ' + seraphSubCommand.getUsage());
                  }

                  String usageMessage = stringBuilder.toString();
                  Object[] formatArguments = new Object[0];
                  String errorText = usageMessage;
                  throw new WrongUsageException(errorText, formatArguments);
               default:
                  throw new NoWhenBranchMatchedException();
            }
         }
      }
   }

   @Nullable
   @Override
   public List<String> addTabCompletionOptions(@NotNull ICommandSender sender, @NotNull String[] args, @NotNull BlockPos pos) {
      List completions;
      if (args.length == 1) {
         List argList = ArraysKt.toList(args);
         Iterable iterable = TabCompletion.getAllSubCommands();
         List typedArgs = argList;
         ArrayList possibilities = new ArrayList();

         for (Object element : iterable) {
            SeraphSubCommand seraphSubCommand = (SeraphSubCommand)element;
            String commandName = (!seraphSubCommand.isHidden()) ? seraphSubCommand.getName() : null;

            if (commandName != null) {
               possibilities.add(commandName);
            }
         }

         completions = TabCompletion.filterByPrefix(typedArgs, possibilities);
      } else {
         Iterable iterable = TabCompletion.getAllSubCommands();
         Iterator iterator = iterable.iterator();

         Object match;
         while (true) {
            if (!iterator.hasNext()) {
               match = null;
               break;
            }

            Object element = iterator.next();
            SeraphSubCommand seraphSubCommand = (SeraphSubCommand)element;
            if (StringsKt.equals(seraphSubCommand.getName(), args[0], true)) {
               match = element;
               break;
            }
         }

         SeraphSubCommand matchedCommand = (SeraphSubCommand)match;
         if ((SeraphSubCommand)match == null) {
            return null;
         }

         SeraphSubCommand subCommand = matchedCommand;
         completions = subCommand.tabComplete(ArraysKt.drop(args, 1));
      }

      return completions;
   }
}
