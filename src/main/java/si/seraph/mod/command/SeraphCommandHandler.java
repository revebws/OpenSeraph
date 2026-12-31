package si.seraph.mod.command;

import java.util.List;

import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.ArraysKt;
import lombok.SneakyThrows;
import net.minecraft.command.CommandBase;
import net.minecraft.command.ICommandSender;
import net.minecraft.command.WrongUsageException;
import net.minecraft.util.BlockPos;

public final class SeraphCommandHandler extends CommandBase {
   final SeraphSubCommand seraphSubCommand;
   final String usage;

   SeraphCommandHandler(SeraphSubCommand seraphSubCommand, String usage) {
      this.seraphSubCommand = seraphSubCommand;
      this.usage = usage;
   }

   @Override
   public String getCommandName() {
      return this.seraphSubCommand.getAlias();
   }

   @Override
   public int getRequiredPermissionLevel() {
      return 0;
   }

   @Override
   public String getCommandUsage(ICommandSender iCommandSender) {
      return this.usage;
   }

   @Override
   @SneakyThrows
   public void processCommand(ICommandSender iCommandSender, String[] args) {
      switch (SeraphCommandHandlerSwitchMap.ordinalMap[this.seraphSubCommand.execute(ArraysKt.toList(args)).ordinal()]) {
         case 1:
            return;
         case 2:
            throw new WrongUsageException(this.getCommandUsage(iCommandSender));
         default:
            throw new NoWhenBranchMatchedException();
      }
   }

   @Override
   public List<String> addTabCompletionOptions(ICommandSender sender, String[] args, BlockPos pos) {
      return this.seraphSubCommand.tabComplete(ArraysKt.toList(args));
   }
}
