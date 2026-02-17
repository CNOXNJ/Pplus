package com.csc.fsg.life.webapp.pplus.common;

import com.csc.fsg.life.pplus.arch.bo.Agency;
import com.csc.fsg.life.pplus.arch.bo.Producer;
import com.csc.fsg.life.pplus.context.PPlusUserContext;
import com.csc.fsg.life.pplus.policy.bo.PolicyCommission;
import com.csc.fsg.life.pplus.producer.bo.AgentTemplate;
import com.csc.fsg.life.webapp.common.BaseBackingBean;
import com.csc.fsg.life.webapp.common.BaseSessionData;
import com.csc.fsg.life.webapp.pplus.iconbar.PPlusIconBarState;
import com.csc.fsg.life.webapp.pplus.session.PPlusNavigationHistory;
import com.csc.fsg.life.webapp.pplus.summarybar.PPlusSummaryBar;
import com.csc.fsg.life.webapp.util.FacesUtils;

/**
 * @version $Id: PPlusSessionData.java,v 1.17 2009/06/12 12:25:53 whodges Exp $
 */
public class PPlusSessionData extends BaseSessionData {

    private SummaryBarViewHelper sbvh;
    private PPlusNavigationHistory navigationHistory = null;
    
	public boolean isLoggedIn() {
		return (getUserContext().getUserId() != null);
	}
	
	// Current state of buttons in the icon bar 
	private PPlusIconBarState iconBarState = null;

	/**
	   Initialize context to the specified policy.
	**/
	public void initPolicy(PolicyCommission policyComm)
	{                   
		// Setup new state
		PPlusUserContext userContext = (PPlusUserContext)getUserContext();
		clearSession(userContext);
		userContext.setCurrentPolicy(policyComm);
		userContext.setMode(PPlusUserContext.MODE_POLICY);
		PPlusSummaryBar pplusSummaryBar = new PPlusSummaryBar();
		SummaryBarViewHelper summaryBar = pplusSummaryBar.buildSummaryBar(userContext,policyComm);
		summaryBar.setSummaryMode(SummaryBarViewHelper.MODE_POLICY);        
		setSummaryBarViewHelper(summaryBar);
	}

	private void clearSession(PPlusUserContext userContext) {
		userContext.clearContext();
		FacesUtils.removeSessionAttribute("quickTabValues");
		
		/**
		 * clear out the navigation bean so that tab state is defaulted
		 */
		resetNavigationState();
		
		userContext.setProducerChangeFromPending_ErrorEvent(false);
		userContext.setRepositionFromPending_ErrorEvent(false);
		userContext.setAdjustmentFromPending_ErrorEvent(false);
		userContext.setProducerReplacementFromPending_ErrorEvent(false);
		userContext.setPolicyAdvancesFromPending_ErrorEvent(false);
		userContext.setHierarchyReplacementFromPending_ErrorEvent(false);
		userContext.setDepositsFromPending_ErrorEvent(false);
		userContext.setMassOfficeFromPending_ErrorEvent(false);
		userContext.setIdChangeFromPending_ErrorEvent(false);
		userContext.setProdAdjFromPending_ErrorEvent(false);
		userContext.setMassSuperiorFromPending_ErrorEvent(false);
		userContext.setProducerCorrectionFromPending_ErrorEvent(false);
		userContext.setMailingFromPending_ErrorEvent(false);
	}

	/**
	   Initialize context to the specified Case.
	**/
	public void initCase(PolicyCommission policyComm)
	{                   
		// Setup new state
		PPlusUserContext userContext = (PPlusUserContext)getUserContext();
		clearSession(userContext);
		userContext.setCurrentPolicy(policyComm);
		userContext.setMode(PPlusUserContext.MODE_CASE);
		PPlusSummaryBar pplusSummaryBar = new PPlusSummaryBar();
		SummaryBarViewHelper summaryBar = pplusSummaryBar.buildSummaryBar(userContext,policyComm);
		summaryBar.setSummaryMode(SummaryBarViewHelper.MODE_CASE);        
		setSummaryBarViewHelper(summaryBar);
	}

	/**
	   Initialize context to the specified Policy Information.
	**/
	public void initPreCalcHistory(PolicyCommission policyComm)
	{                   
		// Setup new state
		PPlusUserContext userContext = (PPlusUserContext)getUserContext();
		clearSession(userContext);
		userContext.setCurrentPolicy(policyComm);
		userContext.setCompanyCode(getUserContext().getCompanyCode());
		userContext.setMode(PPlusUserContext.MODE_PRECALC_HISTORY);
		
		PPlusSummaryBar pplusSummaryBar = new PPlusSummaryBar();
		SummaryBarViewHelper summaryBar = pplusSummaryBar.buildSummaryBar(userContext,policyComm);
		summaryBar.setSummaryMode(SummaryBarViewHelper.MODE_PRECALC_HISTORY);        
		setSummaryBarViewHelper(summaryBar);
	}
	
	/**
	   Initialize context to the specified producer.
	**/
	public void initProducer(Producer producer)
	{                   
		// Clear out any current state.
		//clearCurrentSearch();

		// Setup new state
		PPlusUserContext userContext = (PPlusUserContext)getUserContext();
		clearSession(userContext);
		userContext.setCurrentProducer(producer);
		userContext.setMode(PPlusUserContext.MODE_PRODUCER);

		PPlusSummaryBar pplusSummaryBar = new PPlusSummaryBar();
		SummaryBarViewHelper summaryBar = pplusSummaryBar.buildSummaryBar(userContext,producer);
		summaryBar.setSummaryMode(SummaryBarViewHelper.MODE_PRODUCER);        
		setSummaryBarViewHelper(summaryBar);
	}
	
	/**
	   Initialize context to a general state for showing Company Code.
	**/
	public void initGeneral()
	{                   
		// Clear out any current state.
		//clearCurrentSearch();

		// Setup new state
		PPlusUserContext userContext = (PPlusUserContext)getUserContext();
		clearSession(userContext);
		userContext.setMode(PPlusUserContext.MODE_GENERAL);

		PPlusSummaryBar pplusSummaryBar = new PPlusSummaryBar();
		SummaryBarViewHelper summaryBar = pplusSummaryBar.buildSummaryBar(userContext);
		summaryBar.setSummaryMode(SummaryBarViewHelper.MODE_GENERAL);        
		setSummaryBarViewHelper(summaryBar);
	}	
	
    public SummaryBarViewHelper getSummaryBarViewHelper() { return sbvh; }
    public void setSummaryBarViewHelper( SummaryBarViewHelper inSbvh ) { sbvh = inSbvh; }

	public void initAgency(Agency agency) {
		
		// Setup new state
		PPlusUserContext userContext = (PPlusUserContext)getUserContext();
		clearSession(userContext);
		userContext.setCurrentAgency(agency);
		userContext.setMode(PPlusUserContext.MODE_OFFICE);

		PPlusSummaryBar pplusSummaryBar = new PPlusSummaryBar();
		SummaryBarViewHelper summaryBar = pplusSummaryBar.buildSummaryBar(userContext,agency);
		summaryBar.setSummaryMode(SummaryBarViewHelper.MODE_OFFICE);        
		setSummaryBarViewHelper(summaryBar);
	}
	
	/**
	   Initialize context to the specified template.
	**/
	public void initTemplate(AgentTemplate agentTemplate)
	{                   
		// Setup new state
		PPlusUserContext userContext = (PPlusUserContext)getUserContext();
		clearSession(userContext);
		userContext.setCurrentAgentTemplate(agentTemplate);
		userContext.setMode(PPlusUserContext.MODE_TEMPLATE);

		PPlusSummaryBar pplusSummaryBar = new PPlusSummaryBar();
		SummaryBarViewHelper summaryBar = pplusSummaryBar.buildSummaryBar(userContext,agentTemplate);
		summaryBar.setSummaryMode(SummaryBarViewHelper.MODE_TEMPLATE);        
		setSummaryBarViewHelper(summaryBar);
	}

	/**
	   Initialize context to the specified producer.
	**/
	public void initTax(Producer producer)
	{                   
		// Setup new state
		PPlusUserContext userContext = (PPlusUserContext)getUserContext();
		clearSession(userContext);
		userContext.setCurrentProducer(producer);
		userContext.setMode(PPlusUserContext.MODE_TAX);

		PPlusSummaryBar pplusSummaryBar = new PPlusSummaryBar();
		SummaryBarViewHelper summaryBar = pplusSummaryBar.buildSummaryBar(userContext,producer);
		summaryBar.setSummaryMode(SummaryBarViewHelper.MODE_TAX);        
		setSummaryBarViewHelper(summaryBar);
	}
	
	/**
	 * @return Current value of the property <em>navigationHistory</em>.
	 */
	public PPlusNavigationHistory getNavigationHistory()
	{
		return navigationHistory;
	}

	/**
	 * @param navigationHistory 
	 *        New value of the property <em>navigationHistory</em>.
	 */
	public void setNavigationHistory(PPlusNavigationHistory navigationHistory)
	{
		navigationHistory.setSessionData(this);
		this.navigationHistory = navigationHistory;
	}
	
	/**
	 * Get the iconbar state.
	 * @return the iconbar state.
	 * @see setIconBarState
	 */
	public PPlusIconBarState getIconBarState()
	{
		return iconBarState;
	}

	
	/**
	 * Set the iconbar state.
	 * @param iconBarState the new iconbar state.
	 * @see getIconBarState
	 */
	public void setIconBarState(PPlusIconBarState iconBarState)
	{
		this.iconBarState = iconBarState;
	}
	
    /**
     * Reset the state of the navigation items.
     */
    private void resetNavigationState()
    {
        FacesUtils.resetManagedBean("NavigationBackingBean");
    }	
}