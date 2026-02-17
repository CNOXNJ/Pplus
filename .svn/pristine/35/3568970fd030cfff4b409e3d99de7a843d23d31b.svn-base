package com.csc.fsg.life.webapp.avm.common;

import javax.sql.DataSource;

import com.csc.fsg.life.webapp.avm.summarybar.AvmSummary;
import com.csc.fsg.life.webapp.common.BaseSessionData;

public class AvmSessionData extends BaseSessionData {

	public static final String SESSION_KEY = "AVMSessionData_SessionKey";
	private boolean debug = true;
	private boolean allowBaseChg = true;
	private String pageSecurity = "I";
	private String setupSecurity = "I";
	private String policySecurity = "I";
	private String userId = null;
	private String envName = null;
	private String region = null;
	private String lastURL = null;
	private String schema = null;
	private String tables = null;
	private String file = null;
	private AVMApplData aVMApplData = null;
	private DataSource dataSource;
    
    // data object for summarybar
    private AvmSummary summary = null;

	// Constructor
	public AvmSessionData() {
		aVMApplData = new AVMApplData();
	}

	public boolean isDebug() {
		return debug;
	}

	public boolean getAllowBaseChg() {
		return allowBaseChg;
	}

	public String getPageSecurity() {
		return pageSecurity;
	}

	public String getSetupSecurity() {
		return setupSecurity;
	}

	// implement base abstract...
	protected String getSessionKey() {
		return SESSION_KEY;
	}

	public String getUserId() {
		return userId;
	}

	public String getEnvName() {
		return envName;
	}

	public String getRegion() {
		return region;
	}

	public String getLastURL() {
		return lastURL;
	}

	public String getSchema() {
		return schema;
	}

	public String getTables() {
		return tables;
	}

	public String getFile() {
		return file;
	}

	public AVMApplData getAVMApplData() {
		return aVMApplData;
	}

	public void setPageSecurity(String inPageSecurity) {
		pageSecurity = inPageSecurity;
	}

	public void setSetupSecurity(String inSetupSecurity) {
		setupSecurity = inSetupSecurity;
	}

	public void setUserId(String in) {
		userId = in;
	}

	public void setEnvName(String in) {
		envName = in;
	}

	public void setRegion(String in) {
		region = in;
	}

	public void setLastURL(String in) {
		lastURL = in;
	}

	public void setSchema(String in) {
		schema = in;
	}

	public void setTables(String in) {
		tables = in;
	}

	public void setFile(String in) {
		file = in;
	}

	public void setAVMApplData(AVMApplData in) {
		aVMApplData = in;
	}

	/**
	 * Clears any current AVM Appl Data.
	 */
	public void clearCurrentAVMApplData() {
		aVMApplData = new AVMApplData();
	}

	public DataSource getCurrentDataSource() {
		return dataSource;
	}

	public void setCurrentDataSource(DataSource dataSource) {
		this.dataSource = dataSource;
	}

	public String getPolicySecurity() {
		return policySecurity;
	}

	public void setPolicySecurity(String policySecurity) {
		this.policySecurity = policySecurity;
	}

	public boolean isLoggedIn() {
		return (getUserContext().getUserId() != null);
	}

    public AvmSummary getSummary()
    {
        return summary;
    }

    public void setSummary(AvmSummary summary)
    {
        this.summary = summary;
    }
}