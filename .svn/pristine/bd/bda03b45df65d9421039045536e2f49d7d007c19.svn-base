package com.csc.fsg.life.webapp.pplus.organization;

import java.util.Calendar;
import java.util.logging.Logger;

import javax.faces.context.FacesContext;

import com.csc.fsg.life.biz.bo.BusinessObjectException;
import com.csc.fsg.life.biz.exception.BusinessException;
import com.csc.fsg.life.biz.service.ServiceParam;
import com.csc.fsg.life.dao.dataaccessor.DAOUtils;
import com.csc.fsg.life.pplus.arch.bo.InquiryRequest;
import com.csc.fsg.life.pplus.arch.bo.RtrxModel;
import com.csc.fsg.life.pplus.arch.service.PolicyProducerChangeService;
import com.csc.fsg.life.pplus.context.PPlusUserContext;
import com.csc.fsg.life.pplus.office.bo.MassSupProdChange;
import com.csc.fsg.life.pplus.producer.bo.AgentName;
import com.csc.fsg.life.webapp.util.FacesErrorUtil;
import com.csc.fsg.life.webapp.util.FacesUtils;


public class MassSuperiorProducerChangeCustomBackingBean extends
MassSuperiorProducerChangeBackingBean {
	
	private static final Logger log = Logger.getLogger(MassSuperiorProducerChangeCustomBackingBean.class.getName());

	private String companyCode;
	private FacesErrorUtil errorUtil = null;
	private Object pendingEventTrxObject;
	private Object errorEventTrxObject;
	
	public Object getPendingEventTrxObject() { return pendingEventTrxObject; }
	public Object getErrorEventTrxObject() { return errorEventTrxObject; }
	
	public void setPendingEventTrxObject(Object trxObj) { pendingEventTrxObject = trxObj; }
	public void setErrorEventTrxObject(Object trxObj) { errorEventTrxObject = trxObj; }

	/**
	 * Constructor
	 */
	public MassSuperiorProducerChangeCustomBackingBean() {
		errorUtil = new FacesErrorUtil("com.csc.fsg.life.webapp.pplus.organization.MassSuperiorProducerChangeCustom");
	}

	/**
	 * Initialization block
	 */
	public void init() throws BusinessException{

		if(isInitialized())
			return;

		/**
		 * To avoid rendering of unwanted Summary Bar, clear context
		 */
		((PPlusUserContext)getUserContext()).clearContext();	
		super.init();
		if(getPendingEventTrxObject() != null || getErrorEventTrxObject() != null)
		{
			if(getErrorEventTrxObject() != null)
				massSupProdChange = (MassSupProdChange) getErrorEventTrxObject();
			else
				massSupProdChange = (MassSupProdChange)getPendingEventTrxObject();
			companyCode = massSupProdChange.getCompanyCode();
			doConversions();
			setOperation("UPDATE");
		}else{
			companyCode = getUserContext().getCompanyCode();
			loadDefaultValues();
			setOperation("ADD");
		}
	}

	/**
	 * Does the necessary conversion process at startup
	 * @throws BusinessObjectException
	 */
	private void doConversions() throws BusinessObjectException {

		if(massSupProdChange.getMassSupProdChangeHeaderInfo().getReversalCode().equalsIgnoreCase("R")){
			setReversalCode(true);
		}else{
			setReversalCode(false);
		}

		setOldSuperiorName(getAgentName(massSupProdChange.getMassSupProdChangeTransactionInformation().getOldSuperiorId()));
		setNewSuperiorName(getAgentName(massSupProdChange.getMassSupProdChangeTransactionInformation().getNewSuperiorId()));
	}

	/**
	 * Returns Agent name for a given agent ID
	 * @param agnt
	 * @return
	 * @throws BusinessObjectException
	 */
	private String getAgentName(String agnt) throws BusinessObjectException{
		String name = "";
		ServiceParam param = buildServiceParam();
		InquiryRequest inquiryRequest = (InquiryRequest)getBean("inquiryRequest");
		inquiryRequest.init(getUserContext());
		inquiryRequest.setCompanyCode(companyCode);
		inquiryRequest.setAgentId(agnt);
		AgentName agentName = null;
		try{
			agentName = (AgentName)((PolicyProducerChangeService)getService("policyProducerChangeService")).inquireAgentName(param, inquiryRequest);
		}catch(Exception e){
			FacesUtils.addErrorMessage(agnt + " " + e.getMessage());
		}
		if(agentName!=null){
			if(agentName.getSexCode().equalsIgnoreCase("E")){
				name = agentName.getCorporateName();
			}else{
				name = (agentName.getNamePrefix()!=null?agentName.getNamePrefix()+" ":("")) + (agentName.getFirstName()!=null?agentName.getFirstName()+" ":("")) + (agentName.getLastName()!=null?agentName.getLastName()+" ":("")) + (agentName.getNameSuffix()!=null?agentName.getNameSuffix()+" ":(""));
			}
		}else{
			name = "";
		}
		return name;
	}

	/**
	 * Fills the BO with the default values
	 * @throws BusinessObjectException
	 */
	private void loadDefaultValues() throws BusinessObjectException {
		if(massSupProdChange==null){
			massSupProdChange=(MassSupProdChange)getBean("massSupProdChange");
			massSupProdChange.init(getUserContext());
		}
		massSupProdChange.getMassSupProdChangeTransactionInformation().setReplacementInd("R");
		massSupProdChange.setCompanyCode(companyCode);
		massSupProdChange.setTrxCode("CSM");
		massSupProdChange.setAgentId(null);
	}

	/**
	 * Verify Button Click Event
	 * @throws BusinessObjectException
	 */
	public void processVerify() throws BusinessObjectException{

		if(validateIds()){
			setOldSuperiorName(getAgentName(massSupProdChange.getMassSupProdChangeTransactionInformation().getOldSuperiorId()));
			setNewSuperiorName(getAgentName(massSupProdChange.getMassSupProdChangeTransactionInformation().getNewSuperiorId()));
		}
		FacesContext.getCurrentInstance().getApplication().getNavigationHandler().handleNavigation(FacesContext.getCurrentInstance(),null,"MassSuperiorProducerChange");
		FacesContext.getCurrentInstance().renderResponse();
	}

	/**
	 * Validates the data required for Verify Button click event processing
	 * @return boolean
	 * @throws BusinessObjectException 
	 */
	private boolean validateIds() throws BusinessObjectException {

		boolean isDataCorrect = true;
		if(massSupProdChange.getMassSupProdChangeTransactionInformation().getOldSuperiorId()==null || massSupProdChange.getMassSupProdChangeTransactionInformation().getOldSuperiorId().trim().equals("")){
			FacesUtils.addErrorMessage("massSupProdChangeMassSupProdChangeTransactionInformationOldSuperiorId", errorUtil.getMessage("C064"));
			isDataCorrect = false;
		}else if(getAgentName(massSupProdChange.getMassSupProdChangeTransactionInformation().getOldSuperiorId()).equalsIgnoreCase("")){
			FacesUtils.addErrorMessage("massSupProdChangeMassSupProdChangeTransactionInformationOldSuperiorId", errorUtil.getMessage("C064"));
			isDataCorrect = false;
		}
		
		
		if(massSupProdChange.getMassSupProdChangeTransactionInformation().getNewSuperiorId()==null || massSupProdChange.getMassSupProdChangeTransactionInformation().getNewSuperiorId().trim().equals("")){
			FacesUtils.addErrorMessage("massSupProdChangeMassSupProdChangeTransactionInformationNewSuperiorId", errorUtil.getMessage("C064"));
			isDataCorrect = false;
		}else if(getAgentName(massSupProdChange.getMassSupProdChangeTransactionInformation().getNewSuperiorId()).equalsIgnoreCase("")){
			FacesUtils.addErrorMessage("massSupProdChangeMassSupProdChangeTransactionInformationNewSuperiorId", errorUtil.getMessage("C064"));
			isDataCorrect = false;
		}

		return isDataCorrect;
	}

	/**
	 * Cancel button click event
	 * @return
	 */
	public String processCancel()
	{
		if(super.isInitialized())
		{
			FacesUtils.resetManagedBean("MassSuperiorProducerChangeBackingBean");
		}
		return "MassSuperiorProducerChange";
	}


	/**
	 * Method called to process the Submit button click event
	 * @return 
	 * @throws BusinessException 
	 */
	public String processSubmit(){
		String	result = null;
		try {
			preSubmitHook();
			if(!validate()){
				return "ERROR";
			}
		} catch (BusinessObjectException e) {
			FacesUtils.addErrorMessage(e.getMessage());
			e.printStackTrace();
			return "ERROR";
		}
		
		if(operation.equalsIgnoreCase("ADD"))
		{
			result = add();
		}else{
			result = update();
			/*ITSR- 33937; AR 160694 changes start*/
			String userName = "UNKNOWN";
	        try {
	            userName = getUserContext().getUserId().toUpperCase();
	            log.info("User Name in MassSuperiorProducerChangeCustomBackingBean - preSubmitHook(): "+ userName);
	       
	       
			 RtrxModel rtrxModel = (RtrxModel)getBean("rtrxModel");
				rtrxModel.setCompanyCd(massSupProdChange.getCompanyCode());
				rtrxModel.setPolicyNum(DAOUtils.getJustifiedString(massSupProdChange.getPolicyNumber(), 15));
				rtrxModel.setAgentId(DAOUtils.getJustifiedString(massSupProdChange.getAgentId().trim(), 10));
				rtrxModel.setAgentProfile(massSupProdChange.getAgentProfile());
				rtrxModel.setTrxCd(massSupProdChange.getTrxCode());
				rtrxModel.setEffDtR(massSupProdChange.getOrigEffectiveDate());
				if (massSupProdChange.getOrigEffectiveDate() == null) {
					Calendar nullDate = Calendar.getInstance();
					nullDate.set(Calendar.YEAR, 1);
					nullDate.set(Calendar.MONTH, 0);
					nullDate.set(Calendar.DAY_OF_MONTH, 1);
					rtrxModel.setEffDtR(nullDate.getTime());
				}
				rtrxModel.setDtProcessed(massSupProdChange.getDateProcessed().intValue());
				
				long millis = System.currentTimeMillis();
				Calendar c = Calendar.getInstance();
				c.setTimeInMillis(millis);	
				int hours = c.get(Calendar.HOUR_OF_DAY);
				int minutes = c.get(Calendar.MINUTE);
				int seconds = c.get(Calendar.SECOND);
				
				String min = String.valueOf(minutes);
				String sec = String.valueOf(seconds);
				if(minutes < 10)
					min = "0" + String.valueOf(minutes);
				if(seconds < 10)
					sec = "0" + String.valueOf(seconds);
					 
				String time = String.valueOf(hours)+ min + sec + "9";
				log.info("time:::"+Integer.parseInt(time));
				
				rtrxModel.setTimeProcessed(Integer.parseInt(time));
				rtrxModel.setErrArea(massSupProdChange.getMassSupProdChangeErrorCode().get(0).getErrorCode());
				rtrxModel.setGroupProcessInd(massSupProdChange.getGroupProcessIndicator());
				rtrxModel.setOriginatorCd(userName);
				rtrxModel.setOnlineDelRevInd(massSupProdChange.getActionInd());
				
				
				getMassSuperiorProducerChangeService().updateTrxFromRtrx(rtrxModel, getUserContext());
				
				log.info("Originator_CD Value in DB updated MassSuperiorProducerChangeCustomBackingBean - processSubmit : "+ userName);
	        }
	        catch (Exception e) {
	            e.printStackTrace();
	        }
			/*ITSR- 33937; AR 160694 changes end*/
		}
		
		if(result.equalsIgnoreCase("success")){
			FacesUtils.resetManagedBean("MassSuperiorProducerChangeBackingBean");	
		}
		return result;
	}

	/**
	 * Validates the data before final submission
	 * @return
	 * @throws BusinessObjectException 
	 */
	private boolean validate() throws BusinessObjectException {
		boolean isDataCorrect = true;

		if(massSupProdChange.getEffectiveDate()==null){
			FacesUtils.addErrorMessage("massSupProdChangeEffectiveDate", errorUtil.getMessage("A002"));
			isDataCorrect = false;
		}
		if(massSupProdChange.getMassSupProdChangeHeaderInfo().getReversalCode().equalsIgnoreCase("R")){
			if(massSupProdChange.getMassSupProdChangeHeaderInfo().getProcessDate()==null){
				FacesUtils.addErrorMessage("massSupProdChangeMassSupProdChangeHeaderInfoProcessDate", errorUtil.getMessage("A002"));
				isDataCorrect = false;
			}
		}
		if(!validateIds()){
			isDataCorrect = false;
		}
		if(massSupProdChange.getMassSupProdChangeTransactionInformation().getOldSuperiorProfile()==null || massSupProdChange.getMassSupProdChangeTransactionInformation().getOldSuperiorProfile().trim().equals("")){
			FacesUtils.addErrorMessage("massSupProdChangeMassSupProdChangeTransactionInformationOldSuperiorProfile", errorUtil.getMessage("C064"));
			isDataCorrect = false;
		}
		if(massSupProdChange.getMassSupProdChangeTransactionInformation().getNewSuperiorProfile()==null || massSupProdChange.getMassSupProdChangeTransactionInformation().getNewSuperiorProfile().trim().equals("")){
			FacesUtils.addErrorMessage("massSupProdChangeMassSupProdChangeTransactionInformationNewSuperiorProfile", errorUtil.getMessage("C064"));
			isDataCorrect = false;
		}

		if(massSupProdChange.getMassSupProdChangeTransactionInformation().getNewSuperiorId()!=null && massSupProdChange.getMassSupProdChangeTransactionInformation().getNewSuperiorProfile()!=null){

			if(massSupProdChange.getMassSupProdChangeTransactionInformation().getNewSuperiorId().equalsIgnoreCase(massSupProdChange.getMassSupProdChangeTransactionInformation().getOldSuperiorId()) && massSupProdChange.getMassSupProdChangeTransactionInformation().getNewSuperiorProfile().equalsIgnoreCase(massSupProdChange.getMassSupProdChangeTransactionInformation().getOldSuperiorProfile())){
				FacesUtils.addErrorMessage(errorUtil.getMessage("C333"));
				isDataCorrect = false;
			}
		}

		return isDataCorrect;
	}

	/**
	 * Some conversions and processing before final Submission
	 * @throws BusinessObjectException
	 */
	private void preSubmitHook() throws BusinessObjectException{
		if(getReversalCode()){
			massSupProdChange.getMassSupProdChangeHeaderInfo().setReversalCode("R");
		}else{
			massSupProdChange.getMassSupProdChangeHeaderInfo().setReversalCode("");
		}

		massSupProdChange.getMassSupProdChangeTransactionInformation().setOldSuperiorId(DAOUtils.getJustifiedString(massSupProdChange.getMassSupProdChangeTransactionInformation().getOldSuperiorId(),10));
		massSupProdChange.getMassSupProdChangeTransactionInformation().setNewSuperiorId(DAOUtils.getJustifiedString(massSupProdChange.getMassSupProdChangeTransactionInformation().getNewSuperiorId(),10));

		if(operation.equalsIgnoreCase("ADD")){
			massSupProdChange.setActionInd("A");
		}else{
			massSupProdChange.setActionInd("R");
		}
	}


	/**
	 * Method called to process the Delete button click event
	 * @return 
	 * @throws BusinessException 
	 */
	public String processDelete(){
		try {
			ServiceParam param = buildServiceParam();
			
			if(getPendingEventTrxObject() != null)
				massSupProdChange = (MassSupProdChange) getPendingEventTrxObject();

			massSupProdChange.setActionInd("D");
			getMassSuperiorProducerChangeService().update(param, massSupProdChange);

			// transaction processed successfully
			setSuccessful(true);
			setFieldChangeInd(false);

			FacesUtils.addInfoMessage(baseErrorUtil.getMessage("deletion_pending"));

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

		return "MassSuperiorProducerChange";
	}
}
