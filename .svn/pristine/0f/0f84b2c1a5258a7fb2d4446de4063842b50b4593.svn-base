package com.csc.fsg.life.webapp.pplus.template;

import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.List;

import javax.faces.component.UIComponent;
import javax.faces.component.UIInput;
import javax.faces.context.FacesContext;
import javax.faces.event.ValueChangeEvent;
import javax.faces.model.SelectItem;

import com.csc.fsg.life.biz.bo.BusinessObjectException;
import com.csc.fsg.life.biz.exception.BusinessException;
import com.csc.fsg.life.biz.service.ServiceManagerException;
import com.csc.fsg.life.biz.service.ServiceParam;
import com.csc.fsg.life.common.util.DateHelper;
import com.csc.fsg.life.dao.dataaccessor.DAOUtils;
import com.csc.fsg.life.pplus.arch.bo.InquiryRequest;
import com.csc.fsg.life.pplus.arch.service.AgreementInquiryMaintenanceService;
import com.csc.fsg.life.pplus.arch.service.ContractTemplateMaintenanceService;
import com.csc.fsg.life.pplus.context.PPlusUserContext;
import com.csc.fsg.life.pplus.policy.bo.AgentCommissions;
import com.csc.fsg.life.pplus.producer.bo.AgentCommissionTemplate;
import com.csc.fsg.life.pplus.producer.bo.AgentCommissionTemplatePlanTableOverrideData;
import com.csc.fsg.life.pplus.producer.bo.AgentCommissionTemplates;
import com.csc.fsg.life.pplus.producer.bo.AgentCommissionTemplatesAcrData;
import com.csc.fsg.life.pplus.producer.bo.AgentTemplate;
import com.csc.fsg.life.pplus.template.bo.ContractsTemplate;
import com.csc.fsg.life.pplus.template.bo.ContractsTemplateContracts;
import com.csc.fsg.life.webapp.util.FacesErrorUtil;
import com.csc.fsg.life.webapp.util.FacesUtils;
import com.csc.fsg.life.webapp.util.SelectHelper;

public class AgreementTemplateMaintenanceCustomBackingBean extends AgreementTemplateMaintenanceBackingBean{

	private String agentId;
	ContractsTemplate contractInq;
	Date oldTermDate;
	AgentCommissionTemplatePlanTableOverrideData agentCommissionTemplatePlanTableOverrideDataLocal;
	
	private FacesErrorUtil errorUtil = null;
	/**
	 * Default constructor.
	 */
	public AgreementTemplateMaintenanceCustomBackingBean()
	{
		errorUtil = new FacesErrorUtil("com.csc.fsg.life.webapp.pplus.template.AgreementTemplateMaintenanceCustom");
	}
	public void init() throws BusinessException{
		super.init();
		AgentTemplate p = ((PPlusUserContext)getUserContext()).getCurrentAgentTemplate();
		
		agentId = p.getAgentId();
		if (operation == null)
			setOperation("INQUIRY");

		if (getOperation().equalsIgnoreCase("INQUIRY")){
		fetchAgentCommissionTemplates();
		}
	}
	
	public String fetchAgentCommissionTemplates() throws BusinessObjectException
	{
		// delegate to business service for fetch processing
		try{
			ServiceParam param = buildServiceParam();

			InquiryRequest inquiryRequest = (InquiryRequest)getBean("inquiryRequest");
			inquiryRequest.init(getUserContext());
			
			inquiryRequest.setCompanyCode(getUserContext().getCompanyCode());
			inquiryRequest.setAgentId(DAOUtils.getJustifiedString(agentId, 10));
			
			if(agentCommissionTemplates==null){
				agentCommissionTemplates = (AgentCommissionTemplates)getAgreementTemplateMaintenanceService().inquire(param, inquiryRequest);
				contractInq = (ContractsTemplate)((ContractTemplateMaintenanceService)getService("contractTemplateMaintenanceService")).inquireContracts(param, inquiryRequest);
			}
			
		}
		catch (BusinessException e)
		{
			e.printStackTrace();
			FacesUtils.addErrorMessages(e);
			return "failure";
		}
		catch (Exception e)
		{
			e.printStackTrace();

			String message = "Error ocurred while processing: " + e.getMessage();
			FacesUtils.addErrorMessage(message);
			return "failure";
		}finally{
			if(agentCommissionTemplates==null){
				agentCommissionTemplates = (AgentCommissionTemplates)getBean("agentCommissionTemplates");
				agentCommissionTemplates.init(getUserContext());
				contractInq = (ContractsTemplate)getBean("contractInq");
				contractInq.init(getUserContext());
			}
			if(agentCommissionTemplate==null){
				agentCommissionTemplate = (AgentCommissionTemplate)getBean("agentCommissionTemplate");
				agentCommissionTemplate.init(getUserContext());
			}
		}
		return "success";
	}
	
	/**
	 * Value Change Event for the Row clicked by user.
	 */
	public void agentCommissionTemplatesAcrDataSelectedRowChanged(ValueChangeEvent event) throws ServiceManagerException, BusinessException
	{
		UIComponent component = event.getComponent();
		if (component instanceof UIInput) {
			UIInput input = (UIInput) component;
			input.updateModel(FacesContext.getCurrentInstance());
		}
		
		setOperation("UPDATE");
		
		if(getAgentCommissionTemplatesAcrDataSelectedObject()!=null){
			fetchAgentCommissionTemplate(getAgentCommissionTemplatesAcrDataSelectedObject());
		}
		if(event.getNewValue()==""){
			setAgentCommissionTemplatesAcrDataSelectedRows(String.valueOf(event.getOldValue()));
		}
		setDetailFields(getAgentCommissionTemplatesAcrDataSelectedObject());
		FacesContext.getCurrentInstance().getApplication().getNavigationHandler().handleNavigation(FacesContext.getCurrentInstance(),null,"AgreementTemplateMaintenance");

		FacesContext.getCurrentInstance().renderResponse();
	}

	private String fetchAgentCommissionTemplate(
			AgentCommissionTemplatesAcrData agentCommissionTemplatesAcrDataSelectedObject) {
		try {
			ServiceParam param = buildServiceParam();

			InquiryRequest inquiryRequest = (InquiryRequest)getBean("inquiryRequest");
			inquiryRequest.init(getUserContext());
			inquiryRequest.setCompanyCode(getUserContext().getCompanyCode());
			inquiryRequest.setAgentId(agentId);
			inquiryRequest.setAgentProfile(agentCommissionTemplatesAcrDataSelectedObject.getAgentProfile());
			inquiryRequest.setPplusTermDate(agentCommissionTemplatesAcrDataSelectedObject.getTerminationDate());
			// inquiryRequest.setPayeeTaxId(agentCommissionsAcrArea.getpayeeTaxId);

			agentCommissionTemplate = (AgentCommissionTemplate)getAgreementTemplateMaintenanceService().inquireAgentCommissionTemplate(param,
					inquiryRequest);

			setOperation("UPDATE");
			oldTermDate= agentCommissionTemplate.getAgentCommissionTemplateAgentCommissionData().getTerminationDate();
			if(oldTermDate == null){
				oldTermDate = DateHelper.parseDate9s("99999999", "yyyyMMdd");
			}
			
			
		} catch (BusinessException e) {
			FacesUtils.addErrorMessages(e);
			return "failure";
		} catch (Exception e) {
			String message = "Error ocurred while processing: "
					+ e.getMessage();
			FacesUtils.addInfoMessage(message);
			return "failure";
		}
		return "success";
	}
	
	/**
	 * Set the values of the Row clicked by user in the detail fields.
	 * @throws BusinessObjectException
	 */
	public void setDetailFields(AgentCommissionTemplatesAcrData agentCommissionTemplatesAcrData)throws BusinessObjectException
	{	
		if(agentCommissionTemplatesAcrData!=null){
			if(agentCommissionTemplatesAcrData.getTemplateSupPro().equalsIgnoreCase("***"))
				setTemplateInd(true);
			else
				setTemplateInd(false);
			if(agentCommissionTemplatesAcrData.getReferralFeeInd().equalsIgnoreCase("Y"))
				setReferralFeeInd(true);
			else
				setReferralFeeInd(false);
			if(agentCommissionTemplatesAcrData.getExpenseAllowanceInd().equalsIgnoreCase("Y"))
				setExpenseAllowanceInd(true);
			else
				setExpenseAllowanceInd(false);
			if(agentCommissionTemplatesAcrData.getServiceFeeInd().equalsIgnoreCase("Y"))
				setServiceFeeInd(true);
			else
				setServiceFeeInd(false);
			if(agentCommissionTemplatesAcrData.getNetCommissionInd().equalsIgnoreCase("Y"))
				setNetCommissionInd(true);
			else
				setNetCommissionInd(false);
		}
	}
	
	public String processSubmit() throws BusinessObjectException{
		if(validate().equalsIgnoreCase("success")){
			
			agentCommissionTemplate.setLastChangeDate(new Date(System.currentTimeMillis()));
			agentCommissionTemplate.setLastChangeOperator(getUserContext().getUserId());
			agentCommissionTemplate.getAgentCommissionTemplateAgentCommissionData().setLastChangeDate(new Date(System.currentTimeMillis()));
			agentCommissionTemplate.getAgentCommissionTemplateAgentCommissionData().setLastChangeOperator(getUserContext().getUserId());
			agentCommissionTemplate.getAgentCommissionTemplateAgentCommissionData().setTemplateInd("Y");
			agentCommissionTemplate.getAgentCommissionTemplateAgentCommissionData().setAgentId(agentId);
			agentCommissionTemplate.getAgentCommissionTemplateAgentCommissionData().setCompanyCode(getUserContext().getCompanyCode());
			agentCommissionTemplate.setAgentProfile(getAgentCommissionTemplate().getAgentCommissionTemplateAgentCommissionData().getAgentProfile());
			//Begin - Rel 8.2 SPR# 157 08/04/2008  - VA
			agentCommissionTemplate.getAgentCommissionTemplateAgentCommissionData().setTemplateSupId(DAOUtils.getJustifiedString(getAgentCommissionTemplate().getAgentCommissionTemplateAgentCommissionData().getTemplateSupId(), 10));
			//End - Rel 8.2 SPR# 157 08/04/2008  - VA
			if(getAgentCommissionTemplatesAcrDataSelectedObject()!=null){ 		// update
				processDetail();
				if(update())
					FacesUtils.resetManagedBean("AgreementTemplateMaintenanceBackingBean");
			}else{														// add
				
				agentCommissionTemplate.setAgentId(agentId);
				agentCommissionTemplate.setCompanyCode(getUserContext().getCompanyCode());
				processDetail();
				if(add())
					FacesUtils.resetManagedBean("AgreementTemplateMaintenanceBackingBean");
			}
		}
		return "AgreementTemplateMaintenance";
	}
	
	private String validate() throws BusinessObjectException {

	    // Validation for Agent Profile field
	    if(getAgentCommissionTemplate().getAgentCommissionTemplateAgentCommissionData().getAgentProfile()==null || getAgentCommissionTemplate().getAgentCommissionTemplateAgentCommissionData().getAgentProfile().trim().length()==0){
			FacesUtils.addErrorMessage("agentCommissionTemplateAgentCommissionTemplateAgentCommissionDataAgentProfile",errorUtil.getMessage("no_prof"));
	    }
		// Validation to Prepend 0's for Agent Profile Length less than 3
	    else if(getAgentCommissionTemplate().getAgentCommissionTemplateAgentCommissionData().getAgentProfile().trim().length() > 0 && getAgentCommissionTemplate().getAgentCommissionTemplateAgentCommissionData().getAgentProfile().trim().length()< 3) {
			if(getAgentCommissionTemplate().getAgentCommissionTemplateAgentCommissionData().getAgentProfile().trim().length() == 1)
				getAgentCommissionTemplate().getAgentCommissionTemplateAgentCommissionData().setAgentProfile("00" + getAgentCommissionTemplate().getAgentCommissionTemplateAgentCommissionData().getAgentProfile().trim());
			else
				getAgentCommissionTemplate().getAgentCommissionTemplateAgentCommissionData().setAgentProfile("0" + getAgentCommissionTemplate().getAgentCommissionTemplateAgentCommissionData().getAgentProfile().trim()) ;
		}

	    //Begin ** SPR 156 ** 8/4/2008 ** Rel 8.02
	    //Validation for Contract Type
	    if(getAgentCommissionTemplate().getAgentCommissionTemplateAgentCommissionData().getContractTypeCode().trim().length() == 0){
			FacesUtils.addErrorMessage("agentCommissionTemplateAgentCommissionTemplateAgentCommissionDataContractTypeCode",errorUtil.getMessage("no_contract"));
	    }
	    //End ** SPR 156 ** 8/4/2008 ** Rel 8.02
	    
	    //Begin ** SPR 158 ** 8/4/2008 ** Rel 8.02
	    //Validation for Service Date
	    if(getAgentCommissionTemplate().getAgentCommissionTemplateAgentCommissionData().getServiceDate()== null){
			FacesUtils.addErrorMessage("agentCommissionTemplateAgentCommissionTemplateAgentCommissionDataServiceDate",errorUtil.getMessage("invalid_ser_dte"));
	    }
	    //End ** SPR 158 ** 8/4/2008 ** Rel 8.02
	    
		if(getAgentCommissionTemplate().getAgentCommissionTemplateAgentCommissionData().getEffectiveDate()==null){
			FacesUtils.addErrorMessage("agentCommissionTemplateAgentCommissionTemplateAgentCommissionDataEffectiveDate",errorUtil.getMessage("invalid_eff_dte"));
		}
	    
	    // Validation for Agent Hierarchy Level
// SHK
	    if ((getAgentCommissionTemplate().getAgentCommissionTemplateAgentCommissionData().getHierarchyLevel() < 1) || (getAgentCommissionTemplate().getAgentCommissionTemplateAgentCommissionData().getHierarchyLevel()> 99) ){
// SHK
	    	FacesUtils.addErrorMessage("agentCommissionTemplateAgentCommissionTemplateAgentCommissionDataHierarchyLevel",errorUtil.getMessage("invalid_lvl"));
	    }

	    // Validation for Agent superior ID
	    if (getAgentCommissionTemplate().getAgentCommissionTemplateAgentCommissionData().getTemplateSupId()==null ||getAgentCommissionTemplate().getAgentCommissionTemplateAgentCommissionData().getTemplateSupId().trim().length()== 0 ){
	    	FacesUtils.addErrorMessage("agentCommissionTemplateAgentCommissionTemplateAgentCommissionDataTemplateSupId",errorUtil.getMessage("no_sup_prod_id"));
	    }

	    // Validation for Agent superior ID
	    if (getAgentCommissionTemplate().getAgentCommissionTemplateAgentCommissionData().getTemplateSupPro()==null || getAgentCommissionTemplate().getAgentCommissionTemplateAgentCommissionData().getTemplateSupPro().trim().length()==0){
	    	FacesUtils.addErrorMessage("agentCommissionTemplateAgentCommissionTemplateAgentCommissionDataTemplateSupPro",errorUtil.getMessage("no_prof"));
	    }

		// Validation to Prepend 0's for Superior Agent Profile Length less than 3
		if (getAgentCommissionTemplate().getSuperiorAgentProfile().trim().length() > 0 && getAgentCommissionTemplate().getSuperiorAgentProfile().trim().length() < 3) {
			if(getAgentCommissionTemplate().getSuperiorAgentProfile().trim().length() == 1)
				getAgentCommissionTemplate().setSuperiorAgentProfile("00" + getAgentCommissionTemplate().getSuperiorAgentProfile());
			else
				getAgentCommissionTemplate().setSuperiorAgentProfile("0" + getAgentCommissionTemplate().getSuperiorAgentProfile());
		}
		
	    // Validation for Net commission eligibility Date field
		 if(getNetCommissionInd()){
	            if (getAgentCommissionTemplate().getAgentCommissionTemplateAgentCommissionData().getNetCommEligibilityDate()==null){
	            	FacesUtils.addErrorMessage("agentCommissionTemplateAgentCommissionTemplateAgentCommissionDataNetCommEligibilityDate",errorUtil.getMessage("C479"));
	            }
		    }
		
	    if(getNetCommissionInd()){
	    	if(getAgentCommissionTemplate().getAgentCommissionTemplateAgentCommissionData().getNetCommEligibilityDate()!=null && getAgentCommissionTemplate().getAgentCommissionTemplateAgentCommissionData().getEffectiveDate()!=null){
	    		if (getAgentCommissionTemplate().getAgentCommissionTemplateAgentCommissionData().getNetCommEligibilityDate().before(getAgentCommissionTemplate().getAgentCommissionTemplateAgentCommissionData().getEffectiveDate())){
	            	FacesUtils.addErrorMessage("agentCommissionTemplateAgentCommissionTemplateAgentCommissionDataNetCommEligibilityDate",errorUtil.getMessage("net_comm_elig_dte_lt_eff_dte"));
	            }
	    	}
	    }

	    // Validation for termination Date
	    if(getAgentCommissionTemplate().getAgentCommissionTemplateAgentCommissionData().getTerminationDate()!=null && getAgentCommissionTemplate().getAgentCommissionTemplateAgentCommissionData().getEffectiveDate()!=null){
            if ( getAgentCommissionTemplate().getAgentCommissionTemplateAgentCommissionData().getTerminationDate().compareTo(getAgentCommissionTemplate().getAgentCommissionTemplateAgentCommissionData().getEffectiveDate())<=0) {
            	FacesUtils.addErrorMessage("agentCommissionTemplateAgentCommissionTemplateAgentCommissionDataEffectiveDate",errorUtil.getMessage("term_dte_lt_eff_dte"));
            }
            
         // Validation for termination reason
    		if(getAgentCommissionTemplate().getAgentCommissionTemplateAgentCommissionData().getTerminationReason()!=null){
    		    if(!validUpdateRecord())
    		        return "failure";
    		}else if(getAgentCommissionTemplate().getAgentCommissionTemplateAgentCommissionData().getTerminationReason().trim().length()==0){
    			FacesUtils.addErrorMessage("Please Enter a Termination Reason");
    		}

            if(getAgentCommissionTemplate().getAgentCommissionTemplateAgentCommissionData().getTerminationReason().equalsIgnoreCase("M1")|| getAgentCommissionTemplate().getAgentCommissionTemplateAgentCommissionData().getTerminationReason().equalsIgnoreCase("M1") || getAgentCommissionTemplate().getAgentCommissionTemplateAgentCommissionData().getTerminationReason().equalsIgnoreCase("ST")){
            	FacesUtils.addErrorMessage("You cannot enter a system generated reason");
            }
	    }else{
	    	
	    	if(!getAgentCommissionTemplate().getAgentCommissionTemplateAgentCommissionData().getTerminationReason().equalsIgnoreCase("")){
	    		FacesUtils.addErrorMessage("Please enter the Termination Date");
	    	}
	    }

	    // Checking Access Effective Date must be lesser than Access Termination Date
        if( getAgentCommissionTemplate().getAgentCommissionTemplateAgentCommissionData().getDartEffectiveDate()== null){
        	if(getAgentCommissionTemplate().getAgentCommissionTemplateAgentCommissionData().getDartTerminDate()!= null){
        		FacesUtils.addErrorMessage("agentCommissionTemplateAgentCommissionTemplateAgentCommissionDataDartEffectiveDate",errorUtil.getMessage("no_term_dte"));
        	}
        }else{
	        if(getAgentCommissionTemplate().getAgentCommissionTemplateAgentCommissionData().getDartTerminDate()!= null && getAgentCommissionTemplate().getAgentCommissionTemplateAgentCommissionData().getDartEffectiveDate()!=null){
	            if(getAgentCommissionTemplate().getAgentCommissionTemplateAgentCommissionData().getDartEffectiveDate().before(getAgentCommissionTemplate().getAgentCommissionTemplateAgentCommissionData().getDartTerminDate())){
	            	FacesUtils.addErrorMessage("agentCommissionTemplateAgentCommissionTemplateAgentCommissionDataDartEffectiveDate",errorUtil.getMessage("acc_term_dte_lt_acc_eff_dteAccess"));
	            }
	        }
        }

	    if(getTemplateInd()){
	        if(getAgentCommissionTemplate().getAgentCommissionTemplateAgentCommissionData().getReversionCode().equalsIgnoreCase("N") || getAgentCommissionTemplate().getAgentCommissionTemplateAgentCommissionData().getReversionCode().equalsIgnoreCase("L")){
	        	FacesUtils.addErrorMessage("agentCommissionTemplateAgentCommissionTemplateAgentCommissionDataReversionCode",errorUtil.getMessage("no_rev_sel"));
	        }
	    }
	    else
	    {
	    	if(!FacesUtils.hasErrorMessages()){
	    			ServiceParam param = buildServiceParam();
	    			InquiryRequest inquiryRequest = (InquiryRequest)getBean("inquiryRequest");
					inquiryRequest.init(getUserContext());
					
					inquiryRequest.setCompanyCode(getUserContext().getCompanyCode());
					inquiryRequest.setAgentId(DAOUtils.getJustifiedString(agentCommissionTemplate.getAgentCommissionTemplateAgentCommissionData().getTemplateSupId(), 10));
					inquiryRequest.setAgentProfile(agentCommissionTemplate.getAgentCommissionTemplateAgentCommissionData().getTemplateSupPro());
					inquiryRequest.setPplusDateKey(agentCommissionTemplate.getAgentCommissionTemplateAgentCommissionData().getEffectiveDate());
					
					AgentCommissions activeAcr = null;
					try {
						activeAcr = (AgentCommissions)(((AgreementInquiryMaintenanceService) getService("agreementInquiryMaintenanceService")).findActiveAcr(param, inquiryRequest));
					} catch (ServiceManagerException e) {
						e.printStackTrace();
					} catch (BusinessException e) {
						e.printStackTrace();
					}
		    	if(activeAcr!=null)
		    	{
		    		if(activeAcr.getAgentCommissionsAcrArea().get(0).getHierarchyLevel() <= agentCommissionTemplate.getAgentCommissionTemplateAgentCommissionData().getHierarchyLevel())
		    		FacesUtils.addErrorMessage("agentCommissionAgentCommissionAgentCommissionDataHierarchyLevel",errorUtil.getMessage("C416"));
		    	}
	    	}
	    	
	    }

	    // Validation for Revert Level
	    if(getAgentCommissionTemplate().getAgentCommissionTemplateAgentCommissionData().getReversionCode().equalsIgnoreCase("L")){
	        if (getAgentCommissionTemplate().getAgentCommissionTemplateAgentCommissionData().getRevertLevel()<=0 || getAgentCommissionTemplate().getAgentCommissionTemplateAgentCommissionData().getRevertLevel()>20){
	        		FacesUtils.addErrorMessage("agentCommissionTemplateAgentCommissionTemplateAgentCommissionDataRevertLevel",errorUtil.getMessage("invalid_lvl_value"));
	        }
	    }
	    
	    //Validation for Duplicate Agent Profile
	    if (getOperation().equalsIgnoreCase("ADD") && (getAgentCommissionTemplate().getAgentCommissionTemplateAgentCommissionData().getAgentProfile()!= null || !getAgentCommissionTemplate().getAgentCommissionTemplateAgentCommissionData().getAgentProfile().trim().equalsIgnoreCase(""))) {
			if(agentCommissionTemplates.getAgentCommissionTemplatesAcrData().size()>0){
				for(int i=agentCommissionTemplates.getAgentCommissionTemplatesAcrData().size()-1;i>=0;i--){
					AgentCommissionTemplatesAcrData agentCommissionTemplatesAcrData= agentCommissionTemplates.createAgentCommissionTemplatesAcrData();
					agentCommissionTemplatesAcrData = (AgentCommissionTemplatesAcrData)agentCommissionTemplates.getAgentCommissionTemplatesAcrData().get(i);
					if(getAgentCommissionTemplate().getAgentCommissionTemplateAgentCommissionData().getAgentProfile().equalsIgnoreCase(agentCommissionTemplatesAcrData.getAgentProfile())){
						FacesUtils.addErrorMessage("agentCommissionTemplateAgentCommissionTemplateAgentCommissionDataAgentProfile",errorUtil.getMessage("duplicate_prof"));
					}
				}
			}
	    }
	
	    getAgentCommissionTemplate().getAgentCommissionTemplateAgentCommissionData().setAgentProfile(getAgentCommissionTemplate().getAgentCommissionTemplateAgentCommissionData().getAgentProfile().toUpperCase());
	    
		if(getOperation().equals("ADD") && getAgentCommissionTemplate().getAgentCommissionTemplateAgentCommissionData().getReversionCode()==null){
			getAgentCommissionTemplate().getAgentCommissionTemplateAgentCommissionData().setReversionCode(" ");
		}
		if(getAgentCommissionTemplate().getAgentCommissionTemplateAgentCommissionData().getRevertAgentId()==null){
			getAgentCommissionTemplate().getAgentCommissionTemplateAgentCommissionData().setRevertAgentId(" ");
		}
		if(getAgentCommissionTemplate().getAgentCommissionTemplateAgentCommissionData().getRevertAgentPro()==null){
			getAgentCommissionTemplate().getAgentCommissionTemplateAgentCommissionData().setRevertAgentPro(" ");
		}
		if(getAgentCommissionTemplate().getAgentCommissionTemplateAgentCommissionData().getOtherBdCode()==null){
			getAgentCommissionTemplate().getAgentCommissionTemplateAgentCommissionData().setOtherBdCode(" ");
		}
		if(getAgentCommissionTemplate().getAgentCommissionTemplateAgentCommissionData().getOsjInd() == null){
			getAgentCommissionTemplate().getAgentCommissionTemplateAgentCommissionData().setOsjInd(" ");
		}
		if(getAgentCommissionTemplate().getAgentCommissionTemplateAgentCommissionData().getBdBranchNum() == null){
			getAgentCommissionTemplate().getAgentCommissionTemplateAgentCommissionData().setBdBranchNum(" ");
		}
		if(getAgentCommissionTemplate().getAgentCommissionTemplateAgentCommissionData().getBrokerDealerNum() == null){
			getAgentCommissionTemplate().getAgentCommissionTemplateAgentCommissionData().setBrokerDealerNum(" ");
		}
		if(getAgentCommissionTemplate().getAgentCommissionTemplateAgentCommissionData().getTemplateId() == null){
			getAgentCommissionTemplate().getAgentCommissionTemplateAgentCommissionData().setTemplateId(" ");
		}
		if(getAgentCommissionTemplate().getAgentCommissionTemplateAgentCommissionData().getRevertLevel() == null){
			getAgentCommissionTemplate().getAgentCommissionTemplateAgentCommissionData().setRevertLevel(new Long(0));
		}
		if(getAgentCommissionTemplate().getAgentCommissionTemplateAgentCommissionData().getNetCommEligibilityDate()==null){
			getAgentCommissionTemplate().getAgentCommissionTemplateAgentCommissionData().setNetCommEligibilityDate(getAgentCommissionTemplate().getAgentCommissionTemplateAgentCommissionData().getEffectiveDate());
		}
		if (FacesUtils.hasErrorMessages())
			return "failure";

	    return "success";
	}
	
	public void processDetail() throws BusinessObjectException
	{
		if(getReferralFeeInd())
			agentCommissionTemplate.getAgentCommissionTemplateAgentCommissionData().setReferralFeeInd("Y");
		else
			agentCommissionTemplate.getAgentCommissionTemplateAgentCommissionData().setReferralFeeInd("N");
		if(getExpenseAllowanceInd())
			agentCommissionTemplate.getAgentCommissionTemplateAgentCommissionData().setExpenseAllowanceInd("Y");
		else
			agentCommissionTemplate.getAgentCommissionTemplateAgentCommissionData().setExpenseAllowanceInd("N");
		if(getServiceFeeInd())
			agentCommissionTemplate.getAgentCommissionTemplateAgentCommissionData().setServiceFeeInd("Y");
		else
			agentCommissionTemplate.getAgentCommissionTemplateAgentCommissionData().setServiceFeeInd("N");
		if(getNetCommissionInd())
			agentCommissionTemplate.getAgentCommissionTemplateAgentCommissionData().setNetCommissionInd("Y");
		else
			agentCommissionTemplate.getAgentCommissionTemplateAgentCommissionData().setNetCommissionInd("N");

	}
	
public boolean add() {
		
		// delegate to business service for add processing
 		try {
 			ServiceParam param = buildServiceParam();
 			getAgreementTemplateMaintenanceService().add(param, agentCommissionTemplate);
			// transaction processed successfully
			setSuccessful(true);
			setFieldChangeInd(false);

			FacesUtils.addInfoMessage(baseErrorUtil.getMessage("transaction_successful"));
			return true;
	 	} catch (BusinessException e) {
	 		FacesUtils.addErrorMessages(e);
            saveMessages();
	 		return false;
		} catch (Exception e) {
			e.printStackTrace();
			
	 		FacesUtils.addErrorMessage(baseErrorUtil.getMessage("transaction_error", e.getMessage()));
            saveMessages();
			return false;
		}
	}

	/**
	 * Invoke the business service to perform the update.
	 * @return The JSF navigation ID to forward to.  Returns 'failure' on 
	 * error, and 'success' on success.
	 */
	public boolean update() {
		
		// delegate to business service for update processing
 		try {
 			ServiceParam param = buildServiceParam();
 			
			getAgreementTemplateMaintenanceService().update(param, agentCommissionTemplate);
			// transaction processed successfully
			setSuccessful(true);
			setFieldChangeInd(false);
	
	 		FacesUtils.addInfoMessage(baseErrorUtil.getMessage("transaction_successful"));
	 		return true;
	 	} catch (BusinessException e) {
	 		FacesUtils.addErrorMessages(e);
            saveMessages();
	 		return false;
		} catch (Exception e) {
			e.printStackTrace();
			
	 		FacesUtils.addErrorMessage(baseErrorUtil.getMessage("transaction_error", e.getMessage()));
            saveMessages();
			return false;
		}
	}

	/**
	 * Invoke the business service to perform the delete.
	 * @return The JSF navigation ID to forward to.  Returns 'failure' on 
	 * error, and 'success' on success.
	 */
	public boolean delete() {
		
		// delegate to business service for delete processing
 		try {
 			ServiceParam param = buildServiceParam();
 			
 			getAgreementTemplateMaintenanceService().delete(param, agentCommissionTemplate);
			// transaction processed successfully
			setSuccessful(true);
			setFieldChangeInd(false);
			
			FacesUtils.addInfoMessage(baseErrorUtil.getMessage("transaction_successful"));
			return true;
	 	} catch (BusinessException e) {
	 		FacesUtils.addErrorMessages(e);
            saveMessages();
	 		return false;
		} catch (Exception e) {
			e.printStackTrace();
			
	 		FacesUtils.addErrorMessage(baseErrorUtil.getMessage("transaction_error", e.getMessage()));
            saveMessages();
			return false;
		}
	}
	public boolean validUpdateRecord() {
	    if(getAgentCommissionTemplate().getAgentCommissionTemplateAgentCommissionData().getTerminationReason().equalsIgnoreCase("M1") || getAgentCommissionTemplate().getAgentCommissionTemplateAgentCommissionData().getTerminationReason().equalsIgnoreCase("M2") || getAgentCommissionTemplate().getAgentCommissionTemplateAgentCommissionData().getTerminationReason().equalsIgnoreCase("ST")){
	        if(getOperation().equalsIgnoreCase("UPDATE")){
	        	FacesUtils.addErrorMessage(errorUtil.getMessage("chnges_for_last_prof"));
        		return false;
	        }else{
	        	FacesUtils.addErrorMessage(errorUtil.getMessage("del_for_last_prof"));
	        	return false;
	        }
	    }
	    return true;
	}	
	
	public String processAdd() throws BusinessObjectException{
		setOperation("ADD");
		setAgentCommissionTemplatesAcrDataSelectedRows("");
		agentCommissionTemplate = (AgentCommissionTemplate)getBean("agentCommissionTemplate");
		agentCommissionTemplate.init(getUserContext());
		setTemplateInd(false);
		setReferralFeeInd(false);
		setExpenseAllowanceInd(false);
		setServiceFeeInd(false);
		setNetCommissionInd(false);
		return "AgreementTemplateMaintenance";
	}
	public List<SelectItem> getAgentCommissionTemplateAgentCommissionTemplateAgentCommissionDataContractTypeCodeOptions(){
		List<SelectItem> selectedList = SelectHelper.setUpSelectItem(getUserContext(), "ContractTypeCode");
		List<SelectItem> temp =new ArrayList<SelectItem>();
		if(contractInq!=null){
			List<ContractsTemplateContracts> contracts = contractInq.getContractsTemplateContracts();
			for(int i=0;i<contractInq.getContractsTemplateContracts().size();i++){
				ContractsTemplateContracts contract = contracts.get(i);
				String contractTypeCode = contract.getContractType();
				for(int j=0;j<selectedList.size();j++){
					SelectItem item = selectedList.get(j);
					if(contractTypeCode.equalsIgnoreCase((String)item.getValue())){
						temp.add(item);
						break;
					}
				}
			}
			selectedList = new ArrayList<SelectItem>();
			SelectItem spaces = new SelectItem();
			spaces.setLabel(" ");
			spaces.setValue(" ");
			selectedList.add(spaces);
			selectedList.addAll(temp);
		}
		return selectedList;
	}
	
	public String processDelete(){
		if(delete())
			FacesUtils.resetManagedBean("AgreementTemplateMaintenanceBackingBean");
		return "AgreementTemplateMaintenance";
	}

	/**
	 * Reset the page to its initial state
	 */
	public String processCancel(){
		FacesUtils.resetManagedBean("AgreementTemplateMaintenanceBackingBean");
		return "AgreementTemplateMaintenance";
	}
	
	/**
	 * Create a new instance of copy object used to encapsulate Rate Override information.
	 * 
	 * @return String
	 * 			String constant used for JSF navigation.
	 */
	public String addRateOverride() 
	{
		try 
		{
			setRateOverrideDisplayMode("A");
			setAgentCommissionTemplatePlanTableOverrideDataSelectedRows("");
			clearDetailFields();
			getAgentCommissionTemplate().createAgentCommissionTemplatePlanTableOverrideData();
		} 
		catch (BusinessException e) 
		{
			e.printStackTrace();
			FacesUtils.addErrorMessages(e);
			return "failure";
		}
		catch (ArrayIndexOutOfBoundsException e) 
		{
			e.printStackTrace();			
			FacesUtils.addErrorMessage(baseErrorUtil.getMessage("table_overflow"));
			return "failure";
		}

		return "success";
	}

	/**
	 * Create a new instance of copy object used to encapsulate Rate Override information.
	 * 
	 * @return String
	 * 			String constant used for JSF navigation.
	 * @throws BusinessObjectException 
	 */
	public String updateRateOverride() throws BusinessObjectException 
	{
		setRateOverrideDisplayMode("U");
		agentCommissionTemplatePlanTableOverrideDataLocal = getAgentCommissionTemplatePlanTableOverrideDataSelectedObject();		
		mapDetailWithSelectedIndexRow();
		return "success";
	}

	/**
	 * Create a new instance of copy object used to encapsulate Rate Override information.
	 * 
	 * @return String
	 * 			String constant used for JSF navigation.
	 */
	public String deleteRateOverride() 
	{

		try
		{
			setRateOverrideDisplayMode("");
			getAgentCommissionTemplate().removeAgentCommissionTemplatePlanTableOverrideData(getAgentCommissionTemplatePlanTableOverrideDataSelectedObject());
		} 
		catch(BusinessException e) 
		{
			e.printStackTrace();
			FacesUtils.addErrorMessages(e);
			return "failure";
		}
		catch(ArrayIndexOutOfBoundsException e) 
		{
			e.printStackTrace();			
			FacesUtils.addErrorMessage(baseErrorUtil.getMessage("table_underflow"));
			return "failure";
		}

		setAgentCommissionTemplatePlanTableOverrideDataSelectedRows("");
		setFieldChangeInd(true);
		return "success";
	}

	private void clearDetailFields()
	{
		setCoveragePlanCode("");
		setCommissionRateOverride(0.0);
		setProductCode("");
		setTableEntryOverride("");
	}	

	private void mapDetailWithSelectedIndexRow()
	{
		setCoveragePlanCode(agentCommissionTemplatePlanTableOverrideDataLocal.getCoveragePlanCode());
		setCommissionRateOverride(agentCommissionTemplatePlanTableOverrideDataLocal.getCommissionRateOverride());
		setProductCode(agentCommissionTemplatePlanTableOverrideDataLocal.getProductCode());
		setTableEntryOverride(agentCommissionTemplatePlanTableOverrideDataLocal.getTableEntryOverride());
	}

	/**
	 * Return a flag indicating whether the Co-Owner Detail group should be rendered.
	 * 
	 * @return boolean
	 */
	public boolean isRateOverRideDetailModalDialogRendered() 
	{
		return getAgentCommissionTemplate().getAgentCommissionTemplatePlanTableOverrideData() != null;
	}

	private boolean validateOverrides() {

		boolean isCorrectFlag = true;
		if(getProductCode() == null || getProductCode().trim().equals("")){
			isCorrectFlag = false;
			FacesUtils.addErrorMessage("productCode",errorUtil.getMessage("no_product_cde"));
		}
		if(getCoveragePlanCode() == null || getCoveragePlanCode().trim().equals("")){
			isCorrectFlag = false;
			FacesUtils.addErrorMessage("coveragePlanCode",errorUtil.getMessage("no_cov_plan_cde"));
		}
		if((getCommissionRateOverride()==null || getCommissionRateOverride() == 0.00) && (getTableEntryOverride() == null || getTableEntryOverride().trim().equals(""))){
			isCorrectFlag = false;
			FacesUtils.addErrorMessage("commissionRateOverride",errorUtil.getMessage("no_rate_entry"));
		}else if(getCommissionRateOverride()!=null && getCommissionRateOverride() != 0.00 && getTableEntryOverride() != null && !getTableEntryOverride().trim().equals("")){
			isCorrectFlag = false;
			FacesUtils.addErrorMessage("commissionRateOverride",errorUtil.getMessage("both_rate_entries"));
		}

		if(getCommissionRateOverride()!=null && (getCommissionRateOverride() < 0.00 || getCommissionRateOverride() > 200.00)){
			isCorrectFlag = false;
			FacesUtils.addErrorMessage("commissionRateOverride",errorUtil.getMessage("invalid_comm_rate"));
		}

		for (Iterator<AgentCommissionTemplatePlanTableOverrideData> iterator = agentCommissionTemplate.getAgentCommissionTemplatePlanTableOverrideData().iterator(); iterator.hasNext();) {
			AgentCommissionTemplatePlanTableOverrideData existingList = iterator.next();
			if(!(getRateOverrideDisplayMode().equalsIgnoreCase("U") && existingList.equals(getAgentCommissionTemplatePlanTableOverrideDataSelectedObject()))){
				if(existingList.getCoveragePlanCode().equalsIgnoreCase(getCoveragePlanCode()) && existingList.getProductCode().equalsIgnoreCase(getProductCode())){
					isCorrectFlag = false;
					FacesUtils.addErrorMessage("coveragePlanCode",errorUtil.getMessage("combination_exists"));
				}
			}
		}
		return isCorrectFlag;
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
		if(validateOverrides()){
			if (getRateOverrideDisplayMode().equalsIgnoreCase("A"))
			{
				setAgentCommissionTemplatePlanTableOverrideDataSelectedRows("");
				List<AgentCommissionTemplatePlanTableOverrideData> rateOverRideList = getAgentCommissionTemplate().getAgentCommissionTemplatePlanTableOverrideData();
				try
				{
					agentCommissionTemplatePlanTableOverrideDataLocal = (AgentCommissionTemplatePlanTableOverrideData)getBean("agentCommissionTemplatePlanTableOverrideData");
					agentCommissionTemplatePlanTableOverrideDataLocal.init(getUserContext());
					agentCommissionTemplatePlanTableOverrideDataLocal.setCoveragePlanCode(getCoveragePlanCode());
					agentCommissionTemplatePlanTableOverrideDataLocal.setProductCode(getProductCode());
					if(getCommissionRateOverride()!=null){
						agentCommissionTemplatePlanTableOverrideDataLocal.setOverrideIndicator("R");
					}
					if(getTableEntryOverride()!=null && !getTableEntryOverride().trim().equals("")){
						agentCommissionTemplatePlanTableOverrideDataLocal.setOverrideIndicator("T");
					}
					agentCommissionTemplatePlanTableOverrideDataLocal.setCommissionRateOverride(getCommissionRateOverride());
					agentCommissionTemplatePlanTableOverrideDataLocal.setTableEntryOverride(getTableEntryOverride());
					rateOverRideList.add(agentCommissionTemplatePlanTableOverrideDataLocal);
				}
				catch (ArrayIndexOutOfBoundsException e)
				{
					setRateOverrideDisplayMode("");
					baseErrorUtil.addBundleMessage("table_overflow");
					return "failure";
				}
				catch (BusinessException e)
				{
					setRateOverrideDisplayMode("");
					baseErrorUtil.addBundleMessage("table_overflow");
					return "failure";
				}
			}

			if (getRateOverrideDisplayMode().equals("U"))
			{
				try
				{			
					agentCommissionTemplatePlanTableOverrideDataLocal = getAgentCommissionTemplatePlanTableOverrideDataSelectedObject();
					agentCommissionTemplatePlanTableOverrideDataLocal.setCoveragePlanCode(getCoveragePlanCode());
					agentCommissionTemplatePlanTableOverrideDataLocal.setProductCode(getProductCode());
					agentCommissionTemplatePlanTableOverrideDataLocal.setCommissionRateOverride(getCommissionRateOverride());
					agentCommissionTemplatePlanTableOverrideDataLocal.setTableEntryOverride(getTableEntryOverride());
					if(getCommissionRateOverride()!=null){
						agentCommissionTemplatePlanTableOverrideDataLocal.setOverrideIndicator("R");
					}
					if(getTableEntryOverride()!=null && !getTableEntryOverride().trim().equals("")){
						agentCommissionTemplatePlanTableOverrideDataLocal.setOverrideIndicator("T");
					}
				}
				catch (BusinessException e)
				{
					setRateOverrideDisplayMode("");
					baseErrorUtil.addBundleMessage("table_overflow");
					return "failure";
				}
			}
			setRateOverrideDisplayMode("");
			setFieldChangeInd(true);
			return "success";
		}else{
			return "failure";
		}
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
		setRateOverrideDisplayMode("");
		FacesContext context = FacesContext.getCurrentInstance();
		UIComponent modalDialogForm = null;

		modalDialogForm = context.getViewRoot().findComponent("rateOverRideDetailModalDialogModalDialogForm");
		if (modalDialogForm != null)
			modalDialogForm.getChildren().clear();

		return "success";

	} 

}
