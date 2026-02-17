package com.csc.fsg.life.tools.xgen2.model;

import com.csc.fsg.life.common.util.ObjectFieldRef;


/**
 *  This class represents a Object Default Value
 */
public class ObjectDefaultValueSpec
	extends DefaultValueSpec
{
	
	private ObjectFieldRef m_objectFieldRef;
	
	public ObjectDefaultValueSpec(ObjectFieldRef objectFieldRef)
	{
		m_objectFieldRef = objectFieldRef;
	}
	
	public ObjectFieldRef getObjectFieldRef()
	{
		return m_objectFieldRef;		
	}	

}

