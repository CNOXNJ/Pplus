package com.csc.fsg.life.dbutils.ibatis;

import java.sql.SQLException;
import java.sql.Types;

import com.ibatis.sqlmap.client.extensions.ParameterSetter;
import com.ibatis.sqlmap.client.extensions.ResultGetter;
import com.ibatis.sqlmap.client.extensions.TypeHandlerCallback;

/**
   This class handles taking a string from a DB and converting it to a 
   Boolean object for use in code when using IBATIS.  Valid values for the 
   database are:  Y or N.
**/
public class StringUpperCaseTypeHandler
	implements TypeHandlerCallback
{

	/**
	   Convert an String in database to a Boolean Object.
	**/
    public Object getResult(ResultGetter getter)
		throws SQLException
	{	
    	String result = getter.getString();
		// Deal with null.
        if (getter.wasNull())
        	return null;
        
		return result.toUpperCase().trim();
    }

	/**
	   Convert a Boolean object into the appropriate String to be stored in
	   the database.
	**/
    public void setParameter(ParameterSetter setter, Object parameter)
		throws SQLException
	{
        if (parameter == null)
		{            
			setter.setInt(Types.CHAR);
        }
		else
		{
            setter.setString(parameter.toString().toUpperCase());
        }
    }

    public Object valueOf(String s)
	{
        return s;
    }
}
