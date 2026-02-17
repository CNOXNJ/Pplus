package com.csc.fsg.life.webapp.pplus.template;

import java.util.Date;

import com.csc.fsg.life.biz.copyobject.CopyObjectException;
import com.csc.fsg.life.biz.exception.BusinessException;
import com.csc.fsg.life.biz.service.ServiceParam;
import com.csc.fsg.life.dao.dataaccessor.DAOUtils;
import com.csc.fsg.life.pplus.arch.bo.InquiryRequest;
import com.csc.fsg.life.pplus.arch.service.AddressTemplateMaintenanceService;
import com.csc.fsg.life.pplus.context.PPlusUserContext;
import com.csc.fsg.life.pplus.producer.bo.AddressDetail;
import com.csc.fsg.life.pplus.producer.bo.AgentTemplate;
import com.csc.fsg.life.webapp.util.FacesErrorUtil;
import com.csc.fsg.life.webapp.util.FacesUtils;

/**
 * Basic backing bean for the AddressTemplateMaintenance event.
 */
public class AddressTemplateMaintenanceCustomBackingBean 
    extends AddressTemplateMaintenanceBackingBean 
    
{
	private AgentTemplate agentTemplate;
	private FacesErrorUtil errorUtil = null;
	
	/**
	 * Default constructor.
	 */
	public AddressTemplateMaintenanceCustomBackingBean()
	{
		errorUtil = new FacesErrorUtil("com.csc.fsg.life.webapp.pplus.template.AddressTemplateMaintenanceCustom");
	}

	public AgentTemplate getAgentTemplate() { return agentTemplate; }
	public void AgentTemplate(AgentTemplate value) { agentTemplate = value; }	

	/**
	 * Lifecycle method used to initialize any beans prior to page load.
	 * @throws BusinessException If there is an exception during initialization.
	 */
	public void init() throws BusinessException
	{
		if (isInitialized())
			return;
		
		super.init();
		PPlusUserContext pplusContext = (PPlusUserContext) getUserContext() ;
		agentTemplate = pplusContext.getCurrentAgentTemplate();
		if(!FacesUtils.hasErrorMessages()){
			if(fetchAndSetAddressDetail().equalsIgnoreCase("failure"))
			{
				addressDetail = (AddressDetail)getBean("addressDetail");
			}
		}
		
	}

	private String fetchAndSetAddressDetail()throws CopyObjectException, BusinessException
	{
		ServiceParam param = buildServiceParam();

		InquiryRequest inquiryRequest = (InquiryRequest)getBean("inquiryRequest");
		inquiryRequest.setCompanyCode(agentTemplate.getCompanyCode());
		inquiryRequest.setAddressId(DAOUtils.getJustifiedString(agentTemplate.getAgentId(), 10));
		inquiryRequest.setAddressType(new Long("01"));
		inquiryRequest.setAddressRecordType(new Long("01"));
		
		try {
			addressDetail = (AddressDetail)getAddressTemplateMaintenanceService().inquire(param, inquiryRequest);
			if(addressDetail!=null){
				if(addressDetail.getZipPostalCode().length()>5){
					setZipSuffix(addressDetail.getZipPostalCode().substring(5));
					addressDetail.setZipPostalCode(addressDetail.getZipPostalCode().substring(0, 5));
				}
			}
		} catch (BusinessException e) {
			// e.printStackTrace();
			FacesUtils.addErrorMessages(e);
			return "failure" ;
		} catch (Exception e) {
			// e.printStackTrace();
			String message = "Error ocurred while processing: "
					+ e.getMessage();
			FacesUtils.addInfoMessage(message);
			return "failure" ;
		}
		
		return "success" ;
		
	}
	
	public String processSubmit()
	{
		// delegate to business service for update processing
		try {
			if(validate().equalsIgnoreCase("success")){
				ServiceParam param = buildServiceParam();
				addressDetail.setLastChgDate(new Date(System.currentTimeMillis()));
				addressDetail.setLastChgOperator(getUserContext().getUserId());
				if(getZipSuffix()!=null && !getZipSuffix().trim().equalsIgnoreCase("")){
					addressDetail.setZipPostalCode(addressDetail.getZipPostalCode().concat(getZipSuffix()));
				}
				getAddressTemplateMaintenanceService().update(param, addressDetail);
				
				FacesUtils.resetManagedBean("AddressTemplateMaintenanceBackingBean");

				// transaction processed successfully
				setSuccessful(true);
				setFieldChangeInd(false);

				FacesUtils.addInfoMessage(baseErrorUtil
						.getMessage("transaction_successful"));
			}
			
		} catch (BusinessException e) {
			FacesUtils.addErrorMessages(e);
			saveMessages();
			return "TEMPLATE_MAINT_ADDRESS";
		} catch (Exception e) {
			e.printStackTrace();

			FacesUtils.addErrorMessage(baseErrorUtil.getMessage(
					"transaction_error", e.getMessage()));
			saveMessages();
			return "TEMPLATE_MAINT_ADDRESS";
		}

		return "TEMPLATE_MAINT_ADDRESS";
	}
	
	public String validate(){
		if(addressDetail.getZipPostalCode()!=null){
			if(addressDetail.getZipPostalCode().trim().equalsIgnoreCase("") || addressDetail.getZipPostalCode().trim().length()!=5 ){
				FacesUtils.addErrorMessage("addressDetailZipPostalCode",errorUtil.getMessage("invalid_Zip_Code"));
			}
		}
		if (FacesUtils.hasErrorMessages())
			return "failure";

	    return "success";
	}
}