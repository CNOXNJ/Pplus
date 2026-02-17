package com.csc.fsg.life.tools.xgen2.model;

import java.util.*;


/**
   Group Table conditions.   A condition that triggers on this Group
   based on a value of a field in a table.
**/
public class GroupTableConditionSpec
	extends AbstractGroupConditionSpec
{
	
	
	private TableAccessSpec m_tableAccess;

	/**
	   Creates a Group Table condition spec object.
	**/
	public GroupTableConditionSpec(ValueSet values,
							  int       action,							  
							  String    tableNumber,
							  String    tableField,
							  String 	effectiveDate)
	{
		super(values, action);
		m_tableAccess = new TableAccessSpec(tableNumber,tableField,effectiveDate);		
	}
	
	public TableAccessSpec getTableAccessSpec()
	{
		return m_tableAccess;
	
	}	
	

}


