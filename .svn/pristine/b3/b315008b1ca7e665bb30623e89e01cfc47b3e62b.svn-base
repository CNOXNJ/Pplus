package com.csc.fsg.life.webapp.pplus.producer;

import javax.faces.component.UIComponent;
import javax.faces.component.UIInput;
import javax.faces.context.FacesContext;
import javax.faces.event.ValueChangeEvent;

import org.springframework.dao.DataAccessException;

import com.csc.fsg.life.biz.bo.BusinessObjectException;
import com.csc.fsg.life.biz.exception.BusinessException;
import com.csc.fsg.life.biz.service.ServiceManagerException;
import com.csc.fsg.life.biz.service.ServiceParam;
import com.csc.fsg.life.dao.dataaccessor.DAOUtils;
import com.csc.fsg.life.pplus.arch.bo.Agency;
import com.csc.fsg.life.pplus.arch.bo.AgencyModel;
import com.csc.fsg.life.pplus.arch.bo.IdChange;
import com.csc.fsg.life.pplus.arch.bo.InquiryRequest;
import com.csc.fsg.life.pplus.arch.bo.PendingEventsInq;
import com.csc.fsg.life.pplus.arch.bo.PendingEventsInqDcIndexLine;
import com.csc.fsg.life.pplus.arch.bo.Producer;
import com.csc.fsg.life.pplus.arch.service.ClassicSearchService;
import com.csc.fsg.life.pplus.arch.service.DetailedSearchService;
import com.csc.fsg.life.pplus.arch.service.ProducerTemplateAddInitService;
import com.csc.fsg.life.pplus.context.PPlusUserContext;
import com.csc.fsg.life.pplus.policy.bo.PolicyCommission;
import com.csc.fsg.life.pplus.producer.bo.AgentPersonal;
import com.csc.fsg.life.webapp.pplus.common.PPlusSessionData;
import com.csc.fsg.life.webapp.sliders.QuickTabBackingBean;
import com.csc.fsg.life.webapp.util.FacesErrorUtil;
import com.csc.fsg.life.webapp.util.FacesUtils;
import com.ibatis.common.jdbc.exception.NestedSQLException;

/**
 * Basic backing bean for the PendingEvents event.
 */
public class PendingEventsCustomBackingBean extends PendingEventsBackingBean {
	private FacesErrorUtil errorUtil = null;
	private QuickTabBackingBean quickTabBackingBean;
	protected Object trxObject;
	private String trxCode;

	private boolean isEventListRefreshScheduled = false;

	/**
	 * @return the trxCode
	 */
	public String getTrxCode() {
		return trxCode;
	}

	/**
	 * @param trxCode
	 *            the trxCode to set
	 */
	public void setTrxCode(String trxCode) {
		this.trxCode = trxCode;
	}

	public QuickTabBackingBean getQuickTabBackingBean() {
		return quickTabBackingBean;
	}

	public Object getTrxObject() {
		return trxObject;
	}

	public void setQuickTabBackingBean(QuickTabBackingBean qt) {
		quickTabBackingBean = qt;
	}

	public void setTrxObject(Object obj) {
		trxObject = obj;
	}

	/**
	 * Constructor
	 */
	public PendingEventsCustomBackingBean() {
		errorUtil = new FacesErrorUtil(
				"com.csc.fsg.life.webapp.pplus.producer.PendingEventsCustom");
	}

	public void init() throws BusinessException {
		if (isInitialized()) {
			trackPageHistory();
			if (isEventListRefreshScheduled)
				refreshEventList();
			return;
		}
		
		PPlusUserContext context = (PPlusUserContext) getUserContext();
		String savedPolicyNbr = null;
		String savedAgent = null;
		
		/*This is to check if the pending icon has been clicked after a Policy has been searched for
		 * which will search for the policy if it has pending events otherwise a unfilled screen is returned
		 * */
		if(context.getCurrentPolicy() != null)
		{
		  if (context.getCurrentPolicy().getTrxPendingInd().equalsIgnoreCase("Y"))
			
			savedPolicyNbr = context.getCurrentPolicy().getPolicyNumber();
		}
		
		if(context.getCurrentProducer() != null)
		{
		  if (context.getCurrentProducer().getTrxPendingInd() != null && context.getCurrentProducer().getTrxPendingInd().equalsIgnoreCase("OL"))
			
			savedAgent = context.getCurrentProducer().getProducerId();
		}

		/*
		 * To avoid rendering of unwanted Summary Bar, clear context.
		 * 
		 * This must happen before a call to super.init(), during which a
		 * snapshot of context state is taken, in order to allow it to be
		 * restored when the user navigates from an event detail page directly
		 * back to Pending Events.
		 */
		context.clearContext();

		super.init();
        
		//There is a policy with pending events, set the fields
		if (savedPolicyNbr !=null)
         {
			setAgentId("");
			setAgentProfile("");
            setMasterId(savedPolicyNbr);
            setOriginatorCode("");
            setEffectiveDate(null);
            setDcTrx("**");
            processSearch();
            return;
	     }
		
		if (savedAgent !=null)
        {
			setAgentId(savedAgent);
			setAgentProfile("");
           setMasterId("");
           setOriginatorCode("");
           setEffectiveDate(null);
           setDcTrx("**");
           processSearch();
           return;
	     }
		
	pendingEventsInq = (PendingEventsInq) getBean("pendingEventsInq");
	}

	public void PendingEventsSearchOptionChanged(ValueChangeEvent event) {
		PPlusUserContext pplusContext = (PPlusUserContext) getUserContext();

		UIComponent component = event.getComponent();

		if (component instanceof UIInput) {
			UIInput input = (UIInput) component;
			input.updateModel(FacesContext.getCurrentInstance());
		}

		if (event.getNewValue().equals("A")) {
			try {
				InquiryRequest inquiryRequest = (InquiryRequest) getBean("inquiryRequest");
				ServiceParam param = buildServiceParam();
				inquiryRequest.init(getUserContext());
				inquiryRequest.setCompanyCode(pplusContext.getCompanyCode());

				pendingEventsInq = (PendingEventsInq) getPendingEventsService()
						.inquire(param, inquiryRequest);
				if (pendingEventsInq != null) {
					if (pendingEventsInq.getMoreOccursIndicator().equals("Y"))
						errorUtil
								.addBundleMessage("search_refinement_required");
				}
			} catch (BusinessException be) {
				be.printStackTrace();
			}
		} else
			pendingEventsInq.getPendingEventsInqDcIndexLine().clear();

		FacesUtils.redirectPage(FacesUtils.getCurrentViewId());
		FacesContext.getCurrentInstance().renderResponse();
	}

	public String processSearch() {
		PPlusUserContext pplusContext = (PPlusUserContext) getUserContext();
		try {
			InquiryRequest inquiryRequest = (InquiryRequest) getBean("inquiryRequest");
			ServiceParam param = buildServiceParam();

			inquiryRequest.init(getUserContext());

			inquiryRequest.setCompanyCode(pplusContext.getCompanyCode());

			if (getAgentId()!=null && getAgentId().trim().length() > 0)
				inquiryRequest.setAgentId(DAOUtils.getJustifiedString(
						getAgentId(), 10));

			if (getAgentProfile()!=null && getAgentProfile().trim().length() > 0)
				inquiryRequest.setAgentProfile(getAgentProfile());

			if (getMasterId()!=null && getMasterId().trim().length() > 0)
				inquiryRequest.setPplusPolNum(DAOUtils.getJustifiedString(
						getMasterId(), 15));

			if (getOriginatorCode()!=null && getOriginatorCode().trim().length() > 0)
				inquiryRequest.setOriginatorCode(getOriginatorCode());

			if (getEffectiveDate()!=null && getEffectiveDate() != null)
				inquiryRequest.setEffectiveDate(getEffectiveDate());

			if (getDcTrx()!=null && getDcTrx().trim().length() > 0
					&& !(getDcTrx().equalsIgnoreCase("**")))
				inquiryRequest.setDcTrx(getDcTrx());

			pendingEventsInq = (PendingEventsInq) getPendingEventsService()
					.inquire(param, inquiryRequest);
			if (pendingEventsInq != null) {
				if (pendingEventsInq.getMoreOccursIndicator().equals("Y"))
					errorUtil.addBundleMessage("search_refinement_required");
			}

			// setting the index of first row to 0
			pendingEventsInqDcIndexLineDataClearSelectedPage();
		} catch (BusinessException be) {
			be.printStackTrace();
			pendingEventsInq.getPendingEventsInqDcIndexLine().clear();
		}

		return FacesUtils.getCurrentViewId();
	}

	public void pendingEventsInqDcIndexLineSelectedRowChanged(
			ValueChangeEvent event) {
		UIComponent component = event.getComponent();

		if (component instanceof UIInput) {
			UIInput input = (UIInput) component;
			input.updateModel(FacesContext.getCurrentInstance());
		}
		
		PendingEventsInqDcIndexLine selectedObj = getPendingEventsInqDcIndexLineSelectedObject(); 
		
		if (selectedObj != null) {
/* SHK 09/26/2011 121786
			if (selectedObj.getDeletedRevisedInd().equalsIgnoreCase("D")) {
				FacesUtils.addErrorMessage(errorUtil.getMessage("deleted_trx"));
				FacesUtils.redirectPage(FacesUtils.getCurrentViewId());
				FacesContext.getCurrentInstance().renderResponse();
				return;
			}else if(selectedObj.getDeletedRevisedInd().equalsIgnoreCase("R")) {
				FacesUtils.addErrorMessage(errorUtil.getMessage("revised_trx"));
				FacesUtils.redirectPage(FacesUtils.getCurrentViewId());
				FacesContext.getCurrentInstance().renderResponse();
				return;
			}
SHK 09/26/2011 121786 */
			trxCode = selectedObj.getTrxCode();

			// Reconstructing the Trx Business Object from PendingEvent
			// Transactions.
			setTrxObject(reterieveTrxFromPendingEvents(selectedObj));

			// Forwarding Control to the respective Business page.
			FacesContext.getCurrentInstance().getApplication()
			.getNavigationHandler().handleNavigation(
							FacesContext.getCurrentInstance(), null,
							actionForward());
			FacesContext.getCurrentInstance().renderResponse();
		}

		FacesUtils.redirectPage(FacesUtils.getCurrentViewId());
	}

	private String actionForward() {
		// cpw
		if (trxCode.equalsIgnoreCase("Cpw")) {
			/** Set The Context */
			setPolicyContext();
			((PPlusUserContext)getUserContext()).setProducerChangeFromPending_ErrorEvent(true);
			
			/** Manage The Navigation Look & Feel */

			/** Render The Page */
			return "ProducerChange";
		}
		// cpr
		/* else */if (trxCode.equalsIgnoreCase("Cpr")) {
			/** Set The Context */
			setPolicyContext();
			((PPlusUserContext)getUserContext()).setRepositionFromPending_ErrorEvent(true);
			
			/** Render The Page */
			return "REPOSITION";
		}
		// cpk
		else if (trxCode.equalsIgnoreCase("Cpk")) {
			/** Set The Context */
			setPolicyContext();
			((PPlusUserContext)getUserContext()).setAdjustmentFromPending_ErrorEvent(true);

			/** Render The Page */
			return "ADJUSTMENT";
		}
		// cph
		else if (trxCode.equalsIgnoreCase("Cph")) {
			/** Set The Context */
			setPolicyContext();
			((PPlusUserContext)getUserContext()).setProducerReplacementFromPending_ErrorEvent(true);

			/** Render The Page */
			return "ProducerReplacement";
		}
		// //cpd
		// else if ( trxCode.equalsIgnoreCase("Cpd") )
		// {
		// /** Set The Context */
		// setPolicyContext();
		//			
		// FacesContext.getCurrentInstance().getApplication().getNavigationHandler().handleNavigation(FacesContext.getCurrentInstance(),null,"ProducerChange");
		// FacesContext.getCurrentInstance().renderResponse();
		//			
		// }
		// //cpd
		else if (trxCode.equalsIgnoreCase("Cpd")) {
			/** Set The Context */
			setPolicyContext();
			((PPlusUserContext)getUserContext()).setPolicyAdvancesFromPending_ErrorEvent(true);

			/** Render The Page */
			return "ADVANCESPOL";
		}
		// chr
		else if (trxCode.equalsIgnoreCase("Chr")) {
			/** Set The Context */
			setPolicyContext();
			((PPlusUserContext)getUserContext()).setHierarchyReplacementFromPending_ErrorEvent(true);

			/** Render The Page */
			return "HierarchyReplacement";
		}
		// cpe
		// else if ( trxCode.equalsIgnoreCase("Cpe") )
		// {
		// /** Set The Context */
		// setPolicyContext();
		//			
		// FacesContext.getCurrentInstance().getApplication().getNavigationHandler().handleNavigation(FacesContext.getCurrentInstance(),null,"GENERAL");
		// FacesContext.getCurrentInstance().renderResponse();
		//			
		// }
		// Ma & Na
		else if (trxCode.equalsIgnoreCase("Ma")
// SHK 09/05/2012 130083
				|| trxCode.equalsIgnoreCase("Nd")
				|| trxCode.equalsIgnoreCase("Ra")
// SHK 09/05/2012 130083
				|| trxCode.equalsIgnoreCase("Na")) {
			/** Set The Context */
			setPolicyContext();
			((PPlusUserContext)getUserContext()).setDepositsFromPending_ErrorEvent(true);

			/** Render The Page */
			return "DEPOSITS";
		}
		// cpm ** No context settings needed.
		else if (trxCode.equalsIgnoreCase("Cpm")) {
	    	PPlusSessionData sessionData = (PPlusSessionData)getSessionData();
	    	sessionData.initGeneral();
			((PPlusUserContext)getUserContext()).setMassOfficeFromPending_ErrorEvent(true);
			
			return "mass_office";
		}
		// if(for all producer pages)
		// ckca, ckcb, ckcc, ckcd
		else if (trxCode.equalsIgnoreCase("Ckca")
				|| trxCode.equalsIgnoreCase("Ckcb")
				|| trxCode.equalsIgnoreCase("Ckcc")
				|| trxCode.equalsIgnoreCase("Ckcd")) {
			initIdChange(trxCode);
			((PPlusUserContext)getUserContext()).setIdChangeFromPending_ErrorEvent(true);
			
			return "IdChange";
		}
		// caj, cai, cajx
		else if (trxCode.equalsIgnoreCase("Caj")
				|| trxCode.equalsIgnoreCase("Cai")
				|| trxCode.equalsIgnoreCase("cajx")) {
			setProducerContext();
			((PPlusUserContext)getUserContext()).setProdAdjFromPending_ErrorEvent(true);
			
			return "PRODADJUSTMENT";
		}
		// csm
		else if (trxCode.equalsIgnoreCase("Csm")) {

			PPlusSessionData sessionData = (PPlusSessionData)getSessionData();
	    	sessionData.initGeneral();
			((PPlusUserContext)getUserContext()).setMassSuperiorFromPending_ErrorEvent(true);
			
			return "MassSuperiorProducerChange";
		}
		// Ea
		else if ((trxCode.equalsIgnoreCase("Ea"))
				|| (trxCode.equalsIgnoreCase("gs"))
				|| (trxCode.equalsIgnoreCase("Ngs"))
				|| (trxCode.equalsIgnoreCase("Nea"))
				|| (trxCode.equalsIgnoreCase("gr"))
				|| (trxCode.equalsIgnoreCase("Er"))) {
			PPlusSessionData sessionData = (PPlusSessionData)getSessionData();
	    	sessionData.initGeneral();
			((PPlusUserContext)getUserContext()).setProducerCorrectionFromPending_ErrorEvent(true);
			((PPlusUserContext) getUserContext()).setMode(PPlusUserContext.MODE_MISC);
			
			return "PRODUCER_CORRECTION";
		}
		// Cla
		else if (trxCode.equalsIgnoreCase("Cla")) {
			PPlusSessionData sessionData = (PPlusSessionData)getSessionData();
	    	sessionData.initGeneral();
			((PPlusUserContext)getUserContext()).setMailingFromPending_ErrorEvent(true);

			return "mailings";
		}

		return "PendingEvents";
	}

	private Object reterieveTrxFromPendingEvents(PendingEventsInqDcIndexLine pendingEventsInqDcIndexLine) {
		Object obj = null;
		if (pendingEventsInqDcIndexLine != null) {
			try {
				InquiryRequest inquiryRequest = (InquiryRequest) getBean("inquiryRequest");
				ServiceParam param = buildServiceParam();
				inquiryRequest.setRecordType("D");
				inquiryRequest
						.setCompanyCode(getUserContext().getCompanyCode());
				inquiryRequest.setPplusPolNum(DAOUtils.getJustifiedString(
						pendingEventsInqDcIndexLine.getPolicyNumber().trim(),
						15));
				inquiryRequest.setAgentId(DAOUtils.getJustifiedString(
						pendingEventsInqDcIndexLine.getAgentId(), 10));
				inquiryRequest.setAgentProfile(pendingEventsInqDcIndexLine
						.getAgentProfile());
				inquiryRequest.setDcTrx(pendingEventsInqDcIndexLine
						.getTrxCode());
				inquiryRequest.setOrigEffectiveDate(pendingEventsInqDcIndexLine
						.getEffectiveDate());

				if (pendingEventsInqDcIndexLine.getDateProcessed() != null)
					inquiryRequest.setFetchDate(pendingEventsInqDcIndexLine
							.getDateProcessed());

				inquiryRequest.setFetchTime(pendingEventsInqDcIndexLine
						.getTimeProcessed());
				inquiryRequest.setGroupProcessInd(pendingEventsInqDcIndexLine
						.getGroupProcInd());

				obj = getPendingEventsService().inquiryTrxArea(param,
						inquiryRequest);
			} catch (BusinessObjectException businessObjectException) {
				FacesUtils
						.addErrorMessage(businessObjectException.getMessage());
				saveMessages();
			} catch (ServiceManagerException serviceManagerException) {
				FacesUtils
						.addErrorMessage(serviceManagerException.getMessage());
				saveMessages();
			} catch (BusinessException businessException) {
				FacesUtils.addErrorMessage(businessException.getMessage());
				saveMessages();
			}

		}

		return obj;
	}

	private void setProducerContext() {
		ServiceParam param = buildServiceParam();

		String agentId = getPendingEventsInqDcIndexLineSelectedObject()
				.getAgentId();

		// DO the actual search.
		Producer requestData = (Producer) getBean("producer");
		requestData.setCompanyCode(getUserContext().getCompanyCode());
		requestData.setProducerId(agentId);
		Producer newProducer = ((DetailedSearchService) getService("detailedSearchService"))
				.findProducer(param, requestData);

		// Deal with null producer.
		if (newProducer == null) {
			FacesUtils.addErrorMessage(agentId+" "+errorUtil.getMessage("no_agt"));
			return;
		}

		// Add producer to user context and set MODE
		PPlusSessionData sessionData = (PPlusSessionData) getSessionData();
		sessionData.initProducer(newProducer);

		// If the Producer slider isn't the currently open one, then open it.
		String activeTab = quickTabBackingBean.getActiveTab();
		if ((activeTab == null) || (activeTab.trim().length() == 0))
			quickTabBackingBean.setActiveTab("ProducerSlider");

	}

	private void setPolicyContext() {
		PPlusUserContext pplusContext = (PPlusUserContext) getUserContext();
		String companyCode = pplusContext.getCompanyCode();
		String policyId = getPendingEventsInqDcIndexLineSelectedObject()
				.getPolicyNumber();

		ServiceParam param = buildServiceParam();
		System.out.println("Policy Id: " + policyId);

		// DO the actual search.
		try {
			InquiryRequest inquiryRequest = (InquiryRequest) getBean("inquiryRequest");
			inquiryRequest.setCompanyCode(companyCode);
			inquiryRequest.setMasterId(DAOUtils
					.getJustifiedString(policyId, 15));

			PolicyCommission policyComm = (PolicyCommission) ((ClassicSearchService) getService("classicSearchService"))
					.findPolicy(param, inquiryRequest);

			if (policyComm == null) {
				FacesUtils.addErrorMessage(policyId+" "+errorUtil.getMessage("no_policy"));
				return;
			}

			// Add policy to user context and set MODE
			((PPlusUserContext) getUserContext()).setTypeOfSearch("GENERAL");
			PPlusSessionData sessionData = (PPlusSessionData) getSessionData();
			sessionData.initPolicy(policyComm);
		} catch (BusinessObjectException e) {
			FacesUtils.addErrorMessage(e.getMessage());
			saveMessages();
		} catch (ServiceManagerException e) {
			FacesUtils.addErrorMessage(e.getMessage());
			saveMessages();
		} catch (BusinessException e) {
			FacesUtils.addErrorMessage(e.getMessage());
			saveMessages();
		}

		// If the Search slider isn't the currently open one, then open it.
		String activeTab = quickTabBackingBean.getActiveTab();

		if ((activeTab == null) || (activeTab.trim().length() == 0)
				|| !activeTab.equalsIgnoreCase("ClassicSearchSlider"))
			quickTabBackingBean.setActiveTab("ClassicSearchSlider");

	}

	/**
	 * Initialize context to the specified producer or agency according to the
	 * transaction.
	 */
	private void initIdChange(String trxCode) {
		PPlusSessionData sessionData = (PPlusSessionData) getSessionData();
		IdChange idChange = (IdChange) getBean("idChange");
		idChange = (IdChange) reterieveTrxFromPendingEvents(getPendingEventsInqDcIndexLineSelectedObject());

		if (trxCode.equalsIgnoreCase("ckcb")
				|| trxCode.equalsIgnoreCase("ckcc")
				|| trxCode.equalsIgnoreCase("ckcd")) {
			try {
				AgentPersonal agtPrsnl = (AgentPersonal) getBean("agentPersonal");
				Producer producer = (Producer) getBean("producer");
				ProducerTemplateAddInitService agentService = (ProducerTemplateAddInitService) getService("producerTemplateAddInitService");
				InquiryRequest inquiryRequest = (InquiryRequest) getBean("inquiryRequest");
				ServiceParam param = buildServiceParam();
				inquiryRequest.init(getUserContext());
				inquiryRequest.setCompanyCode(idChange.getCompanyCode());
				inquiryRequest.setAgentId(DAOUtils.getJustifiedString(idChange.getAgentId(), 10));
				agtPrsnl = (AgentPersonal) agentService.inquireAgent(param, inquiryRequest);

				producer.setCompanyCode(idChange.getCompanyCode());
				producer.setProducerId(idChange.getAgentId());

				if (agtPrsnl != null) {
					producer.setLegacyId(agtPrsnl.getNationalProdNo());
					producer.setSexCode(agtPrsnl.getSexCode());
					if(agtPrsnl.getSexCode().equalsIgnoreCase("E")){
						producer.setTaxId(agtPrsnl.getCorpTaxNumber());
						producer.setTaxSuffix(agtPrsnl.getCorpTaxSuffix());
						producer.setCorporateName(agtPrsnl.getCorporateName());
					}else{
						producer.setSuffix(agtPrsnl.getNameSuffix());
						producer.setPrefix(agtPrsnl.getNamePrefix());
						producer.setFirstName(agtPrsnl.getFirstName());
						producer.setMiddleName(agtPrsnl.getMiddleName());
						producer.setLastName(agtPrsnl.getLastName());
						producer.setTaxId(agtPrsnl.getTaxNumber());
						producer.setTaxSuffix(agtPrsnl.getTaxSuffix());
					}
					
					idChange.setOldTaxIdNumber19(agtPrsnl.getTaxNumber());
					idChange.setOldTaxIdSuffix(agtPrsnl.getTaxSuffix());
				}
				sessionData.initProducer(producer);
			} catch (BusinessObjectException businessObjectException) {
				FacesUtils.addErrorMessage(businessObjectException.getMessage());
				saveMessages();
			} catch (ServiceManagerException serviceManagerException) {
				FacesUtils.addErrorMessage(serviceManagerException.getMessage());
				saveMessages();
			} catch (BusinessException businessException) {
				FacesUtils.addErrorMessage(businessException.getMessage());
				saveMessages();
			}
		}
		if (trxCode.equalsIgnoreCase("ckca")) {
			Agency agency = (Agency) getBean("agency");

			AgencyModel requestData = (AgencyModel) getBean("agencyModel");
			requestData.setCompanyCode(idChange.getCompanyCode());
			requestData.setAgencyNumber(idChange.getOldAgencyNumber());

			try {
				AgencyModel agencyData = ((ClassicSearchService) getService("classicSearchService"))
						.selectByPrimaryKey(getUserContext(), requestData);

				agency.setCompanyCode(idChange.getCompanyCode());
				agency.setAgencyNumber(idChange.getOldAgencyNumber());
				if (agencyData != null)
					agency.setAgencyName(agencyData.getAgencyName());
				sessionData.initAgency(agency);
			} catch (DataAccessException e) {
				String sqlState = ((NestedSQLException) e.getCause())
						.getSQLState();
				FacesUtils.addErrorMessage(sqlErrorUtil.getMessage(sqlState));
			}

		}
		((PPlusUserContext) getUserContext())
				.setMode(PPlusUserContext.MODE_MISC);
	}

	/**
	 * Indicate that next time this page is to be displayed, the list of events
	 * must be refreshed.
	 */
	public void scheduleEventListRefresh() {
		isEventListRefreshScheduled = true;
	}
	
	/**
	 * Clear the flag used to schedule a refresh, and retrieve updated list of
	 * events.
	 */
	private void refreshEventList() {
		isEventListRefreshScheduled = false;
		pendingEventsInqDcIndexLineDataClearSelectedPage();
		setPendingEventsInqDcIndexLineSelectedRows("");
		processSearch();
	}
}