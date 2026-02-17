package com.csc.fsg.life.webapp.pplus.producer;

import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.List;

import javax.faces.component.UIComponent;
import javax.faces.component.UIInput;
import javax.faces.context.FacesContext;
import javax.faces.event.ValueChangeEvent;

import org.springframework.dao.DataAccessException;

import com.csc.fsg.life.biz.exception.BusinessException;
import com.csc.fsg.life.biz.service.ServiceManagerException;
import com.csc.fsg.life.biz.service.ServiceParam;
import com.csc.fsg.life.common.util.DateHelper;
import com.csc.fsg.life.dao.dataaccessor.DAOUtils;
import com.csc.fsg.life.pplus.arch.bo.AprModel;
import com.csc.fsg.life.pplus.arch.bo.InquiryRequest;
import com.csc.fsg.life.pplus.arch.bo.PolhierModel;
import com.csc.fsg.life.pplus.arch.bo.Producer;
import com.csc.fsg.life.pplus.arch.service.ClassicSearchService;
import com.csc.fsg.life.pplus.arch.service.DetailedSearchService;
import com.csc.fsg.life.pplus.arch.service.PolicyHierarchyService;
import com.csc.fsg.life.pplus.context.PPlusUserContext;
import com.csc.fsg.life.pplus.policy.bo.PolicyCommission;
import com.csc.fsg.life.webapp.pplus.common.PPlusSessionData;
import com.csc.fsg.life.webapp.sliders.QuickTabBackingBean;
import com.csc.fsg.life.webapp.util.FacesErrorUtil;
import com.csc.fsg.life.webapp.util.FacesUtils;
import com.ibatis.common.jdbc.exception.NestedSQLException;

public class ProducerAccountListCustomBackingBean 
	extends ProducerAccountListBackingBean 
{
// SHK
	private FacesErrorUtil errorUtil = null;
// SHK
	private QuickTabBackingBean quickTabBackingBean;
	
	public QuickTabBackingBean getQuickTabBackingBean() { return quickTabBackingBean; }
	public void setQuickTabBackingBean(QuickTabBackingBean qt) { quickTabBackingBean = qt; }

// SHK
	/**
	 * Constructor
	 */
	public ProducerAccountListCustomBackingBean() {
		errorUtil = new FacesErrorUtil("com.csc.fsg.life.webapp.pplus.producer.ProducerAccountListCustom");
	}
// SHK
	@Override
	public void init() 
		throws BusinessException 
	{
		if (isInitialized())
			return;

		super.init();
		
        String typeOfSearch = ((PPlusUserContext) getUserContext()).getTypeOfSearch();
        
		if(typeOfSearch.equals("PRODUCERS") || typeOfSearch.equals("POLICYLIST")){
			String taxId = ((PPlusUserContext)getUserContext()).getTaxId();
			
			// gets a list of APRs
			AprModel requestData = (AprModel) getBean("aprModel");
// SHK
			requestData.setMstrCompanyCode("TCC");
			requestData.setTaxNumber(taxId);
// SHK
			requestData.setMstrAgentId(taxId);
			
			List<AprModel> aprList = new ArrayList<AprModel>();
			try{
				aprList= ((DetailedSearchService) getService("detailedSearchService")).selectByMstrAgtIdFromAPR(getUserContext(), requestData);
			}catch (DataAccessException e)
			{
				String sqlState = ((NestedSQLException) e.getCause())
						.getSQLState();
				FacesUtils.addErrorMessage(sqlErrorUtil.getMessage(sqlState));
			}
			
			//take list and get all Accounts
			Iterator <AprModel> aprIter = aprList.iterator();
			while(aprIter.hasNext())
				populateTaxAccountItemTable((AprModel)aprIter.next());		
			
			setDisplayaActivePolicy(true);
		}
		else
		{
			setDisplayaActivePolicy(true);	 
			populateAccountItemTable();
		}
	}
	private void populateTaxAccountItemTable(AprModel apr) throws BusinessException
	{
		try 
		{	
			ServiceParam param = buildServiceParam();
			
			PolhierModel requestData = (PolhierModel)getBean("polhierModel");
			requestData.setCompanyCode(apr.getCompanyCode());
			requestData.setAgentId(DAOUtils.getJustifiedString(apr.getAgentId(),10));
			
			List<PolhierModel> dataList = new ArrayList<PolhierModel>();
			dataList = ((PolicyHierarchyService) getService("policyHierarchyService")).getAccounts(param, requestData);
			
				if(dataList.size()>0)
				{
					for(int i=0;i<dataList.size();i++)
					{
						if(dataList.get(i).getTerminationDte() == null || dataList.get(i).getTerminationDte().after(new Date(System.currentTimeMillis())))
							polhierModel.add(dataList.get(i));
					}
				}
		}catch (DataAccessException e)
			{
				String sqlState = ((NestedSQLException) e.getCause())
						.getSQLState();
				FacesUtils.addErrorMessage(sqlErrorUtil.getMessage(sqlState));
			}
	}
	/**
	 * Retrieve list of Accounts associated with the current Producer. 
	 */
	private void populateAccountItemTable()
	{
		PPlusUserContext context = (PPlusUserContext) getUserContext();
		ServiceParam param = buildServiceParam();
		Producer producer = context.getCurrentProducer();
		
		PolhierModel model = (PolhierModel) getBean("polhierModel");
		model.setCompanyCode(producer.getCompanyCode());
		model.setAgentId(producer.getProducerId());
// SHK
		String profileCodeValue = getProfileCode();
		if ((profileCodeValue != null) && !profileCodeValue.trim().equals("")) {
			model.setAgentProfile(profileCodeValue);
		}
		String issueStateValue = getIssueState();
		if ((issueStateValue != null) && !issueStateValue.trim().equals("")) {
			model.setIssueState(issueStateValue);
		}
		String policyStatusValue = getPolicyStatus();
		if ((policyStatusValue != null) && !policyStatusValue.trim().equals("")) {
			model.setPolicyStatus(policyStatusValue);
		}
		if (getApplicationSignedStartDate() != null) {
			model.setApplicationSignedStartDate(getApplicationSignedStartDate());
			model.setApplicationSignedEndDate(getApplicationSignedEndDate());
		}
		if (getEffectiveStartDate() != null) {
			model.setEffectiveStartDate(getEffectiveStartDate());
			model.setEffectiveEndDate(getEffectiveEndDate());
		}
// SHK
		try
		{
			PolicyHierarchyService service = (PolicyHierarchyService) getService("policyHierarchyService");
			polhierModel = service.getAccounts(param, model);
			// To display that limit of policy list values reached 1000
						if ((polhierModel != null) && (polhierModel.size() > 999)) {
							FacesUtils.addErrorMessage("Display limit of 100 pages reached for Policy List.  Please refine your search criteria to display additional records.");
						}
			
		}
		catch (BusinessException e)
		{
			FacesUtils.addErrorMessages(e);
			e.printStackTrace();
		}
		
		if (polhierModel == null)
			polhierModel = new ArrayList<PolhierModel>();
	}
	
	public void polhierModelSelectedRowChanged(ValueChangeEvent event) throws ServiceManagerException, BusinessException
	{
		ServiceParam param =  buildServiceParam();
		UIComponent component = event.getComponent();
		if (component instanceof UIInput) {
			UIInput input = (UIInput) component;
			input.updateModel(FacesContext.getCurrentInstance());
		}
		PolhierModel pm = (PolhierModel)getBean("polhierModel");;
		
		if(getPolhierModelSelectedObject()!=null )
			pm = getPolhierModelSelectedObject();
		
		if(pm==null)
		{
			FacesUtils.addErrorMessage("Record Not Selected");
			return ;
		}
		
		Producer producer = ((PPlusUserContext) getUserContext()).getCurrentProducer();
		PolicyCommission policyComm = (PolicyCommission)getBean("policyCommission");
		InquiryRequest inquiryRequest = (InquiryRequest)getBean("inquiryRequest");
		
		inquiryRequest.setMasterId(pm.getPolicyNumber());
		inquiryRequest.setCompanyCode(producer.getCompanyCode());

		try
		{
			policyComm = (PolicyCommission)((ClassicSearchService)getService("classicSearchService")).findPolicy(param, inquiryRequest);
		}
		catch(BusinessException e)
		{
			e.printStackTrace();
		}
		catch(Exception e)
		{
			e.printStackTrace();
		}
		
		// Set MODE info of the application
		((PPlusUserContext)getUserContext()).setCurrentPolicy(policyComm);
		PPlusSessionData sessionData = (PPlusSessionData)getSessionData();
		sessionData.initPolicy(policyComm);
		
		// close the tabs for entry to the page
		FacesUtils.resetManagedBean("QuickTabBackingBean");
		quickTabBackingBean.setActiveTab(null);
		quickTabBackingBean.setWidth(0);
		
		FacesContext.getCurrentInstance().getApplication()
		.getNavigationHandler().handleNavigation(
				FacesContext.getCurrentInstance(), null,
				"GENERAL");
		
		FacesContext.getCurrentInstance().renderResponse();
		//return "GENERAL";
		
	}
	
	public void displayActiveAccountOnly(ValueChangeEvent event) 
		throws ServiceManagerException, BusinessException 
	{
		UIComponent component = event.getComponent();
		if (component instanceof UIInput) 
		{
			UIInput input = (UIInput) component;
			input.updateModel(FacesContext.getCurrentInstance());
		}		
	
		FacesContext.getCurrentInstance().renderResponse();
	}	
		
	@Override	
	public List<PolhierModel> getPolhierModelTableModel()
	{
		@SuppressWarnings("unchecked")
		List<PolhierModel> allRows = super.getPolhierModelTableModel();
		if (!displayaActivePolicy)
			return allRows;
		
		int today = DateHelper.toInt(new Date());
		List<PolhierModel> visibleRows = new ArrayList<PolhierModel>();
		
		for (int i = 0, n = allRows.size(); i < n; i++)
		{
			PolhierModel row = allRows.get(i);
			
			int rowTermDate = 99991231;
			if (row.getTerminationDte() != null)
				rowTermDate = DateHelper.toInt(row.getTerminationDte());
			
			if (rowTermDate > today)
				visibleRows.add(row);
		}		
			
		return visibleRows;
	}
// SHK
	public void processSearch() {
		if ((getApplicationSignedStartDate() != null) && (getApplicationSignedEndDate() == null)) {
			errorUtil.addBundleMessage("application_dates_not_match");
		}
		if ((getApplicationSignedStartDate() == null) && (getApplicationSignedEndDate() != null)) {
			errorUtil.addBundleMessage("application_dates_not_match");
		}
		if ((getEffectiveStartDate() != null) && (getEffectiveEndDate() == null)) {
			errorUtil.addBundleMessage("effective_dates_not_match");
		}
		if ((getEffectiveStartDate() == null) && (getEffectiveEndDate() != null)) {
			errorUtil.addBundleMessage("effective_dates_not_match");
		}
		populateAccountItemTable();
	}
// SHK
}
