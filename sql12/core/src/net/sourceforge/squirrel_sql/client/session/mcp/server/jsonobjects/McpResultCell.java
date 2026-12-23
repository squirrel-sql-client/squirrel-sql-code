package net.sourceforge.squirrel_sql.client.session.mcp.server.jsonobjects;

import java.util.Date;

/**
 * A single cell value. Exactly one of the typed value fields is populated
 * (the rest are {@code null}, and are omitted from JSON by the
 * {@code NON_NULL} serialization setting); all {@code null} represents SQL
 * {@code NULL}.
 *
 */
public final class McpResultCell
{
   private final boolean _primitive;
   private final String _stringValue;
   private final Integer _intValue;
   private final Long _longValue;
   private final Boolean _boolValue;
   private final Date _dateValue;
   private final Double _doubleValue;

   private boolean _aiCensored;

   /**
    * @param primitive   {@code true} when the cell holds a primitive value
    *                    ({@code int}/{@code long}/{@code boolean}); {@code false}
    *                    for a textual value
    * @param stringValue the value when textual, else {@code null}
    * @param intValue    the value when an {@code int}, else {@code null}
    * @param longValue   the value when a {@code long}, else {@code null}
    * @param boolValue   the value when a {@code boolean}, else {@code null}
    */
   public McpResultCell(boolean primitive, String stringValue, Integer intValue, Long longValue, Boolean boolValue, Date dateValue, Double doubleValue)
   {
      this._primitive = primitive;
      this._stringValue = stringValue;
      this._intValue = intValue;
      this._longValue = longValue;
      this._boolValue = boolValue;
      this._dateValue = dateValue;
      this._doubleValue = doubleValue;
   }

   public static McpResultCell ofString(String value)
   {
      return new McpResultCell(false, value, null, null, null, null, null);
   }

   public static McpResultCell ofInt(Integer value)
   {
      return new McpResultCell(true, null, value, null, null, null, null);
   }

   public static McpResultCell ofLong(Long value)
   {
      return new McpResultCell(true, null, null, value, null, null, null);
   }

   public static McpResultCell ofBool(Object value)
   {
      if(null == value)
      {
         return new McpResultCell(true, null, null, null, null, null, null);
      }
      else if(value instanceof Boolean boolValue)
      {
         return new McpResultCell(true, null, null, null, boolValue, null, null);
      }
      else if(value instanceof Number numberValue)
      {
         return new McpResultCell(true, null, null, null, 0 == numberValue.intValue(), null, null);
      }
      return McpResultCell.ofString("" + value);
   }

   public static McpResultCell ofDate(Date value)
   {
      return new McpResultCell(false, null, null, null != value ? value.getTime() : null, null, value, null);
   }

   public static McpResultCell ofDouble(Double value)
   {
      return new McpResultCell(false, null, null, null, null, null, value);
   }

   public Object fetchValue()
   {
      if(null != _stringValue)
      {
         return _stringValue;
      }
      else if(null != _intValue)
      {
         return _intValue;
      }
      else if(null != _longValue)
      {
         return _longValue;
      }
      else if(null != _boolValue)
      {
         return _boolValue;
      }
      else if(null != _dateValue)
      {
         return _dateValue;
      }
      else if(null != _doubleValue)
      {
         return _doubleValue;
      }

      return null;
   }
   public Boolean isPrimitive()
   {
      if(_aiCensored)
      {
         return null;
      }

      return _primitive;
   }

   public String getStringValue()
   {
      if(_aiCensored)
      {
         return null;
      }

      return _stringValue;
   }

   public Integer getIntValue()
   {
      if(_aiCensored)
      {
         return null;
      }

      return _intValue;
   }

   public Long getLongValue()
   {
      if(_aiCensored)
      {
         return null;
      }

      return _longValue;
   }

   public Boolean getBoolValue()
   {
      if(_aiCensored)
      {
         return null;
      }

      return _boolValue;
   }

   public Date getDateValue()
   {
      if(_aiCensored)
      {
         return null;
      }

      return _dateValue;
   }

   public Double getDoubleValue()
   {
      if(_aiCensored)
      {
         return null;
      }

      return _doubleValue;
   }

   public String getAiCensoredInfo()
   {
      if(_aiCensored)
      {
         return "Cell was censored for AI by SQuirreL user";
      }
      return null;
   }

   public void toggleCellAiCensored(boolean aiCensored)
   {
      _aiCensored = !_aiCensored;
   }
}
