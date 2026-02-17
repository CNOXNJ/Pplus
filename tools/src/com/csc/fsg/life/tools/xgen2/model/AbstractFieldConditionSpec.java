package com.csc.fsg.life.tools.xgen2.model;

import java.util.StringTokenizer;

public class AbstractFieldConditionSpec 
    extends AbstractConditionSpec {	
	
	private String m_newValue;
    
	public AbstractFieldConditionSpec(ValueSet values,
									  int	   action,
									  String   newValue)
	{
		super(values, action);
		m_newValue = newValue;
	}
	
	public String getNewValue()
	{
		return m_newValue;
	}

	public String getFilterValues()
	{
		if ((m_newValue == null) || (m_newValue.length() == 0))
			return "";

		StringBuffer buf = new StringBuffer();
		StringTokenizer tok = new StringTokenizer(m_newValue, ",");
		while(tok.hasMoreTokens())
		{
			// Get the next token, only trim whitespace if there is something
			// other than whitespace.
			String nextTok = tok.nextToken();
			if (nextTok.trim().length() != 0)
				nextTok = nextTok.trim();

			buf.append("\"" + nextTok + "\"");
			if (tok.hasMoreTokens())
				buf.append(", ");
		}
		return buf.toString();
	}

	/**
	   Return the new value, use a single space if it is an empty string.
	**/
	public String getSpaceNewValue()
	{
		if ((m_newValue == null) || (m_newValue.length() == 0))
			return " ";
		else
			return m_newValue;
	}
	
	public ValueSet getCondAllowableValue()
	{
		return null;		
	}
}
