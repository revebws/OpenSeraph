package si.seraph.mod.command;

import java.util.ArrayList;
import java.util.List;
import java.util.Map.Entry;
import java.util.UUID;

import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import net.minecraft.client.Minecraft;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import si.seraph.mod.Seraph;
import si.seraph.mod.api.ApiClient;
import si.seraph.mod.util.ChatUtil;
import si.seraph.mod.util.KotlinDefaults;
import si.seraph.mod.util.KotlinInterop;

public final class RemapCommand extends SeraphSubCommand {
   @NotNull
   public static final RemapCommand INSTANCE = new RemapCommand();

   private RemapCommand() {
      super("remap", "snick", "<player> <nick> <permanent?>", false, "Map a nick to a real player", null);
   }

   @NotNull
   @Override
   public CommandResult execute(@NotNull List<String> args) {
      if (args.isEmpty() || args.size() > 3) {
         return CommandResult.WRONG_USAGE;
      } else if (Intrinsics.areEqual(CollectionsKt.getOrNull(args, 0), "list")) {
         Seraph.INSTANCE
            .getExecutorService()
            .submit(
               () -> {
                  boolean isAsync = false;
                  Iterable iterable = Seraph.INSTANCE.getOverlayManager().getNicknames().entrySet();
                  ArrayList lines = new ArrayList(CollectionsKt.collectionSizeOrDefault(iterable, 10));

                  for (Object element : iterable) {
                     Entry entry = (Entry)element;

                     Object result;
                     try {
                        result = KotlinInterop.constructResult(ApiClient.INSTANCE.resolveProfile(((NicknamedPlayer)entry.getValue()).getPlayerId().toString()));
                     } catch (Throwable throwable) {
                        result = KotlinInterop.constructResult(ResultKt.createFailure(throwable));
                     }

                     String line;
                     if (KotlinInterop.isSuccessResult(result)) {
                        StringBuilder stringBuilder;
                        String playerName;
                        StringBuilder lineBuilder;
                        label36: {
                           stringBuilder = new StringBuilder();
                           lineBuilder = new StringBuilder().append((String)entry.getKey()).append(" -> ");
                           Pair pair = (Pair)(KotlinInterop.getOrNull(result));
                           if (pair != null) {
                              playerName = (String)pair.getFirst();
                              if (playerName != null) {
                                 break label36;
                              }
                           }

                           playerName = "Unknown";
                        }

                        stringBuilder.append(lineBuilder.append(playerName).toString());
                        if (((NicknamedPlayer)entry.getValue()).isPermanent()) {
                           stringBuilder.append(" (Permanent)");
                        }

                        line = stringBuilder.toString();
                     } else {
                        line = null;
                     }

                     lines.add(line);
                  }

                  List nicknameLines = lines;
                  Minecraft.getMinecraft()
                     .addScheduledTask(
                        () -> ChatUtil.sendMessage(
                           "Saved Nicknames:\n\n"
                              + (
                                 !nicknameLines.isEmpty()
                                    ? KotlinDefaults.joinToString(CollectionsKt.filterNotNull(nicknameLines), "\n", null, null, 0, null, null, 62, null)
                                    : "No Nicknames saved!"
                              )
                        )
                     );
               }
            );
         return CommandResult.OK;
      } else if (args.size() < 2) {
         return CommandResult.WRONG_USAGE;
      } else {
         Seraph.INSTANCE.getExecutorService().submit(() -> {
            Object lookup;
            try {
               lookup = KotlinInterop.constructResult(ApiClient.INSTANCE.resolveProfile(args.get(0)));
            } catch (Throwable throwable) {
               lookup = KotlinInterop.constructResult(ResultKt.createFailure(throwable));
            }

            Object result = lookup;
            Minecraft.getMinecraft().addScheduledTask(() -> {
               Throwable throwable = KotlinInterop.exceptionOrNullResult(result);
               if (throwable == null) {
                  Pair foundPlayer = (Pair)result;
                  if ((Pair)result == null) {
                     ChatUtil.sendMessage("Could not find a player with the name \"" + args.get(0) + '"');
                  } else {
                     Pair playerPair = foundPlayer;
                     String playerName = (String)playerPair.component1();
                     UUID uUID = (UUID)playerPair.component2();
                     boolean permanent = args.size() == 3;
                     Seraph.INSTANCE.getOverlayManager().addNickname(args.get(1), uUID, playerName, permanent);
                     ChatUtil.sendMessage("Set \"" + playerName + "\" -> \"" + args.get(1) + "\" " + (permanent ? "(Permanent)" : ""));
                  }
               } else {
                  Throwable error = throwable;
                  ChatUtil.sendMessage("Error: " + error.getMessage());
               }
            });
         });
         return CommandResult.OK;
      }
   }

   @Nullable
   @Override
   public List<String> tabComplete(@NotNull List<String> args) {
      return !args.isEmpty() ? null : TabCompletion.filterByPrefix(args, ChatUtil.getOtherPlayerNames());
   }
}
