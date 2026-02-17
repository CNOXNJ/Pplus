package com.csc.fsg.life.webapp.pplus.policy;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

import javax.faces.component.UIComponent;
import javax.faces.component.UIInput;
import javax.faces.context.FacesContext;
import javax.faces.event.ValueChangeEvent;
import javax.faces.model.SelectItem;

import org.springframework.dao.DataAccessException;

import com.csc.fsg.life.biz.bo.BusinessObjectException;
import com.csc.fsg.life.biz.exception.BusinessException;
import com.csc.fsg.life.biz.service.ServiceManagerException;
import com.csc.fsg.life.biz.service.ServiceParam;
import com.csc.fsg.life.dao.dataaccessor.DAOUtils;
import com.csc.fsg.life.pplus.arch.bo.AprModel;
import com.csc.fsg.life.pplus.arch.bo.InquiryRequest;
import com.csc.fsg.life.pplus.arch.bo.Polhies1Model;
import com.csc.fsg.life.pplus.arch.bo.ValidationIndex;
import com.csc.fsg.life.pplus.arch.service.DetailedSearchService;
import com.csc.fsg.life.pplus.arch.service.PolicyAdjustmentsService;
import com.csc.fsg.life.pplus.arch.service.PolicyHierarchyReplacementService;
import com.csc.fsg.life.pplus.arch.service.PolicyProducerChangeService;
import com.csc.fsg.life.pplus.context.PPlusUserContext;
import com.csc.fsg.life.pplus.policy.bo.PolicyHierarchyRecord;
import com.csc.fsg.life.pplus.policy.bo.PolicyHierarchyRecords;
import com.csc.fsg.life.pplus.policy.bo.PolicyHierarchyRecordsPolicyHierarchy;
import com.csc.fsg.life.pplus.policy.bo.ProducerGroupRecords;
import com.csc.fsg.life.pplus.policy.bo.ProducerGroupRecordsProducerGroups;
import com.csc.fsg.life.pplus.policy.bo.ProducerGroupRecordsProducerGroupsProducerRecord;
import com.csc.fsg.life.webapp.pplus.producer.LicenseIndicatorUtility;
import com.csc.fsg.life.webapp.util.FacesErrorUtil;
import com.csc.fsg.life.webapp.util.FacesUtils;
import com.csc.fsg.life.webapp.util.SelectHelper;
import com.ibatis.common.jdbc.exception.NestedSQLException;

public class PolicyProducerCustomBackingBean extends PolicyProducerBackingBean{
	
	private ProducerGroupRecordsProducerGroups records;
	String prodGrp;	
	String comp;//C55964 START
	
	List<SelectItem> generalGroup = new ArrayList<SelectItem>();
	List<SelectItem> generalRole = new ArrayList<SelectItem>();
	List<SelectItem> generalProducer = new ArrayList<SelectItem>();
	private FacesErrorUtil errorUtil = null;
	/**
	 * Default constructor.
	 */
	public PolicyProducerCustomBackingBean()
	{
		errorUtil = new FacesErrorUtil("com.csc.fsg.life.webapp.pplus.policy.PolicyProducerCustom");
	}
	
	public void init()	throws BusinessException
	{
		if(isInitialized())
			return ;
		
		super.init();
		comp = getUserContext().getCompanyCode();
		producerGroupRecordsProducerGroups = (ProducerGroupRecordsProducerGroups)getBean("producerGroupRecordsProducerGroups");
		producerGroupRecordsProducerGroups.init(getUserContext());
		
		prodGrp = (String)FacesUtils.getRequestValue("prodGrp");
		if(prodGrp != null){
			setSearchRadio("B");
			setGeneral_Gp(prodGrp);
		}
		else
			setSearchRadio("A");

		fetchProducerGroups();
	
	}
	
	private String fetchProducerGroups() throws BusinessException
	{
		ServiceParam param = buildServiceParam();
		savingCompanyCode = comp;//C55964 
		try
		{
			policyHierarchyRecords = (PolicyHierarchyRecords)getBean("policyHierarchyRecords");
			String agentName = "";
			String agentId ;
			InquiryRequest inquiryRequest = (InquiryRequest)getBean("inquiryRequest");
			inquiryRequest.init(getUserContext());
			inquiryRequest.setCompanyCode(getUserContext().getCompanyCode());
			inquiryRequest.setMasterId(DAOUtils.getJustifiedString(((PPlusUserContext)getUserContext()).getCurrentPolicy().getPolicyNumber().trim(), 15));
			
			ProducerGroupRecords producerGroupRecords = (ProducerGroupRecords)((PolicyProducerChangeService)getService("policyProducerChangeService")).inquireProducerGroup(param, inquiryRequest);
			List <ProducerGroupRecordsProducerGroupsProducerRecord> producerGroupRecordsProducerGroupsTemp= new ArrayList<ProducerGroupRecordsProducerGroupsProducerRecord>();
			
			for(int i=0; i<producerGroupRecords.getProducerGroupRecordsProducerGroups().size(); i++){
				producerGroupRecordsProducerGroupsTemp.addAll(producerGroupRecords.getProducerGroupRecordsProducerGroups().get(i).getProducerGroupRecordsProducerGroupsProducerRecord());
			}
			
			producerGroupRecordsProducerGroups.getProducerGroupRecordsProducerGroupsProducerRecord().clear();
			producerGroupRecordsProducerGroups.getProducerGroupRecordsProducerGroupsProducerRecord().addAll(producerGroupRecordsProducerGroupsTemp);
			
			
			// setting the agent name
			int count = producerGroupRecordsProducerGroups.getProducerGroupRecordsProducerGroupsProducerRecord().size();
			
			if(producerGroupRecordsProducerGroups == null)
			{
				producerGroupRecordsProducerGroups = (ProducerGroupRecordsProducerGroups)getBean("producerGroupRecordsProducerGroups");
			}
			else
			{
				for (int i=0; i<count; i++)
				{
					agentId = producerGroupRecordsProducerGroups.getProducerGroupRecordsProducerGroupsProducerRecord().get(i).getProdRecAgentId();
					agentName = fetchAgentName(agentId);
					producerGroupRecordsProducerGroups.getProducerGroupRecordsProducerGroupsProducerRecord().get(i).setProdRecAgentName(agentName);
				}
			}
			records = producerGroupRecordsProducerGroups;
		}catch (BusinessException e){
			e.printStackTrace();
			FacesUtils.addErrorMessages(e);
			return "failure";
		}			
		catch (Exception e)
		{
			e.printStackTrace();
			String message = "Error ocurred while processing: " + e.getMessage();
			FacesUtils.addInfoMessage(message);
			return "failure";
		}
		return "success";
	}
	
	private String fetchAgentName(String agentId) 
	{	
		try{
			AprModel request = (AprModel)getBean("aprModel");
			request.setCompanyCode(getUserContext().getCompanyCode());
			request.setAgentId(agentId);
			
			request = ((DetailedSearchService)getService("detailedSearchService")).selectAgentNameFromAPR(request, getUserContext());
			
			if(request!=null)
				{
					if(request.getSexCode().equalsIgnoreCase("E"))
						return (request.getCorporateName());
					else
						return (request.getFirstName() + " " + request.getLastName());
				}
		}catch (DataAccessException e) {
			String sqlState = ((NestedSQLException)e.getCause()).getSQLState();
			FacesUtils.addErrorMessage(sqlErrorUtil.getMessage(sqlState));
		}catch(Exception e){
			e.printStackTrace();
		}
		return "";
	}
	
	public List<SelectItem> getGeneral_GpOptions()
	{
		if(generalGroup.isEmpty()){
			Map<String,String> map=new TreeMap<String, String>();		
			generalGroup.add(new SelectItem(" ", "All"));
		Iterator<ProducerGroupRecordsProducerGroupsProducerRecord> iterator = producerGroupRecordsProducerGroups.getProducerGroupRecordsProducerGroupsProducerRecord().iterator();
			
			ProducerGroupRecordsProducerGroupsProducerRecord producerGroupRecordsProducerGroupsProducerRecord;	
			
			while(iterator.hasNext()){
				producerGroupRecordsProducerGroupsProducerRecord = iterator.next();
				String producerGp = producerGroupRecordsProducerGroupsProducerRecord.getProdRecProdGroupCode();			
				map.put(producerGp, producerGp);
			}
			generalGroup.addAll(SelectHelper.setUpSelectItem(map));
		}
		return generalGroup;
	}

	public List<SelectItem> getGeneral_RoleOptions()
	{
		if(generalRole.isEmpty()){
			Map<String,String> map=new TreeMap<String, String>();		
			generalRole.add(new SelectItem(" ", "All Roles"));
		Iterator<ProducerGroupRecordsProducerGroupsProducerRecord> iterator = producerGroupRecordsProducerGroups.getProducerGroupRecordsProducerGroupsProducerRecord().iterator();
			
			ProducerGroupRecordsProducerGroupsProducerRecord producerGroupRecordsProducerGroupsProducerRecord;
			while(iterator.hasNext()){
				producerGroupRecordsProducerGroupsProducerRecord = iterator.next();
				String producerRole = producerGroupRecordsProducerGroupsProducerRecord.getProdRecAgentRoleCode();
				map.put(producerRole, producerRole);
				}
			generalRole.addAll(SelectHelper.setUpSelectItem(map));
		}
		return generalRole;
	}
	
	public List<SelectItem> getGeneral_ProducerOptions()
	{
		if(generalProducer.isEmpty()){
			Map<String,String> map=new TreeMap<String, String>();		
			generalProducer.add(new SelectItem(" ", "All Producer"));
		Iterator<ProducerGroupRecordsProducerGroupsProducerRecord> iterator = producerGroupRecordsProducerGroups.getProducerGroupRecordsProducerGroupsProducerRecord().iterator();
			
			ProducerGroupRecordsProducerGroupsProducerRecord producerGroupRecordsProducerGroupsProducerRecord;
			while(iterator.hasNext()){
				producerGroupRecordsProducerGroupsProducerRecord = iterator.next();
				String agentId = producerGroupRecordsProducerGroupsProducerRecord.getProdRecAgentId();
				map.put(agentId, agentId);
				}
			generalProducer.addAll(SelectHelper.setUpSelectItem(map));
		}
		return generalProducer;
	}
	
	public void producerGroupRecordsProducerGroupsProducerRecordSelectedRowChanged(ValueChangeEvent event) throws ServiceManagerException,
	BusinessException 
	{
		UIComponent component = event.getComponent();
		if (component instanceof UIInput) 
		{
			UIInput input = (UIInput) component;
			input.updateModel(FacesContext.getCurrentInstance());
		}
		if(getProducerGroupRecordsProducerGroupsProducerRecordSelectedObject()!=null )
			populateProducerHierarchyTable(getProducerGroupRecordsProducerGroupsProducerRecordSelectedObject());
		FacesContext.getCurrentInstance().getApplication()
				.getNavigationHandler().handleNavigation(
						FacesContext.getCurrentInstance(), null,
						"POLPRODUCER");
		
		FacesContext.getCurrentInstance().renderResponse();
	}
	
	private String populateProducerHierarchyTable(ProducerGroupRecordsProducerGroupsProducerRecord producerGroupRecordsProducerGroupsProducerRecord) throws BusinessException
	{
		ServiceParam param = buildServiceParam();
		
		policyHierarchyRecords = (PolicyHierarchyRecords)getBean("policyHierarchyRecords");
		policyHierarchyRecords.init(getUserContext());
		try
		{
			InquiryRequest inquiryRequest;
			inquiryRequest = (InquiryRequest)getBean("inquiryRequest");
			inquiryRequest.init(getUserContext());
			
			inquiryRequest.setCompanyCode(getUserContext().getCompanyCode());
			inquiryRequest.setPplusPolNum(DAOUtils.getJustifiedString(((PPlusUserContext)getUserContext()).getCurrentPolicy().getPolicyNumber().trim(), 15));
			inquiryRequest.setProducerGrp(producerGroupRecordsProducerGroupsProducerRecord.getProdRecProdGroupCode());
			inquiryRequest.setRoleCode(producerGroupRecordsProducerGroupsProducerRecord.getProdRecAgentRoleCode());
			inquiryRequest.setAgentId(DAOUtils.getJustifiedString(producerGroupRecordsProducerGroupsProducerRecord.getProdRecAgentId(), 10));
			inquiryRequest.setAgentProfile(producerGroupRecordsProducerGroupsProducerRecord.getProdRecAgentProfile());
			inquiryRequest.setPplusDateKey(producerGroupRecordsProducerGroupsProducerRecord.getProdRecTerminationDate());
			
			policyHierarchyRecords = (PolicyHierarchyRecords)((PolicyHierarchyReplacementService)getService("policyHierarchyReplacementService")).inquireProducerHierarchy(param, inquiryRequest);
			
			for(int i=0; i<policyHierarchyRecords.getPolicyHierarchyRecordsPolicyHierarchy().size(); i++){
				if(!policyHierarchyRecords.getPolicyHierarchyRecordsPolicyHierarchy().get(i).getSexCode().equalsIgnoreCase("E")){
					policyHierarchyRecords.getPolicyHierarchyRecordsPolicyHierarchy().get(i).setCorporateName(policyHierarchyRecords.getPolicyHierarchyRecordsPolicyHierarchy().get(i).getFirstName() + " " + policyHierarchyRecords.getPolicyHierarchyRecordsPolicyHierarchy().get(i).getLastName());
				}
			}
			//29826
			fetchLicenseIndicator(policyHierarchyRecords);
			
		}catch (BusinessException e){
			e.printStackTrace();
			FacesUtils.addErrorMessages(e);
			return "failure";
		}			
		catch (Exception e)
		{
			e.printStackTrace();
			String message = "Error ocurred while processing: " + e.getMessage();
			FacesUtils.addInfoMessage(message);
			return "failure";
		}
		return "success";
	}	
	
	public void policyHierarchyRecordsPolicyHierarchySelectedRowChanged(ValueChangeEvent event) throws ServiceManagerException, BusinessException
	{
		UIComponent component = event.getComponent();
		if (component instanceof UIInput) {
			UIInput input = (UIInput) component;
			input.updateModel(FacesContext.getCurrentInstance());
		}
		
		if(getPolicyHierarchyRecordsPolicyHierarchySelectedObject()!=null )
			setPolicyHierarchyDetailFields();
		
		FacesContext.getCurrentInstance().getApplication()
		.getNavigationHandler().handleNavigation(
				FacesContext.getCurrentInstance(), null,
				"POLPRODUCER");
		
		if(event.getNewValue().equals("")){
			setPolicyHierarchyRecordsPolicyHierarchySelectedRows(String.valueOf(event.getOldValue()));
		}
		
		FacesContext.getCurrentInstance().renderResponse();
	}
	
	private void setPolicyHierarchyDetailFields() throws ServiceManagerException, BusinessException
	{
		ServiceParam param = buildServiceParam();
		policyHierarchyRecord = (PolicyHierarchyRecord)getBean("policyHierarchyRecord");
		
		InquiryRequest inquiryRequest = (InquiryRequest)getBean("inquiryRequest");
		PolicyHierarchyRecordsPolicyHierarchy hierarchySelectedRecord = getPolicyHierarchyRecordsPolicyHierarchySelectedObject();
		
		inquiryRequest.setProducerGrp(hierarchySelectedRecord.getProducerGroupCode());
		inquiryRequest.setRoleCode(hierarchySelectedRecord.getLevel1AgentRoleCode()); 
		inquiryRequest.setPplusDcWritingAgent(DAOUtils.getJustifiedString(hierarchySelectedRecord.getLevel1AgentId(), 10));
		inquiryRequest.setWritingAgentProfile(hierarchySelectedRecord.getLevel1AgentProfile());
		inquiryRequest.setAgentId(DAOUtils.getJustifiedString(hierarchySelectedRecord.getAgentId(), 10));
		inquiryRequest.setAgentProfile(hierarchySelectedRecord.getAgentProfile());
// SHK
//		inquiryRequest.setPplusDateKey(hierarchySelectedRecord.getHierarchyEffectiveDate());
		inquiryRequest.setPplusDateKey(hierarchySelectedRecord.getTerminationDate());
// SHK
		inquiryRequest.setCompanyCode(hierarchySelectedRecord.getCompanyCode());	
		inquiryRequest.setPplusPolNum(DAOUtils.getJustifiedString(hierarchySelectedRecord.getPolicyNumber(), 15));
			
		policyHierarchyRecord = (PolicyHierarchyRecord)((PolicyAdjustmentsService)getService("policyAdjustmentsService")).getPolicyHierarchy(param , inquiryRequest);
		
		if(getPolicyHierarchyRecordsPolicyHierarchySelectedObject()!=null ){
			if(getPolicyHierarchyRecordsPolicyHierarchySelectedObject().getSexCode().equalsIgnoreCase("E"))
				agentName = getPolicyHierarchyRecordsPolicyHierarchySelectedObject().getCorporateName();
			else
				agentName = getPolicyHierarchyRecordsPolicyHierarchySelectedObject().getFirstName() + " "+ getPolicyHierarchyRecordsPolicyHierarchySelectedObject().getLastName();
		}
		
		
		double totalCategoryCommissions = policyHierarchyRecord.getPolicyHierarchyRecordFirstYearCommissions().getCategory1Commissions().doubleValue() +
										  policyHierarchyRecord.getPolicyHierarchyRecordFirstYearCommissions().getCategory2Commissions().doubleValue() +
										  policyHierarchyRecord.getPolicyHierarchyRecordFirstYearCommissions().getCategory3Commissions().doubleValue() ;
		
		double dumpInCommissions = policyHierarchyRecord.getPolicyHierarchyRecordFirstYearCommissions().getDumpInCommissions().doubleValue();
		
		firstYearCommissions_Regular = new Double(totalCategoryCommissions - dumpInCommissions);
		firstYearCommission_SubTotal1 = new Double(totalCategoryCommissions);
		firstYearCommission_SubTotal2 = new Double(totalCategoryCommissions);
		
		
		double totalRenewalCategoryCommissions = policyHierarchyRecord.getPolicyHierarchyRecordRenewalCommissions().getCategory1Commissions() +
								policyHierarchyRecord.getPolicyHierarchyRecordRenewalCommissions().getCategory2Commissions() +
								policyHierarchyRecord.getPolicyHierarchyRecordRenewalCommissions().getCategory3Commissions() ;

		double renewalDumpInCommissions = policyHierarchyRecord.getPolicyHierarchyRecordRenewalCommissions().getDumpInCommissions();
		
		renewalCommissions_Regular = new Double(totalRenewalCategoryCommissions - renewalDumpInCommissions);
		renewalCommission_SubTotal1 = new Double(totalRenewalCategoryCommissions);
		renewalCommission_SubTotal2 = new Double(totalRenewalCategoryCommissions);
		
		
		double totalServiceCategoryCommissions = policyHierarchyRecord.getPolicyHierarchyRecordServiceFees().getCategory1Commissions() +
								policyHierarchyRecord.getPolicyHierarchyRecordServiceFees().getCategory2Commissions() +
								policyHierarchyRecord.getPolicyHierarchyRecordServiceFees().getCategory3Commissions() ;

		double serviceDumpInCommissions = policyHierarchyRecord.getPolicyHierarchyRecordServiceFees().getDumpInCommissions();
		
		commissionsServiceFee_Regular = new Double(totalServiceCategoryCommissions - serviceDumpInCommissions);
		commissionsServiceFee_SubTotal1 = new Double(totalServiceCategoryCommissions);
		commissionsServiceFee_SubTotal2 = new Double(totalServiceCategoryCommissions);
		
	}
	
	public void searchButton()
	{
		ServiceParam param = buildServiceParam();
		resetFields();
		if(getSearchRadio().equalsIgnoreCase("A"))
		{
			
			try
			{
				producerGroupRecordsProducerGroups = (ProducerGroupRecordsProducerGroups)getBean("producerGroupRecordsProducerGroups");
				producerGroupRecordsProducerGroups = records;
				policyHierarchyRecords = (PolicyHierarchyRecords)getBean("policyHierarchyRecords");
				
			}catch (Exception e)
			{
				e.printStackTrace();
				String message = "Error ocurred while processing: " + e.getMessage();
				FacesUtils.addInfoMessage(message);
			}
		}
		else if(getSearchRadio().equalsIgnoreCase("B"))
		{
			try
			{
				policyHierarchyRecords = (PolicyHierarchyRecords)getBean("policyHierarchyRecords");
				String agentName = "";
				String agentId ;
				InquiryRequest inquiryRequest = (InquiryRequest)getBean("inquiryRequest");
				inquiryRequest.init(getUserContext());
				inquiryRequest.setCompanyCode(getUserContext().getCompanyCode());
				inquiryRequest.setMasterId(DAOUtils.getJustifiedString(((PPlusUserContext)getUserContext()).getCurrentPolicy().getPolicyNumber().trim(), 15));
				System.out.println("the value of getGeneral_Gp()------------> " +getSearchRadio());
				if(getGeneral_Gp()!=null)
				{
					if(getGeneral_Gp().equalsIgnoreCase("All") || getGeneral_Gp().equalsIgnoreCase(""))
						inquiryRequest.setProducerGrp("");
					else
						inquiryRequest.setProducerGrp(getGeneral_Gp().trim());
				}
				else
					inquiryRequest.setProducerGrp("");
				
				if(getGeneral_Producer()!=null)
				{				
					if(getGeneral_Producer().equalsIgnoreCase("All Producer") || getGeneral_Producer().equalsIgnoreCase("")|| getGeneral_Producer()== null)
						inquiryRequest.setAgentId("");
					else
						inquiryRequest.setAgentId(getGeneral_Producer().trim());						
				}
				else
					inquiryRequest.setAgentId("");
				
				if(getGeneral_Role()!=null)
				{
					if(getGeneral_Role().equalsIgnoreCase("All Roles") || getGeneral_Role().equalsIgnoreCase("") || getGeneral_Role()== null)
						inquiryRequest.setRoleCode("");
					else
						inquiryRequest.setRoleCode(getGeneral_Role().trim());
				}
				else
					inquiryRequest.setRoleCode("");
				if(getGeneral_Profile()!= null)
				{
					if(getGeneral_Profile().equalsIgnoreCase(""))
						inquiryRequest.setAgentProfile("");
					else
						inquiryRequest.setAgentProfile(getGeneral_Profile().trim());
				}
				else
					inquiryRequest.setAgentProfile("");
				ProducerGroupRecords producerGroupRecords = (ProducerGroupRecords)((PolicyProducerChangeService)getService("policyProducerChangeService")).inquireProducerGroup(param, inquiryRequest);
				producerGroupRecordsProducerGroups = producerGroupRecords.getProducerGroupRecordsProducerGroups().get(0);
				
				// setting the agent name
				int count = producerGroupRecordsProducerGroups.getProducerGroupRecordsProducerGroupsProducerRecord().size();
				
				if(producerGroupRecordsProducerGroups == null)
				{
					producerGroupRecordsProducerGroups = (ProducerGroupRecordsProducerGroups)getBean("producerGroupRecordsProducerGroups");
				}
				else
				{
					for (int i=0; i<count; i++)
					{
						agentId = producerGroupRecordsProducerGroups.getProducerGroupRecordsProducerGroupsProducerRecord().get(i).getProdRecAgentId();
						agentName = fetchAgentName(agentId);
						producerGroupRecordsProducerGroups.getProducerGroupRecordsProducerGroupsProducerRecord().get(i).setProdRecAgentName(agentName);
					}
				}
			}catch (Exception e)
			{
				e.printStackTrace();
				String message = "Error ocurred while processing: " + e.getMessage();
				FacesUtils.addInfoMessage(message);
			}
		}
	}
	
	public void searchTypeOnChange(ValueChangeEvent event) throws ServiceManagerException,
	BusinessException 
	{
		UIComponent component = event.getComponent();
		if (component instanceof UIInput) 
		{
			UIInput input = (UIInput) component;
			input.updateModel(FacesContext.getCurrentInstance());
		}
		
		if(getSearchRadio().equalsIgnoreCase("A")){
			fetchProducerGroups();
		}
		FacesContext.getCurrentInstance().getApplication()
		.getNavigationHandler().handleNavigation(
				FacesContext.getCurrentInstance(), null,
				"POLPRODUCER");

		FacesContext.getCurrentInstance().renderResponse();
	}
	public void resetFields()
	{
		try {
			policyHierarchyRecord = (PolicyHierarchyRecord)getBean("policyHierarchyRecord") ;
			policyHierarchyRecord.init(getUserContext());
		} catch (BusinessObjectException e) {
			e.printStackTrace();
		} 		
		
	}
	
	public String modifyProducer()
	{
		return "ProducerChange" ;
	}
	public String modifyHierarchy()
	{
		return "HierarchyReplacement" ;
	}
	public String replaceProducer()
	{
		return "ProducerReplacement" ;
	}
	public String viewAdvanceInfo()
	{
		return "ADVANCESPOL" ;
	}
	
	private void preSubmitHook() throws BusinessObjectException
	{
		Double commissionRateOr_OldValue = getPolicyHierarchyRecordsPolicyHierarchySelectedObject().getCommissionRateOr();
		Double commissionRateOr_NewValue = policyHierarchyRecord.getCommissionRateOverride();
		
		String commissionTableEntryOr_OldValue = getPolicyHierarchyRecordsPolicyHierarchySelectedObject().getTableEntryOr();
		String commissionTableEntryOr_NewValue = policyHierarchyRecord.getTableEntryOverride();
		
		if(commissionRateOr_NewValue != null && ! commissionRateOr_NewValue.equals(commissionRateOr_OldValue))
		{
			policyHierarchyRecord.setTableEntryOverride(commissionTableEntryOr_OldValue);
			policyHierarchyRecord.setOverrideIndicator("R");
		}
		else
			if(commissionTableEntryOr_NewValue != null && ! commissionTableEntryOr_NewValue.equals(commissionTableEntryOr_OldValue))
			{
				policyHierarchyRecord.setCommissionRateOverride(commissionRateOr_OldValue);
				policyHierarchyRecord.setOverrideIndicator("T");
			}
		
		policyHierarchyRecord.setHierarchyEffectiveDate(policyHierarchyRecord.getHierarchyEffectiveDate());
			
	}
	
	private String validate() throws BusinessException
	{
		Double commissionRateOr_OldValue = getPolicyHierarchyRecordsPolicyHierarchySelectedObject().getCommissionRateOr();
		Double commissionRateOr_NewValue = policyHierarchyRecord.getCommissionRateOverride();
		
		String commissionTableEntryOr_OldValue = getPolicyHierarchyRecordsPolicyHierarchySelectedObject().getTableEntryOr();
		String commissionTableEntryOr_NewValue = policyHierarchyRecord.getTableEntryOverride();
		
		if(commissionRateOr_OldValue.doubleValue() != commissionRateOr_NewValue.doubleValue())
			if(! commissionTableEntryOr_OldValue.equalsIgnoreCase(commissionTableEntryOr_NewValue))
			{
				FacesUtils.addErrorMessage("policyHierarchyRecordCommissionRateOverride", errorUtil.getMessage("override_error"));
				return "fail";
			}

		//refreshOverrideInd = "OverrideRefreshed" ;
		
		return "pass";
		
	}
	
	public String processSubmit()
	{
		ServiceParam param = buildServiceParam();
		
		// delegate to business service for add processing
		try {
			
			if(validate().equalsIgnoreCase("fail"))
				return "POLPRODUCER";
			
			preSubmitHook();
			
			((PolicyAdjustmentsService)getService("policyAdjustmentsService")).updatePolicyHierarchy(param, policyHierarchyRecord);

			// transaction processed successfully
			setSuccessful(true);
			setFieldChangeInd(false);

			FacesUtils.addInfoMessage(baseErrorUtil
					.getMessage("transaction_successful"));
		} catch (BusinessException e) {
			FacesUtils.addErrorMessages(e);
			saveMessages();
			return "POLPRODUCER";
		} catch (Exception e) {
			e.printStackTrace();

			FacesUtils.addErrorMessage(baseErrorUtil.getMessage(
					"transaction_error", e.getMessage()));
			saveMessages();
			return "POLPRODUCER";
		}

		FacesUtils.resetManagedBean("PolicyProducerBackingBean");
		return "POLPRODUCER";
	}
	
	public String processCancel()	
	{
		FacesUtils.resetManagedBean("PolicyProducerBackingBean");
		return "POLPRODUCER";
	}
    	
	public	String showProducers()
	{
		return "ACCUMULATORS";
	}
	
	public	String viewValidationInfo()
	{
		Polhies1Model request = (Polhies1Model)getBean("polhies1Model");
		List<Polhies1Model> Polhies1List = new ArrayList<Polhies1Model>();
		validationIndex.clear();
		request.setPolicyNumber(DAOUtils.getJustifiedString(((PPlusUserContext)getUserContext()).getCurrentPolicy().getPolicyNumber().trim(), 15));
		Polhies1List = ((PolicyHierarchyReplacementService)getService("policyHierarchyReplacementService")).inquireSelectListFromPOLHIES1(request, getUserContext());
		if(Polhies1List.size()>0)
		{
			for(int i = 0; i<Polhies1List.size(); i++)
			{
				ValidationIndex record = (ValidationIndex)getBean("validationIndex");
				record.setProducerGrp(Polhies1List.get(i).getProducerGrpCode());
				record.setCovSeq(Polhies1List.get(i).getCvgOrSeqNumber().toString());
				record.setPlanCode(((PPlusUserContext)getUserContext()).getCurrentPolicy().getCoveragePlanCode());
				record.setWaProducerID(Polhies1List.get(i).getLevel1AgentId());
				record.setProfile(Polhies1List.get(i).getLevel1AgentPro());
				record.setProducerID(Polhies1List.get(i).getAgentId());
				record.setProducerProfile(Polhies1List.get(i).getAgentProfile());
				record.setLevel(Polhies1List.get(i).getHierarchyLevel());
				record.setValidationInd(Polhies1List.get(i).getValidationInd());
				validationIndex.add(record);
			}
		}
		setModalOperation("RENDERED");
		return "";
	}
	
	/**
	 * Respond to click on the OK button in the modal dialog.
	 * 
	 * @return String
	 * 			String constant used for JSF navigation.
	 * @throws BusinessObjectException 
	 */
	
	public String submitModalDialog() throws BusinessObjectException
	{
		setModalOperation("UNRENDER");
		return "success";
	}
	
	/**
	 * Respond to user clicking on the Cancel button in 
	 * a modal dialog.
	 * 
	 * @return String 
	 *          String constant used for JSF navigation.
	 * @throws BusinessObjectException 
	 */
	
	public String cancelModalDialog()
	{
		setModalOperation("UNRENDER");
		return "success";
	}
	
	/**
	 * 
	 */
	
	public void fetchLicenseIndicator(PolicyHierarchyRecords policyHierarchyRecords){
		LicenseIndicatorUtility utility=new LicenseIndicatorUtility();
		String ulIndicator;
		if(utility.getPropertySwitch()){
			for(int i=0; i<policyHierarchyRecords.getPolicyHierarchyRecordsPolicyHierarchy().size(); i++){
				ulIndicator=null;
				if(policyHierarchyRecords.getPolicyHierarchyRecordsPolicyHierarchy().get(i).getLicenseErrorCode()!=null){
					ulIndicator=utility.getLicenseIndicator(policyHierarchyRecords.getPolicyHierarchyRecordsPolicyHierarchy().get(i).getLicenseErrorCode());
					if(ulIndicator!=null){
						try {
							policyHierarchyRecords.getPolicyHierarchyRecordsPolicyHierarchy().get(i).setLicenseErrorCode(ulIndicator);
						} catch (BusinessObjectException e) {
							log.error("Error :fetchLicenseIndicator: "+e);
						}
					}
				}
			}
		}
	}
}