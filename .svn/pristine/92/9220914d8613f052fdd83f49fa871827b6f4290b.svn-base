package com.csc.fsg.life.webapp.pplus.producer;

import java.text.ParseException;
import java.util.Date;

import javax.faces.component.UIComponent;
import javax.faces.component.UIInput;
import javax.faces.context.FacesContext;
import javax.faces.event.ValueChangeEvent;

import com.csc.fsg.life.biz.bo.BusinessObjectException;
import com.csc.fsg.life.biz.exception.BusinessException;
import com.csc.fsg.life.biz.exception.BusinessMessage;
import com.csc.fsg.life.biz.service.ServiceManagerException;
import com.csc.fsg.life.biz.service.ServiceParam;
import com.csc.fsg.life.common.util.DateHelper;
import com.csc.fsg.life.dao.dataaccessor.DAOUtils;
import com.csc.fsg.life.pplus.arch.bo.InquiryRequest;
import com.csc.fsg.life.pplus.arch.bo.Payee;
import com.csc.fsg.life.pplus.arch.bo.Producer;
import com.csc.fsg.life.pplus.context.PPlusUserContext;
import com.csc.fsg.life.pplus.producer.bo.PayeeMain;
import com.csc.fsg.life.pplus.producer.bo.PayeeMainPayeeArea;
import com.csc.fsg.life.webapp.util.FacesErrorUtil;
import com.csc.fsg.life.webapp.util.FacesUtils;

public class ProducerAssignmentsCustomBackingBean extends
		ProducerAssignmentsBackingBean {

	// Inquiry 
	InquiryRequest inquiryRequest;
	
	private String cpyCode;
	private String agentId;

	private String result;
	
	private FacesErrorUtil errorUtil = null;
	/**
	 * Default constructor.
	 */
	public ProducerAssignmentsCustomBackingBean()
	{
		errorUtil = new FacesErrorUtil("com.csc.fsg.life.webapp.pplus.producer.ProducerAssignmentsCustom");
	}
	
	public void init()
	throws BusinessException
	{
		// Call framework first.
		super.init();
		PPlusUserContext context = (PPlusUserContext) getUserContext();
		Producer p = context.getCurrentProducer();
		cpyCode = p.getCompanyCode();
		agentId = p.getProducerId();
		if(operation==null)
			setOperation("INQUIRY");
		
		if(getOperation().equalsIgnoreCase("INQUIRY"))
			fetchPayees();
	}
	
	public String fetchPayees() throws BusinessObjectException
	{
		// delegate to business service for fetch processing
		try
		{
			ServiceParam param = buildServiceParam();

			payeeMain = (PayeeMain)getBean("payeeMain"); 
			payeeMain.init(getUserContext());

			inquiryRequest = (InquiryRequest)getBean("inquiryRequest");
			inquiryRequest.init(getUserContext());

			inquiryRequest.setCompanyCode(cpyCode);
			inquiryRequest.setAgentId(DAOUtils.getJustifiedString(agentId, 10));

			payeeMain = (PayeeMain)getProducerAssignmentsService().inquire(param, inquiryRequest);

			for(int i=0;i<payeeMain.getPayeeMainPayeeArea().size();i++){
				if(((PayeeMainPayeeArea)payeeMain.getPayeeMainPayeeArea().get(i)).getPayCode().equalsIgnoreCase("I"))
// SHK
				{
					String name = ((PayeeMainPayeeArea)payeeMain.getPayeeMainPayeeArea().get(i)).getFirstName() + " " + ((PayeeMainPayeeArea)payeeMain.getPayeeMainPayeeArea().get(i)).getLastName();
					if (name.length() > 25) {
						name = name.substring(0, 25);
					}
					((PayeeMainPayeeArea)payeeMain.getPayeeMainPayeeArea().get(i)).setFirstName(name);
				}
// SHK
				else
// SHK
				{
					String name = ((PayeeMainPayeeArea)payeeMain.getPayeeMainPayeeArea().get(i)).getCorpName();
					if (name.length() > 25) {
						name = name.substring(0, 25);
					}
					((PayeeMainPayeeArea)payeeMain.getPayeeMainPayeeArea().get(i)).setFirstName(name);
				}
// SHK
			}
		}
		catch (BusinessException e)
		{
	 		String errorCode = ((BusinessMessage)(e.getMessages().get(0))).getCode();
	 		
			if(!errorCode.equalsIgnoreCase("C230"))
				FacesUtils.addErrorMessages(e);
			return "failure";
		}
		catch (Exception e)
		{
//			e.printStackTrace();

			String message = "Error ocurred while processing: " + e.getMessage();
			FacesUtils.addErrorMessage(message);
			return "failure";
		}finally{
			if(payeeMain==null){
				payeeMain = (PayeeMain)getBean("payeeMain");
				payeeMain.init(getUserContext());
			}
			if(payee==null){
				payee = (Payee)getBean("payee");
				payee.init(getUserContext());
			}
		}

		return "success";
	}
	
	public String fetchPayee(PayeeMainPayeeArea payeeMainPayeeArea) throws BusinessObjectException
	{
		// delegate to business service for fetch processing
		try
		{
			ServiceParam param = buildServiceParam();

			inquiryRequest = (InquiryRequest)getBean("inquiryRequest");
			inquiryRequest.init(getUserContext());
			
			inquiryRequest.setCompanyCode(cpyCode);
			inquiryRequest.setAgentId(DAOUtils.getJustifiedString(agentId, 10));
			inquiryRequest.setPayeeSufix(null);
			inquiryRequest.setPayeeTaxId(payeeMainPayeeArea.getTaxNumber());
			
			payee = (Payee)getProducerAssignmentsService().inquire(param, inquiryRequest);
			
			if(payee.getSsnVerifyInd().equalsIgnoreCase("Y")){
				setSsnVerifyInd(true);	
			}else{
				setSsnVerifyInd(false);
			}
			if(payee.getTaxableInd().equalsIgnoreCase("Y")){
				setTaxableInd(true);
			}else{
				setTaxableInd(false);
			}
			if(payee.getAssgHoldIndicator().equalsIgnoreCase("Y")){
				setAssgHoldIndicator(true);
			}else{
				setAssgHoldIndicator(false);
			}
// SHK 01/17/2012 126671
			setAccountType(payee.getAccountType());
// SHK 01/17/2012 126671
			setOperation("UPDATE");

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
		}

		return "success";
	}

	/**
	 * Value Change Event for the Row clicked by user.
	 */
	public void payeeMainPayeeAreaSelectedRowChanged(
			ValueChangeEvent event) throws ServiceManagerException,
			BusinessException {
		UIComponent component = event.getComponent();
		if (component instanceof UIInput) {
			UIInput input = (UIInput) component;
			input.updateModel(FacesContext.getCurrentInstance());
		}

		if (getPayeeMainPayeeAreaSelectedObject() != null)
			fetchPayee(getPayeeMainPayeeAreaSelectedObject());

//		if (event.getNewValue() == "") {
//			setPayeeMainPayeeAreaSelectedRows(String.valueOf(event
//					.getOldValue()));
//		}
		else
		{
			setOperation("INQUIRY");
			// Clear the details field
		    payee = (Payee)getBean("payee");
		    
		    payee.init(getUserContext());
// SHK 01/17/2012 126671
		    setAccountType(payee.getAccountType());
// SHK 01/17/2012 126671
		    setPayeeMainPayeeAreaSelectedRows("");
		}   
			
		FacesContext.getCurrentInstance().getApplication()
				.getNavigationHandler().handleNavigation(
						FacesContext.getCurrentInstance(), null,
						"ASSIGNMENTS");

		FacesContext.getCurrentInstance().renderResponse();
	}

	public String processSubmit() throws BusinessObjectException{
// SHK
		payee.setAccountType(getAccountType());
// SHK
		result = validate();
		if(result.equalsIgnoreCase("failure"))
			return "failure";

		payee.setLastChangeDate(new Date(System.currentTimeMillis()));
		payee.setLastChangeOperator(getUserContext().getUserId());

		try{
		if(payee.getPayeeStatus().trim().equalsIgnoreCase("I")||payee.getPayeeStatus().trim().equalsIgnoreCase("T"))
				payee.setAssgNextPaymentDate(DateHelper.parseDate9s("99999999", "yyyyMMdd"));
	}
	catch(ParseException e) {
 		FacesUtils.addErrorMessages(new BusinessObjectException(e.getMessage()));
        saveMessages();
 		return "failure";
	}
		
		if(getSsnVerifyInd()){
			payee.setSsnVerifyInd("Y");	
		}else{
			payee.setSsnVerifyInd("N");
		}
		if(getTaxableInd()){
			payee.setTaxableInd("Y");
		}else{
			payee.setTaxableInd("N");
		}
		if(getAssgHoldIndicator()){
			payee.setAssgHoldIndicator("Y");
		}else{
			payee.setAssgHoldIndicator("N");
		}
		
		if(getPayeeMainPayeeAreaSelectedRows().equalsIgnoreCase("")){
			payee.setAgentId(agentId);
			payee.setCompanyCode(cpyCode);
			result = add();
		}
		else
			result = update();
		
		if(result.equalsIgnoreCase("success"))
			FacesUtils.resetManagedBean("ProducerAssignmentsBackingBean");
		return result;
	}

	private String validate() {
		
        if(payee.getAssgPriorityNumber().compareTo(Long.valueOf("0"))==0)
        	FacesUtils.addErrorMessage("payeeAssgPriorityNumber",errorUtil.getMessage("no_priority"));
        else if ((Double.valueOf(String.valueOf(payee.getAssgPriorityNumber()))).isNaN())
        	FacesUtils.addErrorMessage("payeeAssgPriorityNumber",errorUtil.getMessage("invalid_priority_num"));
        
        //assignee payment frequency validation - the first entry 
		if(payee.getAssgPaymentFrequency().trim().equalsIgnoreCase(""))
        	FacesUtils.addErrorMessage("payeeAssgPaymentFrequency",errorUtil.getMessage("no_freq_cde"));
		
		// Validation for Agent Profile field
		if(payee.getPayeeStatus().trim().equalsIgnoreCase(""))
        	FacesUtils.addErrorMessage("payeePayeeStatus",errorUtil.getMessage("no_status"));

        	//assigneeNextPaymentDate validation - Next Payment Date
		else if(payee.getPayeeStatus().trim().equalsIgnoreCase("A")){
			if(payee.getAssgNextPaymentDate()==null)
	        	FacesUtils.addErrorMessage("payeeAssgNextPaymentDate",errorUtil.getMessage("invalid_nxt_pay_dte"));
    	}
		
		if(payee.getPayCode().trim().equalsIgnoreCase(""))
        	FacesUtils.addErrorMessage("payeePayCode",errorUtil.getMessage("no_code"));			
			
			//assigneeMinimumPaymentAmount - Minimum Payment Amount validation
    	if (payee.getAssgMinAmountOverride().compareTo(Double.valueOf("0"))<0 || payee.getAssgMinAmountOverride().isNaN())
        	FacesUtils.addErrorMessage("payeeAssgMinAmountOverride",errorUtil.getMessage("invalid_min_pay_amt"));
    	 	
		//validation for the Individual assignee
	    if ( payee.getPayCode().equalsIgnoreCase("I")){
	    	if(payee.getFirstName().trim().equalsIgnoreCase("")){
	    		FacesUtils.addErrorMessage("payeeFirstName",errorUtil.getMessage("no_first_name"));
	    	}
	    	
	    	if(payee.getLastName().trim().equalsIgnoreCase("")){
	    		FacesUtils.addErrorMessage("payeeLastName",errorUtil.getMessage("no_last_name"));
	    	}
	    	
	    	if(payee.getCorpName().trim().length() > 0){
	    		FacesUtils.addErrorMessage("payeeCorpName",errorUtil.getMessage("corp_name_err"));
	    	}
	    	
	    }else if ( payee.getPayCode().equalsIgnoreCase("C") || payee.getPayCode().equalsIgnoreCase("N") ){	//validation for the Corporate assignee
	    	if(payee.getCorpName().trim().equalsIgnoreCase(""))
	    		FacesUtils.addErrorMessage("payeeCorpName",errorUtil.getMessage("no_corp_name"));
	    	
	    	if(payee.getFirstName().trim().length() > 0){
	    		FacesUtils.addErrorMessage("payeeFirstName",errorUtil.getMessage("first_name_err"));
	    	}
	    	
	    	if(payee.getLastName().trim().length() > 0){
	    		FacesUtils.addErrorMessage("payeeLastName",errorUtil.getMessage("last_name_err"));
	    	}
	    	
	    }

	    // Validation for SSN
	    if ( payee.getTaxNumber().length() != 9 )
	    	FacesUtils.addErrorMessage("payeeTaxNumber",errorUtil.getMessage("invalid_ssn"));
	    else if ( !payee.getTaxNumber().matches("[0-9]+") )
	    	FacesUtils.addErrorMessage("payeeTaxNumber",errorUtil.getMessage("non_numeric_ssn"));
	
	  	//Validation for Effective Date
	    if(payee.getEffectiveDate()==null || payee.getEffectiveDate().toString().trim().equalsIgnoreCase(""))
	    	FacesUtils.addErrorMessage("payeeEffectiveDate",errorUtil.getMessage("invalid_eff_dte"));

	  	if(FacesUtils.hasErrorMessages())
	    	return "failure";
	
	    // Validation for Address
	    if ( payee.getAddressLine1()==null || payee.getAddressLine1().trim().equalsIgnoreCase("no_add_line1") )
	    	FacesUtils.addErrorMessage("payeeAddressLine1",errorUtil.getMessage(""));
	
	    //validation for the city field
	    if ( payee.getCityCode()==null || payee.getCityCode().trim().equalsIgnoreCase("") )
	    	FacesUtils.addErrorMessage("payeeCityCode",errorUtil.getMessage("no_city"));
	
	    //validation for the State field
	    if ( payee.getStateCode()==null || payee.getStateCode().trim().equalsIgnoreCase("") )
	    	FacesUtils.addErrorMessage("payeeStateCode",errorUtil.getMessage("no_state"));
	
	    //validation for the Zip field
	    if ( payee.getZipPrefix()==null || payee.getZipPrefix().length()< 5 || !payee.getZipPrefix().matches("[0-9]+") )
	    	FacesUtils.addErrorMessage("payeeZipPrefix",errorUtil.getMessage("invalid_zip_cde"));
		
		//Validation for assignment Amount/Percent Radio Buttons
	    if(payee.getPayeeDefinitionCode()==null || payee.getPayeeDefinitionCode().trim().equalsIgnoreCase("") )
	    	FacesUtils.addErrorMessage("payeePayeeDefinitionCode",errorUtil.getMessage("amt_per_unselected"));
	    else {
	    	if (payee.getPayeeDefinitionCode().trim().equalsIgnoreCase("A")){
	    		if(payee.getPayeeAmount()==null || payee.getPayeeAmount().compareTo(Double.valueOf("0"))==0)
	    			FacesUtils.addErrorMessage("payeePayeeAmount",errorUtil.getMessage("no_amt"));
	    	}else if (payee.getPayeeDefinitionCode().trim().equalsIgnoreCase("P")){
	    		if(payee.getPayeePercent()==null || payee.getPayeePercent().compareTo(Double.valueOf("0"))==0)
	    			FacesUtils.addErrorMessage("payeePayeePercent",errorUtil.getMessage("no_percent"));
	    	}
	    }
	    	
		if( (payee.getFirstYrRenewCode().trim().equalsIgnoreCase("")))
			FacesUtils.addErrorMessage("payeeFirstYrRenewCode",errorUtil.getMessage("earns_type_unselected"));
	
	    if(payee.getPayeePaymentMethod().trim().equalsIgnoreCase(""))
	    	FacesUtils.addErrorMessage("payeePayeePaymentMethod",errorUtil.getMessage("no_pay_meth"));
		else if(payee.getPayeePaymentMethod().trim().equalsIgnoreCase("E"))
	    {
	    	//validation for the account no. field
	        if ( payee.getPayeeAccountNumber().trim().equalsIgnoreCase("") )
	        	FacesUtils.addErrorMessage("payeePayeeAccountNumber",errorUtil.getMessage("no_pol_num"));
	
	        //validation for the routing no field
// SHK
	        if ( payee.getPayeeTransitRouting().trim().length() == 0)
// SHK
	        	FacesUtils.addErrorMessage("payeePayeeTransitRouting",errorUtil.getMessage("no_routing_num"));
	        else if ( Double.valueOf(String.valueOf(payee.getPayeeTransitRouting())).isNaN())
	        	FacesUtils.addErrorMessage("payeePayeeTransitRouting",errorUtil.getMessage("invalid_routing_num"));
	    }

	  	if(FacesUtils.hasErrorMessages())
	    	return "failure";

	  	return "success";
	}

	public String processDelete() throws BusinessObjectException{
		fetchPayee(getPayeeMainPayeeAreaSelectedObject());
		result = delete();
		if (result.equalsIgnoreCase("success"))
			FacesUtils.resetManagedBean("ProducerAssignmentsBackingBean");
		return result;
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
 			
			getProducerAssignmentsService().add(param, payee);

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
 			
			getProducerAssignmentsService().update(param, payee);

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
 			
			getProducerAssignmentsService().delete(param, payee);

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
	
	public String processAdd() throws BusinessObjectException {
		payee = (Payee)getBean("payee");
		payee.init(getUserContext());
		setOperation("ADD");
		setPayeeMainPayeeAreaSelectedRows("");
		return "ASSIGNMENTS";
	}

	/**
	 * Reset the page to its initial state
	 */
	public String processCancel(){
		FacesUtils.resetManagedBean("ProducerAssignmentsBackingBean");
		return "ASSIGNMENTS";
	}
}
