package si.seraph.mod.asm;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

public enum FrameExpansion {
   Expanded,
   Compressed,
   DontCare;

   private static final FrameExpansion[] frameExpansions = createEntries();
   private static final EnumEntries enumEntries = EnumEntriesKt.enumEntries(frameExpansions);

   @NotNull
   public static EnumEntries<FrameExpansion> getEnumEntries() {
      return enumEntries;
   }

   private static final FrameExpansion[] createEntries() {
      return new FrameExpansion[]{Expanded, Compressed, DontCare};
   }
}
