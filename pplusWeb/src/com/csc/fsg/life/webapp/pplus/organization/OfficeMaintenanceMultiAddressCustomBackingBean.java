package com.csc.fsg.life.webapp.pplus.organization;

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
import com.csc.fsg.life.dao.dataaccessor.DAOUtils;
import com.csc.fsg.life.pplus.arch.bo.Agency;
import com.csc.fsg.life.pplus.arch.bo.InquiryRequest;
import com.csc.fsg.life.pplus.arch.service.AddressTemplateMaintenanceService;
import com.csc.fsg.life.pplus.context.PPlusUserContext;
import com.csc.fsg.life.pplus.producer.bo.AddressDetail;
import com.csc.fsg.life.pplus.producer.bo.AddressMain;
import com.csc.fsg.life.pplus.producer.bo.AddressMainAgentAddress;
import com.csc.fsg.life.webapp.util.FacesErrorUtil;
import com.csc.fsg.life.webapp.util.FacesUtils;

public class OfficeMaintenanceMultiAddressCustomBackingBean extends OfficeMaintenanceMultiAddressBackingBean{

	private String cpyCode;
	private String agencyId;
	private Long addressRecordType;
	private Long addrType;
	private String result="success";
	private AddressDetail addressDetail;
	private AddressDetail referAddressDetail;
	private FacesErrorUtil errorUtil = null;
	/**
	 * Default constructor.
	 */
	public OfficeMaintenanceMultiAddressCustomBackingBean()
	{
		errorUtil = new FacesErrorUtil("com.csc.fsg.life.webapp.pplus.organization.OfficeMaintenanceMultiAddressCustom");
	}
	public void init()
	throws BusinessException
	{
		// Call framework first.
		if(!isInitialized()){
			super.init();
		}

		PPlusUserContext context = (PPlusUserContext) getUserContext();
		Agency office = context.getCurrentAgency();
		cpyCode = office.getCompanyCode();
		agencyId = DAOUtils.getJustifiedString(office.getAgencyNumber().trim().toUpperCase(), 10);
		if(getOperation()==null)
			setOperation("INQUIRY");
		
		if(getOperation().equalsIgnoreCase("INQUIRY"))
			fetchAddresses();
		
		if(result.equalsIgnoreCase("success") && getOperation().equalsIgnoreCase("ADD"))
			initializeCopyObjects();
	}

	/**
	 * Find the agency address   
	 * return
	 * true if address exists, 
	 * false if address does not exists
	 * @throws BusinessObjectException 
	 */
	private boolean fetchAddresses() throws BusinessObjectException
	{
		// delegate to business service for fetch processing
		try
		{
			ServiceParam param = buildServiceParam();

			InquiryRequest inquiryRequest = (InquiryRequest)getBean("inquiryRequest");
			inquiryRequest.init(getUserContext());
			
			inquiryRequest.setCompanyCode(cpyCode);
			inquiryRequest.setAddressId(agencyId);
			inquiryRequest.setAddressRecordType(Long.valueOf("02"));
			addressMain = (AddressMain)getOfficeMaintenanceMultiAddressService().inquireAddresses(param, inquiryRequest);
		}
		catch (BusinessException e)
		{
	 		String errorCode = ((BusinessMessage)(e.getMessages().get(0))).getCode();
	 		if(!errorCode.equalsIgnoreCase("CE06"))
	 			FacesUtils.addErrorMessages(e);
			e.printStackTrace();
			return false;
		}
		catch (Exception e)
		{
			e.printStackTrace();

			String message = "Error ocurred while processing: " + e.getMessage();
			FacesUtils.addErrorMessage(message);
			return false;
		}finally{
			initializeCopyObjects();
		}
		return true;
	}

	private void initializeCopyObjects() throws BusinessObjectException{
		if(addressMain==null){
			addressMain = (AddressMain)getBean("addressMain");
			addressMain.init(getUserContext());
		}
		if(addressDetail==null){
			addressDetail = (AddressDetail)getBean("addressDetail");
			addressDetail.init(getUserContext());
		}
	}

	public String fetchAddress(String agencyProdId,boolean referred) throws BusinessObjectException
	{
		// delegate to business service for fetch processing
		try
		{
			ServiceParam param = buildServiceParam();
			InquiryRequest inquiryRequest = (InquiryRequest)getBean("inquiryRequest");
			inquiryRequest.init(getUserContext());
			inquiryRequest.setCompanyCode(cpyCode);
			inquiryRequest.setAddressId(DAOUtils.getJustifiedString(agencyProdId.trim().toUpperCase(),10));
			inquiryRequest.setAddressRecordType(addressRecordType);
			inquiryRequest.setAddressType(addrType);
			if(referred){
				referAddressDetail = (AddressDetail)((AddressTemplateMaintenanceService)getService("addressTemplateMaintenanceService")).inquire(param, inquiryRequest);
			}else{
				addressDetail = (AddressDetail)((AddressTemplateMaintenanceService)getService("addressTemplateMaintenanceService")).inquire(param, inquiryRequest);	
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
			if (!referred && addressDetail!=null){
				setAddressType(addressDetail.getAddressTypeR());
			}
			initializeCopyObjects();
		}
		return "success";
	}

	/**
	 * Utility Method
	 * @param detail
	 */
	private void mapValues(AddressDetail detail){
		if(detail!=null){
			setAddressLine1(detail.getAddressLine1());
			setAddressLine2(detail.getAddressLine2());
			setAddressLine3(detail.getAddressLine3());
			setAddressLine4(detail.getAddressLine4());
			setCityCode(detail.getCityCode());
			setStateCode(detail.getStateCode());
			setCountryCode(detail.getCountryCode());
			if(detail.getZipPostalCode().length()>4){
				setZipPrefix(detail.getZipPostalCode().substring(0, 5));
				if(detail.getZipPostalCode().length()>5){
					setZipSuffix(detail.getZipPostalCode().substring(5, detail.getZipPostalCode().length()-1));
				}
			}
		}
	}
	
	private void preSubmitHook() throws BusinessObjectException {

		addressDetail.setPhysicalRefer(getPhysicalRefer());
		addressDetail.setReferAddressId(getReferAddressId());
		addressDetail.setReferRecordTypeR(getReferRecordType());
		addressDetail.setAddressTypeR(getAddressType());

		if(getPhysicalRefer().equalsIgnoreCase("P")){
			addressDetail.setAddressLine1(getAddressLine1());
			addressDetail.setAddressLine2(getAddressLine2());
			addressDetail.setAddressLine3(getAddressLine3());
			addressDetail.setAddressLine4(getAddressLine4());
			addressDetail.setCityCode(getCityCode());
			addressDetail.setStateCode(getStateCode());
			addressDetail.setCountryCode(getCountryCode());
			addressDetail.setZipPostalCode(getZipPrefix() + ((getZipSuffix()!=null)?getZipSuffix():""));
		}
	}
	
	//End - SPR2 - 7/16/2008
	
	public String processDelete() throws BusinessObjectException{

		addressRecordType=Long.valueOf("02");
		addrType=getAddressMainAgentAddressSelectedObject().getAddressType();
		fetchAddress(agencyId,false);
		if(addressDetail.getAddressType() == Long.parseLong("01")){
			FacesUtils.addErrorMessage(errorUtil.getMessage("prime_add_del"));
			return "ERROR";
		}else{
			result = delete();
			if (result.equalsIgnoreCase("success"))
				FacesUtils.resetManagedBean("OfficeMaintenanceMultiAddressBackingBean");
		}
		return result;
	}

	public void addressMainAgentAddressSelectedRowChanged(ValueChangeEvent event) throws ServiceManagerException, BusinessException
	{
		UIComponent component = event.getComponent();
		if (component instanceof UIInput) {
			UIInput input = (UIInput) component;
			input.updateModel(FacesContext.getCurrentInstance());
		}

		if (getAddressMainAgentAddressSelectedObject() != null){
			addressRecordType=getAddressMainAgentAddressSelectedObject().getRecordType();
			addrType=getAddressMainAgentAddressSelectedObject().getAddressType();
			fetchAddress(agencyId,false);
			setAddressType(addressDetail.getAddressTypeR());
			setPhysicalRefer(addressDetail.getPhysicalRefer());
			setReferRecordType(addressDetail.getReferRecordTypeR());
			setReferAddressId(addressDetail.getReferAddressId());
			if(!getPhysicalRefer().equalsIgnoreCase("P")){
				addressRecordType= Long.valueOf(getReferRecordType());
				addrType = Long.valueOf("01");
				fetchAddress(getReferAddressId(), true);
				mapValues(referAddressDetail);
			}else{
				mapValues(addressDetail);
			}
			setOperation("UPDATE");
		}

		if (event.getNewValue() == "") {
			setAddressMainAgentAddressSelectedRows(String.valueOf(event
					.getOldValue()));
		}

		FacesContext.getCurrentInstance().getApplication()
				.getNavigationHandler().handleNavigation(
						FacesContext.getCurrentInstance(), null,
						"OFFICEADDRESSES");

		FacesContext.getCurrentInstance().renderResponse();
	}
	
	public void referAddress() throws BusinessObjectException{

		if(getReferRecordType().trim().equalsIgnoreCase("00"))
			FacesUtils.addErrorMessage("referRecordType",errorUtil.getMessage("no_ref_rec_type"));
		if(getReferAddressId().trim().equalsIgnoreCase(""))
			FacesUtils.addErrorMessage("referAddressId",errorUtil.getMessage("no_off_prod_id"));

		if(FacesUtils.hasErrorMessages())
			result="failure";
		else{
			addressRecordType=Long.valueOf(getReferRecordType());
			addrType=Long.valueOf("01");

			fetchAddress(getReferAddressId(),true);
			mapValues(referAddressDetail);
		}

		FacesContext.getCurrentInstance().getApplication()
		.getNavigationHandler().handleNavigation(
				FacesContext.getCurrentInstance(), null,
				"OFFICEADDRESSES");

		FacesContext.getCurrentInstance().renderResponse();
	}

	public String processSubmit() throws BusinessObjectException{
		preSubmitHook();
		result = validate();
		if(result.equalsIgnoreCase("failure"))
			return "failure";
		
		addressDetail.setLastChgDate(new Date(System.currentTimeMillis()));
		addressDetail.setLastChgOperator(getUserContext().getUserId());
		if(getAddressMainAgentAddressSelectedObject()!=null){ 		//update
			if(addressDetail.getPhysicalRefer().equalsIgnoreCase("P")){
				addressDetail.setReferAddressId("");
				addressDetail.setReferRecordType(Long.valueOf("00"));
			}
		    result = update();
		}else{														//add
			addressDetail.setCompanyCode(cpyCode);
			addressDetail.setAddressId(agencyId);
			addressDetail.setRecordType(Long.valueOf("02"));
			addressDetail.setEffectiveDate(new Date(System.currentTimeMillis()));
			if(addressDetail.getPhysicalRefer().equalsIgnoreCase("P")){
				addressDetail.setReferAddressId("");
				addressDetail.setReferRecordType(Long.valueOf("00"));
			}
			result = add();
		}
		if(result.equalsIgnoreCase("success"))
			FacesUtils.resetManagedBean("OfficeMaintenanceMultiAddressBackingBean");

		return result;
	}



	private String validate() throws BusinessObjectException {

		if(getAddressType().trim().equalsIgnoreCase(""))
			FacesUtils.addErrorMessage("addressType",errorUtil.getMessage("no_add_type"));

		else if(getOperation().equalsIgnoreCase("ADD")){
			addressDetail.setAddressTypeR(getAddressType());
			for(int i=0;i<getAddressMainAgentAddressTableModel().size();i++){
				AddressMainAgentAddress addrMainTable = (AddressMainAgentAddress)getAddressMainAgentAddressTableModel().get(i);
				if(addressDetail.getAddressType().compareTo(addrMainTable.getAddressType())==0){
					FacesUtils.addErrorMessage("addressType",errorUtil.getMessage("add_exists"));
					break;
				}
			}
		}
		
		if(getPhysicalRefer().equalsIgnoreCase("P")){
			if(addressDetail.getAddressLine1()==null || addressDetail.getAddressLine1().trim().equalsIgnoreCase("")){
				FacesUtils.addErrorMessage("addressLine1",errorUtil.getMessage("no_enter_add"));
				FacesUtils.addErrorMessage("addressLine1",errorUtil.getMessage("no_add_line1"));
			}
			
			//city
			if(addressDetail.getCityCode()==null || addressDetail.getCityCode().trim().equalsIgnoreCase(""))
				FacesUtils.addErrorMessage("cityCode",errorUtil.getMessage("no_city"));
			
			//zipcode
			if(getZipPrefix() ==null || getZipPrefix().trim().equalsIgnoreCase("") || !getZipPrefix().matches("[0-9]+") || getZipPrefix().trim().length()<5)
				FacesUtils.addErrorMessage("zipPrefix",errorUtil.getMessage("no_zipcode"));
			else if(getZipSuffix()!=null && !getZipSuffix().trim().equalsIgnoreCase(""))
				addressDetail.setZipPostalCode(getZipPrefix() + getZipSuffix());
			
			//state
			if(addressDetail.getStateCode().trim().equalsIgnoreCase(""))
				FacesUtils.addErrorMessage("stateCode",errorUtil.getMessage("no_state"));
			
			//country
			if(addressDetail.getCountryCode().trim().equalsIgnoreCase(""))
				FacesUtils.addErrorMessage("countryCode",errorUtil.getMessage("no_country"));
		}else{
			if(getReferRecordType().trim().equalsIgnoreCase(""))
				FacesUtils.addErrorMessage("referRecordType",errorUtil.getMessage("no_ref_rec_type"));
			if(getReferAddressId().trim().equalsIgnoreCase(""))
				FacesUtils.addErrorMessage("referAddressId",errorUtil.getMessage("no_off_prod_id"));
		}
		
		if(FacesUtils.hasErrorMessages())
			return "failure";
		
		addressDetail.setReferAddressId(DAOUtils.getJustifiedString(getReferAddressId().trim().toUpperCase(),10));
		addressDetail.setPhysicalRefer(getPhysicalRefer());
		addressDetail.setReferRecordTypeR(getReferRecordType());
		
		return "success";
	}
	
	public String processAdd() throws BusinessObjectException {
		addressDetail = (AddressDetail)getBean("addressDetail");
		addressDetail.init(getUserContext());
		setOperation("ADD");
		setAddressLine1("");
		setCityCode("");
		setZipPrefix("");
		setZipSuffix("");
		setAddressType("");
		setReferAddressId("");
		setReferRecordType("");
		setPhysicalRefer("P");
		setAddressMainAgentAddressSelectedRows("");
		return "OFFICEADDRESSES";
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
 			
			((AddressTemplateMaintenanceService)getService("addressTemplateMaintenanceService")).add(param, addressDetail);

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
 			
 			((AddressTemplateMaintenanceService)getService("addressTemplateMaintenanceService")).update(param, addressDetail);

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
 			
 			((AddressTemplateMaintenanceService)getService("addressTemplateMaintenanceService")).delete(param, addressDetail);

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
		return "OFFICEADDRESSES";
	}
}
