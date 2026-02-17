package com.csc.fsg.life.webapp.pplus.policy;


import java.util.logging.Logger;
import java.util.Calendar;
import java.util.Date;

import com.csc.fsg.life.biz.bo.BusinessObjectException;
import com.csc.fsg.life.biz.exception.BusinessException;
import com.csc.fsg.life.biz.service.ServiceParam;
import com.csc.fsg.life.dao.dataaccessor.DAOUtils;
import com.csc.fsg.life.pplus.context.PPlusUserContext;
import com.csc.fsg.life.pplus.policy.bo.PolicyCommission;
import com.csc.fsg.life.pplus.policy.bo.RepositionTrx;
import com.csc.fsg.life.webapp.util.FacesErrorUtil;
import com.csc.fsg.life.webapp.util.FacesUtils;
import com.csc.fsg.life.pplus.arch.bo.RtrxModel;

public class PolicyRepositionCustomBackingBean extends PolicyRepositionBackingBean{
	
	private static final Logger log = Logger.getLogger(PolicyRepositionCustomBackingBean.class.getName());
		
	String cpyCde; 
	String polNum;
	
	private FacesErrorUtil errorUtil = null;
	/**
	 * Default constructor.
	 */
	public PolicyRepositionCustomBackingBean()
	{
		errorUtil = new FacesErrorUtil("com.csc.fsg.life.webapp.pplus.policy.PolicyRepositionCustom");
	}
	
	private PolicyProducerBackingBean policyProducerBackingBean ;
	public PolicyProducerBackingBean getPolicyProducerBackingBean() { return policyProducerBackingBean; }
	public void setPolicyProducerBackingBean(PolicyProducerBackingBean policyProdBackingBean) { policyProducerBackingBean = policyProdBackingBean; }

	private Object pendingEventTrxObject;
	private Object errorEventTrxObject;
	
	public Object getPendingEventTrxObject() { return pendingEventTrxObject; }
	public Object getErrorEventTrxObject() { return errorEventTrxObject; }
	
	public void setPendingEventTrxObject(Object trxObj) { pendingEventTrxObject = trxObj; }
	public void setErrorEventTrxObject(Object trxObj) { errorEventTrxObject = trxObj; }
	
		
		
	public void init() throws BusinessException
	{
		// Call framework first.
		super.init();
		
		PPlusUserContext context = (PPlusUserContext)getUserContext();
		PolicyCommission p = context.getCurrentPolicy();
		
		cpyCde = p.getCompanyCode();
		polNum = p.getPolicyNumber();
		
		if(getPendingEventTrxObject() != null || getErrorEventTrxObject() != null)
		{
				if(getErrorEventTrxObject() != null)
					repositionTrx = (RepositionTrx) getErrorEventTrxObject();
				else
					repositionTrx = (RepositionTrx) getPendingEventTrxObject();
				operation = "DELETE/UPDATE" ;
		}
		else if(operation == null)
		{
				repositionTrx = (RepositionTrx)getBean("repositionTrx");
				repositionTrx.init(getUserContext());
				
				operation = "ADD" ;
		}
		
	}
	
	private String validate() throws BusinessObjectException {

		if(repositionTrx.getEffectiveDate()==null){
				FacesUtils.addErrorMessage("repositionTrxEffectiveDate" , errorUtil.getMessage("no_eff_dte"));
				return "failure";
			}

		if(repositionTrx.getRepositionTrxTransactionInformation().getProcessDate()==null){
			FacesUtils.addErrorMessage("repositionTrxRepositionTrxTransactionInformationProcessDate", errorUtil.getMessage("no_process_eff_dte"));
				return "failure";
			}

		if(getRestrictionCode()==null){
				FacesUtils.addErrorMessage("restrictionCode", errorUtil.getMessage("invalid_rest_code"));
				return "failure";
			}
		
		if(getRestrictionCode().equalsIgnoreCase("X")){
			FacesUtils.addErrorMessage("restrictionCode", errorUtil.getMessage("sys_gen_rest_cde_entered"));
			return "failure";
		}		
		return "success";
	}

	public String processSubmit()
	{
	String result;	
	// delegate to business service for add processing
	try {
		result = validate();
		if(result.equalsIgnoreCase("success")){
			ServiceParam param = buildServiceParam();
 			preSubmitHook(repositionTrx);
 			
 			if(operation.equalsIgnoreCase("DELETE/UPDATE"))
 			{
 				getPolicyRepositionService().update(param, repositionTrx);
 				
 				/*ITSR- 33937; AR 160694 changes start*/
				RtrxModel rtrxModel = (RtrxModel)getBean("rtrxModel");
				rtrxModel.setCompanyCd(repositionTrx.getCompanyCode());
				rtrxModel.setPolicyNum(DAOUtils.getJustifiedString(repositionTrx.getPolicyNumber(), 15));
				rtrxModel.setAgentId(DAOUtils.getJustifiedString(repositionTrx.getAgentId().trim(), 10));
				rtrxModel.setAgentProfile(repositionTrx.getAgentProfile());
				rtrxModel.setTrxCd(repositionTrx.getTrxCode());
				rtrxModel.setEffDtR(repositionTrx.getEffectiveDate());
				if (repositionTrx.getEffectiveDate() == null) {
					Calendar nullDate = Calendar.getInstance();
					nullDate.set(Calendar.YEAR, 1);
					nullDate.set(Calendar.MONTH, 0);
					nullDate.set(Calendar.DAY_OF_MONTH, 1);
					rtrxModel.setEffDtR(nullDate.getTime());
				}
				rtrxModel.setDtProcessed(repositionTrx.getDateProcessed().intValue());
				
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
				rtrxModel.setErrArea(repositionTrx.getRepositionTrxErrorCode().get(0).getErrorCode());
				rtrxModel.setCovSeqNo(repositionTrx.getCoverageSequenceNo());
				rtrxModel.setTrxAmt(repositionTrx.getTrxAmount());
				rtrxModel.setGroupProcessInd(repositionTrx.getGroupProcessIndicator());
				
				String userName = "UNKNOWN";
		        try {
		            userName = getUserContext().getUserId().toUpperCase();
		            log.info("User Name in PolicyAdvancesCustomBackingBean - processSubmit(): "+ userName);
		        }
		        catch (Exception e) {
		            e.printStackTrace();
		        }
		        rtrxModel.setOriginatorCd(userName);
				rtrxModel.setOnlineDelRevInd(repositionTrx.getActionInd());
				
				getPolicyRepositionService().updateTrxFromRtrx(rtrxModel, getUserContext());
				
				log.info("Originator_CD Value in DB updated PolicyRepositionCustomBackingBean - processSubmit() : "+ userName);
			/*ITSR- 33937; AR 160694 changes end*/
 				
				((PPlusUserContext)getUserContext()).setRepositionFromPending_ErrorEvent(false);
 				FacesUtils.resetManagedBean("PolicyRepositionBackingBean");
 			}
 			else if(operation.equalsIgnoreCase("ADD"))
 				getPolicyRepositionService().add(param, repositionTrx);
 			
 			setFieldChangeInd(false);
			FacesUtils.addInfoMessage(baseErrorUtil.getMessage("transaction_successful"));
		}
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
	
	public String processDelete()
	{
	// delegate to business service for add processing
	try {
		ServiceParam param = buildServiceParam();
		if(getPendingEventTrxObject() != null)
			repositionTrx = (RepositionTrx)getPendingEventTrxObject();
		
		repositionTrx.setActionInd("D");
		
		getPolicyRepositionService().update(param, repositionTrx);
		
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
	if(getErrorEventTrxObject() != null)
		return "ErrorEvents";
	
	return "REPOSITION";
	}
	
	private void preSubmitHook(RepositionTrx repositionTrx)
	{
		try{
			if(operation.equalsIgnoreCase("ADD"))
			{
				repositionTrx.setCompanyCode(cpyCde);
				repositionTrx.setPolicyNumber(DAOUtils.getJustifiedString(polNum.trim(), 15));
				repositionTrx.setTrxCode("CPR");
				repositionTrx.setReversalCode("");
				repositionTrx.setActionInd("A");
			}
			else if(operation.equalsIgnoreCase("DELETE/UPDATE")){
				repositionTrx.setActionInd("R");
			/*ITSR- 33937; AR 160694 changes start*/
				String userName = "UNKNOWN";
		        try {
		            userName = getUserContext().getUserId().toUpperCase();
		            log.info("User Name in PolicyRepositionCustomBackingBean - preSubmitHook(): "+ userName);
		        }
		        catch (Exception e) {
		            e.printStackTrace();
		        }
		        repositionTrx.setOriginatorCode(userName);
			/*ITSR- 33937; AR 160694 changes end*/
			}
// SHK 11/4/2011 121786
			if (operation.equalsIgnoreCase("DELETE/UPDATE")) {
				if (getErrorEventTrxObject() != null)
					repositionTrx.setRecordType("R");
				else
					repositionTrx.setRecordType("D");
			}
// SHK 11/4/2011 121786
// SHK 1/29/2013 135174
			repositionTrx.setProcessDate(repositionTrx.getRepositionTrxTransactionInformation().getProcessDate());
// SHK 1/29/2013 135174
			repositionTrx.getRepositionTrxTransactionInformation().setRestrictCode(getRestrictionCode());
		}catch (Exception e) {
			e.printStackTrace();
		}
	}
	
	public String processCancel()
	{
		if(super.isInitialized()&& operation.equals("ADD"))
		{
			FacesUtils.resetManagedBean("PolicyRepositionBackingBean");
		}
		return "REPOSITION";
	}

}
