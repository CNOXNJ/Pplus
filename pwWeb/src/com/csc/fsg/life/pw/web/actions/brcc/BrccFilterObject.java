package com.csc.fsg.life.pw.web.actions.brcc;

public class BrccFilterObject {

	private String environment;

	private String table_id;

	private String filter_name;

	private String filter_type;

	private String ddlName;

	public String getDdlName() {
		return ddlName;
	}

	public String getEnvironment() {
		return environment;
	}

	public String getFilter_name() {
		return filter_name;
	}

	public String getFilter_type() {
		return filter_type;
	}

	public String getTable_id() {
		return table_id;
	}

	public void setDdlName(String string) {
		ddlName = string;
	}

	public void setEnvironment(String string) {
		environment = string;
	}

	public void setFilter_name(String string) {
		filter_name = string;
	}

	public void setFilter_type(String string) {
		filter_type = string;
	}

	public void setTable_id(String string) {
		table_id = string;
	}

}
