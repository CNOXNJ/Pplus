package com.csc.fsg.life.webapp.pplus.producer;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Date;

import com.csc.fsg.life.biz.bo.BusinessObjectException;
import com.csc.fsg.life.biz.exception.BusinessException;
import com.csc.fsg.life.biz.service.ServiceParam;
import com.csc.fsg.life.dao.dataaccessor.DAOUtils;
import com.csc.fsg.life.pplus.context.PPlusUserContext;
import com.csc.fsg.life.pplus.producer.bo.MailingLabelRequestAdd;
import com.csc.fsg.life.webapp.util.FacesErrorUtil;
import com.csc.fsg.life.webapp.util.FacesUtils;

/**
 * Basic backing bean for the MailingLabels event.
 */
public class MailingLabelsCustomBackingBean extends MailingLabelsBackingBean
{
	private Object pendingEventTrxObject;
	private Object errorEventTrxObject;
	
	public Object getPendingEventTrxObject() { return pendingEventTrxObject; }
	public Object getErrorEventTrxObject() { return errorEventTrxObject; }
	
	public void setPendingEventTrxObject(Object trxObj) { pendingEventTrxObject = trxObj; }
	public void setErrorEventTrxObject(Object trxObj) { errorEventTrxObject = trxObj; }

	private FacesErrorUtil errorUtil = null;
	/**
	 * Default constructor.
	 */
	public MailingLabelsCustomBackingBean()
	{
		errorUtil = new FacesErrorUtil("com.csc.fsg.life.webapp.pplus.producer.MailingLabelsCustom");
	}
	
	public void init() throws BusinessException {
		// Call framework first.
		PPlusUserContext context = (PPlusUserContext) getUserContext();
		if(!isInitialized()){
			/**
			 * To avoid rendering of unwanted Summary Bar, clear context
			 */
			((PPlusUserContext)getUserContext()).clearContext();		
			super.init();
		}
		if(getPendingEventTrxObject() != null || getErrorEventTrxObject() != null)
		{
			if(getErrorEventTrxObject() != null)
				mailingLabelRequestAdd = (MailingLabelRequestAdd) getErrorEventTrxObject();
			else
				mailingLabelRequestAdd = (MailingLabelRequestAdd) getPendingEventTrxObject();
			setOperation("UPDATE");
		}
		if (mailingLabelRequestAdd == null) {
			mailingLabelRequestAdd = (MailingLabelRequestAdd)getBean("mailingLabelRequestAdd");
			mailingLabelRequestAdd.init(getUserContext());
			mailingLabelRequestAdd.setOriginatorId(context.getUserId());
			setOperation("ADD");
		}
		addressOption = true;
		setDistributionOptionDisplay(getDistributionOptionValue());
	}
	
	public String getDistributionOptionValue() {
		String agentFlag = (String) mailingLabelRequestAdd.getAgentInd();

		if (mailingLabelRequestAdd.getDistributionOption() != null) {
			if (mailingLabelRequestAdd.getDistributionOption().equals("1")) {
				if (agentFlag.equals("Y"))
					setDistributionOptionDisplay("6");
				else
					setDistributionOptionDisplay("7");
			}
			if (mailingLabelRequestAdd.getDistributionOption().equals("2")) {
				if (agentFlag.equals("Y"))
					setDistributionOptionDisplay("1");
				else
					setDistributionOptionDisplay("2");
			}
			if (mailingLabelRequestAdd.getDistributionOption().equals("3")) {
				if (agentFlag.equals("Y"))
					setDistributionOptionDisplay("4");
				else
					setDistributionOptionDisplay("5");
			}
			if (mailingLabelRequestAdd.getDistributionOption().equals("4")) {
				setDistributionOptionDisplay("8");
			}
			if (mailingLabelRequestAdd.getDistributionOption().equals("5")) {
				setDistributionOptionDisplay("3");
			}
		}

		return distributionOptionDisplay;
	}

	public String processSubmit() {

		//Begin ** SPR 86 ** VA ** 7/23/2008 ** Rel 8.02
		//if (validate().equalsIgnoreCase("fail"))
		if (validate().equalsIgnoreCase("failure"))
		//End ** SPR 86 ** VA ** 7/23/2008 ** Rel 8.02
			return FacesUtils.getCurrentViewId();

		try {
			ServiceParam param = buildServiceParam();
			PPlusUserContext pplusContext = (PPlusUserContext) getUserContext();
 			preSubmitHook(mailingLabelRequestAdd);
			if (operation.equals("ADD"))
			{
				mailingLabelRequestAdd.setCompanyCode(pplusContext.getCompanyCode());
				mailingLabelRequestAdd.setTrxCode("CLA");
				mailingLabelRequestAdd.setActionInd("A");
				getMailingLabelsService().add(param, mailingLabelRequestAdd);

			}
			else
			{
				mailingLabelRequestAdd.setActionInd("R");
				getMailingLabelsService().update(param, mailingLabelRequestAdd);
			}
			FacesUtils.resetManagedBean("MailingLabelsBackingBean");
			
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

	public String validate() {

		if (getDistributionOptionDisplay().equalsIgnoreCase(" ")) {
			FacesUtils.addErrorMessage("distributionOptionDisplay" ,errorUtil.getMessage("no_dist_option"));
		}
		
		if (mailingLabelRequestAdd.getOrderOption().equalsIgnoreCase("")) {
			FacesUtils.addErrorMessage("mailingLabelRequestAddOrderOption" ,errorUtil.getMessage("no_sort_option"));
		}

		if (mailingLabelRequestAdd.getNbrOfLabelsR().equals("")) {
			FacesUtils.addErrorMessage("mailingLabelRequestAddNbrOfLabelsR" ,errorUtil.getMessage("no_num_of_lab_option"));
		}
		int fieldflag = 0;
		if (getDistributionOptionDisplay().equals("1")
				|| getDistributionOptionDisplay().equals("2")
				|| getDistributionOptionDisplay().equals("3")) {
			String methodId;			
			for (int i = 1; i <= 72; i++) {
				methodId = "getAgentAgencyId" + i;
				Method meth;
				String value = "";
				try {
					Class<MailingLabelRequestAdd> cl = MailingLabelRequestAdd.class;
					meth = cl.getMethod(methodId, new Class[] {});
					value = meth.invoke(mailingLabelRequestAdd, new Object[] {}).toString();
				} catch (IllegalArgumentException e) {
					e.printStackTrace();
				} catch (IllegalAccessException e) {
					e.printStackTrace();
				} catch (InvocationTargetException e) {
					e.printStackTrace();
				} catch (NoSuchMethodException e) {
					e.printStackTrace();
				}
				if (!value.equals(""))
					fieldflag++;
				if(fieldflag > 1){
					break;
				}
				 
			}
		}

		if (getDistributionOptionDisplay().equals("1")
				|| getDistributionOptionDisplay().equals("2")) {
			if (fieldflag == 0) {
				FacesUtils.addErrorMessage("mailingLabelRequestAddAgentAgencyId1" ,errorUtil.getMessage("no_associated_field"));
			}

		}

		if (getDistributionOptionDisplay().equals("3")) {
			if (fieldflag == 0) {
				FacesUtils.addErrorMessage("mailingLabelRequestAddAgentAgencyId1",errorUtil.getMessage("no_associated_field"));
			}	
			
		}

		// Check for State entry if Distribution Option value is 4 or 5
		if (getDistributionOptionDisplay().equals("4")
				|| getDistributionOptionDisplay().equals("5")) {
			if (mailingLabelRequestAdd.getStateCode().equals("")) {
				FacesUtils.addErrorMessage("mailingLabelRequestAddStateCode" ,errorUtil.getMessage("no_associated_field"));
			}
		}

		// Check for Status entry if Distribution Option value is 6 or 7
		if (getDistributionOptionDisplay().equals("6")
				|| getDistributionOptionDisplay().equals("7")) {
			if (mailingLabelRequestAdd.getAgentAgencyStatus().equals("")) {
				FacesUtils.addErrorMessage("mailingLabelRequestAddAgentAgencyStatus" ,errorUtil.getMessage("no_associated_field"));
			}
		}

		// Check for Status entry if Distribution Option value is 8
		if (getDistributionOptionDisplay().equals("8")) {
			if (mailingLabelRequestAdd.getAchievementCode().equals("")) {
				FacesUtils.addErrorMessage("mailingLabelRequestAddAchievementCode" ,errorUtil.getMessage("no_associated_field"));
			}
		}

		if (FacesUtils.hasErrorMessages())
			return "failure";

		return "success";
	}

	public void preSubmitHook(MailingLabelRequestAdd mailingLabelRequestAdd) throws BusinessObjectException {

		String distriOption = getDistributionOptionDisplay();

		if (distriOption.equals("1")) {
			mailingLabelRequestAdd.setDistributionOption("2");
			mailingLabelRequestAdd.setAgencyInd("N");
			mailingLabelRequestAdd.setAgentInd("Y");
		}
		if (distriOption.equals("2")) {
			mailingLabelRequestAdd.setDistributionOption("2");
			mailingLabelRequestAdd.setAgencyInd("Y");
			mailingLabelRequestAdd.setAgentInd("N");
		}
		if (distriOption.equals("3")) {
			mailingLabelRequestAdd.setDistributionOption("5");
			mailingLabelRequestAdd.setAgencyInd("N");
			mailingLabelRequestAdd.setAgentInd("Y");
		}
		if (distriOption.equals("4")) {
			mailingLabelRequestAdd.setDistributionOption("3");
			mailingLabelRequestAdd.setAgencyInd("N");
			mailingLabelRequestAdd.setAgentInd("Y");
		}
		if (distriOption.equals("5")) {
			mailingLabelRequestAdd.setDistributionOption("3");
			mailingLabelRequestAdd.setAgencyInd("Y");
			mailingLabelRequestAdd.setAgentInd("N");
		}
		if (distriOption.equals("6")) {
			mailingLabelRequestAdd.setDistributionOption("1");
			mailingLabelRequestAdd.setAgencyInd("N");
			mailingLabelRequestAdd.setAgentInd("Y");
		}
		if (distriOption.equals("7")) {
			mailingLabelRequestAdd.setDistributionOption("1");
			mailingLabelRequestAdd.setAgencyInd("Y");
			mailingLabelRequestAdd.setAgentInd("N");
		}
		if (distriOption.equals("8")) {
			mailingLabelRequestAdd.setDistributionOption("4");
			mailingLabelRequestAdd.setAgencyInd("N");
			mailingLabelRequestAdd.setAgentInd("Y");
		}

		if (setPrintOption)
			mailingLabelRequestAdd.setSetPrintOption("M");
		else
			mailingLabelRequestAdd.setSetPrintOption("S");

		mailingLabelRequestAdd.setAddressOption("P");

		mailingLabelRequestAdd.setEffectiveDate(new Date());

		for (int i = 1; i <= 72; i++) {
			String getMethodID = "getAgentAgencyId" + i;
			String setMethodID = "setAgentAgencyId" + i;
			Method getMeth, setMeth;
			String value = "";
			try {
				Class<MailingLabelRequestAdd> cl = MailingLabelRequestAdd.class;
				getMeth = cl.getMethod(getMethodID, new Class[] {});
				setMeth = cl.getMethod(setMethodID,	new Class[] { String.class });
				value = getMeth.invoke(mailingLabelRequestAdd, new Object[] {}).toString();
				if (!value.equals("")) {
					Object[] arguments = new Object[] { DAOUtils.getJustifiedString(value, 10) };
					setMeth.invoke(mailingLabelRequestAdd, arguments);
				}
			} catch (IllegalArgumentException e) {
				FacesUtils.addErrorMessage(e.getMessage());
				saveMessages();
			} catch (IllegalAccessException e) {
				FacesUtils.addErrorMessage(e.getMessage());
				saveMessages();
			} catch (InvocationTargetException e) {
				FacesUtils.addErrorMessage(e.getMessage());
				saveMessages();
			} catch (NoSuchMethodException e) {
				FacesUtils.addErrorMessage(e.getMessage());
				saveMessages();
			}

		}
	}


	public String processDelete() {
		try {
			preSubmitHook(mailingLabelRequestAdd);
			ServiceParam param = buildServiceParam();
			mailingLabelRequestAdd = (MailingLabelRequestAdd) getPendingEventTrxObject();
			mailingLabelRequestAdd.setActionInd("D");
			getMailingLabelsService().delete(param, mailingLabelRequestAdd);
			//FacesUtils.resetManagedBean("MailingLabelsBackingBean");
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

		return "mailings";
	}

	public String processCancel()
	{
		if(super.isInitialized()&& operation.equals("ADD"))
		{
			FacesUtils.resetManagedBean("MailingLabelsBackingBean");
		}
		
		return "mailings";
	
	}
}