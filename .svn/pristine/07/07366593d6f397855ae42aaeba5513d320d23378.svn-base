package com.csc.fsg.life.tools.database.model;

import java.util.*;


public class ColumnDescriptor
{
	private String name = "";

	private String typeOverride = null;
	private String typeHandler = null;
	private boolean rightJustified = false;
	private boolean upperCase = false;
	
	// Known special types.
	public static final String DECIMAL_DATE = "DECIMAL_DATE";
	
	
	public ColumnDescriptor(String n)
	{
		name = n;
	}

	public String getName() { return name; }

	/**
	   A type override overrides the Java type for this column.
	**/
	public boolean hasTypeOverride()
	{
		return ((typeOverride != null) && (typeOverride.trim().length() > 0));
	}
	public void setTypeOverride(String t) { typeOverride = t; }
	public String getTypeOverride() { return typeOverride; }
	

	/**
	   A type handler converts the database value into the JAva type.  Normal
	   conversions don't need one, but special conversions like DECIMAL->Date
	   do.
	**/
	public boolean hasTypeHandler()
	{
		return ((typeHandler != null) && (typeHandler.trim().length() > 0));
	}

	public void setTypeHandler(String th) { typeHandler = th; }
	public String getTypeHandler() { return typeHandler; }

	public void setRightJustified(boolean val) { rightJustified = val; }
	public boolean isRightJustified() { return rightJustified; }

	public void setUpperCase(boolean val) { upperCase = val; }
	public boolean isUpperCase() { return upperCase; }
	
	public String toString()
	{
		StringBuffer buf = new StringBuffer();
		buf.append("name: ");
		buf.append(name);
		buf.append(" typeHandler: ");
		buf.append(typeHandler);
		buf.append(" rightJustified: ");
		buf.append(rightJustified);
		buf.append(" upperCase: ");
		buf.append(upperCase);
		return buf.toString();
	}
}
