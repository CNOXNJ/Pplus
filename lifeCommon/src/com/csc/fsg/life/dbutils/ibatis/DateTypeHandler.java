package com.csc.fsg.life.dbutils.ibatis;

import java.sql.*;
import java.util.Date;

import com.ibatis.sqlmap.engine.type.*;

/**
 * This class handles date values by translating SQL Dates 
 * according to the following algorithm:
 *   - if the value in database table is null, then return null
 *   - if the value in database is 1/1/0001, then return null
 *   - otherwise return an instance of java.util.Date, with 
 *     value matching that in the database.
 */
public class DateTypeHandler
	extends DateOnlyTypeHandler
{
	@Override
	public Object getResult(ResultSet rs, String columnName)
		throws SQLException
	{
		java.sql.Date sqlDate = rs.getDate(columnName);
		if (rs.wasNull())
			return null;
		else
			return createLogicalDate(sqlDate);
	}

	@Override
	public Object getResult(ResultSet rs, int columnIndex)
		throws SQLException
	{
		java.sql.Date sqlDate = rs.getDate(columnIndex);
		if (rs.wasNull())
			return null;
		else
			return createLogicalDate(sqlDate);
	}

	@Override
	public Object getResult(CallableStatement cs, int columnIndex)
		throws SQLException
	{
		java.sql.Date sqlDate = cs.getDate(columnIndex);
		if (cs.wasNull())
			return null;
		else
			return createLogicalDate(sqlDate);
	}

	private Date createLogicalDate(java.sql.Date sqlDate)
	{
		if (sqlDate.toString().equals("0001-01-01"))
			return null;
		else
			return new Date(sqlDate.getTime());
	}
}
