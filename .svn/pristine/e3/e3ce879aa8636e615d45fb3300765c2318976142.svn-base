
package com.csc.fsg.life.pw.web.actions.rcm.beans;

import javax.sql.DataSource;



public class ExternalAuditBean {

	private static ExternalAuditBean extAuditBean = null;
	private String envPrefix = null; 
	private String schema = null;
	private DataSource dataSource = null;
	private int viewLimit = 50000;
	
    
	private ExternalAuditBean() {
		extAuditBean = this;
	}
	
	public static ExternalAuditBean getInstance() {
		return extAuditBean;
	}

	public DataSource getDataSource() {
		return dataSource;
	}
	public void setDataSource(DataSource dataSource) {
		this.dataSource = dataSource;
	}
	public String getEnvPrefix() {
		return envPrefix;
	}
	public void setEnvPrefix(String envPrefix) {
		this.envPrefix = envPrefix;
	}
	public String getSchema() {
		return schema;
	}
	public void setSchema(String schema) {
		this.schema = schema;
	}
	public int getViewLimit() {
		return viewLimit;
	}
	public void setViewLimit(int viewLimit) {
		this.viewLimit = viewLimit;
	}
}
