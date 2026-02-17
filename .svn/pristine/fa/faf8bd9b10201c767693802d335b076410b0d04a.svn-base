package com.csc.fsg.life.webapp.pplus.template;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

import com.csc.fsg.life.biz.bo.BusinessObjectException;
import com.csc.fsg.life.biz.exception.BusinessException;
import com.csc.fsg.life.biz.service.ServiceManagerException;
import com.csc.fsg.life.biz.service.ServiceParam;
import com.csc.fsg.life.dao.dataaccessor.DAOUtils;
import com.csc.fsg.life.pplus.arch.bo.AgreementCustom;
import com.csc.fsg.life.pplus.arch.bo.ContractCustom;
import com.csc.fsg.life.pplus.arch.bo.InquiryRequest;
import com.csc.fsg.life.pplus.arch.service.AgreementTemplateMaintenanceService;
import com.csc.fsg.life.pplus.arch.service.ContractTemplateMaintenanceService;
import com.csc.fsg.life.pplus.producer.bo.AgentCommissionTemplates;
import com.csc.fsg.life.pplus.producer.bo.AgentCommissionTemplatesAcrData;
import com.csc.fsg.life.pplus.template.bo.ContractsTemplate;
import com.csc.fsg.life.pplus.template.bo.ContractsTemplateContracts;
import com.csc.fsg.life.webapp.util.FacesErrorUtil;
import com.csc.fsg.life.webapp.util.FacesUtils;


public class TemplateContractsAgreementsCustomBackingBean extends TemplateContractsAgreementsBackingBean{

	private FacesErrorUtil errorUtil = null;
	List<AgentCommissionTemplatesAcrData> agreementsList = new ArrayList<AgentCommissionTemplatesAcrData>();
	List<ContractsTemplateContracts> contractsList = new ArrayList<ContractsTemplateContracts>();
	
	public TemplateContractsAgreementsCustomBackingBean()
	{
		errorUtil = new FacesErrorUtil("com.csc.fsg.life.webapp.pplus.template.TemplateContractsAgreementsCustom");
	}

	public void init() throws BusinessException{
		if(isInitialized())
			return;
		
		super.init();
		
		if(getOperation()==null)
			setOperation("INITIALIZED");
		
		fetchContracts();
	}

	/**
	 * fetch the contracts for the template
	 */
	private void fetchContracts() {
		try{
			ServiceParam param = buildServiceParam();
			
			InquiryRequest inquiryRequest = (InquiryRequest)getBean("inquiryRequest");
			inquiryRequest.init(getUserContext());
			inquiryRequest.setCompanyCode(getUserContext().getCompanyCode());
			inquiryRequest.setAgentId(DAOUtils.getJustifiedString(getTemplateId().trim(),10));
			
			ContractsTemplate contractsTemplate = (ContractsTemplate)((ContractTemplateMaintenanceService)getService("contractTemplateMaintenanceService")).inquireContracts(param, inquiryRequest);
			contractsList = contractsTemplate.getContractsTemplateContracts();
			if(!contractsTemplate.getContractsTemplateContracts().isEmpty()){
				for (Iterator<ContractsTemplateContracts> iterator = contractsList.iterator(); iterator
						.hasNext();) {
					ContractsTemplateContracts contractsTemplateContracts = iterator.next();
					ContractCustom contract = (ContractCustom)getBean("contractCustom");
					contract.setContractType(contractsTemplateContracts.getContractType());
					contract.setEffectiveDate(contractsTemplateContracts.getEffectiveDate());
					contract.setIsSelected(false);
					contract.setStatusCode(contractsTemplateContracts.getStatusCode());
					contract.setUserContext(getUserContext());
					contractCustom.add(contract);
				}
			}
		} catch (ServiceManagerException e) {
			e.printStackTrace();
		} catch (BusinessException e) {
			e.printStackTrace();
		}
	}
	
	/**
	 * fetch the agreements for the template and 
	 * display them on the basis of the selected contracts
	 * @return
	 * @throws BusinessObjectException
	 */
	public String displayAgreements() throws BusinessObjectException
	{
		// delegate to business service for fetch processing
		try{
			ServiceParam param = buildServiceParam();
			
			List<String> selectedContractsList = new ArrayList<String>();
			getSelectedContracts(selectedContractsList);
			if(selectedContractsList.isEmpty()){
				FacesUtils.addErrorMessage(errorUtil.getMessage("missing_contract"));
				return"";
			}
			
			agreementCustom.clear();
			InquiryRequest inquiryRequest = (InquiryRequest)getBean("inquiryRequest");
			inquiryRequest.init(getUserContext());
			
			inquiryRequest.setCompanyCode(getUserContext().getCompanyCode());
			inquiryRequest.setAgentId(DAOUtils.getJustifiedString(getTemplateId().trim(), 10));
			
			AgentCommissionTemplates agentCommissionTemplates = (AgentCommissionTemplates)((AgreementTemplateMaintenanceService)getService("agreementTemplateMaintenanceService")).inquire(param, inquiryRequest);
			setOperation("CONTRACTS");
			setAgreementsSelected(false);
			agreementsList = agentCommissionTemplates.getAgentCommissionTemplatesAcrData();
			for (Iterator<AgentCommissionTemplatesAcrData> iterator = agreementsList.iterator(); iterator
					.hasNext();) {
				AgentCommissionTemplatesAcrData agentCommissionTemplatesAcrData = iterator.next();
				if(selectedContractsList.contains(agentCommissionTemplatesAcrData.getContractTypeCode())){
					AgreementCustom agreement = (AgreementCustom)getBean("agreementCustom"); 
					agreement.setAgentId(agentCommissionTemplatesAcrData.getAgentId());
					agreement.setAgentProfile(agentCommissionTemplatesAcrData.getAgentProfile());
					agreement.setContractTypeCode(agentCommissionTemplatesAcrData.getContractTypeCode());
					agreement.setEffectiveDate(agentCommissionTemplatesAcrData.getEffectiveDate());
					agreement.setIsSelected(false);
					agreement.setHierarchyLevel(agentCommissionTemplatesAcrData.getHierarchyLevel());
					agreement.setSuperiorAgentId(agentCommissionTemplatesAcrData.getTemplateSupId());
					agreement.setSuperiorAgentProfile(agentCommissionTemplatesAcrData.getTemplateSupPro());
					agreement.setTerminationDate(agentCommissionTemplatesAcrData.getTerminationDate());
					agreement.setUserArea1(agentCommissionTemplatesAcrData.getUserArea1());
					agreementCustom.add(agreement);
				}
			}
		}
		catch (BusinessException e)
		{
			e.printStackTrace();
			FacesUtils.addErrorMessages(e);
			return "failure";
		}
		catch (Exception e)
		{
			e.printStackTrace();

			String message = "Error ocurred while processing: " + e.getMessage();
			FacesUtils.addErrorMessage(message);
			return "failure";
		}
		return "success";
	}
	
	/**
	 * get the contracts selected in 
	 * contracts index
	 * @param selectedContractsList
	 */
	private void getSelectedContracts(List<String> selectedContractsList) {
		if(getContractsSelected()){
			for (Iterator<ContractCustom> iterator = contractCustom.iterator(); iterator
					.hasNext();) {
				ContractCustom obj = iterator.next();
				selectedContractsList.add(obj.getContractType());
			}
		}else{
			for (Iterator<ContractCustom> iterator = contractCustom.iterator(); iterator
					.hasNext();) {
				ContractCustom obj = iterator.next();
				if(obj.getIsSelected())
					selectedContractsList.add(obj.getContractType());
			}
		}
	}

	/**
	 * get the agreements selected in
	 * agreements index
	 * @param selectedAgreementsList
	 */
	private void getSelectedAgreements(List<AgreementCustom> selectedAgreementsList) {
		if(getAgreementsSelected()){
			for (Iterator<AgreementCustom> iterator = agreementCustom.iterator(); iterator
					.hasNext();) {
				AgreementCustom obj = iterator.next();
				selectedAgreementsList.add(obj);
			}
		}else{
			for (Iterator<AgreementCustom> iterator = agreementCustom.iterator(); iterator
					.hasNext();) {
				AgreementCustom obj = iterator.next();
				if(obj.getIsSelected())
					selectedAgreementsList.add(obj);
			}
		}
	}

	/**
	 * Prepare the actual Contracts and agreements
	 * selected and move to Producer Add
	 * @return
	 */
	public String processSubmit(){
		setOperation("AGREEMENTS");
		List<String> selectedContractsList = new ArrayList<String>();
		List<AgreementCustom> selectedAgreementsList = new ArrayList<AgreementCustom>();
		
		validate(selectedContractsList, selectedAgreementsList);
		if(FacesUtils.hasErrorMessages())
			return "";
		
		if(selectedContractsList.isEmpty()){
			contractsList.clear();
			agreementsList.clear();
		}else{
			List tempList = new ArrayList<ContractsTemplateContracts>();
			for (Iterator<ContractsTemplateContracts> iterator = contractsList.iterator(); iterator
					.hasNext();) {
				ContractsTemplateContracts contractsTemplateContracts = iterator
						.next();
				if(selectedContractsList.contains(contractsTemplateContracts.getContractType())){
					tempList.add(contractsTemplateContracts);
				}
			}
			contractsList = tempList;
			tempList = new ArrayList<AgentCommissionTemplatesAcrData>();
			if(selectedAgreementsList.isEmpty())
				agreementsList.clear();
			else{
				for (Iterator<AgreementCustom> iterator = selectedAgreementsList.iterator(); iterator.hasNext();) {
					AgreementCustom agreementCustom = iterator.next();
					for (Iterator<AgentCommissionTemplatesAcrData> iterator2 = agreementsList.iterator(); iterator2.hasNext();) {
						AgentCommissionTemplatesAcrData agentCommissionTemplatesAcrData = iterator2.next();
						if(agreementCustom.getContractTypeCode().equalsIgnoreCase(agentCommissionTemplatesAcrData.getContractTypeCode()))
							if(agreementCustom.getAgentProfile().equalsIgnoreCase(agentCommissionTemplatesAcrData.getAgentProfile()))
								if (agreementCustom.getTerminationDate().compareTo(agentCommissionTemplatesAcrData.getTerminationDate())==0) {
									tempList.add(agentCommissionTemplatesAcrData);	
								}
					}
				}
				agreementsList = tempList;
			}
		}
			
		
		return "ProducerAdd";
	}

	/**
	 * Validate the Contracts/Agreements
	 * @param selectedContractsList
	 * @param selectedAgreementsList
	 */
	private void validate(List<String> selectedContractsList, List<AgreementCustom> selectedAgreementsList) {

		getSelectedContracts(selectedContractsList);
		getSelectedAgreements(selectedAgreementsList);
		if(!selectedAgreementsList.isEmpty()){
			if(selectedContractsList.isEmpty()){
				FacesUtils.addErrorMessage(errorUtil.getMessage("missing_contract"));
			}else{
				for (Iterator<AgreementCustom> iterator = selectedAgreementsList.iterator(); iterator
						.hasNext();) {
					AgreementCustom agreementCustom = iterator.next();
					if(!selectedContractsList.contains(agreementCustom.getContractTypeCode())){
						FacesUtils.addErrorMessage(errorUtil.getMessage("invalid_contract_agreement"));
						break;
					}
				}
			}
		}
	}

	/**
	 * @return the agreementsList
	 */
	public List<AgentCommissionTemplatesAcrData> getAgreementsList() {
		return agreementsList;
	}

	/**
	 * @param agreementsList the agreementsList to set
	 */
	public void setAgreementsList(
			List<AgentCommissionTemplatesAcrData> agreementsList) {
		this.agreementsList = agreementsList;
	}

	/**
	 * @return the contractsList
	 */
	public List<ContractsTemplateContracts> getContractsList() {
		return contractsList;
	}

	/**
	 * @param contractsList the contractsList to set
	 */
	public void setContractsList(List<ContractsTemplateContracts> contractsList) {
		this.contractsList = contractsList;
	}
	
	/**
	 * Reset the page to its initial state
	 */
	public String processCancel(){
		setOperation("INITIALIZED");
		agreementCustom = new ArrayList();
		setContractsSelected(false);
		setAgreementsSelected(false);
		return "TemplateContractsAgreements";
	}
}
