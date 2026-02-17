package com.csc.fsg.life.webapp.pplus.search;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.faces.model.SelectItem;

import org.springframework.beans.support.MutableSortDefinition;
import org.springframework.beans.support.PropertyComparator;
import org.springframework.dao.DataAccessException;
import org.springframework.util.StringUtils;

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
import com.csc.fsg.life.pplus.arch.service.DetailedSearchService;
import com.csc.fsg.life.pplus.arch.service.PolicyHistoryQTService;
import com.csc.fsg.life.pplus.context.PPlusUserContext;
import com.csc.fsg.life.pplus.policy.bo.PolicyCommission;
import com.csc.fsg.life.webapp.pplus.common.PPlusSessionData;
import com.csc.fsg.life.webapp.sliders.QuickTabBackingBean;
import com.csc.fsg.life.webapp.util.FacesErrorUtil;
import com.csc.fsg.life.webapp.util.FacesUtils;


/**
 **/
public class ClassicSearchCustomBackingBean
	extends ClassicSearchBackingBean
{
	private FacesErrorUtil errorUtil = null;
	private QuickTabBackingBean quickTabBackingBean;
	AlphaSearch alpSearch;
	InquiryRequest inquiryRequest;

	public QuickTabBackingBean getQuickTabBackingBean() { return quickTabBackingBean; }
	public void setQuickTabBackingBean(QuickTabBackingBean qt) { quickTabBackingBean = qt; }
	

	@Override
	public void init()
		throws BusinessException
	{
		// Call framework first.
		if(!isInitialized())
		{
			searchType= "alphaSearchDiv" ;
			super.init();
		}

		FacesUtils.addErrorMessage("Hidden");
		if(FacesUtils.getSessionAttribute("Producer_ERR")!=null){
			String error = (String)FacesUtils.getSessionAttribute("Producer_ERR");
			setProducerTypeOfSearch((String)FacesUtils.getSessionAttribute("typeOfSearch"));
			FacesUtils.removeSessionAttribute("typeOfSearch");
			classicSearchRequest.setProducerID(getIdValueFromError(error));
			if(!error.contains("company_error"))
				classicSearchRequest.setProducerCompanyCode(getUserContext().getCompanyCode());
			classicSearchRequest.setProducerType((String)FacesUtils.getSessionAttribute("producerType"));
			
			FacesUtils.removeSessionAttribute("Producer_ERR");
			searchType="producerSearchDiv";
			
		}else if(FacesUtils.getSessionAttribute("Account_ERR")!=null){
			String error = (String)FacesUtils.getSessionAttribute("Account_ERR");
			classicSearchRequest.setAccountID(getIdValueFromError(error));
			classicSearchRequest.setAccountTypeOfSearch((String)FacesUtils.getSessionAttribute("typeOfSearch"));
			FacesUtils.removeSessionAttribute("typeOfSearch");
			if(!error.contains("company_error"))
				classicSearchRequest.setAccountCompanyCode(getUserContext().getCompanyCode());
			FacesUtils.removeSessionAttribute("Account_ERR");
			searchType="accountSearchDiv";
			
		}else if(FacesUtils.getSessionAttribute("Agency_ERR")!=null){
			String error = (String)FacesUtils.getSessionAttribute("Agency_ERR");
			classicSearchRequest.setOfficeTypeOfSearch((String)FacesUtils.getSessionAttribute("typeOfSearch"));
			FacesUtils.removeSessionAttribute("typeOfSearch");
			classicSearchRequest.setOfficeID(getIdValueFromError(error));

			FacesUtils.removeSessionAttribute("Agency_ERR");
			searchType="officeSearchDiv";
			
		}else if(FacesUtils.getSessionAttribute("Alpha_ERR")!=null){
			String error = (String)FacesUtils.getSessionAttribute("Alpha_ERR");
			String input=null;
			String firstName = null;
			
			if(FacesUtils.getSessionAttribute("input")!=null){
				input=(String)FacesUtils.getSessionAttribute("input");
				FacesUtils.removeSessionAttribute("input");
			}
			if(FacesUtils.getSessionAttribute("firstName")!=null){
				firstName=(String)FacesUtils.getSessionAttribute("firstName");
				FacesUtils.removeSessionAttribute("firstName");
			}
			classicSearchRequest.setType(getIdValueFromError(error));
			if(classicSearchRequest.getType().equalsIgnoreCase("I")){
				classicSearchRequest.setProducerTypeOfSearch((String)FacesUtils.getSessionAttribute("typeOfSearch"));
				classicSearchRequest.setLastname(input);
				classicSearchRequest.setFirstname(firstName);
			}else if(classicSearchRequest.getType().equalsIgnoreCase("C")){
				classicSearchRequest.setCorporation(input);
			}else if(classicSearchRequest.getType().equalsIgnoreCase("A")){
				classicSearchRequest.setOffice(input);
			}else
				classicSearchRequest.setName(input);
			
			FacesUtils.removeSessionAttribute("typeOfSearch");				
			FacesUtils.removeSessionAttribute("Alpha_ERR");
			searchType="alphaSearchDiv";
			
		}else if(FacesUtils.getSessionAttribute("Tax_ERR")!=null){
			String error = (String)FacesUtils.getSessionAttribute("Tax_ERR");
			classicSearchRequest.setTaxType(getIdValueFromError(error));
			classicSearchRequest.setTaxTypeOfSearch((String)FacesUtils.getSessionAttribute("typeOfSearch"));
			FacesUtils.removeSessionAttribute("typeOfSearch");
			if(error.contains("no_Tax")){
				classicSearchRequest.setTaxID((String)FacesUtils.getSessionAttribute("taxId"));
				FacesUtils.removeSessionAttribute("taxId");
			}
			FacesUtils.removeSessionAttribute("typeOfSearch");
			FacesUtils.removeSessionAttribute("Tax_ERR");
			searchType="taxIDSearchDiv";
			
		}else if(FacesUtils.getSessionAttribute("ERR")!=null){
			String error = (String)FacesUtils.getSessionAttribute("ERR");
			if(error.indexOf(':')!=-1){
				error = error.substring(error.indexOf(':')+1);
			}
			errorUtil.addBundleMessage(error);
			FacesUtils.removeSessionAttribute("ERR");
			
		}else{
			setDefaultSearchValues();
		}
	}
	
	private String getIdValueFromError(String error) {
		String value =null;
		if(error.indexOf(':')!=-1){
			value=error.indexOf(':')==0?"":error.substring(0, error.indexOf(':')).trim();
			error = error.substring(error.indexOf(':')+1);
		}
		errorUtil.addBundleMessage(error);
		return value;
	}
	
	private void setDefaultSearchValues() {
		PPlusUserContext puc= (PPlusUserContext)getUserContext();
		if(puc.getMode()==PPlusUserContext.MODE_PRODUCER){
			Producer producer = ((PPlusUserContext)getUserContext()).getCurrentProducer();
			if(((PPlusUserContext)getUserContext()).hasType())
				classicSearchRequest.setProducerType(((PPlusUserContext)getUserContext()).getType());
			((PPlusUserContext)getUserContext()).setType(null);
			if(producer != null){
				if(classicSearchRequest.getProducerType()!=null && classicSearchRequest.getProducerType().equalsIgnoreCase("P"))
					classicSearchRequest.setProducerID(producer.getProducerId().trim());
				else
					classicSearchRequest.setProducerID(producer.getLegacyId());
				classicSearchRequest.setProducerCompanyCode(producer.getCompanyCode());
				classicSearchRequest.setAccountCompanyCode(producer.getCompanyCode());
				searchType="producerSearchDiv";
				if(((PPlusUserContext)getUserContext()).getTypeOfSearch()!=null){
					classicSearchRequest.setProducerTypeOfSearch(((PPlusUserContext)getUserContext()).getTypeOfSearch());
					setProducerTypeOfSearch(((PPlusUserContext)getUserContext()).getTypeOfSearch());
					classicSearchRequest.setProducerState(((PPlusUserContext)getUserContext()).getLicenseStateCode());
				}
			}
		}else if(puc.getMode()==PPlusUserContext.MODE_POLICY || puc.getMode()==PPlusUserContext.MODE_CASE){
			PolicyCommission policy=((PPlusUserContext)getUserContext()).getCurrentPolicy();
			if(policy != null){
				classicSearchRequest.setAccountID(policy.getPolicyNumber().trim());
				classicSearchRequest.setAccountCompanyCode(policy.getCompanyCode());
				classicSearchRequest.setProducerCompanyCode(policy.getCompanyCode());
				classicSearchRequest.setAccountTypeOfSearch(((PPlusUserContext)getUserContext()).getTypeOfSearch());
				searchType="accountSearchDiv";
			}
		}else if(puc.getMode()==PPlusUserContext.MODE_OFFICE){
			Agency office=((PPlusUserContext)getUserContext()).getCurrentAgency();
			if(office != null){
				classicSearchRequest.setOfficeID(office.getAgencyNumber().trim());
				classicSearchRequest.setOfficeTypeOfSearch(((PPlusUserContext)getUserContext()).getTypeOfSearch());
				searchType="officeSearchDiv";
			}				
		}else if(puc.getMode()==PPlusUserContext.MODE_TAX){
			if(((PPlusUserContext)getUserContext()).hasType())
				classicSearchRequest.setTaxType(((PPlusUserContext)getUserContext()).getType());
			((PPlusUserContext)getUserContext()).setType(null);
			if(((PPlusUserContext)getUserContext()).hasLicenseStateCode())
				classicSearchRequest.setTaxState(((PPlusUserContext)getUserContext()).getLicenseStateCode());
			classicSearchRequest.setTaxID(((PPlusUserContext)getUserContext()).getTaxId());
			classicSearchRequest.setTaxTypeOfSearch(((PPlusUserContext)getUserContext()).getTypeOfSearch());
			searchType="taxIDSearchDiv";
		}
	}
	
	/**
	 */
	public ClassicSearchCustomBackingBean()
	{
		errorUtil = new FacesErrorUtil("com.csc.fsg.life.webapp.pplus.search.DetailedSearchCustom");
	}

	/**
	 * An override of the base class is provided in order to add logic required to sort
	 * the dropdown options.
	 * 
	 * @return A list of options to populate the dropdown <em>Type of Search</em>
	 *         in the Alpha tab of Classic Search Quick Tab.
	 */
	@Override
	public List<SelectItem> getClassicSearchRequestProducerTypeOfSearchOptions()
	{
		@SuppressWarnings("unchecked")
		List<SelectItem> options = super.getClassicSearchRequestProducerTypeOfSearchOptions();
		PropertyComparator.sort(options, new MutableSortDefinition("label", true, true));
		return options;
	}
	
	/**
	 * An override of the base class is provided in order to add logic required to sort
	 * the dropdown options.
	 * 
	 * @return A list of options to populate the dropdown <em>Type of Search</em>
	 *         in the Producer tab of Classic Search Quick Tab.
	 */
	@Override
	public List<SelectItem> getProducerTypeOfSearchOptions()
	{
		@SuppressWarnings("unchecked")
		List<SelectItem> options = super.getProducerTypeOfSearchOptions();
		PropertyComparator.sort(options, new MutableSortDefinition("label", true, true));
		return options;
	}
	
	/**
	 * An override of the base class is provided in order to add logic required to sort
	 * the dropdown options.
	 * 
	 * @return A list of options to populate the dropdown <em>Type of Search</em>
	 *         in the Policy tab of Classic Search Quick Tab.
	 */
	@Override
	public List<SelectItem> getClassicSearchRequestAccountTypeOfSearchOptions()
	{
		@SuppressWarnings("unchecked")
		List<SelectItem> options = super.getClassicSearchRequestAccountTypeOfSearchOptions();
		PropertyComparator.sort(options, new MutableSortDefinition("label", true, true));
		return options;
	}

	/**
	 * An override of the base class is provided in order to add logic required to sort
	 * the dropdown options.
	 * 
	 * @return A list of options to populate the dropdown <em>Type of Search</em>
	 *         in the Tax tab of Classic Search Quick Tab.
	 */
	@Override
	public List<SelectItem> getClassicSearchRequestTaxTypeOfSearchOptions()
	{
		@SuppressWarnings("unchecked")
		List<SelectItem> options = super.getClassicSearchRequestTaxTypeOfSearchOptions();
		PropertyComparator.sort(options, new MutableSortDefinition("label", true, true));
		return options;
	}

	/**
	 * An override of the base class is provided in order to add logic required to sort
	 * the dropdown options.
	 * 
	 * @return A list of options to populate the dropdown <em>Type of Search</em>
	 *         in the Office tab of Classic Search Quick Tab.
	 */
	@Override
	public List<SelectItem> getClassicSearchRequestOfficeTypeOfSearchOptions()
	{
		@SuppressWarnings("unchecked")
		List<SelectItem> options = super.getClassicSearchRequestOfficeTypeOfSearchOptions();
		PropertyComparator.sort(options, new MutableSortDefinition("label", true, true));
		return options;
	}
	
	// Called to implement the search.
	public String search()
    {

		Map<String, String> inputData = buildSearchInput();
		bindParametersMap(inputData);
		String searchType = this.getSearchType();
		try{
			if(searchType.equals("alphaSearchDiv"))
				return performAlphaSearch();
			else if(searchType.equals("producerSearchDiv"))
				return performProducerSearch();
			else if(searchType.equals("taxIDSearchDiv"))
				return performTaxIDSearch();
			else if(searchType.equals("accountSearchDiv"))
				return performAccountSearch();
			else if(searchType.equals("officeSearchDiv"))
				return performOfficeSearch();
		}
		catch(BusinessException bse){
			FacesUtils.setSessionAttribute("ERR","search_error");
			FacesUtils.redirectPage((String)FacesUtils.getSessionAttribute("selectedNavItemUrl"));
			return "";
		}catch (DataAccessException e) {
			FacesUtils.setSessionAttribute("ERR",classicSearchRequest.getType()+":search_error");
			FacesUtils.redirectPage((String)FacesUtils.getSessionAttribute("selectedNavItemUrl"));
			return "";
		}	
    	
		// Should never get here, but add error anyway.
		errorUtil.addBundleMessage("no_search_input");
		return "ERROR";
    }

	/**
	 */
	private Map<String, String> buildSearchInput() 
	{
		Map<String, String> data = new HashMap<String, String>();
		data.put(PRODUCER_ID, classicSearchRequest.getProducerID());	
		return data;
	}	
	
	private String performAlphaSearch() throws BusinessObjectException
	{
		String input=null;
		String firstName=null;
		try
		{
			inquiryRequest = (InquiryRequest)getBean("inquiryRequest");
			inquiryRequest.init(getUserContext());
			inquiryRequest.setCompanyCode(getUserContext().getCompanyCode());
	
			if(classicSearchRequest.getType().equalsIgnoreCase("A")){		//Office
				inquiryRequest.setEnteredRecordType("A");
				if(classicSearchRequest.getOffice()==null || classicSearchRequest.getOffice().trim().equalsIgnoreCase("")){
					FacesUtils.setSessionAttribute("Alpha_ERR",classicSearchRequest.getType()+":no_search_input");
					FacesUtils.redirectPage((String)FacesUtils.getSessionAttribute("selectedNavItemUrl"));
					return "";
				}
				input = classicSearchRequest.getOffice();
				inquiryRequest.setEnteredName(classicSearchRequest.getOffice());			
			}else if(classicSearchRequest.getType().equalsIgnoreCase("C")){	//Corporation
				inquiryRequest.setEnteredRecordType("C");
				if(classicSearchRequest.getCorporation()==null || classicSearchRequest.getCorporation().trim().equalsIgnoreCase("")){
					FacesUtils.setSessionAttribute("Alpha_ERR",classicSearchRequest.getType()+":no_search_input");
					FacesUtils.redirectPage((String)FacesUtils.getSessionAttribute("selectedNavItemUrl"));
					return "";
				}
				input = classicSearchRequest.getCorporation();
				inquiryRequest.setEnteredName(classicSearchRequest.getCorporation());
				((PPlusUserContext)getUserContext()).setTypeOfSearch(classicSearchRequest.getProducerTypeOfSearch());
			}else if(classicSearchRequest.getType().equalsIgnoreCase("I")){			//Producer
				if(classicSearchRequest.getLastname()==null || classicSearchRequest.getLastname().trim().equalsIgnoreCase("")){
					FacesUtils.setSessionAttribute("Alpha_ERR",classicSearchRequest.getType()+":no_lastName_input");
					FacesUtils.setSessionAttribute("firstName", classicSearchRequest.getFirstname());
					FacesUtils.setSessionAttribute("input", "");
					FacesUtils.setSessionAttribute("typeOfSearch", classicSearchRequest.getProducerTypeOfSearch());
					FacesUtils.redirectPage((String)FacesUtils.getSessionAttribute("selectedNavItemUrl"));
					return "";
				}
				input = classicSearchRequest.getLastname();
				firstName = classicSearchRequest.getFirstname();
				inquiryRequest.setEnteredFirstName(classicSearchRequest.getFirstname());
				inquiryRequest.setEnteredName(classicSearchRequest.getLastname());
				((PPlusUserContext)getUserContext()).setTypeOfSearch(classicSearchRequest.getProducerTypeOfSearch());
				inquiryRequest.setEnteredRecordType("I");
			}else {											//"X" All
				if(classicSearchRequest.getName()==null || classicSearchRequest.getName().trim().equalsIgnoreCase("")){
					FacesUtils.setSessionAttribute("Alpha_ERR",classicSearchRequest.getType()+":no_search_input");
					FacesUtils.redirectPage((String)FacesUtils.getSessionAttribute("selectedNavItemUrl"));
					return "";
				}
				input = classicSearchRequest.getName();
				inquiryRequest.setEnteredRecordType("X");
				inquiryRequest.setEnteredName(classicSearchRequest.getName());
			}
	
			ServiceParam param = buildServiceParam();			
			alpSearch = (AlphaSearch)((DetailedSearchService)getService("detailedSearchService")).findAlphaRecords(param, inquiryRequest);
			FacesUtils.removeSessionAttribute("showActiveAgreements");
		}
		catch (BusinessException e)
		{
			FacesUtils.setSessionAttribute("Alpha_ERR",classicSearchRequest.getType()+":no_Alpha");
			FacesUtils.setSessionAttribute("input",input);
			FacesUtils.setSessionAttribute("firstName",firstName);
			FacesUtils.setSessionAttribute("typeOfSearch", classicSearchRequest.getProducerTypeOfSearch());
			FacesUtils.redirectPage((String)FacesUtils.getSessionAttribute("selectedNavItemUrl"));
			return "";
		}
		catch (Exception e)
		{
			FacesUtils.setSessionAttribute("Alpha_ERR",classicSearchRequest.getType()+":search_error");
			FacesUtils.setSessionAttribute("input",input);
			FacesUtils.setSessionAttribute("firstName",firstName);
			FacesUtils.setSessionAttribute("typeOfSearch", classicSearchRequest.getProducerTypeOfSearch());
			FacesUtils.redirectPage((String)FacesUtils.getSessionAttribute("selectedNavItemUrl"));
			return "";
		}finally{
			if(alpSearch==null){
				alpSearch = (AlphaSearch)getBean("alphaSearch");
				alpSearch.init(getUserContext());
			}
		}
		((PPlusUserContext)getUserContext()).clearContext();
		if(inquiryRequest.getEnteredRecordType().equalsIgnoreCase("A")){		//Office
			((PPlusUserContext)getUserContext()).setOfficeAlphaSearchPerformed(true);
		}else if(inquiryRequest.getEnteredRecordType().equalsIgnoreCase("C")){	//Corporation
			((PPlusUserContext)getUserContext()).setCorporateAlphaSearchPerformed(true);
		}else if(inquiryRequest.getEnteredRecordType().equalsIgnoreCase("I")){			//Producer
			((PPlusUserContext)getUserContext()).setIndividualAlphaSearchPerformed(true);
		}else {											//"X" All
			((PPlusUserContext)getUserContext()).setAllAlphaSearchPerformed(true);
		}

		return "ALPHA_SEARCH";
	}
	
	private String performTaxIDSearch()throws DataAccessException
	{		
		String taxId = null; 
		ServiceParam param = buildServiceParam();

		if(classicSearchRequest.getTaxID()==null || classicSearchRequest.getTaxID().trim().equalsIgnoreCase("")){
			FacesUtils.setSessionAttribute("Tax_ERR",classicSearchRequest.getTaxType()+":no_search_input");
			FacesUtils.setSessionAttribute("typeOfSearch", classicSearchRequest.getTaxTypeOfSearch());
			FacesUtils.redirectPage((String)FacesUtils.getSessionAttribute("selectedNavItemUrl"));
			return "";
		}

		if (!classicSearchRequest.getTaxType().equals("T"))
		{
			String npnId = classicSearchRequest.getTaxID();			 
			taxId = getClassicSearchService().findTaxIdforNPN(param , npnId);
			if(taxId.trim().equalsIgnoreCase("")){
				FacesUtils.setSessionAttribute("Tax_ERR",classicSearchRequest.getTaxType()+":no_Tax");
				FacesUtils.setSessionAttribute("taxId",classicSearchRequest.getTaxID());
				FacesUtils.setSessionAttribute("typeOfSearch", classicSearchRequest.getTaxTypeOfSearch());
				FacesUtils.redirectPage((String)FacesUtils.getSessionAttribute("selectedNavItemUrl"));
				return "";
			}
		}
		else
			taxId = classicSearchRequest.getTaxID();
		
		AprModel requestData = (AprModel) getBean("aprModel");
// SHK
		requestData.setMstrCompanyCode("TCC");
		requestData.setTaxNumber(taxId);
// SHK
		requestData.setMstrAgentId(taxId);
		
		List<AprModel> aprList= ((DetailedSearchService)getService("detailedSearchService")).selectByMstrAgtIdFromAPR(getUserContext(), requestData); 
// SHK 09/13/2011 122540
		if (aprList.isEmpty()) {
			aprList = ((DetailedSearchService) getService("detailedSearchService")).selectByTaxIdFromAPR(getUserContext(), requestData);
		}
// SHK 09/13/2011 122540
		if (aprList.isEmpty()){
			FacesUtils.setSessionAttribute("Tax_ERR",classicSearchRequest.getTaxType()+":no_Tax");
			FacesUtils.setSessionAttribute("taxId",classicSearchRequest.getTaxID());
			FacesUtils.setSessionAttribute("typeOfSearch", classicSearchRequest.getTaxTypeOfSearch());
			FacesUtils.redirectPage((String)FacesUtils.getSessionAttribute("selectedNavItemUrl"));
			return "";
		}

		Producer request = (Producer)getBean("producer");
		request.setCompanyCode(aprList.get(0).getCompanyCode());
		request.setMstrAgentId(aprList.get(0).getMstrAgentId());
		request.setProducerId(aprList.get(0).getAgentId());
		Producer producer = ((DetailedSearchService)getService("detailedSearchService")).findProducer(param,request);

		PPlusSessionData sessionData = (PPlusSessionData)getSessionData();
		sessionData.initTax(producer);
		
		((PPlusUserContext)getUserContext()).setTaxId(classicSearchRequest.getTaxID());
		((PPlusUserContext)getUserContext()).setTypeOfSearch(classicSearchRequest.getTaxTypeOfSearch());
		((PPlusUserContext)getUserContext()).setType(classicSearchRequest.getTaxType());
		if(classicSearchRequest.getTaxState()!=null && !classicSearchRequest.getTaxState().trim().equalsIgnoreCase(""))
			((PPlusUserContext)getUserContext()).setLicenseStateCode(classicSearchRequest.getTaxState());
		else
			((PPlusUserContext)getUserContext()).setLicenseStateCode("");
		
		return ((PPlusUserContext)getUserContext()).getTypeOfSearch();
	}

	private String performAccountSearch()throws BusinessException, DataAccessException
	{
		PolicyCommission polComm = (PolicyCommission)getBean("policyCommission");
		boolean polhistAvailable = false ;
		boolean agthistAvailable = false ;
		boolean policyAvailable = false ;
		boolean caseAvailable = false;
		ServiceParam param = buildServiceParam();
		String accountId = DAOUtils.getJustifiedString(classicSearchRequest.getAccountID(), 15);
		String companyCode = classicSearchRequest.getAccountCompanyCode();
		String pageType = classicSearchRequest.getAccountTypeOfSearch();
		PPlusSessionData sessionData = (PPlusSessionData)getSessionData();
		
		System.out.println("Policy Id: " + accountId);
		System.out.println("Page Type: " + pageType);
		
		// Return if Company Code Entered is invalid
		if(companyCode.trim().equalsIgnoreCase("")){
			FacesUtils.setSessionAttribute("Account_ERR",(classicSearchRequest.getAccountID()==null?"":classicSearchRequest.getAccountID()) + ":company_error");
			FacesUtils.setSessionAttribute("typeOfSearch", classicSearchRequest.getAccountTypeOfSearch());
			FacesUtils.redirectPage((String)FacesUtils.getSessionAttribute("selectedNavItemUrl"));
			return "";
		}
		// Return if Policy Number Entered is invalid
		if(accountId==null || accountId.trim().equalsIgnoreCase("")){
			FacesUtils.setSessionAttribute("Account_ERR",":no_search_input");
			FacesUtils.setSessionAttribute("typeOfSearch", classicSearchRequest.getAccountTypeOfSearch());
			FacesUtils.redirectPage((String)FacesUtils.getSessionAttribute("selectedNavItemUrl"));
			return "";
		}
		
		// If search type is 'CASE', Return if PlanId not available
		if(pageType.equalsIgnoreCase("CASE MAINTENANCE") || pageType.equalsIgnoreCase("CASE-SIGNING AGENTS")){
			polComm.setPlanId(accountId);
			polComm.setCompanyCode(companyCode);
			if(!getClassicSearchService().findCaseId(param, polComm)){
				FacesUtils.setSessionAttribute("Account_ERR",classicSearchRequest.getAccountID() + ":no_case");
				FacesUtils.setSessionAttribute("typeOfSearch", classicSearchRequest.getAccountTypeOfSearch());
				FacesUtils.redirectPage((String)FacesUtils.getSessionAttribute("selectedNavItemUrl"));
				return "";
			}else{
				caseAvailable = true;
				sessionData.initCase(polComm);
			}
		}else{			// if not PlanId, the id should be a Policy
			inquiryRequest = (InquiryRequest)getBean("inquiryRequest");
			inquiryRequest.setCompanyCode(companyCode);
			inquiryRequest.setMasterId(accountId);
			try{
				polComm = (PolicyCommission)getClassicSearchService().findPolicy(param, inquiryRequest);
				policyAvailable = true;
				sessionData.initPolicy(polComm);
				if(pageType.equalsIgnoreCase("COVERAGE/SEQUENCE")){
					if(polComm.getPremiumIndicator().equalsIgnoreCase("P")){
						pageType="POLICY_SEQUENCE";
					}else if(polComm.getPremiumIndicator().equalsIgnoreCase("C")){
						pageType="POLICY_COVERAGE";
					}
				}
			}catch(BusinessException e){
				System.out.println("Policy Id: " + accountId + " not found.");
			}
		} 
			
		if(pageType.equalsIgnoreCase("POLHISTORY")){

			// look for it on AGTHIST and specifically look for CAJX transactions 
			AgthistModel agthistModel = (AgthistModel)getBean("agthistModel");
			
			agthistModel.setCompanyCode(companyCode);
			agthistModel.setPolicyNumber(accountId);
			agthistModel.setOriginalTrxCode("CAJX");
			
			System.out.println("Searching AGTHIST");
			
		    List<AgthistModel> agthistRecords = ((DetailedSearchService)getService("detailedSearchService")).selectListFromAGTHIST(getUserContext(), agthistModel);
// SHK 08/25/2011 - use policy history if this policy is available
		    if ((agthistRecords.size() > 0) && !policyAvailable) {
// SHK 08/25/2011 - use policy history if this policy is available
				agthistAvailable = true;
				polComm.setCompanyCode(companyCode);
				polComm.setPolicyNumber(accountId);
				
				// SET PRECALC HISTROY CONTEXT
				sessionData.initPreCalcHistory(polComm);

				quickTabBackingBean.setActiveTab("ClassicSearchSlider");
				// RENDER PRECALC HISTORY PAGE
				pageType = "CAJXHISTORY";
			}else{
				//Look for record in POLHIST
				System.out.println("Policy Id: " + accountId + "on AGTHIST not found. Searching POLHIST");
				PolhistModel polhistModel = (PolhistModel)getBean("polhistModel");
				polhistModel.init(getUserContext());
				polhistModel.setCompanyCode(companyCode);
				polhistModel.setPolicyNumber(accountId);
				
				List<PolhistModel> polhistRecords = ((PolicyHistoryQTService)getBean("policyHistoryQTService")).findPolicyHistory(polhistModel, param);
				if(polhistRecords.size()>0){
					polhistAvailable = true;
				}
			}
		}

		if(policyAvailable || polhistAvailable || agthistAvailable || caseAvailable){
			((PPlusUserContext)getUserContext()).setCompanyCode(companyCode);
			((PPlusUserContext)getUserContext()).setTypeOfSearch(pageType);
			quickTabBackingBean.setActiveTab("PolicyProducerSlider");
		}else{
			FacesUtils.setSessionAttribute("Account_ERR",classicSearchRequest.getAccountID() + ":no_policy");
			FacesUtils.setSessionAttribute("typeOfSearch", classicSearchRequest.getAccountTypeOfSearch());
			FacesUtils.redirectPage((String)FacesUtils.getSessionAttribute("selectedNavItemUrl"));
			return "";
		}
		return pageType;
	}
	
	private String performOfficeSearch()
	throws DataAccessException
	{
		String id ;
		
		PPlusSessionData sessionData = (PPlusSessionData)getSessionData();
		
		id = classicSearchRequest.getOfficeID();
		String page = classicSearchRequest.getOfficeTypeOfSearch();
		
		if(id==null || id.trim().equalsIgnoreCase("")){
			FacesUtils.setSessionAttribute("Agency_ERR","no_search_input");
			FacesUtils.setSessionAttribute("typeOfSearch", page);
			FacesUtils.redirectPage((String)FacesUtils.getSessionAttribute("selectedNavItemUrl"));
			return "";
		}

		System.out.println("Office Id: " + id);

		Agency requestData= (Agency)getBean("agency");
		requestData.setAgencyNumber(id);
		requestData.setCompanyCode(getUserContext().getCompanyCode());
		ServiceParam param = buildServiceParam();
		
		Agency office = getClassicSearchService().findOfficeAgency(param, requestData);
		
		// Deal with null agency.
		if(office==null){
			FacesUtils.setSessionAttribute("Agency_ERR",classicSearchRequest.getOfficeID() + ":no_office");
			FacesUtils.setSessionAttribute("typeOfSearch", page);
			FacesUtils.redirectPage((String)FacesUtils.getSessionAttribute("selectedNavItemUrl"));
			return "";
		}
		
		// Set MODE info of the application
		((PPlusUserContext)getUserContext()).setTypeOfSearch(page);
		((PPlusUserContext)getUserContext()).clearContext();
		sessionData.initAgency(office);
		
		// If the Office slider isn't the currently open one, then open it.
		String activeTab = quickTabBackingBean.getActiveTab();
		if ((activeTab == null) || (activeTab.trim().length() == 0))
			quickTabBackingBean.setActiveTab("ProducerSlider");
		quickTabBackingBean.setActiveTab("ClassicSearchSlider");

		return page;
	}
	
	/**
	   Perform producer search and add producer to context.
	**/
	private String performProducerSearch()
		throws BusinessException
	{
		String id ;
		String compCode = classicSearchRequest.getProducerCompanyCode();
		
		if(compCode.trim().equalsIgnoreCase("")){
			
			FacesUtils.setSessionAttribute("Producer_ERR",(classicSearchRequest.getProducerID()==null?"":classicSearchRequest.getProducerID()) + ":company_error");
			FacesUtils.setSessionAttribute("producerType",classicSearchRequest.getProducerType());
			FacesUtils.setSessionAttribute("typeOfSearch", getProducerTypeOfSearch());
			FacesUtils.redirectPage((String)FacesUtils.getSessionAttribute("selectedNavItemUrl"));
			return "";
		}
		
		ServiceParam param = buildServiceParam();
		
		if (!classicSearchRequest.getProducerType().equals("P"))
		{
			String legacyid = classicSearchRequest.getProducerID().toUpperCase();
			if (!StringUtils.hasText(legacyid))
			{
				FacesUtils.setSessionAttribute("Producer_ERR",classicSearchRequest.getProducerID().toUpperCase() + ":no_search_input");
				FacesUtils.setSessionAttribute("producerType",classicSearchRequest.getProducerType());
				FacesUtils.setSessionAttribute("typeOfSearch", getProducerTypeOfSearch());
				FacesUtils.redirectPage((String)FacesUtils.getSessionAttribute("selectedNavItemUrl"));
				return "";
			}
			
			FacesUtils.setSessionAttribute("producerType",classicSearchRequest.getProducerType());
			id = getClassicSearchService().findProducerIdForLegacyId(param ,compCode, legacyid);
			if (id.equalsIgnoreCase("")){
				FacesUtils.setSessionAttribute("Producer_ERR",classicSearchRequest.getProducerID().toUpperCase() + ":no_legacy");
				FacesUtils.setSessionAttribute("producerType",classicSearchRequest.getProducerType());
				FacesUtils.setSessionAttribute("typeOfSearch", getProducerTypeOfSearch());
				FacesUtils.redirectPage((String)FacesUtils.getSessionAttribute("selectedNavItemUrl"));
				return "";
			}
		}
		else
		{
			id = classicSearchRequest.getProducerID();
			if (!StringUtils.hasText(id))
			{
				FacesUtils.setSessionAttribute("Producer_ERR",classicSearchRequest.getProducerID().toUpperCase() + ":no_search_input");
				FacesUtils.setSessionAttribute("producerType",classicSearchRequest.getProducerType());
				FacesUtils.setSessionAttribute("typeOfSearch", getProducerTypeOfSearch());
				FacesUtils.redirectPage((String)FacesUtils.getSessionAttribute("selectedNavItemUrl"));
				return "";
			}
		}
		
		if(id==null || id.trim().equalsIgnoreCase("")){
			FacesUtils.setSessionAttribute("Producer_ERR",":no_search_input");
			FacesUtils.setSessionAttribute("producerType",classicSearchRequest.getProducerType());
			FacesUtils.setSessionAttribute("typeOfSearch", getProducerTypeOfSearch());
			FacesUtils.redirectPage((String)FacesUtils.getSessionAttribute("selectedNavItemUrl"));
			return "";
		}
		
		System.out.println("Producer Id: " + id);
		
		Producer requestData = (Producer)getBean("producer");
		requestData.setCompanyCode(compCode);
		requestData.setProducerId(id);
		
		Producer producer = ((DetailedSearchService)getService("detailedSearchService")).findProducer(param, requestData);
		
		// Deal with null producer.
		if (producer == null){
			FacesUtils.setSessionAttribute("Producer_ERR",classicSearchRequest.getProducerID() + ":no_producer");
			FacesUtils.setSessionAttribute("producerType",classicSearchRequest.getProducerType());
			FacesUtils.setSessionAttribute("typeOfSearch", getProducerTypeOfSearch());
			FacesUtils.redirectPage((String)FacesUtils.getSessionAttribute("selectedNavItemUrl"));
			return "";
		}
// SHK
		((PPlusUserContext)getUserContext()).setTaxId(producer.getMstrAgentId());
// SHK
		((PPlusUserContext)getUserContext()).setLicenseStateCode(classicSearchRequest.getProducerState());
		((PPlusUserContext)getUserContext()).setTypeOfSearch(getProducerTypeOfSearch());
		((PPlusUserContext)getUserContext()).setType(classicSearchRequest.getProducerType());
		if(!classicSearchRequest.getProducerType().equalsIgnoreCase("P"))
			producer.setLegacyId(classicSearchRequest.getProducerID());
		FacesUtils.removeSessionAttribute("showActiveAgreements");
		PPlusSessionData sessionData = (PPlusSessionData)getSessionData();
		sessionData.initProducer(producer);
		
		// If the Producer slider isn't the currently open one, then open it.
		quickTabBackingBean.setActiveTab("ProducerSlider");
// SHK
		getUserContext().setCompanyCode(compCode);
// SHK
		return getProducerTypeOfSearch();
	}
	
	/**
	 * @return the alpSearch
	 */
	public AlphaSearch getAlpSearch() {
		return alpSearch;
	}
	/**
	 * @param alpSearch the alpSearch to set
	 */
	public void setAlpSearch(AlphaSearch alpSearch) {
		this.alpSearch = alpSearch;
	}
	/**
	 * @return the inquiryRequest
	 */
	public InquiryRequest getInquiryRequest() {
		return inquiryRequest;
	}
	/**
	 * @param inquiryRequest the inquiryRequest to set
	 */
	public void setInquiryRequest(InquiryRequest inquiryRequest) {
		this.inquiryRequest = inquiryRequest;
	}
	
}