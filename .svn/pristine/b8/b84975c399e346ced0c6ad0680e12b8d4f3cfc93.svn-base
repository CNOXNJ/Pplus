package com.csc.fsg.life.webapp.pplus.policy;

import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

import javax.faces.application.NavigationHandler;
import javax.faces.component.UIComponent;
import javax.faces.component.UIInput;
import javax.faces.context.FacesContext;
import javax.faces.event.ValueChangeEvent;
import javax.faces.model.SelectItem;

import org.springframework.dao.DataAccessException;

import com.csc.fsg.life.avm.AllowableValuesHelper;
import com.csc.fsg.life.avm.RulesManagerAvmImpl;
import com.csc.fsg.life.biz.bo.BusinessObjectException;
import com.csc.fsg.life.biz.exception.BusinessException;
import com.csc.fsg.life.biz.exception.BusinessMessage;
import com.csc.fsg.life.biz.service.ServiceManagerException;
import com.csc.fsg.life.biz.service.ServiceParam;
import com.csc.fsg.life.common.util.DateHelper;
import com.csc.fsg.life.dao.dataaccessor.DAOUtils;
import com.csc.fsg.life.pplus.arch.bo.AgthistModel;
import com.csc.fsg.life.pplus.arch.bo.AgthistModelImpl;
import com.csc.fsg.life.pplus.arch.bo.InquiryRequest;
import com.csc.fsg.life.pplus.arch.bo.PolHistPremiumModel;
import com.csc.fsg.life.pplus.arch.bo.PolHistPremiumModelImpl;
import com.csc.fsg.life.pplus.arch.bo.Polhist_asset_based_commModel;
import com.csc.fsg.life.pplus.arch.bo.Polhist_contract_changeModel;
import com.csc.fsg.life.pplus.arch.bo.Polhist_contract_changeModelImpl;
import com.csc.fsg.life.pplus.arch.bo.Polhist_coverage_addModel;
import com.csc.fsg.life.pplus.arch.bo.Polhist_policy_addModel;
import com.csc.fsg.life.pplus.arch.bo.Polhist_policy_addModelImpl;
import com.csc.fsg.life.pplus.arch.service.PendingEventsService;
import com.csc.fsg.life.pplus.arch.service.PolicyHistoryService;
import com.csc.fsg.life.pplus.context.PPlusUserContext;
import com.csc.fsg.life.pplus.policy.bo.PaymentTransaction;
import com.csc.fsg.life.pplus.policy.bo.PolicyCommission;
import com.csc.fsg.life.pplus.policy.copyobject.PaymentTransactionCopyObject;
import com.csc.fsg.life.rules.IRulesManager;
import com.csc.fsg.life.webapp.pplus.producer.ProducerHistoryDetailCustomBackingBean;
import com.csc.fsg.life.webapp.util.FacesErrorUtil;
import com.csc.fsg.life.webapp.util.FacesUtils;
import com.ibatis.common.jdbc.exception.NestedSQLException;

/*
 * Basic backing bean for the PolicyHistory event.
 * Modified by vverma on 04/17/2009 for enhancement Number ENH955 Database Normalization
 * 
 */
public class PolicyHistoryCustomBackingBean extends PolicyHistoryBackingBean {

	private static final String ACCOUNT_HISTORY_DETAIL_BOOKMARK = "AgthistModel";
	protected Object trxObject;
	private boolean isFromProducerDetail = false;
	private FacesErrorUtil errorUtil = null;

	/**
	 * Default constructor.
	 */
	public PolicyHistoryCustomBackingBean() {
		errorUtil = new FacesErrorUtil(
				"com.csc.fsg.life.webapp.pplus.policy.PolicyHistoryCustom");
	}

	public Object getTrxObject() {
		return trxObject;
	}

	public void setTrxObject(Object obj) {
		trxObject = obj;
	}

	/**
	 * Lifecycle method used to initialize any beans prior to page load.
	 * 
	 * @throws BusinessException
	 *             If there is an exception during initialization.
	 */
	@Override
	public void init() throws BusinessException {
		if (isInitialized())
			return;

		super.init();

		isFromProducerDetail = isParameterMapPresent();
		AgthistModel detailKey = null;
		if (isFromProducerDetail)
			detailKey = buildSearchInputFromDetailDisplay();

		populatePolicyHistoryIndex(getSearchType());

		if (detailKey!=null){		
		if (isFromProducerDetail) {
			highlightEvent(detailKey);
			scrollInstruction = ACCOUNT_HISTORY_DETAIL_BOOKMARK;
		 }
		}
	}

	/**
	 * Make any necessary adjustments to the input key data, to ensure, that
	 * when the event index list is displayed, it includes the row corresponding
	 * to the detail event display, which this page is navigating from.
	 */
	private AgthistModel buildSearchInputFromDetailDisplay()
			throws BusinessException {
		@SuppressWarnings("unchecked")
		Map<String, AgthistModel> parameters = (Map<String, AgthistModel>) getParametersMap();
		AgthistModel model = parameters
				.get(ProducerHistoryDetailCustomBackingBean.PRODUCER_DETAIL_KEY);
		// Show reversals, because at this point it is not possible to tell
		// whether or not the original Policy-level event was a reversal.
		showReversals = true;
		return model;
	}

	/**
	 * Highlight the Policy History, and Producer History rows corresponding to
	 * the event identified by <em>detailKey</em>.
	 */
	private void highlightEvent(AgthistModel detailKey)
			throws BusinessException {

		List<PolHistPremiumModel> policyEvents = getPolHistPremiumModelTableModel();
		// Find the Policy History row corresponding to the event identified by
		// detailKey.
		int index = 0;
		for (PolHistPremiumModel policyEvent : policyEvents) {
			if (isEqual(policyEvent.getPolicyNumber(), detailKey
					.getPolicyNumber())
					&& isEqual(policyEvent.getProcessDate(), detailKey
							.getProcessDate())
					&& isEqual(policyEvent.getFileCode(), detailKey
							.getPolicyFileCode())) {
				index++;
				break;
			}
		}

		if (index == 0)
			return;

		// Set data scroller to display the applicable table page, and highlight
		// the Policy History row corresponding to the identified event.

		int pageSize = getPolHistPremiumModelData().getRows();
		getPolHistPremiumModelData().setFirst((index / pageSize) * pageSize);
		setPolHistPremiumModelSelectedRows("PolhistModelData_" + index);

		// Retrieve the list of matching Producer History events.

		populateProducerHistoryIndex();

		List<AgthistModel> producerEvents = getAgthistModelTableModel();

		// Find the Producer History row corresponding to the event identified
		// by detailKey.
		index = -1;
		for (int i = 0, n = producerEvents.size(); i < n; i++) {
			AgthistModel producerEvent = producerEvents.get(i);
			if (isEqual(producerEvent.getAgentId(), detailKey.getAgentId())
					&& isEqual(producerEvent.getAgentFileCode(), detailKey
							.getAgentFileCode())) {
				index = i;
				break;
			}
		}

		// Set data scroller to display the applicable table page,
		// and highlight the row corresponding to the identified event.
		if (index >= 0) {
			int newpageSize = getAgthistModelData().getRows();
			getAgthistModelData().setFirst((index / newpageSize) * newpageSize);
			setAgthistModelSelectedRows("AgthistModelData_" + index);
		}
	}

	private boolean isEqual(Integer policyFileCode, Integer policyFileCode2) {
		return false;
	}

	private boolean isEqual(String policyNumber, String policyNumber2) {
		return false;
	}

	/**
	 * Populate the Policy History data in the index
	 * 
	 */
	private void populatePolicyHistoryIndex(String searchType) {

		polHistPremiumModel.clear();
		PPlusUserContext context = (PPlusUserContext) getUserContext();
		PolicyCommission polComm = context.getCurrentPolicy();
		try {

			PolHistPremiumModel request = (PolHistPremiumModel) getBean("polHistPremiumModel");			
			request.setCompanyCode(polComm.getCompanyCode());
			request.setPolicyNumber(polComm.getPolicyNumber());
			List<PolHistPremiumModel> indexRows = ((PolicyHistoryService) getService("policyHistoryService"))
					.getPolicyHistoryIndexRecords(request, context);

			polHistPremiumModel = new ArrayList<PolHistPremiumModel>();

			for (PolHistPremiumModel indexRow : indexRows) {
// SHK
				Long originalProcessDate = indexRow.getOriginalProcessDate();
				if ((originalProcessDate != null) && originalProcessDate.longValue() > 0) {
					String dateString = originalProcessDate.toString();
					if (dateString.length() == 8) {
						Calendar cal = Calendar.getInstance();
						cal.set(Calendar.YEAR, Integer.parseInt(dateString.substring(0, 4)));
						cal.set(Calendar.MONTH, Integer.parseInt(dateString.substring(4, 6)) - 1);
						cal.set(Calendar.DAY_OF_MONTH, Integer.parseInt(dateString.substring(6, 8)));
						indexRow.setProcessDate(cal.getTime());
					}
				}
// SHK
				// Checks if a custom search needs to be done.
				if (searchType.equalsIgnoreCase("B")) {
					if (getDateSearchType() != null) {
						if (getDateSearchType().equalsIgnoreCase("E")) {
							if (indexRow.getEffectiveDate() == null)
								continue;
// SHK
							if (((getStartDate() != null) && indexRow.getEffectiveDate().before(getStartDate()))
							 || ((getEndDate() != null) && indexRow.getEffectiveDate().after(getEndDate())))
// SHK
								continue;
						} else if (getDateSearchType().equalsIgnoreCase("P")) {
							if (indexRow.getProcessDate() == null)
								continue;
// SHK
							if (((getStartDate() != null) && indexRow.getProcessDate().before(getStartDate()))
							 || ((getEndDate() != null) && indexRow.getProcessDate().after(getEndDate())))
// SHK
								continue;
						}
					}

					if ((getCoverageSeqCode() == null
							|| getCoverageSeqCode().equalsIgnoreCase("All") || indexRow
							.getCoverageSequenceNo().equalsIgnoreCase(
									getCoverageSeqCode()))
							&& (getEvents() == null
									|| getEvents().equalsIgnoreCase("")
									|| getEvents().trim().equalsIgnoreCase("") || getEvents()
									.equalsIgnoreCase(indexRow.getTrxCode().trim())))
						polHistPremiumModel.add(indexRow);
				} else {
					polHistPremiumModel.add(indexRow);
				}
			}
		} catch (BusinessException e) {
			FacesUtils.addErrorMessages(e);
			e.printStackTrace();
		}
	}

	/**
	 * Populate the Producer History data in the index
	 * 
	 */
	private void populateProducerHistoryIndex() {
		
		AgthistModel inquiryRequest = (AgthistModel) getBean("agthistModel");		
		PPlusUserContext context = (PPlusUserContext) getUserContext();
		PolicyCommission policyCommissionRecord = ((PPlusUserContext) getUserContext())
				.getCurrentPolicy();
		try {
			inquiryRequest.setCompanyCode(getUserContext().getCompanyCode());
			inquiryRequest.setPolicyNumber(DAOUtils.getJustifiedString(
					policyCommissionRecord.getPolicyNumber().trim(), 15));
			inquiryRequest
					.setPolicyFileCode(getPolHistPremiumModelSelectedObject()
							.getFileCode());

			agthistModel = ((PolicyHistoryService) getService("policyHistoryService"))
					.getfetchProducerHistoryRecords(inquiryRequest, context);

		} catch (ServiceManagerException e) {
			FacesUtils.addErrorMessage(e.getMessage());
		} catch (BusinessException e) {
			for (BusinessMessage message : e.getMessages()) {
				if (!message.getCode().equalsIgnoreCase("C504"))
					FacesUtils.addErrorMessage(message.getMessage());
			}

		} finally {

			if (polHistPremiumModel == null)
				polHistPremiumModel = new ArrayList<PolHistPremiumModel>();
		}
// SHK
		try {
			String reversalCode = (getPolHistPremiumModelSelectedObject().getReversalCode());
			setBooleanReversalCode(reversalCode);
			if (reversalCode != null) {
				Map<String, String> keys = AllowableValuesHelper.createKeys(getUserContext(), false);
				IRulesManager rulesManager = RulesManagerAvmImpl.getInstance();
				Map<String, String> coreAndDisplayDomain = rulesManager.getCoreAndDisplayValues("REVERSALCODE", keys);
				Iterator<Map.Entry<String, String>> i = coreAndDisplayDomain.entrySet().iterator();
				while (i.hasNext()) {
					Map.Entry<String, String> me = i.next();
					if (me.getKey().toString().equalsIgnoreCase(reversalCode)) {
						setBooleanReversalCode(me.getValue().toString());
					}
				}
			}
		}
		catch (Exception e) {
			setBooleanReversalCode("");
		}

		String premiumCategory = getPremiumCategory();
		if (premiumCategory != null) {
			Map<String, String> keys = AllowableValuesHelper.createKeys(getUserContext(), false);
			IRulesManager rulesManager = RulesManagerAvmImpl.getInstance();
			Map<String, String> coreAndDisplayDomain = rulesManager.getCoreAndDisplayValues("PremiumCategory", keys);
			Iterator<Map.Entry<String, String>> i = coreAndDisplayDomain.entrySet().iterator();
			while (i.hasNext()) {
				Map.Entry<String, String> me = i.next();
				if (me.getKey().toString().equalsIgnoreCase(premiumCategory)) {
					setPremiumCategory(me.getValue().toString());
				}
			}
		}
// SHK
	}

	/**
	 * Search option changed
	 * 
	 */
	public void searchOptionChanged(ValueChangeEvent event) {
		
		UIComponent component = event.getComponent();
		
		if (component instanceof UIInput) {
			UIInput input = (UIInput) component;
			input.updateModel(FacesContext.getCurrentInstance());
		}
		if (getSearchType().equalsIgnoreCase("A")) {
			agthistModel.clear();
			emptyfillDetails();			
			populatePolicyHistoryIndex("A");
		}
		agthistModel.clear();
		emptyfillDetails();
		polHistPremiumModelDataClearSelectedPage();
		setPolHistPremiumModelSelectedRows("");
		resetSearchCriteria();
		FacesUtils.redirectPage(FacesUtils.getCurrentViewId());
		FacesContext.getCurrentInstance().renderResponse();
	}

	/**
	 * Reversal Ind. CheckBox click event
	 * 
	 * @param event
	 * @throws BusinessObjectException
	 */
	public void showReversalIndChanged(ValueChangeEvent event)
			throws BusinessObjectException {

		UIComponent component = event.getComponent();
		if (component instanceof UIInput) {
			UIInput input = (UIInput) component;
			input.updateModel(FacesContext.getCurrentInstance());
		}

		polHistPremiumModelDataClearSelectedPage();
		setPolHistPremiumModelSelectedRows("");
		agthistModelDataClearSelectedPage();
		setAgthistModelSelectedRows("");
	}

	@Override
	public List<PolHistPremiumModel> getPolHistPremiumModelTableModel()
	{
		@SuppressWarnings("unchecked")
		List<PolHistPremiumModel> allRows = super.getPolHistPremiumModelTableModel();
		if (showReversals)
			return allRows;	

		List<PolHistPremiumModel> visibleRows = new ArrayList<PolHistPremiumModel>();
		for (PolHistPremiumModel row : allRows)
			if(!(row.getReversalCode().equalsIgnoreCase("R")|| row.getReversalCode().equalsIgnoreCase("S")))
			
				visibleRows.add(row);

		polHistPremiumModelTableModel = visibleRows;
		return visibleRows;
		
	} 
	
	/**
	 * Process Search with search type
	 * 
	 */
	public String processSearch() {
		if (getSearchType().equalsIgnoreCase("B")) {
			if (preSearchValidation().equalsIgnoreCase("fail"))
				return "POLHISTORY";

			polHistPremiumModelDataClearSelectedPage();
			setPolHistPremiumModelSelectedRows("");
			agthistModelDataClearSelectedPage();
			setAgthistModelSelectedRows("");
			agthistModel.clear();
			emptyfillDetails();
			populatePolicyHistoryIndex("B");
		}
		return "POLHISTORY";
	}

	/**
	 * Process Reverse event
	 * 
	 */	
	public String processReverseEvent() {
		PolHistPremiumModel data = getPolHistPremiumModelSelectedObject();
		InquiryRequest inquiryRequest = (InquiryRequest) getBean("inquiryRequest");
		ServiceParam param = buildServiceParam();
		String event = data.getTrxCode();

		try {
			inquiryRequest.setCompanyCode(getUserContext().getCompanyCode());
			inquiryRequest.setRecordType("P");// for event reversal
			inquiryRequest.setPplusPolNum(DAOUtils.getJustifiedString(data
					.getPolicyNumber().trim(), 15));
			inquiryRequest.setPolicyFileCode(data.getFileCode().longValue());
			inquiryRequest.setHistoryProcessDate(data.getProcessDate());

			trxObject = ((PendingEventsService) getService("pendingEventsService"))
					.inquiryTrxArea(param, inquiryRequest);
		} catch (BusinessException e) {
			FacesUtils.addErrorMessage(e.getMessage());
		}
		// CPK, CPW, CHR, CPH
		if (event.equalsIgnoreCase("Cpw")) {
			/** Render The Page */
			return "ProducerChange";
		} else if (event.equalsIgnoreCase("Cpd")) {
			/** Render The Page */
			return "ADVANCESPOL";
		} else if (event.equalsIgnoreCase("Cpk")) {
			/** Render The Page */
			return "ADJUSTMENT";
		} else if (event.equalsIgnoreCase("Cph")) {
			/** Render The Page */
			return "ProducerReplacement";
		} else if (event.equalsIgnoreCase("Chr")) {
			/** Render The Page */
			return "HierarchyReplacement";
		}
		// else if (event.equalsIgnoreCase("Na")) {
		// /** Render The Page */
		// return "DEPOSITS" ;
		// }

		return "POLHISTORY";
	}

	/**
	 * Validations for the Dates
	 * 
	 */

	private String preSearchValidation() {
		String result = "pass";

		if (getSearchType().equalsIgnoreCase("B")) {
			if (getDateSearchType() != null) {
				if (getStartDate() == null) {
					FacesUtils.addErrorMessage("startDate", errorUtil
							.getMessage("invalid_strt_dte"));
					result = "fail";
// SHK
					return result;
// SHK
				}

				if (getEndDate() == null) {
					FacesUtils.addErrorMessage("endDate", errorUtil
							.getMessage("invalid_end_dte"));
					result = "fail";
					return result;
				}

				if (getStartDate().after(getEndDate())) {
					FacesUtils.addErrorMessage("endDate", errorUtil
							.getMessage("end_dte_lt_strt_dte"));
					result = "fail";
				}
			}
		}
		return result;
	}

	/**
	 * Populated the data when Producer History Index is selected
	 * 
	 */

	public void agthistModelSelectedRowChanged(ValueChangeEvent event) {
		AgthistModel record = null;
		UIComponent component = event.getComponent();

		if (component instanceof UIInput) {
			UIInput input = (UIInput) component;
			input.updateModel(FacesContext.getCurrentInstance());
		}

		if (!getAgthistModelSelectedRows().trim().equalsIgnoreCase(""))
			record = getAgthistModelSelectedObject();

		if (record != null) {

			buildHistoryDetailKey(record);
			FacesContext facesContext = FacesContext.getCurrentInstance();
			NavigationHandler navigator = facesContext.getApplication()
					.getNavigationHandler();
			navigator.handleNavigation(facesContext, null,
					"PRODUCER_HISTORY_DETAIL");
		} else {

			populateProducerHistoryIndex();
			FacesContext.getCurrentInstance().getApplication()
					.getNavigationHandler().handleNavigation(
							FacesContext.getCurrentInstance(), null,
							"AgthistModelDistributionDetails");
			FacesContext.getCurrentInstance().renderResponse();
		}

		agthistModelDataClearSelectedPage();
		setAgthistModelSelectedRows("");

	}

	/**
	 * Populated the data when Policy History Index is selected Data populated
	 * in the Producer History Index Data populated in the Policy details
	 * fields.
	 * 
	 */

	public void polHistPremiumModelSelectedRowChanged(ValueChangeEvent event) {
		/**
		 * User selected a record from the Policy index... show them the detail
		 */

		PolHistPremiumModel record = null;
		UIComponent component = event.getComponent();

		if (component instanceof UIInput) {
			UIInput input = (UIInput) component;
			input.updateModel(FacesContext.getCurrentInstance());
		}
		
		scrollInstruction = ACCOUNT_HISTORY_DETAIL_BOOKMARK;
		String PolHistPremiumModel_SelectedRows = getPolHistPremiumModelSelectedRows();

		if (!PolHistPremiumModel_SelectedRows.trim().equalsIgnoreCase(""))
			record = getPolHistPremiumModelSelectedObject();

		if (record != null) {
			fillDetails(record);

			String trxCode = record.getTrxCode();
			record.setTrxCode(trxCode.trim());

			setPlanCode("");
			setNumberOfLives("");
			setIssueState("");
			
			if (record.getTrxCode().equalsIgnoreCase("EA")
					|| record.getTrxCode().equalsIgnoreCase("ER")
					|| record.getTrxCode().equalsIgnoreCase("NEA")
					|| record.getTrxCode().equalsIgnoreCase("RPEA")) {
				setPolHistoryDetails();
			}
			if (record.getTrxCode().equalsIgnoreCase("GS")
					|| record.getTrxCode().equalsIgnoreCase("NGS")){	
			setCoverageHistoryDetails();
			}			
			if (record.getTrxCode().equalsIgnoreCase("LCI")) {
				setHistoryDetails();
			}
			if (record.getTrxCode().equalsIgnoreCase("ABC")) {
			    setPolicyAssetBasedCommHistoryDetails();
			}
			
			populateProducerHistoryIndex();
// SHK 2/14/2012 124778
			if (getPlanCode().trim().equals("")) {
				setPlanCode(record.getPlanCode());
			}
// SHK 2/14/2012 124778
		}
	}

	/**
	 * Build key information for navigation to Producer History Detail page.
	 */
	private void buildHistoryDetailKey(AgthistModel record) {
		AgthistModel keyModel = (AgthistModel) getBean("agthistModel");
		keyModel.setCompanyCode(getUserContext().getCompanyCode());
		keyModel.setPolicyNumber(record.getPolicyNumber());
		keyModel.setPolicyFileCode(new Integer(record.getPolicyFileCode()
				.intValue()));
		keyModel.setProcessDate(record.getProcessDate());
		keyModel.setAgentId(record.getAgentId());
		keyModel.setAgentFileCode(new Integer(record.getAgentFileCode()
				.intValue()));

		Map<String, AgthistModel> param = new HashMap<String, AgthistModel>();
		param.put(ProducerHistoryDetailCustomBackingBean.PRODUCER_DETAIL_KEY,
				keyModel);
		bindParametersMap(param);
		isFromProducerDetail = true;
	}
	
	/**
	 * Resetting the fields for Search options
	 * 
	 */

	private void resetSearchCriteria() {
		setCoverageSeqCode("");
		setEvents("");
		setDateSearchType(null);
		setStartDate(null);
		setEndDate(null);
	}

	/**
	 * Build list of choices for coverageSeqCode. *
	 * 
	 * @return the list of choices.
	 */
	@Override
	public List<SelectItem> getCoverageSeqCodeOptions() {
		List<SelectItem> covSeqList = new ArrayList<SelectItem>();

		covSeqList.add(new SelectItem("All", "All"));

		for (int i = 1; i < 100; i++) {
			if (i < 10)
				covSeqList.add(new SelectItem("0" + new Integer(i).toString(),
						"0" + new Integer(i).toString()));
			else
				covSeqList.add(new SelectItem(new Integer(i).toString(),
						new Integer(i).toString()));
		}

		return covSeqList;
	}

	/**
	 * @return A flag indicating whether the <em>History Detail</em> button
	 *         should be rendered.
	 */
	public boolean isProducerHistoryDetailButtonVisible() {
		return isFromProducerDetail && !agthistModel.isEmpty()
				&& getPolHistPremiumModelSelectedObject()!= null;
	}

	/**
	 * Respond to a click on the <em>History Detail</em> button.
	 * 
	 * @return A string literal used for JSF navigation.
	 */
	public String showProducerHistoryDetail() {
		AgthistModel row = getAgthistModelSelectedObject();

		if (row == null) {
			return null;
		} else {
			buildHistoryDetailKey(row);
			scrollInstruction = ACCOUNT_HISTORY_DETAIL_BOOKMARK;
			return "PRODUCER_HISTORY_DETAIL";
		}

	}

	/**
	 * A utility method used to determine if two dates are equal, taking into
	 * account the possibility that one or both of them may be null.
	 */
	private boolean isEqual(Date d1, Date d2) {
		if (d1 == null && d2 == null)
			return true;

		if (d1 == null || d2 == null)
			return false;

		return DateHelper.toInt(d1) == DateHelper.toInt(d2);
	}

	/**
	 * Fill the Policy detail fields
	 * 
	 */

	private void fillDetails(PolHistPremiumModel model) {

		setEffectiveDate(model.getEffectiveDate());
		setProcessDate(model.getProcessDate());
		setTrxCode(model.getTrxCode());
		setTrxAmount(model.getTrxAmount());
		if (model.getFundNumber()==null)
		{
			model.setFundNumber("");
		}			
		setFundNumber(model.getFundNumber().toString());
		setReversalFileCode(model.getReversalFileCode());
		if (model.getFileCode()==null)
		{
			model.setFileCode(0);
		}		
		setFileCode(model.getFileCode().toString());
		setCoverageSequenceNo(model.getCoverageSequenceNo());
		setAdmnPostNumber(model.getAdmnPostNumber());
		setBasisAmount(model.getBasisAmount());
		setContraPremiumInd(model.getContraPremiumInd());
		setTen35Ind(model.getTen35Indicator());
		setInsuredLastName(model.getInsuredLastName());
// SHK
		setPremiumCategory(model.getPremiumCategory());
// SHK
// SHK 2/14/2012 124778
		setPlanCode(model.getPlanCode());
		setCoverageQualifier(model.getCoverageQualifier());
// SHK 2/14/2012 124778
	}

	/**
	 * Empty the Policy detail fields
	 * 
	 */

	private void emptyfillDetails() {

		fillDetails((PolHistPremiumModel) getBean("polHistPremiumModel"));
		setPlanCode("");
		setNumberOfLives("");
		setIssueState("");
	}

	/**
	 * Setting the Policy details fields for the Transaction.
	 * 
	 */

	private void setPolHistoryDetails() {
		Polhist_policy_addModel polhistAddModel = null;
		Polhist_policy_addModel inquiryRequest = (Polhist_policy_addModel) getBean("polhist_policy_addModel");		
		PPlusUserContext context = (PPlusUserContext) getUserContext();
		PolicyCommission policyCommissionRecord = ((PPlusUserContext) getUserContext())
				.getCurrentPolicy();
		try {
			inquiryRequest.setCompanyCode(getUserContext().getCompanyCode());
			inquiryRequest.setPolicyNumber(DAOUtils.getJustifiedString(
					policyCommissionRecord.getPolicyNumber().trim(), 15));
			inquiryRequest.setFileCode(getPolHistPremiumModelSelectedObject()
					.getFileCode());

			polhistAddModel = (Polhist_policy_addModel) ((PolicyHistoryService) getService("policyHistoryService"))
					.getPolicyAddDetails(inquiryRequest, context);
			if (polhistAddModel != null) {
				setNumberOfLives(polhistAddModel.getNumberOfLives().toString());
				setIssueState(polhistAddModel.getIssueState());
				setPlanCode(polhistAddModel.getCoveragePlanCode());
			}
		} catch (BusinessException e) {
			FacesUtils.addErrorMessages(e);
			saveMessages();
		} catch (DataAccessException e) {
			String sqlState = ((NestedSQLException) e.getCause()).getSQLState();
			FacesUtils.addErrorMessage(sqlErrorUtil.getMessage(sqlState));
		}
	}

	/**
	 * Setting the Policy details fields for the Transaction LCI
	 * 
	 */

	private void setHistoryDetails() {
		Polhist_contract_changeModel polContractModel = null;
		Polhist_contract_changeModel inquiryRequest = (Polhist_contract_changeModel) getBean("polhist_contract_changeModel");		
		PPlusUserContext context = (PPlusUserContext) getUserContext();
		PolicyCommission policyCommissionRecord = ((PPlusUserContext) getUserContext())
				.getCurrentPolicy();
		try {
			inquiryRequest.setCompanyCode(getUserContext().getCompanyCode());
			inquiryRequest.setPolicyNumber(DAOUtils.getJustifiedString(
					policyCommissionRecord.getPolicyNumber().trim(), 15));
			inquiryRequest.setFileCode(getPolHistPremiumModelSelectedObject()
					.getFileCode());

			polContractModel = (Polhist_contract_changeModel) ((PolicyHistoryService) getService("policyHistoryService"))
					.getPolicyContractDetails(inquiryRequest, context);
			if (polContractModel != null) {
				setIssueState(polContractModel.getIssueState());
				setNumberOfLives(polContractModel.getNumberOfLives().toString());
				setInsuredLastName(polContractModel.getInsuredLastName());
			}
		} catch (BusinessException e) {
			FacesUtils.addErrorMessages(e);
			saveMessages();
		} catch (DataAccessException e) {
			String sqlState = ((NestedSQLException) e.getCause()).getSQLState();
			FacesUtils.addErrorMessage(sqlErrorUtil.getMessage(sqlState));
		}
	}

	/**
	 * Setting the Policy details fields for the Transaction GS And NGS
	 * 
	 */

	private void setCoverageHistoryDetails() {
		Polhist_coverage_addModel polCoverageModel = null;
		Polhist_coverage_addModel inquiryRequest = (Polhist_coverage_addModel) getBean("polhist_coverage_addModel");		
		PPlusUserContext context = (PPlusUserContext) getUserContext();
		PolicyCommission policyCommissionRecord = ((PPlusUserContext) getUserContext())
				.getCurrentPolicy();
		try {
			inquiryRequest.setCompanyCode(getUserContext().getCompanyCode());
			inquiryRequest.setPolicyNumber(DAOUtils.getJustifiedString(
					policyCommissionRecord.getPolicyNumber().trim(), 15));
			inquiryRequest.setFileCode(getPolHistPremiumModelSelectedObject()
					.getFileCode());

			polCoverageModel = (Polhist_coverage_addModel) ((PolicyHistoryService) getService("policyHistoryService"))
					.getPolicyCoverageDetails(inquiryRequest, context);
			if (polCoverageModel != null) {
				setIssueState(polCoverageModel.getCovIssueState());
				setPlanCode(polCoverageModel.getCoveragePlanCode());
				setInsuredLastName(polCoverageModel.getInsuredLastName());
			}
		} catch (BusinessException e) {
			FacesUtils.addErrorMessages(e);
			saveMessages();
		} catch (DataAccessException e) {
			String sqlState = ((NestedSQLException) e.getCause()).getSQLState();
			FacesUtils.addErrorMessage(sqlErrorUtil.getMessage(sqlState));
		}
	}

	/**
	 * Setting the Policy details fields for the Transaction ABC
	 * 
	 */
	
	private void setPolicyAssetBasedCommHistoryDetails() {
		Polhist_asset_based_commModel polAssetBasedCommModel = null;
		Polhist_asset_based_commModel inquiryRequest = (Polhist_asset_based_commModel) getBean("polhist_asset_based_commModel");		
		PPlusUserContext context = (PPlusUserContext) getUserContext();
		PolicyCommission policyCommissionRecord = ((PPlusUserContext) getUserContext())
				.getCurrentPolicy();
		try {
			inquiryRequest.setCompanyCode(getUserContext().getCompanyCode());
			inquiryRequest.setPolicyNumber(DAOUtils.getJustifiedString(
					policyCommissionRecord.getPolicyNumber().trim(), 15));
			inquiryRequest.setFileCode(getPolHistPremiumModelSelectedObject()
					.getFileCode());

			polAssetBasedCommModel = (Polhist_asset_based_commModel) ((PolicyHistoryService) getService("policyHistoryService"))
					.getPolicyAssetBasedCommDetails(inquiryRequest, context);
			if (polAssetBasedCommModel != null) {				
				setPlanCode(polAssetBasedCommModel.getPlanCode());				
			}
		} catch (BusinessException e) {
			FacesUtils.addErrorMessages(e);
			saveMessages();
		} catch (DataAccessException e) {
			String sqlState = ((NestedSQLException) e.getCause()).getSQLState();
			FacesUtils.addErrorMessage(sqlErrorUtil.getMessage(sqlState));
		}
	}
		
}