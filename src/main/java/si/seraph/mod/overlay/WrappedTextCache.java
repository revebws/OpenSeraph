package si.seraph.mod.overlay;

import java.util.ArrayList;
import java.util.List;

import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import si.seraph.mod.util.ChatUtil;

final class WrappedTextCache {
   @Nullable
   private String lastText;
   private int lastWidth = -1;
   @NotNull
   private List<? extends OverlayCell> lastLines = CollectionsKt.emptyList();

   public WrappedTextCache() {
   }

   @NotNull
   public final List<OverlayCell> getLines(@Nullable String lastText, int width) {
      if (Intrinsics.areEqual(lastText, this.lastText) && width == this.lastWidth) {
         return (List)this.lastLines;
      } else {
         List lines;
         WrappedTextCache cache;
         label26: {
            this.lastText = lastText;
            this.lastWidth = width;
            cache = this;
            if (lastText != null) {
               lines = ChatUtil.getMinecraft().fontRendererObj.listFormattedStringToWidth(lastText, width - 50);
               cache = this;
               List listx = lines;
               if (listx != null) {
                  Iterable iterable = listx;
                  ArrayList lineCells = new ArrayList(CollectionsKt.collectionSizeOrDefault(iterable, 10));

                  for (Object entry : iterable) {
                     String line = (String)entry;
                     lineCells.add(new TextCell(line, 0, 2, null));
                  }

                  lines = lineCells;
                  cache = this;
                  break label26;
               }
            }

            lines = CollectionsKt.emptyList();
         }

         cache.lastLines = lines;
         return (List)this.lastLines;
      }
   }
}
