package com.csc.fsg.life.webapp.pplus.producer;

import java.text.ParseException;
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
import org.springframework.dao.DataAccessException;
import org.springframework.util.StringUtils;

import com.csc.fsg.life.biz.bo.BusinessObjectException;
import com.csc.fsg.life.biz.exception.BusinessException;
import com.csc.fsg.life.biz.service.ServiceManagerException;
import com.csc.fsg.life.biz.service.ServiceParam;
import com.csc.fsg.life.common.util.DateHelper;
import com.csc.fsg.life.dao.dataaccessor.DAOUtils;
import com.csc.fsg.life.pplus.arch.bo.AprModel;
import com.csc.fsg.life.pplus.arch.bo.ContractModel;
import com.csc.fsg.life.pplus.arch.bo.Contracts;
import com.csc.fsg.life.pplus.arch.bo.InquiryRequest;
import com.csc.fsg.life.pplus.arch.bo.Producer;
import com.csc.fsg.life.pplus.arch.service.AgreementInquiryMaintenanceService;
import com.csc.fsg.life.pplus.arch.service.DetailedSearchService;
import com.csc.fsg.life.pplus.context.PPlusUserContext;
import com.csc.fsg.life.webapp.util.FacesErrorUtil;
import com.csc.fsg.life.webapp.util.FacesUtils;
import com.csc.fsg.life.webapp.util.SelectHelper;
import com.ibatis.common.jdbc.exception.NestedSQLException;

public class ContractsMaintenanceCustomBackingBean 
	extends ContractsMaintenanceBackingBean
{
	private static final String OPERATION_INQUIRY = "INQUIRY";
	private static final String OPERATION_ADD = "ADD";
	private static final String OPERATION_UPDATE = "UPDATE";
	
	private FacesErrorUtil errorUtil = null;
	
	/**
	 * Constructor.
	 */
	public ContractsMaintenanceCustomBackingBean()
	{
		errorUtil = new FacesErrorUtil("com.csc.fsg.life.webapp.pplus.producer.ContractsMaintenanceCustom");
	}
	
	private String result;
	private String cpyCde;
	private String agentId;
	String comp; //C55964
	
	@Override
	public void init()
		throws BusinessException
	{
		// Call framework first.
		super.init();
		PPlusUserContext context = (PPlusUserContext)getUserContext();
		Producer p = context.getCurrentProducer();
		cpyCde = p.getCompanyCode();
		agentId = p.getProducerId();
		comp = p.getCompanyCode();//C55964
		savedCompanyCodeContract = comp;//C55964
		if(operation==null)
			setOperation(OPERATION_INQUIRY);
		
		if(getOperation().equalsIgnoreCase(OPERATION_INQUIRY))
			fetchContracts();
	}

	private String fetchContracts() throws BusinessObjectException {
		try{
			savedCompanyCodeContract = comp;//C55964
			ContractModel contModel = (ContractModel)getBean("contractModel");
			contModel.init(getUserContext());
			
			contModel.setCompanyCode(cpyCde);
			contModel.setAgentId(agentId);
			
			contractModel=((DetailedSearchService)getService("detailedSearchService")).selectListFromCONTRACT(getUserContext(), contModel);
		}
		catch (DataAccessException e) {
			String sqlState = ((NestedSQLException) e.getCause()).getSQLState();
			FacesUtils.addErrorMessage(sqlErrorUtil.getMessage(sqlState));
		}
		catch (Exception e)
		{
//			e.printStackTrace();
			String message = "Error ocurred while processing: " + e.getMessage();
			FacesUtils.addInfoMessage(message);
			return "failure";
		}finally{
			if(contracts==null){
				contracts = (Contracts)getBean("contracts");
				contracts.init(getUserContext());
			}
		}
		return "success";
	}

	private String fetchContract(ContractModel contMod) {
		try{
			ServiceParam param = buildServiceParam();
			
			InquiryRequest inquiryRequest = (InquiryRequest)getBean("inquiryRequest");
			inquiryRequest.init(getUserContext());
			inquiryRequest.setCompanyCode(cpyCde);
			inquiryRequest.setAgentId(agentId);
			inquiryRequest.setContractType(contMod.getContractType());
// SHK
			inquiryRequest.setPplusTermDate(contMod.getTerminationDte());
// SHK
			contracts =(Contracts)getContractsMaintenanceService().inquireContract(param, inquiryRequest);
			
			if(contracts!=null){
				if(contracts.getStatusCode().equalsIgnoreCase("A"))
					contracts.setTerminationDate(null);
// SHK
				else
					contracts.setNewTermDate(contracts.getTerminationDate());
// SHK
				if(contracts.getAbcQualifier().equalsIgnoreCase("P")){
					setAbcFactor1("");
					if(contracts.getAbcFactor()==0)
						setAbcFactor("");
					else if(contracts.getAbcFactor()<10)	
						setAbcFactor("0"+contracts.getAbcFactor().toString());
					else
						setAbcFactor(contracts.getAbcFactor().toString());
				}else if(contracts.getAbcQualifier().equalsIgnoreCase("C")){
					setAbcFactor("");
					if(contracts.getAbcFactor()==0)
						setAbcFactor1("");
					else if(contracts.getAbcFactor()<10)	
						setAbcFactor1("0"+contracts.getAbcFactor().toString());
					else
						setAbcFactor1(contracts.getAbcFactor().toString());
				}

				if(contracts.getCommissionVestingDuration()==0)
					setCommissionVestingDuration("");
				else if(contracts.getCommissionVestingDuration()<10)	
					setCommissionVestingDuration("0"+contracts.getCommissionVestingDuration().toString());
				else
					setCommissionVestingDuration(contracts.getCommissionVestingDuration().toString());

				if(contracts.getServiceFeeVestingDuration()==0)
					setServiceFeeVestingDuration("");
				else if(contracts.getServiceFeeVestingDuration()<10)	
					setServiceFeeVestingDuration("0"+contracts.getServiceFeeVestingDuration().toString());
				else
					setServiceFeeVestingDuration(contracts.getServiceFeeVestingDuration().toString());

				if(contracts.getExpAllowanceVestingDuration()==0)
					setExpAllowanceVestingDuration("");
				else if(contracts.getExpAllowanceVestingDuration()<10)	
					setExpAllowanceVestingDuration("0"+contracts.getExpAllowanceVestingDuration().toString());
				else
					setExpAllowanceVestingDuration(contracts.getExpAllowanceVestingDuration().toString());

				if(contracts.getAbcVestingDuration()==0)
					setAbcVestingDuration("");
				else if(contracts.getAbcVestingDuration()<10)	
					setAbcVestingDuration("0"+contracts.getAbcVestingDuration().toString());
				else
					setAbcVestingDuration(contracts.getAbcVestingDuration().toString());

				if(contracts.getTemplateId()!=null && !contracts.getTemplateId().trim().equalsIgnoreCase("")){
					AprModel request = (AprModel) getBean("aprModel");
					request.setCompanyCode(getUserContext().getCompanyCode());
					request.setAgentId(DAOUtils.getJustifiedString(contracts.getTemplateId().trim(),10));
					AprModel apr = ((AgreementInquiryMaintenanceService)getService("agreementInquiryMaintenanceService")).inquireTemplateNameFromAPR(request, getUserContext());
					setTemplateName(apr.getCorporateName());
				}
			}
		}
		catch (BusinessException e)
		{
//			e.printStackTrace();
			FacesUtils.addErrorMessages(e);
			return "failure";
		}
		catch (Exception e)
		{
//			e.printStackTrace();
			String message = "Error ocurred while processing: " + e.getMessage();
			FacesUtils.addInfoMessage(message);
			return "failure";
		}
		return "success";
	}

	public String processSubmit() throws BusinessObjectException{
		result = validate();
		if(result.equalsIgnoreCase("success")){
			contracts.setLastChangeDate(new Date(System.currentTimeMillis()));
			contracts.setLastChangeOperator(getUserContext().getUserId8());

			if(getContractModelSelectedObject()!=null){ 		//update
				result = update();
			}else{														//add
				contracts.setCompanyCode(cpyCde);
				contracts.setTemplateInd("N");
				contracts.setAgentId(agentId);
				result = add();
			}
			if(result.equalsIgnoreCase("success"))
				FacesUtils.resetManagedBean("ContractsMaintenanceBackingBean");
		}
		return result;
	}
	
	private String validate() throws BusinessObjectException {
		
		if(contracts.getContractType().trim().equalsIgnoreCase("")){
			FacesUtils.addErrorMessage("contractsContractType",errorUtil.getMessage("no_contract_type"));
			return "failure";
		}
		
		if(getOperation().equalsIgnoreCase(OPERATION_ADD))
		{
			if (!isContractTypeValid(contracts.getContractType()))
				FacesUtils.addErrorMessage("contractsContractType", errorUtil.getMessage("invalid_contract_type"));
			
			//Validation for Duplicate Contracts
			if(contracts.getContractType()!=null){
				for(int i=0;i<contractModel.size();i++){
					ContractModel contract = (ContractModel)contractModel.get(i);
					if(contracts.getContractType().equalsIgnoreCase(contract.getContractType())){
						FacesUtils.addErrorMessage("contractsContractType",errorUtil.getMessage("C126"));
						break;
					}
				}
			}
			
			//Termination not allowed when adding a contract
			if(contracts.getStatusCode().equalsIgnoreCase("T")){
				FacesUtils.addErrorMessage("contractsStatusCode",errorUtil.getMessage("term_invalid_for_add"));
			}
			
			contracts.setTerminationDate(null);
		}
		
		if(contracts.getEffectiveDate()==null){
			FacesUtils.addErrorMessage("contractsEffectiveDate",errorUtil.getMessage("invalid_eff_dte"));
		}
		
		if(contracts.getVestingRule()!=null && contracts.getVestingRule().trim().equalsIgnoreCase("") ){
			FacesUtils.addErrorMessage("contractsVestingRule",errorUtil.getMessage("invalid_comm_vesting_rule"));
		}
		
		//Validation for Commission Vesting Duration
		if (contracts.getCommissionVestingCode()!=null && !contracts.getCommissionVestingCode().trim().equalsIgnoreCase("") 
	    &&  !contracts.getCommissionVestingCode().equalsIgnoreCase("N")
	    &&  getCommissionVestingDuration()!= null && getCommissionVestingDuration().equalsIgnoreCase(" ")) {
			FacesUtils.addErrorMessage("commissionVestingDuration",errorUtil.getMessage("invalid_comm_vesting_dur"));
	    }

		//Validation for Service Fee Vesting Duration
	    if (contracts.getServiceFeeVestingCode()!= null && !contracts.getServiceFeeVestingCode().trim().equalsIgnoreCase("")
	    &&  !contracts.getServiceFeeVestingCode().equalsIgnoreCase("N")
	    && getServiceFeeVestingDuration()!= null && getServiceFeeVestingDuration().equalsIgnoreCase(" ")) {
			FacesUtils.addErrorMessage("serviceFeeVestingDuration",errorUtil.getMessage("invalid_ser_fee"));
	    }

		//Validation for Expense Allowance Vesting Duration
	    if (contracts.getExpAllowanceVestingCode()!= null && !contracts.getExpAllowanceVestingCode().trim().equalsIgnoreCase("")
	    &&  !contracts.getExpAllowanceVestingCode().equalsIgnoreCase("N")
	    && getExpAllowanceVestingDuration()!= null && getExpAllowanceVestingDuration().equalsIgnoreCase(" ")) {
			FacesUtils.addErrorMessage("expAllowanceVestingDuration",errorUtil.getMessage("invalid_exp_allowance"));
	    }

		//Validation for ABC Vesting Duration
	    if (contracts.getAbcVestingCode()!= null && !contracts.getAbcVestingCode().trim().equalsIgnoreCase("")
	    &&  !contracts.getAbcVestingCode().equalsIgnoreCase("N")
	    && getAbcVestingDuration()!= null && getAbcVestingDuration().equalsIgnoreCase(" ")) {
			FacesUtils.addErrorMessage("abcVestingDuration",errorUtil.getMessage("invalid_abc"));
	    }

	    if(FacesUtils.hasErrorMessages())
			return "failure";
		
		if(contracts.getStatusCode().equalsIgnoreCase("T")){		//In the case of update
			
			if(contracts.getNewTermDate()==null){
				FacesUtils.addErrorMessage("contractsNewTermDate",errorUtil.getMessage("invalid_term_dte"));
				return "failure";
			}
			
			Date date = new Date();
// SHK
/*			if(date.after(contracts.getNewTermDate()))
				if(!transformEventValueToString(date).equalsIgnoreCase(transformEventValueToString(contracts.getNewTermDate()))){
					FacesUtils.addErrorMessage("contractsNewTermDate",errorUtil.getMessage("C238"));
					return "failure";
				}
*/
// SHK
			Calendar cal = GregorianCalendar.getInstance();
			cal.setTime(date);
			cal.add(Calendar.DATE, 30);
			date = cal.getTime();

			if(contracts.getNewTermDate().after(date)){
				FacesUtils.addErrorMessage("contractsNewTermDate",errorUtil.getMessage("C079"));
				return "failure";
			}
		}
		
		if(contracts.getAbcQualifier().equalsIgnoreCase("C") ){
			if(getAbcFactor1().trim().length()== 0){
				FacesUtils.addErrorMessage("abcFactor1",errorUtil.getMessage("invalid_abc_factor"));
				return "failure";
			}else
				contracts.setAbcFactor(Long.valueOf(getAbcFactor1()));
		}

		if(contracts.getAbcQualifier().equalsIgnoreCase("P"))
			if(getAbcFactor().trim().equalsIgnoreCase("")){
				FacesUtils.addErrorMessage("abcFactor",errorUtil.getMessage("invalid_abc_factor"));
				return "failure";
			}else
				contracts.setAbcFactor(Long.valueOf(getAbcFactor()));

	    if(contracts.getCommissionVestingCode()== null || contracts.getCommissionVestingCode().trim().equalsIgnoreCase("")){
	    	contracts.setCommissionVestingCode("N");
	    }	    
	    
	    if(contracts.getServiceFeeVestingCode()== null || contracts.getServiceFeeVestingCode().trim().equalsIgnoreCase("")){
	    	contracts.setServiceFeeVestingCode("N");
	    }
	    
	    if(contracts.getExpAllowanceVestingCode()== null || contracts.getExpAllowanceVestingCode().trim().equalsIgnoreCase("")){
	    	contracts.setExpAllowanceVestingCode("N");
	    }	    
	    
	    if(contracts.getAbcVestingCode()== null || contracts.getAbcVestingCode().trim().equalsIgnoreCase("")){
	    	contracts.setAbcVestingCode("N");
	    }
	    
	    if(contracts.getCommissionVestingCode().equalsIgnoreCase("N")){
	    	contracts.setCommissionVestingDuration(new Long("00"));
	    }else
	    	contracts.setCommissionVestingDuration(Long.valueOf(getCommissionVestingDuration()));

	    if(contracts.getServiceFeeVestingCode().equalsIgnoreCase("N")){
	    	contracts.setServiceFeeVestingDuration(new Long("00"));
	    }else{
	    	contracts.setServiceFeeVestingDuration(Long.valueOf(getServiceFeeVestingDuration()));
	    }

	    if(contracts.getExpAllowanceVestingCode().equalsIgnoreCase("N")){
	    	contracts.setExpAllowanceVestingDuration(new Long("00"));
	    }else
	    	contracts.setExpAllowanceVestingDuration(Long.valueOf(getExpAllowanceVestingDuration()));

	    if(contracts.getAbcVestingCode().equalsIgnoreCase("N")){
	    	contracts.setAbcVestingDuration(new Long("00"));
	    }else
	    	contracts.setAbcVestingDuration(Long.valueOf(getAbcVestingDuration()));
	    
        if (contracts.getTerminationDate() != null
                &&  contracts.getNewTermDate() != null
// SHK
                &&  contracts.getTerminationDate().compareTo(contracts.getNewTermDate()) == 0)
// SHK
        	contracts.setNewTermDate(null);


	    return "success";
	}

	public String processDelete(){
		fetchContract(getContractModelSelectedObject());
		result = delete();
		if(result.equalsIgnoreCase("success"))
			FacesUtils.resetManagedBean("ContractsMaintenanceBackingBean");
		return result;
	}

	/**
	 * Value Change Event for the Row clicked by user.	
	 */
	public void contractModelSelectedRowChanged(ValueChangeEvent event) throws ServiceManagerException, BusinessException
	{
		UIComponent component = event.getComponent();
		if (component instanceof UIInput) {
			UIInput input = (UIInput) component;
			input.updateModel(FacesContext.getCurrentInstance());
		}
		
		if (getContractModelSelectedObject() != null)
		{
			fetchContract(getContractModelSelectedObject());

			// Set display value of contract type to reflect the core
			// value in the newly-selected row.
			setContractTypeDisplayValue("");
			setReplacementContractTypeDisplayValue("");//C55964
			List<SelectItem> allOptions = getAllContractTypeOptions();
			for (SelectItem option : allOptions)
			{
				if (option.getValue().equals(contracts.getContractType()))
				{
					setContractTypeDisplayValue(option.getLabel());
					break;
				}
				//C55964 START
				if (option.getValue().equals(contracts.getReplacementContractType()))
				{
					setReplacementContractTypeDisplayValue(option.getLabel());//CNODSS2PPS-93
					break;
				}
				//C55964 START
			}		
		}
		
		if(event.getNewValue()==""){
			setContractModelSelectedRows(String.valueOf(event.getOldValue()));
		}
		
		setOperation(OPERATION_UPDATE);
		
		FacesContext.getCurrentInstance().getApplication().getNavigationHandler().handleNavigation(FacesContext.getCurrentInstance(),null,"CONTRACTS");

		FacesContext.getCurrentInstance().renderResponse();
	}

	/**
	 * @return A flag indicating whether the <em>Add Contract</em> 
	 *         button should be disabled.
	 */
	public boolean isAddButtonDisabled()
	{
		return (operation != null && operation.equals(OPERATION_ADD));  
	}
	
	public String processAdd() throws BusinessObjectException{
		contracts = (Contracts)getBean("contracts");
		contracts.init(getUserContext());
		setContractTypeDisplayValue("");
		setReplacementContractTypeDisplayValue("");//C55964
		setAbcFactor("");
		setAbcFactor1("");
		setAbcVestingDuration("");
		setCommissionVestingDuration("");
		setExpAllowanceVestingDuration("");
		setTemplateName("");
		setServiceFeeVestingDuration("");
		setContractModelSelectedRows("");
		setOperation(OPERATION_ADD);
		
		if(getContractModelSelectedObject()==null)
		{
			contracts.setAbcQualifier("N");
		}

		return "CONTRACTS";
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
 			
			getContractsMaintenanceService().add(param, contracts);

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
 			
			getContractsMaintenanceService().update(param, contracts);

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
 			
			getContractsMaintenanceService().delete(param, contracts);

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
		FacesUtils.resetManagedBean("ContractsMaintenanceBackingBean");
		return "CONTRACTS";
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
	public List<SelectItem> getContractsContractTypeSuggestions(Object partialInput)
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
	//C55964 START
	@Override
	public List<SelectItem> getContractsReplacementContractTypeSuggestions(Object partialInput)
	{
		replacementContractTypeDisplayValue = null;
		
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
	//C55964 END
	/**
	 * Respond to row selection in the suggestion box associated 
	 * with ContractTypeSuggestions.   
	 * <p>
	 * This method should be overridden in a subclass, in order to provide 
	 * a meaningful response.
	 */
	@Override
	public void setSelectedContractsContractType()
	{
		try
		{
			SelectItem selectedRow = (SelectItem) contractTypeSuggestions.get(selectedContractsContractTypeSuggestionIndex);
			contracts.setContractType((String) selectedRow.getValue());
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
	//C55964 START
	@Override
	public void setSelectedContractsReplacementContractType()
	{
		try
		{
			SelectItem selectedRow = (SelectItem) contractTypeSuggestions.get(selectedContractsReplacementContractTypeSuggestionIndex);
			contracts.setReplacementContractType((String) selectedRow.getValue());
			replacementContractTypeDisplayValue = selectedRow.getLabel().toUpperCase();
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
	//C55964 END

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
// SHK
	public void filterContracts(ValueChangeEvent event) throws BusinessObjectException {
		UIComponent component = event.getComponent();
		if(component instanceof UIInput) {
			UIInput input = (UIInput)component;
			input.updateModel(FacesContext.getCurrentInstance());
		}
		
		contracts = (Contracts)getBean("contracts");
		contracts.init(getUserContext());
		setContractModelSelectedRows("");
		
		FacesContext.getCurrentInstance().getApplication().getNavigationHandler().handleNavigation(FacesContext.getCurrentInstance(), null, "contracts");
		FacesContext.getCurrentInstance().renderResponse();
	}

    /**
	 * Returns the data model for the contractModel table.
	 * @return the data model for the contractModel table.
	 */
	public List<ContractModel> getContractModelTableModel() {	
		List<ContractModel> valuesBO = getContractModel();

		// Build a new list so sorting doesn't affect business object.
		contractModelTableModel = new ArrayList<ContractModel>();
		for (int i = 0; i < valuesBO.size(); i++) {
			ContractModel contractModel = valuesBO.get(i);
			if (contractModel.getTerminationDte() == null) {
				try {
					contractModel.setTerminationDte(DateHelper.parseDate9s("99999999", "yyyyMMdd"));
				} catch (ParseException e1) {
					e1.printStackTrace();
				}
			}
			if (getDisplayContract().equalsIgnoreCase("DAC")) {			// Active
				try {
					if ((contractModel.getTerminationDte() == null) || contractModel.getTerminationDte().equals(DateHelper.parseDate9s("99999999", "yyyyMMdd"))) {
						contractModelTableModel.add(contractModel);
					}
				} catch (ParseException e) {
					e.printStackTrace();
				}
			} else if (getDisplayContract().equalsIgnoreCase("DTC")) {	// Terminated
				try {
					if ((contractModel.getTerminationDte() != null) && (!contractModel.getTerminationDte().equals(DateHelper.parseDate9s("99999999", "yyyyMMdd")))) {
						contractModelTableModel.add(contractModel);
					}
				} catch (ParseException e) {
					e.printStackTrace();
				}
			} else if (getDisplayContract().equalsIgnoreCase("ALL")) {	// All
				contractModelTableModel.add(contractModel);
			}
		}

		// Sort list
		contractModelSorter.sort(contractModelTableModel);

		return contractModelTableModel;
	}
// SHK
}
