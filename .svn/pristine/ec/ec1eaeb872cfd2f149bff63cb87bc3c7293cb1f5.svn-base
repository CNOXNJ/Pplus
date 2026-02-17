/*
 * Modifications: Technical Enhancement ENH#884
 */
package com.csc.fsg.life.om;

import java.util.*;

import com.csc.fsg.life.xg.db.EnvironmentFactory;

/**
 * @author mgandham
 */
public class OMConfigBean {

	public static final String OM_BEAN = "OMConfigBean";
	private String debugLevel = "1";

	// XMINDX KEYS DEFAULTS
	private String companyCode = "*";
	private String masterId = "*";
	private String productCode = "*";
	private String statCompany = "*";
	private String planCode = "*";
	private String trxCode = "*";
	private String xmlProcessInd = "R";
	private String trxErrorInd = "";

	private String timeStamp = "*";

	// POLLING DEFAULTS
	private String pollStartDelay = "10";
	private String pollSleepTime = "900";
	private String pollUnits = "sec";

	// DATABASE
	private String environment = null;
	private String hostCode = "EBCDIC"; // DEFAULT

	// Maps config
	private Map<String, Map<String, MapConfigBean>> events = null;

	// 
	public boolean omStart = false;
	public boolean currentlyRunning = false;

	public String getCompanyCode() {
		return companyCode;
	}

	public void setCompanyCode(String companyCode) {
		this.companyCode = companyCode;
	}

	public int getDebugLevel() {
		return Integer.parseInt(debugLevel);
	}

	public void setDebugLevel(String debugLevel) {
		this.debugLevel = debugLevel;
	}

	public String getMasterId() {
		return masterId;
	}

	public void setMasterId(String masterId) {
		this.masterId = masterId;
	}

	public String getPlanCode() {
		return planCode;
	}

	public void setPlanCode(String planCode) {
		this.planCode = planCode;
	}

	public int getPollSleepTimeInMillis() {
		return getTimeInMillis(pollSleepTime);
	}

	public String getPollSleepTime() {
		return pollSleepTime;
	}

	public void setPollSleepTime(String pollSleepTime) {
		this.pollSleepTime = pollSleepTime;
	}

	public String getPollStartDelay() {
		return pollStartDelay;
	}

	public int getPollStartDelayInMillis() {
		return getTimeInMillis(pollStartDelay);
	}

	public void setPollStartDelay(String pollStartDelay) {
		this.pollStartDelay = pollStartDelay;
	}

	public String getPollUnits() {
		return pollUnits;
	}

	public void setPollUnits(String pollUnits) {
		this.pollUnits = pollUnits;
	}

	public String getProductCode() {
		return productCode;
	}

	public void setProductCode(String productCode) {
		this.productCode = productCode;
	}

	public String getStatCompany() {
		return statCompany;
	}

	public void setStatCompany(String statCompany) {
		this.statCompany = statCompany;
	}

	public String getTrxCode() {
		return trxCode;
	}

	public void setTrxCode(String trxCode) {
		this.trxCode = trxCode;
	}

	public String getTrxErrorInd() {
		return trxErrorInd;
	}

	public void setTrxErrorInd(String trxErrorInd) {
		this.trxErrorInd = trxErrorInd;
	}

	public String getXmlProcessInd() {
		return xmlProcessInd;
	}

	public void setXmlProcessInd(String xmlProcessInd) {
		this.xmlProcessInd = xmlProcessInd;
	}

	private int getTimeInMillis(String timeStr) {
		int time = Integer.parseInt(timeStr);
		if ("sec".equalsIgnoreCase(pollUnits)) {
			return (time * 1000);
		} else if ("min".equalsIgnoreCase(pollUnits)) {
			return (time * 1000 * 60);
		} else if ("hr".equalsIgnoreCase(pollUnits)) {
			return (time * 1000 * 60 * 60);
		}
		return time;
	}

	public String getEnvironment() {
		return environment;
	}

	public void setEnvironment(String environment) {
		this.environment = environment;
	}

	public String getTimeStamp() {
		return timeStamp;
	}

	public void setTimeStamp(String timeStamp) {
		this.timeStamp = timeStamp;
	}

	public String getHostCode() {
		return hostCode;
	}

	public void setHostCode(String hostCode) {
		this.hostCode = hostCode;
	}

	public Map<String, Map<String, MapConfigBean>> getEvents() {
		return events;
	}

	public void setEvents(Map<String, Map<String, MapConfigBean>> events) {
		this.events = events;
	}

	public boolean isOmStart() {
		return omStart;
	}

	public void setOmStart(boolean omStart) {
		this.omStart = omStart;
	}

	public String currentStatus() {
		return currentlyRunning ? "RUNNING" : "STOPPED";
	}

	public void setCurrentlyRunning(boolean currentlyRunning) {
		this.currentlyRunning = currentlyRunning;
	}

	public static OMConfigBean getBean() {
		OMConfigBean omConfigBean = (OMConfigBean) EnvironmentFactory.getAppContext().getBean(
				OM_BEAN);
		return omConfigBean;
	}
}
