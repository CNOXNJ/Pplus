package com.csc.fsg.life.tools.pplusdaogen.create;

import java.sql.ResultSetMetaData;
import java.sql.SQLException;
import java.util.List;

import com.csc.fsg.life.tools.daogen.create.ColumnHolder;
import com.csc.fsg.life.tools.daogen.create.DAOGenerator;
import com.csc.fsg.life.tools.daogen.exception.SrcGenBaseException;


public class PPlusDAOGenerator
	extends DAOGenerator
{
    public PPlusDAOGenerator()
		throws SrcGenBaseException 
	{
		super();
		st = new PPlusStatementText();
	}

	/**
	   Get column data.
	   @param tableName The table the columns exist on,
	   empty string means multiple tables or unknown.
	   @param columnMetaData SQL meta data returned from SQL call.
	   @return List of ColumnHolder objects.
	**/
	protected List<ColumnHolder> getColumnHolders(String tableName, ResultSetMetaData columnMetaData)
		throws SQLException,
			 SrcGenBaseException 
	{
		List<ColumnHolder> cols = super.getColumnHolders(tableName, columnMetaData);
		return cols;
	}
}

