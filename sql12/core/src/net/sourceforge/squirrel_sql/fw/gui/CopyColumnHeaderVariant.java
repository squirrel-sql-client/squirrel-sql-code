package net.sourceforge.squirrel_sql.fw.gui;

import java.util.function.Supplier;
import net.sourceforge.squirrel_sql.fw.gui.switchablemenu.SwitchableMenuOption;
import net.sourceforge.squirrel_sql.fw.props.Props;
import net.sourceforge.squirrel_sql.fw.util.StringManager;
import net.sourceforge.squirrel_sql.fw.util.StringManagerFactory;

public enum CopyColumnHeaderVariant implements SwitchableMenuOption
{
   UNQUALIFIED(() -> I18nProvider.s_stringMgr.getString("CopyColumnHeaderVariant.copycolumnheadervariant.unqualified.text")),
   TABLE_QUALIFIED(() -> I18nProvider.s_stringMgr.getString("CopyColumnHeaderVariant.copycolumnheadervariant.table.qualified.text")),
   FULLY_QUALIFIED(() -> I18nProvider.s_stringMgr.getString("CopyColumnHeaderVariant.copycolumnheadervariant.fully.qualified.text"));

   private final Supplier<String> _i18nTextSupplier;
   private static final String PREF_KEY_LEADING_VARIANT = "Squirrel.copycolumnheadervariant.leading.variant";

   private interface I18nProvider
   {
      StringManager s_stringMgr = StringManagerFactory.getStringManager(CopyColumnHeaderVariant.class);
   }


   CopyColumnHeaderVariant(Supplier<String> i18nTextSupplier)
   {
      _i18nTextSupplier = i18nTextSupplier;
   }

   public static CopyColumnHeaderVariant getSelected()
   {
      String keyword = Props.getString(PREF_KEY_LEADING_VARIANT, CopyColumnHeaderVariant.UNQUALIFIED.name());
      return CopyColumnHeaderVariant.valueOf(keyword);
   }

   private String getText()
   {
      return _i18nTextSupplier.get();
   }

   public static void setSelected(CopyColumnHeaderVariant copyColumnHeaderVariant)
   {
      Props.putString(PREF_KEY_LEADING_VARIANT, copyColumnHeaderVariant.name());
   }

   @Override
   public String getChildMenuText()
   {
      return switch(this)
      {
         case UNQUALIFIED -> I18nProvider.s_stringMgr.getString("CopyColumnHeaderVariant.switch.parent.menu.default.to.and.copy.as",UNQUALIFIED.getText());
         case TABLE_QUALIFIED -> I18nProvider.s_stringMgr.getString("CopyColumnHeaderVariant.switch.parent.menu.default.to.and.copy.as",TABLE_QUALIFIED.getText());
         case FULLY_QUALIFIED -> I18nProvider.s_stringMgr.getString("CopyColumnHeaderVariant.switch.parent.menu.default.to.and.copy.as",FULLY_QUALIFIED.getText());
      };
   }

   @Override
   public String getParentMenuText()
   {
      return switch(this)
      {
         case UNQUALIFIED -> I18nProvider.s_stringMgr.getString("CopyColumnHeaderVariant.copy.as", UNQUALIFIED.getText());
         case TABLE_QUALIFIED -> I18nProvider.s_stringMgr.getString("CopyColumnHeaderVariant.copy.as", TABLE_QUALIFIED.getText());
         case FULLY_QUALIFIED -> I18nProvider.s_stringMgr.getString("CopyColumnHeaderVariant.copy.as", FULLY_QUALIFIED.getText());
      };
   }

}
