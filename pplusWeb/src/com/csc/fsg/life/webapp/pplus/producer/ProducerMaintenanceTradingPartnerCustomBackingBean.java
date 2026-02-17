package com.csc.fsg.life.webapp.pplus.producer;

import java.util.List;

import javax.faces.component.UIComponent;
import javax.faces.component.UIInput;
import javax.faces.context.FacesContext;

import com.csc.fsg.life.biz.bo.BusinessObjectException;
import com.csc.fsg.life.biz.exception.BusinessException;
import com.csc.fsg.life.biz.service.ServiceParam;
import com.csc.fsg.life.dao.dataaccessor.DAOUtils;
import com.csc.fsg.life.pplus.arch.bo.InquiryRequest;
import com.csc.fsg.life.pplus.arch.bo.Producer;
import com.csc.fsg.life.pplus.arch.service.ProducerInqChgDelService;
import com.csc.fsg.life.pplus.arch.service.ProducerTemplateAddInitService;
import com.csc.fsg.life.pplus.context.PPlusUserContext;
import com.csc.fsg.life.pplus.producer.bo.AgentPersonal;
import com.csc.fsg.life.pplus.producer.bo.AgentPersonalBrokerDealerData;
import com.csc.fsg.life.webapp.util.FacesErrorUtil;
import com.csc.fsg.life.webapp.util.FacesUtils;

/**
 * Basic backing bean for the ProducerMaintenanceTradingPartner event.
 */
public class ProducerMaintenanceTradingPartnerCustomBackingBean extends
		ProducerMaintenanceTradingPartnerBackingBean {

	
	// Agent Inquiry
	InquiryRequest inquiryRequest;

	private String cpyCode;
	private String agentId;
	private String result;

	private FacesErrorUtil errorUtil = null;
	/**
	 * Default constructor.
	 */
	public ProducerMaintenanceTradingPartnerCustomBackingBean()
	{
		errorUtil = new FacesErrorUtil("com.csc.fsg.life.webapp.pplus.producer.ProducerMaintenanceTradingPartnerCustom");
	}
	public void init() throws BusinessException {
		// Call framework first.
		super.init();
		PPlusUserContext context = (PPlusUserContext) getUserContext();
		Producer p = context.getCurrentProducer();
		cpyCode = p.getCompanyCode();
		agentId = p.getProducerId();
		
		if (operation == null)
			setOperation("INQUIRY");

		if (getOperation().equalsIgnoreCase("INQUIRY"))
			fetchProducer();
	}

	public String fetchProducer() throws BusinessObjectException {
		// delegate to business service for fetch processing
		try {
			ServiceParam param = buildServiceParam();

			inquiryRequest = (InquiryRequest)getBean("inquiryRequest");
			inquiryRequest.init(getUserContext());

			inquiryRequest.setCompanyCode(cpyCode);
			inquiryRequest.setAgentId(DAOUtils.getJustifiedString(agentId, 10));

			agentPersonal = (AgentPersonal)((ProducerTemplateAddInitService)getService("producerTemplateAddInitService"))
					.inquireAgent(param, inquiryRequest);
			setOperation("INQUIRY");
			if (agentPersonal != null) {
				System.out.println("AgentPersonal: " + agentPersonal);
			}

		} catch (BusinessException e) {
			e.printStackTrace();
			FacesUtils.addErrorMessages(e);
			return "failure";
		} catch (Exception e) {
			e.printStackTrace();

			String message = "Error ocurred while processing: "
					+ e.getMessage();
			FacesUtils.addErrorMessage(message);
			return "failure";
		}finally{
			if(agentPersonal==null){
				agentPersonal = (AgentPersonal)getBean("agentPersonal");
				agentPersonal.init(getUserContext());
			}
			agentPersonalBrokerDealerData = agentPersonal
			.createAgentPersonalBrokerDealerData();
		}
		return "success";
	}
	
	public void agentPersonalBrokerDealerDataSelectedRowChanged(javax.faces.event.ValueChangeEvent event) throws BusinessObjectException {
		UIComponent component = event.getComponent();
		if (component instanceof UIInput) {
			UIInput input = (UIInput) component;
			input.updateModel(FacesContext.getCurrentInstance());
		}
		
		if(getAgentPersonalBrokerDealerDataSelectedObject()!=null){
			agentPersonalBrokerDealerData.setClearinghouseName(getAgentPersonalBrokerDealerDataSelectedObject().getClearinghouseName());
			agentPersonalBrokerDealerData.setTradePartnerIdNum(getAgentPersonalBrokerDealerDataSelectedObject().getTradePartnerIdNum());
			agentPersonalBrokerDealerData.setStartDate(getAgentPersonalBrokerDealerDataSelectedObject().getStartDate());
			agentPersonalBrokerDealerData.setEendDate(getAgentPersonalBrokerDealerDataSelectedObject().getEendDate());
		}
		setOperation("UPDATE");
		if(event.getNewValue()==""){
			setAgentPersonalBrokerDealerDataSelectedRows(String.valueOf(event.getOldValue()));
		}
		
		FacesContext.getCurrentInstance().getApplication().getNavigationHandler().handleNavigation(FacesContext.getCurrentInstance(),null,"TRADINGPARTNERI");

		FacesContext.getCurrentInstance().renderResponse();
	}
	
	public String processDelete(){
		setOperation("DELETE");
		result = processSubmit();
		return result;
	}
	
	public String processSubmit(){
		
		if(getOperation().equalsIgnoreCase("ADD") || getOperation().equalsIgnoreCase("UPDATE")){
			result = validate();
			if(result.equalsIgnoreCase("failure"))
				return result;
		}
		
		try {
			ServiceParam param = buildServiceParam();
		
			if(!getAgentPersonalBrokerDealerDataSelectedRows().equalsIgnoreCase(""))
				agentPersonal.getAgentPersonalBrokerDealerData().remove(getAgentPersonalBrokerDealerDataSelectedObject());
			
			if(getOperation().equalsIgnoreCase("ADD") || getOperation().equalsIgnoreCase("UPDATE"))
				agentPersonal.getAgentPersonalBrokerDealerData().add(agentPersonalBrokerDealerData);

			((ProducerInqChgDelService)getService("producerInqChgDelService")).update(param, agentPersonal);
			
			
			setOperation("INQUIRY");
			setFieldChangeInd(false);
			FacesUtils.addInfoMessage(baseErrorUtil.getMessage("transaction_successful"));
			FacesUtils.resetManagedBean("ProducerMaintenanceTradingPartnerBackingBean");
				
		} catch (BusinessException e) {
			e.printStackTrace();
			FacesUtils.addErrorMessages(e);
			return "failure";
		} catch (Exception e) {
			e.printStackTrace();

			String message = "Error ocurred while processing: "
					+ e.getMessage();
			FacesUtils.addErrorMessage(message);
			return "failure";
		}
		return "success";
	}
	

	public String validate() {
		String rowIndex = getAgentPersonalBrokerDealerDataSelectedRows();
		List brokerDealerRecords = getAgentPersonalBrokerDealerDataTableModel();

		if (agentPersonalBrokerDealerData.getClearinghouseName().trim().length() == 0) {
			FacesUtils.addErrorMessage("agentPersonalBrokerDealerDataClearinghouseName",
					errorUtil.getMessage("invalid_clearing_house"));
		}

		if (agentPersonalBrokerDealerData.getTradePartnerIdNum().trim().length() == 0) {
			FacesUtils.addErrorMessage("agentPersonalBrokerDealerDataTradePartnerIdNum",
					errorUtil.getMessage("invalid_trading_partner_id"));
		}
		//Begin ** SPR 153 ** VA ** Rel 8.02 ** 8/1/08
		if(agentPersonalBrokerDealerData.getEendDate()== null)	{
			FacesUtils.addErrorMessage("agentPersonalBrokerDealerDataEendDate",
					errorUtil.getMessage("no_end_dte"));
		}
		
		if(agentPersonalBrokerDealerData.getStartDate()== null){
			FacesUtils.addErrorMessage("agentPersonalBrokerDealerDataStartDate",
					errorUtil.getMessage("no_strt_dte"));
		}
		
		if(agentPersonalBrokerDealerData.getEendDate()!=null && agentPersonalBrokerDealerData.getStartDate()!= null){
			if (agentPersonalBrokerDealerData.getEendDate().before(agentPersonalBrokerDealerData.getStartDate())) {
				FacesUtils.addErrorMessage("agentPersonalBrokerDealerDataEendDate",
						errorUtil.getMessage("end_dte_lt_strt_dte"));
			}
		}
		//End ** SPR 153 ** VA ** Rel 8.02 ** 8/1/08
		for (int i = 0; i < brokerDealerRecords.size(); i++) {
			AgentPersonalBrokerDealerData brokerDealerData = (AgentPersonalBrokerDealerData) brokerDealerRecords
					.get(i);
			// First check if clearing house number already exist
			if (brokerDealerData.getClearinghouseName().equalsIgnoreCase(
					agentPersonalBrokerDealerData.getClearinghouseName())) {
				// If no row is selected
				if (rowIndex == null || rowIndex.trim().length() == 0) {
					FacesUtils.addErrorMessage("agentPersonalBrokerDealerDataClearinghouseName",
							errorUtil.getMessage("existing_clearing_house"));
				}
			}
		}

		if (FacesUtils.hasErrorMessages())
			return "failure";

		return "success";

	}
	
	public String processAdd() throws BusinessObjectException{
		agentPersonalBrokerDealerData = agentPersonal.createAgentPersonalBrokerDealerData();
		setOperation("ADD");
		setAgentPersonalBrokerDealerDataSelectedRows("");
		return "TRADINGPARTNERI";
	}
	
	public String processCancel() {
		FacesUtils.resetManagedBean("ProducerMaintenanceTradingPartnerBackingBean");
		return "TRADINGPARTNERI";
	}
	
	

}