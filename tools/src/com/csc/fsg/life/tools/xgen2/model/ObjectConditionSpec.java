package com.csc.fsg.life.tools.xgen2.model;


import java.util.*;

import com.csc.fsg.life.common.util.ObjectFieldRef;

/**
   Object conditions.   A condition that triggers on this field
   based on a value of a field on the object.
**/
public class ObjectConditionSpec
	extends AbstractFieldConditionSpec
{
	/**
	   Field on the object that the condition affects.
	**/
	private ObjectFieldRef m_objectFieldRef;
	private ValueSet m_condAllowableValue;

	/**
	   Creates a condition spec object.
	**/
	public ObjectConditionSpec(ValueSet 		values,
							   int       		action,
							   String    		newValue,
							   ObjectFieldRef   objectFieldRef,
							   ValueSet	 		allowableValue)
	{
		super(values, action, newValue);
		
		m_objectFieldRef 		= objectFieldRef;
		m_condAllowableValue 	= allowableValue;
	}
	
	public ObjectFieldRef getObjectFieldRef()
	{		
		return m_objectFieldRef;		
	}	
	
	public ValueSet getCondAllowableValue()
	{
		return m_condAllowableValue;		
	}
}

