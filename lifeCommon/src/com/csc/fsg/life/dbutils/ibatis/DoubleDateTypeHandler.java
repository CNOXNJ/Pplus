package com.csc.fsg.life.dbutils.ibatis;

import java.sql.SQLException;
import java.sql.Types;
import java.util.Date;

import com.ibatis.sqlmap.client.extensions.ParameterSetter;
import com.ibatis.sqlmap.client.extensions.ResultGetter;
import com.ibatis.sqlmap.client.extensions.TypeHandlerCallback;

import com.csc.fsg.life.common.util.DateHelper;


/**
   This class handles taking a date stored as a nubmer from a DB and converting it to a 
   Date object for use in code when using IBATIS.  The date format is a number in the 
   format of yyyyMMDD.
**/
public class DoubleDateTypeHandler
	implements TypeHandlerCallback
{

	/**
	   Convert an integer number found in database to a Date Object.
	**/
    public Object getResult(ResultGetter getter)
		throws SQLException
	{
    	int result = getter.getInt();
        if (getter.wasNull()) 
          return null;
		
		return DateHelper.parseDate(result);
    }

	/**
	   Convert a Date object into the appropriate integer to be stored in
	   the database.
	**/
    public void setParameter(ParameterSetter setter, Object parameter)
		throws SQLException
	{
        if (parameter == null)
		{
            setter.setNull(Types.DECIMAL);
        }
		else
		{
            setter.setInt(DateHelper.toInt((Date)parameter));
        }
    }

    public Object valueOf(String s)
	{
        return s;
    }
}
