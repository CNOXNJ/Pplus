package com.csc.fsg.life.pw.web.config;

import java.util.*;


public class TableConstraintsBean {

	private Map constraints;
	
	private List tablesList;
	
	private static TableConstraintsBean tableConstraintsBean = null;
    
	private TableConstraintsBean() {
		tableConstraintsBean = this;
	}
	
	public static TableConstraintsBean getInstance() {
		if (tableConstraintsBean==null)
			tableConstraintsBean = new TableConstraintsBean();
		return tableConstraintsBean;
	}
	
	public Map getConstraints(){ 
		return constraints ;
	}
	
	public void setConstraints(Map cons){ 
		constraints = cons;
	}

	public List getTablesList() {
		return tablesList;
	}
	
	public void setTablesList(List tablesList) {
		this.tablesList = tablesList;
	}
}
