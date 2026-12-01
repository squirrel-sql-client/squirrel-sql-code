package net.sourceforge.squirrel_sql.fw.gui.statusbar;

import java.awt.GridLayout;
import java.io.File;
import javax.swing.ImageIcon;
import javax.swing.JMenuItem;
import javax.swing.JPanel;
import javax.swing.JPopupMenu;
import net.sourceforge.squirrel_sql.client.Main;
import net.sourceforge.squirrel_sql.client.resources.SquirrelResources;
import net.sourceforge.squirrel_sql.client.util.ApplicationFiles;
import net.sourceforge.squirrel_sql.fw.gui.ClipboardUtil;
import net.sourceforge.squirrel_sql.fw.gui.buttontabcomponent.SmallTabButton;
import net.sourceforge.squirrel_sql.fw.util.DesktopUtil;
import net.sourceforge.squirrel_sql.fw.util.StringManager;
import net.sourceforge.squirrel_sql.fw.util.StringManagerFactory;

public class ToHomeStatusBarPanel extends JPanel
{
   private static final StringManager s_stringMgr = StringManagerFactory.getStringManager(ToHomeStatusBarPanel.class);


   public ToHomeStatusBarPanel()
   {
      super(new GridLayout(1,1));

      ImageIcon icon = Main.getApplication().getResources().getIcon(SquirrelResources.IImageNames.HOME12X12);
      String toolTipText = s_stringMgr.getString("UserDirButtonStatusBarPanel.to.home");

      SmallTabButton btnOpenHomeDir = new SmallTabButton(toolTipText, icon);
      btnOpenHomeDir.addActionListener(e -> onDisplayHomePopup(btnOpenHomeDir));
      add(btnOpenHomeDir);
   }

   private static void onDisplayHomePopup(SmallTabButton btnOpenHomeDir)
   {
      JPopupMenu mnu = new JPopupMenu();

      JMenuItem mnuOpenUserDir = new JMenuItem(s_stringMgr.getString("UserDirButtonStatusBarPanel.user.dir.open"));
      mnuOpenUserDir.addActionListener(e -> onOpenUserDir());
      mnu.add(mnuOpenUserDir);

      JMenuItem mnuCopyUserDir = new JMenuItem(s_stringMgr.getString("UserDirButtonStatusBarPanel.user.dir.copy.to.clip"));
      mnuCopyUserDir.addActionListener(e -> onCopyUserDirToClip());
      mnu.add(mnuCopyUserDir);

      mnu.addSeparator();

      JMenuItem mnuOpenHomeDir = new JMenuItem(s_stringMgr.getString("UserDirButtonStatusBarPanel.home.dir.open"));
      mnuOpenHomeDir.addActionListener(e -> onOpenHomeDir());
      mnu.add(mnuOpenHomeDir);

      JMenuItem mnuCopyHomeDir = new JMenuItem(s_stringMgr.getString("UserDirButtonStatusBarPanel.home.dir.copy.to.clip"));
      mnuCopyHomeDir.addActionListener(e -> onCopyHomeDirToClip());
      mnu.add(mnuCopyHomeDir);

      mnu.show(btnOpenHomeDir, 0, 0);

   }

   private static void onCopyHomeDirToClip()
   {
      ClipboardUtil.copyToClip(new ApplicationFiles().getSquirrelHomeDir().getAbsolutePath());
   }

   private static void onOpenHomeDir()
   {
      File homeDir = new ApplicationFiles().getSquirrelHomeDir();
      DesktopUtil.openInFileManager(homeDir);
   }

   private static void onCopyUserDirToClip()
   {
      ClipboardUtil.copyToClip(new ApplicationFiles().getUserSettingsDirectory().getAbsolutePath());
   }

   private static void onOpenUserDir()
   {
      File squirrelUserDir = new ApplicationFiles().getUserSettingsDirectory();
      DesktopUtil.openInFileManager(squirrelUserDir);
   }
}
