package si.seraph.mod.command;

import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;

import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.collections.SetsKt;
import net.hypixel.data.type.GameType;
import net.hypixel.data.type.ServerType;
import org.jetbrains.annotations.NotNull;

import si.seraph.mod.Seraph;
import si.seraph.mod.util.ChatUtil;

public final class RequeueCommand extends SeraphSubCommand {
   @NotNull
   public static final RequeueCommand INSTANCE = new RequeueCommand();
   @NotNull
   private static final Map<GameType, String> playCommandPrefixes;

   private RequeueCommand() {
      super("requeue", "rq", null, true, "Requeue the last game you played", 4, null);
   }

   @NotNull
   @Override
   public CommandResult execute(@NotNull List<String> args) {
      if (!args.isEmpty()) {
         return CommandResult.WRONG_USAGE;
      } else {
         boolean useLastGame = !Seraph.INSTANCE.getGameModeInfo().isInReplay() && Seraph.INSTANCE.getGameModeInfo().getMode() != null;

         String gameMode = useLastGame
            ? Seraph.INSTANCE.getGameModeInfo().getMode()
            : Seraph.INSTANCE.getGameModeInfo().getLastMode();

         GameType gameType;
         if (useLastGame) {
            ServerType serverType = Seraph.INSTANCE.getGameModeInfo().getServerType();
            if (serverType instanceof GameType) {
               gameType = (GameType)serverType;
            } else {
               gameType = null;
            }
         } else {
            gameType = Seraph.INSTANCE.getGameModeInfo().getGameType();
         }

         if (gameMode == null) {
            ChatUtil.sendMessage("No game mode to requeue");
            return CommandResult.OK;
         } else {
            String prefix;
            Set arcadeModes;
            label48: {
               String[] arcadeModeNames = new String[]{"DISASTERS", "DROPPER"};
               arcadeModes = SetsKt.setOf(arcadeModeNames);
               if (gameType != null) {
                  String mappedPrefix = playCommandPrefixes.get(gameType);
                  if (mappedPrefix != null) {
                     prefix = mappedPrefix;
                     break label48;
                  }
               }

               prefix = "";
            }

            String playCommand = arcadeModes.contains(gameMode)
               ? "/play arcade_" + gameMode.toLowerCase(Locale.ROOT)
               : "/play " + prefix + gameMode;

            ChatUtil.getMinecraft().thePlayer.sendChatMessage(playCommand);
            return CommandResult.OK;
         }
      }
   }

   static {
      Pair[] pairs = new Pair[]{
         TuplesKt.to(GameType.SURVIVAL_GAMES, "blitz_"),
         TuplesKt.to(GameType.ARCADE, "arcade_"),
         TuplesKt.to(GameType.WOOL_GAMES, "wool_"),
         TuplesKt.to(GameType.ARENA, "arena_"),
         TuplesKt.to(GameType.QUAKECRAFT, "quake_"),
         TuplesKt.to(GameType.SUPER_SMASH, "super_smash_"),
         TuplesKt.to(GameType.TNTGAMES, "tnt_"),
         TuplesKt.to(GameType.WOOL_GAMES, "wool_"),
         TuplesKt.to(GameType.BATTLEGROUND, "warlords_")
      };
      playCommandPrefixes = MapsKt.mapOf(pairs);
   }
}
