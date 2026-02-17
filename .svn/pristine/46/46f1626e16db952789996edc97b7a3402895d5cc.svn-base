package com.csc.fsg.life.webapp.pplus.search;

import java.util.List;

import javax.faces.component.UIComponent;
import javax.faces.component.UIInput;
import javax.faces.context.FacesContext;
import javax.faces.event.ValueChangeEvent;

import org.springframework.dao.DataAccessException;

import com.csc.fsg.life.biz.exception.BusinessException;
import com.csc.fsg.life.biz.service.ServiceManagerException;
import com.csc.fsg.life.biz.service.ServiceParam;
import com.csc.fsg.life.dao.dataaccessor.DAOUtils;
import com.csc.fsg.life.pplus.arch.bo.Agency;
import com.csc.fsg.life.pplus.arch.bo.AgencyImpl;
import com.csc.fsg.life.pplus.arch.bo.AlphaSearch;
import com.csc.fsg.life.pplus.arch.bo.AlphaSearchSearchReturn;
import com.csc.fsg.life.pplus.arch.bo.InquiryRequest;
import com.csc.fsg.life.pplus.arch.bo.Producer;
import com.csc.fsg.life.pplus.arch.bo.ProducerImpl;
import com.csc.fsg.life.pplus.arch.service.ClassicSearchService;
import com.csc.fsg.life.pplus.arch.service.DetailedSearchService;
import com.csc.fsg.life.pplus.context.PPlusUserContext;
import com.csc.fsg.life.webapp.pplus.common.PPlusSessionData;
import com.csc.fsg.life.webapp.sliders.QuickTabBackingBean;
import com.csc.fsg.life.webapp.util.FacesUtils;

public class AlphaSearchCustomBackingBean extends AlphaSearchBackingBean {

	// Inquiry
	InquiryRequest inquiryRequest;
	InquiryRequest inquiryReq;
	AlphaSearch alphaS;
	AlphaSearch alpSearch;
	private QuickTabBackingBean quickTabBackingBean;
	String selectedItem=null;
	String navType=null;
    
	public QuickTabBackingBean getQuickTabBackingBean() {
		return quickTabBackingBean;
	}

	public void setQuickTabBackingBean(QuickTabBackingBean qt) {
		quickTabBackingBean = qt;
	}

	/**
	 * @return the inquiryRequest
	 */
	public InquiryRequest getInquiryRequest() {
		return inquiryRequest;
	}

	/**
	 * @param inquiryRequest
	 *            the inquiryRequest to set
	 */
	public void setInquiryRequest(InquiryRequest inquiryRequest) {
		this.inquiryRequest = inquiryRequest;
	}

	/**
	 * @return the alphaS
	 */
	public AlphaSearch getAlphaS() {
		return alphaS;
	}

	/**
	 * @param alphaS
	 *            the alphaS to set
	 */
	public void setAlphaS(AlphaSearch alphaS) {
		this.alphaS = alphaS;
	}

	public void init() throws BusinessException {
		// Call framework first.
		if(!isInitialized()){
			super.init();

			if (getInquiryRequest() != null)
				navType = getInquiryRequest().getEnteredRecordType();
			else if (getInquiryReq() != null)
				navType = getInquiryReq().getEnteredRecordType();

		}
		if(FacesUtils.getRequestValue("selectedNavItem")==null){
			if (navType != null) {
				if(selectedItem!=null)
					FacesUtils.setRequestAttribute("selectedNavItem", selectedItem);
				else{
					if (navType.equalsIgnoreCase("A")) { // Office
						FacesUtils.setRequestAttribute("selectedNavItem",
								"OfficeAlphaSearch_ID");
					} else if (navType.equalsIgnoreCase("C")) { // Corporation
						FacesUtils.setRequestAttribute("selectedNavItem",
								"CorporateAlphaSearch_ID");
					} else if (navType.equalsIgnoreCase("I")) { // Producer
						FacesUtils.setRequestAttribute("selectedNavItem",
								"IndividualAlphaSearch_ID");
					} else { // "X" All
						FacesUtils.setRequestAttribute("selectedNavItem",
								"AllAlphaSearch_ID");
					}
				}
			}
		}else{
			//Set the table scroller to initial state when moving on a new tab
			alphaSearchSearchReturnDataClearSelectedPage();
			setAlphaSearchSearchReturnSelectedRows("");
		}
		fetchRecords();
	}

	private String fetchRecords() {
		// deListte to business service for fetch processing
		try {
			List<AlphaSearchSearchReturn> list = null;
			// Begin ** SPR 75 ** VA ** Rel 8.02 ** 7/24/2008
			if (alphaS != null)
				list = alphaS.getAlphaSearchSearchReturn();
			else
				list = alpSearch.getAlphaSearchSearchReturn();
			// End ** SPR 75 ** VA ** Rel 8.02 ** 7/24/2008
			selectedItem = (String) FacesUtils
			.getRequestValue("selectedNavItem");
			setPage(selectedItem);
			if (selectedItem.equalsIgnoreCase("OfficeAlphaSearch_ID")) {
				alphaSearch = (AlphaSearch) getBean("alphaSearch");
				alphaSearch.init(getUserContext());
				for (int i = 0; i < list.size(); i++) {
					AlphaSearchSearchReturn alphaSearchSearchReturn = (AlphaSearchSearchReturn) list
							.get(i);
					if (alphaSearchSearchReturn.getRecordType()
							.equalsIgnoreCase("A")) {
						alphaSearch.getAlphaSearchSearchReturn().add(
								alphaSearchSearchReturn);
					}
				}
			} else if (selectedItem.equalsIgnoreCase("CorporateAlphaSearch_ID")) {
				alphaSearch = (AlphaSearch) getBean("alphaSearch");
				alphaSearch.init(getUserContext());
				for (int i = 0; i < list.size(); i++) {
					AlphaSearchSearchReturn alphaSearchSearchReturn = (AlphaSearchSearchReturn) list
							.get(i);
					if (alphaSearchSearchReturn.getRecordType()
							.equalsIgnoreCase("C")) {
						//Begin ** SPR 140 ** 7/31/2008 ** VA ** Rl 8.02
						alphaSearchSearchReturn
								.setTaxNumber(alphaSearchSearchReturn
										.getCorpTaxNumber());
						alphaSearchSearchReturn
								.setTaxSuffix(alphaSearchSearchReturn
										.getCorpTaxSuffix());
						//End ** SPR 140 ** 7/31/2008 ** VA ** Rl 8.02
						alphaSearch.getAlphaSearchSearchReturn().add(
								alphaSearchSearchReturn);
					}
				}
			} else if (selectedItem.equalsIgnoreCase("IndividualAlphaSearch_ID")) {
				alphaSearch = (AlphaSearch) getBean("alphaSearch");
				alphaSearch.init(getUserContext());
				for (int i = 0; i < list.size(); i++) {
					AlphaSearchSearchReturn alphaSearchSearchReturn = (AlphaSearchSearchReturn) list
							.get(i);
					if (alphaSearchSearchReturn.getRecordType()
							.equalsIgnoreCase("I")) {
						// Begin ** SPR 70 ** Rel 8.02 ** 7/21/2008 ** VA
						alphaSearchSearchReturn
								.setCorporateName(alphaSearchSearchReturn
										.getLastName()
										+ " "
										+ alphaSearchSearchReturn
												.getFirstName());
						// End ** SPR 70 ** Rel 8.02 ** 7/21/2008 ** VA
						alphaSearch.getAlphaSearchSearchReturn().add(
								alphaSearchSearchReturn);
					}
				}
			}
			// Begin ** VA ** 7/23/2008 ** SPR 29 ** Rel 8.02
			else if (selectedItem.equalsIgnoreCase("AllAlphaSearch_ID")) {
				alphaSearch = (AlphaSearch) getBean("alphaSearch");
				alphaSearch.init(getUserContext());
				for (int i = 0; i < list.size(); i++) {
					AlphaSearchSearchReturn alphaSearchSearchReturn = (AlphaSearchSearchReturn) list
							.get(i);
					if (alphaSearchSearchReturn.getRecordType()
							.equalsIgnoreCase("A")) {
						alphaSearch.getAlphaSearchSearchReturn().add(
								alphaSearchSearchReturn);
					} else if (alphaSearchSearchReturn.getRecordType()
							.equalsIgnoreCase("C")) {
						//Begin ** SPR 140 ** 7/31/2008 ** VA ** Rl 8.02
						alphaSearchSearchReturn
								.setTaxNumber(alphaSearchSearchReturn
										.getCorpTaxNumber());
						alphaSearchSearchReturn
								.setTaxSuffix(alphaSearchSearchReturn
										.getCorpTaxSuffix());
						//End ** SPR 140 ** 7/31/2008 ** VA ** Rl 8.02
						alphaSearch.getAlphaSearchSearchReturn().add(
								alphaSearchSearchReturn);
					} else if (alphaSearchSearchReturn.getRecordType()
							.equalsIgnoreCase("I")) {
						alphaSearchSearchReturn
								.setCorporateName(alphaSearchSearchReturn
										.getLastName()
										+ " "
										+ alphaSearchSearchReturn
												.getFirstName());
						alphaSearch.getAlphaSearchSearchReturn().add(
								alphaSearchSearchReturn);
					}
				}
			}
			// End ** VA ** 7/23/2008 ** SPR 29 ** Rel 8.02
		} catch (Exception e) {
			String message = "Error ocurred while processing: "
					+ e.getMessage();
			FacesUtils.addErrorMessage(message);
			return "failure";
		}
		return "success";
	}

	/**
	 * @return the alpSearch
	 */
	public AlphaSearch getAlpSearch() {
		return alpSearch;
	}

	/**
	 * @param alpSearch
	 *            the alpSearch to set
	 */
	public void setAlpSearch(AlphaSearch alpSearch) {
		this.alpSearch = alpSearch;
	}

	/**
	 * Maintain a selected record
	 */
	public void alphaSearchSearchReturnSelectedRowChanged(ValueChangeEvent event) throws ServiceManagerException, BusinessException
	{			  
		UIComponent component = event.getComponent();
		if (component instanceof UIInput) {
			UIInput input = (UIInput) component;
			input.updateModel(FacesContext.getCurrentInstance());
		}
		String page = null;
		if (getAlphaSearchSearchReturnSelectedObject() != null) {
			if (getPage().equalsIgnoreCase("AllAlphaSearch_ID"))
			{
				FacesUtils.setRequestAttribute("selectedNavItem","AllAlphaSearch_ID");
				page = "ALPHA_SEARCH";
			}
			else if (getPage().equalsIgnoreCase("CorporateAlphaSearch_ID")
					|| getPage().equalsIgnoreCase("IndividualAlphaSearch_ID"))
				try {
					page = performProducerSearch(
							getAlphaSearchSearchReturnSelectedObject()
									.getAgentId(),
							getAlphaSearchSearchReturnSelectedObject()
									.getCompanyCode());
				} catch (BusinessException e) {
					e.printStackTrace();
				}
			else 					//OfficeAlphaSearch_ID
				page = performAgencySearch(
						getAlphaSearchSearchReturnSelectedObject()
								.getOfficeId(),
						getAlphaSearchSearchReturnSelectedObject()
								.getCompanyCode());
		}

		if (page == null)
			page = "SUMMARY";
// SHK
		getUserContext().setCompanyCode(getAlphaSearchSearchReturnSelectedObject().getCompanyCode());
// SHK
		//return page;
		FacesContext.getCurrentInstance().getApplication().getNavigationHandler().handleNavigation(FacesContext.getCurrentInstance(),null,page);
		FacesContext.getCurrentInstance().renderResponse();
	}
	

	/**
	 * @return the inquiryReq
	 */
	public InquiryRequest getInquiryReq() {
		return inquiryReq;
	}

	/**
	 * @param inquiryReq
	 *            the inquiryReq to set
	 */
	public void setInquiryReq(InquiryRequest inquiryReq) {
		this.inquiryReq = inquiryReq;
	}

	/**
	 * Perform Office Search. Add Agency to the Context
	 * 
	 * @param agency
	 * @param compCode
	 * @return
	 */
	private String performAgencySearch(String agency, String compCode) {
		ServiceParam param = buildServiceParam();

		ClassicSearchService service = (ClassicSearchService) getService("classicSearchService");
		PPlusSessionData sessionData = (PPlusSessionData) getSessionData();

		Agency office = new AgencyImpl();
		office.setAgencyNumber(DAOUtils.getJustifiedString(agency.trim()
				.toUpperCase(), 6));
		office.setCompanyCode(compCode);

		try {
			office = service.findOfficeAgency(param, office);
		} catch (DataAccessException e) {
			e.printStackTrace();
		}
		
		((PPlusUserContext) getUserContext()).clearContext();
		// Set Type Of Search info of the application
		((PPlusUserContext)getUserContext()).setTypeOfSearch("OFFICEMAINTENAN");
		sessionData.initAgency(office);

		// If the Office slider isn't the currently open one, then open it.
		String activeTab = quickTabBackingBean.getActiveTab();
		if ((activeTab == null) || (activeTab.trim().length() == 0))
			quickTabBackingBean.setActiveTab("ProducerSlider");
		quickTabBackingBean.setActiveTab("ClassicSearchSlider");

		return ((PPlusUserContext)getUserContext()).getTypeOfSearch();
	}

	/**
	 * Perform producer search and add producer to context.
	 */
	private String performProducerSearch(String id, String company)
			throws BusinessException {
		ServiceParam param = buildServiceParam();

		// DO the actual search.
		Producer requestData = new ProducerImpl();
		requestData.setCompanyCode(company);
		requestData.setProducerId(id);
		DetailedSearchService service = (DetailedSearchService) getService("detailedSearchService");
		Producer p = service.findProducer(param, requestData);

		// Add producer to user context and set MODE
		((PPlusUserContext) getUserContext()).clearContext();
		PPlusSessionData sessionData = (PPlusSessionData) getSessionData();
		// Set Type Of Search info of the application
		sessionData.initProducer(p);

		quickTabBackingBean.setActiveTab("ProducerSlider");

		// Navigate to page used to fetch and display the data

		return ((PPlusUserContext)getUserContext()).getTypeOfSearch();
	}
}