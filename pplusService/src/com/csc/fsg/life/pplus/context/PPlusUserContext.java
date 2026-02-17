package com.csc.fsg.life.pplus.context;

import java.io.Serializable;

import com.csc.fsg.life.common.util.ApplicationContextUtils;
import com.csc.fsg.life.context.UserContext;
import com.csc.fsg.life.pplus.arch.bo.Agency;
import com.csc.fsg.life.pplus.arch.bo.Producer;
import com.csc.fsg.life.pplus.policy.bo.PolicyCommission;
import com.csc.fsg.life.pplus.producer.bo.AgentTemplate;
import com.csc.fsg.life.security.BaseSecurityManager;

/**
 **/
public class PPlusUserContext
	extends UserContext
	implements Serializable
{
	// Context information - Current search state
	private Producer currentProducer;
	private PolicyCommission currentPolicyComm;
	private Agency currentAgency;
	private AgentTemplate currentAgentTemplate;
	private int mode;
	private String typeOfSearch;
	private String type;
	private String licenseStateCode;
	private String taxId;

	private boolean allAlphaSearchPerformed 					=false;
	private boolean IndividualAlphaSearchPerformed 				=false;
	private boolean OfficeAlphaSearchPerformed 					=false;
	private boolean CorporateAlphaSearchPerformed 				=false;
	
	private boolean producerChangeFromPending_ErrorEvent		=false;
	private boolean repositionFromPending_ErrorEvent			=false;
	private boolean adjustmentFromPending_ErrorEvent			=false;
	private boolean producerReplacementFromPending_ErrorEvent	=false;
	private boolean policyAdvancesFromPending_ErrorEvent		=false;
	private boolean hierarchyReplacementFromPending_ErrorEvent	=false;
	private boolean depositsFromPending_ErrorEvent				=false;
	private boolean massOfficeFromPending_ErrorEvent			=false;
	private boolean idChangeFromPending_ErrorEvent				=false;
	private boolean prodAdjFromPending_ErrorEvent				=false;
	private boolean massSuperiorFromPending_ErrorEvent			=false;
	private boolean producerCorrectionFromPending_ErrorEvent	=false;
	private boolean mailingFromPending_ErrorEvent				=false;
	
	/** 
	 * <em>userData</em> can be used to store any serializable object
	 * in this instance of <code>PPlusUserContext</code>.  This can
	 * be useful in a situation, where passing information between pages
	 * by binding it to HTTP request is not feasible.
	 */
	private Serializable userData;

	private String defaultCompanyCode = null;
	
	public static final int    MODE_POLICY      	= 0;
	public static final int	   MODE_PRODUCER		= 1;
	public static final int	   MODE_OFFICE			= 2;
	public static final int	   MODE_TAX				= 3;
	public static final int	   MODE_TEMPLATE		= 4;
	public static final int	   MODE_PRODUCER_ADD	= 5;
	public static final int	   MODE_TEMPLATE_ADD	= 6;
	public static final int    MODE_GENERAL     	= 7;
	public static final int    MODE_MISC        	= 8;
	public static final int    MODE_CASE_ADD 		= 9;
	public static final int    MODE_OFFICE_ADD 		= 10;
	public static final int    MODE_CASE			= 11;
	public static final int    MODE_PRECALC_HISTORY	= 12;

	public boolean isLoggedIn() { return (getUserId() != null); }
	
	public int getMode() { return mode;}
	public void setMode(int m) { mode = m;}
	
	public Producer getCurrentProducer() { return currentProducer; }
	public void setCurrentProducer(Producer d) { currentProducer = d; }
	public boolean hasCurrentProducer() { return (currentProducer != null); }
	
	public PolicyCommission getCurrentPolicy() { return currentPolicyComm; }
	public void setCurrentPolicy(PolicyCommission d) { currentPolicyComm = d; }
	public boolean hasCurrentPolicy() { return (currentPolicyComm != null); }

	public Agency getCurrentAgency() { return currentAgency; }
	public void setCurrentAgency(Agency d) { currentAgency = d; }
	public boolean hasCurrentAgency() { return (currentAgency!= null); }
	
	public AgentTemplate getCurrentAgentTemplate() { return currentAgentTemplate; }
	public void setCurrentAgentTemplate(AgentTemplate d) { currentAgentTemplate = d; }
	public boolean hasCurrentAgentTemplate() { return (currentAgentTemplate != null); }

	public  String getTypeOfSearch() { return typeOfSearch; }
	public  void setTypeOfSearch(String d) { typeOfSearch = d; }
	public  boolean hasTypeOfSearch() { return (typeOfSearch != null); }

	public  String getType() {return type; }
	public  void setType(String type) {this.type = type;}
	public  boolean hasType() { return (type!= null); }
	
	public  String getLicenseStateCode() { return licenseStateCode; }
	public  void setLicenseStateCode(String d) { licenseStateCode = d; }
	public  boolean hasLicenseStateCode() { return (licenseStateCode != null); }

	/**
	   Clears any current state information other than login information
	   for the context.
	**/
	public void clearContext()
	{
		currentProducer = null;
		currentPolicyComm = null;
		currentAgency = null;
		currentAgentTemplate = null;
		userData = null;
		
		//default mode so that general banner shows with company code
		setMode(MODE_GENERAL);
		
		//set alphaSearch as false.
		setIndividualAlphaSearchPerformed(false);
		setOfficeAlphaSearchPerformed(false);
		setCorporateAlphaSearchPerformed(false);
		setAllAlphaSearchPerformed(false);
	}
	
	/**
	   Dump details about user context.
	**/
	public String toString()
	{
		StringBuffer buf = new StringBuffer();
		buf.append(super.toString());
		buf.append("\n   userId: ");
		buf.append(getUserId());
		buf.append(" hasCurrentProducer: ");
		buf.append(hasCurrentProducer());
		return buf.toString();
	}

	public  String getTaxId() {
		return taxId;
	}

	public  void setTaxId(String taxId) {
		this.taxId = taxId;
	}
	
	/**
	 * @return Current value of the property <em>userData</em>.
	 */
	public Serializable getUserData()
	{
		return userData;
	}

	/**
	 * @param userData
	 *        New value of the property <em>userData</em>.
	 */
	public void setUserData(Serializable userData)
	{
		this.userData = userData;
	}
	
	public String getDefaultCompanyCode() 
	{
        return defaultCompanyCode;
    }
	
    public void setDefaultCompanyCode(String defaultCompanyCode) 
    {
		this.defaultCompanyCode = defaultCompanyCode;
    }	
    	
    public BaseSecurityManager getSecurityManager() {
    	BaseSecurityManager baseSecurityManager = (BaseSecurityManager)ApplicationContextUtils.getBean("pplusSecurityManager");
		return baseSecurityManager;
	}

	/**
	 * @return the currentPolicyComm
	 */
	public PolicyCommission getCurrentPolicyComm() {
		return currentPolicyComm;
	}

	/**
	 * @param currentPolicyComm the currentPolicyComm to set
	 */
	public void setCurrentPolicyComm(PolicyCommission currentPolicyComm) {
		this.currentPolicyComm = currentPolicyComm;
	}

	/**
	 * @return the producerChangeFromPending_ErrorEvent
	 */
	public boolean isProducerChangeFromPending_ErrorEvent() {
		return producerChangeFromPending_ErrorEvent;
	}

	/**
	 * @param producerChangeFromPending_ErrorEvent the producerChangeFromPending_ErrorEvent to set
	 */
	public void setProducerChangeFromPending_ErrorEvent(
			boolean producerChangeFromPending_ErrorEvent) {
		this.producerChangeFromPending_ErrorEvent = producerChangeFromPending_ErrorEvent;
	}

	/**
	 * @return the repositionFromPending_ErrorEvent
	 */
	public boolean isRepositionFromPending_ErrorEvent() {
		return repositionFromPending_ErrorEvent;
	}

	/**
	 * @param repositionFromPending_ErrorEvent the repositionFromPending_ErrorEvent to set
	 */
	public void setRepositionFromPending_ErrorEvent(
			boolean repositionFromPending_ErrorEvent) {
		this.repositionFromPending_ErrorEvent = repositionFromPending_ErrorEvent;
	}

	/**
	 * @return the adjustmentFromPending_ErrorEvent
	 */
	public boolean isAdjustmentFromPending_ErrorEvent() {
		return adjustmentFromPending_ErrorEvent;
	}

	/**
	 * @param adjustmentFromPending_ErrorEvent the adjustmentFromPending_ErrorEvent to set
	 */
	public void setAdjustmentFromPending_ErrorEvent(
			boolean adjustmentFromPending_ErrorEvent) {
		this.adjustmentFromPending_ErrorEvent = adjustmentFromPending_ErrorEvent;
	}

	/**
	 * @return the producerReplacementFromPending_ErrorEvent
	 */
	public boolean isProducerReplacementFromPending_ErrorEvent() {
		return producerReplacementFromPending_ErrorEvent;
	}

	/**
	 * @param producerReplacementFromPending_ErrorEvent the producerReplacementFromPending_ErrorEvent to set
	 */
	public void setProducerReplacementFromPending_ErrorEvent(
			boolean producerReplacementFromPending_ErrorEvent) {
		this.producerReplacementFromPending_ErrorEvent = producerReplacementFromPending_ErrorEvent;
	}

	/**
	 * @return the policyAdvancesFromPending_ErrorEvent
	 */
	public boolean isPolicyAdvancesFromPending_ErrorEvent() {
		return policyAdvancesFromPending_ErrorEvent;
	}

	/**
	 * @param policyAdvancesFromPending_ErrorEvent the policyAdvancesFromPending_ErrorEvent to set
	 */
	public void setPolicyAdvancesFromPending_ErrorEvent(
			boolean policyAdvancesFromPending_ErrorEvent) {
		this.policyAdvancesFromPending_ErrorEvent = policyAdvancesFromPending_ErrorEvent;
	}

	/**
	 * @return the hierarchyReplacementFromPending_ErrorEvent
	 */
	public boolean isHierarchyReplacementFromPending_ErrorEvent() {
		return hierarchyReplacementFromPending_ErrorEvent;
	}

	/**
	 * @param hierarchyReplacementFromPending_ErrorEvent the hierarchyReplacementFromPending_ErrorEvent to set
	 */
	public void setHierarchyReplacementFromPending_ErrorEvent(
			boolean hierarchyReplacementFromPending_ErrorEvent) {
		this.hierarchyReplacementFromPending_ErrorEvent = hierarchyReplacementFromPending_ErrorEvent;
	}

	/**
	 * @return the depositsFromPending_ErrorEvent
	 */
	public boolean isDepositsFromPending_ErrorEvent() {
		return depositsFromPending_ErrorEvent;
	}

	/**
	 * @param depositsFromPending_ErrorEvent the depositsFromPending_ErrorEvent to set
	 */
	public void setDepositsFromPending_ErrorEvent(
			boolean depositsFromPending_ErrorEvent) {
		this.depositsFromPending_ErrorEvent = depositsFromPending_ErrorEvent;
	}

	/**
	 * @return the massOfficeFromPending_ErrorEvent
	 */
	public boolean isMassOfficeFromPending_ErrorEvent() {
		return massOfficeFromPending_ErrorEvent;
	}

	/**
	 * @param massOfficeFromPending_ErrorEvent the massOfficeFromPending_ErrorEvent to set
	 */
	public void setMassOfficeFromPending_ErrorEvent(
			boolean massOfficeFromPending_ErrorEvent) {
		this.massOfficeFromPending_ErrorEvent = massOfficeFromPending_ErrorEvent;
	}

	/**
	 * @return the idChangeFromPending_ErrorEvent
	 */
	public boolean isIdChangeFromPending_ErrorEvent() {
		return idChangeFromPending_ErrorEvent;
	}

	/**
	 * @param idChangeFromPending_ErrorEvent the idChangeFromPending_ErrorEvent to set
	 */
	public void setIdChangeFromPending_ErrorEvent(
			boolean idChangeFromPending_ErrorEvent) {
		this.idChangeFromPending_ErrorEvent = idChangeFromPending_ErrorEvent;
	}

	/**
	 * @return the prodAdjFromPending_ErrorEvent
	 */
	public boolean isProdAdjFromPending_ErrorEvent() {
		return prodAdjFromPending_ErrorEvent;
	}

	/**
	 * @param prodAdjFromPending_ErrorEvent the prodAdjFromPending_ErrorEvent to set
	 */
	public void setProdAdjFromPending_ErrorEvent(
			boolean prodAdjFromPending_ErrorEvent) {
		this.prodAdjFromPending_ErrorEvent = prodAdjFromPending_ErrorEvent;
	}

	/**
	 * @return the massSuperiorFromPending_ErrorEvent
	 */
	public boolean isMassSuperiorFromPending_ErrorEvent() {
		return massSuperiorFromPending_ErrorEvent;
	}

	/**
	 * @param massSuperiorFromPending_ErrorEvent the massSuperiorFromPending_ErrorEvent to set
	 */
	public void setMassSuperiorFromPending_ErrorEvent(
			boolean massSuperiorFromPending_ErrorEvent) {
		this.massSuperiorFromPending_ErrorEvent = massSuperiorFromPending_ErrorEvent;
	}

	/**
	 * @return the producerCorrectionFromPending_ErrorEvent
	 */
	public boolean isProducerCorrectionFromPending_ErrorEvent() {
		return producerCorrectionFromPending_ErrorEvent;
	}

	/**
	 * @param producerCorrectionFromPending_ErrorEvent the producerCorrectionFromPending_ErrorEvent to set
	 */
	public void setProducerCorrectionFromPending_ErrorEvent(
			boolean producerCorrectionFromPending_ErrorEvent) {
		this.producerCorrectionFromPending_ErrorEvent = producerCorrectionFromPending_ErrorEvent;
	}

	/**
	 * @return the mailingFromPending_ErrorEvent
	 */
	public boolean isMailingFromPending_ErrorEvent() {
		return mailingFromPending_ErrorEvent;
	}

	/**
	 * @param mailingFromPending_ErrorEvent the mailingFromPending_ErrorEvent to set
	 */
	public void setMailingFromPending_ErrorEvent(
			boolean mailingFromPending_ErrorEvent) {
		this.mailingFromPending_ErrorEvent = mailingFromPending_ErrorEvent;
	}

	/**
	 * @return the allAlphaSearchPerformed
	 */
	public boolean isAllAlphaSearchPerformed() {
		return allAlphaSearchPerformed;
	}

	/**
	 * @param allAlphaSearchPerformed the allAlphaSearchPerformed to set
	 */
	public void setAllAlphaSearchPerformed(boolean allAlphaSearchPerformed) {
		this.allAlphaSearchPerformed = allAlphaSearchPerformed;
	}

	/**
	 * @return the individualAlphaSearchPerformed
	 */
	public boolean isIndividualAlphaSearchPerformed() {
		return IndividualAlphaSearchPerformed;
	}

	/**
	 * @param individualAlphaSearchPerformed the individualAlphaSearchPerformed to set
	 */
	public void setIndividualAlphaSearchPerformed(
			boolean individualAlphaSearchPerformed) {
		IndividualAlphaSearchPerformed = individualAlphaSearchPerformed;
	}

	/**
	 * @return the officeAlphaSearchPerformed
	 */
	public boolean isOfficeAlphaSearchPerformed() {
		return OfficeAlphaSearchPerformed;
	}

	/**
	 * @param officeAlphaSearchPerformed the officeAlphaSearchPerformed to set
	 */
	public void setOfficeAlphaSearchPerformed(boolean officeAlphaSearchPerformed) {
		OfficeAlphaSearchPerformed = officeAlphaSearchPerformed;
	}

	/**
	 * @return the corporateAlphaSearchPerformed
	 */
	public boolean isCorporateAlphaSearchPerformed() {
		return CorporateAlphaSearchPerformed;
	}

	/**
	 * @param corporateAlphaSearchPerformed the corporateAlphaSearchPerformed to set
	 */
	public void setCorporateAlphaSearchPerformed(
			boolean corporateAlphaSearchPerformed) {
		CorporateAlphaSearchPerformed = corporateAlphaSearchPerformed;
	}
}