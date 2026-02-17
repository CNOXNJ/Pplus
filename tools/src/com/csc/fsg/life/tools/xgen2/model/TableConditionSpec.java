package com.csc.fsg.life.tools.xgen2.model;

import java.util.*;


/**
   Table conditions.   A condition that triggers on this field
   based on a value of a field in a table.
**/
public class TableConditionSpec
	extends AbstractFieldConditionSpec
{
	
	private ValueSet m_condAllowableValues;	
	private TableAccessSpec m_tableAccess;

	/**
	   Creates a condition spec object.
	**/
	public TableConditionSpec(ValueSet values,
							  int       action,
							  String    newValue,
							  String    tableNumber,
							  String    tableField,
							  String 	effectiveDate,
							  ValueSet	condAllowableValues)
	{
		super(values, action, newValue);
		m_tableAccess = new TableAccessSpec(tableNumber,tableField,effectiveDate);
		m_condAllowableValues = condAllowableValues;
	}
	
	public TableAccessSpec getTableAccessSpec()
	{
		return m_tableAccess;
	
	}	
	public ValueSet getCondAllowableValue()
	{
		return m_condAllowableValues;		
	}

}

