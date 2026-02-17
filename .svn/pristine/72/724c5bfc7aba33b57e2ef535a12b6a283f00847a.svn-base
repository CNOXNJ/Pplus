package com.csc.fsg.life.tools.xgen2.model;

import com.csc.fsg.life.tools.xgen2.parser.TableEventVisitor;
import java.util.*;

import com.csc.fsg.life.common.util.ObjectFieldRef;


/**
   A group object condition.
**/
public class GroupObjectConditionSpec
	extends AbstractGroupConditionSpec
{

	/**
	   Field on the object that the condition affects.
	**/
	private ObjectFieldRef m_objectFieldRef;


	/**
	   Creates a Group object condition spec object.
	**/
	public GroupObjectConditionSpec(ValueSet 		values,
							   		int     		action,
							   		ObjectFieldRef  objectFieldRef)
	{
		super(values, action);
		m_objectFieldRef = objectFieldRef;
	}

	public ObjectFieldRef getObjectFieldRef()
	{
		return m_objectFieldRef;
	}


}

