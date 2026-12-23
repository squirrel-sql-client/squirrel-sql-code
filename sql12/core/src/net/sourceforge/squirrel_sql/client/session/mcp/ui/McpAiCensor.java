package net.sourceforge.squirrel_sql.client.session.mcp.ui;

import javax.swing.JButton;
import net.sourceforge.squirrel_sql.client.session.mcp.server.McpExecuteQueryResult;
import net.sourceforge.squirrel_sql.fw.datasetviewer.DataSetViewerTable;
import net.sourceforge.squirrel_sql.fw.datasetviewer.DataSetViewerTablePanel;

public class McpAiCensor
{
   private final JButton _btnCensor;

   public McpAiCensor(JButton btnCensor)
   {
      _btnCensor = btnCensor;
      _btnCensor.setEnabled(false);

   }

   public void init(McpExecuteQueryResult mcpExecuteQueryResult)
   {
      _btnCensor.setEnabled(true);
      _btnCensor.addActionListener(e -> onRedactSelectedCells(mcpExecuteQueryResult));
   }

   private void onRedactSelectedCells(McpExecuteQueryResult mcpExecuteQueryResult)
   {
      DataSetViewerTable dataSetViewerTable = ((DataSetViewerTablePanel) mcpExecuteQueryResult.resultTab().getSQLResultDataSetViewer()).getTable();

      int[] selViewRows = dataSetViewerTable.getSelectedRows();
      int[] selViewCols = dataSetViewerTable.getSelectedColumns();

      for(int selViewRow : selViewRows)
      {
         for(int selViewCol : selViewCols)
         {
            int modelRowIx = dataSetViewerTable.getSortableTableModel().transformToModelRow(selViewRow);
            int modelColumnIx = dataSetViewerTable.getButtonTableHeader().getModelColumnIndex(selViewCol);
            dataSetViewerTable.getForegroundService().toggleCellAiCensored(modelRowIx, modelColumnIx);
            mcpExecuteQueryResult.mcpResultSet().rows().get(modelRowIx).cells().get(modelColumnIx).toggleCellAiCensored(true);
         }
      }
   }
}
