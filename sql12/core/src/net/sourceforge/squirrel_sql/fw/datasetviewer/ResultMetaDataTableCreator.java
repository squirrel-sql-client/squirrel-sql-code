package net.sourceforge.squirrel_sql.fw.datasetviewer;

import java.sql.ResultSetMetaData;
import net.sourceforge.squirrel_sql.fw.util.StringUtilities;
import net.sourceforge.squirrel_sql.fw.util.log.ILogger;
import net.sourceforge.squirrel_sql.fw.util.log.LoggerController;

public class ResultMetaDataTableCreator
{
   private final static ILogger s_log = LoggerController.createLogger(ResultMetaDataTableCreator.class);


   public static ResultMetaDataTable createResultSetMetaDataTable(ResultSetMetaData md, int idx)
   {
      try
      {
         if(StringUtilities.isEmpty(md.getTableName(idx)))
         {
            return null;
         }

         return new ResultMetaDataTable(StringUtilities.emptyToNull(md.getCatalogName(idx)), StringUtilities.emptyToNull(md.getSchemaName(idx)), md.getTableName(idx));
      }
      catch(Exception e)
      {
         s_log.error("Failed to get table info from ResultSetMetaData.", e);
         return null;
      }
   }
}
