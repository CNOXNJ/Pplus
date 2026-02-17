package com.csc.fsg.life.webapp.pplus.producer;

import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.logging.*;

import javax.faces.component.UIComponent;
import javax.faces.component.UIInput;
import javax.faces.context.FacesContext;
import javax.faces.event.ValueChangeEvent;

import com.csc.fsg.life.biz.bo.BusinessObjectException;
import com.csc.fsg.life.biz.exception.BusinessException;
import com.csc.fsg.life.biz.service.ServiceManagerException;
import com.csc.fsg.life.biz.service.ServiceParam;
import com.csc.fsg.life.dao.dataaccessor.DAOUtils;
import com.csc.fsg.life.pplus.arch.bo.Agency;
import com.csc.fsg.life.pplus.arch.bo.AgencyModel;
import com.csc.fsg.life.pplus.arch.bo.ErrorEvent;
import com.csc.fsg.life.pplus.arch.bo.ErrorEventReverrIndexLine;
import com.csc.fsg.life.pplus.arch.bo.IdChange;
import com.csc.fsg.life.pplus.arch.bo.InquiryRequest;
import com.csc.fsg.life.pplus.arch.bo.Producer;
import com.csc.fsg.life.pplus.arch.bo.RtrxModel;
import com.csc.fsg.life.pplus.arch.service.ClassicSearchService;
import com.csc.fsg.life.pplus.arch.service.DetailedSearchService;
import com.csc.fsg.life.pplus.arch.service.PendingEventsService;
import com.csc.fsg.life.pplus.arch.service.ProducerTemplateAddInitService;
import com.csc.fsg.life.pplus.context.PPlusUserContext;
import com.csc.fsg.life.pplus.policy.bo.PolicyCommission;
import com.csc.fsg.life.pplus.producer.bo.AgentPersonal;
import com.csc.fsg.life.security.SecurityException;
import com.csc.fsg.life.webapp.pplus.common.PPlusSessionData;
import com.csc.fsg.life.webapp.sliders.QuickTabBackingBean;
import com.csc.fsg.life.webapp.util.FacesErrorUtil;
import com.csc.fsg.life.webapp.util.FacesUtils;

public class ErrorEventsCustomBackingBean 
	extends ErrorEventsBackingBean
{
	private static final Logger log = Logger.getLogger(ErrorEventsCustomBackingBean.class.getName());
	private FacesErrorUtil errorUtil = null;
	
	private QuickTabBackingBean quickTabBackingBean;
	protected Object trxObject;

	public QuickTabBackingBean getQuickTabBackingBean() { return quickTabBackingBean; }
	public Object getTrxObject() { return trxObject; }
	
	public void setQuickTabBackingBean(QuickTabBackingBean qt) { quickTabBackingBean = qt; }
	public void setTrxObject(Object obj) { trxObject = obj; }
	
	List <ErrorEventReverrIndexLine> errorEventsTemp;
	List <ErrorEventReverrIndexLine> primaryErrorEvents;
	private String trxCode;
	
	private boolean isEventListRefreshScheduled = false;
	
	/**
	 * Constructor
	 */
	public ErrorEventsCustomBackingBean()
	{
		errorUtil = new FacesErrorUtil("com.csc.fsg.life.webapp.pplus.producer.ErrorEventsCustom");
	}
	
	public void init() throws BusinessException
	{
		if (isInitialized())
		{
			trackPageHistory();
			if (isEventListRefreshScheduled)
				refreshEventList();
			return;
		}
		
		/*
		 * To avoid rendering of unwanted Summary Bar, clear context.
		 * This must happen before a call to super.init(), during which a snapshot
		 * of context state is taken, in order to allow it to be restored when 
		 * the user navigates from an event detail page directly back to 
		 * Pending Events.
		 */
		((PPlusUserContext) getUserContext()).clearContext();
		
		super.init();
		errorEvent = (ErrorEvent)getBean("errorEvent");
		setChkBox(true);
	}
	
	public void PendingEventsSearchOptionChanged(ValueChangeEvent event)
	{
		UIComponent component = event.getComponent();
		
		if(component instanceof UIInput) {
			UIInput input = (UIInput)component;
			input.updateModel(FacesContext.getCurrentInstance());
		}
		
		if(event.getNewValue().equals("A"))
		{
			try
			{	
				resetValues();
				InquiryRequest inquiryRequest = (InquiryRequest)getBean("inquiryRequest");
				ServiceParam param = buildServiceParam();
				inquiryRequest.init(getUserContext());
				inquiryRequest.setCompanyCode(((PPlusUserContext) getUserContext()).getCompanyCode());
				
				errorEvent = (ErrorEvent) getErrorEventsService().inquire(param, inquiryRequest);
				if(errorEvent!=null){
					processConversions();
					if (errorEvent.getMoreOccursIndicator().equals("Y"))
						errorUtil.addBundleMessage("search_refinement_required");
				}
			}
			catch(BusinessException be)
			{
				be.printStackTrace();
			}
		}
		else{
			errorEvent.getErrorEventReverrIndexLine().clear();
			if(errorEventsTemp!=null)
				errorEventsTemp.clear();
			if(primaryErrorEvents!=null)
				primaryErrorEvents.clear();
		}
		// SHK
		this.scheduleEventListRefresh();
		// SHK
		FacesContext.getCurrentInstance().getApplication().getNavigationHandler().handleNavigation(FacesContext.getCurrentInstance(),null,"ErrorEvents");

		FacesContext.getCurrentInstance().renderResponse();
	}
	
	private void resetValues() {
		setAccountId("");
		setOriginatorCode("");
		setProducerId("");
		setErrorCd("");
		setEventType("**");
		setNumberOfDays(0L);
		setStartDate(null);
		setEndDate(null);
		setTypeOfDate(null);
	}
	
	public String processSearch()
	{
		
		try
		{
			if(validate().equalsIgnoreCase("success")){
				
			InquiryRequest inquiryRequest = (InquiryRequest)getBean("inquiryRequest");
			ServiceParam param = buildServiceParam();
			
			inquiryRequest.init(getUserContext());
			
			inquiryRequest.setCompanyCode(getUserContext().getCompanyCode());
			
			if(getErrorCd().trim().length() > 0)
				inquiryRequest.setErrorCode(getErrorCd());
			
			if(getAccountId().trim().length() > 0)
				inquiryRequest.setPplusPolNum(DAOUtils.getJustifiedString(getAccountId(), 15));
			
			if(getProducerId().trim().length() > 0)
				inquiryRequest.setAgentId(DAOUtils.getJustifiedString(getProducerId(),10));
			
			if(getOriginatorCode().trim().length() > 0)
				inquiryRequest.setOriginatorCode(getOriginatorCode());
// SHK
			if(getEventType() != null)
// SHK
			if(getEventType().trim().length() > 0 && !(getEventType().equalsIgnoreCase("**")))
				inquiryRequest.setDcTrx(getEventType());
			
			inquiryRequest.setMoreIndicator("N");
			inquiryRequest.setPreviousIndicator("N");
			
			if(getTypeOfDate()!=null){
				if(getTypeOfDate().equalsIgnoreCase("D")){
					inquiryRequest.setFunctionType("P");
					java.util.Calendar cal = java.util.Calendar.getInstance();
					cal.add(java.util.Calendar.DATE, - getNumberOfDays().intValue());
					java.util.Date adjustedDate = cal.getTime();
					java.util.Date today = new Date();
					inquiryRequest.setStartDate(adjustedDate);
					inquiryRequest.setEndDate(today);
					
				}else if(getTypeOfDate().equalsIgnoreCase("E")){
					inquiryRequest.setFunctionType("E");
					inquiryRequest.setStartDate(getStartDate());
					inquiryRequest.setEndDate(getEndDate());
					if(getStartDate()!=null && getEndDate()==null){
						FacesUtils.addErrorMessage(errorUtil.getMessage("no_end_dte"));
					}
					
				}else if(getTypeOfDate().equalsIgnoreCase("P")){
					inquiryRequest.setFunctionType("P");
					inquiryRequest.setStartDate(getStartDate());
					inquiryRequest.setEndDate(getEndDate());
				}
			}
			
			errorEvent = (ErrorEvent) getErrorEventsService().inquire(param, inquiryRequest);
			if(errorEvent!=null){
				processConversions();
				if (errorEvent.getMoreOccursIndicator().equals("Y"))
					errorUtil.addBundleMessage("search_refinement_required");
			}
			
			// setting the index of first row to 0
			errorEventReverrIndexLineDataClearSelectedPage(); 
			}
		}
		catch(BusinessException be)
		{
			be.printStackTrace();
			errorEvent.getErrorEventReverrIndexLine().clear();
			if(errorEventsTemp!=null)
			errorEventsTemp.clear();
			if(primaryErrorEvents!=null)
			primaryErrorEvents.clear();
		}
		
		return FacesUtils.getCurrentViewId() ;
	}
// SHK 07/18/2014 136543 Start
	public String markAllForDelete() throws BusinessObjectException {
		if (errorEvent != null) {
			Iterator<ErrorEventReverrIndexLine> iter = errorEvent.getErrorEventReverrIndexLine().iterator();
			while (iter.hasNext()) {
				ErrorEventReverrIndexLine line = iter.next();
				line.setDeleteFlag("D");
			}
		}
		isEventListRefreshScheduled = false;
		errorEventReverrIndexLineDataClearSelectedPage();
		setErrorEventReverrIndexLineSelectedRows("");
		return FacesUtils.getCurrentViewId();
	}
// SHK 07/18/2014 136543 End
	public String viewDetail(){
		if(getErrorEventReverrIndexLineSelectedObject() != null)
		{
			String trxCode = getErrorEventReverrIndexLineSelectedObject().getTrxCode();
// SHK 08/15/2012 130083
			if(trxCode.equalsIgnoreCase("AA")||trxCode.equalsIgnoreCase("FA")||
			   trxCode.equalsIgnoreCase("NAA")||trxCode.equalsIgnoreCase("BE")||
			   trxCode.equalsIgnoreCase("EE")||trxCode.equalsIgnoreCase("ME")||
			   trxCode.equalsIgnoreCase("NBE")||trxCode.equalsIgnoreCase("NP")||
			   trxCode.equalsIgnoreCase("NV")||trxCode.equalsIgnoreCase("PA")||
			   trxCode.equalsIgnoreCase("PJ")||trxCode.equalsIgnoreCase("RC")||
			   trxCode.equalsIgnoreCase("TA")||trxCode.equalsIgnoreCase("TB")||
			   trxCode.equalsIgnoreCase("TK")||trxCode.equalsIgnoreCase("TL")||
			   trxCode.equalsIgnoreCase("TQ")||trxCode.equalsIgnoreCase("TW")||
			   trxCode.equalsIgnoreCase("TY")||trxCode.equalsIgnoreCase("TZ")||
			   trxCode.equalsIgnoreCase("ABC")){
// SHK 08/15/2012 130083
					FacesUtils.addErrorMessage(errorUtil.getMessage("invalid_revisable_evnt"));
					return "ERROR";
			}
			if(getErrorEventReverrIndexLineSelectedObject().getDeletedRevisedInd().equalsIgnoreCase("D")){
				FacesUtils.addErrorMessage(errorUtil.getMessage("revise_invalid_if_deleted"));
				return "ERROR";
			}else if(getErrorEventReverrIndexLineSelectedObject().getDeletedRevisedInd().equalsIgnoreCase("R")){
				FacesUtils.addErrorMessage(errorUtil.getMessage("already_revised_record"));
				return "ERROR";
			}else{
				trxCode = getErrorEventReverrIndexLineSelectedObject().getTrxCode();
				
				// Reconstructing the Trx Business Object from ErrorEvent Transactions.
				setTrxObject(reterieveTrxFromErrorEvents());

				// Forwarding Control to the respective Business page.
				return actionForward();
			}
		}
		return "ERROR";
	}
	
	private Object reterieveTrxFromErrorEvents()
	{
		ErrorEventReverrIndexLine errorEventReverrIndexLine = getErrorEventReverrIndexLineSelectedObject();
		Object obj = null; 
		if(errorEventReverrIndexLine != null)
		{
			try
			{
				InquiryRequest inquiryRequest = (InquiryRequest)getBean("inquiryRequest");
				ServiceParam param = buildServiceParam();
				inquiryRequest.setRecordType("R");
				inquiryRequest.setCompanyCode(((PPlusUserContext) getUserContext()).getCompanyCode());
				inquiryRequest.setPplusPolNum(DAOUtils.getJustifiedString(errorEventReverrIndexLine.getPolicyNumber().trim(), 15));
				inquiryRequest.setAgentId(DAOUtils.getJustifiedString(errorEventReverrIndexLine.getAgentId(), 10));
				inquiryRequest.setAgentProfile(errorEventReverrIndexLine.getAgentProfile());
				inquiryRequest.setDcTrx(errorEventReverrIndexLine.getTrxCode());
				inquiryRequest.setOrigEffectiveDate(errorEventReverrIndexLine.getEffDate());

				if (errorEventReverrIndexLine.getDateProcessed() != null)
				inquiryRequest.setFetchDate(errorEventReverrIndexLine.getDateProcessed());
				inquiryRequest.setFetchTime(errorEventReverrIndexLine.getTimeProcessed());
				inquiryRequest.setGroupProcessInd(errorEventReverrIndexLine.getGroupProcessInd());
				
				obj = ((PendingEventsService)getService("pendingEventsService")).inquiryTrxArea(param, inquiryRequest);
			}
			catch(BusinessObjectException businessObjectException)
			{
				FacesUtils.addErrorMessage(businessObjectException.getMessage());
				saveMessages();
			}
			catch(ServiceManagerException serviceManagerException)
			{
				FacesUtils.addErrorMessage(serviceManagerException.getMessage());
				saveMessages();
			}
			catch(BusinessException businessException)
			{
				FacesUtils.addErrorMessage(businessException.getMessage());
				saveMessages();
			}
			
		}
		
		return obj ; 
	}
	
	private String actionForward()
	{
		//cpm
		if(getErrorEventReverrIndexLineSelectedObject().getTrxCode().equalsIgnoreCase("cpm"))
		{
			/** Set The Context */	
			setProducerContext();
			
			/** Manage The Navigation Look & Feel */
			
			/** Render The Page */
			return "mass_office";
		}
		//csm
		else if(getErrorEventReverrIndexLineSelectedObject().getTrxCode().equalsIgnoreCase("csm"))
		{
			
			/** Manage The Navigation Look & Feel */
			
			/** Render The Page */
			return "MassSuperiorProducerChange";
		}
		
		//cph
		else if(getErrorEventReverrIndexLineSelectedObject().getTrxCode().equalsIgnoreCase("cph"))
		{
			/** Set The Context */	
			setPolicyContext();
			
			/** Manage The Navigation Look & Feel */
			
			/** Render The Page */
			return "ProducerReplacement";
		}
		//cpw
		else if(getErrorEventReverrIndexLineSelectedObject().getTrxCode().equalsIgnoreCase("Cpw"))
		{
			/** Set The Context */	
			setPolicyContext();
			
			/** Manage The Navigation Look & Feel */
			
			/** Render The Page */
			return "ProducerChange";
		}
		//cpd
		else if(getErrorEventReverrIndexLineSelectedObject().getTrxCode().equalsIgnoreCase("cpd"))
		{
			/** Set The Context */	
			setPolicyContext();
			
			/** Manage The Navigation Look & Feel */
			
			/** Render The Page */
			return "ADVANCESPOL";
		}
		//cpr
		else if (getErrorEventReverrIndexLineSelectedObject().getTrxCode().equalsIgnoreCase("Cpr") )
		{
			/** Set The Context */	
			setPolicyContext();
			
			return "REPOSITION";
		}
		// caj, cai, cajx
		else if (getErrorEventReverrIndexLineSelectedObject().getTrxCode().equalsIgnoreCase("Caj") || getErrorEventReverrIndexLineSelectedObject().getTrxCode().equalsIgnoreCase("Cai") || getErrorEventReverrIndexLineSelectedObject().getTrxCode().equalsIgnoreCase("cajx")) {
			setProducerContext();
			return "PRODADJUSTMENT";
		}
		//cla
		else if(getErrorEventReverrIndexLineSelectedObject().getTrxCode().equalsIgnoreCase("cla"))
		{
			/** Set The Context */	
			setProducerContext();
			
			/** Manage The Navigation Look & Feel */
			
			/** Render The Page */
			return"mailings";
		}
		//chr
		else if(getErrorEventReverrIndexLineSelectedObject().getTrxCode().equalsIgnoreCase("chr"))
		{
			/** Set The Context */	
			setPolicyContext();
			
			/** Manage The Navigation Look & Feel */
			
			/** Render The Page */
			return "HierarchyReplacement";
		}
		//cpk
		else if(getErrorEventReverrIndexLineSelectedObject().getTrxCode().equalsIgnoreCase("cpk"))
		{
			/** Set The Context */	
			setPolicyContext();
			/** Manage The Navigation Look & Feel */
			
			/** Render The Page */
			return "ADJUSTMENT";
		}
		
		//cpk
		else if(getErrorEventReverrIndexLineSelectedObject().getTrxCode().equalsIgnoreCase("ckca")|| getErrorEventReverrIndexLineSelectedObject().getTrxCode().equalsIgnoreCase("ckcb") || getErrorEventReverrIndexLineSelectedObject().getTrxCode().equalsIgnoreCase("ckcc") || getErrorEventReverrIndexLineSelectedObject().getTrxCode().equalsIgnoreCase("ckcd"))
		{
			/** Set The Context */	
			initIdChange(getErrorEventReverrIndexLineSelectedObject().getTrxCode());
			/** Manage The Navigation Look & Feel */
			
			/** Render The Page */
			return "IdChange";
		}
		//ea,ngs,gr,gs,nea,er
		else if(getErrorEventReverrIndexLineSelectedObject().getTrxCode().equalsIgnoreCase("ea") || 
				getErrorEventReverrIndexLineSelectedObject().getTrxCode().equalsIgnoreCase("ngs")|| 
				getErrorEventReverrIndexLineSelectedObject().getTrxCode().equalsIgnoreCase("gr") || 
				getErrorEventReverrIndexLineSelectedObject().getTrxCode().equalsIgnoreCase("nea") || 
				getErrorEventReverrIndexLineSelectedObject().getTrxCode().equalsIgnoreCase("er") || 
				getErrorEventReverrIndexLineSelectedObject().getTrxCode().equalsIgnoreCase("gs"))
		{
			
			/** Manage The Navigation Look & Feel */
					
			((PPlusUserContext)getUserContext()).setMode(PPlusUserContext.MODE_MISC);
			
			/** Render The Page */
			return "PRODUCER_CORRECTION";
// SHK 08/15/2012 130083
		} else if (getErrorEventReverrIndexLineSelectedObject().getTrxCode().equalsIgnoreCase("na") ||
				getErrorEventReverrIndexLineSelectedObject().getTrxCode().equalsIgnoreCase("ma")||
				getErrorEventReverrIndexLineSelectedObject().getTrxCode().equalsIgnoreCase("nd") ||
				getErrorEventReverrIndexLineSelectedObject().getTrxCode().equalsIgnoreCase("ra")) {
			setPolicyContext();
			return "DEPOSITS";
// SHK 08/15/2012 130083
		}		
		return "ErrorEvents";
	}
	
	private void setProducerContext()
	{
		ServiceParam param = buildServiceParam();
		
		String companyCode	= ((PPlusUserContext) getUserContext()).getCompanyCode();
		String agentId		= getErrorEventReverrIndexLineSelectedObject().getAgentId();

		// DO the actual search.
		Producer requestData = (Producer)getBean("producer");
		requestData.setCompanyCode(((PPlusUserContext) getUserContext()).getCompanyCode());
		requestData.setProducerId(DAOUtils.getJustifiedString(agentId.trim(), 10));
		Producer newProducer = ((DetailedSearchService)getService("detailedSearchService")).findProducer(param,requestData);

		// Deal with null producer.
		if (newProducer == null)
		{
			FacesUtils.addErrorMessage(agentId+" "+errorUtil.getMessage("no_agt_id"));
		}
		
		// Add producer to user context and set MODE
		((PPlusUserContext)getUserContext()).setCurrentProducer(newProducer);
		((PPlusUserContext)getUserContext()).setCompanyCode(companyCode);
		PPlusSessionData sessionData = (PPlusSessionData)getSessionData();
		sessionData.initProducer(newProducer);
		
		// If the Producer slider isn't the currently open one, then open it.
		String activeTab = quickTabBackingBean.getActiveTab();
		if ((activeTab == null) || (activeTab.trim().length() == 0))
			quickTabBackingBean.setActiveTab("ProducerSlider");
	
	}
	
	private void setPolicyContext()
	{
		PPlusUserContext pplusContext = (PPlusUserContext)getUserContext();
		String companyCode	= ((PPlusUserContext) getUserContext()).getCompanyCode();
		String policyId		= getErrorEventReverrIndexLineSelectedObject().getPolicyNumber();
		
		ServiceParam param = buildServiceParam();
		System.out.println("Policy Id: " + policyId);

		// DO the actual search.
		try{
			InquiryRequest inquiryRequest = (InquiryRequest)getBean("inquiryRequest");
			inquiryRequest.setCompanyCode(companyCode);
			inquiryRequest.setMasterId(DAOUtils.getJustifiedString(policyId, 15));
			
			PolicyCommission policyComm = (PolicyCommission)((ClassicSearchService)getService("classicSearchService")).findPolicy(param, inquiryRequest);
			
			if (policyComm == null)
			{
				FacesUtils.addErrorMessage(policyId+" "+errorUtil.getMessage("no_policy"));
				FacesContext.getCurrentInstance().getApplication().getNavigationHandler().handleNavigation(FacesContext.getCurrentInstance(),null,"ERROR");
				FacesContext.getCurrentInstance().renderResponse();
			}
			
			// Add policy to user context and set MODE
			pplusContext.setCurrentPolicy(policyComm);
			
			PPlusSessionData sessionData = (PPlusSessionData)getSessionData();
			sessionData.initPolicy(policyComm);
		}
		catch(BusinessObjectException businessObjectException)
		{
			FacesUtils.addErrorMessage(businessObjectException.getMessage());
			saveMessages();
		}
		catch(ServiceManagerException serviceManagerException)
		{
			FacesUtils.addErrorMessage(serviceManagerException.getMessage());
			saveMessages();
		}
		catch(BusinessException businessException)
		{
			FacesUtils.addErrorMessage(businessException.getMessage());
			saveMessages();
		}
		
		// If the Search slider isn't the currently open one, then open it.
		String activeTab = quickTabBackingBean.getActiveTab();
	
		if ((activeTab == null) || (activeTab.trim().length() == 0) || !activeTab.equalsIgnoreCase("ClassicSearchSlider"))
			quickTabBackingBean.setActiveTab("ClassicSearchSlider");
		
	}
	
	public String processDelete() throws BusinessObjectException{
// SHK
//		ErrorEventReverrIndexLine selectedObj = getErrorEventReverrIndexLineSelectedObject();
		String currentViewId = "";
		Iterator<ErrorEventReverrIndexLine> iter = errorEvent.getErrorEventReverrIndexLine().iterator();
		while (iter.hasNext()) {
			ErrorEventReverrIndexLine selectedObj = iter.next();
			if (selectedObj.getDeleteFlag().trim().equals("D")) {
				currentViewId = this.processDeleteLine(selectedObj);
				selectedObj.setDeleteFlag("");
			}
		}
		return currentViewId;
	}

	private String processDeleteLine(ErrorEventReverrIndexLine selectedObj) throws BusinessObjectException{
// SHK
		if (selectedObj!=null){
			
			RtrxModel rtrxModel = (RtrxModel)getBean("rtrxModel");
			
		/*ITSR- 33937; AR 160694 changes start*/
			String userName = "UNKNOWN";
	        try {
	            userName = getUserContext().getUserId().toUpperCase();
	            log.info("User Name: "+ userName);
	        }
	        catch (Exception e) {
	            e.printStackTrace();
	        }
	        rtrxModel.setOriginatorCd(userName);
	    /*ITSR- 33937; AR 160694 changes end*/
	        
			rtrxModel.setCompanyCd(selectedObj.getCompanyCode());
			rtrxModel.setPolicyNum(DAOUtils.getJustifiedString(selectedObj.getPolicyNumber(), 15));
			rtrxModel.setAgentId(DAOUtils.getJustifiedString(selectedObj.getAgentId().trim(), 10));
			rtrxModel.setAgentProfile(selectedObj.getAgentProfile());
			rtrxModel.setTrxCd(selectedObj.getTrxCode());
			rtrxModel.setEffDtR(selectedObj.getEffDate());
// SHK 134273 12/3/2012
			if (selectedObj.getEffDate() == null) {
				Calendar nullDate = Calendar.getInstance();
				nullDate.set(Calendar.YEAR, 1);
				nullDate.set(Calendar.MONTH, 0);
				nullDate.set(Calendar.DAY_OF_MONTH, 1);
				rtrxModel.setEffDtR(nullDate.getTime());
			}
// SHK 134273 12/3/2012
			rtrxModel.setDtProcessed(selectedObj.getDateProcessed().intValue());
			rtrxModel.setTimeProcessed(selectedObj.getTimeProcessed().intValue());
			rtrxModel.setGroupProcessInd(selectedObj.getGroupProcessInd());
			if (selectedObj.getDeletedRevisedInd().equalsIgnoreCase("")){
				rtrxModel.setOnlineDelRevInd("D");
			}
			else if(selectedObj.getDeletedRevisedInd().equalsIgnoreCase("D")){
				rtrxModel.setOnlineDelRevInd("");
			}
// SHK
			try {
// SHK
			getErrorEventsService().deleteTrxFromRtrx(rtrxModel, getUserContext());
// SHK
			}
			catch (SecurityException se) {
				FacesUtils.addErrorMessage(se.getMessage());
				return FacesUtils.getCurrentViewId();
			}
// SHK
			if (selectedObj.getDeletedRevisedInd().equalsIgnoreCase("")){
// SHK
				selectedObj.setDeletedRevisedInd("D");
// SHK
			}
			else if(selectedObj.getDeletedRevisedInd().equalsIgnoreCase("D")){
// SHK
				selectedObj.setDeletedRevisedInd("");
// SHK
			}
		}
		
		setErrorEventReverrIndexLineSelectedRows("");
		return FacesUtils.getCurrentViewId() ;
	}
	
	private void initIdChange(String trxCode)
	{
		PPlusSessionData sessionData = (PPlusSessionData) getSessionData();
		IdChange idChange =(IdChange)getBean("idChange");
		idChange = (IdChange)reterieveTrxFromErrorEvents();
		AgentPersonal agtPrsnl = (AgentPersonal)getBean("agentPersonal");
		Producer p = (Producer)getBean("producer");
		
		if(trxCode.equalsIgnoreCase("ckcb") || trxCode.equalsIgnoreCase("ckcc") || trxCode.equalsIgnoreCase("ckcd"))
		{
			try
			{
			
			ProducerTemplateAddInitService agentService = (ProducerTemplateAddInitService) getService("producerTemplateAddInitService");	
			InquiryRequest inquiryRequest = (InquiryRequest)getBean("inquiryRequest");
			ServiceParam param = buildServiceParam();
			inquiryRequest.init(getUserContext());
			inquiryRequest.setCompanyCode(idChange.getCompanyCode());
			inquiryRequest.setAgentId(DAOUtils.getJustifiedString(idChange.getAgentId(), 10));
			agtPrsnl = (AgentPersonal)agentService.inquireAgent(param, inquiryRequest);
			
			p.setCompanyCode(idChange.getCompanyCode());
			p.setProducerId(idChange.getAgentId());
			
			if(agtPrsnl != null)
			{
				p.setLegacyId(agtPrsnl.getNationalProdNo());
				p.setPrefix(agtPrsnl.getNamePrefix());
				p.setFirstName(agtPrsnl.getFirstName());
				p.setMiddleName(agtPrsnl.getMiddleName());
				p.setLastName(agtPrsnl.getLastName());
				p.setSuffix(agtPrsnl.getNameSuffix());
				p.setTaxId(agtPrsnl.getTaxNumber()+ agtPrsnl.getTaxSuffix());
				idChange.setOldTaxIdNumber19(agtPrsnl.getTaxNumber());
				idChange.setOldTaxIdSuffix(agtPrsnl.getTaxSuffix());
			}
			sessionData.initProducer(p);
			}catch(BusinessObjectException businessObjectException)
			{
				FacesUtils.addErrorMessage(businessObjectException.getMessage());
				saveMessages();
			}
			catch(ServiceManagerException serviceManagerException)
			{
				FacesUtils.addErrorMessage(serviceManagerException.getMessage());
				saveMessages();
			}
			catch(BusinessException businessException)
			{
				FacesUtils.addErrorMessage(businessException.getMessage());
				saveMessages();
			}
		}
		if(trxCode.equalsIgnoreCase("ckca"))
		{			
			Agency a = (Agency)getBean("agency");
			
			AgencyModel requestData = (AgencyModel)getBean("agencyModel");
			requestData.setCompanyCode(idChange.getCompanyCode());
			requestData.setAgencyNumber(idChange.getOldAgencyNumber());
		
			AgencyModel agencyDataList = ((ClassicSearchService)getService("classicSearchService")).selectByPrimaryKey(getUserContext(), requestData);
			
			a.setCompanyCode(idChange.getCompanyCode());
			a.setAgencyNumber(idChange.getOldAgencyNumber());
			if(agencyDataList != null)
				a.setAgencyName(agencyDataList.getAgencyName());
			sessionData.initAgency(a);
		}
		((PPlusUserContext)getUserContext()).setMode(PPlusUserContext.MODE_MISC);
	}
	
	public void dispPrimaryErrorChanged(ValueChangeEvent event) throws ServiceManagerException, BusinessException{
		
		
		UIComponent component = event.getComponent();
		
		if(component instanceof UIInput) {
			UIInput input = (UIInput)component;
			input.updateModel(FacesContext.getCurrentInstance());
		}

		if(getChkBox()){
			filterPrimaryErrors();
		}
		else{
			if(errorEvent.getErrorEventReverrIndexLine().size()>0){
				errorEvent.getErrorEventReverrIndexLine().clear();
				errorEvent.getErrorEventReverrIndexLine().addAll(errorEventsTemp);
			}
		}
	}
	
	private void processConversions() throws BusinessObjectException {
		for(int i=0; i<errorEvent.getErrorEventReverrIndexLine().size();i++){
// SHK
/*			Date today = new Date();
			long dateInitial = 0;
			if (errorEvent.getErrorEventReverrIndexLine().get(i).getProcessDate()!=null){
				dateInitial= errorEvent.getErrorEventReverrIndexLine().get(i).getProcessDate().getTime();
				long dateFinal = today.getTime();
				dateFinal = ((dateFinal - dateInitial)/(1000*60*60*24));
				errorEvent.getErrorEventReverrIndexLine().get(i).setLastName(String.valueOf(dateFinal));
			}
*/			String covQual = errorEvent.getErrorEventReverrIndexLine().get(i).getCoverageQualifier().trim();
			if (covQual.length() > 35) {
				covQual = covQual.substring(0, 35);
			}
			errorEvent.getErrorEventReverrIndexLine().get(i).setLastName(covQual);
// SHK
		}
		errorEventsTemp = new ArrayList<ErrorEventReverrIndexLine>();
		errorEventsTemp.addAll(errorEvent.getErrorEventReverrIndexLine());
		
		if(getChkBox()){
			filterPrimaryErrors();
		}
	}
	
	private void filterPrimaryErrors() {
		if(errorEventsTemp!=null){
			
			primaryErrorEvents = new ArrayList<ErrorEventReverrIndexLine>();
			primaryErrorEvents.clear();
			for(int i=0; i<errorEventsTemp.size();i++){
				if (!errorEventsTemp.get(i).getErrorCode().equalsIgnoreCase("C506")){
				primaryErrorEvents.add(errorEventsTemp.get(i));
				}
			}
			errorEvent.getErrorEventReverrIndexLine().clear();
			errorEvent.getErrorEventReverrIndexLine().addAll(primaryErrorEvents);
		}	
	}
	
	private String validate() {
// SHK
		if(getErrorCd().trim().equalsIgnoreCase("") && getAccountId().trim().equalsIgnoreCase("") && getOriginatorCode().trim().equalsIgnoreCase("")&& getProducerId().trim().equalsIgnoreCase("")&& getStartDate()== null &&  getEndDate() == null && (getEventType() == null || getEventType().equalsIgnoreCase("**"))){ //none of the search parameter is input
// SHK
			if(getTypeOfDate()!=null && getTypeOfDate().equalsIgnoreCase("D")){
				if(getNumberOfDays()==0){
					FacesUtils.addErrorMessage(errorUtil.getMessage("no_search_criteria"));
					return "failure";
				}
			}
			if(getNumberOfDays()==null){
				FacesUtils.addErrorMessage(errorUtil.getMessage("no_search_criteria"));
				return "failure";
			}
		}
		if(getTypeOfDate()!=null){
		if(getTypeOfDate().equalsIgnoreCase("E") || getTypeOfDate().equalsIgnoreCase("P")){
			if(getStartDate() == null && getEndDate() == null){
				FacesUtils.addErrorMessage("startDate",errorUtil.getMessage("invalid_strt_dte_end_dte"));
				return "failure";
			}
			if(getStartDate()!=null && getEndDate()== null){
				FacesUtils.addErrorMessage("startDate",errorUtil.getMessage("no_end_dte"));
				return "failure";
			}
			if(getStartDate()==null && getEndDate()!= null){
				FacesUtils.addErrorMessage("startDate",errorUtil.getMessage("no_strt_dte"));
				return "failure";
			}
			
			if(getStartDate()!=null && getEndDate()!= null){
				if(getEndDate().compareTo(getStartDate())<0){
				FacesUtils.addErrorMessage("startDate",errorUtil.getMessage("end_dte_lt_strt_dte"));
				return "failure";
				}
			}
		}
		}
		return "success";
	}
	
	public String processCancel(){
		errorEvent.getErrorEventReverrIndexLine().clear();
		resetValues();
		if(errorEventsTemp!=null)
			errorEventsTemp.clear();
		if(primaryErrorEvents!=null)
			primaryErrorEvents.clear();
		return "ErrorEvents";
	}
	
	/**
	 * @return the trxCode
	 */
	public String getTrxCode() {
		return trxCode;
	}
	/**
	 * @param trxCode the trxCode to set
	 */
	public void setTrxCode(String trxCode) {
		this.trxCode = trxCode;
	}
	
	/**
	 * Indicate that next time this page is to be displayed, 
	 * the list of events must be refreshed. 
	 */
	public void scheduleEventListRefresh()
	{
		isEventListRefreshScheduled = true;
	}

	/**
	 * Clear the flag used to schedule a refresh, and
	 * retrieve updated list of events.
	 */
	private void refreshEventList()
	{
		isEventListRefreshScheduled = false;
		errorEventReverrIndexLineDataClearSelectedPage();
		setErrorEventReverrIndexLineSelectedRows("");
		processSearch();
	}
}