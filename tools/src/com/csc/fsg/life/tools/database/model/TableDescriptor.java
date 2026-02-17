package com.csc.fsg.life.tools.database.model;

import java.util.*;
import com.csc.fsg.life.tools.copybook.utility.TemplateUtility;


/**
   Holds meta data about a table used in
   generating the SQLMap, DAO, etc.
**/
public class TableDescriptor
{
	private String tableName;
	private String packageName;
	private String customInterfaceName; 

	private boolean genInsert = false;
	private boolean genUpdate = false;
	private boolean genDelete = false;
	private boolean genSelectAll = false;

	// Map of column name -> ColumnDescriptor 
	private Map<String, ColumnDescriptor> columnDescriptors = new HashMap<String, ColumnDescriptor>();


	public TableDescriptor(String name)
	{
		tableName = name;		
	}

	public String getName() { return tableName; }


	/** Generate insert access. **/
	public void setGenInsert(boolean val) { genInsert = val; }
	public boolean isGenInsert() { return genInsert; }

    /** Generate update access. **/
	public void setGenUpdate(boolean val) { genUpdate = val; }
	public boolean isGenUpdate() { return genUpdate; }
	
    /** Generate delete access. **/
	public void setGenDelete(boolean val) { genDelete = val; }
	public boolean isGenDelete() { return genDelete; }
	
	/** Generate select all access for this table. **/
	public void setGenSelectAll(boolean val) { genSelectAll = val; }
	public boolean isGenSelectAll() { return genSelectAll; }


	public void addColumnDescriptor(ColumnDescriptor cd)
	{
		columnDescriptors.put(cd.getName(), cd);
	}

	public ColumnDescriptor getColumnDescriptor(String name)
	{
		return columnDescriptors.get(name);
	}

	public boolean hasColumnDescriptor(String name)
	{
		return (getColumnDescriptor(name) != null);
	}

	/**
	 * @return Returns the packageName.
	 */
	public String getPackageName() {
		return packageName;
	}

	/**
	 * @param packageName The packageName to set.
	 */
	public void setPackageName(String packageName) {
		this.packageName = packageName;
	}

	public String getCustomInterfaceName() {
		return customInterfaceName;
	}

	public void setCustomInterfaceName(String customInterfaceName) {
		this.customInterfaceName = customInterfaceName;
	}
	
	public boolean isCustomInterface()
	{		
		return (getCustomInterfaceName() != null && getCustomInterfaceName().trim().length() > 0);
	}

	/**
	   Returns the interface name for an interface created for this table.
	**/
	public String getInterfaceName()
	{
		return TemplateUtility.capitalizeFirstChar(getName().toLowerCase() + "Model");
	}

	/**
	   Returns the class name for a Data Transfer class created for this table.
	**/
	public String getImplClassName()
	{
		return TemplateUtility.capitalizeFirstChar(getName().toLowerCase() + "ModelImpl");
	}

}
