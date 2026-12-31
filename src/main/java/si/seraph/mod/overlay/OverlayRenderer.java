package si.seraph.mod.overlay;

import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;

import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.IntIterator;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.ranges.RangesKt;
import net.minecraft.client.gui.Gui;
import net.minecraft.client.gui.ScaledResolution;
import net.minecraft.client.network.NetworkPlayerInfo;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.util.EnumChatFormatting;
import net.minecraft.util.IChatComponent;
import org.jetbrains.annotations.NotNull;

import si.seraph.mod.Seraph;
import si.seraph.mod.api.HypixelData;
import si.seraph.mod.overlay.hud.OverlayGameMode;
import si.seraph.mod.rule.EvaluationContext;
import si.seraph.mod.settings.HighlightRule;
import si.seraph.mod.settings.TabListConfig;
import si.seraph.mod.util.AsyncState;
import si.seraph.mod.util.AsyncStates;
import si.seraph.mod.util.ChatUtil;
import si.seraph.mod.util.Done;
import si.seraph.mod.util.Error;
import si.seraph.mod.util.KotlinInterop;
import si.seraph.mod.util.Loading;
import si.seraph.mod.util.TabCompletionHelper;

public final class OverlayRenderer {
   @NotNull
   private final WrappedTextCache headerTextCache = new WrappedTextCache();
   @NotNull
   private final WrappedTextCache footerTextCache = new WrappedTextCache();

   private final OverlayCell createCompactNameCell(PlayerData playerData, ModeOverlay modeOverlay) {
      String prefix;
      if (playerData.isNicked()) {
         StringBuilder stringBuilder = new StringBuilder();
         stringBuilder.append(EnumChatFormatting.RESET);
         stringBuilder.append(EnumChatFormatting.DARK_PURPLE);
         stringBuilder.append("[NICK] ");
         stringBuilder.append(EnumChatFormatting.RESET);
         prefix = stringBuilder.toString();
      } else {
         AsyncState asyncState = playerData.getHypixelData();
         AsyncState prefixState;
         if (!(asyncState instanceof Done)) {
            if (asyncState instanceof Loading) {
               prefixState = Loading.INSTANCE;
            } else {
               if (!(asyncState instanceof Error)) {
                  throw new NoWhenBranchMatchedException();
               }

               prefixState = new Error(((Error)asyncState).getError());
            }
         } else {
            HypixelData hypixelData = (HypixelData)((Done)asyncState).getValue();
            if (hypixelData == null) {
               prefix = "";
            } else {
               label29: {
                  String formattedPrefix = modeOverlay.formatNamePrefix(hypixelData);
                  if (formattedPrefix != null) {
                     String spacedPrefix = formattedPrefix + ' ';
                     if (spacedPrefix != null) {
                        prefix = spacedPrefix;
                        break label29;
                     }
                  }

                  prefix = "";
               }
            }

            String value = prefix;
            prefixState = new Done<>(value);
         }

         prefix = AsyncStates.getOrDefault(prefixState, "");
      }

      String namePrefix = prefix;
      return new TextCell(namePrefix + playerData.getFormattedName() + " • ", 0, 2, null);
   }

   private final List<OverlayCell> getTabTextCells(Field field, int width, WrappedTextCache cache) {
      Object result;
      try {
         result = KotlinInterop.constructResult((IChatComponent)field.get(ChatUtil.getMinecraft().ingameGUI.getTabList()));
      } catch (Throwable throwable) {
         result = KotlinInterop.constructResult(ResultKt.createFailure(throwable));
      }

      IChatComponent iChatComponent = (IChatComponent)(KotlinInterop.getOrNull(result));
      return cache.getLines(iChatComponent != null ? iChatComponent.getFormattedText() : null, width);
   }

   private final OverlayCell createPingBarsCell(PlayerData playerData) {
      InGamePlayerData inGamePlayerData = playerData.getInGamePlayerData();
      if (inGamePlayerData != null) {
         NetworkPlayerInfo info = inGamePlayerData.getInfo();
         if (info != null) {
            NetworkPlayerInfo networkPlayerInfo = info;
            return new PingBarsCell(networkPlayerInfo);
         }
      }

      return new EmptyCell(0, 1, null);
   }

   private final GridData buildCompactGrid(List<PlayerData> players, ModeOverlay modeOverlay, OverlayGameMode overlayGameMode, TabListConfig tabListConfig) {
      Iterable iterable = players;
      ArrayList rows = new ArrayList(CollectionsKt.collectionSizeOrDefault(iterable, 10));

      for (Object entry : iterable) {
         PlayerData playerData = (PlayerData)entry;
         OverlayCell[] rowCells2 = new OverlayCell[]{
            new PaddedCell(OverlayColumns.INSTANCE.getClientColumn().createCell(playerData, overlayGameMode), 0, 2, 2, null),
            PlayerHeadCells.createHeadCell(playerData, overlayGameMode),
            null,
            null,
            null
         };
         OverlayCell[] nameCells = new OverlayCell[]{this.createCompactNameCell(playerData, modeOverlay), null};
         OverlayCell[] statCells = new OverlayCell[2];
         OverlayCell compactStatCell = modeOverlay.createCompactStatCell(playerData);
         if (compactStatCell == null) {
            compactStatCell = new EmptyCell(0, 1, null);
         }

         statCells[0] = compactStatCell;
         statCells[1] = OverlayColumns.INSTANCE.getCompactTagsColumn().createCell(playerData, overlayGameMode);
         byte statSpacing = 3;
         nameCells[1] = new RowCell(statCells, statSpacing);
         Object defaultConstructorMarker = null;
         byte nameDefaultsMask = 2;
         byte nameSpacing = 0;
         rowCells2[2] = new RowCell(nameCells, nameSpacing, nameDefaultsMask, (DefaultConstructorMarker)defaultConstructorMarker);
         OverlayCell[] rowCells = rowCells2;
         byte healthIndex = 3;
         OverlayCell healthCell = modeOverlay.createHealthCell(playerData, overlayGameMode);
         if (healthCell != null) {
            OverlayCell overlayCell = healthCell;
            byte healthSlot = 3;
            OverlayCell[] healthParts = new OverlayCell[]{new EmptyCell(5), overlayCell};
            RightAlignedCell rightAlignedCell = new RightAlignedCell(new RowCell(healthParts, 0, 2, null));
            rowCells = rowCells2;
            healthIndex = healthSlot;
            healthCell = rightAlignedCell;
         } else {
            healthCell = new EmptyCell(0, 1, null);
         }

         rowCells[healthIndex] = healthCell;
         rowCells2[4] = tabListConfig.isShowPingBars() ? new PaddedCell(this.createPingBarsCell(playerData), 3, 0, 4, null) : null;
         rows.add(CollectionsKt.listOfNotNull(rowCells2));
      }

      List cells = rows;
      return new GridData(modeOverlay.getCompactHeaderCells(), modeOverlay.getCompactFooterCells(), cells, 0, 1, 1, 3, null, 128, null);
   }

   private final GridData buildTableGrid(List<PlayerData> players, ModeOverlay modeOverlay, OverlayGameMode overlayGameMode, TabListConfig tabListConfig) {
      Object cellRows = null;
      List columns = modeOverlay.getColumns();
      Iterable iterable = columns;
      ArrayList columnLabels = new ArrayList(CollectionsKt.collectionSizeOrDefault(iterable, 10));

      for (Object column : iterable) {
         OverlayColumn overlayColumn = (OverlayColumn)column;
         columnLabels.add(new TextCell(overlayColumn.getLabel(), -1));
      }

      List titleCells = columnLabels;
      List labels = tabListConfig.isShowPingBars() ? CollectionsKt.plus(titleCells, new EmptyCell(0, 1, null)) : titleCells;
      if (tabListConfig.isShowPingBars()) {
         Iterable pingPlayers = players;
         ArrayList pingRows = new ArrayList(CollectionsKt.collectionSizeOrDefault(pingPlayers, 10));

         for (Object pingEntry : pingPlayers) {
            PlayerData playerData = (PlayerData)pingEntry;
            Iterable pingColumns = columns;
            ArrayList pingRow = new ArrayList(CollectionsKt.collectionSizeOrDefault(pingColumns, 10));

            for (Object pingColumnEntry : pingColumns) {
               OverlayColumn pingColumn = (OverlayColumn)pingColumnEntry;
               pingRow.add(pingColumn.createCell(playerData, overlayGameMode));
            }

            pingRows.add(CollectionsKt.plus(pingRow, this.createPingBarsCell(playerData)));
         }

         cellRows = pingRows;
      } else {
         Iterable plainPlayers = players;
         ArrayList plainRows = new ArrayList(CollectionsKt.collectionSizeOrDefault(plainPlayers, 10));

         for (Object plainEntry : plainPlayers) {
            PlayerData playerData = (PlayerData)plainEntry;
            Iterable plainColumns = columns;
            ArrayList plainRow = new ArrayList(CollectionsKt.collectionSizeOrDefault(plainColumns, 10));

            for (Object plainColumnEntry : plainColumns) {
               OverlayColumn plainColumn = (OverlayColumn)plainColumnEntry;
               plainRow.add(plainColumn.createCell(playerData, overlayGameMode));
            }

            plainRows.add(plainRow);
         }

         cellRows = plainRows;
      }

      List cells = (List)cellRows;
      return new GridData(
         modeOverlay.getHeaderCells(),
         modeOverlay.getFooterCells(),
         cells,
         tabListConfig.getColumnGap(),
         tabListConfig.getRowGap(),
         tabListConfig.getPadding(),
         tabListConfig.getPadding(),
         labels
      );
   }

   private final List<Integer> getColumnWidths(List<? extends List<? extends OverlayCell>> rows) {
      List widths = CollectionsKt.firstOrNull(rows);
      if (widths != null) {
         Iterable iterable = widths;
         ArrayList maxWidths = new ArrayList(CollectionsKt.collectionSizeOrDefault(iterable, 10));
         int nextIndex = 0;

         for (Object ignoredCell : iterable) {
            int index = nextIndex++;
            if (index < 0) {
               CollectionsKt.throwIndexOverflow();
            }

            int columnIndex = index;
            Iterator iterator = rows.iterator();
            Comparable widest;
            if (!iterator.hasNext()) {
               widest = null;
            } else {
               List firstRow = (List)iterator.next();
               Comparable width = ((OverlayCell)firstRow.get(index)).getWidth();

               while (iterator.hasNext()) {
                  List row = (List)iterator.next();
                  Comparable cellWidth = ((OverlayCell)row.get(columnIndex)).getWidth();
                  if (width.compareTo(cellWidth) < 0) {
                     width = cellWidth;
                  }
               }

               widest = width;
            }

            maxWidths.add((Integer)widest != null ? (Integer)widest : 0);
         }

         widths = maxWidths;
      } else {
         widths = CollectionsKt.emptyList();
      }

      return widths;
   }

   private final int getTotalGap(int count, int gap) {
      return count <= 1 ? 0 : (count - 1) * gap;
   }

   private final int getSectionHeight(int lineCount, int gap, int padding) {
      return lineCount == 0 ? 0 : 8 * lineCount + this.getTotalGap(lineCount, gap) + padding;
   }

   private final Integer getHighlightColor(PlayerData playerData, OverlayGameMode overlayGameMode) {
      if (!Seraph.INSTANCE.getSettingsView().isHighlightPlayers()) {
         return null;
      } else if (!Seraph.INSTANCE.getSettingsView().isHighlightSelf() && PlayerDataExtensions.isSelf(playerData)) {
         return null;
      } else {
         for (HighlightRule highlightRule : overlayGameMode.getOverlayModeSettings().getHighlightRules()) {
            if (highlightRule.getCondition().matches(new EvaluationContext(playerData))) {
               return highlightRule.getColor();
            }
         }

         return Seraph.INSTANCE.getSettingsView().isHighlightSnipers() && playerData.isBlacklisted()
            ? Seraph.INSTANCE.getSettingsView().getSniperHighlightColor()
            : null;
      }
   }

   private final List<List<Integer>> splitRowsIntoColumns(
      GridData gridData,
      List<PlayerData> players,
      List<? extends OverlayCell> headerCells,
      List<? extends OverlayCell> footerCells,
      TabListConfig tabListConfig
   ) {
      if (gridData.getCells().isEmpty()) {
         return CollectionsKt.listOf(CollectionsKt.emptyList());
      } else {
         int rowsPerColumn;
         if (tabListConfig.getMaxRowsPerColumn() > 0) {
            rowsPerColumn = tabListConfig.getMaxRowsPerColumn();
         } else {
            int headerLineCount = headerCells.size() + (gridData.getLabels().isEmpty() ? 0 : 1);
            int availableHeight = RangesKt.coerceAtLeast(
               new ScaledResolution(ChatUtil.getMinecraft()).getScaledHeight()
                  - 20
                  - 2 * gridData.getYPadding()
                  - this.getSectionHeight(headerLineCount, gridData.getYGap(), gridData.getYPadding())
                  - this.getSectionHeight(footerCells.size(), gridData.getYGap(), gridData.getYPadding()),
               8
            );
            rowsPerColumn = RangesKt.coerceAtLeast((availableHeight + gridData.getYGap()) / (8 + gridData.getYGap()), 1);
         }

         int maxRows = rowsPerColumn;
         return ColumnSplitter.splitIntoColumns(players, maxRows, tabListConfig.getMaxColumns());
      }
   }

   public final void render(int screenWidth, @NotNull List<PlayerData> players, boolean compact, @NotNull ModeOverlay overlayConfig, @NotNull OverlayGameMode mode) {
      float overlayScale = Seraph.INSTANCE.getSettingsView().getOverlayScale();
      int scaledScreenWidth = (int)(screenWidth / overlayScale);
      GlStateManager.pushMatrix();
      GlStateManager.scale(overlayScale, overlayScale, 1.0F);

      try {
         this.drawTable(scaledScreenWidth, players, compact, overlayConfig, mode);
      } finally {
         GlStateManager.popMatrix();
      }
   }

   private final void drawTable(int screenWidth, List<PlayerData> players, boolean compact, ModeOverlay modeOverlay, OverlayGameMode overlayGameMode) {
      TabListConfig tabListConfig = overlayGameMode.getOverlayModeSettings().getTabList();
      GridData gridData = compact
         ? this.buildCompactGrid(players, modeOverlay, overlayGameMode, tabListConfig)
         : this.buildTableGrid(players, modeOverlay, overlayGameMode, tabListConfig);
      List serverHeader = tabListConfig.isShowServerHeader() ? this.getTabTextCells(TabCompletionHelper.INSTANCE.getHeaderField(), screenWidth, this.headerTextCache) : CollectionsKt.emptyList();
      List serverFooter = tabListConfig.isShowServerFooter()
         ? this.getTabTextCells(TabCompletionHelper.INSTANCE.getFooterField(), screenWidth, this.footerTextCache)
         : CollectionsKt.emptyList();
      Collection footerWithServer = CollectionsKt.plus(serverFooter, gridData.getFooter());
      Iterable customFooter = tabListConfig.getCustomFooter();
      Collection footerBase = footerWithServer;
      ArrayList customFooterCells = new ArrayList(CollectionsKt.collectionSizeOrDefault(customFooter, 10));

      for (Object footerEntry : customFooter) {
         String footerLine = (String)footerEntry;
         customFooterCells.add(new TextCell(footerLine, 0, 2, null));
      }

      List footerCells = CollectionsKt.plus(footerBase, customFooterCells);
      Iterable customHeader = tabListConfig.getCustomHeader();
      ArrayList customHeaderCells = new ArrayList(CollectionsKt.collectionSizeOrDefault(customHeader, 10));

      for (Object headerEntry : customHeader) {
         String headerLine = (String)headerEntry;
         customHeaderCells.add(new TextCell(headerLine, 0, 2, null));
      }

      List headerCells = CollectionsKt.plus(CollectionsKt.plus(customHeaderCells, gridData.getHeader()), serverHeader);
      List columnRowIndices = this.splitRowsIntoColumns(gridData, players, headerCells, footerCells, tabListConfig);
      boolean isSingleColumn = !gridData.getLabels().isEmpty() && columnRowIndices.size() == 1;
      List headerAndLabels;
      if (!gridData.getLabels().isEmpty() && !isSingleColumn) {
         footerWithServer = headerCells;
         Collection labels = gridData.getLabels();
         OverlayCell[] cells = (OverlayCell[])labels.toArray(new OverlayCell[0]);
         headerAndLabels = CollectionsKt.plus(footerWithServer, new RowCell(Arrays.copyOf(cells, cells.length), gridData.getXGap()));
      } else {
         headerAndLabels = headerCells;
      }

      List topCells = headerAndLabels;
      Iterable iterable = columnRowIndices;
      ArrayList cellColumns = new ArrayList(CollectionsKt.collectionSizeOrDefault(iterable, 10));

      for (Object indexGroup : iterable) {
         Iterable rowIndices = (List)indexGroup;
         List cells = gridData.getCells();
         ArrayList groupRows = new ArrayList(CollectionsKt.collectionSizeOrDefault(rowIndices, 10));

         for (Object rowIndex : rowIndices) {
            int playerRow = ((Number)rowIndex).intValue();
            groupRows.add((List)cells.get(playerRow));
         }

         cellColumns.add(groupRows);
      }

      List columnCells = cellColumns;
      Iterable playerIndexGroups = columnRowIndices;
      ArrayList playerColumns = new ArrayList(CollectionsKt.collectionSizeOrDefault(playerIndexGroups, 10));

      for (Object playerGroup : playerIndexGroups) {
         Iterable playerIndices = (List)playerGroup;
         ArrayList groupPlayers = new ArrayList(CollectionsKt.collectionSizeOrDefault(playerIndices, 10));

         for (Object playerIndex : playerIndices) {
            int bd = ((Number)playerIndex).intValue();
            groupPlayers.add(CollectionsKt.getOrNull(players, bd));
         }

         playerColumns.add(groupPlayers);
      }

      List columnPlayers = playerColumns;
      List displayColumns = isSingleColumn ? CollectionsKt.listOf(CollectionsKt.plus(CollectionsKt.listOf(gridData.getLabels()), (Iterable)CollectionsKt.first(columnCells))) : columnCells;
      List displayPlayers = isSingleColumn ? CollectionsKt.listOf(CollectionsKt.plus(CollectionsKt.listOf((Object)null), (Iterable)CollectionsKt.first(columnPlayers))) : columnPlayers;
      Iterable columnsToMeasure = displayColumns;
      ArrayList measuredWidths = new ArrayList(CollectionsKt.collectionSizeOrDefault(columnsToMeasure, 10));

      for (Object measuredColumn : columnsToMeasure) {
         List columnRows = (List)measuredColumn;
         measuredWidths.add(this.getColumnWidths(columnRows));
      }

      List cellWidths = measuredWidths;
      Iterable indices = CollectionsKt.getIndices(displayColumns);
      ArrayList sectionWidths = new ArrayList(CollectionsKt.collectionSizeOrDefault(indices, 10));
      Iterator indexIterator = indices.iterator();

      while (indexIterator.hasNext()) {
         int columnNumber = ((IntIterator)indexIterator).nextInt();
         sectionWidths.add(CollectionsKt.sumOfInt((Iterable<Integer>)cellWidths.get(columnNumber)) + this.getTotalGap(((List)cellWidths.get(columnNumber)).size(), gridData.getXGap()));
      }

      List tableWidths = sectionWidths;
      int xPadding = gridData.getXPadding();
      int tableWidth = CollectionsKt.sumOfInt(tableWidths) + this.getTotalGap(displayColumns.size(), xPadding);
      indexIterator = displayColumns.iterator();
      Comparable mostRows;
      if (!indexIterator.hasNext()) {
         mostRows = null;
      } else {
         List firstColumn = (List)indexIterator.next();
         Comparable maxRowCount = firstColumn.size();

         while (indexIterator.hasNext()) {
            List nextColumn = (List)indexIterator.next();
            Comparable nextRowCount = nextColumn.size();
            if (maxRowCount.compareTo(nextRowCount) < 0) {
               maxRowCount = nextRowCount;
            }
         }

         mostRows = maxRowCount;
      }

      int rowCount = (Integer)mostRows != null ? (Integer)mostRows : 0;
      int tableHeight = rowCount * 8 + this.getTotalGap(rowCount, gridData.getYGap());
      int bg = 2 * gridData.getXPadding();
      Iterable headerItems = topCells;
      int bf = bg;
      Iterator headerIterator = headerItems.iterator();
      Comparable widestHeader;
      if (!headerIterator.hasNext()) {
         widestHeader = null;
      } else {
         OverlayCell firstHeaderCell = (OverlayCell)headerIterator.next();
         Comparable width = firstHeaderCell.getWidth();

         while (headerIterator.hasNext()) {
            OverlayCell overlayCell = (OverlayCell)headerIterator.next();
            Comparable headerCellWidth = overlayCell.getWidth();
            if (width.compareTo(headerCellWidth) < 0) {
               width = headerCellWidth;
            }
         }

         widestHeader = width;
      }

      Comparable widestCell = widestHeader;
      int headerWidth = (Integer)widestCell != null ? (Integer)widestCell : 0;
      Iterable footerItems = footerCells;
      Iterator footerIterator = footerItems.iterator();
      Comparable widestFooter;
      if (!footerIterator.hasNext()) {
         widestFooter = null;
      } else {
         OverlayCell firstFooterCell = (OverlayCell)footerIterator.next();
         Comparable width = firstFooterCell.getWidth();

         while (footerIterator.hasNext()) {
            OverlayCell footerCell = (OverlayCell)footerIterator.next();
            Comparable footerCellWidth = footerCell.getWidth();
            if (width.compareTo(footerCellWidth) < 0) {
               width = footerCellWidth;
            }
         }

         widestFooter = width;
      }

      widestCell = widestFooter;
      int footerWidth = (Integer)widestCell != null ? (Integer)widestCell : 0;
      int totalWidth = bf + Math.max(tableWidth, Math.max(headerWidth, footerWidth));
      int totalHeight = 2 * gridData.getYPadding()
         + tableHeight
         + this.getSectionHeight(topCells.size(), gridData.getYGap(), gridData.getYPadding())
         + this.getSectionHeight(footerCells.size(), gridData.getYGap(), gridData.getYPadding());
      float bh;
      switch (OverlayRendererSwitchMap.ordinalMap[Seraph.INSTANCE.getSettingsView().getOverlayAnchor().ordinal()]) {
         case 1:
            bh = totalWidth / 2.0F;
            break;
         case 2:
            bh = screenWidth - totalWidth / 2.0F;
            break;
         case 3:
            bh = screenWidth / 2.0F;
            break;
         default:
            throw new NoWhenBranchMatchedException();
      }

      float centerX = bh + Seraph.INSTANCE.getSettingsView().getOverlayOffsetX();
      int overlayOffsetY = Seraph.INSTANCE.getSettingsView().getOverlayOffsetY();
      Gui.drawRect((int)(centerX - totalWidth / 2.0F), overlayOffsetY, (int)(centerX + totalWidth / 2.0F), overlayOffsetY + totalHeight, (Seraph.INSTANCE.getSettingsView().getOverlayAlpha() & 255) << 24);
      int currentY = overlayOffsetY + gridData.getYPadding();

      for (OverlayCell headerCell : (Iterable<OverlayCell>)topCells) {
         headerCell.draw(centerX - (float)headerCell.getWidth() / 2, currentY, headerCell.getWidth());
         currentY += 8 + gridData.getYGap();
      }

      if (!topCells.isEmpty()) {
         currentY += gridData.getYPadding() - gridData.getYGap();
      }

      int bb = currentY;
      float columnX = centerX - (float)tableWidth / 2;
      Iterator columnIterator = displayColumns.iterator();
      int bc = 0;

      while (columnIterator.hasNext()) {
         int be = bc++;
         List rowsInColumn = (List)columnIterator.next();
         List widthsInColumn = (List)cellWidths.get(be);
         int rowY = bb;
         Iterator iterator = rowsInColumn.iterator();
         int nextRow = 0;

         while (iterator.hasNext()) {
            int row = nextRow++;
            List rowContent = (List)iterator.next();
            float cellX = columnX;
            PlayerData playerData = (PlayerData)((List)displayPlayers.get(be)).get(row);
            if (playerData != null) {
               Integer highlight = this.getHighlightColor(playerData, overlayGameMode);
               Integer rowColor;
               if (highlight != null) {
                  int highlightRgb = highlight.intValue();
                  rowColor = highlightRgb & 16777215 | 1610612736;
               } else {
                  rowColor = null;
               }

               Integer backgroundColor = rowColor;
               if (compact) {
                  Gui.drawRect((int)columnX, rowY, (int)(columnX + ((Number)tableWidths.get(be)).floatValue()), rowY + 8, backgroundColor != null ? backgroundColor : 553648127);
               } else if (backgroundColor != null) {
                  Gui.drawRect((int)columnX, rowY, (int)(columnX + ((Number)tableWidths.get(be)).floatValue()), rowY + 8, backgroundColor);
               }
            }

            Iterator cellIterator = rowContent.iterator();
            int nextCell = 0;

            while (cellIterator.hasNext()) {
               int cellIndex = nextCell++;
               OverlayCell cell = (OverlayCell)cellIterator.next();
               cell.draw(cellX, rowY, ((Number)widthsInColumn.get(cellIndex)).intValue());
               cellX += ((Number)widthsInColumn.get(cellIndex)).intValue() + gridData.getXGap();
            }

            rowY += 8;
            if (row < CollectionsKt.getLastIndex(rowsInColumn)) {
               rowY += gridData.getYGap();
            }
         }

         columnX += ((Number)tableWidths.get(be)).intValue() + xPadding;
      }

      int ba = bb + tableHeight + gridData.getYPadding();

      for (OverlayCell footerLineCell : (Iterable<OverlayCell>)footerCells) {
         footerLineCell.draw(centerX - (float)footerLineCell.getWidth() / 2, ba, footerLineCell.getWidth());
         ba += 8 + gridData.getYGap();
      }
   }
}
