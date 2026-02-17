/**
 * 
 */
package com.csc.fsg.life.webapp.pplus.producer;

import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.List;

import javax.faces.component.UIComponent;
import javax.faces.context.FacesContext;
import javax.faces.model.SelectItem;

import com.csc.fsg.life.biz.bo.BusinessObjectException;
import com.csc.fsg.life.biz.copyobject.CopyObjectException;
import com.csc.fsg.life.biz.exception.BusinessException;
import com.csc.fsg.life.biz.service.BusinessServiceException;
import com.csc.fsg.life.biz.service.ServiceManagerException;
import com.csc.fsg.life.biz.service.ServiceParam;
import com.csc.fsg.life.dao.dataaccessor.DAOUtils;
import com.csc.fsg.life.pplus.arch.bo.AprModel;
import com.csc.fsg.life.pplus.arch.bo.IdChange;
import com.csc.fsg.life.pplus.arch.bo.InquiryRequest;
import com.csc.fsg.life.pplus.arch.bo.Producer;
import com.csc.fsg.life.pplus.arch.service.AgreementInquiryMaintenanceService;
import com.csc.fsg.life.pplus.arch.service.IdChangeService;
import com.csc.fsg.life.pplus.arch.service.ProducerTemplateAddInitService;
import com.csc.fsg.life.pplus.context.PPlusUserContext;
import com.csc.fsg.life.pplus.producer.bo.AgentPersonal;
import com.csc.fsg.life.pplus.producer.bo.AgentPersonalAgentPlan;
import com.csc.fsg.life.pplus.producer.bo.AgentPersonalPayInformation;
import com.csc.fsg.life.webapp.util.FacesErrorUtil;
import com.csc.fsg.life.webapp.util.FacesUtils;

public class ProducerInqChgDelCustomBackingBean extends ProducerInqChgDelBackingBean {


	private FacesErrorUtil errorUtil = null;
	String companyCode;
	String agentId;

	
	/**
	 * Constructor
	 */
	public ProducerInqChgDelCustomBackingBean() {
		errorUtil = new FacesErrorUtil("com.csc.fsg.life.webapp.pplus.producer.ProducerInqChgDelCustom");
	}

	/**
	 * Overridden method
	 * @throws BusinessException 
	 * 
	 */
	public void init() throws BusinessException
	{
		// Call framework first.
		if(isInitialized())
			return;
		
		super.init();

		if((operation == null || operation.trim().equals("") || operation.equalsIgnoreCase("Inquiry"))
				&& (getCommOptionsDisplayMode() == null))
		{
			PPlusUserContext context = (PPlusUserContext)getUserContext();
			companyCode = context.getCompanyCode();
			Producer producer = context.getCurrentProducer();
			agentId = producer.getProducerId();
			inquireProducer(companyCode,agentId);
			setIdChangeDisplay(false);
			setChangeType("Producer Change");
		}

	}

	/**
	 * Method to inquire the producer data
	 * @param companyCode
	 * @param agentId
	 * @return
	 */	
	private String inquireProducer(String companyCode, String agentId) {

		ServiceParam param = buildServiceParam();

		try {
			InquiryRequest inquiryRequest = (InquiryRequest)getBean("inquiryRequest");
			inquiryRequest.init(getUserContext());
			inquiryRequest.setCompanyCode(companyCode);
			inquiryRequest.setAgentId(DAOUtils.getJustifiedString(agentId.trim(),10));
			agentPersonal = (AgentPersonal)((ProducerTemplateAddInitService)getService("producerTemplateAddInitService")).inquireAgent(param, inquiryRequest);

			if (agentPersonal != null) {
				if(agentPersonal.getSsnVerifyInd().equalsIgnoreCase("Y")){
					setSsnVerifyInd(true);
				}
				else {
					setSsnVerifyInd(false);
				}
				if(agentPersonal.getNetCommissionInd().equalsIgnoreCase("Y")){
					setNetCommissionInd(true);
				}
				else {
					setNetCommissionInd(false);
				}
				if(agentPersonal.getEmployeeInd().equalsIgnoreCase("Y")){
					setEmployeeInd(true);
				}
				else {
					setEmployeeInd(false);
				}
				if(agentPersonal.getPayeeInd().equalsIgnoreCase("Y")){
					setPayeeInd("Y");
				}				
				else {
					setPayeeInd("N");
				}
				setPaymentMethod(agentPersonal.getAgentPersonalPayInformation().get(0).getPaymentMethod());
				setFrequencyCode(agentPersonal.getAgentPersonalPayInformation().get(0).getFrequencyCode());
				setStatementMethod(agentPersonal.getAgentPersonalPayInformation().get(0).getStatementMethod());

				List<SelectItem> sexCodes = getSexCodeOptions();
				for(int i=0;i<sexCodes.size();i++){
					SelectItem selectedEvent = sexCodes.get(i);
					if(selectedEvent.getValue().equals(agentPersonal.getSexCode())){
						setSexCode(selectedEvent.getLabel());
						break;
					}
				}
// SHK
				if(agentPersonal.getNationalProducerNumber()==null || agentPersonal.getNationalProducerNumber().equalsIgnoreCase("0") || agentPersonal.getNationalProducerNumber().trim().equalsIgnoreCase(""))
					setNationalProducerNumber("");
				else
					setNationalProducerNumber(agentPersonal.getNationalProducerNumber());
				setPayAddressCode(agentPersonal.getPayAddrCode());
				setEntityId(agentPersonal.getEntityId());
				setAccountType(agentPersonal.getAccountType());
				setStatementIndicator(agentPersonal.getStatementInd());
				setOriginalCompany(agentPersonal.getOriginalCompCode());
				setHoldEffectiveDate(agentPersonal.getHoldEffectiveDate());
				setRevertBalanceTo(agentPersonal.getRevertBalanceTo());
				if (agentPersonal.getTransitRoutingNumber().equals("000000000")) {
					agentPersonal.setTransitRoutingNumber("");
				}
				setSalesForceId(agentPersonal.getSalesForceId());
// SHK
				nextPayDate = agentPersonal.getAgentPersonalPayInformation().get(0).getNextPayDate();
				lastPaymentDate = agentPersonal.getAgentPersonalPayInformation().get(0).getLastPaymentDate();
				if(agentPersonal.getTemplateId()!=null && !agentPersonal.getTemplateId().trim().equalsIgnoreCase("")){
					AprModel request = (AprModel) getBean("aprModel");
					request.setCompanyCode(getUserContext().getCompanyCode());
					request.setAgentId(agentPersonal.getTemplateId());
					AprModel apr = ((AgreementInquiryMaintenanceService)getService("agreementInquiryMaintenanceService")).inquireTemplateNameFromAPR(request, getUserContext());
					if(apr!=null)
						setTemplateName(apr.getCorporateName());
				}
			}
		} catch (CopyObjectException e) {
			FacesUtils.addErrorMessages(e);
			return "failure";
			//e.printStackTrace();
		} catch (BusinessObjectException e) {
			FacesUtils.addErrorMessages(e);
			return "failure";
			//e.printStackTrace();
		} catch (ServiceManagerException e) {
			FacesUtils.addErrorMessages(e);
			return "failure";
			//e.printStackTrace();
		} catch (BusinessException e) {
			FacesUtils.addErrorMessages(e);
			return "failure";
		}finally{
			if (agentPersonal == null) {				
				agentPersonal = (AgentPersonal)getBean("agentPersonal");				
			}
		}
		return "success";
	}

	/**
	 * Method called to process the Submit button click event
	 * @return
	 * @throws BusinessException 
	 * @throws BusinessException
	 */
	public String processSubmit() throws BusinessException {
		setOperation("Update");
		if(validate()){
			if(update().equalsIgnoreCase("success")){
				FacesUtils.resetManagedBean("ProducerInqChgDelBackingBean");
				return "success";
			}
		}
		return "failure";
	}


	/* Method called to process the Delete button click event
	 * @return
	 * @throws BusinessException 
	 * @throws BusinessException
	 */
	public String processDelete() throws BusinessException {
		ServiceParam param;
		
		param = buildServiceParam();
		try {
			inquireProducer(companyCode, agentId);
			getProducerInqChgDelService().delete(param, agentPersonal);
			FacesUtils.addInfoMessage(agentPersonal.getAgentId() + baseErrorUtil.getMessage("producer_delete_successful"));
		} catch (ServiceManagerException e) {
			setSuccessful(false);
			FacesUtils.addErrorMessage(baseErrorUtil.getMessage("transaction_error", e.getMessage()));
			saveMessages();
			return "failure";
			//e.printStackTrace();
		}catch (BusinessServiceException bse) {
			setSuccessful(false);
			FacesUtils.addErrorMessages( bse);
			saveMessages();
			return "failure";
		}catch (Exception e) {
			setSuccessful(false);
			FacesUtils.addErrorMessage(baseErrorUtil.getMessage("transaction_error", e.getMessage()));
			saveMessages();
			return "failure";
		}
		return "NAME_SEARCH";
	}

	/**
	 * Method to validate the data fields before final update
	 * @return
	 * @throws BusinessObjectException
	 */
	private boolean validate() throws BusinessObjectException {
		boolean flag = true;

		// Indicators/Check box Conversions
		if(getSsnVerifyInd() == true){
			agentPersonal.setSsnVerifyInd("Y");
		}else{
			agentPersonal.setSsnVerifyInd("N");
		}

		if(getNetCommissionInd() == true){
			agentPersonal.setNetCommissionInd("Y");
		}else{
			agentPersonal.setNetCommissionInd("N");
		}

		if(getEmployeeInd() == true){
			agentPersonal.setEmployeeInd("Y");
		}else{
			agentPersonal.setEmployeeInd("N");
		}
		
		//Begin ** VA ** SPR 149 ** Rel 8.02 ** 8/1/08
		if(agentPersonal.getAgentType().trim().length() == 0)
		{
			flag = false;
			FacesUtils.addErrorMessage("agentPersonalAgentType", errorUtil.getMessage("no_product_type"));
		}
		
		if(agentPersonal.getAgentStatus().trim().length() == 0)
		{
			flag = false;
			FacesUtils.addErrorMessage("agentPersonalAgentStatus", errorUtil.getMessage("no_status"));
		}
		//End ** VA ** SPR 149 ** Rel 8.02 ** 8/1/08
		
		/*Pay Information data*/
		AgentPersonalPayInformation payInformation = (AgentPersonalPayInformation)getBean("agentPersonalPayInformation");
		payInformation.init(getUserContext());
		payInformation.setProductType("");
		payInformation.setPaymentMethod(getPaymentMethod());
		payInformation.setStatementMethod(getStatementMethod());
		payInformation.setFrequencyCode(getFrequencyCode());
// SHK
		AgentPersonalPayInformation oldPayInformation = agentPersonal.getAgentPersonalPayInformation().get(0);
		payInformation.setLastPaymentDate(oldPayInformation.getLastPaymentDate());
		payInformation.setNextPayDate(oldPayInformation.getNextPayDate());
		payInformation.setPrimaryAccountBalance(oldPayInformation.getPrimaryAccountBalance());
// SHK
		agentPersonal.getAgentPersonalPayInformation().clear();
		agentPersonal.getAgentPersonalPayInformation().add(payInformation);
		// Start Added for Comm Options
		long counter = 0;
		for (Iterator<AgentPersonalAgentPlan> iterator = agentPersonal.getAgentPersonalAgentPlan().iterator(); iterator.hasNext();) {
			iterator.next();
			counter++;
		}
		if(counter == 0){
			counter = 99;
		}
		agentPersonal.setAgentPlanRecCtr(counter);
		//End Added for Comm Options

		if(agentPersonal.getAgencyNumber()!=null)
			agentPersonal.setAgencyNumber(DAOUtils.getJustifiedString(agentPersonal.getAgencyNumber().trim(), 6));


		// Stub added for Pending status condition override
		if(agentPersonal.getAgentStatus().equalsIgnoreCase("P")){
			return true;
		}

		if(agentPersonal.getAgentPersonalPayInformation().get(0).getPaymentMethod().trim().length() == 0)
		{
			FacesUtils.addErrorMessage("paymentMethod", errorUtil.getMessage("invalid_pay_meth"));
			flag = false ;
		}
		if(agentPersonal.getAgentPersonalPayInformation().get(0).getFrequencyCode().trim().length() == 0)
		{
			FacesUtils.addErrorMessage("frequencyCode", errorUtil.getMessage("invalid_freq_cde"));
			flag = false ;
		}
		if(agentPersonal.getAgentPersonalPayInformation().get(0).getStatementMethod().trim().length() == 0)
		{
			FacesUtils.addErrorMessage("statementMethod", errorUtil.getMessage("invalid_statment_meth"));
			flag = false ;
		}

		if(agentPersonal.getAgentStatus().equalsIgnoreCase("I")){
			if(agentPersonal.getInactiveBeginDate()== null ||agentPersonal.getInactiveBeginDate().toString().trim().equals("")){
				flag = false;
				FacesUtils.addErrorMessage("mainform:agentPersonalInactiveBeginDate",errorUtil.getMessage("no_inactive_beg_date"));
			}

			if(agentPersonal.getInactiveReasonCode().equals("")){
				flag = false;
				FacesUtils.addErrorMessage("agentPersonalInactiveReasonCode",errorUtil.getMessage("no_reason_cde"));
			}
			if(agentPersonal.getInactiveBeginDate()!=null && !agentPersonal.getInactiveBeginDate().after(agentPersonal.getEffectiveDate())){
				flag = false;
				FacesUtils.addErrorMessage("mainform:agentPersonalInactiveBeginDate",errorUtil.getMessage("beg_dte_gt_end_dte"));
			}
// SHK
		} else if (agentPersonal.getAgentStatus().equalsIgnoreCase("T") || agentPersonal.getAgentStatus().equalsIgnoreCase("V")) {
// SHK
			if(agentPersonal.getTerminationDate()== null ||agentPersonal.getTerminationDate().toString().trim().equals("") ){
				flag = false;
				FacesUtils.addErrorMessage("mainform:agentPersonalTerminationDate",errorUtil.getMessage("no_term_dte"));
			}

			if( agentPersonal.getTerminationReasonCode().equals("")){

				flag = false;
				FacesUtils.addErrorMessage("agentPersonalTerminationReasonCode",errorUtil.getMessage("no_reason"));
			}

			if(agentPersonal.getTerminationDate()!=null && agentPersonal.getEffectiveDate().after(agentPersonal.getTerminationDate())){
				flag = false;
				FacesUtils.addErrorMessage("mainform:agentPersonalTerminationDate",errorUtil.getMessage("term_dte_lt_eff_dte"));
			}
		}
		if(getNetCommissionInd()==true){

			if(agentPersonal.getNetCommEligibilityDate() == null || agentPersonal.getNetCommEligibilityDate().toString().trim().equals("")){
				flag = false;
				FacesUtils.addErrorMessage("mainform:agentPersonalNetCommEligibilityDate",errorUtil.getMessage("no_net_comm_dte"));
			}else if(agentPersonal.getNetCommEligibilityDate().before(agentPersonal.getEffectiveDate())){
				flag = false;
				FacesUtils.addErrorMessage("mainform:agentPersonalNetCommEligibilityDate",errorUtil.getMessage("net_comm_dte_lt_eff_dte"));

			}
		}

		if(agentPersonal.getEoPolicyNumber()!= null && !agentPersonal.getEoPolicyNumber().trim().equalsIgnoreCase("") )
		{
			if( agentPersonal.getEoEffectiveDate() == null )
			{
				FacesUtils.addErrorMessage("mainform:agentPersonalEoEffectiveDate", errorUtil.getMessage("no_eo_eff_dte"));
				flag = false ;
			}
		
			if(agentPersonal.getEoEndDate() == null )
			{
				FacesUtils.addErrorMessage("mainform:agentPersonalEoEndDate", errorUtil.getMessage("no_eo_end_dte"));
				flag = false ;
			}
			if(agentPersonal.getEoEndDate()!=null && agentPersonal.getEoEffectiveDate()!= null){
				if (! agentPersonal.getEoEffectiveDate().before(agentPersonal.getEoEndDate()))
				{
					FacesUtils.addErrorMessage("mainform:agentPersonalEoEndDate", errorUtil.getMessage("eo_end_de_lt_eo_eff_dte"));
					flag = false ;
				}
			}
		}
		
		//Begin ** Rel 8.02 ** SPR 66 ** 7/21/08 ** vagarwal7
		boolean isAccountEntered = false;	
		if (agentPersonal.getAccountNumber() != null && agentPersonal.getAccountNumber().trim().length() > 0)
			isAccountEntered = true;

		boolean isRoutingEntered = false;
// SHK
		if (agentPersonal.getTransitRoutingNumber() != null && agentPersonal.getTransitRoutingNumber().trim().length() > 0)
// SHK
			isRoutingEntered = true;

		boolean isEftPayment = false;
		AgentPersonalPayInformation info;

		Iterator<AgentPersonalPayInformation> i = agentPersonal.getAgentPersonalPayInformation().iterator();
		while (i.hasNext()) {
			info = i.next();
			if (info.getPaymentMethod() != null) 
				if (info.getPaymentMethod().equalsIgnoreCase("E")) {
					isEftPayment = true;
					break;
				}
		}

		if (isEftPayment) {
			if(!(isAccountEntered && isRoutingEntered )){
				FacesUtils.addErrorMessage("agentPersonalTransitRoutingNumber", "C112 PLEASE ENSURE THAT ROUTING NUMBER, ACCOUNT TYPE AND ACCOUNT NUMBER ARE ENTERED, AND ROUTING NUMBER IS NUMERIC");
				flag = false ;			
			}
		}
		//Start ** Rel 8.02 ** SPR 148 ** 8/01/08 ** vagarwal7
		if (isAccountEntered || isRoutingEntered ){
			if(!(isEftPayment)){
				FacesUtils.addErrorMessage("paymentMethod", "C016 PAYMENT METHOD MUST BE ELECTRONIC FUND IF ACCOUNT, ACCOUNT TYPE AND/OR ROUTING NUMBER IS ENTERED");
				flag = false ;	
			}
		}
		//End ** Rel 8.02 ** SPR 148 ** 8/01/08 ** vagarwal7
		//End ** Rel 8.02 ** SPR 66 ** 7/21/08 ** vagarwal7
		if(agentPersonal.getMinCheckOverride() == 0.0)
		{
			agentPersonal.setMinCheckOverrideInd("N");
		}
		else
		{
			agentPersonal.setMinCheckOverrideInd("Y");
		}
			
		return flag;
	}

	@Override
	public boolean isSubmitRendered() {
		return true;
	}

	public String processCancel() {
		FacesUtils.resetManagedBean("ProducerInqChgDelBackingBean");
		return "PRODUCER";
	}


	public String addCommOptions()throws BusinessObjectException
	{
		setDefaultCommValues();
		setCommOptionsDisplayMode("A");
		if(agentPersonal.getAgentPersonalAgentPlan().size() == 0)
			getAgentPersonal().createAgentPersonalAgentPlan();
		return "success";
	}



	/**
	 * Create a new instance of copy object used to encapsulate Comm.Options Detail information.
	 * 
	 * @return String
	 * 			String constant used for JSF navigation.
	 */
	public String updateCommOptions()throws BusinessObjectException
	{
		setCommOptionsDisplayMode("U");
		mapCommOptionsFieldsWithSelectedIndexRow();

		return "success";
	}



	public String deleteCommOptions()throws BusinessObjectException
	{
		getAgentPersonal().removeAgentPersonalAgentPlan(getAgentPersonalAgentPlanSelectedObject());
		setAgentPersonalAgentPlanSelectedRows("");
		setFieldChangeInd(true);
		return FacesUtils.getCurrentViewId();
	} 

	private void setDefaultCommValues() throws BusinessObjectException {

		// Making Sure that no row is selected
		setAgentPersonalAgentPlanSelectedRows("");
		clearCommOptionDetailFields();
	}

	private String validateCommInfo()
	{ 
		String result = "pass" ;
		if(getPlanCode().trim().length() == 0)
		{
			FacesUtils.addErrorMessage("planCode", "Please Enter a Valid Product Name");
			result = "fail" ;
		}
		return result ;	
	} 



	void clearCommOptionDetailFields()throws BusinessObjectException
	{
		setPlanCode("");
		setCommissionOptInd1(false);
		setCommissionOptInd2(false);
		setCommissionOptInd3(false);
		setCommissionOptInd4(false);
		setCommissionOptInd5(false);
		setCommissionOptInd6(false);
	}

	private void mapCommOptDetailFields(AgentPersonalAgentPlan agentPersonalAgentPlan) throws BusinessObjectException {

		if(getCommissionOptInd1())
			agentPersonalAgentPlan.setCommissionOptInd1("Y");
		else{
			agentPersonalAgentPlan.setCommissionOptInd1("N");
		}

		if(getCommissionOptInd2())
			agentPersonalAgentPlan.setCommissionOptInd2("Y");
		else{
			agentPersonalAgentPlan.setCommissionOptInd2("N");
		}

		if(getCommissionOptInd3())
			agentPersonalAgentPlan.setCommissionOptInd3("Y");
		else{
			agentPersonalAgentPlan.setCommissionOptInd3("N");
		}

		if(getCommissionOptInd4())
			agentPersonalAgentPlan.setCommissionOptInd4("Y");
		else{
			agentPersonalAgentPlan.setCommissionOptInd4("N");
		}

		if(getCommissionOptInd5())
			agentPersonalAgentPlan.setCommissionOptInd5("Y");
		else{
			agentPersonalAgentPlan.setCommissionOptInd5("N");
		}

		if(getCommissionOptInd6())
			agentPersonalAgentPlan.setCommissionOptInd6("Y");
		else{
			agentPersonalAgentPlan.setCommissionOptInd6("N");
		}
		agentPersonalAgentPlan.setPlanCode(getPlanCode());

	}

	private AgentPersonalAgentPlan mapCommOptionsFieldsWithSelectedIndexRow()throws BusinessObjectException
	{
		AgentPersonalAgentPlan selObject = getAgentPersonalAgentPlanSelectedObject();

		setPlanCode(selObject.getPlanCode());

		if(selObject.getCommissionOptInd1().equalsIgnoreCase("Y"))
			setCommissionOptInd1(true);
		else
			setCommissionOptInd1(false);

		if(selObject.getCommissionOptInd2().equalsIgnoreCase("Y"))
			setCommissionOptInd2(true);
		else
			setCommissionOptInd2(false);

		if(selObject.getCommissionOptInd3().equalsIgnoreCase("Y"))
			setCommissionOptInd3(true);
		else
			setCommissionOptInd3(false);

		if(selObject.getCommissionOptInd4().equalsIgnoreCase("Y"))
			setCommissionOptInd4(true);
		else
			setCommissionOptInd4(false);

		if(selObject.getCommissionOptInd5().equalsIgnoreCase("Y"))
			setCommissionOptInd5(true);
		else
			setCommissionOptInd5(false);

		if(selObject.getCommissionOptInd6().equalsIgnoreCase("Y"))
			setCommissionOptInd6(true);
		else
			setCommissionOptInd6(false);

		return selObject;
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
		String result = "pass" ; 

		/**Submit COMMISSION OPTIONS MODAL DIALOG*/
		if(getCommOptionsDisplayMode().trim().length() != 0)
		{
			result = validateCommInfo();
			if(result.equalsIgnoreCase("fail"))
				return FacesUtils.getCurrentViewId();
			AgentPersonalAgentPlan agentPersonalAgentPlan = (AgentPersonalAgentPlan)getBean("agentPersonalAgentPlan");
			agentPersonalAgentPlan.init(getUserContext());
			mapCommOptDetailFields(agentPersonalAgentPlan);

			if (getCommOptionsDisplayMode().equals("A"))
			{
				try
				{
					agentPersonal.getAgentPersonalAgentPlan().add(agentPersonalAgentPlan);
				}
				catch (ArrayIndexOutOfBoundsException e)
				{
					setCommOptionsDisplayMode("");
					baseErrorUtil.addBundleMessage("table_overflow");
					return "failure";
				}
				catch (Exception e)
				{
					setCommOptionsDisplayMode("");
					baseErrorUtil.addBundleMessage("table_overflow");
					return "failure";
				}
				setAgentPersonalAgentPlanSelectedRows("");
			}

			if (getCommOptionsDisplayMode().equals("U"))
			{
				try
				{
					String rowIndex = parseSelectedTableRowIds(getAgentPersonalAgentPlanSelectedRows());

					agentPersonal.getAgentPersonalAgentPlan().remove(new Integer(rowIndex).intValue());
					agentPersonal.getAgentPersonalAgentPlan().add(new Integer(rowIndex).intValue() , agentPersonalAgentPlan);

				}
				catch (Exception e)
				{
					setCommOptionsDisplayMode("");
					baseErrorUtil.addBundleMessage("table_overflow");
					return "failure";
				}
			}

			setCommOptionsDisplayMode("");
			setFieldChangeInd(true);
			clearCommOptionDetailFields();
		}
		
		if(getIdChangeDisplay()){
			
			if(getTaxIdAgentId().equalsIgnoreCase("T")){		//TaxId
				idChange.setTrxCode("Ckcd");
				if(idChange.getNewTaxIdNumber19().trim().equalsIgnoreCase(""))
					FacesUtils.addErrorMessage("iDChangeNewTaxIdNumber19", "Tax ID is missing");
				else if(!idChange.getNewTaxIdNumber19().trim().matches("[0-9]+"))
					FacesUtils.addErrorMessage("iDChangeNewTaxIdNumber19", "Tax ID is not numeric");
				else if(idChange.getNewTaxIdNumber19().trim().length()!=9)
					FacesUtils.addErrorMessage("iDChangeNewTaxIdNumber19", "Tax ID entered is invalid");
				else if(idChange.getNewTaxIdNumber19().trim().equalsIgnoreCase(idChange.getOldTaxIdNumber19())&& idChange.getNewTaxIdSuffix().trim().equalsIgnoreCase(idChange.getOldTaxIdSuffix()))
					FacesUtils.addErrorMessage("iDChangeNewTaxIdNumber19", "Old Tax ID and New Tax ID cannot be the same.");
			}else{											//AgentId
				idChange.setTrxCode("Ckcb");
				if(idChange.getNewAgentId()==null || idChange.getNewAgentId().trim().equalsIgnoreCase(""))
					FacesUtils.addErrorMessage("iDChangeNewAgentId", "Producer ID is missing");
				else if(idChange.getNewAgentId().trim().equalsIgnoreCase(idChange.getOldAgentId()))
					FacesUtils.addErrorMessage("iDChangeNewAgentId", "Old ID and New ID cannot be the same.");
			}
			if(FacesUtils.hasErrorMessages())
				return "failure";
			else{
				idChange.setActionInd("A");
				idChange.setAgentId(agentPersonal.getAgentId());
				idChange.setOldAgentId(agentPersonal.getAgentId());
				idChange.setEffectiveDate(new Date(System.currentTimeMillis()));
				ServiceParam param = buildServiceParam();
				try {
					((IdChangeService)getService("idChangeService")).add(param, idChange);
					FacesUtils.addInfoMessage(baseErrorUtil.getMessage("add_pending"));
					setIdChangeDisplay(false);
				}  catch (ServiceManagerException e) {
					FacesUtils.addInfoMessage("Error occured: "+e);
					e.printStackTrace();
				} catch (BusinessException e) {
					FacesUtils.addErrorMessages(e);
					e.printStackTrace();
				}
			}
		}

		return "success";

	}

	/**
	 * Respond to user clicking on the Cancel button in 
	 * a modal dialog.
	 * 
	 * @return String 
	 *          String constant used for JSF navigation.
	 */
	public String cancelModalDialog()
	{
		FacesContext context = FacesContext.getCurrentInstance();
		UIComponent modalDialogForm = null;
		/**CANCEL COMMISSION OPTIONS MODAL DIALOG*/
		if(getCommOptionsDisplayMode().trim().length() != 0)
		{
			setCommOptionsDisplayMode("");

			modalDialogForm = context.getViewRoot().findComponent("agentPlanRecordDetailGroup");
			if (modalDialogForm != null)
				modalDialogForm.getChildren().clear();

			return "success";
		}
		
		setIdChangeDisplay(false);

		return "failure";
	} 

	/**
	 * Build list of choices for taxIdAgentId.
	 * @return the list of choices.
	 */
	public List<SelectItem> getTaxIdAgentIdOptions()
	{
		SelectItem itemTaxId= new SelectItem("T", "Tax Id");
		SelectItem itemAgentId= new SelectItem("A", "Producer Id");
		List<SelectItem> list = new ArrayList<SelectItem>();
		list.add(itemTaxId);
		list.add(itemAgentId);
		return list;
	}
	
	public String linkToIdChange() throws BusinessObjectException{
		idChange = (IdChange)getBean("idChange");
		idChange.init(getUserContext());
		idChange.setCompanyCode(companyCode);
		if(agentPersonal.getSexCode().equalsIgnoreCase("E")){
			idChange.setOldTaxIdNumber19(agentPersonal.getCorpTaxNumber());
			idChange.setOldTaxIdSuffix(agentPersonal.getCorpTaxSuffix());
		}else{
			idChange.setOldTaxIdNumber19(agentPersonal.getTaxNumber());
			idChange.setOldTaxIdSuffix(agentPersonal.getTaxSuffix());
		}
		idChange.setOldAgentId(agentPersonal.getAgentId());
		setIdChangeDisplay(true);
		setTaxIdAgentId("T");
    	return "success";
	}
	
	/**
	 * Return a flag indicating whether the ID Change group should be rendered.
	 * 
	 * @return boolean
	 */
	public boolean isIdChangeRendered(){
		if(getIdChangeDisplay())
			return true;
		else
			return false;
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
// 			Begin - Rel 8.2 SPR# 120 07/29/2008  - Vaibhav Bhardwaj
 			agentPersonal.setPayInfoCtr(01L);
//			End - Rel 8.2 SPR# 120 07/29/2008  - Vaibhav Bhardwaj		
// SHK
 			agentPersonal.setRevertBalanceTo(DAOUtils.getJustifiedString(getRevertBalanceTo(),10));
 			agentPersonal.setOriginalCompCode(getOriginalCompany());
 			agentPersonal.setStatementInd(getStatementIndicator());
 			agentPersonal.setAccountType(getAccountType());
 			agentPersonal.setPayAddrCode(getPayAddressCode());
 			agentPersonal.setTransitRoutingNumber(DAOUtils.getJustifiedString(agentPersonal.getTransitRoutingNumber(),9));
 			agentPersonal.setSalesForceId(getSalesForceId());
// SHK
 			getProducerInqChgDelService().update(param, agentPersonal);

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
 			
			getProducerInqChgDelService().delete(param, agentPersonal);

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
}