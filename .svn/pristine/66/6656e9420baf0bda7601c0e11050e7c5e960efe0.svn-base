/**
 * 
 */
package com.csc.fsg.life.webapp.pplus.policy;

import java.text.ParseException;
import java.util.Date;
import java.util.Iterator;

import javax.faces.component.UIComponent;
import javax.faces.component.UIInput;
import javax.faces.context.FacesContext;
import javax.faces.event.ValueChangeEvent;

import com.csc.fsg.life.biz.bo.BusinessObjectException;
import com.csc.fsg.life.biz.exception.BusinessException;
import com.csc.fsg.life.biz.service.ServiceManagerException;
import com.csc.fsg.life.biz.service.ServiceParam;
import com.csc.fsg.life.common.util.DateHelper;
import com.csc.fsg.life.dao.dataaccessor.DAOUtils;
import com.csc.fsg.life.pplus.arch.bo.InquiryRequest;
import com.csc.fsg.life.pplus.context.PPlusUserContext;
import com.csc.fsg.life.pplus.policy.bo.PlanInfo;
import com.csc.fsg.life.pplus.policy.bo.PlanInfoIndex;
import com.csc.fsg.life.pplus.policy.bo.PlanInfoIndexPlanInformation;
import com.csc.fsg.life.pplus.policy.bo.PolicyCommission;
import com.csc.fsg.life.webapp.util.FacesErrorUtil;
import com.csc.fsg.life.webapp.util.FacesUtils;

public class CaseInfoCustomBackingBean extends CaseInfoBackingBean {

	private String planId;
	private String cpyCde;
	private Date effDate;
	private FacesErrorUtil errorUtil = null;
	/**
	 * Default constructor.
	 */
	public CaseInfoCustomBackingBean()
	{
		errorUtil = new FacesErrorUtil("com.csc.fsg.life.webapp.pplus.policy.CaseInfoCustom");
	}
	
	/**
	 * Overridden method
	 * @throws BusinessException 
	 * 
	 */
	public void init() throws BusinessException
	{
		// Call framework first.
		if(!isInitialized()){
			super.init();
			
			PolicyCommission polComm = ((PPlusUserContext)getUserContext()).getCurrentPolicy();
			planId = polComm.getPlanId();
			cpyCde = polComm.getCompanyCode();
		}
		
		//Inquiry for plan records				
		processInquire();
	}

	private void processInquire() throws BusinessObjectException {
		if(operation == null || operation.trim().equalsIgnoreCase("INQUIRY"))
		{
			setOperation("INQUIRY");
			setPlanUsedByPcr("");
			findPlanId();
			planInfo = (PlanInfo)getBean("planInfo");
			planInfo.init(getUserContext());
			planInfo.setPlanTermDte(null);
		}
	}

	private void initializeTableModel() throws BusinessObjectException {
		planInfoIndex = (PlanInfoIndex)getBean("planInfoIndex");
		planInfoIndex.init(getUserContext());
	}

	/**
	 * Method to inquire the plan data
	 * @throws BusinessObjectException 
	 */	
	private void findPlanId() throws BusinessObjectException {

		ServiceParam param = buildServiceParam();

		try {
			InquiryRequest inquiryRequest = (InquiryRequest)getBean("inquiryRequest");
			inquiryRequest.init(getUserContext());
			inquiryRequest.setCompanyCode(cpyCde);
			inquiryRequest.setPlanId(DAOUtils.getJustifiedString(planId.trim(),15));
			planInfoIndex = (PlanInfoIndex)getCaseInfoService().inquire(param, inquiryRequest);
			// 
			if(planInfoIndex!=null){
				for(int i=0; i<planInfoIndex.getPlanInfoIndexPlanInformation().size();i++){
					if(planInfoIndex.getPlanInfoIndexPlanInformation().get(i).getPlanTermDte().compareTo(DateHelper.parseDate9s("99999999", "yyyyMMdd"))==0){
						planInfoIndex.getPlanInfoIndexPlanInformation().get(i).setPlanTermDte(null);
						effDate = planInfoIndex.getPlanInfoIndexPlanInformation().get(i).getPlanEffDte();
						break;
					}
				}
			}
		} catch (ServiceManagerException e) {
			FacesUtils.addErrorMessages(e);
			e.printStackTrace();
			//e.printStackTrace();
		} catch (BusinessException e) {
			FacesUtils.addErrorMessages(e);
			e.printStackTrace();
		} catch (ParseException e) {
			e.printStackTrace();
		}finally{
			if (planInfoIndex == null) {
				initializeTableModel();
				setOperation("NO_PLAN");
			}
		}
	}
	
	/**
	 * Private method to convert the back end text values to boolean values for check box
	 * @throws BusinessObjectException 
	 */
	private void doConversions() throws BusinessObjectException {

		if(planInfo.getAdvanceIndicator().equalsIgnoreCase("Y"))
			setAdvanceIndicator(true);
		else
			setAdvanceIndicator(false);
		if(planInfo.getBillingIndicator().equalsIgnoreCase("Y"))
			setBillingIndicator(true);
		else
			setBillingIndicator(false);
		if(planInfo.getSpecialCaseIndicator().equalsIgnoreCase("Y"))
			setSpecialCaseIndicator(true);
		else
			setSpecialCaseIndicator(false);
		if(planInfo.getPreferredProducer().equalsIgnoreCase("Y"))
			setPreferredProducer(true);
		else
			setPreferredProducer(false);
	}

	/**
	 * Method called to process the Submit button click event
	 * @return 
	 * @throws BusinessException 
	 */
	public boolean processSubmit() throws BusinessException {
		ServiceParam param;
		if(validate()){
			param = buildServiceParam();
			setCheckBox();
			try {
				if(planInfo.getTermReasonCode().trim().equalsIgnoreCase(""))
					planInfo.setPlanTermDte(DateHelper.parseDate9s("99999999", "yyyyMMdd"));

				planInfo.setPlanLastChangeDte(new Date(System.currentTimeMillis()));
				planInfo.setPlanLastChangeOperator(getUserContext().getUserId());
				
				if(operation.equalsIgnoreCase("ADD")){
					planInfo.setPlanEffDte(getChangeEffDate());
					planInfo.setActionCode("C");
					getCaseInfoService().add(param, planInfo);
				}else if(operation.equalsIgnoreCase("UPDATE")){
					getCaseInfoService().update(param, planInfo);
					setPlanInfoIndexPlanInformationSelectedRows("");
				}
				
				setOperation("INQUIRY");
				
				FacesUtils.addInfoMessage(baseErrorUtil.getMessage("transaction_successful"));
				setSuccessful(true);
				setFieldChangeInd(false);
				FacesUtils.resetManagedBean("CaseInfoBackingBean");
			} catch (ServiceManagerException e) {
				e.printStackTrace();
				setSuccessful(false);
				FacesUtils.addErrorMessage(baseErrorUtil.getMessage("transaction_error", e.getMessage()));
				saveMessages();
				return false;
				//e.printStackTrace();
			}catch (Exception e) {
				e.printStackTrace();
				setSuccessful(false);
				FacesUtils.addErrorMessage(baseErrorUtil.getMessage("transaction_error", e.getMessage()));
				saveMessages();
				return false;
				//e.printStackTrace();
			}
			
			return true;
		}else{
			return false;
		}
	}

	/**
	 * Method called to process the Delete button click event
	 * @return 
	 * @throws BusinessException 
	 */
	public String processDelete() throws BusinessException {
		if(!getPlanInfoIndexPlanInformationSelectedRows().equalsIgnoreCase("")){
			try{
				fillDetails(getPlanInfoIndexPlanInformationSelectedObject());
				
				getCaseInfoService().delete(buildServiceParam(), planInfo);

				setOperation("INQUIRY");
				if(planInfoIndex.getPlanInfoIndexPlanInformation().size()==1){
					
					setOperation("NO_PLAN");
					//if All records deleted
					if(getOperation().equalsIgnoreCase("NO_PLAN")){
						FacesUtils.addInfoMessage(planId + baseErrorUtil.getMessage("plan_delete_successful"));
						return "NAME_SEARCH";
					}
				}
				
				FacesUtils.addInfoMessage(baseErrorUtil.getMessage("transaction_successful"));
				setSuccessful(true);
				setFieldChangeInd(false);
				FacesUtils.resetManagedBean("CaseInfoBackingBean");
				
			}catch (ServiceManagerException e) {
				e.printStackTrace();
				setSuccessful(false);
				FacesUtils.addErrorMessage(baseErrorUtil.getMessage("transaction_error", e.getMessage()));
				saveMessages();
				return "failure";
				//e.printStackTrace();
			}catch (Exception e) {
				e.printStackTrace();
				setSuccessful(false);
				FacesUtils.addErrorMessage(baseErrorUtil.getMessage("transaction_error", e.getMessage()));
				saveMessages();
				return "failure";
				//e.printStackTrace();
			}
				
		}else{
			FacesUtils.addErrorMessage(errorUtil.getMessage("no_record_sel"));
		}
		return "CASE MAINTENANCE";
	}


	/**
	 * Private method to validate and convert the exact values required for successful transaction processing
	 * @return
	 * @throws BusinessObjectException
	 */
	private boolean validate() throws BusinessObjectException {
		boolean flag = true;
		
		Date date = new Date();
		try{
		 date = DateHelper.parseDate9s("99999999", "yyyyMMdd");
		}catch (java.text.ParseException e) {
			e.printStackTrace();
		}
		if(operation.equalsIgnoreCase("ADD")){
			if(changeEffDate == null || changeEffDate.compareTo(date) == 0){
				FacesUtils.addErrorMessage("changeEffDate",errorUtil.getMessage("no_chg_eff_dte"));
				flag = false;
			}
			else if(changeEffDate.before(effDate)){
				FacesUtils.addErrorMessage("changeEffDate", errorUtil.getMessage("chg_eff_dte_lt_eff_dte"));
				flag = false;
			}
			
		}
		else{
			if(!operation.equalsIgnoreCase("TERMINATED")){
				if(planInfo.getPlanTermDte()!=null){
					if(planInfo.getPlanTermDte().before(planInfo.getPlanEffDte())){
						FacesUtils.addErrorMessage("mainform:planInfoPlanTermDte",errorUtil.getMessage("term_dte_lt_eff_dte"));
						flag = false;
					}
				}
				if(planInfo.getPlanTermDte()!=null){
					if(planInfo.getTermReasonCode() == null || planInfo.getTermReasonCode().trim().equalsIgnoreCase("")){
						FacesUtils.addErrorMessage("mainform:planInfoPlanTermDte",errorUtil.getMessage("no_term_reason"));
						flag = false;
					}
				}
			}
		}
		if(planInfo.getTermReasonCode() != null && !planInfo.getTermReasonCode().trim().equalsIgnoreCase("")){
			if(planInfo.getPlanTermDte()==null){
				FacesUtils.addErrorMessage("mainform:planInfoPlanTermDte",errorUtil.getMessage("no_term_date"));
				flag = false;
			}
		}
		return flag;
	}


	/**
	 * Value Change Event for the Row clicked by user.	
	 */
	public void planInfoIndexPlanInformationSelectedRowChanged(ValueChangeEvent event) throws ServiceManagerException, BusinessException
	{
		UIComponent component = event.getComponent();
		if (component instanceof UIInput) {
			UIInput input = (UIInput) component;
			input.updateModel(FacesContext.getCurrentInstance());
		}
		if(getPlanInfoIndexPlanInformationSelectedObject()!=null){
			//populating the detail BO from index BO
			fillDetails(getPlanInfoIndexPlanInformationSelectedObject());
			
			doConversions();
		}
		if(event.getNewValue()==""){
			setPlanInfoIndexPlanInformationSelectedRows(String.valueOf(event.getOldValue()));
		}
		if(getPlanInfoIndexPlanInformationSelectedObject().getPlanTermDte()!=null)
			setOperation("TERMINATED");
		else
		setOperation("UPDATE");
		FacesContext.getCurrentInstance().getApplication().getNavigationHandler().handleNavigation(FacesContext.getCurrentInstance(),null,"CASE MAINTENANCE");
		FacesContext.getCurrentInstance().renderResponse();
	}

	private void fillDetails(
			PlanInfoIndexPlanInformation index) throws BusinessObjectException {
		planInfo = (PlanInfo)getBean("planInfo");
		planInfo.init(getUserContext());
		planInfo.setPlanId(DAOUtils.getJustifiedString(planId, 15));
		planInfo.setCompanyCode(cpyCde);
		planInfo.setPlanEffDte(index.getPlanEffDte());
		planInfo.setPlanTermDte(index.getPlanTermDte());
		planInfo.setCommissionOptionCode(index.getCommissionOptionCode());
		planInfo.setTermReasonCode(index.getTermReasonCode());
		planInfo.setAdvanceIndicator(index.getAdvanceIndicator());
		planInfo.setPreferredProducer(index.getPreferredProducer());
		planInfo.setSpecialCaseIndicator(index.getSpecialCaseIndicator());
		planInfo.setBillingIndicator(index.getBillingIndicator());
		planInfo.setPlanDurDef(index.getPlanDurDef());
		planInfo.setGroupParticipantInd(index.getGroupParticipantInd());
		planInfo.setPlanLastChangeOperator(index.getPlanLastChangeOperator());
		planInfo.setPlanLastChangeDte(index.getPlanLastChangeDte());
		planInfo.setTimeStamp(index.getTimeStamp());
		
		setPlanUsedByPcr(index.getPlanUsedByPcr());
	}

	/**
	 * 
	 * @throws BusinessObjectException
	 */
	public void processAdd() throws BusinessObjectException{
		setPlanInfoIndexPlanInformationSelectedRows("");
		//Initializing the detail BO before actually updating/adding
		planInfo = (PlanInfo)getBean("planInfo");
		planInfo.init(getUserContext());
		planInfo.setPlanTermDte(null);
		planInfo.setPlanEffDte(effDate);
		planInfo.setPlanId(DAOUtils.getJustifiedString(planId, 15));
		planInfo.setCompanyCode(cpyCde);

		Iterator<PlanInfoIndexPlanInformation> iterator = planInfoIndex.getPlanInfoIndexPlanInformation().iterator();
		PlanInfoIndexPlanInformation plan;
		while(iterator.hasNext()){
			plan = iterator.next();
			if(plan.getPlanTermDte()==null)
				{
					planInfo.setTimeStamp(plan.getTimeStamp());
					break;
				}
		}
		setOperation("ADD");
		FacesContext.getCurrentInstance().getApplication().getNavigationHandler().handleNavigation(FacesContext.getCurrentInstance(),null,"CASE MAINTENANCE");
		FacesContext.getCurrentInstance().renderResponse();
	}

	/**
	 * Cancel button click event
	 * @return
	 */
	public String processCancel()
	{
		if(super.isInitialized())
		{
			FacesUtils.resetManagedBean("CaseInfoBackingBean");
		}
		return "CASE MAINTENANCE";
	}
	
	
	@Override
	public boolean isSubmitRendered() {
		if(operation.equalsIgnoreCase("INQUIRY"))
			return false;
		else 
			return true;
	}

	@Override
	public boolean isDeleteRendered() {
		if(operation.equalsIgnoreCase("INQUIRY") || operation.equalsIgnoreCase("ADD"))
			return false;
		else 
			return true;
	}
	
	private void setCheckBox() throws BusinessObjectException{
		if(getAdvanceIndicator() == true)
			planInfo.setAdvanceIndicator("Y");
		else
			planInfo.setAdvanceIndicator("N");
		if(getBillingIndicator() == true)
			planInfo.setBillingIndicator("Y");
		else
			planInfo.setBillingIndicator("N");
		if(getSpecialCaseIndicator() == true)
			planInfo.setSpecialCaseIndicator("Y");
		else
			planInfo.setSpecialCaseIndicator("N");
		if(getPreferredProducer() == true)
			planInfo.setPreferredProducer("Y");
		else
			planInfo.setPreferredProducer("N");

	}
}
