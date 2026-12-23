package net.sourceforge.squirrel_sql.fw.datasetviewer.coloring;

import java.awt.Color;
import java.awt.Point;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Set;
import java.util.stream.Collectors;
import net.sourceforge.squirrel_sql.fw.datasetviewer.DataSetViewerTable;
import net.sourceforge.squirrel_sql.fw.gui.action.colorrows.ColorSelectionType;
import net.sourceforge.squirrel_sql.fw.util.Utilities;

public class UserColorHandler
{
   private DataSetViewerTable _dataSetViewerTable;

   private HashMap<Integer, Color> _colorByRow = new HashMap<>();
   private HashMap<Point, Color> _colorByCell = new HashMap<>();

   /**
    * We don't want to create new Points in {@link #getBackground(int, int, boolean)}
    * as it gets called by UI rendering.
    */
   private Point _readBufferPoint = new Point();

   public UserColorHandler(DataSetViewerTable dataSetViewerTable)
   {
      _dataSetViewerTable = dataSetViewerTable;
   }

   public Color getFirstColorInSelection()
   {
      for (int row : _dataSetViewerTable.getSelectedRows())
      {
         final int modelRow = _dataSetViewerTable.getSortableTableModel().transformToModelRow(row);

         if(null != _colorByRow.get(modelRow))
         {
            return _colorByRow.get(modelRow);
         }

         for (int viewCol : _dataSetViewerTable.getSelectedColumns())
         {
            _readBufferPoint.x = _dataSetViewerTable.getButtonTableHeader().getModelColumnIndex(viewCol);
            _readBufferPoint.y = modelRow;

            if(null != _colorByCell.get(_readBufferPoint))
            {
               return _colorByCell.get(_readBufferPoint);
            }
         }
      }

      return null;
   }

   public void setColorForSelection(Color newColor, ColorSelectionType selectionType)
   {
      switch (selectionType)
      {
         case ROWS:
            setColorForSelectedRows(newColor);
            break;
         case CELLS:
            setColorForSelectedCells(newColor);
            break;
      }
   }


   public void setColorForSelectedRows(Color newColor)
   {
      for (int viewRow : _dataSetViewerTable.getSelectedRows())
      {
         int modelRow = _dataSetViewerTable.getSortableTableModel().transformToModelRow(viewRow);

         for (int col = 0; col < _dataSetViewerTable.getColumnCount(); col++)
         {
            // We remove the colors of all cells in the selected rows.
            _colorByCell.remove(new Point(col, modelRow));
         }

         if (null == newColor)
         {
            _colorByRow.remove(modelRow);
         }
         else
         {
            _colorByRow.put(modelRow, newColor);
         }
      }

      _dataSetViewerTable.repaint();
   }

   public void setColorForSelectedCells(Color newColor)
   {
      for (int viewRow : _dataSetViewerTable.getSelectedRows())
      {
         int modelRow = _dataSetViewerTable.getSortableTableModel().transformToModelRow(viewRow);

         if (null == newColor)
         {
            // On null == newColor we remove colors for rows and cells
            _colorByRow.remove(modelRow);
         }

         for (Integer viewCol : _dataSetViewerTable.getSelectedColumns())
         {
            int modelCol = _dataSetViewerTable.getButtonTableHeader().getModelColumnIndex(viewCol);
            if (null == newColor)
            {
               _colorByCell.remove(new Point(modelCol, modelRow));
            }
            else
            {
               _colorByCell.put(new Point(modelCol, modelRow), newColor);
            }
         }
      }

      _dataSetViewerTable.repaint();
   }

   public Color getBackground(int viewCol, int viewRow, boolean isSelected)
   {
      if(0 == _colorByRow.size() && 0 == _colorByCell.size())
      {
         // A little performance
         return null;
      }

      int modelRow = _dataSetViewerTable.getSortableTableModel().transformToModelRow(viewRow);
      int modelCol = _dataSetViewerTable.getButtonTableHeader().getModelColumnIndex(viewCol);

      _readBufferPoint.x = modelCol;
      _readBufferPoint.y = modelRow;
      final Color cellColor = _colorByCell.get(_readBufferPoint);

      Color backGround = null;

      if(null != cellColor)
      {
         if (isSelected)
         {
            backGround = cellColor.darker();
         }
         else
         {
            backGround =  cellColor;
         }
      }
      else
      {
         final Color rowColor = _colorByRow.get(modelRow);
         if(null != rowColor)
         {
            if (isSelected)
            {
               backGround = rowColor.darker();
            }
            else
            {
               backGround = rowColor;
            }
         }
      }

      return backGround;
   }

   public RowColorHandlerState getState()
   {
      return new RowColorHandlerState(Utilities.cloneObject(_colorByRow, _colorByRow.getClass().getClassLoader()));
   }

   public void applyState(RowColorHandlerState rowColorHandlerState)
   {
      _colorByRow = rowColorHandlerState.getColorByRow();
   }


   public HashMap<Integer, Color> getColorByRow()
   {
      return _colorByRow;
   }

   public HashMap<Point, Color> getColorByCell()
   {
      return _colorByCell;
   }

   public void setColorForCell(Point cell, Color color)
   {
      _colorByCell.put(cell, color);
   }

   public Set<Integer> getAllColoredRows()
   {
      HashSet<Integer> ret = new HashSet<>();

      ret.addAll(_colorByRow.keySet());

      ret.addAll(_colorByCell.keySet().stream().map(p -> p.y).collect(Collectors.toSet()));

      return ret;
   }
}
