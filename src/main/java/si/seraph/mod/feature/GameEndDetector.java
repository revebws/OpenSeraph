package si.seraph.mod.feature;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;

import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.random.Random;
import kotlin.sequences.Sequence;
import kotlin.sequences.SequencesKt;
import net.minecraft.client.Minecraft;
import net.minecraft.network.play.server.S02PacketChat;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import si.seraph.mod.Seraph;
import si.seraph.mod.event.PacketReceiveEvent;
import si.seraph.mod.event.Subscribe;
import si.seraph.mod.util.ChatUtil;
import si.seraph.mod.util.KotlinDefaults;

public final class GameEndDetector {
   @Nullable
   private String lastMessage;
   private long lastSentTime;
   @NotNull
   private final List<String> gameEndPhrases;

   public GameEndDetector() {
      String[] phrases = new String[]{
         "Winner #1 (",
         "Top Survivors",
         "Winners - ",
         "Winners: ",
         "Winner: ",
         "Winning Team: ",
         " won the game!",
         "Top Seeker: ",
         "Last team standing!",
         "1st Place: ",
         "1st Killer - ",
         "1st Place - ",
         "Winner: ",
         " - Damage Dealt - ",
         "Damage Dealt: ",
         "Winning Team -",
         "1st - ",
         " Duel - ",
         "Most Wool Placed  -"
      };
      this.gameEndPhrases = CollectionsKt.listOf(phrases);
   }

   @NotNull
   public final String randomizeGoodGame() {
      CharSequence phrase = "good game";
      CharSequence source = phrase;
      ArrayList characters = new ArrayList(phrase.length());

      for (int i = 0; i < source.length(); i++) {
         char c = source.charAt(i);
         characters.add(Random.Default.nextBoolean() ? Character.toUpperCase(c) : c);
      }

      return KotlinDefaults.joinToString(characters, "", null, null, 0, null, null, 62, null);
   }

   @Subscribe
   public final void onPacketReceive(@NotNull PacketReceiveEvent event) {
      if (event.getPacket() instanceof S02PacketChat) {
         if (ChatUtil.isChatMessage((S02PacketChat)event.getPacket())
            && Seraph.INSTANCE.getGameModeInfo().isInGame()
            && Seraph.INSTANCE.getSettingsView().isRandomizedAutoGG()) {
            String message = ChatUtil.getStrippedText(((S02PacketChat)event.getPacket()).getChatComponent());
            if (KotlinDefaults.startsWith(message, " ", false, 2, null) && !KotlinDefaults.startsWith(message, " + ", false, 2, null)) {
               List<String> iterable = this.gameEndPhrases;
               boolean isGameEnd;
               if ((Object)iterable instanceof Collection && ((Collection)iterable).isEmpty()) {
                  isGameEnd = false;
               } else {
                  Iterator iterator = iterable.iterator();

                  while (true) {
                     if (!iterator.hasNext()) {
                        isGameEnd = false;
                        break;
                     }

                     String phrase = (String)iterator.next();
                     if (KotlinDefaults.contains(message, phrase, false, 2, null)) {
                        isGameEnd = true;
                        break;
                     }
                  }
               }

               if (isGameEnd && System.currentTimeMillis() - this.lastSentTime > 10000L) {
                  Sequence candidates = SequencesKt.generateSequence(() -> this.randomizeGoodGame());
                  Iterator iterator = candidates.iterator();

                  String candidate;
                  Object next;
                  do {
                     if (!iterator.hasNext()) {
                        throw new NoSuchElementException("Sequence contains no element matching the predicate.");
                     }

                     next = iterator.next();
                     candidate = (String)next;
                  } while (Intrinsics.areEqual(candidate, this.lastMessage));

                  String chosenMessage = (String)next;
                  this.lastSentTime = System.currentTimeMillis();
                  this.lastMessage = chosenMessage;
                  Minecraft.getMinecraft().thePlayer.sendChatMessage("/achat " + chosenMessage);
               }
            }
         }
      }
   }
}
