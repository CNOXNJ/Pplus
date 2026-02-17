package com.csc.fsg.life.webapp.pplus.template;

import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.GregorianCalendar;
import java.util.List;

import javax.faces.component.UIComponent;
import javax.faces.component.UIInput;
import javax.faces.context.FacesContext;
import javax.faces.event.ValueChangeEvent;
import javax.faces.model.SelectItem;

import org.springframework.beans.support.MutableSortDefinition;
import org.springframework.beans.support.PropertyComparator;
import org.springframework.util.StringUtils;

import com.csc.fsg.life.biz.bo.BusinessObjectException;
import com.csc.fsg.life.biz.exception.BusinessException;
import com.csc.fsg.life.biz.exception.BusinessMessage;
import com.csc.fsg.life.biz.service.ServiceManagerException;
import com.csc.fsg.life.biz.service.ServiceParam;
import com.csc.fsg.life.pplus.arch.bo.InquiryRequest;
import com.csc.fsg.life.pplus.context.PPlusUserContext;
import com.csc.fsg.life.pplus.producer.bo.AgentTemplate;
import com.csc.fsg.life.pplus.template.bo.ContractTemplate;
import com.csc.fsg.life.pplus.template.bo.ContractsTemplate;
import com.csc.fsg.life.pplus.template.bo.ContractsTemplateContracts;
import com.csc.fsg.life.webapp.util.FacesErrorUtil;
import com.csc.fsg.life.webapp.util.FacesUtils;
import com.csc.fsg.life.webapp.util.SelectHelper;

public class ContractTemplateMaintenanceCustomBackingBean extends ContractTemplateMaintenanceBackingBean{

	private FacesErrorUtil errorUtil = null;
	
	/**
	 * Constructor.
	 */
	public ContractTemplateMaintenanceCustomBackingBean()
	{
		errorUtil = new FacesErrorUtil("com.csc.fsg.life.webapp.pplus.template.ContractTemplateMaintenanceCustom");
	}
	
	//Inquiry 
	private String result;
	private String companyCode;
	private String agentId;
	
	public void init() throws BusinessException
	{
		// Call framework first.
		super.init();
		if(contractsTemplate == null){
			PPlusUserContext context = (PPlusUserContext)getUserContext();
			AgentTemplate agentTemplate = context.getCurrentAgentTemplate();
			companyCode = agentTemplate.getCompanyCode();
			agentId = agentTemplate.getAgentId();
			setOperation("INQUIRY");
			inquireContracts();
		}
	}
	
	private String inquireContracts() throws BusinessObjectException {
		try{
			ServiceParam param = buildServiceParam();
			
			InquiryRequest inquiryRequest = (InquiryRequest)getBean("inquiryRequest");
			inquiryRequest.init(getUserContext());
			inquiryRequest.setCompanyCode(companyCode);
			inquiryRequest.setAgentId(agentId);

			contractsTemplate =(ContractsTemplate)getContractTemplateMaintenanceService().inquireContracts(param, inquiryRequest);
		}
		catch (BusinessException e)
		{
	 		String errorCode = ((BusinessMessage)(e.getMessages().get(0))).getCode();
	 		if(!errorCode.equalsIgnoreCase("C093") && !errorCode.equalsIgnoreCase("D211"))
	 			FacesUtils.addErrorMessages(e);
			return "failure";
		}
		catch (Exception e)
		{
			String message = "Error ocurred while processing: " + e.getMessage();
			FacesUtils.addInfoMessage(message);
			return "failure";
		}finally{
			if(contractsTemplate==null){
				contractsTemplate = (ContractsTemplate)getBean("contractsTemplate");
				contractsTemplate.init(getUserContext());
			}
			if(contractTemplate==null){
				contractTemplate = (ContractTemplate)getBean("contractTemplate");
				contractTemplate.init(getUserContext());
			}
		}
		return "success";
	}
	
	/**
	 * Method to inquire the Contract Template details
	 * @return
	 * @throws BusinessObjectException 
	 */	
	private String inquireContract(ContractsTemplateContracts contractsTemplateContracts) throws BusinessObjectException {
		try{
			ServiceParam param = buildServiceParam();
			
			InquiryRequest inquiryRequest = (InquiryRequest)getBean("inquiryRequest");
			inquiryRequest.init(getUserContext());
			inquiryRequest.setCompanyCode(companyCode);
			inquiryRequest.setAgentId(agentId);
			inquiryRequest.setContractType(contractsTemplateContracts.getContractType());

			contractTemplate =(ContractTemplate)getContractTemplateMaintenanceService().inquireContract(param, inquiryRequest);
			
			if(contractTemplate!=null){
				if(contractTemplate.getStatusCode().equalsIgnoreCase("A"))
					contractTemplate.setTerminationDate(null);
				if(contractTemplate.getAbcQualifier().equalsIgnoreCase("P")){
					setAbcFactor1("");
					if(contractTemplate.getAbcFactor()==0)
						setAbcFactor("");
					else if(contractTemplate.getAbcFactor()<10)	
						setAbcFactor("0"+contractTemplate.getAbcFactor().toString());
					else
						setAbcFactor(contractTemplate.getAbcFactor().toString());
				}else if(contractTemplate.getAbcQualifier().equalsIgnoreCase("C")){
					setAbcFactor("");
					if(contractTemplate.getAbcFactor()==0)
						setAbcFactor1("");
					else if(contractTemplate.getAbcFactor()<10)	
						setAbcFactor1("0"+contractTemplate.getAbcFactor().toString());
					else
						setAbcFactor1(contractTemplate.getAbcFactor().toString());
				}

				if(contractTemplate.getCommissionVestingDuration()==0)
					setCommissionVestingDuration("");
				else if(contractTemplate.getCommissionVestingDuration()<10)	
					setCommissionVestingDuration("0"+contractTemplate.getCommissionVestingDuration().toString());
				else
					setCommissionVestingDuration(contractTemplate.getCommissionVestingDuration().toString());

				if(contractTemplate.getServiceFeeVestingDuration()==0)
					setServiceFeeVestingDuration("");
				else if(contractTemplate.getServiceFeeVestingDuration()<10)	
					setServiceFeeVestingDuration("0"+contractTemplate.getServiceFeeVestingDuration().toString());
				else
					setServiceFeeVestingDuration(contractTemplate.getServiceFeeVestingDuration().toString());

				if(contractTemplate.getExpAllowanceVestingDuration()==0)
					setExpAllowanceVestingDuration("");
				else if(contractTemplate.getExpAllowanceVestingDuration()<10)	
					setExpAllowanceVestingDuration("0"+contractTemplate.getExpAllowanceVestingDuration().toString());
				else
					setExpAllowanceVestingDuration(contractTemplate.getExpAllowanceVestingDuration().toString());

				if(contractTemplate.getAbcVestingDuration()==0)
					setAbcVestingDuration("");
				else if(contractTemplate.getAbcVestingDuration()<10)	
					setAbcVestingDuration("0"+contractTemplate.getAbcVestingDuration().toString());
				else
					setAbcVestingDuration(contractTemplate.getAbcVestingDuration().toString());

			}
		}
		catch (BusinessException e)
		{
			FacesUtils.addErrorMessages(e);
			return "failure";
		}
		catch (Exception e)
		{
			String message = "Error ocurred while processing: " + e.getMessage();
			FacesUtils.addInfoMessage(message);
			return "failure";
		}
		return "success";
	}
	
	private String validate() throws BusinessObjectException {
		
		if(contractTemplate.getContractType().trim().equalsIgnoreCase("")){
			FacesUtils.addErrorMessage("contractTemplateContractType",errorUtil.getMessage("no_contract_type"));
			return "failure";
		}
		
		if(getOperation().equalsIgnoreCase("A"))
		{
			if (!isContractTypeValid(contractTemplate.getContractType()))
				FacesUtils.addErrorMessage("contractTemplateContractType", errorUtil.getMessage("invalid_contract_type"));
			
										//Validation for Duplicate Contracts
			if(contractTemplate.getContractType()!=null){
				List<ContractsTemplateContracts> contractList = contractsTemplate.getContractsTemplateContracts();
				for(int i=0;i<contractList.size();i++){
					ContractsTemplateContracts contract = contractList.get(i);
					if(contractTemplate.getContractType().equalsIgnoreCase(contract.getContractType())){
						FacesUtils.addErrorMessage("contractTemplateContractType",errorUtil.getMessage("C126"));
						break;
					}
				}
			}
			
			//Termination not allowed when adding a contract
			if(contractTemplate.getStatusCode().equalsIgnoreCase("T")){
				FacesUtils.addErrorMessage("contractTemplateStatusCode",errorUtil.getMessage("term_invalid_for_add"));
			}
			
			contractTemplate.setTerminationDate(null);
		}
		
		if(contractTemplate.getEffectiveDate()==null){
			FacesUtils.addErrorMessage("contractTemplateEffectiveDate",errorUtil.getMessage("invalid_eff_dte"));
		}
		
		if(contractTemplate.getVestingRule()!=null && contractTemplate.getVestingRule().trim().equalsIgnoreCase("") ){
			FacesUtils.addErrorMessage("contractTemplateVestingRule",errorUtil.getMessage("invalid_comm_vesting_rule"));
		}
		
		//Validation for Commission Vesting Duration
		if (contractTemplate.getCommissionVestingCode()!=null && !contractTemplate.getCommissionVestingCode().trim().equalsIgnoreCase("") 
	    &&  !contractTemplate.getCommissionVestingCode().equalsIgnoreCase("N")
	    &&  getCommissionVestingDuration()!= null && getCommissionVestingDuration().equalsIgnoreCase(" ")) {
			FacesUtils.addErrorMessage("commissionVestingDuration",errorUtil.getMessage("invalid_comm_vesting_dur"));
	    }

		//Validation for Service Fee Vesting Duration
	    if (contractTemplate.getServiceFeeVestingCode()!= null && !contractTemplate.getServiceFeeVestingCode().trim().equalsIgnoreCase("")
	    &&  !contractTemplate.getServiceFeeVestingCode().equalsIgnoreCase("N")
	    && getServiceFeeVestingDuration()!= null && getServiceFeeVestingDuration().equalsIgnoreCase(" ")) {
			FacesUtils.addErrorMessage("serviceFeeVestingDuration",errorUtil.getMessage("invalid_ser_fee"));
	    }

		//Validation for Expense Allowance Vesting Duration
	    if (contractTemplate.getExpAllowanceVestingCode()!= null && !contractTemplate.getExpAllowanceVestingCode().trim().equalsIgnoreCase("")
	    &&  !contractTemplate.getExpAllowanceVestingCode().equalsIgnoreCase("N")
	    && getExpAllowanceVestingDuration()!= null && getExpAllowanceVestingDuration().equalsIgnoreCase(" ")) {
			FacesUtils.addErrorMessage("expAllowanceVestingDuration",errorUtil.getMessage("invalid_exp_allowance"));
	    }

		//Validation for ABC Vesting Duration
	    if (contractTemplate.getAbcVestingCode()!= null && !contractTemplate.getAbcVestingCode().trim().equalsIgnoreCase("")
	    &&  !contractTemplate.getAbcVestingCode().equalsIgnoreCase("N")
	    && getAbcVestingDuration()!= null && getAbcVestingDuration().equalsIgnoreCase(" ")) {
			FacesUtils.addErrorMessage("abcVestingDuration",errorUtil.getMessage("invalid_abc"));
	    }

	    if(FacesUtils.hasErrorMessages()){
	    	return "failure";
	    }
			
		
		if(contractTemplate.getStatusCode().equalsIgnoreCase("T")){		//In the case of update
			
			if(contractTemplate.getTerminationDate()==null){
				FacesUtils.addErrorMessage("contractTemplateTerminationDate",errorUtil.getMessage("invalid_term_dte"));
				return "failure";
			}
			
			Date date = new Date();
// SHK
/*			if(date.after(contractTemplate.getTerminationDate()))
				if(!transformEventValueToString(date).equalsIgnoreCase(transformEventValueToString(contractTemplate.getTerminationDate()))){
					FacesUtils.addErrorMessage("contractTemplateTerminationDate",errorUtil.getMessage("C238"));
					return "failure";
				}
*/
// SHK
			Calendar cal = GregorianCalendar.getInstance();
			cal.setTime(date);
			cal.add(Calendar.DATE, 30);
			date = cal.getTime();

			if(contractTemplate.getTerminationDate().after(date)){
				FacesUtils.addErrorMessage("contractTemplateTerminationDate",errorUtil.getMessage("C079"));
				return "failure";
			}
		}
		
		if(contractTemplate.getAbcQualifier().equalsIgnoreCase("C") ){
			if(getAbcFactor1() == null || getAbcFactor1().trim().length()== 0){
				FacesUtils.addErrorMessage("abcFactor1",errorUtil.getMessage("invalid_abc_factor"));
				return "failure";
			}else
				contractTemplate.setAbcFactor(Long.valueOf(getAbcFactor1()));
		}

		if(contractTemplate.getAbcQualifier().equalsIgnoreCase("P"))
			if(getAbcFactor() == null || getAbcFactor().trim().equalsIgnoreCase("")){
				FacesUtils.addErrorMessage("abcFactor",errorUtil.getMessage("invalid_abc_factor"));
				return "failure";
			}else
				contractTemplate.setAbcFactor(Long.valueOf(getAbcFactor()));

	    if(contractTemplate.getCommissionVestingCode()== null || contractTemplate.getCommissionVestingCode().trim().equalsIgnoreCase("")){
	    	contractTemplate.setCommissionVestingCode("N");
	    }	    
	    
	    if(contractTemplate.getServiceFeeVestingCode()== null || contractTemplate.getServiceFeeVestingCode().trim().equalsIgnoreCase("")){
	    	contractTemplate.setServiceFeeVestingCode("N");
	    }
	    
	    if(contractTemplate.getExpAllowanceVestingCode()== null || contractTemplate.getExpAllowanceVestingCode().trim().equalsIgnoreCase("")){
	    	contractTemplate.setExpAllowanceVestingCode("N");
	    }	    
	    
	    if(contractTemplate.getAbcVestingCode()== null || contractTemplate.getAbcVestingCode().trim().equalsIgnoreCase("")){
	    	contractTemplate.setAbcVestingCode("N");
	    }
	    
	    if(contractTemplate.getCommissionVestingCode().equalsIgnoreCase("N")){
	    	contractTemplate.setCommissionVestingDuration(new Long("00"));
	    }else
	    	contractTemplate.setCommissionVestingDuration(Long.valueOf(getCommissionVestingDuration()));

	    if(contractTemplate.getServiceFeeVestingCode().equalsIgnoreCase("N")){
	    	contractTemplate.setServiceFeeVestingDuration(new Long("00"));
	    }else{
	    	contractTemplate.setServiceFeeVestingDuration(Long.valueOf(getServiceFeeVestingDuration()));
	    }

	    if(contractTemplate.getExpAllowanceVestingCode().equalsIgnoreCase("N")){
	    	contractTemplate.setExpAllowanceVestingDuration(new Long("00"));
	    }else
	    	contractTemplate.setExpAllowanceVestingDuration(Long.valueOf(getExpAllowanceVestingDuration()));

	    if(contractTemplate.getAbcVestingCode().equalsIgnoreCase("N")){
	    	contractTemplate.setAbcVestingDuration(new Long("00"));
	    }else
	    	contractTemplate.setAbcVestingDuration(Long.valueOf(getAbcVestingDuration()));
	    
	    return "success";
	}
	
	/**
	 * Invoke the business service to perform the update.
	 * @return The JSF navigation ID to forward to.  Returns 'failure' on 
	 * error, and 'success' on success.
	 * @throws BusinessObjectException 
	 */
	public String processSubmit() throws BusinessObjectException{
		result = validate();
		if(result.equalsIgnoreCase("success")){
			contractTemplate.setLastChangeDate(new Date(System.currentTimeMillis()));
			contractTemplate.setLastChangeOperator(getUserContext().getUserId());
	
			if(getContractsTemplateContractsSelectedObject()!=null){ 		//update
				result = update();
			}else{														//add
				contractTemplate.setCompanyCode(companyCode);
				contractTemplate.setTemplateInd("Y");
				contractTemplate.setAgentId(agentId);
				contractTemplate.setStatusCode("A");
				contractTemplate.setTemplateId("");
				result = add();
			}
			if(result.equalsIgnoreCase("success"))
				FacesUtils.resetManagedBean("ContractTemplateMaintenanceBackingBean");
		}
		return result;
	}


	/**
	 * Method to process Delete functionality
	 * @return
	 * @throws BusinessObjectException 
	 */
	public String processDelete() throws BusinessObjectException{
		inquireContract(getContractsTemplateContractsSelectedObject());
		result = delete();
		if(result.equalsIgnoreCase("success"))
			FacesUtils.resetManagedBean("ContractTemplateMaintenanceBackingBean");
		return result;
	}


	/**
	 * Value Change Event for the Row clicked by user.
	 * @throws ServiceManagerException, BusinessException	
	 */
	public void contractsTemplateContractsSelectedRowChanged(ValueChangeEvent event) throws ServiceManagerException, BusinessException
	{
		UIComponent component = event.getComponent();
		if (component instanceof UIInput) {
			UIInput input = (UIInput) component;
			input.updateModel(FacesContext.getCurrentInstance());
		}
		
		if (getContractsTemplateContractsSelectedObject() != null)
		{
			inquireContract(getContractsTemplateContractsSelectedObject());

			// Set display value of contract type to reflect the core
			// value in the newly-selected row.
			setContractTypeDisplayValue("");
			List<SelectItem> allOptions = getAllContractTypeOptions();
			for (SelectItem option : allOptions)
			{
				if (option.getValue().equals(contractTemplate.getContractType()))
				{
					setContractTypeDisplayValue(option.getLabel());
					break;
				}
			}		
		}
		
		if(event.getNewValue()==""){
			setContractsTemplateContractsSelectedRows(String.valueOf(event.getOldValue()));
		}
		
		setOperation("UPDATE");
		
		FacesContext.getCurrentInstance().getApplication().getNavigationHandler().handleNavigation(FacesContext.getCurrentInstance(),null,"TEMPLATE_MAINT_CONTRACT");
		FacesContext.getCurrentInstance().renderResponse();
	}


	public String processAdd() throws BusinessObjectException{
		contractTemplate = (ContractTemplate)getBean("contractTemplate");
		contractTemplate.init(getUserContext());
		setContractTypeDisplayValue("");
		contractTemplate.setAbcQualifier("N");
		setAbcFactor("");
		setAbcFactor1("");
		setAbcVestingDuration("");
		setCommissionVestingDuration("");
		setExpAllowanceVestingDuration("");
		setTemplateName("");
		setServiceFeeVestingDuration("");
		setContractsTemplateContractsSelectedRows("");
		setOperation("ADD");
	
		return "TEMPLATE_MAINT_CONTRACT";
	}


/**
 * Invoke the business service to perform the add.
 * @return The JSF navigation ID to forward to.  Returns 'failure' on 
 * error, and 'success' on success.
 */
	public String add() {
		
		// delegate to business service for add processing
		try {
			ServiceParam param = buildServiceParam();
				
			getContractTemplateMaintenanceService().add(param, contractTemplate);
	
			// transaction processed successfully
			setSuccessful(true);
			setFieldChangeInd(false);
	
			FacesUtils.addInfoMessage(baseErrorUtil.getMessage("transaction_successful"));
	 	} catch (BusinessException e) {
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

/**
 * Invoke the business service to perform the update.
 * @return The JSF navigation ID to forward to.  Returns 'failure' on 
 * error, and 'success' on success.
 */
	public String update() {
	
		// delegate to business service for update processing
		try {
			ServiceParam param = buildServiceParam();
				
			getContractTemplateMaintenanceService().update(param, contractTemplate);
	
			// transaction processed successfully
			setSuccessful(true);
			setFieldChangeInd(false);
	
	 		FacesUtils.addInfoMessage(baseErrorUtil.getMessage("transaction_successful"));
	 	} catch (BusinessException e) {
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

/**
 * Invoke the business service to perform the delete.
 * @return The JSF navigation ID to forward to.  Returns 'failure' on 
 * error, and 'success' on success.
 */
	public String delete() {
	
		// delegate to business service for delete processing
		try {
			ServiceParam param = buildServiceParam();
				
			getContractTemplateMaintenanceService().delete(param, contractTemplate);
	
			// transaction processed successfully
			setSuccessful(true);
			setFieldChangeInd(false);
			
			FacesUtils.addInfoMessage(baseErrorUtil.getMessage("transaction_successful"));
	 	} catch (BusinessException e) {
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

	
		
	/**
	 * Reset the page to its initial state
	 */
	public String processCancel(){
		FacesUtils.resetManagedBean("ContractTemplateMaintenanceBackingBean");
		return "TEMPLATE_MAINT_CONTRACT";
	}
	
	/**
	 * Get a list of suggestions for ContractTypeSuggestions.
	 *
	 * @param partialInput
	 *        The partial input accumulated in the text control associated with 
	 *        the suggestion box, from which this method call is originating.
	 *
	 * @return The list of items used to populate the suggestion box
	 *         associated with ContractTypeSuggestions.   
	 */
	@Override
	public List<SelectItem> getContractTemplateContractTypeSuggestions(Object partialInput)
	{
		contractTypeDisplayValue = null;
		
		List<SelectItem> visibleOptions = new ArrayList<SelectItem>();
		String input = (String) partialInput;
		
		if (StringUtils.hasText(input))
		{
			List<SelectItem> allOptions = getAllContractTypeOptions();
			if (input.matches("^[\\*]+$"))
			{
				visibleOptions.addAll(allOptions);
			}
			else
			{
				input = input.toUpperCase();
				for (SelectItem option : allOptions)
					if (option.getLabel().toUpperCase().startsWith(input))
						visibleOptions.add(option);
			}
			
			PropertyComparator.sort(visibleOptions, new MutableSortDefinition("label", true, true));
		}
		
		contractTypeSuggestions = visibleOptions;
		return visibleOptions;
	}

	/**
	 * Respond to row selection in the suggestion box associated 
	 * with ContractTypeSuggestions.   
	 * <p>
	 * This method should be overridden in a subclass, in order to provide 
	 * a meaningful response.
	 */
	@Override
	public void setSelectedContractTemplateContractType()
	{
		try
		{
			SelectItem selectedRow = (SelectItem) contractTypeSuggestions.get(selectedContractTemplateContractTypeSuggestionIndex);
			contractTemplate.setContractType((String) selectedRow.getValue());
			contractTypeDisplayValue = selectedRow.getLabel().toUpperCase();
		}
		catch (IndexOutOfBoundsException e)
		{
			FacesUtils.addErrorMessage(e.toString());
			e.printStackTrace();
		}
		catch (BusinessException e)
		{
			FacesUtils.addErrorMessages(e);
			e.printStackTrace();
		}
	}

	/**
	 * Contract Type is now implemented as a text input augmented 
	 * with a suggestion box.  Because of this, it no longer 
	 * provides automatic limitation of input only to valid values, 
	 * like a dropdown control does.  An explicit edit is provided
	 * here to validate the contract type input.
	 * 
	 * @return A flag indicating whether value of the provided 
	 *         <em>contractType</em> matches one of those defined
	 *         in AVM.
	 */
	private boolean isContractTypeValid(String contractType)
	{
		List<SelectItem> allOptions = getAllContractTypeOptions();
		for (SelectItem option : allOptions)
			if (option.getValue().equals(contractType))
				return true;
		
		return false;
	}
	
	/**
	 * @return A list of all valid contract types, as defined in AVM.
	 */
	private List<SelectItem> getAllContractTypeOptions()
	{
		List<SelectItem> allOptions = SelectHelper.setUpSelectItem(getUserContext(), "ContractTypeCode");
		return allOptions;
	}
}
