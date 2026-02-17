package com.csc.fsg.life.webapp.pplus.producer;

import java.util.Date;
import java.util.List;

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
import com.csc.fsg.life.pplus.arch.bo.InquiryRequest;
import com.csc.fsg.life.pplus.arch.bo.Producer;
import com.csc.fsg.life.pplus.arch.service.AddressTemplateMaintenanceService;
import com.csc.fsg.life.pplus.arch.service.OfficeMaintenanceMultiAddressService;
import com.csc.fsg.life.pplus.arch.service.ProducerDemographicsService;
import com.csc.fsg.life.pplus.arch.service.ProducerInqChgDelService;
import com.csc.fsg.life.pplus.arch.service.ProducerTemplateAddInitService;
import com.csc.fsg.life.pplus.context.PPlusUserContext;
import com.csc.fsg.life.pplus.producer.bo.AddressDetail;
import com.csc.fsg.life.pplus.producer.bo.AddressMain;
import com.csc.fsg.life.pplus.producer.bo.AddressMainAgentAddress;
import com.csc.fsg.life.pplus.producer.bo.AgentPersonal;
import com.csc.fsg.life.pplus.producer.bo.AgentPersonalClientCentricData;
import com.csc.fsg.life.pplus.producer.bo.MasterRecordChange;
import com.csc.fsg.life.webapp.util.FacesErrorUtil;
import com.csc.fsg.life.webapp.util.FacesUtils;

public class ProducerDemographicsCustomBackingBean extends ProducerDemographicsBackingBean
{
	private String cpyCode;
	private String agentId;
	
	private AddressDetail addressDetail;
	private AddressDetail referAddressDetail;
	
	private FacesErrorUtil errorUtil = null;

	/**
	 * Default constructor.
	 */
	public ProducerDemographicsCustomBackingBean()
	{
		errorUtil = new FacesErrorUtil("com.csc.fsg.life.webapp.pplus.producer.ProducerDemographicsCustom");
	}
	
	public void init() throws BusinessException
	{
		if(!isInitialized()){
			
			super.init();
			if(FacesUtils.getSessionAttribute("selectedPanel")==null)
				setSelectedPanel("address");
			else{
				setSelectedPanel((String)FacesUtils.getSessionAttribute("selectedPanel"));
				FacesUtils.removeSessionAttribute("selectedPanel");
			}
			
			PPlusUserContext context = (PPlusUserContext) getUserContext();
			Producer p = context.getCurrentProducer();
			cpyCode = p.getCompanyCode();
			agentId = p.getProducerId();
					
			if (operationCommNum == null)
				setOperationCommNum("INQUIRY");

			if(getOperationMasterRecCh()==null)
				setOperationMasterRecCh("UPDATE");
				
			if (getOperationCommNum().equalsIgnoreCase("INQUIRY"))
				inquire();
			
			if(getOperationAddress()== null)
				setOperationAddress("INQUIRY");
			
			if(addressMain == null || operationAddress.equalsIgnoreCase("INQUIRY")){
				doInquiry(cpyCode,agentId);
			}
		}else{
			setSelectedPanel(FacesUtils.getRequestParameter("selectedPanel"));
			
			if(getOperationMasterRecCh().equalsIgnoreCase("RESET")){
				ServiceParam param = buildServiceParam();
				inquireMasterRecordChange(param);
			}
		}
	}
	
	/**
	 * To get Agent Personal
	 */
	private boolean inquire() {
		try {
			ServiceParam param = buildServiceParam();
			masterRecordChange = (MasterRecordChange)getBean("masterRecordChange");
			masterRecordChange.init(getUserContext());
			InquiryRequest inquiryRequest;
			inquiryRequest = (InquiryRequest)getBean("inquiryRequest");
			inquiryRequest.init(getUserContext());

			inquiryRequest.setCompanyCode(cpyCode);
			inquiryRequest.setAgentId(DAOUtils.getJustifiedString(agentId, 10));
			agentPersonal = (AgentPersonal) ((ProducerTemplateAddInitService) getService("producerTemplateAddInitService")).inquireAgent(param, inquiryRequest);
			
			setOperationCommNum("INQUIRY");
			
			if (agentPersonal != null) {
				inquireMasterRecordChange(param);
			}
		} catch (BusinessException e) {
			e.printStackTrace();
			FacesUtils.addErrorMessages(e);
			return false;
		} catch (Exception e) {
			e.printStackTrace();

			String message = "Error ocurred while processing: "
					+ e.getMessage();
			FacesUtils.addErrorMessage(message);
			return false;
		}finally
		{
			try
			{
				if(agentPersonal==null){
					agentPersonal = (AgentPersonal)getBean("agentPersonal");
					agentPersonal.init(getUserContext());
				}
				agentPersonalClientCentricData = agentPersonal.createAgentPersonalClientCentricData();
			} catch (BusinessException e) {
			e.printStackTrace();
			FacesUtils.addErrorMessages(e);
			return false;
			}
		}
		return true;
	}
	
	private void inquireMasterRecordChange(ServiceParam param) throws BusinessException {
		InquiryRequest masterInquiryRequest;
		masterInquiryRequest = (InquiryRequest)getBean("inquiryRequest");
		masterInquiryRequest.init(getUserContext());
		masterInquiryRequest.setCompanyCode(cpyCode);
		if(agentPersonal.getSexCode().equals("E"))
			masterInquiryRequest.setMasterAgentId(DAOUtils.getJustifiedString(agentPersonal.getCorpTaxNumber()+ agentPersonal.getCorpTaxSuffix(), 10));
		else
			masterInquiryRequest.setMasterAgentId(DAOUtils.getJustifiedString(agentPersonal.getTaxNumber()+ agentPersonal.getTaxSuffix(), 10));
		masterRecordChange = (MasterRecordChange) ((ProducerDemographicsService) getService("produderDemographicsService")).inquire(param, masterInquiryRequest);
	}

	/**
	 * To get Addresses Index
	 * @param companyCode
	 * @param producerId
	 * @return
	 * @throws BusinessObjectException
	 */
	private boolean doInquiry(String companyCode, String producerId) throws BusinessObjectException {
		ServiceParam param = buildServiceParam();
		try{
			InquiryRequest inquiryRequest = (InquiryRequest)getBean("inquiryRequest");
			inquiryRequest.init(getUserContext());
			inquiryRequest.setCompanyCode(companyCode);
			inquiryRequest.setAddressId(producerId);
			inquiryRequest.setAddressRecordType(Long.valueOf("01"));
			addressMain = (AddressMain)((OfficeMaintenanceMultiAddressService)getService("officeMaintenanceMultiAddressService")).inquireAddresses(param, inquiryRequest);
		}catch (BusinessObjectException e) {
			FacesUtils.addErrorMessages(e);
			e.printStackTrace();
			return false;
		} catch (ServiceManagerException e) {
			FacesUtils.addErrorMessages(e);
			e.printStackTrace();
			return false;
		} catch (BusinessException e) {
			String errorCode = ((BusinessMessage)(e.getMessages().get(0))).getCode();
			if(!errorCode.equalsIgnoreCase("CE06"))
				FacesUtils.addErrorMessages(e);
			e.printStackTrace();
			return false;
		}finally{
			initializeCopyObjects();
		}
		return true;
	}
	
	/**
	 * To get Addresses Index
	 * @param companyCode
	 * @param producerId
	 * @return
	 * @throws BusinessObjectException
	 */
	private boolean doInquiry(AddressMainAgentAddress agentAddress) throws BusinessObjectException{
		return doInquiry(agentAddress.getCompanyCode(),agentAddress.getAddressId(),agentAddress.getRecordType(),agentAddress.getAddressType(),false);
	}

	/**
	 * To get individual Address
	 * @param agentAddress
	 * @return
	 * @throws BusinessObjectException 
	 */
	private boolean doInquiry(String companyCode,String addressId,Long addressRecordType,Long addressType, boolean referred) throws BusinessObjectException{
		ServiceParam param = buildServiceParam();
		try{
			InquiryRequest inquiryRequest = (InquiryRequest)getBean("inquiryRequest");
			inquiryRequest.init(getUserContext());
			inquiryRequest.setCompanyCode(companyCode);
			inquiryRequest.setAddressId(DAOUtils.getJustifiedString(addressId.trim().toUpperCase(),10));
			inquiryRequest.setAddressRecordType(addressRecordType);
			inquiryRequest.setAddressType(addressType);
			if(referred){
				referAddressDetail = (AddressDetail)((AddressTemplateMaintenanceService)getService("addressTemplateMaintenanceService")).inquire(param, inquiryRequest);
			}else{
				addressDetail = (AddressDetail)((AddressTemplateMaintenanceService)getService("addressTemplateMaintenanceService")).inquire(param, inquiryRequest);
			}
		}catch (BusinessObjectException e) {
			FacesUtils.addErrorMessages(e);
			e.printStackTrace();
			return false;
		}catch (BusinessException e) {
			FacesUtils.addErrorMessages(e);
			e.printStackTrace();
			return false;
		}finally{
			initializeCopyObjects();
		}
		return true;
	}
	
	/**
	 * Method to load default values for the page
	 * @throws BusinessObjectException
	 */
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

	/**
	 * Row selection event
	 * @param event
	 * @throws ServiceManagerException
	 * @throws BusinessException
	 */
	public void agentPersonalClientCentricDataSelectedRowChanged(javax.faces.event.ValueChangeEvent event) throws BusinessObjectException {
		UIComponent component = event.getComponent();
		if (component instanceof UIInput) {
			UIInput input = (UIInput) component;
			input.updateModel(FacesContext.getCurrentInstance());
		}
		setSelectedPanel("communicationNumber");
		if(getAgentPersonalClientCentricDataSelectedObject()!=null){
			agentPersonalClientCentricData = agentPersonal.createAgentPersonalClientCentricData();
			agentPersonalClientCentricData.setCommunicationNum(getAgentPersonalClientCentricDataSelectedObject().getCommunicationNum());
			agentPersonalClientCentricData.setCommunicationType(getAgentPersonalClientCentricDataSelectedObject().getCommunicationType());
			setOperationCommNum("UPDATE");
			setCommNumDelete("yes");
		}else{
			agentPersonalClientCentricData = agentPersonal.createAgentPersonalClientCentricData();
			setOperationCommNum("INQUIRY");
		}
		
		FacesContext.getCurrentInstance().getApplication().getNavigationHandler().handleNavigation(FacesContext.getCurrentInstance(),null,"DEMOGRAPHICS");

		FacesContext.getCurrentInstance().renderResponse();
	}
	
	/**
	 * Row selection event
	 * @param event
	 * @throws ServiceManagerException
	 * @throws BusinessException
	 */
	public void addressMainAgentAddressSelectedRowChanged(ValueChangeEvent event) throws ServiceManagerException, BusinessException
	{
		setSelectedPanel("address");
		UIComponent component = event.getComponent();
		if (component instanceof UIInput) {
			UIInput input = (UIInput) component;
			input.updateModel(FacesContext.getCurrentInstance());
		}
		if(getAddressMainAgentAddressSelectedObject()!=null){
			AddressMainAgentAddress agentAddress = getAddressMainAgentAddressSelectedObject();
			doInquiry(agentAddress);
			setAddressType(addressDetail.getAddressTypeR());
			setPhysicalRefer(addressDetail.getPhysicalRefer());
			setReferRecordType(addressDetail.getReferRecordTypeR());
			setReferAddressId(addressDetail.getReferAddressId());
			if(!getPhysicalRefer().equalsIgnoreCase("P")){
				doInquiry(cpyCode, getReferAddressId(), Long.valueOf(getReferRecordType()), Long.valueOf("01"),true);
				mapValues(referAddressDetail);
			}else{
				mapValues(addressDetail);
			}
			setOperationAddress("UPDATE");
			setAddressDelete("yes");
		}else{
			addAddress();
			setOperationAddress("INQUIRY");
			setPhysicalRefer("");
		}
		FacesContext.getCurrentInstance().getApplication().getNavigationHandler().handleNavigation(FacesContext.getCurrentInstance(),null,"DEMOGRAPHICS");
		FacesContext.getCurrentInstance().renderResponse();
	}

	/**
	 * Add button click event
	 * @throws BusinessObjectException
	 */
	public String addCommNum() throws BusinessObjectException{
		setSelectedPanel("communicationNumber");
		agentPersonalClientCentricData = agentPersonal.createAgentPersonalClientCentricData();
		setOperationCommNum("ADD");
		setAgentPersonalClientCentricDataSelectedRows("");
		return "DEMOGRAPHICS";
	}
	
	/**
	 * Add button click event
	 * @throws BusinessObjectException
	 */
	public String addAddress() throws BusinessObjectException{
		setSelectedPanel("address");
		addressDetail = (AddressDetail)getBean("addressDetail");
		addressDetail.init(getUserContext());
		setOperationAddress("ADD");
		mapValues(addressDetail);
		setAddressType("");
		setReferAddressId("");
		setReferRecordType("");
		setPhysicalRefer("P");
		setAddressMainAgentAddressSelectedRows("");
		return "DEMOGRAPHICS";
	}

	/**
	 * Get Address button click event
	 * Populates the details field with the office/producer Id's primary address
	 * @throws BusinessObjectException 
	 */
	public void getAddress() throws BusinessObjectException{
		
			setSelectedPanel("address");
			boolean isDataCorrect = true;			
			if(getReferRecordType().trim().equalsIgnoreCase("00")){
				FacesUtils.addErrorMessage("referRecordType",errorUtil.getMessage("referRecordType_empty_error"));
				isDataCorrect = false;
			}
			if(getReferAddressId().trim().equalsIgnoreCase("")){
				FacesUtils.addErrorMessage("referAddressId",errorUtil.getMessage("add_id_empty_error"));
				isDataCorrect = false;
			}
			if(isDataCorrect)
			{	
				Long addressRecordType=Long.valueOf(getReferRecordType());
				Long addressType=Long.valueOf("01");
				doInquiry(cpyCode, getReferAddressId(), addressRecordType, addressType,true);
				mapValues(referAddressDetail);
			}		
		FacesContext.getCurrentInstance().getApplication().getNavigationHandler().handleNavigation(FacesContext.getCurrentInstance(),null,"DEMOGRAPHICS");
		FacesContext.getCurrentInstance().renderResponse();
     }

	/**
	 * Utility Method
	 * @param detail
	 */
	private void mapValues(AddressDetail detail){
		if(detail!=null)
		{
			setAddressLine1(detail.getAddressLine1());
			setAddressLine2(detail.getAddressLine2());
			setAddressLine3(detail.getAddressLine3());
			setAddressLine4(detail.getAddressLine4());
			setCityCode(detail.getCityCode());
			setStateCode(detail.getStateCode());
			setCountryCode(detail.getCountryCode());
// SHK
			setDoNotMail(detail.getDoNotMail().trim().equalsIgnoreCase("Y"));
// SHK
			if(detail.getZipPostalCode().length()>4)
			{
				setZipPrefix(detail.getZipPostalCode().substring(0, 5));
				if(detail.getZipPostalCode().length()>5)
				{
					setZipSuffix(detail.getZipPostalCode().substring(5, detail.getZipPostalCode().length()));
				}
			}else{
				setZipPrefix(detail.getZipPostalCode());
				setZipSuffix("");
			}
		}
	}
	 
	/**
	 * Submit button click event
	 * @return
	 * @throws BusinessObjectException
	 */
	public String processSubmit() throws BusinessObjectException
	{
		boolean processed=true;
		if(getSelectedPanel().equalsIgnoreCase("address"))
			processed = processSubmitMultiAddress();
		if(getSelectedPanel().equalsIgnoreCase("communicationNumber"))
			processed = processSubmitCommNum();
		if(getSelectedPanel().equalsIgnoreCase("masterRecordChange"))
			processed = processSubmitMasterRecordChange();
		
		if(processed){
			FacesUtils.setSessionAttribute("selectedPanel", getSelectedPanel());
			FacesUtils.resetManagedBean("ProducerDemographicsBackingBean");
		}
		
		return "DEMOGRAPHICS";
	}
	
	/**
	 * Submit process event for Address
	 * @return
	 * @throws BusinessObjectException
	 */
	private boolean processSubmitMultiAddress() throws BusinessObjectException {
		
		preSubmitHookMultiAddress();
		if(!validateMultiAddress())
			return false;
		
		addressDetail.setLastChgDate(new Date(System.currentTimeMillis()));
		addressDetail.setLastChgOperator(getUserContext().getUserId());
		setSelectedPanel("address");
		if(operationAddress.equalsIgnoreCase("UPDATE")){ 		//update
			return updateMultiAddress();
		}else{											//add
			addressDetail.setCompanyCode(cpyCode);
			addressDetail.setAddressId(agentId);
			addressDetail.setRecordType(Long.valueOf("01"));
			addressDetail.setEffectiveDate(new Date(System.currentTimeMillis()));
			return addMultiAddress();
		}
	}

	/**
	 * Submit process event for CommNum
	 * @return
	 * @throws BusinessObjectException
	 */
	private boolean processSubmitCommNum(){
		if(getOperationCommNum().equalsIgnoreCase("ADD") || getOperationCommNum().equalsIgnoreCase("UPDATE")){
			if(validateCommNum())
				return false;
		}
		
		try {
			ServiceParam param = buildServiceParam();
		
			if(!getAgentPersonalClientCentricDataSelectedRows().equalsIgnoreCase(""))
				agentPersonal.getAgentPersonalClientCentricData().remove(getAgentPersonalClientCentricDataSelectedObject());
			
			if(getOperationCommNum().equalsIgnoreCase("ADD") || getOperationCommNum().equalsIgnoreCase("UPDATE"))
				agentPersonal.getAgentPersonalClientCentricData().add(agentPersonalClientCentricData);
			setSelectedPanel("communicationNumber");
			((ProducerInqChgDelService)getService("producerInqChgDelService")).update(param, agentPersonal);
			
			setOperationCommNum("INQUIRY");
			setFieldChangeInd(false);
			//setSuccessful(true);
			FacesUtils.addInfoMessage(baseErrorUtil.getMessage("transaction_successful"));
				
		} catch (BusinessException e) {
			e.printStackTrace();
			FacesUtils.addErrorMessages(e);
			return false;
		} catch (Exception e) {
			e.printStackTrace();

			String message = "Error ocurred while processing: "
					+ e.getMessage();
			FacesUtils.addErrorMessage(message);
			return false;
		}
		
		return true;
	}
	
	/**
	 * Submit process event for MasterRecordChange
	 * @return
	 * @throws BusinessObjectException
	 */
	private boolean processSubmitMasterRecordChange() {
		
		try{
		if (validateMasterRecordChange())
			return false;}
		catch (BusinessException e) {
			e.printStackTrace();
		}
		try {
			preSubmitHookMasterRecordChange();
		} catch (BusinessException e) {
			e.printStackTrace();
		}	
		setSelectedPanel("masterRecordChange");

		return updateMasterRecordChange();
	}
	
	/**
	 * Delete button click event
	 * @return
	 * @throws BusinessObjectException
	 */
	public String processDelete() throws BusinessObjectException
	{
		boolean processed=true;
		if(getSelectedPanel().equalsIgnoreCase("address"))
			processed=processDeleteMultiAddress();
		if(getSelectedPanel().equalsIgnoreCase("communicationNumber"))
			processed=processDeleteCommNum();
		if(getSelectedPanel().equalsIgnoreCase("masterRecordChange")){
			FacesUtils.addErrorMessage("Nothing to delete");
			processed = false; 
		}
		if(processed){
			FacesUtils.setSessionAttribute("selectedPanel", getSelectedPanel());
			FacesUtils.resetManagedBean("ProducerDemographicsBackingBean");
		}
		
		return "DEMOGRAPHICS";
	}

	/**
	 * Delete process event for address
	 * @return
	 * @throws BusinessObjectException
	 */
	private boolean processDeleteMultiAddress() throws BusinessObjectException{
		if(operationAddress.equalsIgnoreCase("UPDATE")){
			doInquiry(getAddressMainAgentAddressSelectedObject());
			if(addressDetail.getAddressType() == Long.parseLong("01")){
				FacesUtils.addErrorMessage(errorUtil.getMessage("prim_add_delete_error"));
				return false;
			}else{
				setOperationAddress("DELETE");
				return deleteMultiAddress();
			}
		}
		return false;
	}
	
	/**
	 * Delete process event for CommNum
	 * @return
	 * @throws BusinessObjectException
	 */
	private boolean processDeleteCommNum(){
		setOperationCommNum("DELETE");
		return processSubmitCommNum();
	}
	
	/**
	 * validations before the final submission
	 * @return
	 * @throws BusinessObjectException
	 */
	private boolean validateMultiAddress() throws BusinessObjectException {
		boolean isDataCorrect = true;
		if(getAddressType().trim().equalsIgnoreCase("")){
			FacesUtils.addErrorMessage("addressType",errorUtil.getMessage("addressType_empty_error"));
			isDataCorrect = false;
		}
		else if(getOperationAddress().equalsIgnoreCase("ADD")){
			addressDetail.setAddressTypeR(getAddressType());
			for(int i=0;i<getAddressMainAgentAddressTableModel().size();i++){
				AddressMainAgentAddress addrMainTable = (AddressMainAgentAddress)getAddressMainAgentAddressTableModel().get(i);
				if(addressDetail.getAddressType().compareTo(addrMainTable.getAddressType())==0){
					FacesUtils.addErrorMessage("addressType",errorUtil.getMessage("addressExists_error"));
					isDataCorrect = false;
					break;
				}
			}
		}

		if(getPhysicalRefer().equalsIgnoreCase("P")){
			if(addressDetail.getAddressLine1()==null || addressDetail.getAddressLine1().trim().equalsIgnoreCase("")){
				FacesUtils.addErrorMessage("addressLine1",errorUtil.getMessage("address1stLine_empty_error"));
				isDataCorrect = false;
			}

			//city
			if(addressDetail.getCityCode()==null || addressDetail.getCityCode().trim().equalsIgnoreCase("")){
				FacesUtils.addErrorMessage("cityCode",errorUtil.getMessage("city_empty_error"));
				isDataCorrect = false;
			}

			//zip code
			if(getZipPrefix() ==null || getZipPrefix().trim().equalsIgnoreCase("") || !getZipPrefix().matches("[0-9]+") || getZipPrefix().trim().length()<5){
				FacesUtils.addErrorMessage("zipPrefix",errorUtil.getMessage("invalidZip_error"));
				isDataCorrect = false;
			}else if(getZipSuffix()!=null && !getZipSuffix().trim().equalsIgnoreCase(""))
				addressDetail.setZipPostalCode(getZipPrefix() + getZipSuffix());

			//state
			if(addressDetail.getStateCode().trim().equalsIgnoreCase("")){
				FacesUtils.addErrorMessage("stateCode",errorUtil.getMessage("state_empty_error"));
				isDataCorrect = false;
			}
			//country
			if(addressDetail.getCountryCode().trim().equalsIgnoreCase("")){
				FacesUtils.addErrorMessage("countryCode",errorUtil.getMessage("country_empty_error"));
				isDataCorrect = false;
			}
		}else{
			if(getReferRecordType().trim().equalsIgnoreCase("")){
				FacesUtils.addErrorMessage("referRecordType",errorUtil.getMessage("referRecordType_empty_error"));
				isDataCorrect = false;
			}
			if(getReferAddressId().trim().equalsIgnoreCase("")){
				FacesUtils.addErrorMessage("referAddressId",errorUtil.getMessage("add_id_empty_error"));
				isDataCorrect = false;
			}
		}

		if(isDataCorrect && getPhysicalRefer().equalsIgnoreCase("R")){
			addressDetail.setReferAddressId(DAOUtils.getJustifiedString(getReferAddressId().trim().toUpperCase(),10));
			addressDetail.setReferRecordTypeR(getReferRecordType());
		}
		return isDataCorrect;
	}
	
	/**
	 * validations before the final submission
	 * @return
	 * @throws BusinessObjectException
	 */
	private boolean validateCommNum(){
		String rowIndex = getAgentPersonalClientCentricDataSelectedRows();
		List<?> clientCentricRecords = getAgentPersonalClientCentricDataTableModel();

		if (agentPersonalClientCentricData.getCommunicationNum() == null|| agentPersonalClientCentricData.getCommunicationNum().trim().length() == 0) {
			FacesUtils.addErrorMessage("agentPersonalClientCentricDataCommunicationNum" ,errorUtil.getMessage("no_comm_num"));
		}

		if (agentPersonalClientCentricData.getCommunicationType() == null|| agentPersonalClientCentricData.getCommunicationType().trim().length() == 0) {
			FacesUtils.addErrorMessage("agentPersonalClientCentricDataCommunicationType" ,errorUtil.getMessage("no_comm_type"));
		}
		
		if(clientCentricRecords.size()>49)
		{
			FacesUtils.addErrorMessage("Maximum number of entries entered");
			operationCommNum = "MAX_REC";
		}

		for (int i = 0; i < clientCentricRecords.size(); i++) {
			AgentPersonalClientCentricData clientCentricData = (AgentPersonalClientCentricData) clientCentricRecords.get(i);
			// First check if clearing house number already exist
			if (clientCentricData.getCommunicationType().equalsIgnoreCase(agentPersonalClientCentricData.getCommunicationType())) {
				// If no row is selected
				if (rowIndex == null || rowIndex.trim().length() == 0) {
					FacesUtils.addErrorMessage("agentPersonalClientCentricDataCommunicationType" ,errorUtil.getMessage("comm_type_exists"));
				} 
			}
		}
		
		return FacesUtils.hasErrorMessages();
	}
	
	/**
	 * validations before the final submission
	 * @return
	 * @throws BusinessObjectException
	 */
	private boolean validateMasterRecordChange()throws BusinessException {
		
		//payNameCodeErr = "N";
		boolean check = false;
		if(masterRecordChange.getSexCode().trim().equalsIgnoreCase(""))
			FacesUtils.addErrorMessage("masterRecordChangeSexCode", errorUtil.getMessage("no_gender"));
		else if(masterRecordChange.getSexCode().equalsIgnoreCase("E"))
		{
			if(masterRecordChange.getPayNameCode().equalsIgnoreCase(""))
				FacesUtils.addErrorMessage("masterRecordChangePayNameCode", errorUtil.getMessage("no_mpr_pay_name_code"));
			else if(!masterRecordChange.getPayNameCode().equalsIgnoreCase("C"))
				check = true;
			else if(masterRecordChange.getCorporateName().trim().length() == 0)
				FacesUtils.addErrorMessage("masterRecordChangeCorporateName", errorUtil.getMessage("no_corp_name"));
		}else{
			if(masterRecordChange.getPayNameCode().equalsIgnoreCase(""))
				FacesUtils.addErrorMessage("masterRecordChangePayNameCode", errorUtil.getMessage("no_mpr_pay_name_code"));
			else if(masterRecordChange.getPayNameCode().equalsIgnoreCase("C"))
				check = true;
			else if(masterRecordChange.getPayNameCode().equalsIgnoreCase("N"))
			{
				if(masterRecordChange.getCorporateName()==null || masterRecordChange.getCorporateName().trim().length()==0)
					FacesUtils.addErrorMessage("masterRecordChangeCorporateName", errorUtil.getMessage("no_corp_name"));
			}else{
				if(masterRecordChange.getLastName()==null || masterRecordChange.getLastName().trim().length()==0)
					FacesUtils.addErrorMessage("masterRecordChangeLastName", errorUtil.getMessage("no_last_name"));
			}
		}

		if(check == true)
			FacesUtils.addErrorMessage("masterRecordChangePayNameCode", errorUtil.getMessage("combination_mismatch"));
		
		
		if((masterRecordChange.getSexCode().equals("F")||masterRecordChange.getSexCode().equals("M")) && masterRecordChange.getTaxNumber().equals("")){
		masterRecordChange.setTaxNumber(masterRecordChange.getMasterAgentId());
		masterRecordChange.setCorptaxnum("");
		}
		if(masterRecordChange.getSexCode().equals("E")&& masterRecordChange.getCorptaxnum().equals("")){
		masterRecordChange.setCorptaxnum(masterRecordChange.getMasterAgentId());
		masterRecordChange.setTaxNumber("");
		}
		if((masterRecordChange.getSexCode().equals("F")||masterRecordChange.getSexCode().equals("M")) && masterRecordChange.getMasterAgentId().equals(""))
			FacesUtils.addErrorMessage("masterRecordChangeTaxNumber" ,errorUtil.getMessage("invalid_ssn"));
			
		if(masterRecordChange.getSexCode().equals("E")&& masterRecordChange.getCorptaxnum().equals(""))
			FacesUtils.addErrorMessage("masterRecordChangeCorptaxnum" ,errorUtil.getMessage("invalid_tax_id"));
		
		if(masterRecordChange.getBirthDate()!= null){
			if(masterRecordChange.getBirthDate().after( new Date()))
				FacesUtils.addErrorMessage("masterRecordChangeBirthDate" ,errorUtil.getMessage("invalid_dob"));
		}
		
		return FacesUtils.hasErrorMessages();
	}
	
	private void preSubmitHookMasterRecordChange() throws BusinessException {
		masterRecordChange.setCompanyCode(getUserContext().getCompanyCode());
		if(!masterRecordChange.getNationalProdNo().equals("")){
			Long nationalProducerNumber = new Long(masterRecordChange.getNationalProdNo());
			if(nationalProducerNumber.equals(new Long(0)))
				masterRecordChange.setNationalProdNo("");
		}
		
		masterRecordChange.setLastChgOperator(getUserContext().getUserId());
		masterRecordChange.setLastChangeDate(new Date());
	}

	private void preSubmitHookMultiAddress() throws BusinessObjectException {
		addressDetail.setAddressTypeR(getAddressType());
		addressDetail.setPhysicalRefer(getPhysicalRefer());
// SHK
		if (getDoNotMail()) {
			addressDetail.setDoNotMail("Y");
		} else {
			addressDetail.setDoNotMail(" ");
		}
// SHK
		
		if(getPhysicalRefer().equalsIgnoreCase("P")){
			addressDetail.setAddressLine1(getAddressLine1());
			addressDetail.setAddressLine2(getAddressLine2());
			addressDetail.setAddressLine3(getAddressLine3());
			addressDetail.setAddressLine4(getAddressLine4());
			addressDetail.setCityCode(getCityCode());
			addressDetail.setStateCode(getStateCode());
			addressDetail.setCountryCode(getCountryCode());
			addressDetail.setZipPostalCode(getZipPrefix() + ((getZipSuffix()!=null)?getZipSuffix():""));
			addressDetail.setReferAddressId("");
			addressDetail.setReferAddressType(0L);
			addressDetail.setReferRecordTypeR("");
			addressDetail.setReferRecordType(0L);
		}
		else{
			addressDetail.setAddressLine1("");
			addressDetail.setAddressLine2("");
			addressDetail.setAddressLine3("");
			addressDetail.setAddressLine4("");
			addressDetail.setCityCode("");
			addressDetail.setStateCode("");
			addressDetail.setCountryCode("");
			addressDetail.setZipPostalCode("");
		}
	}
	
	/**
	 * Invoke the business service to perform the update.
	 * @return The JSF navigation ID to forward to.  Returns 'failure' on 
	 * error, and 'success' on success.
	 */
	private boolean updateMasterRecordChange() {
		// delegate to business service for update processing
 		try {
 			ServiceParam param = buildServiceParam();
 			
			((ProducerDemographicsService)getBean("produderDemographicsService")).update(param, masterRecordChange);

			// transaction processed successfully
			//setSuccessful(true);
			setFieldChangeInd(false);
	
	 		FacesUtils.addInfoMessage(baseErrorUtil.getMessage("transaction_successful"));
	 	} catch (BusinessException e) {
			if(e.getMessage().contains("ERROR NOT DEFINED IN BIZ RULES"))
	 			FacesUtils.addErrorMessage(errorUtil.getMessage("C224"));
            else
	 		   	FacesUtils.addErrorMessage(e.getMessage());
	 		saveMessages();
	 		return false;
		} catch (Exception e) {
			e.printStackTrace();
			
	 		FacesUtils.addErrorMessage(baseErrorUtil.getMessage("transaction_error", e.getMessage()));
            saveMessages();
			return false;
		}
 		
		return true;
	}
	
	/**
	 * Invoke the business service to perform the add.
	 * @return The JSF navigation ID to forward to.  Returns 'ERROR' on 
	 * error, and 'SUCCESS' on success.
	 */
	private boolean addMultiAddress() {
		// delegate to business service for add processing
		try {
			ServiceParam param = buildServiceParam();
			((AddressTemplateMaintenanceService)getService("addressTemplateMaintenanceService")).add(param, addressDetail);
			// transaction processed successfully
			//setSuccessful(true);
			setFieldChangeInd(false);
			FacesUtils.addInfoMessage(baseErrorUtil.getMessage("transaction_successful"));
		} catch (BusinessException e) {
			e.printStackTrace();
			FacesUtils.addErrorMessages(e);
			saveMessages();
			return false;
		} catch (Exception e) {
			e.printStackTrace();
			FacesUtils.addErrorMessage(baseErrorUtil.getMessage("transaction_error", e.getMessage()));
			saveMessages();
			return false;
		}
		return true;
	}

	/**
	 * Invoke the business service to perform the update.
	 * @return The JSF navigation ID to forward to.  Returns 'ERROR' on 
	 * error, and 'SUCCESS' on success.
	 */
	private boolean updateMultiAddress() {
		// delegate to business service for update processing
		try {
			ServiceParam param = buildServiceParam();
			((AddressTemplateMaintenanceService)getService("addressTemplateMaintenanceService")).update(param, addressDetail);
			// transaction processed successfully
			//setSuccessful(true);
			setFieldChangeInd(false);
			FacesUtils.addInfoMessage(baseErrorUtil.getMessage("transaction_successful"));
		} catch (BusinessException e) {
			e.printStackTrace();
			FacesUtils.addErrorMessages(e);
			saveMessages();
			return false;
		} catch (Exception e) {
			e.printStackTrace();
			FacesUtils.addErrorMessage(baseErrorUtil.getMessage("transaction_error", e.getMessage()));
			saveMessages();
			return false;
		}
		return true;
	}

	/**
	 * Invoke the business service to perform the delete.
	 * @return The JSF navigation ID to forward to.  Returns 'ERROR' on 
	 * error, and 'SUCCESS' on success.
	 */
	private boolean deleteMultiAddress() {
		// delegate to business service for delete processing
		try {
			ServiceParam param = buildServiceParam();
			((AddressTemplateMaintenanceService)getService("addressTemplateMaintenanceService")).delete(param, addressDetail);
			// transaction processed successfully
			//setSuccessful(true);
			setFieldChangeInd(false);
			FacesUtils.addInfoMessage(baseErrorUtil.getMessage("transaction_successful"));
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
		return true;
	}
	
	private boolean isSubmitRenderedMasterRecordChange() {			
		return true; 		
	}
	
	/**
	 * Reset the page to its initial state
	 */
	public String processCancel(){
		return "DEMOGRAPHICS";
	}

}
