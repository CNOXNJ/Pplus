package com.csc.fsg.life.common.util;


/**
   Simple class that represents a reference to a
   field in a a class.
**/
public class ObjectFieldRef
{
	
	private String m_objectFieldName = "";
	private String m_objectFieldClass = "";

	/**
	   Creates an ObjectFieldRef. 
	**/
	public ObjectFieldRef(String objectFieldName,String objectFieldClass)
	{
		m_objectFieldName 	= objectFieldName;
		m_objectFieldClass 	= objectFieldClass;		
	}

	/**
	   The object field.
	   @return the field name.
	**/
	public String getObjectFieldName()
	{
		return m_objectFieldName;
	}
	
	/**
	   Returns the bean getter name for this object field ref.
	**/
	public String getObjectFieldGetter()
	{
		String name = m_objectFieldName;
		name = Character.toUpperCase(name.charAt(0)) + name.substring(1);
		return "get" + name;
	}

	/**
	   The class the field refernce is on.
	   @return the class name.
	**/
	public String getObjectFieldClass()
	{
		return m_objectFieldClass;
	}

	public String toString()
	{
		return m_objectFieldClass + "." + m_objectFieldName;
	}

	/**
	 **/
	public int hashCode()
	{
		return (m_objectFieldClass + m_objectFieldName).hashCode();
	}

	/**
	 **/
	public boolean equals(Object obj)
	{
		// null check
		if (obj == null)
			return false;
		
		if (obj instanceof ObjectFieldRef)
		{
			ObjectFieldRef obj2 = (ObjectFieldRef)obj;
			if (m_objectFieldClass.equals(obj2.getObjectFieldClass()) &&
				m_objectFieldName.equals(obj2.getObjectFieldName()))
				return true;
		}
		return false;
	}
}

