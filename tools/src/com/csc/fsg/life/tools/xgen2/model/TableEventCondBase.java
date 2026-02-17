// $HEADER$
package com.csc.fsg.life.tools.xgen2.model;

import java.util.*;
import java.lang.reflect.*;




/**
   Class for conditions that trigger of a vlue in a business rule.
**/
public class TableEventCondBase
	extends EventCond
{

	/** Table, Table Field, and effective date. **/
	protected TableRef m_table = null;
	
	/** Used for debugging. **/
	protected static final boolean DEBUG = false;

	
	/**
	   Creates a new TableEventCondBase object.
	 **/
	public TableEventCondBase(TableRef tableRef,
							  String   value,
							  int      type,
							  String   message)
	{
		super(value, type, message);
		m_table = tableRef;
	}
	

	/**
	   Checks a condition to see if it matches.
	**/
	public boolean checkCondition(EventCondParam param)
	{
		throw new IllegalAccessError(
		  "checkCondition() should be implemented and used only by a sub-class of TableEventCondBase");
		// Stubbed out here for complie, should be implemented in
		// derived class.
	}
	
	
	/**
	   Returns the table reference object.
	   @return the table reference object.
	**/
	public TableRef getTableRef() { return m_table; }

	
	/**
	 **/
	public String toString()
	{
		return super.toString() +
			" table-ref: " + m_table.toString();
	}

	/**
	   Creates an XML String of this object.
	**/
	public String toXML()
	{
		StringBuffer buf = new StringBuffer(89);
		buf.append("  <table");
		
		Map attrs = new HashMap();
		attrs.put("number", m_table.getNumber());
		attrs.put("field", m_table.getField());
		attrs.put("effective.date",m_table.getEffectiveDateStr());  
		attrs.put("value", getValue().toString());

		Set entries = attrs.entrySet();
		for(Iterator itt = entries.iterator(); itt.hasNext();)
		{
			Map.Entry n = (Map.Entry)itt.next();
			String key = (String)n.getKey();
			String value = (String)n.getValue();
			buf.append(" ");
			buf.append(key);
			buf.append("=\"");
			buf.append(value);
			buf.append("\"");
		}

		buf.append(" />\n");
		return buf.toString() + super.toXML();
	}
	
}
