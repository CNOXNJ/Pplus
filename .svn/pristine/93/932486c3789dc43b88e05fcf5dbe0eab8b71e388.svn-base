package com.csc.fsg.life.webapp.pplus.financials;

import java.util.ArrayList;
import java.util.List;
import java.util.TreeMap;

import javax.faces.component.UIComponent;
import javax.faces.component.UIInput;
import javax.faces.context.FacesContext;
import javax.faces.event.ValueChangeEvent;
import javax.faces.model.SelectItem;

import org.springframework.beans.support.MutableSortDefinition;
import org.springframework.beans.support.PropertyComparator;
import org.springframework.util.StringUtils;

import com.csc.fsg.life.biz.bo.BusinessObjectException;
import com.csc.fsg.life.biz.exception.BusinessException;
import com.csc.fsg.life.biz.exception.BusinessMessage;
import com.csc.fsg.life.biz.service.ServiceManagerException;
import com.csc.fsg.life.biz.service.ServiceParam;
import com.csc.fsg.life.pplus.arch.bo.AprpfModel;
import com.csc.fsg.life.pplus.arch.bo.AprpfModelImpl;
import com.csc.fsg.life.pplus.arch.bo.InquiryRequest;
import com.csc.fsg.life.pplus.arch.bo.Producer;
import com.csc.fsg.life.pplus.context.PPlusUserContext;
import com.csc.fsg.life.pplus.producer.bo.ProducerPaymentRecords;
import com.csc.fsg.life.pplus.producer.bo.ProducerPaymentRecordsApayOccursData;
import com.csc.fsg.life.webapp.pplus.producer.LicenseIndicatorUtility;
import com.csc.fsg.life.webapp.util.FacesErrorUtil;
import com.csc.fsg.life.webapp.util.FacesUtils;
import com.csc.fsg.life.webapp.util.SelectHelper;

public class PendingPayCustomBackingBean extends PendingPayBackingBean {

	private FacesErrorUtil errorUtil = null;
	private InquiryRequest inquiryRequest; 
	private String cpyCde;
	private String agentId;
	private String page = "";
	private boolean accountVisible = false;
	private boolean paymentSourceVisible;
	private boolean writingAgentIdVisible;
	private boolean writingAgentProfVisible;
	private boolean amountPaidVisible;
	private boolean paymentAccountVisible;
	private boolean debitCreditCodeVisible;
	private String  primaryAccountVisible; 
	private String  netPendingPay;	
	
	
	public PendingPayCustomBackingBean()
	{
		errorUtil = new FacesErrorUtil("com.csc.fsg.life.webapp.pplus.financials.PendingPayCustom");
	}
		
	TreeMap <String, String> policy = new TreeMap<String, String>();
	public void init()throws BusinessException
	{
		if (isInitialized())
			return;
		super.init();
		Producer p = ((PPlusUserContext)getUserContext()).getCurrentProducer();
		cpyCde=p.getCompanyCode();
		agentId = p.getProducerId();

		if(producerPaymentRecords==null)
			producerPaymentRecords = (ProducerPaymentRecords)getBean("producerPaymentRecords");
		
		AprpfModel requestData = (AprpfModelImpl) getBean("aprpfModel");
		requestData.setCompanyCode(cpyCde);
		requestData.setAgentId(agentId);
		requestData.setProductType("");
		AprpfModel apptloaModel = (AprpfModel)getPendingPayService().getNextPayDate(requestData,
				(PPlusUserContext) getUserContext());
		if(apptloaModel!=null)
			setNextSchDate(apptloaModel.getNextPayDate());
		if(page.equalsIgnoreCase("")){
			getAgentPaymentRecords();
			if(producerPaymentRecords!=null){
				if (producerPaymentRecords.getMoreOccursIndicator().equals("Y"))
					errorUtil.addBundleMessage("search_refinement_required");
			}
		}
		if(page.equalsIgnoreCase("PendingPayDetail"))
		{
			displayEventDetail(getProducerPaymentRecordsApayOccursDataSelectedObject());
		}
	}

	public String getAgentPaymentRecords()
	{
		try{
			
			ProducerPaymentRecords	producerPayRecords=(ProducerPaymentRecords)getBean("producerPaymentRecords");	
			//Set the table scroller to initial state
			producerPaymentRecordsApayOccursDataDataClearSelectedPage();
			ServiceParam param = buildServiceParam();
			inquiryRequest = (InquiryRequest)getBean("inquiryRequest");			
			inquiryRequest.setHistoryAgentId(agentId);
			inquiryRequest.setCompanyCode(cpyCde);
			inquiryRequest.init(getUserContext());
			producerPaymentRecords = (ProducerPaymentRecords)getBean("producerPaymentRecords");			
			inquiryRequest.setAgentType(getLowLevelSearchType());			
			if(getSearchType().equalsIgnoreCase("SV")){
				inquiryRequest.setPayHoldIndicator("N");				
				inquiryRequest.setFunctionType(getDateSearchType());				
				if(getEventList()!=null)
					inquiryRequest.setTransId(getEventList());
				
				if(getStartDate()!=null)
				inquiryRequest.setStartDate(getStartDate());
				if(getEndDate()!=null)
					inquiryRequest.setEndDate(getEndDate());
				
				inquiryRequest.setAgentType(getLowLevelSearchType());
				if(getAccount()!=null)
					inquiryRequest.setHistoryPolicyNumber(getAccount());
				
				inquiryRequest.setAgentFileCode(null);
				inquiryRequest.setPolicyFileCode(null);	
				producerPayRecords = (ProducerPaymentRecords)getPendingPayService().inquire(param, inquiryRequest);
				
				setAgntPriAcctBal(new Double(producerPayRecords.getAgntPriAcctBal()));
				setNetPendPayBal(new Double(producerPayRecords.getNetPendPayBal()));	
				
				for(ProducerPaymentRecordsApayOccursData record : producerPayRecords.getProducerPaymentRecordsApayOccursData()){
					if(record.getHeldIndicator().trim().equalsIgnoreCase(""))
						record.setPaidAgentNumber(record.getPaidAgentNumber().substring(record.getPaidAgentNumber().length()-3));
						producerPaymentRecords.getProducerPaymentRecordsApayOccursData().add(record);
					}
				//29826
				fetchLicenseIndicator(producerPayRecords);
			}
			
			else if(getSearchType().equalsIgnoreCase("SH")){
				inquiryRequest.setPayHoldIndicator("Y");				
				inquiryRequest.setFunctionType(getDateSearchType());				
				if(getEventList()!=null)
					inquiryRequest.setTransId(getEventList());
				if(getStartDate()!=null)
					inquiryRequest.setStartDate(getStartDate());
					if(getEndDate()!=null)
						inquiryRequest.setEndDate(getEndDate());
				inquiryRequest.setAgentType(getLowLevelSearchType());
				if(getAccount()!=null)
					inquiryRequest.setHistoryPolicyNumber(getAccount());
				inquiryRequest.setAgentFileCode(null);
				inquiryRequest.setPolicyFileCode(null);	
				producerPayRecords = (ProducerPaymentRecords)getPendingPayService().inquire(param, inquiryRequest);
				
				setAgntPriAcctBal(new Double(producerPayRecords.getAgntPriAcctBal()));
				setNetPendPayBal(new Double(producerPayRecords.getNetPendPayBal()));	
				for(ProducerPaymentRecordsApayOccursData record : producerPayRecords.getProducerPaymentRecordsApayOccursData()){
					if(record.getHeldIndicator().trim().equalsIgnoreCase("H"))
						record.setPaidAgentNumber(record.getPaidAgentNumber().substring(record.getPaidAgentNumber().length()-3));
						producerPaymentRecords.getProducerPaymentRecordsApayOccursData().add(record);
					}
				
				//29826
				fetchLicenseIndicator(producerPayRecords);
			}
			
			else
			{
			if(getLowLevelSearchType().equalsIgnoreCase("A"))
				setAccount("");
			inquiryRequest.setFunctionType(getDateSearchType());
			if(getEventList()!=null)
			inquiryRequest.setTransId(getEventList());
			if(getStartDate()!=null)
				inquiryRequest.setStartDate(getStartDate());
				if(getEndDate()!=null)
					inquiryRequest.setEndDate(getEndDate());
			inquiryRequest.setPayHoldIndicator("");
			inquiryRequest.setAgentType(getLowLevelSearchType());
			if(getAccount()!=null)
			inquiryRequest.setHistoryPolicyNumber(getAccount());
			producerPayRecords = (ProducerPaymentRecords)getPendingPayService().inquire(param, inquiryRequest);
			
			setAgntPriAcctBal(new Double(producerPayRecords.getAgntPriAcctBal()));
			setNetPendPayBal(new Double(producerPayRecords.getNetPendPayBal()));	
				
				for(ProducerPaymentRecordsApayOccursData record : producerPayRecords.getProducerPaymentRecordsApayOccursData()){
						record.setPaidAgentNumber(record.getPaidAgentNumber().substring(record.getPaidAgentNumber().length()-3));
						producerPaymentRecords.getProducerPaymentRecordsApayOccursData().add(record);
					}
				
				
			//Set the table scroller to initial state when moving on a new tab
			producerPaymentRecordsApayOccursDataDataClearSelectedPage();
			//Set the suggestion list
			setPolicyTypeSuggestions();
//			if(getSearchType().equalsIgnoreCase("SH")||getSearchType().equalsIgnoreCase("SV")){
//				primaryAccountVisible = producerPayRecords.getAgntPriAcctBal();
//				netPendingPay = producerPayRecords.getNetPendPayBal();
				
//				setAgntPriAcctBal(new Double(producerPayRecords.getAgntPriAcctBal()));
//				setNetPendPayBal(new Double(producerPayRecords.getNetPendPayBal()));	
//			}
//			else{
//				primaryAccountVisible = producerPaymentRecords.getAgntPriAcctBal();
//				netPendingPay = producerPaymentRecords.getNetPendPayBal();
//				if(producerPaymentRecords.getAgntPriAcctBal().trim().length()!=0)
//					setAgntPriAcctBal(new Double(producerPaymentRecords.getAgntPriAcctBal()));
//				if(producerPaymentRecords.getNetPendPayBal().trim().length()!=0)
//					setNetPendPayBal(new Double(producerPaymentRecords.getNetPendPayBal()));
//			}
			
			//29826
			fetchLicenseIndicator(producerPayRecords);
		 }
		}
		catch (BusinessException e) {
	 		String errorCode = ((BusinessMessage)(e.getMessages().get(0))).getCode();
	 		if(!errorCode.equalsIgnoreCase("C567"))
	 			FacesUtils.addErrorMessages(e);
			return "failure";
		}catch (Exception e) {
			e.printStackTrace();

			String message = "Error ocurred while processing: "
					+ e.getMessage();
			FacesUtils.addErrorMessage(message);
			return "failure";
		}
		return "success";
	}

	private String validate() {
		if(startDate!=null && endDate!=null){
			if(getStartDate().after(getEndDate())){
				FacesUtils.addErrorMessage( "endDate" , errorUtil.getMessage("end_date_le_begin_date") );
				return "failure";
			}
		}
		return "success";
	}

	
	/**
	 * Value Change Event for the Row clicked by user.
	 * @return 
	 */
	public void producerPaymentRecordsApayOccursDataSelectedRowChanged(
			ValueChangeEvent event) throws ServiceManagerException,
			BusinessException {

		UIComponent component = event.getComponent();
		if (component instanceof UIInput) {
			UIInput input = (UIInput) component;
			input.updateModel(FacesContext.getCurrentInstance());
		}
		if (getProducerPaymentRecordsApayOccursDataSelectedObject() != null){
			page = "PendingPayDetail" ;				
			displayEventDetail(getProducerPaymentRecordsApayOccursDataSelectedObject());
		}
		if (event.getNewValue() == "") {
			setProducerPaymentRecordsApayOccursDataSelectedRows(String.valueOf(event
					.getOldValue()));
		}

		FacesContext.getCurrentInstance().getApplication()
		.getNavigationHandler().handleNavigation(
				FacesContext.getCurrentInstance(), null,
				page);
		FacesContext.getCurrentInstance().renderResponse();	
	}
	
	private String displayEventDetail(
			ProducerPaymentRecordsApayOccursData producerPaymentRecordsApayOccursDataSelectedObj) throws BusinessObjectException {
	
		this.producerPaymentRecordsApayOccursData = producerPaymentRecordsApayOccursDataSelectedObj;
		setEventId(producerPaymentRecordsApayOccursData.getTransId());
		List<SelectItem> events = getEventListOptions();
		for(SelectItem selectedEvent : events){
			if(selectedEvent.getValue().equals(getEventId())){
				setTransId(selectedEvent.getLabel());
				break;
			}
		}
		return "PendingPayDetail";
	}
	
	public String backToPPay(){
		return "PENDINGPAY";
	}

	public boolean isAccountVisible() {
		return accountVisible;
	}
	
	public boolean isPaymentSourceVisible() {
		return paymentSourceVisible;
	}

	public boolean isWritingAgentIdVisible() {
		return writingAgentIdVisible;
	}
	
	public boolean isAmountPaidVisible() {
		return amountPaidVisible;
	}
	
	public boolean isWritingAgentProfVisible() {
		return writingAgentProfVisible;
	}
	
	public boolean isPaymentAccountVisible() {
		return paymentAccountVisible;
	}
	
	public boolean isDebitCreditCodeVisible() {
		return debitCreditCodeVisible;
	}

	/**
	 * Get a list of suggestions for PolicySuggestions.
	 *
	 * @param partialInput
	 *        The partial input accumulated in the text control associated with 
	 *        the suggestion box, from which this method call is originating.
	 *
	 * @return The list of items used to populate the suggestion box
	 *         associated with PolicySuggestions.   
	 */
		
	@Override
	public List<SelectItem> getAccountSuggestions(Object partialInput)
	{
		policyDisplayValue = null;
		
		List<SelectItem> visibleOptions = new ArrayList<SelectItem>();
		String input = (String) partialInput;
		
		if (StringUtils.hasText(input))
		{
			List<SelectItem> allOptions = setPolicyTypeSuggestions();
			if (input.matches("^[\\*]+$"))
			{
				visibleOptions.addAll(allOptions);
			}
			else
			{
				input = input.toUpperCase();
				for (SelectItem option : allOptions)
					if (option.getLabel().toUpperCase().startsWith(input))
						visibleOptions.add(option);
			}
			
			PropertyComparator.sort(visibleOptions, new MutableSortDefinition("label", true, true));
		}
		
		policySuggestions = visibleOptions;
		return visibleOptions;
	}	
 
   /**
	 * Respond to row selection in the suggestion box associated 
	 * with PolicyTypeSuggestions.   
	 * <p>
	 * This method should be overridden in a subclass, in order to provide 
	 * a meaningful response.
     * @return 
	 */

	public List <SelectItem> setPolicyTypeSuggestions()
	{
		try
		{			
			for(ProducerPaymentRecordsApayOccursData record: producerPaymentRecords.getProducerPaymentRecordsApayOccursData()){
					String polNum = record.getPolicyNumber();
					policy.put(polNum, polNum);
			}			
		}
		catch (IndexOutOfBoundsException e)
		{
			FacesUtils.addErrorMessage(e.toString());
			e.printStackTrace();
		}
		return SelectHelper.setUpSelectItem(policy);
	}
	
	
	public void setSelectedAccount()
	{
		try
		{
			SelectItem selectedRow = (SelectItem) policySuggestions.get(selectedAccountSuggestionIndex);
			setAccount((String) selectedRow.getValue());
		}
		catch (IndexOutOfBoundsException e)
		{
			FacesUtils.addErrorMessage(e.toString());
			e.printStackTrace();
		}
		
	}
	
	
	public void fetchLicenseIndicator(ProducerPaymentRecords paymentRecords){
		LicenseIndicatorUtility utility=new LicenseIndicatorUtility();
		String ulIndicator;
		if(utility.getPropertySwitch()){
			for(int i=0; i<paymentRecords.getProducerPaymentRecordsApayOccursData().size(); i++){
				ulIndicator=null;
				if(paymentRecords.getProducerPaymentRecordsApayOccursData().get(i).getLicenseErrorCode()!=null){
					ulIndicator=utility.getLicenseIndicator(paymentRecords.getProducerPaymentRecordsApayOccursData().get(i).getLicenseErrorCode());
					if(ulIndicator!=null){
						try {
							paymentRecords.getProducerPaymentRecordsApayOccursData().get(i).setLicenseErrorCode(ulIndicator);
						} catch (BusinessObjectException e) {
							log.error("Error :PendingPay : fetchLicenseIndicator: "+e);
						}
					}
				}
			}
		}
	}
	
}

