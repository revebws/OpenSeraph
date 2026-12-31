package si.seraph.mod.feature.chat;

import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;

import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.IntIterator;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;
import net.hypixel.data.type.GameType;
import net.minecraft.client.entity.EntityPlayerSP;
import net.minecraft.client.gui.GuiIngame;
import net.minecraft.client.gui.GuiPlayerTabOverlay;
import net.minecraft.scoreboard.Score;
import net.minecraft.scoreboard.ScoreObjective;
import net.minecraft.scoreboard.ScorePlayerTeam;
import net.minecraft.scoreboard.Scoreboard;
import net.minecraft.util.EnumChatFormatting;
import net.minecraft.util.IChatComponent;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import si.seraph.mod.Seraph;
import si.seraph.mod.event.ClientTickEvent;
import si.seraph.mod.event.Subscribe;
import si.seraph.mod.overlay.hud.SidebarUtil;
import si.seraph.mod.util.ChatUtil;
import si.seraph.mod.util.KotlinDefaults;
import si.seraph.mod.util.KotlinInterop;

public final class BridgeOverlayFeature {
   @NotNull
   public static final BridgeOverlayFeature INSTANCE = new BridgeOverlayFeature();
   @NotNull
   private static String value = "";
   private static long lastSidebarUpdate = System.currentTimeMillis();
   private static long lastModeLookup;
   @NotNull
   private static final Lazy headerField = LazyKt.lazy(() -> {
      Object objectx;
      try {
         Class<GuiPlayerTabOverlay> clazz = GuiPlayerTabOverlay.class;

         Object result;
         try {
            result = KotlinInterop.constructResult(clazz.getDeclaredField("field_175256_i"));
         } catch (Throwable throwable) {
            result = KotlinInterop.constructResult(ResultKt.createFailure(throwable));
         }

         Field field = (Field)(KotlinInterop.getOrNull(result));
         if (field == null) {
            field = clazz.getDeclaredField("header");
         }

         Field value = field;
         value.setAccessible(true);
         objectx = KotlinInterop.constructResult(value);
      } catch (Throwable throwable) {
         objectx = KotlinInterop.constructResult(ResultKt.createFailure(throwable));
      }

      return (Field)(KotlinInterop.getOrNull(objectx));
   });
   @Nullable
   private static final Field field;

   private BridgeOverlayFeature() {
   }

   @NotNull
   public final String getValue() {
      return value;
   }

   public final void setValue(@NotNull String value) {
      BridgeOverlayFeature.value = value;
   }

   @Subscribe
   public final void onClientTick(@NotNull ClientTickEvent event) {
      if (Seraph.INSTANCE.getGameModeInfo().isPlaying(GameType.REPLAY)) {
         long now = System.currentTimeMillis();
         if (value.length() > 0 && lastSidebarUpdate + 1000 < now && StringsKt.contains(value, "the bridge", true)) {
            this.updateSidebar();
            lastSidebarUpdate = now;
         }

         if (value.length() <= 0) {
            if (now - lastModeLookup >= 1000L) {
               lastModeLookup = now;
               List footerLines = SidebarUtil.getSidebarLines();
               if (!footerLines.isEmpty()) {
                  for (String line : (Iterable<String>)footerLines) {
                     if (KotlinDefaults.contains(line, "Mode: ", false, 2, null)) {
                        value = StringsKt.trim(
                              KotlinDefaults.replace(KotlinDefaults.substringAfter(line, "Mode: ", null, 2, null), "[P]", "", false, 4, null)
                           )
                           .toString();
                     }
                  }
               }
            }
         }
      }
   }

   private final void updateSidebar() {
      EntityPlayerSP thePlayer = ChatUtil.getMinecraft().thePlayer;
      if (thePlayer != null) {
         EntityPlayerSP entityPlayerSP = thePlayer;
         Scoreboard scoreboard = entityPlayerSP.getWorldScoreboard();
         ScoreObjective objectiveInDisplaySlot = scoreboard.getObjectiveInDisplaySlot(1);
         if (objectiveInDisplaySlot != null) {
            ScoreObjective scoreObjective = objectiveInDisplaySlot;
            List teamLines = this.getTeamLines();
            if (!teamLines.isEmpty()) {
               Iterable iterable = RangesKt.until(0, teamLines.size());
               ArrayList fakeEntries = new ArrayList(CollectionsKt.collectionSizeOrDefault(iterable, 10));
               Iterator iterator = iterable.iterator();

               while (iterator.hasNext()) {
                  int index = ((IntIterator)iterator).nextInt();
                  fakeEntries.add("" + '§' + index + "§r");
               }

               List fakeEntryNames = fakeEntries;
               Collection sortedScores = scoreboard.getSortedScores(scoreObjective);
               Iterable allScores = sortedScores;
               ArrayList otherScores = new ArrayList();

               for (Object item : allScores) {
                  Score score = (Score)item;
                  if (!fakeEntryNames.contains(score.getPlayerName())) {
                     otherScores.add(item);
                  }
               }

               allScores = otherScores;
               List sortedOtherScores = CollectionsKt.sortedWith(allScores, new BridgeOverlayFeatureComparator());
               if (!sortedOtherScores.isEmpty()) {
                  int scorePoints = CollectionsKt.<Score>first(sortedOtherScores).getScorePoints();
                  Integer secondScore = sortedOtherScores.size() > 1 ? ((Score)sortedOtherScores.get(1)).getScorePoints() : null;
                  int insertionCeiling = scorePoints + teamLines.size() + 1;
                  if (secondScore != null && secondScore < insertionCeiling) {
                     for (Score score : (Iterable<Score>)sortedOtherScores) {
                        if (score.getScorePoints() > scorePoints) {
                           score.setScorePoints(score.getScorePoints() + teamLines.size());
                        }
                     }
                  }

                  Iterable lines = teamLines;
                  int nextIndex = 0;

                  for (Object item : lines) {
                     int lineIndex = nextIndex++;
                     if (lineIndex < 0) {
                        CollectionsKt.throwIndexOverflow();
                     }

                     String lineText = (String)item;
                     String entryName = "" + '§' + lineIndex + "§r";
                     String teamName = "bridge_team_" + lineIndex;
                     ScorePlayerTeam team = scoreboard.getTeam(teamName);
                     if (team == null) {
                        ScorePlayerTeam scorePlayerTeam = scoreboard.createTeam(teamName);
                        scoreboard.addPlayerToTeam(entryName, teamName);
                        team = scorePlayerTeam;
                     }

                     ScorePlayerTeam lineTeam = team;
                     if (!Intrinsics.areEqual(INSTANCE.getTeamPrefix(lineTeam), lineText)) {
                        lineTeam.setNamePrefix(lineText);
                     }

                     Score valueFromObjective = scoreboard.getValueFromObjective(entryName, scoreObjective);
                     int lineScore = scorePoints + (teamLines.size() - lineIndex);
                     if (valueFromObjective.getScorePoints() != lineScore) {
                        valueFromObjective.setScorePoints(lineScore);
                     }
                  }
               }
            }
         }
      }
   }

   private final Field getHeaderField() {
      Lazy headerLazy = headerField;
      return (Field)headerLazy.getValue();
   }

   @NotNull
   public final String getTeamPrefix(@NotNull ScorePlayerTeam team) {
      String prefix;
      try {
         Object fieldValue = field != null ? field.get(team) : null;
         String rawPrefix = fieldValue instanceof String ? (String)fieldValue : null;
         if (rawPrefix == null) {
            rawPrefix = "";
         }

         prefix = rawPrefix;
      } catch (Exception exception) {
         prefix = "";
      }

      return prefix;
   }

   private final List<String> getTeamLines() {
      GuiIngame guiIngame = ChatUtil.getMinecraft().ingameGUI;
      if (guiIngame != null) {
         GuiPlayerTabOverlay guiPlayerTabOverlay1 = guiIngame.getTabList();
         if (guiPlayerTabOverlay1 != null) {
            GuiPlayerTabOverlay guiPlayerTabOverlay = guiPlayerTabOverlay1;

            List teamLines;
            try {
               Field field = this.getHeaderField();
               Object headerValue = field != null ? field.get(guiPlayerTabOverlay) : null;
               IChatComponent headerComponent = headerValue instanceof IChatComponent ? (IChatComponent)headerValue : null;
               if (headerComponent == null) {
                  return CollectionsKt.emptyList();
               }

               IChatComponent iChatComponent = headerComponent;
               CharSequence formattedText = iChatComponent.getFormattedText();
               headerValue = new String[]{"\n"};
               List headerLines = KotlinDefaults.split(formattedText, (String[])headerValue, false, 0, 6, null);
               headerValue = headerLines;
               ArrayList matchingLines = new ArrayList();

               for (Object item : (Iterable)headerValue) {
                  String line = (String)item;
                  String textWithoutFormattingCodes = EnumChatFormatting.getTextWithoutFormattingCodes(line);
                  if (KotlinDefaults.startsWith(textWithoutFormattingCodes, "[", false, 2, null) && KotlinDefaults.contains(textWithoutFormattingCodes, "]", false, 2, null)) {
                     matchingLines.add(item);
                  }
               }

               teamLines = matchingLines;
            } catch (Exception exception) {
               teamLines = CollectionsKt.emptyList();
            }

            return teamLines;
         }
      }

      return CollectionsKt.emptyList();
   }

   static {
      Object result;
      try {
         Class<ScorePlayerTeam> clazz = ScorePlayerTeam.class;

         Object prefixLookup;
         try {
            prefixLookup = KotlinInterop.constructResult(clazz.getDeclaredField("namePrefixSPT"));
         } catch (Throwable throwable) {
            prefixLookup = KotlinInterop.constructResult(ResultKt.createFailure(throwable));
         }

         Field field = (Field)(KotlinInterop.getOrNull(prefixLookup));
         if (field == null) {
            field = clazz.getDeclaredField("field_178774_f");
         }

         Field value = field;
         value.setAccessible(true);
         result = KotlinInterop.constructResult(value);
      } catch (Throwable throwable) {
         result = KotlinInterop.constructResult(ResultKt.createFailure(throwable));
      }

      field = (Field)(KotlinInterop.getOrNull(result));
   }
}
