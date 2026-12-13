package net.sourceforge.squirrel_sql.fw.gui.action;

import javax.swing.table.TableColumn;
import javax.swing.table.TableColumnModel;
import net.sourceforge.squirrel_sql.fw.datasetviewer.ColumnDisplayDefinition;
import net.sourceforge.squirrel_sql.fw.datasetviewer.DataSetViewerTablePanel;
import net.sourceforge.squirrel_sql.fw.datasetviewer.TableClickPosition;
import net.sourceforge.squirrel_sql.fw.gui.ClipboardUtil;
import net.sourceforge.squirrel_sql.fw.gui.CopyColumnHeaderVariant;
import net.sourceforge.squirrel_sql.fw.util.ICommand;
import org.apache.commons.lang3.StringUtils;

public class TableCopyColumnHeaderCommand implements ICommand
{
   private DataSetViewerTablePanel _dataSetViewerTablePanel;
   private final CopyColumnHeaderVariant _copyColumnHeaderVariant;
   private TableClickPosition _currentTableClickPosition;

   public TableCopyColumnHeaderCommand(DataSetViewerTablePanel dataSetViewerTablePanel, CopyColumnHeaderVariant copyColumnHeaderVariant, TableClickPosition currentTableClickPosition)
   {
      _dataSetViewerTablePanel = dataSetViewerTablePanel;
      _copyColumnHeaderVariant = copyColumnHeaderVariant;
      _currentTableClickPosition = currentTableClickPosition;
   }

   @Override
   public void execute()
   {
      if(_currentTableClickPosition.isClickedOnTableHeader())
      {
         TableColumnModel cm = _dataSetViewerTablePanel.getTable().getColumnModel();
         int columnIndexAtX = cm.getColumnIndexAtX(_currentTableClickPosition.getX());
         final String columnName = getColumnName(cm.getColumn(columnIndexAtX), _dataSetViewerTablePanel.getColumnDisplayDefinitions()[columnIndexAtX]);

         if(StringUtils.isNotBlank(columnName))
         {
            ClipboardUtil.copyToClip(columnName);
         }
      }
      else
      {
         int[] selCols = _dataSetViewerTablePanel.getTable().getSelectedColumns();
         if (0 == selCols.length)
         {
            return;
         }

         StringBuilder buf = new StringBuilder();

         for(int selCol : selCols)
         {
            TableColumn col = _dataSetViewerTablePanel.getTable().getColumnModel().getColumn(selCol);

            ColumnDisplayDefinition colDef = _dataSetViewerTablePanel.getColumnDisplayDefinitions()[selCol];

            if (buf.isEmpty())
            {
               buf.append(getColumnName(col, colDef));
            }
            else
            {
               buf.append(",");
               buf.append(getColumnName(col, colDef));
            }
         }

         ClipboardUtil.copyToClip(buf);
      }
   }

   private String getColumnName(TableColumn col, ColumnDisplayDefinition colDef)
   {
      String ret = "";
      switch(_copyColumnHeaderVariant)
      {
         case UNQUALIFIED -> {
            ret = "" + col.getHeaderValue();
         }
         case TABLE_QUALIFIED -> {
            if(null != colDef.getResultMetaDataTable())
            {
               ret = colDef.getResultMetaDataTable().getTableName() + "." + col.getHeaderValue();
            }
            else
            {
               ret = "" + col.getHeaderValue();
            }
         }
         case FULLY_QUALIFIED -> {
            if(null != colDef.getResultMetaDataTable())
            {
               ret = colDef.getResultMetaDataTable().getQualifiedName() + "." + col.getHeaderValue();
            }
            else
            {
               ret = "" + col.getHeaderValue();
            }
         }
      }

      return ret;
   }
}
