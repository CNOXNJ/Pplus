package com.csc.fsg.life.tools.xgen2.model;


import java.lang.reflect.*;
import java.util.*;

import com.csc.fsg.life.common.util.ObjectFieldRef;


/**
   Class for conditions that trigger of a vlue in a context object.
**/
public class ObjectEventCondBase
	extends EventCond
{

	/**
	   The field on the object this condition
	   uses.
	**/
	protected ObjectFieldRef m_objectFieldRef;


	/** Used for debugging. **/
	protected static final boolean DEBUG = false;
	
	/**
	   Creates a new ObjectEventCondBase object.
	 **/
	public ObjectEventCondBase(ObjectFieldRef objectFieldRef,
							   String value,
							   int    type,
							   String message)
	{
		super(value, type, message);
		m_objectFieldRef = objectFieldRef;
	}


	/**
	   Checks a condition to see if it matches.
	**/
	public boolean checkCondition(EventCondParam param)
	{
		throw new IllegalAccessError(
		  "checkCondition() should be implemented and used only by a sub-class of ObjectEventCondBase");
		// Stubbed out here for complie, should be implemented in
		// derived class.
	}
	
	/**
	   Return the object reference object.
	 **/
	public ObjectFieldRef getObjectFieldRef()
	{
		return m_objectFieldRef;
	}


	/**
	 **/
	public String toString()
	{
		return super.toString() +
			" object-ref: " + m_objectFieldRef;
	}

	/**
	   Creates an XML String of this object.
	**/
	public String toXML()
	{
		StringBuffer buf = new StringBuffer(89);
		buf.append("  <object");
		
		Map attrs = new HashMap();		
		attrs.put("field", m_objectFieldRef.getObjectFieldName());		
		attrs.put("value", getValue().toString());
		attrs.put("class", m_objectFieldRef.getObjectFieldClass());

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

