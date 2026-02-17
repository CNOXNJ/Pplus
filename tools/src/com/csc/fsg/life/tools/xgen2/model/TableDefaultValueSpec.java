package com.csc.fsg.life.tools.xgen2.model;

/**
 *  This class represents a Table Default Value
 */


public class TableDefaultValueSpec extends DefaultValueSpec {
	
	private TableAccessSpec m_tableAccess;

	public TableDefaultValueSpec(String tableNumber,String tableField,String effectiveDate)
	{
		m_tableAccess = new TableAccessSpec(tableNumber,tableField,effectiveDate);
	}	
	
	public TableAccessSpec getTableAccessSpec()
	{
		return m_tableAccess;
	
	}
}

