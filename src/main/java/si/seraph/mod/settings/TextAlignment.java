package si.seraph.mod.settings;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

public enum TextAlignment {
   LEFT,
   CENTRE,
   RIGHT;

   private static final TextAlignment[] textAlignments = createValues();
   private static final EnumEntries enumEntries = EnumEntriesKt.enumEntries(textAlignments);

   @NotNull
   public static EnumEntries<TextAlignment> getEnumEntries() {
      return enumEntries;
   }

   private static final TextAlignment[] createValues() {
      return new TextAlignment[]{LEFT, CENTRE, RIGHT};
   }
}
