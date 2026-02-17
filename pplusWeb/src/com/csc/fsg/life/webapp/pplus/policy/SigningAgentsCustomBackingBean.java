/**
 * 
 */
package com.csc.fsg.life.webapp.pplus.policy;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.text.ParseException;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Vector;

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
import com.csc.fsg.life.common.util.DateHelper;
import com.csc.fsg.life.context.UserContext;
import com.csc.fsg.life.dao.dataaccessor.DAOUtils;
import com.csc.fsg.life.pplus.arch.bo.ActiveSgnAgents;
import com.csc.fsg.life.pplus.arch.bo.AprModel;
import com.csc.fsg.life.pplus.arch.bo.InquiryRequest;
import com.csc.fsg.life.pplus.arch.bo.PifModel;
import com.csc.fsg.life.pplus.arch.service.ClassicSearchService;
import com.csc.fsg.life.pplus.arch.service.DetailedSearchService;
import com.csc.fsg.life.pplus.context.PPlusUserContext;
import com.csc.fsg.life.pplus.policy.bo.PolicyCommission;
import com.csc.fsg.life.pplus.policy.bo.RoleInfo;
import com.csc.fsg.life.pplus.policy.bo.RoleTest;
import com.csc.fsg.life.pplus.policy.bo.RoleTestRoleInfo;
import com.csc.fsg.life.webapp.util.FacesErrorUtil;
import com.csc.fsg.life.webapp.util.FacesUtils;
import com.csc.fsg.life.webapp.util.SelectHelper;
import com.ibatis.common.jdbc.exception.NestedSQLException;

public class SigningAgentsCustomBackingBean extends SigningAgentsBackingBean {

	private String companyCode;
	private String planId;
	private RoleTest origRoleTest;
	
	private FacesErrorUtil errorUtil = null;
	/**
	 * Default constructor.
	 */
	public SigningAgentsCustomBackingBean()
	{
		errorUtil = new FacesErrorUtil("com.csc.fsg.life.webapp.pplus.policy.SigningAgentsCustom");
	}

	/**
	 * Overridden method
	 * @throws BusinessException 
	 */
	public void init() throws BusinessException
	{
		// Call framework first.
		if(!isInitialized()){
			super.init();
		}
		
		if(operation == null){
			PPlusUserContext context = (PPlusUserContext)getUserContext();
			PolicyCommission polComm = context.getCurrentPolicy();
			companyCode = polComm.getCompanyCode();
			planId = polComm.getPlanId().trim().toUpperCase();
			roleInfo = (RoleInfo)getBean("roleInfo");
			roleInfo.init(getUserContext());
			roleInfo.setRoleTermDte(null);
			origRoleTest=(RoleTest)getBean("roleTest");
			origRoleTest.init(getUserContext());
			fetchSigningAgents();
			setOperation("INQUIRY");
		}
		
		try {
			if(roleInfo.getRoleTermDte()!=null && roleInfo.getRoleTermDte().compareTo(DateHelper.parseDate9s("99999999", "yyyyMMdd"))==0)
				roleInfo.setRoleTermDte(null);
		} catch (ParseException e) {
			e.printStackTrace();
		}
	}
	
	/**
	 * initialize the Table objects
	 * @throws BusinessObjectException
	 */
	private void initializeTableModel() throws BusinessObjectException {
		roleTest = (RoleTest)getBean("roleTest");
		roleTest.init(getUserContext());

		activeSgnAgents = (ActiveSgnAgents)getBean("activeSgnAgents");
		activeSgnAgents.init(getUserContext());
	}

	/**
	 * fill table displaying only Active records
	 * @throws BusinessObjectException
	 */
	private void showActiveRecords() throws BusinessObjectException {

		initializeTableModel();
		if(origRoleTest!=null){
			Iterator<RoleTestRoleInfo> iterator1 = origRoleTest.getRoleTestRoleInfo().iterator();
			while (iterator1.hasNext()) {
				RoleTestRoleInfo roleTestRoleInfo = iterator1.next();
				ActiveSgnAgents activeSgnAgentsRecord = (ActiveSgnAgents)getBean("activeSgnAgents");
				activeSgnAgentsRecord.setSigningAgent(roleTestRoleInfo.getSigningAgent());
				activeSgnAgentsRecord.setRoleCode(roleTestRoleInfo.getRoleCode());
				activeSgnAgentsRecord.setProducer1(roleTestRoleInfo.getAgentId1());
				activeSgnAgentsRecord.setProducer2(roleTestRoleInfo.getAgentId2());
				activeSgnAgentsRecord.setProducer3(roleTestRoleInfo.getAgentId3());
				activeSgnAgentsRecord.setProducer4(roleTestRoleInfo.getAgentId4()); 
				activeSgnAgentsRecord.setProducer5(roleTestRoleInfo.getAgentId5());
				activeSgnAgentsRecord.setProducer6(roleTestRoleInfo.getAgentId6()); 
				activeSgnAgentsRecord.setProducer7(roleTestRoleInfo.getAgentId7());
				activeSgnAgentsRecord.setProducer8(roleTestRoleInfo.getAgentId8()); 
				activeSgnAgentsRecord.setProducer9(roleTestRoleInfo.getAgentId9());
				activeSgnAgentsRecord.setProducer10(roleTestRoleInfo.getAgentId10());
				if(roleTestRoleInfo.getTermReasonCode().trim().equalsIgnoreCase("")){
					if(getAccessDate()==null || getAccessDate().toString().trim().equalsIgnoreCase("")){
						activeSgnAgents.getActiveSgnAgents().add(activeSgnAgentsRecord);
					}else{
						if(getAccessDate().after(roleTestRoleInfo.getRoleEffDte()) || getAccessDate().equals(roleTestRoleInfo.getRoleEffDte())){
							activeSgnAgents.getActiveSgnAgents().add(activeSgnAgentsRecord);
						}
					}
				}
			}
		}
	}

	/**
	 * fill table displaying ALL records
	 * @param filter 
	 * @param string
	 * @throws BusinessObjectException
	 */
	private void showAllRecords(String filter) throws BusinessObjectException {
		
		initializeTableModel();
		if(filter.equalsIgnoreCase("ALL")){
			roleTest = origRoleTest;
			return;
		}

		Iterator<RoleTestRoleInfo> iterator = origRoleTest.getRoleTestRoleInfo().iterator();
		while(iterator.hasNext()){
			RoleTestRoleInfo roleTestRoleInfo = iterator.next();
			if(roleTestRoleInfo.getSigningAgent().equalsIgnoreCase(filter)){
				roleTest.getRoleTestRoleInfo().add(roleTestRoleInfo);
			}
		}
	}
	
	/**
	 * fetch Role Info records
	 * @throws BusinessObjectException
	 */
	private void fetchSigningAgents() throws BusinessObjectException {
		
		try {
			ServiceParam param = buildServiceParam();
			InquiryRequest inquiryRequest = (InquiryRequest)getBean("inquiryRequest");
			inquiryRequest.init(getUserContext());
			
			inquiryRequest.setCompanyCode(companyCode);
			inquiryRequest.setPlanId(DAOUtils.getJustifiedString(planId, 15));
			
			origRoleTest = (RoleTest)getSigningAgentsService().inquire(param, inquiryRequest);
			
		}catch (BusinessException e) {
				FacesUtils.addErrorMessages(e);
		}catch(Exception e){
			FacesUtils.addErrorMessage(e.getMessage());
			e.printStackTrace();
		}finally{
			if(origRoleTest==null){
				origRoleTest=(RoleTest)getBean("roleTest");
				origRoleTest.init(getUserContext());
				initializeTableModel();
			}else
				showAllRecords("ALL");
		}
	}

	/**
	 * get Active/All records depending upon
	 * the value of recordType
	 * @throws BusinessObjectException 
	 */
	public String getRecords() throws BusinessObjectException {
		if(getRecordsType().equalsIgnoreCase("AC")){			//Active Records
			showActiveRecords();
		}else if(getRecordsType().equalsIgnoreCase("AL")){		//All Records
			showAllRecords(getSgnAgents());
		}
		
		return "CASE-SIGNING AGENTS";
	}

	/**
	 * Perform add,update,delete operations
	 * @return 
	 * @throws BusinessObjectException 
	 * @throws ParseException 
	 * @throws BusinessException 
	 */
	public String processSubmit() throws BusinessObjectException, ParseException {
		String result = "";
			if(!getOperation().equalsIgnoreCase("DELETE")){
				if(!validate()){
					return "failure";
				}
				preSubmitHook();
			}
			
			if(operation.equalsIgnoreCase("ADD")){
				roleInfo.setActionCode("A");
				result =add();
			}else if(operation.equalsIgnoreCase("DELETE")){
				roleInfo.setActionCode("D");
				result = delete();
			}else{
				//Set action code to "C" for  Create New Segment, "R" for Modify Existing record
				if(getSegment().equalsIgnoreCase("I"))
					roleInfo.setActionCode("C");
				else
					roleInfo.setActionCode("R");

				result = update();	
			}
			
			if(result.equalsIgnoreCase("success"))
				FacesUtils.resetManagedBean("SigningAgentsBackingBean");

		return "CASE-SIGNING AGENTS";
	}

	/**
	 * set values before submitting for processing
	 * @throws BusinessObjectException
	 * @throws ParseException
	 */
	private void preSubmitHook() throws BusinessObjectException, ParseException {
		
		roleInfo.setRoleLastChgDte(new Date(System.currentTimeMillis()));
		roleInfo.setRoleLastChgOperator(getUserContext().getUserId());
		
		if(getOperation().contains("UPDATE_")){
			if(!getOperation().equalsIgnoreCase("UPDATE_Terminated"))
				if(getSegment().equalsIgnoreCase("I")){
					roleInfo.setRoleEffDte(getChangeEffDate());//Change Effective Date -- only for Build New Segment
				}
		}
		
		/**
		 * Termination date should not be set to 99999999 by default. 
		 */
		if(roleInfo.getRoleTermDte()==null)
			roleInfo.setRoleTermDte(DateHelper.parseDate9s("99999999", "yyyyMMdd"));
		
		if(roleInfo.getSigningAgent()!=null && !roleInfo.getSigningAgent().trim().equalsIgnoreCase(""))
			roleInfo.setSigningAgent(DAOUtils.getJustifiedString(roleInfo.getSigningAgent().trim(),10));
		
		roleInfo.setPlanId(DAOUtils.getJustifiedString(roleInfo.getPlanId().trim(),15));
	}

	/**
	 * validate the data
	 * @return
	 * @throws BusinessObjectException 
	 */
	private boolean validate() throws BusinessObjectException{

		if(getOperation().equalsIgnoreCase("ADD")){
			if(roleInfo.getSigningAgent() == null && roleInfo.getSigningAgent().trim().equalsIgnoreCase("")){
				FacesUtils.addErrorMessage("roleInfoSigningAgent", errorUtil.getMessage("no_signing_agent"));
			}
			if(roleInfo.getRoleCode().trim().equalsIgnoreCase(""))
				FacesUtils.addErrorMessage("roleInfoRoleCode", errorUtil.getMessage("no_role"));
			if(roleInfo.getRoleEffDte()==null || roleInfo.getRoleEffDte().toString().trim().equalsIgnoreCase(""))
				FacesUtils.addErrorMessage("mainform:roleInfoRoleEffDte", errorUtil.getMessage("invalid_dte"));
			validateTerminationData();			
			validateGrid();
		}else if(getOperation().equalsIgnoreCase("UPDATE_Active") || getOperation().equalsIgnoreCase("UPDATE_Active_System_Terminated") ||getOperation().equalsIgnoreCase("UPDATE_Active_Terminated")){
			
			if(getSegment().equalsIgnoreCase("I")){
				if(getChangeEffDate()==null){
					FacesUtils.addErrorMessage("mainform:changeEffDate",errorUtil.getMessage("invalid_dte"));
				}
				else if(!getChangeEffDate().after(roleInfo.getRoleEffDte())){
					FacesUtils.addErrorMessage("mainform:changeEffDate",errorUtil.getMessage("chng_eff_dte_lt_eff_dte"));
				}
			}else{
				if(roleInfo.getRoleEffDte()==null || roleInfo.getRoleEffDte().toString().trim().equalsIgnoreCase(""))
					FacesUtils.addErrorMessage("mainform:roleInfoRoleEffDte", errorUtil.getMessage("invalid_dte"));

				validateTerminationData();
			}

			validateGrid();
		}else if(getOperation().equalsIgnoreCase("UPDATE_Terminated")){
			validateTerminationData();		
		}

		ServiceParam param = buildServiceParam();
		try {
			PifModel pifModel = findCaseId(param, ((PPlusUserContext)getUserContext()).getCurrentPolicy());
			if(pifModel==null)
				FacesUtils.addErrorMessage(errorUtil.getMessage("case_id_not_found"));
//			else{
//				Date planEffDate = DateHelper.parseDate(pifModel.getPlanEffDte());
//				
//				if(roleInfo.getRoleEffDte().before(planEffDate))
//					FacesUtils.addErrorMessage("mainform:roleInfoRoleEffDte", errorUtil.getMessage("eff_dte_lt_case_eff_dte"));
//			}
//			
			validateAgents();
			
		} catch (DataAccessException e) {
			FacesUtils.addErrorMessage(e.getLocalizedMessage());
		}
		
		if(FacesUtils.hasErrorMessages())
			return false;
		
		return true;
	}

	/**
	 * verify the termination date and reason
	 * entered
	 */
	private void validateTerminationData() {
		if(roleInfo.getRoleTermDte()!=null && !roleInfo.getRoleTermDte().toString().trim().equalsIgnoreCase("")){
			if(roleInfo.getRoleEffDte()!=null && !roleInfo.getRoleEffDte().toString().trim().equalsIgnoreCase("") && roleInfo.getRoleTermDte().before(roleInfo.getRoleEffDte()))
				FacesUtils.addErrorMessage("mainform:roleInfoRoleTermDte",errorUtil.getMessage("term_dte_lt_eff_dte"));
			if(roleInfo.getTermReasonCode().trim().equalsIgnoreCase(""))
				FacesUtils.addErrorMessage("roleInfoTermReasonCode", errorUtil.getMessage("no_term_reason"));
		}else if(!roleInfo.getTermReasonCode().trim().equalsIgnoreCase(""))
			FacesUtils.addErrorMessage("mainform:roleInfoRoleTermDte", errorUtil.getMessage("no_term_dte"));
		if(roleInfo.getTermReasonCode().equalsIgnoreCase("ST"))
			FacesUtils.addErrorMessage("roleInfoTermReasonCode", errorUtil.getMessage("sys_gen_cde_entered"));
	}

	/**
	 * verify that the case Id is valid and active
	 * @param param
	 * @param currentPolicy
	 * @return
	 */
	private PifModel findCaseId(ServiceParam param, PolicyCommission currentPolicy)throws DataAccessException {
		UserContext context = param.getUserContext();
		
		// Setup key fields.
		PifModel requestData = (PifModel)getBean("pifModel");
		requestData.setCompanyCode(currentPolicy.getCompanyCode());
		requestData.setPlanId(currentPolicy.getPlanId());
		try {
			requestData.setTerminationDte(DateHelper.parseDate9s("99999999", DateHelper.ISO_SHORT));
		} catch (ParseException e) {
			e.printStackTrace();
			FacesUtils.addErrorMessage("Unable to Parse Termination Date");
			return null;
		}
		
		PifModel pifModel = ((ClassicSearchService)getService("classicSearchService")).selectByPrimaryKey(context, requestData);
		if(pifModel==null)
			return null;
		return pifModel;
	}

	/**
	 * validate the grid
	 */
	private void validateGrid() {
		if(getCommission1stTot().compareTo(new Double("100"))!=0)
			FacesUtils.addErrorMessage("commission1stTot", errorUtil.getMessage("first_yr_split_lt_100"));
		if(getCommissionRnlTot().compareTo(new Double("100"))!=0)
			FacesUtils.addErrorMessage("commissionRnlTot", errorUtil.getMessage("ren_splits_lt_100"));
		if(getProduction1stTot().compareTo(new Double("100"))!=0)
			FacesUtils.addErrorMessage("production1stTot", errorUtil.getMessage("first_yr_prod_splits_lt_100"));
		if(getProductionRnlTot().compareTo(new Double("100"))!=0)
			FacesUtils.addErrorMessage("productionRnlTot", errorUtil.getMessage("ren_prod_splits_lt_100"));

		Class<RoleInfo> delegateClass = RoleInfo.class;

		for(int i=1;i<=10;i++){
			String getAgentId = "getAgentId"+i;
			String getAgentProfile = "getAgentProfile"+i;
			String getCommSplit1st = "getCommissionPercentSplit1st"+i;
			String getCommSplitRnl = "getCommissionPercentSplitRnl"+i;
			String getProdSplit1st = "getProductionPercentSplit1st"+i;
			String getProdSplitRnl = "getProductionPercentSplitRnl"+i;
			int count=0;
			
			try {
				Method getMethodAgentId = delegateClass.getMethod(getAgentId,new Class [] {});
				Method getMethodAgentProfile = delegateClass.getMethod(getAgentProfile,new Class [] {});
				Method getMethodCommSplit1st = delegateClass.getMethod(getCommSplit1st,new Class [] {});
				Method getMethodCommSplitRnl = delegateClass.getMethod(getCommSplitRnl,new Class [] {});
				Method getMethodProdSplit1st = delegateClass.getMethod(getProdSplit1st,new Class [] {});
				Method getMethodProdSplitRnl = delegateClass.getMethod(getProdSplitRnl,new Class [] {});

				if(((String)getMethodAgentId.invoke(roleInfo, new Object[] {})).toString()!=null && !getMethodAgentId.invoke(roleInfo, new Object[] {}).toString().trim().equalsIgnoreCase(""))
					count++;
				if(((String)getMethodAgentProfile.invoke(roleInfo, new Object[] {})).toString()!=null && !getMethodAgentProfile.invoke(roleInfo, new Object[] {}).toString().trim().equalsIgnoreCase(""))
					count++;
				Double value=Double.parseDouble(getMethodCommSplit1st.invoke(roleInfo, new Object[] {}).toString());
				if(value.compareTo(Double.valueOf("0"))!=0)
					count++;
				value=Double.parseDouble(getMethodCommSplitRnl.invoke(roleInfo, new Object[] {}).toString());
				if(value.compareTo(Double.valueOf("0"))!=0)
					count++;
				value=Double.parseDouble(getMethodProdSplit1st.invoke(roleInfo, new Object[] {}).toString());
				if(value.compareTo(Double.valueOf("0"))!=0)
					count++;
				value=Double.parseDouble(getMethodProdSplitRnl.invoke(roleInfo, new Object[] {}).toString());
				if(value.compareTo(Double.valueOf("0"))!=0)
					count++;
			}catch (Exception e) {
				FacesUtils.addErrorMessage(e.getMessage());
			}
			
			if(count>0 && count<6){
				try{
					Method getMethodAgentId = delegateClass.getMethod(getAgentId,new Class [] {});
					Method getMethodAgentProfile = delegateClass.getMethod(getAgentProfile,new Class [] {});
					Method getMethodCommSplit1st = delegateClass.getMethod(getCommSplit1st,new Class [] {});
					Method getMethodCommSplitRnl = delegateClass.getMethod(getCommSplitRnl,new Class [] {});
					Method getMethodProdSplit1st = delegateClass.getMethod(getProdSplit1st,new Class [] {});
					Method getMethodProdSplitRnl = delegateClass.getMethod(getProdSplitRnl,new Class [] {});

					if(((String)getMethodAgentId.invoke(roleInfo, new Object[] {})).toString()==null || ((String)getMethodAgentId.invoke(roleInfo, new Object[] {})).toString().trim().equalsIgnoreCase(""))
						FacesUtils.addErrorMessage("roleInfoAgentId"+i, errorUtil.getMessage("no_prod_id")+i);
					if(((String)getMethodAgentProfile.invoke(roleInfo, new Object[] {})).toString()==null || ((String)getMethodAgentProfile.invoke(roleInfo, new Object[] {})).toString().trim().equalsIgnoreCase(""))
						FacesUtils.addErrorMessage("roleInfoAgentProfile"+i, errorUtil.getMessage("no_prof")+i);
					
						Double value=Double.parseDouble(getMethodCommSplit1st.invoke(roleInfo, new Object[] {}).toString());
					if(value.compareTo(Double.valueOf("0"))==0){
						if(!getZeroField().contains("roleInfoCommissionPercentSplit1st"+i))
							FacesUtils.addErrorMessage("roleInfoCommissionPercentSplit1st"+i, errorUtil.getMessage("no_first_yr_split")+i);
					}
					
					value=Double.parseDouble(getMethodCommSplitRnl.invoke(roleInfo, new Object[] {}).toString());
					if(value.compareTo(Double.valueOf("0"))==0){
						if(!getZeroField().contains("roleInfoCommissionPercentSplitRnl"+i))
							FacesUtils.addErrorMessage("roleInfoCommissionPercentSplitRnl"+i, errorUtil.getMessage("no_ren_split")+i);
					}
					
					value=Double.parseDouble(getMethodProdSplit1st.invoke(roleInfo, new Object[] {}).toString());
					if(value.compareTo(Double.valueOf("0"))==0){
						if(!getZeroField().contains("roleInfoProductionPercentSplit1st"+i))
						FacesUtils.addErrorMessage("roleInfoProductionPercentSplit1st"+i, errorUtil.getMessage("no_first_yr_prod_split")+i);
					}
					
					value=Double.parseDouble(getMethodProdSplitRnl.invoke(roleInfo, new Object[] {}).toString());
					if(value.compareTo(Double.valueOf("0"))==0){
						if(!getZeroField().contains("roleInfoProductionPercentSplitRnl"+i))
							FacesUtils.addErrorMessage("roleInfoProductionPercentSplitRnl"+i, errorUtil.getMessage("no_ren_prod_split")+i);
					}
					
				}catch (Exception e) {
					FacesUtils.addErrorMessage(e.getMessage());
				}
			}
		}
	}

	/**
	 * Method called to process the Delete button click event
	 * @return 
	 * @throws BusinessException 
	 * @throws ParseException 
	 */
	public String processDelete() throws BusinessException, ParseException {
		if(getRoleTestRoleInfoSelectedObject()!=null)
			populateDetailFields(getRoleTestRoleInfoSelectedObject());
		else
			populateActiveSgnAgtRecord();
		
		setOperation("DELETE");
		return processSubmit();
	}

	/**
	 * process radio button(recordType) selection
	 * @throws BusinessObjectException
	 */
	public void processSelection(ValueChangeEvent event) throws BusinessObjectException{
		UIComponent component = event.getComponent();
		if (component instanceof UIInput) {
			UIInput input = (UIInput) component;
			input.updateModel(FacesContext.getCurrentInstance());
		}
		setSgnAgents("ALL");
		setAccessDate(null);
		setOperation("INQUIRY");
		if(getRecordsType().equalsIgnoreCase("AL")){
			showAllRecords("ALL");
		}else if(getRecordsType().equalsIgnoreCase("AC")){
			showActiveRecords();
		}else if(getRecordsType().equalsIgnoreCase("AN")){
			setOperation("ADD");
		}
		clearDetailFields();
		FacesContext.getCurrentInstance().getApplication().getNavigationHandler().handleNavigation(FacesContext.getCurrentInstance(),null,"CASE-SIGNING AGENTS");
		FacesContext.getCurrentInstance().renderResponse();
	}

	/**
	 * clear the detail fields
	 * @throws BusinessObjectException
	 */
	private void clearDetailFields() throws BusinessObjectException {
		setRoleTestRoleInfoSelectedRows("");
		setActiveSgnAgentsSelectedRows("");
		
		//Initializing the detail BO before actually updating/adding
		roleInfo= (RoleInfo)getBean("roleInfo");
		roleInfo.init(getUserContext());
		roleInfo.setRoleTermDte(null);
		roleInfo.setPlanId(DAOUtils.getJustifiedString(planId, 15));
		roleInfo.setCompanyCode(companyCode);
		setPlanLevelAgent(false);
		setChangeEffDate(null);
		setSegment("I");
		setAgentName1("");
		setAgentName2("");
		setAgentName3("");
		setAgentName4("");
		setAgentName5("");
		setAgentName6("");
		setAgentName7("");
		setAgentName8("");
		setAgentName9("");
		setAgentName10("");
	}

	/**
	 * validate Commission Agents
	 * @throws BusinessObjectException 	  
	 */
	private void validateAgents() throws BusinessObjectException  {
		Vector<String> iDs = new Vector<String>();
		Long count=0L;
		
		String producerId = roleInfo.getAgentId1();
		if(producerId!=null && !producerId.trim().equalsIgnoreCase("")){
			roleInfo.setAgentId1(DAOUtils.getJustifiedString(roleInfo.getAgentId1().trim(),10));
			iDs.add(roleInfo.getAgentId1());
			count++;
		}
		
		producerId = roleInfo.getAgentId2();
		if(producerId!=null && !producerId.trim().equalsIgnoreCase("")){
			if(iDs.contains(producerId))
				FacesUtils.addErrorMessage("roleInfoAgentId2",errorUtil.getMessage("duplicate_id")+" : "+producerId);
			else{
				roleInfo.setAgentId2(DAOUtils.getJustifiedString(roleInfo.getAgentId2().trim(),10));
				iDs.add(roleInfo.getAgentId2());
				count++;
			}
		}
		
		producerId = roleInfo.getAgentId3();
		if(producerId!=null && !producerId.trim().equalsIgnoreCase("")){
			if(iDs.contains(producerId))
				FacesUtils.addErrorMessage("roleInfoAgentId3",errorUtil.getMessage("duplicate_id")+" : "+producerId);
			else{
				roleInfo.setAgentId3(DAOUtils.getJustifiedString(roleInfo.getAgentId3().trim(),10));
				iDs.add(roleInfo.getAgentId3());
				count++;
			}
		}
		
		producerId = roleInfo.getAgentId4();
		if(producerId!=null && !producerId.trim().equalsIgnoreCase("")){
			if(iDs.contains(producerId))
				FacesUtils.addErrorMessage("roleInfoAgentId4",errorUtil.getMessage("duplicate_id")+" : "+producerId);
			else{
				roleInfo.setAgentId4(DAOUtils.getJustifiedString(roleInfo.getAgentId4().trim(),10));
				iDs.add(roleInfo.getAgentId4());
				count++;
			}
		}

		producerId = roleInfo.getAgentId5();
		if(producerId!=null && !producerId.trim().equalsIgnoreCase("")){
			if(iDs.contains(producerId))
				FacesUtils.addErrorMessage("roleInfoAgentId5",errorUtil.getMessage("duplicate_id")+" : "+producerId);
			else{
				roleInfo.setAgentId5(DAOUtils.getJustifiedString(roleInfo.getAgentId5().trim(),10));
				iDs.add(roleInfo.getAgentId5());
				count++;
			}
		}

		producerId = roleInfo.getAgentId6();
		if(producerId!=null && !producerId.trim().equalsIgnoreCase("")){
			if(iDs.contains(producerId))
				FacesUtils.addErrorMessage("roleInfoAgentId6",errorUtil.getMessage("duplicate_id")+" : "+producerId);
			else{
				roleInfo.setAgentId6(DAOUtils.getJustifiedString(roleInfo.getAgentId6().trim(),10));
				iDs.add(roleInfo.getAgentId6());
				count++;
			}
		}

		producerId = roleInfo.getAgentId7();
		if(producerId!=null && !producerId.trim().equalsIgnoreCase("")){
			if(iDs.contains(producerId))
				FacesUtils.addErrorMessage("roleInfoAgentId7",errorUtil.getMessage("duplicate_id")+" : "+producerId);
			else{
				roleInfo.setAgentId7(DAOUtils.getJustifiedString(roleInfo.getAgentId7().trim(),10));
				iDs.add(roleInfo.getAgentId7());
				count++;
			}
		}

		producerId = roleInfo.getAgentId8();
		if(producerId!=null && !producerId.trim().equalsIgnoreCase("")){
			if(iDs.contains(producerId))
				FacesUtils.addErrorMessage("roleInfoAgentId8",errorUtil.getMessage("duplicate_id")+" : "+producerId);
			else{
				roleInfo.setAgentId8(DAOUtils.getJustifiedString(roleInfo.getAgentId8().trim(),10));
				iDs.add(roleInfo.getAgentId8());
				count++;
			}
		}
		
		producerId = roleInfo.getAgentId9();
		if(producerId!=null && !producerId.trim().equalsIgnoreCase("")){
			if(iDs.contains(producerId))
				FacesUtils.addErrorMessage("roleInfoAgentId9",errorUtil.getMessage("duplicate_id")+" : "+producerId);
			else{
				roleInfo.setAgentId9(DAOUtils.getJustifiedString(roleInfo.getAgentId9().trim(),10));
				iDs.add(roleInfo.getAgentId9());
				count++;
			}
		}

		producerId = roleInfo.getAgentId10();
		if(producerId!=null && !producerId.trim().equalsIgnoreCase("")){
			if(iDs.contains(producerId))
				FacesUtils.addErrorMessage("roleInfoAgentId10",errorUtil.getMessage("duplicate_id")+" : "+producerId);
			else{
				roleInfo.setAgentId10(DAOUtils.getJustifiedString(roleInfo.getAgentId10().trim(),10));
				iDs.add(roleInfo.getAgentId10());
				count++;
			}
		}

		roleInfo.setSigningAgent(DAOUtils.getJustifiedString(roleInfo.getSigningAgent().trim(),10));
		iDs.add(roleInfo.getSigningAgent());
		
		Iterator<String> iterator = iDs.iterator();
		while(iterator.hasNext()){
			String name = iterator.next();
			if(name!=null && name.trim().length()>0){
				
				AprModel request = (AprModel)getBean("aprModel");
				request.setCompanyCode(roleInfo.getCompanyCode());
				request.setAgentId(name);
				try{
					AprModel aprModel = ((DetailedSearchService)getService("detailedSearchService")).inquireAPRByCompanyCodeAgentId(request, getUserContext());
					if(aprModel!=null){
						String agentStatus =  aprModel.getAgentStatus();
						if(agentStatus.equalsIgnoreCase("T")||agentStatus.equalsIgnoreCase("I")){
							FacesUtils.addErrorMessage(name+" : "+ errorUtil.getMessage("agt_terminated"));
						}
					}else
						FacesUtils.addErrorMessage(name+" : " +errorUtil.getMessage("agt_nt_found"));
					
				}catch (DataAccessException e) {
					String sqlState = ((NestedSQLException) e.getCause()).getSQLState();
					FacesUtils.addErrorMessage(sqlErrorUtil.getMessage(sqlState));
				}
			}
		}
		roleInfo.setAgentCounter(count);
	}

	/**
	 * Build list of choices for sgnAgents
	 */
	public List<SelectItem> getSgnAgentsOptions() {
		Iterator<RoleTestRoleInfo> iterator = origRoleTest.getRoleTestRoleInfo().iterator();
		List<SelectItem> list = new ArrayList<SelectItem>();
		Map<String,String> map=new HashMap<String, String>();
		SelectItem element = new SelectItem("ALL","All Signing Agents");
		list.add(element);
		while(iterator.hasNext()) {
			RoleTestRoleInfo roleInf=iterator.next();
			map.put(roleInf.getSigningAgent(),roleInf.getSigningAgent());
		}
		list.addAll(SelectHelper.setUpSelectItem(map));

		return list;
	}

	/**
	 * Value Change Event for the Row clicked by user.	
	 */
	public void roleTestRoleInfoSelectedRowChanged(ValueChangeEvent event) throws ServiceManagerException, BusinessException
	{
		UIComponent component = event.getComponent();
		if (component instanceof UIInput) {
			UIInput input = (UIInput) component;
			input.updateModel(FacesContext.getCurrentInstance());
		}
		if(getRoleTestRoleInfoSelectedObject()!=null){
			//populating the detail BO from index BO
			populateDetailFields(getRoleTestRoleInfoSelectedObject());
		}
		if(event.getNewValue()==""){
			setRoleTestRoleInfoSelectedRows(String.valueOf(event.getOldValue()));
		}
		FacesContext.getCurrentInstance().getApplication().getNavigationHandler().handleNavigation(FacesContext.getCurrentInstance(),null,"CASE-SIGNING AGENTS");
		FacesContext.getCurrentInstance().renderResponse();
	}


	/**
	 * Value Change Event for the Row clicked by user.	
	 */
	public void activeSgnAgentsSelectedRowChanged(ValueChangeEvent event) throws ServiceManagerException, BusinessException
	{
		UIComponent component = event.getComponent();
		if (component instanceof UIInput) {
			UIInput input = (UIInput) component;
			input.updateModel(FacesContext.getCurrentInstance());
		}
		populateActiveSgnAgtRecord();
		if(event.getNewValue()==""){
			setRoleTestRoleInfoSelectedRows(String.valueOf(event.getOldValue()));
		}
		FacesContext.getCurrentInstance().getApplication().getNavigationHandler().handleNavigation(FacesContext.getCurrentInstance(),null,"CASE-SIGNING AGENTS");
		FacesContext.getCurrentInstance().renderResponse();
	}

	/**
	 * use the actual RoletestRoleInfo
	 * record using the selected record 
	 * @throws BusinessObjectException
	 */
	private void populateActiveSgnAgtRecord() throws BusinessObjectException {
		if(getActiveSgnAgentsSelectedObject()!=null){
			ActiveSgnAgents activeIndex = getActiveSgnAgentsSelectedObject();
			//populating the detail BO from index BO
			Iterator<RoleTestRoleInfo> iterator = origRoleTest.getRoleTestRoleInfo().iterator();
			RoleTestRoleInfo index;
			while(iterator.hasNext()){
				index = iterator.next();
				if(index.getSigningAgent().equalsIgnoreCase(activeIndex.getSigningAgent()) && 
						index.getRoleCode().equalsIgnoreCase(activeIndex.getRoleCode())){
					populateDetailFields(index);
					break;
				}
			}
		}
	}

	/**
	 * Populate the detail fields
	 * @param index
	 * @throws BusinessObjectException
	 */
	private void populateDetailFields(RoleTestRoleInfo index) throws BusinessObjectException {
		
		roleInfo= (RoleInfo)getBean("roleInfo");
		roleInfo.init(getUserContext());

		roleInfo.setPlanId(DAOUtils.getJustifiedString(index.getPlanId().trim(), 15));
		roleInfo.setCompanyCode(index.getCompanyCode());
		roleInfo.setSigningAgent(DAOUtils.getJustifiedString(index.getSigningAgent(),10));
		if(roleInfo.getSigningAgent().equalsIgnoreCase("PLANAGENT")){
			setPlanLevelAgent(true);
		}
		roleInfo.setRoleCode(index.getRoleCode());
		roleInfo.setRoleEffDte(index.getRoleEffDte());
		roleInfo.setTermReasonCode(index.getTermReasonCode());
		
		if(!index.getTermReasonCode().trim().equalsIgnoreCase("")){
			roleInfo.setRoleTermDte(index.getRoleTermDte());
			if(index.getTermReasonCode().trim().equalsIgnoreCase("ST")){
				setOperation("UPDATE_System_Terminated");
			}else{ 						//If not system terminated, select "Modify Existing Record"
				setOperation("UPDATE_Terminated");
				setSegment("R");		//Replace/Overwrite Segment
			}
		}
		else{		//Active record.
			roleInfo.setRoleTermDte(null);
			setSegment("I");

			Iterator<RoleTestRoleInfo> iterator1 = origRoleTest.getRoleTestRoleInfo().iterator();
			List<RoleTestRoleInfo> roleInfos = new ArrayList<RoleTestRoleInfo>();
			while (iterator1.hasNext()) {
				RoleTestRoleInfo roleTestRoleInfo = iterator1.next();
				if(roleTestRoleInfo.getSigningAgent().equalsIgnoreCase(roleInfo.getSigningAgent()) && roleTestRoleInfo.getRoleCode().equalsIgnoreCase(roleInfo.getRoleCode())){
					roleInfos.add(roleTestRoleInfo);
				}
			}
			
			/**
			 * If more than one record with same Signing Agent and RoleCode exist
			 */ 
			if(roleInfos.size()>1){
				for(int i=0;i<roleInfos.size();i++){
					RoleTestRoleInfo roleTestRoleInfo = roleInfos.get(i);
					if(roleTestRoleInfo.getTermReasonCode().trim().equalsIgnoreCase(""))
						roleInfos.remove(roleTestRoleInfo);
				}
						
				/**
				 * If more than one record with same Signing Agent and RoleCode still exist
				 * Now each record in the array is terminated. Find the record with highest term date
				 */
				if(roleInfos.size()>0){
					int recordNo=0;
					Date highestTermDate = roleInfos.get(0).getRoleTermDte();
					for (int i = 1; i < roleInfos.size(); i++) {
						RoleTestRoleInfo roleTestRoleInfo = roleInfos.get(i);
						if(highestTermDate.compareTo(roleTestRoleInfo.getRoleTermDte())<0){
							recordNo = i;
							highestTermDate = roleTestRoleInfo.getRoleTermDte();
						}
					}
					
					/**
					 * Select record having highest term date, ie, closest to 
					 * the effective date of the selected record.
					 */ 
					RoleTestRoleInfo roleTestRoleInfo = roleInfos.get(recordNo);
					
					if(roleTestRoleInfo.getTermReasonCode().trim().equalsIgnoreCase("ST")){
						setOperation("UPDATE_Active_System_Terminated");
						//If the record also exists as System Terminated record, disable the Effective date editing.
					}else{
						setOperation("UPDATE_Active_Terminated");
						//If the record also exists as a User Terminated record.
					}
				}
			}else{
			//only one record of its type
				setOperation("UPDATE_Active");
			}
		}
		
		roleInfo.setRoleLastChgOperator(index.getRoleLastChgOperator());
		roleInfo.setRoleLastChgDte(index.getRoleLastChgDte());
		roleInfo.setTimeStamp(index.getTimeStamp());
		
		//Populating Split Information
		Class<RoleInfo> delegateClass1 = RoleInfo.class;
		Class<SigningAgentsCustomBackingBean> delegateClass2 = SigningAgentsCustomBackingBean.class;
		Class<RoleTestRoleInfo> delegateClass3 = RoleTestRoleInfo.class;

		for(int i=1;i<=10;i++){
			String setAgentId = "setAgentId"+i;
			String setAgentProfile = "setAgentProfile"+i;
			String setAgentName = "setAgentName"+i;
			String setCommSplit1st = "setCommissionPercentSplit1st"+i;
			String setCommSplitRnl = "setCommissionPercentSplitRnl"+i;
			String setProdSplit1st = "setProductionPercentSplit1st"+i;
			String setProdSplitRnl = "setProductionPercentSplitRnl"+i;
			String getAgentId = "getAgentId"+i;
			String getAgentProfile = "getAgentProfile"+i;
			String getAgentName = "getAgentName"+i;
			String getCommSplit1st = "getCommissionPercentSplit1st"+i;
			String getCommSplitRnl = "getCommissionPercentSplitRnl"+i;
			String getProdSplit1st = "getProductionPercentSplit1st"+i;
			String getProdSplitRnl = "getProductionPercentSplitRnl"+i;

			try {
				Method setMethodAgentId = delegateClass1.getMethod(setAgentId,new Class [] {String.class});
				Method setMethodAgentProfile = delegateClass1.getMethod(setAgentProfile,new Class [] {String.class});
				Method setMethodAgentName = delegateClass2.getMethod(setAgentName,new Class [] {String.class});
				Method setMethodCommSplit1st = delegateClass1.getMethod(setCommSplit1st,new Class [] {Double.class});
				Method setMethodCommSplitRnl = delegateClass1.getMethod(setCommSplitRnl,new Class [] {Double.class});
				Method setMethodProdSplit1st = delegateClass1.getMethod(setProdSplit1st,new Class [] {Double.class});
				Method setMethodProdSplitRnl = delegateClass1.getMethod(setProdSplitRnl,new Class [] {Double.class});

				Method getMethodAgentId = delegateClass3.getMethod(getAgentId,new Class [] {});
				Method getMethodAgentProfile = delegateClass3.getMethod(getAgentProfile,new Class [] {});
				Method getMethodAgentName = delegateClass3.getMethod(getAgentName,new Class [] {});
				Method getMethodCommSplit1st = delegateClass3.getMethod(getCommSplit1st,new Class [] {});
				Method getMethodCommSplitRnl = delegateClass3.getMethod(getCommSplitRnl,new Class [] {});
				Method getMethodProdSplit1st = delegateClass3.getMethod(getProdSplit1st,new Class [] {});
				Method getMethodProdSplitRnl = delegateClass3.getMethod(getProdSplitRnl,new Class [] {});

				setMethodAgentId.invoke(roleInfo, getMethodAgentId.invoke(index, new Object[] {}).toString());
				setMethodAgentProfile.invoke(roleInfo, getMethodAgentProfile.invoke(index, new Object[] {}).toString());
				setMethodAgentName.invoke(this, getMethodAgentName.invoke(index, new Object[] {}).toString());
				setMethodCommSplit1st.invoke(roleInfo, Double.parseDouble(getMethodCommSplit1st.invoke(index, new Object[] {}).toString()));
				setMethodCommSplitRnl.invoke(roleInfo, Double.parseDouble(getMethodCommSplitRnl.invoke(index, new Object[] {}).toString()));
				setMethodProdSplit1st.invoke(roleInfo, Double.parseDouble(getMethodProdSplit1st.invoke(index, new Object[] {}).toString()));
				setMethodProdSplitRnl.invoke(roleInfo, Double.parseDouble(getMethodProdSplitRnl.invoke(index, new Object[] {}).toString()));

			} catch (IllegalArgumentException e) {
				e.printStackTrace();
			} catch (IllegalAccessException e) {
				e.printStackTrace();
			} catch (InvocationTargetException e) {
				e.printStackTrace();
			} catch (NoSuchMethodException e) {
				e.printStackTrace();
			}
		}
	}

	/**
	 * reset the grid row for checked 
	 * replaceHierarchy when CLEAR button is clicked
	 * @throws BusinessObjectException
	 */
	public void resetGrid() throws BusinessObjectException {
		Class<RoleInfo> delegateClass1 = RoleInfo.class;
		Class<SigningAgentsCustomBackingBean> delegateClass2 = SigningAgentsCustomBackingBean.class;
		for(int i=1;i<=10;i++){
			String getReplaceHierarchy = "getReplaceHierarchy"+i;
			String setAgentId = "setAgentId"+i;
			String setAgentProfile = "setAgentProfile"+i;
			String setAgentName = "setAgentName"+i;
			String setCommSplit1st = "setCommissionPercentSplit1st"+i;
			String setCommSplitRnl = "setCommissionPercentSplitRnl"+i;
			String setProdSplit1st = "setProductionPercentSplit1st"+i;
			String setProdSplitRnl = "setProductionPercentSplitRnl"+i;
			try{
				Method getMethodReplaceHierarchy = delegateClass2.getMethod(getReplaceHierarchy, new Class [] {});
				Method setMethodAgentId = delegateClass1.getMethod(setAgentId,new Class [] {String.class});
				Method setMethodAgentProfile = delegateClass1.getMethod(setAgentProfile,new Class [] {String.class});
				Method setMethodAgentName = delegateClass2.getMethod(setAgentName,new Class [] {String.class});
				Method setMethodCommSplit1st = delegateClass1.getMethod(setCommSplit1st,new Class [] {Double.class});
				Method setMethodCommSplitRnl = delegateClass1.getMethod(setCommSplitRnl,new Class [] {Double.class});
				Method setMethodProdSplit1st = delegateClass1.getMethod(setProdSplit1st,new Class [] {Double.class});
				Method setMethodProdSplitRnl = delegateClass1.getMethod(setProdSplitRnl,new Class [] {Double.class});
				if(((Boolean)getMethodReplaceHierarchy.invoke(this, new Object[] {})).booleanValue()){
					setMethodAgentId.invoke(roleInfo, "");
					setMethodAgentProfile.invoke(roleInfo, "");
					setMethodAgentName.invoke(this, "");
					setMethodCommSplit1st.invoke(roleInfo, 0.0);
					setMethodCommSplitRnl.invoke(roleInfo, 0.0);
					setMethodProdSplit1st.invoke(roleInfo, 0.0);
					setMethodProdSplitRnl.invoke(roleInfo, 0.0);
				}
			} catch (IllegalArgumentException e) {
				e.printStackTrace();
			} catch (IllegalAccessException e) {
				e.printStackTrace();
			} catch (InvocationTargetException e) {
				e.printStackTrace();
			} catch (NoSuchMethodException e) {
				e.printStackTrace();
			}
		}
	}
	
	/**
	 * Invoke the business service to perform the add.
	 * 
	 * @return The JSF navigation ID to forward to. Returns 'failure' on error,
	 *         and 'success' on success.
	 */
	public String add() {

		// delegate to business service for add processing
		try {
			ServiceParam param = buildServiceParam();

			getSigningAgentsService().add(param, roleInfo);

			// transaction processed successfully
			setSuccessful(true);
			setFieldChangeInd(false);

			FacesUtils.addInfoMessage(baseErrorUtil
					.getMessage("transaction_successful"));
		} catch (BusinessException e) {
			FacesUtils.addErrorMessages(e);
			saveMessages();
			return "failure";
		} catch (Exception e) {
			e.printStackTrace();

			FacesUtils.addErrorMessage(baseErrorUtil.getMessage(
					"transaction_error", e.getMessage()));
			saveMessages();
			return "failure";
		}

		return "success";
	}

	/**
	 * Invoke the business service to perform the update.
	 * 
	 * @return The JSF navigation ID to forward to. Returns 'failure' on error,
	 *         and 'success' on success.
	 */
	public String update() {

		// delegate to business service for update processing
		try {
			ServiceParam param = buildServiceParam();

			getSigningAgentsService().update(param, roleInfo);

			// transaction processed successfully
			setSuccessful(true);
			setFieldChangeInd(false);

			FacesUtils.addInfoMessage(baseErrorUtil
					.getMessage("transaction_successful"));
		} catch (BusinessException e) {
			FacesUtils.addErrorMessages(e);
			saveMessages();
			return "failure";
		} catch (Exception e) {
			e.printStackTrace();

			FacesUtils.addErrorMessage(baseErrorUtil.getMessage(
					"transaction_error", e.getMessage()));
			saveMessages();
			return "failure";
		}

		return "success";
	}

	/**
	 * Invoke the business service to perform the delete.
	 * 
	 * @return The JSF navigation ID to forward to. Returns 'failure' on error,
	 *         and 'success' on success.
	 */
	public String delete() {

		// delegate to business service for delete processing
		try {
			ServiceParam param = buildServiceParam();

			getSigningAgentsService().delete(param, roleInfo);

			// transaction processed successfully
			setSuccessful(true);
			setFieldChangeInd(false);

			FacesUtils.addInfoMessage(baseErrorUtil
					.getMessage("transaction_successful"));
		} catch (BusinessException e) {
			FacesUtils.addErrorMessages(e);
			saveMessages();
			return "failure";
		} catch (Exception e) {
			e.printStackTrace();

			FacesUtils.addErrorMessage(baseErrorUtil.getMessage(
					"transaction_error", e.getMessage()));
			saveMessages();
			return "failure";
		}

		return "success";
	}
	
	/**
	 * Reset the page to its initial state
	 */
	public String processCancel(){
		FacesUtils.resetManagedBean("SigningAgentsBackingBean");
		return "CASE-SIGNING AGENTS";
	}
}