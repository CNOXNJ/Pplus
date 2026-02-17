package com.csc.fsg.life.pw.common.stream;

/* Modifications: ENH992 */
// ENH992 - added class

/**
 * Bean for unregistered subsets
 */
public class UnregisteredSubsetBean {
	private String tableDDLName = "";
	private String tableName = "";
	private String tableSubset = "";
	private boolean hasChildren = false;

	public String getTableDDLName() {
		return tableDDLName;
	}

	public void setTableDDLName(String tableDDLName) {
		this.tableDDLName = tableDDLName;
	}

	public String getTableSubset() {
		return tableSubset;
	}

	public void setTableSubset(String tableSubset) {
		this.tableSubset = tableSubset;
	}

	public String getTableName() {
		return tableName;
	}

	public void setTableName(String tableName) {
		this.tableName = tableName;
	}
	
	public boolean getHasChildren() {
		return hasChildren;
	}
	
	public void setHasChildren(boolean hasChildren) {
		this.hasChildren = hasChildren;
	}
}
