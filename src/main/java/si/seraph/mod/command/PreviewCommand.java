package si.seraph.mod.command;

import java.util.List;

import kotlin.collections.CollectionsKt;
import kotlin.random.Random;
import kotlin.text.StringsKt;
import net.minecraft.client.entity.EntityPlayerSP;
import net.minecraft.util.IChatComponent;
import net.minecraft.util.Session;
import org.jetbrains.annotations.NotNull;

import si.seraph.mod.util.BedwarsPrestige;
import si.seraph.mod.util.BedwarsPrestigeCompanion;
import si.seraph.mod.util.ChatUtil;

public final class PreviewCommand extends SeraphSubCommand {
   @NotNull
   public static final PreviewCommand INSTANCE = new PreviewCommand();
   @NotNull
   private static final List<String> chatMessages;

   private PreviewCommand() {
      super("preview", "pp", "<level>", false, "Preview a Bedwars prestige in chat", 8, null);
   }

   @NotNull
   @Override
   public CommandResult execute(@NotNull List<String> args) {
      String levelArgument = CollectionsKt.firstOrNull(args);
      if (levelArgument != null) {
         Integer parsedLevel = StringsKt.toIntOrNull(levelArgument);
         if (parsedLevel != null) {
            Integer levelValue = parsedLevel;
            int levelInt = levelValue.intValue();
            Integer validLevel = levelInt >= 0 ? levelValue : null;
            if (validLevel != null) {
               int level;
               label30: {
                  level = validLevel;
                  EntityPlayerSP entityPlayerSP = ChatUtil.getMinecraft().thePlayer;
                  if (entityPlayerSP != null) {
                     IChatComponent iChatComponent = entityPlayerSP.getDisplayName();
                     if (iChatComponent != null) {
                        levelArgument = iChatComponent.getFormattedText();
                        if (levelArgument != null) {
                           break label30;
                        }
                     }
                  }

                  Session session = ChatUtil.getMinecraft().getSession();
                  levelArgument = session != null ? session.getUsername() : null;
               }

               String displayName = levelArgument;
               String prestigeTag = BedwarsPrestigeCompanion.formatWithSchemeDefault(BedwarsPrestige.Companion, level, "", "", null, 8, null);
               String chatMessage = CollectionsKt.random(chatMessages, Random.Default);
               ChatUtil.sendMessage(prestigeTag + ' ' + displayName + "§r§f: " + chatMessage);
               return CommandResult.OK;
            }
         }
      }

      return CommandResult.WRONG_USAGE;
   }

   static {
      String[] messages = new String[]{
         "Hi!",
         "Seraph is goated",
         "gg",
         "ez",
         "good game everyone",
         "glhf",
         "meow",
         "Seraph on top",
         "what a game",
         "nice try",
         "yo",
         "seraph is love, seraph is life",
         "seraph is the best mod",
         "i love seraph",
         "hi guys",
         "guess what"
      };
      chatMessages = CollectionsKt.listOf(messages);
   }
}
