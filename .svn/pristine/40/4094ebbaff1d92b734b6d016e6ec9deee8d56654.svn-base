package com.csc.fsg.life.webapp.pplus.financials;

import javax.faces.component.UIComponent;
import javax.faces.component.UIInput;
import javax.faces.context.FacesContext;
import javax.faces.event.ValueChangeEvent;

import com.csc.fsg.life.biz.bo.BusinessObjectException;
import com.csc.fsg.life.biz.exception.BusinessException;
import com.csc.fsg.life.biz.service.ServiceManagerException;
import com.csc.fsg.life.biz.service.ServiceParam;
import com.csc.fsg.life.dao.dataaccessor.DAOUtils;
import com.csc.fsg.life.pplus.arch.bo.InquiryRequest;
import com.csc.fsg.life.pplus.arch.bo.Producer;
import com.csc.fsg.life.pplus.arch.service.ProducerInqChgDelService;
import com.csc.fsg.life.pplus.arch.service.ProducerTemplateAddInitService;
import com.csc.fsg.life.pplus.context.PPlusUserContext;
import com.csc.fsg.life.pplus.producer.bo.AgentPersonal;
import com.csc.fsg.life.pplus.producer.bo.AgentPersonalMiscellaneousDeductions;
import com.csc.fsg.life.webapp.util.FacesErrorUtil;
import com.csc.fsg.life.webapp.util.FacesUtils;

public class ProducerFinancialDeductionCustomBackingBean extends
		ProducerFinancialDeductionBackingBean{

	// Agent Inquiry
	InquiryRequest inquiryRequest;

	private String cpyCode;
	private String agentId;
	private String result;
	
	private FacesErrorUtil errorUtil = null;
	/**
	 * Default constructor.
	 */
	public ProducerFinancialDeductionCustomBackingBean()
	{
		errorUtil = new FacesErrorUtil("com.csc.fsg.life.webapp.pplus.financials.ProducerFinancialDeductionCustom");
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
// SHK 11/3/2011 123941
//				System.out.println("AgentPersonal: " + agentPersonal);
// SHK 11/3/2011 123941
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
			agentPersonalMiscellaneousDeductions = agentPersonal
			.createAgentPersonalMiscellaneousDeductions();
		}
		return "success";
	}

	/**
	 * Value Change Event for the Row clicked by user.	
	 */
	public void agentPersonalMiscellaneousDeductionsSelectedRowChanged(ValueChangeEvent event) throws ServiceManagerException, BusinessException
	{
		UIComponent component = event.getComponent();
		if (component instanceof UIInput) {
			UIInput input = (UIInput) component;
			input.updateModel(FacesContext.getCurrentInstance());
		}
		
		if(getAgentPersonalMiscellaneousDeductionsSelectedObject()!=null){
			agentPersonalMiscellaneousDeductions.setBeginDeductionDate(getAgentPersonalMiscellaneousDeductionsSelectedObject().getBeginDeductionDate());
			agentPersonalMiscellaneousDeductions.setEndDeductionDate(getAgentPersonalMiscellaneousDeductionsSelectedObject().getEndDeductionDate());
			agentPersonalMiscellaneousDeductions.setNextDeductionDate(getAgentPersonalMiscellaneousDeductionsSelectedObject().getNextDeductionDate());
			agentPersonalMiscellaneousDeductions.setDeductionAmount(getAgentPersonalMiscellaneousDeductionsSelectedObject().getDeductionAmount());
			agentPersonalMiscellaneousDeductions.setDeductionDescription(getAgentPersonalMiscellaneousDeductionsSelectedObject().getDeductionDescription());
			agentPersonalMiscellaneousDeductions.setDeductionType(getAgentPersonalMiscellaneousDeductionsSelectedObject().getDeductionType());
			agentPersonalMiscellaneousDeductions.setFrequencyCode(getAgentPersonalMiscellaneousDeductionsSelectedObject().getFrequencyCode());
			
		}
		
		setOperation("UPDATE");
		if(event.getNewValue()==""){
			setAgentPersonalMiscellaneousDeductionsSelectedRows(String.valueOf(event.getOldValue()));
		}
		
		FacesContext.getCurrentInstance().getApplication().getNavigationHandler().handleNavigation(FacesContext.getCurrentInstance(),null,"DEDUCTIONS");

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
		
			if(!getAgentPersonalMiscellaneousDeductionsSelectedRows().equalsIgnoreCase(""))
				agentPersonal.getAgentPersonalMiscellaneousDeductions().remove(getAgentPersonalMiscellaneousDeductionsSelectedObject());
			
			if(getOperation().equalsIgnoreCase("ADD") || getOperation().equalsIgnoreCase("UPDATE"))
				agentPersonal.getAgentPersonalMiscellaneousDeductions().add(agentPersonalMiscellaneousDeductions);

			((ProducerInqChgDelService)getService("producerInqChgDelService")).update(param, agentPersonal);
			
			setOperation("INQUIRY");
			setFieldChangeInd(false);
			FacesUtils.resetManagedBean("ProducerFinancialDeductionBackingBean");
				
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
	
	private String validate() {

		if (getOperation().equalsIgnoreCase("ADD") 
	    &&  agentPersonal.getAgentPersonalMiscellaneousDeductions().size() >= 10) {
			FacesUtils.addErrorMessage(errorUtil.getMessage("max_misc_deduction"));
			setOperation("MaxDeductions");
			return "failure";
		}

		if (agentPersonalMiscellaneousDeductions.getDeductionType().trim().equalsIgnoreCase("")) {
			FacesUtils.addErrorMessage("agentPersonalMiscellaneousDeductionsDeductionType",errorUtil.getMessage("invalid_deduction_type"));
			return "failure";
		}else if (getOperation().equalsIgnoreCase("ADD")) {
			for (int i = 0; i < agentPersonal.getAgentPersonalMiscellaneousDeductions().size(); i++) {
				AgentPersonalMiscellaneousDeductions agtPersonalDed = (AgentPersonalMiscellaneousDeductions)agentPersonal.getAgentPersonalMiscellaneousDeductions().get(i);
				if (agtPersonalDed.getDeductionType().equalsIgnoreCase(agentPersonalMiscellaneousDeductions.getDeductionType())) {
// SHK 11/3/2011 123941
					if ((agtPersonalDed.getEndDeductionDate() == null) || agtPersonalDed.getEndDeductionDate().after(agentPersonalMiscellaneousDeductions.getBeginDeductionDate())) {
						FacesUtils.addErrorMessage("agentPersonalMiscellaneousDeductionsDeductionType",errorUtil.getMessage("deduction_exists"));
						return "failure";
					}
// SHK 11/3/2011 123941
				}
			}
		}

		if (agentPersonalMiscellaneousDeductions.getFrequencyCode().trim().equalsIgnoreCase("")) {
			FacesUtils.addErrorMessage("agentPersonalMiscellaneousDeductionsFrequencyCode",errorUtil.getMessage("invalid_freq"));
			return "failure";
		}
		
		if(agentPersonalMiscellaneousDeductions.getDeductionAmount().equals(Double.valueOf("0")) || agentPersonalMiscellaneousDeductions.getDeductionAmount().isNaN()){
			FacesUtils.addErrorMessage("agentPersonalMiscellaneousDeductionsDeductionAmount",errorUtil.getMessage("invalid_deduction_amt"));
			return "failure";
		}
		
		if(agentPersonalMiscellaneousDeductions.getBeginDeductionDate()==null || agentPersonalMiscellaneousDeductions.getBeginDeductionDate().toString().trim().equalsIgnoreCase("")){
			FacesUtils.addErrorMessage("agentPersonalMiscellaneousDeductionsBeginDeductionDate",errorUtil.getMessage("invalid_beg_dte"));
			return "failure";
// SHK
		}else if(agentPersonalMiscellaneousDeductions.getEndDeductionDate()==null || agentPersonalMiscellaneousDeductions.getEndDeductionDate().toString().trim().equalsIgnoreCase("")){
/*			FacesUtils.addErrorMessage("agentPersonalMiscellaneousDeductionsEndDeductionDate",errorUtil.getMessage("invalid_end_dte"));
			return "failure";
*/
// SHK
		}else if(agentPersonalMiscellaneousDeductions.getEndDeductionDate().before(agentPersonalMiscellaneousDeductions.getBeginDeductionDate())){
			FacesUtils.addErrorMessage("agentPersonalMiscellaneousDeductionsEndDeductionDate",errorUtil.getMessage("end_dte_lt_beg_dte"));
			return "failure";
        }
		
		return "success";
	}
	
	public String processAdd() throws BusinessObjectException{
		agentPersonalMiscellaneousDeductions = agentPersonal.createAgentPersonalMiscellaneousDeductions();
		setOperation("ADD");
		setAgentPersonalMiscellaneousDeductionsSelectedRows("");
		return "DEDUCTIONS";
	}
	
	/**
	 * Reset the page to its initial state
	 */
	public String processCancel(){
		FacesUtils.resetManagedBean("ProducerFinancialDeductionBackingBean");
		return "DEDUCTIONS";
	}
}
