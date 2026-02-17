package com.csc.fsg.life.webapp.pplus.policy;

import java.text.ParseException;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.logging.Logger;

import javax.faces.model.SelectItem;

import org.springframework.dao.DataAccessException;

import com.csc.fsg.life.biz.bo.BusinessObjectException;
import com.csc.fsg.life.biz.copyobject.CopyObjectException;
import com.csc.fsg.life.biz.exception.BusinessException;
import com.csc.fsg.life.biz.service.ServiceManagerException;
import com.csc.fsg.life.biz.service.ServiceParam;
import com.csc.fsg.life.common.util.DateHelper;
import com.csc.fsg.life.dao.dataaccessor.DAOUtils;
import com.csc.fsg.life.pplus.arch.bo.CovcommModel;
import com.csc.fsg.life.pplus.arch.bo.CovcommModelImpl;
import com.csc.fsg.life.pplus.arch.bo.InquiryRequest;
import com.csc.fsg.life.pplus.arch.bo.Pcrs1Model;
import com.csc.fsg.life.pplus.arch.bo.RtrxModel;
import com.csc.fsg.life.pplus.arch.dao.CovcommDAO;
import com.csc.fsg.life.pplus.arch.dao.CovcommDAOImpl;
import com.csc.fsg.life.pplus.arch.service.ClassicSearchService;
import com.csc.fsg.life.pplus.context.PPlusUserContext;
import com.csc.fsg.life.pplus.policy.bo.PaymentTransaction;
import com.csc.fsg.life.pplus.policy.bo.PolicyCommission;
import com.csc.fsg.life.webapp.util.FacesErrorUtil;
import com.csc.fsg.life.webapp.util.FacesUtils;
import com.ibatis.common.jdbc.exception.NestedSQLException;


/**
 * Basic backing bean for the PolicyDeposits event.
 */
public class PolicyDepositsCustomBackingBean 
    extends PolicyDepositsBackingBean
{
	private static final Logger log = Logger.getLogger(PolicyDepositsCustomBackingBean.class.getName());
	private Object pendingEventTrxObject;
	private Object errorEventTrxObject;
	private Object historyTrxObject;
	private PolicyCommission policyCommission;
	private FacesErrorUtil errorUtil = null;
	/**
	 * Default constructor.
	 */
	public PolicyDepositsCustomBackingBean()
	{
		errorUtil = new FacesErrorUtil("com.csc.fsg.life.webapp.pplus.policy.PolicyDepositsCustom");
	}
	
	public Object getPendingEventTrxObject() { return pendingEventTrxObject; }
	public Object getErrorEventTrxObject() { return errorEventTrxObject; }
	public Object getHistoryTrxObject() { return historyTrxObject; }
	
	public void setPendingEventTrxObject(Object trxObj) { pendingEventTrxObject = trxObj; }
	public void setErrorEventTrxObject(Object trxObj) { errorEventTrxObject = trxObj; }
	public void setHistoryTrxObject(Object trxObj) { historyTrxObject = trxObj; }
	
	public void init()
	throws BusinessException
	{
		if(isInitialized())
			return ;
		
		super.init();
		PPlusUserContext pplusContext = (PPlusUserContext) getUserContext();
		policyCommission = pplusContext.getCurrentPolicy();
		requestedFromHistory = "N" ;
		
		if(getPendingEventTrxObject() != null || getErrorEventTrxObject() != null || getHistoryTrxObject() != null)
		{
			if(getErrorEventTrxObject() != null)
				paymentTransaction = (PaymentTransaction) getErrorEventTrxObject();
// SHK 08/15/2012 130083
			if (getErrorEventTrxObject() != null) {
				if (paymentTransaction.getCoverageSequenceNo().trim().equals("")) {
					CovcommModel covModel = new CovcommModelImpl();
					covModel.setCompanyCode(getUserContext().getCompanyCode());
					covModel.setPolicyNumber(DAOUtils.getJustifiedString(paymentTransaction.getPolicyNumber().trim() , 15));
					covModel.setCoverageQualifier(paymentTransaction.getCoverageQualifier());
					CovcommDAO covDao = new CovcommDAOImpl(getUserContext());
// SHK 03/11/2013 135602
					try {
						covModel = covDao.selectByPrimaryKey(covModel);
						paymentTransaction.setCoverageSequenceNo(covModel.getCoveragePhase());
					}
					catch (Throwable t) {
						// do nothing
					}
// SHK 03/11/2013 135602
				}
			}
// SHK 08/15/2012 130083
			else if(getPendingEventTrxObject() != null)
// SHK
			{
// SHK
				paymentTransaction = (PaymentTransaction) getPendingEventTrxObject();
// SHK
				paymentTransaction.setRecordType("D");
			}
// SHK
			else{
				paymentTransaction = (PaymentTransaction) getHistoryTrxObject();
				requestedFromHistory = "Y" ;
			}
				
			operation = "DELETE/UPDATE" ;
			
			initializeTrxSection();
		}
		else
		{
			paymentTransaction = (PaymentTransaction)getBean("paymentTransaction");
			paymentTransaction.init(getUserContext());
			
			operation = "ADD" ;
		}
	}
	private void initializeTrxSection()
	{
		// initializing eventType dropDown
		if(paymentTransaction != null)
		{
			if(paymentTransaction.getTrxCode().equalsIgnoreCase("Na"))
			{
				if(paymentTransaction.getReversalCode().equalsIgnoreCase("R"))
					setEventType("RDR");
				else
					setEventType("RD");
					
			}
			else if(paymentTransaction.getTrxCode().equalsIgnoreCase("Ma"))
			{
				if(paymentTransaction.getReversalCode().equalsIgnoreCase("R"))
					setEventType("DDR");
				else
					setEventType("DD");
// SHK 08/15/2012 130083
			} else if (paymentTransaction.getTrxCode().equalsIgnoreCase("nd")) {
				if (paymentTransaction.getReversalCode().equalsIgnoreCase("R")) {
					setEventType("NDR");
				} else {
					setEventType("ND");
				}
			} else if (paymentTransaction.getTrxCode().equalsIgnoreCase("ra")) {
				if (paymentTransaction.getReversalCode().equalsIgnoreCase("R")) {
					setEventType("RAR");
				} else {
					setEventType("RA");
				}
// SHK 08/15/2012 130083
			}
			
		}
		
	}

	public List<SelectItem> getPaymentTransactionCoverageSequenceNoOptions()
	{			
	
	CovcommModel covcommModel = (CovcommModel)getBean("covcommModel");
	covcommModel.setCompanyCode(getUserContext().getCompanyCode());
	covcommModel.setPolicyNumber(DAOUtils.getJustifiedString(policyCommission.getPolicyNumber().trim() , 15));
	Pcrs1Model pcrs1Model = (Pcrs1Model)getBean("pcrs1Model");
	pcrs1Model.setCompanyCode(getUserContext().getCompanyCode());
	pcrs1Model.setPolicyNumber(DAOUtils.getJustifiedString(policyCommission.getPolicyNumber().trim() , 15));
	List<Pcrs1Model> pcrs1List = new ArrayList<Pcrs1Model>();	
	List<SelectItem> selectItems = new ArrayList<SelectItem>();		
	List<CovcommModel> covcommList = new ArrayList<CovcommModel>();
	selectItems.add(new SelectItem("" , "Select"));
	try{		
		covcommList = getPolicyDepositsService().inquireCOVCOMM(covcommModel, getUserContext());
		pcrs1List = getPolicyDepositsService().inquirePCRS1(pcrs1Model, getUserContext());
	    }
	catch (DataAccessException e) {
		String sqlState = ((NestedSQLException) e.getCause()).getSQLState();
		FacesUtils.addErrorMessage(sqlErrorUtil.getMessage(sqlState));
	}
	
	if(policyCommission.getPremiumIndicator().equalsIgnoreCase("P")){
		for (Iterator<Pcrs1Model> iterator = pcrs1List.iterator(); iterator.hasNext();) {
			Pcrs1Model object = iterator.next();
			selectItems.add(new SelectItem("0"+object.getSequenceNumber().toString()));		
		 }
		
	}else if(policyCommission.getPremiumIndicator().equalsIgnoreCase("C")){	
		
		for (Iterator<CovcommModel> iterator = covcommList.iterator(); iterator.hasNext();) {
			CovcommModel object = iterator.next();
			selectItems.add(new SelectItem(object.getCoveragePhase()));
		 }
	}	
	return selectItems ;
  }	
public String processSubmit()
	{
		String validationResult ; 
		try{
			validationResult = validate();
			
			if(validationResult.equalsIgnoreCase("fail"))
				return FacesUtils.getCurrentViewId() ;
			
			preSubmitHook();
			
			if(operation.equalsIgnoreCase("ADD"))
				processAdd();
			else if(operation.equalsIgnoreCase("DELETE/UPDATE"))
				processUpdate();
			
			FacesUtils.resetManagedBean("PolicyDepositsBackingBean");
			
			if(getRequestedFromHistory().equalsIgnoreCase("Y"))
			{
				FacesUtils.addInfoMessage("Reversal Processed");
				return "POLHISTORY" ;
			}
				
			FacesUtils.addInfoMessage(baseErrorUtil.getMessage("transaction_successful"));
			
			// transaction processed successfully
			setSuccessful(true);
			setFieldChangeInd(false);
		}
		catch (BusinessException e) {
	 		FacesUtils.addErrorMessages(e);
	        saveMessages();
	 		return "failure";
		} catch (Exception e) {
			e.printStackTrace();
			
	 		FacesUtils.addErrorMessage(baseErrorUtil.getMessage("transaction_error", e.getMessage()));
	        saveMessages();
			return "failure";
		}

		if(operation.equalsIgnoreCase("DELETE/UPDATE"))
		{
			if(requestedFromHistory.equalsIgnoreCase("Y"))
				return "POLHISTORY" ;
			else
// SHK 08/15/2012 130083
				if (this.errorEventTrxObject != null)
					return "ErrorEvents";
				else
// SHK 08/15/2012 130083
				return "PendingEvents";
		}
		
		return "DEPOSITS";
	}
	
	public String processDelete()
	{
		try{
			paymentTransaction = (PaymentTransaction) getPendingEventTrxObject();
			ServiceParam param = buildServiceParam();
			paymentTransaction.setActionInd("D");
			getPolicyDepositsService().update(param, paymentTransaction);
			FacesUtils.addInfoMessage(baseErrorUtil.getMessage("deletion_pending"));
			setSuccessful(true);
		}
		catch (BusinessException e) {
	 		FacesUtils.addErrorMessages(e);
	        saveMessages();
	 		return "failure";
		} catch (Exception e) {
			e.printStackTrace();
			return "failure";
		}

		return "DEPOSITS";
	}
	
	public String processCancel()
	{
		if(super.isInitialized())
			FacesUtils.resetManagedBean("PolicyDepositsBackingBean");
		
		if(getPendingEventTrxObject() != null)
			return "PendingEvents" ;
		else
			return "DEPOSITS";
	}
	
	private void processAdd()throws ServiceManagerException, BusinessException
	{
		ServiceParam param = buildServiceParam();
		getPolicyDepositsService().add(param, paymentTransaction);
	}
	
	private void processUpdate()throws ServiceManagerException, BusinessException
	{
		ServiceParam param = buildServiceParam();
		getPolicyDepositsService().update(param, paymentTransaction);
				
		/*ITSR- 33937; AR 160694 changes start*/
		RtrxModel rtrxModel = (RtrxModel)getBean("rtrxModel");
		rtrxModel.setCompanyCd(paymentTransaction.getCompanyCode());
		rtrxModel.setPolicyNum(DAOUtils.getJustifiedString(paymentTransaction.getPolicyNumber(), 15));
		rtrxModel.setAgentId(DAOUtils.getJustifiedString(paymentTransaction.getAgentId().trim(), 10));
		rtrxModel.setAgentProfile(paymentTransaction.getAgentProfile());
		rtrxModel.setTrxCd(paymentTransaction.getTrxCode());
		rtrxModel.setEffDtR(paymentTransaction.getOrigEffectiveDate());
		if (paymentTransaction.getOrigEffectiveDate() == null) {
			Calendar nullDate = Calendar.getInstance();
			nullDate.set(Calendar.YEAR, 1);
			nullDate.set(Calendar.MONTH, 0);
			nullDate.set(Calendar.DAY_OF_MONTH, 1);
			rtrxModel.setEffDtR(nullDate.getTime());
		}
		rtrxModel.setDtProcessed(paymentTransaction.getDateProcessed().intValue());
		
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
		//Defect Fix - 78547
		if(null!=paymentTransaction.getPaymentTransactionErrorCode() && paymentTransaction.getPaymentTransactionErrorCode().size()>0) {
		rtrxModel.setErrArea(paymentTransaction.getPaymentTransactionErrorCode().get(0).getErrorCode());
		}
		rtrxModel.setTrxAmt(paymentTransaction.getTrxAmount());
		rtrxModel.setCovSeqNo(paymentTransaction.getCoverageSequenceNo());
		rtrxModel.setGroupProcessInd(paymentTransaction.getGroupProcessIndicator());
		
		String userName = "UNKNOWN";
        try {
            userName = getUserContext().getUserId().toUpperCase();
        }
        catch (Exception e) {
            e.printStackTrace();
        }
        paymentTransaction.setOriginatorCode(userName);
		rtrxModel.setOriginatorCd(userName);
		rtrxModel.setOnlineDelRevInd(paymentTransaction.getActionInd());
		
		log.info("rtrxModel.getCompanyCd()_PolicyDeposits::"+rtrxModel.getCompanyCd());
		log.info("rtrxModel.getPolicyNum()::"+rtrxModel.getPolicyNum());
		log.info("rtrxModel.getAgentId()::"+rtrxModel.getAgentId());
		log.info("rtrxModel.getAgentProfile()::"+rtrxModel.getAgentProfile());
		log.info("rtrxModel.getTrxCd()::"+rtrxModel.getTrxCd());
		log.info("rtrxModel.getEffDtR()::"+rtrxModel.getEffDtR());
		log.info("rtrxModel.getDtProcessed()::"+rtrxModel.getDtProcessed());
		log.info("rtrxModel.getTimeProcessed()::"+rtrxModel.getTimeProcessed());
		log.info("rtrxModel.getGroupProcessInd()::"+rtrxModel.getGroupProcessInd());
		log.info("rtrxModel.getOriginatorCd()::"+rtrxModel.getOriginatorCd());
		log.info("paymentTransaction.getActionInd()::"+paymentTransaction.getActionInd());
		log.info("rtrxModel.getTrxAmt()::"+rtrxModel.getTrxAmt());
		log.info("rtrxModel.getCovSeqNo()::"+rtrxModel.getCovSeqNo());
		log.info("rtrxModel.getErrArea()::"+rtrxModel.getErrArea());
		
		getPolicyDepositsService().updateTrxFromRtrx(rtrxModel, getUserContext());
		
		log.info("Originator_CD Value in DB updated PolicyDepositsCustomBackingBean - processUpdate : "+ userName);
		/*ITSR- 33937; AR 160694 changes end*/
	}

	private void preSubmitHook()throws BusinessObjectException
	{
		if(operation.equalsIgnoreCase("ADD"))
		{
			paymentTransaction.setActionInd("A");
			paymentTransaction.setCompanyCode(policyCommission.getCompanyCode());
			paymentTransaction.setPolicyNumber(DAOUtils.getJustifiedString(policyCommission.getPolicyNumber().trim() , 15));
			paymentTransaction.setProductCode(policyCommission.getProductPrefix() + policyCommission.getProductSuffix());
			
			if(getEventType().equals("RD"))
			{
				paymentTransaction.setTrxCode("Na");
				paymentTransaction.setReversalCode(" ");
			}else if(getEventType().equals("RDR"))
			{
				paymentTransaction.setTrxCode("Na");
				paymentTransaction.setReversalCode("R");
			}
			else if(getEventType().equals("DD"))
			{
				paymentTransaction.setTrxCode("Ma");
				paymentTransaction.setReversalCode(" ");
			}
			else if(getEventType().equals("DDR"))
			{
				paymentTransaction.setTrxCode("Ma");
				paymentTransaction.setReversalCode("R");
// SHK 10/30/2012 130083
			} else if(getEventType().equals("ND")) {
				paymentTransaction.setTrxCode("Nd");
				paymentTransaction.setReversalCode(" ");
			} else if(getEventType().equals("NDR")) {
				paymentTransaction.setTrxCode("Nd");
				paymentTransaction.setReversalCode("R");
			} else if(getEventType().equals("RA")) {
				paymentTransaction.setTrxCode("Ra");
				paymentTransaction.setReversalCode(" ");
			} else if(getEventType().equals("RAR")) {
				paymentTransaction.setTrxCode("Ra");
				paymentTransaction.setReversalCode("R");
// SHK 10/30/2012 130083
			}
		}
			
		else{
			if(requestedFromHistory.equalsIgnoreCase("Y"))
				paymentTransaction.setActionInd("A");
			else
				paymentTransaction.setActionInd("R");
			
			}
			
		
		paymentTransaction.setBasisAmount(paymentTransaction.getTrxAmount());
// SHK 08/15/2012 130083
		try {
			if ((paymentTransaction.getProcessDate() == null)
			 || paymentTransaction.getProcessDate().before(DateHelper.parseDate9s("19010101", "yyyyMMdd"))
			 || paymentTransaction.getProcessDate().equals(DateHelper.parseDate9s("19010101", "yyyyMMdd"))
			 || paymentTransaction.getProcessDate().equals(DateHelper.parseDate9s("99999999", "yyyyMMdd")))
				paymentTransaction.setProcessDate(new Date(System.currentTimeMillis()));
		} catch (ParseException e) {
		}
// SHK 08/15/2012 130083
	}
	
	private String validate()
	throws CopyObjectException, BusinessObjectException
	{
		String validationResult = "pass" ;
			
		if(paymentTransaction.getEffectiveDate() == null)
		{
			FacesUtils.addErrorMessage("paymentTransactionEffectiveDate",errorUtil.getMessage("no_eff_dte"));
			validationResult = "fail" ;
		}
// SHK
/*
		else if(paymentTransaction.getEffectiveDate().after(new Date(System.currentTimeMillis())))
		{
			FacesUtils.addErrorMessage("paymentTransactionEffectiveDate",errorUtil.getMessage("eff_dte_lt_curr_dte"));
			validationResult = "fail" ;
		}
*/
// SHK
		else if(paymentTransaction.getEffectiveDate().before(policyCommission.getPolicyEffectiveDate()))
		{
			FacesUtils.addErrorMessage("paymentTransactionEffectiveDate",errorUtil.getMessage("eff_dte_lt_pol_eff_dte"));
			validationResult = "fail" ;
		}
		if(paymentTransaction.getCoverageSequenceNo().trim().length() == 0)
		{
			FacesUtils.addErrorMessage("paymentTransactionCoverageSequenceNo",errorUtil.getMessage("no_cov_seq"));
			validationResult = "fail" ;
		}
		
		if(getEventType().trim().length() == 0)
		{
			FacesUtils.addErrorMessage("eventType",errorUtil.getMessage("no_event"));
			validationResult = "fail" ;
		}
		
		if(paymentTransaction.getTrxAmount() == 0.0)
		{
			FacesUtils.addErrorMessage("paymentTransactionTrxAmount",errorUtil.getMessage("no_dep_amt"));
			validationResult = "fail" ;
		}
// SHK 03/11/2013 135602
		if ((paymentTransaction.getTrxAmount() > 5000.00)
		 && (!getLimitOverride())) {
			FacesUtils.addErrorMessage("Deposit Amount > 5,000.00, Please Verify");
			validationResult = "fail";
		}
// SHK 03/11/2013 135602
		if(paymentTransaction.getPremiumCategory().trim().length() == 0)
		{
			FacesUtils.addErrorMessage("paymentTransactionPremiumCategory",errorUtil.getMessage("no_dep_cat"));
			validationResult = "fail" ;
		}
		
		return validationResult;
	}
}