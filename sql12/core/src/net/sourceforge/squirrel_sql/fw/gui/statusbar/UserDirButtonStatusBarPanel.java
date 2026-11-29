package net.sourceforge.squirrel_sql.fw.gui.statusbar;

import java.awt.GridLayout;
import java.io.File;
import javax.swing.ImageIcon;
import javax.swing.JPanel;
import net.sourceforge.squirrel_sql.client.Main;
import net.sourceforge.squirrel_sql.client.resources.SquirrelResources;
import net.sourceforge.squirrel_sql.client.util.ApplicationFiles;
import net.sourceforge.squirrel_sql.fw.gui.buttontabcomponent.SmallTabButton;
import net.sourceforge.squirrel_sql.fw.util.DesktopUtil;
import net.sourceforge.squirrel_sql.fw.util.StringManager;
import net.sourceforge.squirrel_sql.fw.util.StringManagerFactory;

public class UserDirButtonStatusBarPanel extends JPanel
{
   private static final StringManager s_stringMgr = StringManagerFactory.getStringManager(UserDirButtonStatusBarPanel.class);


   public UserDirButtonStatusBarPanel()
   {
      super(new GridLayout(1,1));

      ImageIcon icon = Main.getApplication().getResources().getIcon(SquirrelResources.IImageNames.HOME12X12);
      File squirrelUserDir = new ApplicationFiles().getUserSettingsDirectory();
      String toolTipText = s_stringMgr.getString("UserDirButtonStatusBarPanel.open.squirrel.home.dir", squirrelUserDir.getAbsolutePath());

      SmallTabButton btnOpenHomeDir = new SmallTabButton(toolTipText, icon);
      btnOpenHomeDir.addActionListener(e -> DesktopUtil.openInFileManager(squirrelUserDir));
      add(btnOpenHomeDir);
   }
}
