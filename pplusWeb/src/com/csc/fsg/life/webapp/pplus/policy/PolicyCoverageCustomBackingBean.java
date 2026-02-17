package com.csc.fsg.life.webapp.pplus.policy;

import java.util.Calendar;
import java.util.Date;
import java.util.Vector;

import javax.faces.component.UIComponent;
import javax.faces.component.UIInput;
import javax.faces.context.FacesContext;
import javax.faces.event.ValueChangeEvent;
import javax.servlet.ServletContext;

import org.springframework.context.ApplicationContext;
import org.springframework.web.context.support.WebApplicationContextUtils;

import com.csc.fsg.life.biz.bo.BusinessObjectException;
import com.csc.fsg.life.biz.copyobject.CopyObjectException;
import com.csc.fsg.life.biz.exception.BusinessException;
import com.csc.fsg.life.biz.service.ServiceManagerException;
import com.csc.fsg.life.biz.service.ServiceParam;
import com.csc.fsg.life.dao.dataaccessor.DAOUtils;
import com.csc.fsg.life.pplus.arch.bo.InquiryRequest;
import com.csc.fsg.life.pplus.arch.service.PolicyCoverageService;
import com.csc.fsg.life.pplus.context.PPlusUserContext;
import com.csc.fsg.life.pplus.policy.bo.PolicyCommission;
import com.csc.fsg.life.pplus.policy.bo.PolicyCoverageInq;
import com.csc.fsg.life.pplus.policy.bo.PolicyCoverageInqCoverageIoArea;
import com.csc.fsg.life.webapp.util.FacesUtils;

public class PolicyCoverageCustomBackingBean extends  PolicyCoverageBackingBean
{
	boolean flag;
	String comp;	//CNODSS2PPS-78 START
	public void init() throws BusinessException
	{
		if (isInitialized())
		return;

		super.init();
		 
		 setIndexDetails();
	}
	
	/**
	 * fill the Coverage index details
	 */
	private void setIndexDetails() 
	{
		try
		{
			ServiceParam param = buildServiceParam();
			PolicyCommission policyCommission = ((PPlusUserContext) getUserContext()).getCurrentPolicy();
			InquiryRequest inquiryRequest = (InquiryRequest)getBean("inquiryRequest");
			inquiryRequest.init(getUserContext());
			inquiryRequest.setCompanyCode(policyCommission.getCompanyCode());
			inquiryRequest.setMasterId(DAOUtils.getJustifiedString(policyCommission.getPolicyNumber(), 15));
			PolicyCoverageService service = (PolicyCoverageService)getService("policyCoverageService");
			policyCoverageInq  = (PolicyCoverageInq)service.inquire(param, inquiryRequest);
			//CNODSS2PPS-78 START
			comp = policyCommission.getCompanyCode();
			savingCompanyCodeForCoverageScreen = comp;
			System.out.println("Company Code on coverage screen - "+savingCompanyCodeForCoverageScreen);
			//CNODSS2PPS-78 END
			if(policyCoverageInq == null)
				return;
			// set application environment 
			ServletContext servletContext = FacesUtils.getServletContext();
	        ApplicationContext context = 
	            WebApplicationContextUtils.getWebApplicationContext(servletContext);
			

			for(int i=0;i<policyCoverageInq.getPolicyCoverageInqCoverageIoArea().size();i++)
			{
				java.util.GregorianCalendar today = new java.util.GregorianCalendar();
				int todayYear = today.get(Calendar.YEAR);
				int todayMonth = today.get(Calendar.MONTH) + 1;
				int todayDay = today.get(Calendar.DAY_OF_MONTH);
				
				java.text.SimpleDateFormat form = new java.text.SimpleDateFormat();
				form.format(policyCoverageInq.getPolicyCoverageInqCoverageIoArea().get(i).getEffectiveDate());	
				int effectiveYear = form.getCalendar().get(Calendar.YEAR);
				int effectiveMonth = form.getCalendar().get(Calendar.MONTH) + 1;
				int effectiveDay = form.getCalendar().get(Calendar.DAY_OF_MONTH);

				// SHK
				int duration = Math.max(0,todayYear - effectiveYear);
				// SHK
				if (effectiveMonth < todayMonth)
					duration++;
				else if ( effectiveMonth == todayMonth)
						if(effectiveDay <= todayDay)
							duration++;
				// SHK
				if (duration < 1) {
					duration = 1;
				}
				// ARSHAD//using UserArea2 as suggested by kuldeep not in use
				policyCoverageInq.getPolicyCoverageInqCoverageIoArea().get(i).setSigningAgent((String.valueOf(duration)));      ;
			}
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
	
	/**
	 * Value Change Event for the Row clicked by user.
	 */
	public void policyCoverageInqCoverageIoAreaSelectedRowChanged(ValueChangeEvent event) throws ServiceManagerException, BusinessException
	{
		UIComponent component = event.getComponent();
		if (component instanceof UIInput) {
			UIInput input = (UIInput) component;
			input.updateModel(FacesContext.getCurrentInstance());
		}
		
		if(getPolicyCoverageInqCoverageIoAreaSelectedObject()!=null )
			setGroupFields();
// SHK 10/29/2014 146056
		if (getPolicyCoverageInqCoverageIoAreaSelectedObject() != null)
			setPolicyCoverageInqCoverageIoArea(getPolicyCoverageInqCoverageIoAreaSelectedObject());
// SHK 10/29/2014 146056
		FacesContext.getCurrentInstance().getApplication()
		.getNavigationHandler().handleNavigation(
				FacesContext.getCurrentInstance(), null,
				"POLICY_COVERAGE");
		
		if(event.getNewValue()==""){
			setPolicyCoverageInqCoverageIoAreaSelectedRows(String.valueOf(event.getOldValue()));
		}
		
		FacesContext.getCurrentInstance().renderResponse();
	}
	
	/**
	 * fill the Coverage detail,
	 * Deposit Allocation details
	 * Non-Standard Deposit & Commission Codes fields details
	 */
	private void setGroupFields() {
		
		PolicyCommission policyCommission = ((PPlusUserContext) getUserContext()).getCurrentPolicy();
		policyCoverageInqCoverageIoArea = getPolicyCoverageInqCoverageIoAreaSelectedObject();
		
		if(flag)
		{
			setPlanName(policyCoverageInqCoverageIoArea.getUserArea1());
			setTargetPremium(policyCoverageInqCoverageIoArea.getUserArea2());
			setAnnualPremium(policyCoverageInqCoverageIoArea.getInsuredDob());
		}
		else
		{
			setTargetPremium("");
			setAnnualPremium("");
			for(int i=0;i<policyCoverageInq.getPolicyCoverageInqCoverageIoArea().size();i++)
			{
				if(policyCoverageInq.getPolicyCoverageInqCoverageIoArea().get(i).getCoveragePhase().equalsIgnoreCase("01"))
					setPlanName(policyCoverageInq.getPolicyCoverageInqCoverageIoArea().get(i).getPlanCode());
			}
		}
		setDuration(policyCoverageInqCoverageIoArea.getSigningAgent());
		
			if(policyCoverageInqCoverageIoArea.getStatusCode().equalsIgnoreCase("A"))
				setStatusCode("Active");
			if(policyCoverageInqCoverageIoArea.getStatusCode().equalsIgnoreCase("S"))
				setStatusCode("Submit Advance");
			if(policyCoverageInqCoverageIoArea.getStatusCode().equalsIgnoreCase("T"))
				setStatusCode("Terminated");
			
		setFirstYrDepositTotalDeposit(policyCoverageInqCoverageIoArea.getFregularPremiums()+policyCoverageInqCoverageIoArea.getFdumpInPremiums());
		setRenewalDepositTotalDeposit(policyCoverageInqCoverageIoArea.getRregularPremiums()+policyCoverageInqCoverageIoArea.getRdumpInPremiums());
		setFirstYrDepositTotalCategoryDep(policyCoverageInqCoverageIoArea.getFcategory1Premiums()+policyCoverageInqCoverageIoArea.getFcategory2Premiums()+policyCoverageInqCoverageIoArea.getFcategory3Premiums());
		setRenewalDepositTotalCategoryDep(policyCoverageInqCoverageIoArea.getRcategory1Premiums()+policyCoverageInqCoverageIoArea.getRcategory2Premiums()+policyCoverageInqCoverageIoArea.getRcategory3Premiums());
		setStandardDeposit(policyCoverageInqCoverageIoArea.getModalPremium());
		setSpecialClassCode(policyCoverageInqCoverageIoArea.getSpecialClassCode());
// SHK
		setCoverageQualifer(policyCoverageInqCoverageIoArea.getCoverageQualifier());
// SHK

		if(policyCoverageInqCoverageIoArea.getPolicyCoverageInqCoverageIoAreaFlatExtraCommissionCode().size() != 0)
			setFlatExtraCommissionCode(policyCoverageInqCoverageIoArea.getPolicyCoverageInqCoverageIoAreaFlatExtraCommissionCode().get(0).getFlatExtraCommissionCode());
		
		
	}
	
	/**
	 * redirect to PolicyProducer page
	 * @return
	 */
	public String processProducerInfo(){
		FacesUtils.setRequestAttribute("prodGrp", policyCoverageInqCoverageIoArea.getProducerGroupCode());		
		return "POLPRODUCER";
	}

	/**
	 * redirect to PolicyAdvances page
	 * @return
	 */
	public String processAdvanceInfo(){
		FacesUtils.setRequestAttribute("covSeq", Long.valueOf(policyCoverageInqCoverageIoArea.getCoveragePhase()));
		FacesUtils.setRequestAttribute("prodGrp", policyCoverageInqCoverageIoArea.getProducerGroupCode());
		return "ADVANCESPOL";
	}

// SHK 10/29/2014 146056
	public String processSubmit() {
		try {
			if (validateOnSubmit().equalsIgnoreCase("fail"))
				return "POLICY_COVERAGE";

			update();
			ServiceParam param = buildServiceParam();
			getPolicyCoverageService().update(param, policyCoverageInqCoverageIoArea);
			FacesUtils.resetManagedBean("PolicyCoverageBackingBean");

			// transaction processed successfully
			setSuccessful(true);
			setFieldChangeInd(false);
			FacesUtils.addInfoMessage(baseErrorUtil.getMessage("transaction_successful"));
		}
		catch (BusinessException e) {
	 		FacesUtils.addErrorMessages(e);
	        saveMessages();
	 		return "failure";
		} catch (Exception e) {
			e.printStackTrace();
	 		FacesUtils.addErrorMessage(baseErrorUtil.getMessage("transaction_error", e.getMessage()));
	        saveMessages();
			return "failure";
		}

		return "success";
	}

	private String validateOnSubmit() throws CopyObjectException, BusinessObjectException {
		return "pass";
	}

	private void update() throws CopyObjectException, BusinessObjectException {
		PolicyCoverageInqCoverageIoArea cov = getPolicyCoverageInqCoverageIoAreaSelectedObject();
		if (cov != null) {
			cov.setLastChangeDate(new Date(System.currentTimeMillis()));
			cov.setLastChangeOperator(getUserContext().getUserId());
		}
	}

	public String processCancel() {
		FacesUtils.resetManagedBean("PolicyCoverageBackingBean");
		return "POLICY_COVERAGE";
	}
// SHK 10/29/2014 146056
	
	/*  START: Raghu Pulishetti 12/1/2015 151522 */
	public boolean isGeneralEditFieldsVisible(){
		boolean isCOV = false;
		if(policyCoverageInqCoverageIoArea!=null){
			isCOV = true;
		}
		return isCOV;
	}
	/*  END: Raghu Pulishetti 12/1/2015 151522 */
	
	
}
