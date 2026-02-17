/**
 * 
 */
package com.csc.fsg.life.webapp.pplus.rules;

import java.util.Date;
import java.util.Iterator;
import java.util.List;

import javax.faces.component.UIComponent;
import javax.faces.component.UIInput;
import javax.faces.context.FacesContext;
import javax.faces.event.ValueChangeEvent;
import javax.faces.model.SelectItem;

import com.csc.fsg.life.biz.bo.BusinessObjectException;
import com.csc.fsg.life.biz.exception.BusinessException;
import com.csc.fsg.life.biz.service.ServiceManagerException;
import com.csc.fsg.life.biz.service.ServiceParam;
import com.csc.fsg.life.pplus.arch.bo.InquiryRequest;
import com.csc.fsg.life.pplus.arch.copyobject.InquiryRequestCopyObject;
import com.csc.fsg.life.pplus.context.PPlusUserContext;
import com.csc.fsg.life.pplus.producer.bo.PayFrequencies;
import com.csc.fsg.life.pplus.producer.bo.PayFrequenciesMpayfreqInqReturnRec;
import com.csc.fsg.life.pplus.producer.bo.PayFrequencyTrx;
import com.csc.fsg.life.pplus.producer.bo.PayFrequencyTrxCalendarAppointedArea;
import com.csc.fsg.life.webapp.util.FacesErrorUtil;
import com.csc.fsg.life.webapp.util.FacesUtils;


public class CompanyPayRuleCustomBackingBean extends CompanyPayRuleBackingBean {

	private String companyCode;
	private FacesErrorUtil errorUtil = null;
	private PayFrequencyTrxCalendarAppointedArea localPayFrequencyTrxCalendarAppointedArea;
	/**
	 * 
	 */
	public CompanyPayRuleCustomBackingBean() {
		errorUtil = new FacesErrorUtil("com.csc.fsg.life.webapp.pplus.rules.CompanyPayRuleCustom");
	}

	@Override
	public void init() throws BusinessException {

		if(isInitialized())
			return;

		/**
		 * To avoid rendering of unwanted Summary Bar, clear context
		 */
		((PPlusUserContext)getUserContext()).clearContext();		
		super.init();

		if(payFrequencies == null){
			companyCode = getUserContext().getCompanyCode();
			doInquiry(companyCode);
		}
	}

	private void loadDefaultValues() throws BusinessObjectException {
		if(payFrequencies == null){
			payFrequencies = (PayFrequencies)getBean("payFrequencies");
			payFrequencies.init(getUserContext());
		}
		if(payFrequencyTrx == null){
			payFrequencyTrx = (PayFrequencyTrx)getBean("payFrequencyTrx");
			payFrequencyTrx.init(getUserContext());
		}
		if(frequencyDayRange == null)
		{
			setFrequencyDayRange("");
		}
	}

	/**
	 * 
	 * @param companyCode
	 * @return
	 * @throws BusinessObjectException
	 */
	private String doInquiry(String companyCode) throws BusinessObjectException{
		ServiceParam param = buildServiceParam();
		try{
			InquiryRequest inquiryRequest = new InquiryRequestCopyObject();
			inquiryRequest.init(getUserContext());
			inquiryRequest.setCompanyCode(companyCode);
			payFrequencies = (PayFrequencies)getCompanyPayRuleService().inquirePayFrequencies(param, inquiryRequest);
		}catch (BusinessObjectException e) {
			FacesUtils.addErrorMessages(e);
			e.printStackTrace();
			return "ERROR";
		} catch (ServiceManagerException e) {
			FacesUtils.addErrorMessages(e);
			e.printStackTrace();
			return "ERROR";
		} catch (BusinessException e) {
			FacesUtils.addErrorMessages(e);
			e.printStackTrace();
			return "ERROR";
		}finally{
			loadDefaultValues();
		}
		return "SUCCESS";
	}




	/**
	 * 
	 * @param companyCode
	 * @return
	 * @throws BusinessObjectException
	 */
	private String doInquiry(String companyCode, String frequencyCode) throws BusinessObjectException{
		ServiceParam param = buildServiceParam();
		try{
			InquiryRequest inquiryRequest = new InquiryRequestCopyObject();
			inquiryRequest.init(getUserContext());
			inquiryRequest.setCompanyCode(companyCode);
			inquiryRequest.setPplusPayFrequency(frequencyCode);
			payFrequencyTrx = (PayFrequencyTrx)getCompanyPayRuleService().inquirePayFrequency(param, inquiryRequest);
		}catch (BusinessObjectException e) {
			FacesUtils.addErrorMessages(e);
			e.printStackTrace();
			return "ERROR";
		} catch (ServiceManagerException e) {
			FacesUtils.addErrorMessages(e);
			e.printStackTrace();
			return "ERROR";
		} catch (BusinessException e) {
			FacesUtils.addErrorMessages(e);
			e.printStackTrace();
			return "ERROR";
		}finally{
			loadDefaultValues();
		}
		return "SUCCESS";
	}

	/**
	 * Value Change Event for the Row clicked by user.
	 */
	public void payFrequenciesMpayfreqInqReturnRecSelectedRowChanged(
			ValueChangeEvent event) throws ServiceManagerException,
			BusinessException {
		UIComponent component = event.getComponent();
		if (component instanceof UIInput) {
			UIInput input = (UIInput) component;
			input.updateModel(FacesContext.getCurrentInstance());
		}

		if (getPayFrequenciesMpayfreqInqReturnRecSelectedObject() != null)
		{
			doInquiry(getPayFrequenciesMpayfreqInqReturnRecSelectedObject().getCompanyCode(),getPayFrequenciesMpayfreqInqReturnRecSelectedObject().getFrequencyCode());
			if(getPayFrequencyTrx().getFrequencyValue().equalsIgnoreCase("C")){
				for (Iterator<SelectItem> iterator = getPayFrequencyTrxFrequencyCodeOptions().iterator(); iterator.hasNext();) {
					SelectItem obj = iterator.next();
					if(obj.getValue().equals(payFrequencyTrx.getFrequencyCode())){
						setFrequencyDayRange(obj.getLabel());
						break;
					}
				}
			}
			else{
				setFrequencyDayRange("");
			}

			setOperation("UPDATE");
		}

		if (event.getNewValue() == "") {
			setPayFrequenciesMpayfreqInqReturnRecSelectedRows(String.valueOf(event
					.getOldValue()));
		}

		FacesContext.getCurrentInstance().getApplication()
		.getNavigationHandler().handleNavigation(
				FacesContext.getCurrentInstance(), null,
				"CompanyPayRule");

		FacesContext.getCurrentInstance().renderResponse();
	}

	public String onFrequencyValueChange(ValueChangeEvent event) {
		if(event.getNewValue()!=null && !event.getNewValue().toString().trim().equalsIgnoreCase("")){

			UIComponent component = event.getComponent();
			if (component instanceof UIInput) {
				UIInput input = (UIInput) component;
				input.updateModel(FacesContext.getCurrentInstance());
			}
			if(payFrequencyTrx.getFrequencyValue().equalsIgnoreCase("C")){
				for (Iterator<SelectItem> iterator = getPayFrequencyTrxFrequencyCodeOptions().iterator(); iterator.hasNext();) {
					SelectItem obj = iterator.next();
					if(obj.getValue().equals(payFrequencyTrx.getFrequencyCode())){
						setFrequencyDayRange(obj.getLabel());
						break;
					}
				}
			}else{
				setFrequencyDayRange("");
			}
		}
		return "CompanyPayRule";
	}

	public String processAdd() throws BusinessObjectException {
		payFrequencyTrx = (PayFrequencyTrx)getBean("payFrequencyTrx");
		payFrequencyTrx.init(getUserContext());
		payFrequencyTrx.setCompanyCode(companyCode);
		payFrequencyTrx.setFrequencyCode(" ");
		payFrequencyTrx.setFrequencyValue(" ");
		setFrequencyDayRange(" ");
		setOperation("ADD");
		setPayFrequenciesMpayfreqInqReturnRecSelectedRows("");
		setPayFrequencyTrxCalendarAppointedAreaSelectedRows("");
		return "CompanyPayRule";
	}

	public String processDelete() throws BusinessException {
		doInquiry(getPayFrequenciesMpayfreqInqReturnRecSelectedObject().getCompanyCode(),getPayFrequenciesMpayfreqInqReturnRecSelectedObject().getFrequencyCode());
		setOperation("DELETE");
		return processSubmit();
	}

	/**
	 * Method called to process the Submit button click event
	 * @return 
	 * @throws BusinessException 
	 */
	public String processSubmit() throws BusinessException {
		ServiceParam param;
		if(validate()){
			param = buildServiceParam();
			try {
		//		Begin - Rel 8.2 SPR# 82 07/29/2008  - Vaibhav Bhardwaj
				if(payFrequencyTrx.getFrequencyValue().equalsIgnoreCase("C"))
					payFrequencyTrx.setFrequencyCategory("3");
				else
					payFrequencyTrx.setFrequencyCategory("1");
		//		End - Rel 8.2 SPR# 82 07/29/2008  - Vaibhav Bhardwaj
				if(operation.equalsIgnoreCase("ADD")){
					getCompanyPayRuleService().add(param, payFrequencyTrx);
				}else if(operation.equalsIgnoreCase("UPDATE")){
					getCompanyPayRuleService().update(param, payFrequencyTrx);	
				}else if(operation.equalsIgnoreCase("DELETE")){
					getCompanyPayRuleService().delete(param, payFrequencyTrx);
				}
				FacesUtils.resetManagedBean("CompanyPayRuleBackingBean");
				FacesUtils.addInfoMessage(baseErrorUtil.getMessage("transaction_successful"));
				setSuccessful(true);
				setFieldChangeInd(false);
			} catch (ServiceManagerException e) {
				e.printStackTrace();
				setSuccessful(false);
				FacesUtils.addErrorMessage(baseErrorUtil.getMessage("transaction_error", e.getMessage()));
				saveMessages();
				return "ERROR";
				//e.printStackTrace();
			}catch (Exception e) {
				e.printStackTrace();
				setSuccessful(false);
				FacesUtils.addErrorMessage(baseErrorUtil.getMessage("transaction_error", e.getMessage()));
				saveMessages();
				return "ERROR";
			}
			return "SUCCESS";
		}else{
			return "ERROR";
		}
	}

	private boolean validate() {
		boolean isDataCorrect = true;

		if(!getOperation().equalsIgnoreCase("DELETE")){
			if(payFrequencyTrx.getFrequencyCode()==null || payFrequencyTrx.getFrequencyCode().trim().equals("")){
				FacesUtils.addErrorMessage("payFrequencyTrxFrequencyCode", errorUtil.getMessage("invalid_schedule_error"));
				isDataCorrect = false;
			// Begin ** SPR 81 ** VA ** 7/23/2008 ** Rel 8.02	
			}else if(getOperation().equalsIgnoreCase("ADD")){		
			// End ** SPR 81 ** VA ** 7/23/2008 ** Rel 8.02	
					for (Iterator<PayFrequenciesMpayfreqInqReturnRec> iterator = getPayFrequencies().getPayFrequenciesMpayfreqInqReturnRec().iterator(); iterator.hasNext();) {
						PayFrequenciesMpayfreqInqReturnRec payFrequenciesMpayfreqInqReturnRec = iterator.next();
						if(payFrequenciesMpayfreqInqReturnRec.getFrequencyCode().equalsIgnoreCase(payFrequencyTrx.getFrequencyCode())){
							FacesUtils.addErrorMessage("payFrequencyTrxFrequencyCode", errorUtil.getMessage("schedule_exists_error"));
							isDataCorrect = false;
							break;
						}
					}
				}
			
			if(payFrequencyTrx.getFrequencyValue()==null || payFrequencyTrx.getFrequencyValue().trim().equals("")){
				FacesUtils.addErrorMessage("payFrequencyTrxFrequencyValue", errorUtil.getMessage("invalid_frequency_error"));
				isDataCorrect = false;
			}
			if(payFrequencyTrx.getNextPayDate()==null || payFrequencyTrx.getNextPayDate().equals("")){
				FacesUtils.addErrorMessage("payFrequencyTrxNextPayDate", errorUtil.getMessage("invalid_payDate_error"));
				isDataCorrect = false;
			}else{
				Date today = new Date();
				if(payFrequencyTrx.getNextPayDate().before(today)){
					FacesUtils.addErrorMessage("payFrequencyTrxNextPayDate", errorUtil.getMessage("C399"));
					isDataCorrect = false;
				}
			}
		}
// SHK
		if (getOperation().equalsIgnoreCase("DELETE")) {
// SHK
		if(getPayFrequencyTrx().getUseCounter().longValue()>0){
			FacesUtils.addErrorMessage(errorUtil.getMessage("C406"));
			isDataCorrect = false;
		}
// SHK
		}
// SHK
		return isDataCorrect;
	}

	/**
	 * Reset the page to its initial state
	 */
	public String processCancel(){
		if(super.isInitialized())
		{
			FacesUtils.resetManagedBean("CompanyPayRuleBackingBean");
		}
		return "CompanyPayRule";
	}


	/**
	 * Create a new instance of copy object used to encapsulate Schedule Pay Date information.
	 * 
	 * @return String
	 * 			String constant used for JSF navigation.
	 */
	public String addDate() 
	{
		try 
		{
			setCalenderDateDisplayMode("A");
			setPayFrequencyTrxCalendarAppointedAreaSelectedRows("");
			setCalendarAppointedDate(new Date());
			getPayFrequencyTrx().createPayFrequencyTrxCalendarAppointedArea();
		} 
		catch (BusinessException e) 
		{
			e.printStackTrace();
			FacesUtils.addErrorMessages(e);
			return "failure";
		}
		catch (ArrayIndexOutOfBoundsException e) 
		{
			e.printStackTrace();			
			FacesUtils.addErrorMessage(baseErrorUtil.getMessage("table_overflow"));
			return "failure";
		}

		return "success";
	}

	/**
	 * Create a new instance of copy object used to encapsulate Schedule Pay Date information.
	 * 
	 * @return String
	 * 			String constant used for JSF navigation.
	 * @throws BusinessObjectException 
	 */
	public String updateDate() throws BusinessObjectException 
	{
		setCalenderDateDisplayMode("U");
		localPayFrequencyTrxCalendarAppointedArea = getPayFrequencyTrxCalendarAppointedAreaSelectedObject();		
		setCalendarAppointedDate(localPayFrequencyTrxCalendarAppointedArea.getCalendarAppointedDate());
		return "success";
	}

	/**
	 * Create a new instance of copy object used to encapsulate Schedule Pay Date information.
	 * 
	 * @return String
	 * 			String constant used for JSF navigation.
	 */
	public String deleteDate() 
	{
		try
		{
			setCalenderDateDisplayMode("");
			//getPayFrequencyTrxCalendarAppointedAreaSelectedObject().setActionCode("D");
			getPayFrequencyTrx().removePayFrequencyTrxCalendarAppointedArea(getPayFrequencyTrxCalendarAppointedAreaSelectedObject());
		} 
		catch(BusinessException e) 
		{
			e.printStackTrace();
			FacesUtils.addErrorMessages(e);
			return "failure";
		}
		catch(ArrayIndexOutOfBoundsException e) 
		{
			e.printStackTrace();			
			FacesUtils.addErrorMessage(baseErrorUtil.getMessage("table_underflow"));
			return "failure";
		}

		setPayFrequencyTrxCalendarAppointedAreaSelectedRows("");
		setFieldChangeInd(true);
		return "success";
	}

	/**
	 * 
	 * @return
	 * @throws BusinessObjectException
	 */
	public String clearDate() throws BusinessObjectException{
		getPayFrequencyTrx().getPayFrequencyTrxCalendarAppointedArea().clear();
		setFieldChangeInd(true);
		return "success";
	}

	/**
	 * Return a flag indicating whether the Detail group should be rendered.
	 * 
	 * @return boolean
	 */
	public boolean iscalendarAppointedDateListModalDialogRendered() 
	{
		return getPayFrequencyTrx().getPayFrequencyTrxCalendarAppointedArea() != null;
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

		if(validateDate().equalsIgnoreCase("success")){
			if (getCalenderDateDisplayMode().equals("A"))
			{
				setPayFrequencyTrxCalendarAppointedAreaSelectedRows("");
				List<PayFrequencyTrxCalendarAppointedArea> payFrequencyTrxCalendarAppointedAreaList = getPayFrequencyTrx().getPayFrequencyTrxCalendarAppointedArea();
				try
				{
					localPayFrequencyTrxCalendarAppointedArea = (PayFrequencyTrxCalendarAppointedArea)getBean("payFrequencyTrxCalendarAppointedArea");
					localPayFrequencyTrxCalendarAppointedArea.init(getUserContext());
					localPayFrequencyTrxCalendarAppointedArea.setCalendarAppointedDate(getCalendarAppointedDate());
					payFrequencyTrxCalendarAppointedAreaList.add(localPayFrequencyTrxCalendarAppointedArea);
				}
				catch (ArrayIndexOutOfBoundsException e)
				{
					setCalenderDateDisplayMode("");
					baseErrorUtil.addBundleMessage("table_overflow");
					return "failure";
				}
				catch (BusinessException e)
				{
					setCalenderDateDisplayMode("");
					baseErrorUtil.addBundleMessage("table_overflow");
					return "failure";
				}
			}

			if (getCalenderDateDisplayMode().equals("U"))
			{
				try
				{			
					localPayFrequencyTrxCalendarAppointedArea = getPayFrequencyTrxCalendarAppointedAreaSelectedObject();
					localPayFrequencyTrxCalendarAppointedArea.setCalendarAppointedDate(getCalendarAppointedDate());
				}
				catch (BusinessException e)
				{
					setCalenderDateDisplayMode("");
					baseErrorUtil.addBundleMessage("table_overflow");
					return "failure";
				}
			}
			setCalenderDateDisplayMode("");
			setFieldChangeInd(true);
			return "success";
		}else{
			return "failure";
		}
	}

	private String validateDate() {
		return "success";
	}

	/**
	 * Respond to user clicking on the Cancel button in 
	 * a modal dialog.
	 * 
	 * @return String 
	 *          String constant used for JSF navigation.
	 * @throws BusinessObjectException 
	 */
	public String cancelModalDialog() throws BusinessObjectException
	{
		setCalenderDateDisplayMode("");
		FacesContext context = FacesContext.getCurrentInstance();
		UIComponent modalDialogForm = null;

		modalDialogForm = context.getViewRoot().findComponent("setPayDate");
		if (modalDialogForm != null)
			modalDialogForm.getChildren().clear();

		return "success";
	} 
}
