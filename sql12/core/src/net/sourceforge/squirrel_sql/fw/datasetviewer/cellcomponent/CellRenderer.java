package net.sourceforge.squirrel_sql.fw.datasetviewer.cellcomponent;

import java.awt.Component;
import javax.swing.JLabel;
import javax.swing.JTable;
import javax.swing.table.DefaultTableCellRenderer;
import net.sourceforge.squirrel_sql.fw.datasetviewer.FontService;
import net.sourceforge.squirrel_sql.fw.datasetviewer.ForegroundService;
import net.sourceforge.squirrel_sql.fw.datasetviewer.coloring.ColoringService;

/**
 * The base component of a DefaultTableCellRenderer is a JLabel.
 *
 * @author gwg
 */
public final class CellRenderer extends DefaultTableCellRenderer implements SquirrelTableCellRenderer
{
   private ForegroundService _foregroundService;
   private final IDataTypeComponent _dataTypeObject;
   private ColoringService _coloringService;
   private FontService _fontService;

   CellRenderer(IDataTypeComponent dataTypeObject)
   {
      _dataTypeObject = dataTypeObject;
   }

   /**
    * Returns the default table cell renderer - overridden from DefaultTableCellRenderer.
    *
    * @param table      the <code>JTable</code>
    * @param value      the value to assign to the cell at
    *                   <code>[row, column]</code>
    * @param isSelected true if cell is selected
    * @param hasFocus   true if cell has focus
    * @param row        the row of the cell to render
    * @param column     the column of the cell to render
    * @return the default table cell renderer
    */
   public Component getTableCellRendererComponent(JTable table, Object value, boolean isSelected, boolean hasFocus, int row, int column)
   {
      JLabel label = (JLabel) super.getTableCellRendererComponent(table, value, isSelected, hasFocus, row, column);

      if(null != _dataTypeObject && null != _dataTypeObject.getHorizontalAlignmentOrNull())
      {
         label.setHorizontalAlignment(_dataTypeObject.getHorizontalAlignmentOrNull());
      }

      label.putClientProperty("html.disable", Boolean.TRUE);

      if (null != _coloringService)
      {
         _coloringService.colorCell(this, _dataTypeObject, table, value, isSelected, hasFocus, row, column);
      }

      if (null != _fontService)
      {
         _fontService.initCellFont(this, column);
      }

      if (null != _foregroundService)
      {
         _foregroundService.initCellForeground(this, row, column);
      }

      BlobClobLoadCheck.check(_dataTypeObject, table, value, isSelected, hasFocus, row, column);

      return label;
   }


   public void setValue(Object value)
   {
      // default behavior if no DataType object is to use the
      // DefaultColumnRenderer with no modification.
      if(_dataTypeObject != null)
      {
         super.setValue(_dataTypeObject.renderObject(value));
      }
      else
      {
         super.setValue(DefaultColumnRenderer.renderObject(value));
      }
   }

   public Object renderValue(Object value)
   {
      if (_dataTypeObject != null)
      {
         return _dataTypeObject.renderObject(value);
      }
      else
      {
         return DefaultColumnRenderer.renderObject(value);
      }
   }

   public void setColoringService(ColoringService coloringService)
   {
      _coloringService = coloringService;
   }

   public void setFontService(FontService fontService)
   {
      _fontService = fontService;
   }

   public void setForegroundService(ForegroundService foregroundService)
   {
      _foregroundService = foregroundService;
   }
}
