package com.csc.fsg.life.webapp.pplus.search;


import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

import org.springframework.dao.DataAccessException;

import com.csc.fsg.life.biz.bo.BusinessObjectException;
import com.csc.fsg.life.biz.exception.BusinessException;
import com.csc.fsg.life.biz.service.ServiceParam;
import com.csc.fsg.life.dao.dataaccessor.DAOUtils;
import com.csc.fsg.life.pplus.arch.bo.Agency;
import com.csc.fsg.life.pplus.arch.bo.AgthistModel;
import com.csc.fsg.life.pplus.arch.bo.AlphaSearch;
import com.csc.fsg.life.pplus.arch.bo.AprModel;
import com.csc.fsg.life.pplus.arch.bo.InquiryRequest;
import com.csc.fsg.life.pplus.arch.bo.PolhistModel;
import com.csc.fsg.life.pplus.arch.bo.Producer;
import com.csc.fsg.life.pplus.arch.bo.SearchRequest;
import com.csc.fsg.life.pplus.arch.service.ClassicSearchService;
import com.csc.fsg.life.pplus.arch.service.DetailedSearchService;
import com.csc.fsg.life.pplus.arch.service.PolicyHistoryQTService;
import com.csc.fsg.life.pplus.context.PPlusUserContext;
import com.csc.fsg.life.pplus.policy.bo.PolicyCommission;
import com.csc.fsg.life.pplus.producer.bo.ContractInq;
import com.csc.fsg.life.pplus.producer.bo.MasterRecordChange;
import com.csc.fsg.life.webapp.pplus.common.PPlusSessionData;
import com.csc.fsg.life.webapp.sliders.QuickTabBackingBean;
import com.csc.fsg.life.webapp.util.FacesErrorUtil;
import com.csc.fsg.life.webapp.util.FacesUtils;
import com.ibatis.common.jdbc.exception.NestedSQLException;

/**
 **/
public class DetailedSearchCustomBackingBean
extends DetailedSearchBackingBean
{
	private FacesErrorUtil errorUtil = null;

	// Inquiry 
	InquiryRequest inquiryReq;

	AlphaSearch alphaS;
	MasterRecordChange masterRecordChange;

	private QuickTabBackingBean quickTabBackingBean;

	public QuickTabBackingBean getQuickTabBackingBean() { return quickTabBackingBean; }
	public void setQuickTabBackingBean(QuickTabBackingBean qt) { quickTabBackingBean = qt; }

	ContractInq contractInq;

	/**
	 */
	public DetailedSearchCustomBackingBean()
	{
		errorUtil = new FacesErrorUtil("com.csc.fsg.life.webapp.pplus.search.DetailedSearchCustom");
	}


	/**
	 *	Lifecycle method used to initialize any beans prior to
	 *	page load.
	 */
	public void init() throws BusinessException
	{
		// Default the name type to X - All types.
		SearchRequest request = getSearchRequest();
		if(!isInitialized()){

			/**
			 * To avoid rendering of unwanted Summary Bar, clear context
			 */
			((PPlusUserContext)getUserContext()).clearContext();
			super.init();
			
			request.setCompanyCode(getUserContext().getCompanyCode());
		}
		
		//clear out the navigation bean so that tab state is defaulted
//		pageClear();
		
		if (request!= null)
		{
			String nameType = request.getNameType();
			if ((nameType == null) || (nameType.trim().length() == 0))
				request.setNameType("X");
		}
		
	}

	// Called to implement the search.
	public String search()
	{
		// Make sure that input data is supplied
		if (searchRequest.getCompanyCode() != null && searchRequest.getCompanyCode().trim().length() == 0)
		{
			errorUtil.addBundleMessage("company_error");
			return "NAME_SEARCH";
		}

		int searchTypeCount = getSearchTypeCount();
		if (searchTypeCount < 1)
		{
			errorUtil.addBundleMessage("no_search_input");
			return "NAME_SEARCH";
		}else if(searchTypeCount>1){
			errorUtil.addBundleMessage("multiple_search_types");
			return "NAME_SEARCH";
		}

		if(searchRequest.getFirstName()!=null && !searchRequest.getFirstName().trim().equalsIgnoreCase("")){
			if(searchRequest.getName()==null || searchRequest.getName().trim().equalsIgnoreCase("")){
				errorUtil.addBundleMessage("no_lastName_input");
				return "NAME_SEARCH";
			}
		}
		// Build Directory and/or Name search input data
		Map<String,String> inputData = buildSearchInput();
		bindParametersMap(inputData);


		// Search for producer, policy, office.
		String producerId = searchRequest.getProducerId();
		String policyNum = DAOUtils.getJustifiedString(searchRequest.getAccountId().trim(), 15);
		String caseId = searchRequest.getCaseId();
		String companyCode = searchRequest.getCompanyCode();
		String agency = searchRequest.getOfficeId();
		String lastName= searchRequest.getName();
		String socialSecurityNumber = searchRequest.getSocialSecurityNumber();
			
		try
		{
			if (producerId != null && producerId.trim().length() > 0){
				return performProducerSearch(producerId , companyCode);
			}else if (policyNum != null && policyNum.trim().length() > 0){
				return performPolicySearch(policyNum , companyCode);
			}else if(caseId != null && caseId.trim().length() > 0){
				return performCaseSearch(caseId , companyCode);
			}else if (agency != null && agency.trim().length() > 0){
				return performAgencySearch(agency , companyCode);
			}else if (socialSecurityNumber != null && socialSecurityNumber.trim().length()>0 ){
				return performTaxIdSearch(socialSecurityNumber , companyCode);
			}else if (isNameSearch()){
				if(companyCode.trim().equalsIgnoreCase("")){
					errorUtil.addBundleMessage("company_error");
					return "NAME_SEARCH";
				}
				if(lastName==null || lastName.trim().equalsIgnoreCase("")){
					errorUtil.addBundleMessage("no_lastName_input");
					return "NAME_SEARCH";
				}
				return performAlphaSearch(lastName , companyCode);
			}
		}
		catch(BusinessException bse)
		{
			errorUtil.addBundleMessage("search_error");
			return "NAME_SEARCH";
		}catch (DataAccessException e) {
			String sqlState = ((NestedSQLException) e.getCause()).getSQLState();
			FacesUtils.addErrorMessage(sqlErrorUtil.getMessage(sqlState));
			return "NAME_SEARCH";
		}
		// Should never get here, but add error anyway.
		errorUtil.addBundleMessage("no_search_input");
		return "NAME_SEARCH";
	}

	/**
	 * Perform Office Search. Add Agency to the Context
	 * @param agency
	 * @param compCode
	 * @return
	 */
	private String performAgencySearch(String agency, String compCode) throws DataAccessException{
		ServiceParam param = buildServiceParam();

		ClassicSearchService service = (ClassicSearchService)getService("classicSearchService");
		PPlusSessionData sessionData = (PPlusSessionData)getSessionData();

		System.out.println("Office Id: " + agency);
		System.out.println("Company: " + compCode);

		Agency requestData = (Agency)getBean("agency");
		requestData.setAgencyNumber(agency);
		requestData.setCompanyCode(compCode);

		Agency office= (Agency)getBean("agency");

		office = service.findOfficeAgency(param, requestData);
		
		// Deal with null office id.
		if (office == null)
		{
			errorUtil.addBundleMessage("no_office");
			return "NAME_SEARCH";
		}

		// Set Type Of Search info of the application
		((PPlusUserContext)getUserContext()).setTypeOfSearch("OFFICEMAINTENAN");
		((PPlusUserContext)getUserContext()).clearContext();
		sessionData.initAgency(office);

		// If the Office slider isn't the currently open one, then open it.
		String activeTab = quickTabBackingBean.getActiveTab();
		if ((activeTab == null) || (activeTab.trim().length() == 0))
			quickTabBackingBean.setActiveTab("ProducerSlider");
		quickTabBackingBean.setActiveTab("ClassicSearchSlider");

		return "OFFICEMAINTENAN";
	}

	/**
	 * Determine how many types of search have been requested by the user.
	 */
	private int getSearchTypeCount()
	{
		int count = 0;

		// Contract search
		if (searchRequest.getProducerId() != null && searchRequest.getProducerId().trim().length() > 0)
			count++;

		// Office ID search
		if (searchRequest.getOfficeId() != null && searchRequest.getOfficeId().trim().length() > 0)
			count++;

		// Account ID search
		if (searchRequest.getAccountId() != null && searchRequest.getAccountId().trim().length() > 0)
			count++;

		// Case ID search
		if (searchRequest.getCaseId() != null && searchRequest.getCaseId().trim().length() > 0)
			count++;

		// Tax ID search
		if (searchRequest.getSocialSecurityNumber() != null && searchRequest.getSocialSecurityNumber().trim().length() > 0)
			count++;

		// Search by Name
		if (isNameSearch())
			count++;

		return count;
	}

	/**
	 **/
	private boolean isNameSearch()
	{
		if ((searchRequest.getName() != null && searchRequest.getName().trim().length() > 0)
				|| (searchRequest.getFirstName() != null && searchRequest.getFirstName().trim().length() > 0))
			return true;

		return false;
	}		


	/**
	 */
	private Map<String,String> buildSearchInput() 
	{
		Map<String,String> data = new HashMap<String,String>();
		data.put(PRODUCER_ID, searchRequest.getProducerId());
		data.put(ACCOUNT_ID, searchRequest.getAccountId());
		data.put(NAME_TYPE, searchRequest.getNameType());
		data.put(NAME, searchRequest.getName());
		data.put(FIRST_NAME, searchRequest.getFirstName());
		data.put(SOCIAL_SECURITY_NUMBER, searchRequest.getSocialSecurityNumber());
		return data;
	}	

	/**
	   Perform policy search and add policy to context.
	 * @throws BusinessObjectException 
	 **/
	private String performPolicySearch(String id , String company) throws BusinessObjectException 
	{	
		ServiceParam param = buildServiceParam();
		PPlusUserContext pplusContext = (PPlusUserContext)getUserContext() ;
		PPlusSessionData sessionData = (PPlusSessionData)getSessionData();
		PolicyCommission policyComm  = (PolicyCommission)getBean("policyCommission");

// SHK 08/15/2011 - reverse policy history search and CAJX on agent history search
		PolhistModel polhistModel = (PolhistModel)getBean("polhistModel");
		
		System.out.println("Policy Id: " + id);
		
		// POLHIST SEARCH
		polhistModel.init(getUserContext());
		polhistModel.setCompanyCode(company);
		polhistModel.setPolicyNumber(id);
		
		List<PolhistModel> polhistRecords = ((PolicyHistoryQTService)getBean("policyHistoryQTService")).findPolicyHistory(polhistModel, param);
		
		if(polhistRecords.size()>0){
			inquiryReq = (InquiryRequest)getBean("inquiryRequest");
			try{
				inquiryReq.setCompanyCode(company);
				inquiryReq.setMasterId(id);
				policyComm = (PolicyCommission)((ClassicSearchService)getService("classicSearchService")).findPolicy(param, inquiryReq);
			}catch(BusinessException e){
				errorUtil.addBundleMessage("no_policy");
				return "NAME_SEARCH";
			}
			
			// SET POLICY CONTEXT
			pplusContext.setCompanyCode(company);
			pplusContext.setTypeOfSearch("GENERAL");
			sessionData.initPolicy(policyComm);

			quickTabBackingBean.setActiveTab("PolicyProducerSlider");
			// RENDER POLICY GENERAL PAGE
			return "GENERAL";
		} else {
			AgthistModel agthistModel = (AgthistModel)getBean("agthistModel");
			
			agthistModel.setCompanyCode(company);
			agthistModel.setPolicyNumber(id);
			agthistModel.setOriginalTrxCode("CAJX");
			
		    List<AgthistModel> agthistRecords = getDetailedSearchService().selectListFromAGTHIST(getUserContext(), agthistModel);
			
		    if(agthistRecords.size()>0){
				policyComm.setCompanyCode(company);
				policyComm.setPolicyNumber(id);
				
				// SET PRECALC HISTROY CONTEXT
				pplusContext.setTypeOfSearch("CAJXHISTORY");
				sessionData.initPreCalcHistory(policyComm);
	
				quickTabBackingBean.setActiveTab("ClassicSearchSlider");
				// RENDER PRECALC HISTORY PAGE
				return "CAJXHISTORY" ;
// SHK 08/15/2011
		    }	    
		}
	    
	    errorUtil.addBundleMessage("no_policy");
	    
		return "NAME_SEARCH" ;
	}

	/**
	   Perform Case search and add Case to context.
	 * @throws DataAccessException
	 * @throws BusinessObjectException 
	 **/
	private String performCaseSearch(String id , String company) throws DataAccessException, BusinessObjectException 
	{
		ServiceParam param = buildServiceParam();
		System.out.println("Case Id: " + id);
		PolicyCommission policyComm = (PolicyCommission)getBean("policyCommission");;
		String pageType;
		// DO the actual search.
		policyComm.setPlanId(id);
		policyComm.setCompanyCode(company);

		if(!((ClassicSearchService)getService("classicSearchService")).findCaseId(param, policyComm)){
			errorUtil.addBundleMessage("no_case");
			return "NAME_SEARCH";
		}else{
			pageType = "CASE MAINTENANCE";
		}

		// Add producer to user context and set MODE
		((PPlusUserContext)getUserContext()).setCompanyCode(company);
		PPlusSessionData sessionData = (PPlusSessionData)getSessionData();
		// Set Type Of Search info of the application
		((PPlusUserContext)getUserContext()).setTypeOfSearch(pageType);
		sessionData.initCase(policyComm);

		// If the Search slider isn't the currently open one, then open it.
		String activeTab = quickTabBackingBean.getActiveTab();

		if ((activeTab == null) || (activeTab.trim().length() == 0) || !activeTab.equalsIgnoreCase("ClassicSearchSlider"))
			quickTabBackingBean.setActiveTab("ClassicSearchSlider");
		// Navigate to page used to fetch and display the data
		return pageType;
	}

	/**
	   Perform producer search and add producer to context.
	 **/
	public String performProducerSearch(String id , String company)
	throws DataAccessException
	{
		ServiceParam param = buildServiceParam();
		System.out.println("Producer Id: " + id);

		// DO the actual search.
		Producer requestData = (Producer)getBean("producer");
		requestData.setCompanyCode(company);
		requestData.setProducerId(id);
		DetailedSearchService service = (DetailedSearchService)getService("detailedSearchService");
		Producer producer = service.findProducer(param,requestData);

		// Deal with null producer.
		if (producer == null)
		{
			errorUtil.addBundleMessage("no_producer");
			return "NAME_SEARCH";
		}

		/**
		 * To avoid rendering of unwanted Summary Bar, clear context
		 */
		((PPlusUserContext)getUserContext()).clearContext();

		// Add producer to user context and set MODE
		((PPlusUserContext)getUserContext()).setCompanyCode(company);
		PPlusSessionData sessionData = (PPlusSessionData)getSessionData();
		// Set Type Of Search info of the application
		((PPlusUserContext)getUserContext()).setTypeOfSearch("SUMMARY");
		FacesUtils.removeSessionAttribute("showActiveAgreements");
		sessionData.initProducer(producer);
		
		// If the Producer slider isn't the currently open one, then open it.
		quickTabBackingBean.setActiveTab("ProducerSlider");

		// Navigate to page used to fetch and display the data
		return "SUMMARY";
	}

	private String performAlphaSearch(String lastName , String companyCode)
	throws BusinessException
	{
		inquiryReq = (InquiryRequest)getBean("inquiryRequest");
		inquiryReq.init(getUserContext());

		inquiryReq.setEnteredName(lastName);
		inquiryReq.setCompanyCode(companyCode);

		if(searchRequest.getNameType().equalsIgnoreCase("A")){		//Office
			inquiryReq.setEnteredRecordType("A");
		}else if(searchRequest.getNameType().equalsIgnoreCase("C")){	//Corporation
			inquiryReq.setEnteredRecordType("C");
		}else if(searchRequest.getNameType().equalsIgnoreCase("I")){			//Producer
			inquiryReq.setEnteredFirstName(searchRequest.getFirstName());
			inquiryReq.setEnteredRecordType("I");
		}else {											//"X" All
			inquiryReq.setEnteredRecordType("X");
		}
		
		/**
		 * To avoid rendering of unwanted Summary Bar, clear context
		 */
		((PPlusUserContext)getUserContext()).clearContext();

		try
		{
			ServiceParam param = buildServiceParam();

			alphaS = (AlphaSearch)getDetailedSearchService().findAlphaRecords(param, inquiryReq);
			((PPlusUserContext)getUserContext()).setTypeOfSearch("SUMMARY");
			FacesUtils.removeSessionAttribute("showActiveAgreements");
		}
		catch (BusinessException e)
		{
			FacesUtils.addErrorMessages(e);
			return "NAME_SEARCH";
		}
		catch (Exception e)
		{
			String message = "Error ocurred while processing: " + e.getMessage();
			FacesUtils.addErrorMessage(message);
			return "NAME_SEARCH";
		}finally{
			if(alphaS==null){
				alphaS = (AlphaSearch)getBean("alphaSearch");
				alphaS.init(getUserContext());
			}
		}
		if(inquiryReq.getEnteredRecordType().equalsIgnoreCase("A")){		//Office
			((PPlusUserContext)getUserContext()).setOfficeAlphaSearchPerformed(true);
		}else if(inquiryReq.getEnteredRecordType().equalsIgnoreCase("C")){	//Corporation
			((PPlusUserContext)getUserContext()).setCorporateAlphaSearchPerformed(true);
		}else if(inquiryReq.getEnteredRecordType().equalsIgnoreCase("I")){			//Producer
			((PPlusUserContext)getUserContext()).setIndividualAlphaSearchPerformed(true);
		}else {											//"X" All
			((PPlusUserContext)getUserContext()).setAllAlphaSearchPerformed(true);
		}

		return "ALPHA_SEARCH";
	}
	
	private String performTaxIdSearch(String taxId , String companyCode)
	throws DataAccessException
	{	
		AprModel requestData = (AprModel) getBean("aprModel");
// SHK
		requestData.setMstrCompanyCode("TCC");
		requestData.setTaxNumber(taxId);
// SHK
		requestData.setMstrAgentId(taxId);
		
		List<AprModel> aprList= getDetailedSearchService().selectByMstrAgtIdFromAPR(getUserContext(), requestData); 
// SHK 09/13/2011 122540
		if (aprList.isEmpty()) {
			aprList = getDetailedSearchService().selectByTaxIdFromAPR(getUserContext(), requestData);
		}
// SHK 09/13/2011 122540
		if (aprList.isEmpty()){
			errorUtil.addBundleMessage("no_Tax");
			return "NAME_SEARCH";
		}

		((PPlusUserContext)getUserContext()).clearContext();
		Producer request = (Producer)getBean("producer");
		request.setCompanyCode(aprList.get(0).getCompanyCode());
		request.setMstrAgentId(aprList.get(0).getMstrAgentId());
		request.setProducerId(aprList.get(0).getAgentId());
		ServiceParam param = buildServiceParam();
		Producer producer = getDetailedSearchService().findProducer(param,request);

		PPlusSessionData sessionData = (PPlusSessionData)getSessionData();
		sessionData.initTax(producer);

		((PPlusUserContext)getUserContext()).setTaxId(taxId);
		((PPlusUserContext)getUserContext()).setTypeOfSearch("PRODUCERS");
		
		return ((PPlusUserContext)getUserContext()).getTypeOfSearch();
	}
	
	/**
	 * @return the inquiryRequest
	 */
	public InquiryRequest getInquiryReq() {
		return inquiryReq;
	}
	/**
	 * @param inquiryRequest the inquiryRequest to set
	 */
	public void setInquiryReq(InquiryRequest inquiryReq) {
		this.inquiryReq = inquiryReq;
	}
	/**
	 * @return the alphaS
	 */
	public AlphaSearch getAlphaS() {
		return alphaS;
	}
	/**
	 * @param alphaS the alphaS to set
	 */
	public void setAlphaS(AlphaSearch alphaS) {
		this.alphaS = alphaS;
	}
}