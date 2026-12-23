package net.sourceforge.squirrel_sql.fw.datasetviewer;

import java.awt.Color;
import java.awt.Point;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import net.sourceforge.squirrel_sql.fw.datasetviewer.cellcomponent.CellRenderer;

public class ForegroundService
{
   private final DataSetViewerTable _dataSetViewerTable;
   private Set<Point> _aiCensoredModelCells = new HashSet<>();
   private Map<Integer, Color> _colToOriginalForeground = new HashMap<>();

   /**
    * We don't want to create new Points in {@link #initCellForeground(CellRenderer, int, int)}
    * as it gets called by UI rendering.
    */
   private Point _readBufferPoint = new Point();
   private boolean _inUse;


   public ForegroundService(DataSetViewerTable dataSetViewerTable)
   {
      _dataSetViewerTable = dataSetViewerTable;
   }

   public void initCellForeground(CellRenderer tableCellRendererComponent, int viewRowIx, int viewColumnIx)
   {
      if(false == _inUse)
      {
         return;
      }

      //_readBufferPoint.x=_dataSetViewerTable.convertColumnIndexToModel(column);
      _readBufferPoint.x=_dataSetViewerTable.getSortableTableModel().transformToModelRow(viewRowIx);
      _readBufferPoint.y=_dataSetViewerTable.getButtonTableHeader().getModelColumnIndex(viewColumnIx);
      if(_aiCensoredModelCells.contains(_readBufferPoint))
      {
         if(null == _colToOriginalForeground.get(viewColumnIx))
         {
            _colToOriginalForeground.put(viewColumnIx, tableCellRendererComponent.getForeground());
         }

         tableCellRendererComponent.setForeground(Color.GRAY);
      }
      else
      {
         if(Objects.equals(tableCellRendererComponent.getForeground(), Color.GRAY) && _colToOriginalForeground.containsKey(viewColumnIx))
         {
            tableCellRendererComponent.setForeground(_colToOriginalForeground.get(viewColumnIx));
         }
      }
   }

   public void toggleCellAiCensored(int modelRowIx, int modeColIx)
   {
      _inUse = true;

      _readBufferPoint.x=modelRowIx;
      _readBufferPoint.y=modeColIx;

      if(_aiCensoredModelCells.contains(_readBufferPoint))
      {
         _aiCensoredModelCells.remove(_readBufferPoint);
      }
      else
      {
         _aiCensoredModelCells.add(_readBufferPoint);
      }
      _dataSetViewerTable.repaint();
   }
}
