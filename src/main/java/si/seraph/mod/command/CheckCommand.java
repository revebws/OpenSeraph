package si.seraph.mod.command;

import java.util.List;
import java.util.UUID;
import java.util.concurrent.CompletableFuture;
import java.util.function.BiConsumer;

import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import net.minecraft.client.Minecraft;
import org.jetbrains.annotations.NotNull;

import si.seraph.mod.Seraph;
import si.seraph.mod.api.ApiClient;
import si.seraph.mod.api.BlacklistDataSource;
import si.seraph.mod.api.HypixelDataSource;
import si.seraph.mod.api.PlayerCache;
import si.seraph.mod.util.BiConsumerAdapter;
import si.seraph.mod.util.ChatUtil;
import si.seraph.mod.util.MainThreadExecutor;

public final class CheckCommand extends SeraphSubCommand {
   @NotNull
   public static final CheckCommand INSTANCE = new CheckCommand();

   private CheckCommand() {
      super("check", "sc", "<player>", false, "Check if a player is blacklisted", 8, null);
   }

   @NotNull
   @Override
   public CommandResult execute(@NotNull List<String> args) {
      String nameArgument = CollectionsKt.singleOrNull(args);
      if (nameArgument != null) {
         String nameOrId = nameArgument;
         CompletableFuture completableFuture = CompletableFuture.supplyAsync(() -> ApiClient.INSTANCE.resolveProfile(nameOrId), Seraph.INSTANCE.getExecutorService());
         Function1 onPlayerResolved = pair -> {
            if (pair == null) {
               ChatUtil.getMinecraft().addScheduledTask(() -> ChatUtil.sendMessage("No player named \"" + nameOrId + '"'));
               return Unit.INSTANCE;
            } else {
               String playerName = (String)((Pair)pair).component1();
               UUID uUID = (UUID)((Pair)pair).component2();
               CompletableFuture blacklistFuture = PlayerCache.INSTANCE.get(uUID, BlacklistDataSource.INSTANCE);
               CompletableFuture hypixelFuture = PlayerCache.INSTANCE.get(uUID, HypixelDataSource.INSTANCE);
               CompletableFuture[] completableFutures = new CompletableFuture[]{blacklistFuture, hypixelFuture};
               CompletableFuture bothFetches = CompletableFuture.allOf(completableFutures);
               Function2 callback = new CheckResultCallback(blacklistFuture, hypixelFuture, playerName);
               BiConsumer biConsumer = new BiConsumerAdapter(callback);
               Minecraft minecraft = ChatUtil.getMinecraft();
               bothFetches.whenCompleteAsync(biConsumer, new MainThreadExecutor(minecraft));
               return Unit.INSTANCE;
            }
         };
         ChatUtil.reportErrors(completableFuture.thenAccept(resolved -> onPlayerResolved.invoke(resolved))).exceptionally(throwable -> {
            ChatUtil.getMinecraft().addScheduledTask(() -> ChatUtil.sendMessage("Error: " + ((Throwable)throwable).getMessage()));
            return null;
         });
         return CommandResult.OK;
      } else {
         return CommandResult.WRONG_USAGE;
      }
   }
}
