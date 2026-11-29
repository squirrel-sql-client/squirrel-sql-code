package net.sourceforge.squirrel_sql.fw.datasetviewer.celldatapopup;

import java.awt.Frame;
import javax.swing.JOptionPane;
import javax.swing.SwingUtilities;
import net.sourceforge.squirrel_sql.fw.gui.EditableComboBoxHandler;
import net.sourceforge.squirrel_sql.fw.gui.GUIUtils;
import net.sourceforge.squirrel_sql.fw.util.StringManager;
import net.sourceforge.squirrel_sql.fw.util.StringManagerFactory;
import org.apache.commons.lang3.StringUtils;

public class ExecuteCommandOnCellContentCtrl
{
   private static final String EXECUTE_COMMAND_ON_CELL_CONTENT_STRINGS_PREFIX = "ExecuteCommandOnCellContentCtrl.command.strings_";

   private static StringManager s_stringMgr = StringManagerFactory.getStringManager(ExecuteCommandOnCellContentCtrl.class);

   private final ExecuteCommandOnCellContendDlg _dlg;
   private final EditableComboBoxHandler _commandCboHandler;
   private boolean _ok;


   public ExecuteCommandOnCellContentCtrl(Frame owningFrame)
   {
      _dlg = new ExecuteCommandOnCellContendDlg(owningFrame);

      GUIUtils.initLocation(_dlg, 500, 190);
      GUIUtils.enableCloseByEscape(_dlg);


      _commandCboHandler = new EditableComboBoxHandler(_dlg.cboCommand,
                                                       EXECUTE_COMMAND_ON_CELL_CONTENT_STRINGS_PREFIX,
                                                       10,
                                                       null,
                                                       true);


      _dlg.btnOk.addActionListener(e -> onOk());
      _dlg.btnCancel.addActionListener(e -> close());

      SwingUtilities.invokeLater(() -> _dlg.cboCommand.requestFocus());

      _dlg.setVisible(true);
   }

   private void onOk()
   {
      if(StringUtils.isBlank(_commandCboHandler.getItem()))
      {
         JOptionPane.showMessageDialog(_dlg, s_stringMgr.getString("ExecuteCommandOnCellContentCtrl.command.empty"));
         return;
      }

      _commandCboHandler.saveCurrentItem();
      _ok = true;
      close();
   }


   private void close()
   {
      _dlg.setVisible(false);
      _dlg.dispose();
   }

   public boolean isOk()
   {
      return _ok;
   }

   public String getCommand()
   {
      return _commandCboHandler.getItem();
   }

}
