package com.csc.fsg.life.webapp.pplus.organization;

import org.springframework.dao.DataAccessException;

import com.csc.fsg.life.biz.exception.BusinessException;
import com.csc.fsg.life.biz.service.ServiceParam;
import com.csc.fsg.life.pplus.arch.bo.Agency;
import com.csc.fsg.life.pplus.arch.service.ClassicSearchService;
import com.csc.fsg.life.pplus.context.PPlusUserContext;
import com.csc.fsg.life.webapp.pplus.common.PPlusSessionData;
import com.csc.fsg.life.webapp.util.FacesErrorUtil;
import com.csc.fsg.life.webapp.util.FacesUtils;

public class OfficeAddInitCustomBackingBean extends OfficeAddInitBackingBean{
	
	private FacesErrorUtil errorUtil = null;
	/**
	 * Default constructor.
	 */
	public OfficeAddInitCustomBackingBean()
	{
		errorUtil = new FacesErrorUtil("com.csc.fsg.life.webapp.pplus.organization.OfficeAddInitCustom");
	}
	public void init() throws BusinessException{
		
		if(isInitialized())
			return;

		/**
		 * To avoid rendering of unwanted Summary Bar, clear context
		 */
		((PPlusUserContext)getUserContext()).clearContext();		
		super.init();
		
		agency = (Agency)getBean("agency");
		agency.init(getUserContext());
		agency.setCompanyCode(getUserContext().getCompanyCode());
	}

	/**
	 * Process the agencyId entered and if valid, 
	 * Move to officeAdd.
	 * @return
	 * 	<code>"OFFICEADD"</code> Move to Office Add;
	 * 	<code>"failure"</code> Display Errors on the same page
	 */
 	public String processEnter(){
 		
		if(!validate())
			return "failure";

		// Set Type Of Search info of the application
		((PPlusUserContext)getUserContext()).setTypeOfSearch("OFFICEADD");
		PPlusSessionData sessionData = (PPlusSessionData)getSessionData();
		sessionData.initAgency(agency);
		((PPlusUserContext)getUserContext()).setMode(PPlusUserContext.MODE_OFFICE_ADD);
		
		return "OFFICEADD";
 	}
 	
	/**
	 * Private method to validate fields
	 * @return
	 * 		<code>true</code> if data entered is valid;
	 * 		<code>false</code>	if data entered is invalid
	 */
	private boolean validate() {
		if(agency.getCompanyCode().trim().equalsIgnoreCase(""))
			FacesUtils.addErrorMessage("agencyCompanyCode", errorUtil.getMessage("no_company_code"));
		if(agency.getAgencyNumber()==null || agency.getAgencyNumber().trim().equalsIgnoreCase(""))
			FacesUtils.addErrorMessage("agencyAgencyNumber", errorUtil.getMessage("no_off_id"));
		
		return validateAgencyId();
	}
	
	/**
	 * Validate if Office Id already exists or not
	 * @return
	 * 		<code>true</code> if Office Id does not exist;
	 * 		<code>false</code>	if Office Id exists
	 */
	private boolean validateAgencyId() {
		
		if(FacesUtils.hasErrorMessages())
			return false;
		else{
			ClassicSearchService service = (ClassicSearchService)getService("classicSearchService");
			ServiceParam param = buildServiceParam();

			try {
				if(service.findOfficeAgency(param, agency)!=null){
					FacesUtils.addErrorMessage("agencyAgencyNumber", errorUtil.getMessage("off_id_exists"));
					return false;
				}
			} catch (DataAccessException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
		}
		return true;
	}
	
	/**
	 * Reset the page to its initial state
	 * @return
	 */
	public String processCancel()
	{
		FacesUtils.resetManagedBean("OfficeAddInitBackingBean");
		return "OFFICEADDINIT";
	}
}