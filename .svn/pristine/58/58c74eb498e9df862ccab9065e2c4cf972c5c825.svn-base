// $HEADER$
package com.csc.fsg.life.tools.xgen2.model;




/**
   This class represents a single event condition.
   There are two types of event disabling conditions:
   Policy and Table.  Their differences are captured in
   sub-classes.
**/
abstract public class EventCond
{
	/**
	   Type of condition.  Fatal stops navigation to the
	   event, warning only display a warning that they user
	   can choose to ignore.
	**/
	public static final int FATAL = 0;
	/** 
		Warning Type Condition. Warning only display a warning that they user
	   can choose to ignore.
	**/
	public static final int WARNING = 1;

	private int m_type = FATAL;

	/**
	   Condition message.
	**/
	private String m_message = "";

	
	/**
	   The value that causes this condition to fire.
	**/
	private ValueSet m_value = null;


	/**
	   Creates a new Event Condition.
	   @param value The value that triggers the condition.
	   @param type The type (WARNING or FATAL).
	   @param message The message to display.
	**/
	public EventCond(String value, int type, String message)
	{
		m_value = new ValueSet(value);
		m_type = type;
		m_message = message;
	}

	/**
	   Checks a condition to see if it matches.
	**/
	abstract public boolean checkCondition(EventCondParam param);

	
	public String toString()
	{
		return
			" Value: " + m_value +
			" Type: " + getTypeStr() +
			" Message: " + m_message;
	}

	/**
	   Returns the condition type as a string. 
	**/
	public String getTypeStr()
	{ return ((m_type == FATAL) ? "fatal" : "warning"); }
		
	/**
	   Creates an XML String of this object.
	**/
	public String toXML()
	{
		return "  <message type=\"" + getTypeStr() + "\">" +
			m_message + "</message>\n";
	}
	
	
	/**
	   Get the value that triggers this condition.
	   @return the value that triggers this condition.
	**/
	public ValueSet getValue() { return m_value; }

	/**
	   Returns true if this is a fatal message.
	   @return true if this is a fatal message.
	**/
	public boolean isFatal() { return m_type == FATAL; }

	/**
	   Returns the message dispalyed when the condition matches.
	**/
	public String getMessage() { return m_message; }
    
    public boolean isObjectCondition()
    {
        return this instanceof ObjectEventCondBase;
    }
    
    public boolean isTableCondition()
    {
        return this instanceof TableEventCondBase;
    }
	
}
