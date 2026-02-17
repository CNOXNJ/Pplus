/**************************Modification Log******************************************************/
/* Date 	   	Release/SPR No. 	UserId		Comments										*/
/************************************************************************************************/
/* 08-25-05		Cyberlife/P+ Phase 1	DJN		created											*/
/************************************************************************************************/

package com.csc.fsg.life.webapp.pplus.webservice;




public class CyberLifeCoverage extends Object
{
	private String coveragePlanCode = "";
	private String coveragePlanName = "";
	private String lifeCovStatus = "";
	private String paymentAmount = "";
	private String coverageTargetPremium = "";
	private String coverageKey = "";	

	public CyberLifeCoverage()
	{
		
	}
	

	public String getCoveragePlanCode()
	{
		return coveragePlanCode;
	}

	public String getCoveragePlanName()
	{
		return coveragePlanName;
	}

	public String getPaymentAmount()
	{
		return paymentAmount;
	}

	public String getCoverageTargetPremium()
	{
		return coverageTargetPremium;
	}
	
	public String getCoverageKey()
	{
		return coverageKey;
	}	
	/**
	 * @return
	 */
	public String getLifeCovStatus() {
		return lifeCovStatus;
	}

	/**
	 * @param string
	 */
	public void setCoverageKey(String string) {
		coverageKey = string;
	}

	/**
	 * @param string
	 */
	public void setCoveragePlanCode(String string) {
		coveragePlanCode = string;
	}

	/**
	 * @param string
	 */
	public void setCoveragePlanName(String string) {
		coveragePlanName = string;
	}

	/**
	 * @param string
	 */
	public void setCoverageTargetPremium(String string) {
		coverageTargetPremium = string;
	}

	/**
	 * @param string
	 */
	public void setLifeCovStatus(String string) {
		lifeCovStatus = string;
	}

	/**
	 * @param string
	 */
	public void setPaymentAmount(String string) {
		paymentAmount = string;
	}

}