package com.csc.fsg.life.webapp.pplus.producer;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.faces.component.UIComponent;
import javax.faces.component.UIInput;
import javax.faces.context.FacesContext;
import javax.faces.event.ValueChangeEvent;
import javax.faces.model.SelectItem;

import org.springframework.dao.DataAccessException;

import com.csc.fsg.life.biz.bo.BusinessObjectException;
import com.csc.fsg.life.biz.exception.BusinessException;
import com.csc.fsg.life.biz.service.ServiceParam;
import com.csc.fsg.life.pplus.arch.bo.AddrMprAprpfModel;
import com.csc.fsg.life.pplus.arch.bo.AgtccModel;
import com.csc.fsg.life.pplus.arch.bo.AprModel;
import com.csc.fsg.life.pplus.arch.bo.InquiryRequest;
import com.csc.fsg.life.pplus.arch.bo.PcrxrefModel;
import com.csc.fsg.life.pplus.arch.bo.Producer;
import com.csc.fsg.life.pplus.arch.bo.SearchRequest;
import com.csc.fsg.life.pplus.arch.service.ClassicSearchService;
import com.csc.fsg.life.pplus.arch.service.ProducerQuickTabService;
import com.csc.fsg.life.pplus.context.PPlusUserContext;
import com.csc.fsg.life.pplus.policy.bo.PolicyCommission;
import com.csc.fsg.life.webapp.pplus.common.PPlusSessionData;
import com.csc.fsg.life.webapp.pplus.search.DetailedSearchCustomBackingBean;
import com.csc.fsg.life.webapp.sliders.QuickTabBackingBean;
import com.csc.fsg.life.webapp.util.FacesUtils;
import com.ibatis.common.jdbc.exception.NestedSQLException;

/**
 **/
public class ProducerQuickTabCustomBackingBean extends
		ProducerQuickTabBackingBean {
	private QuickTabBackingBean quickTabBackingBean;
	Map<String, String> quickTabValues = null;

	public QuickTabBackingBean getQuickTabBackingBean() {
		return quickTabBackingBean;
	}

	public void setQuickTabBackingBean(QuickTabBackingBean qt) {
		quickTabBackingBean = qt;
	}

	public AprModel firstRecord;

	public void init() throws BusinessException {
		if (!isInitialized()) {
			super.init();

			if (FacesUtils.getSessionAttribute("quickTabValues") != null) {
				quickTabValues = (HashMap<String, String>) FacesUtils
						.getSessionAttribute("quickTabValues");
			} else {
				quickTabValues = new HashMap<String, String>();
				FacesUtils
						.setSessionAttribute("quickTabValues", quickTabValues);
			}

			if (!quickTabValues.containsKey("pcrxrefModel_SelectedRow_Pos")) {
				quickTabValues.put("pcrxrefModel_SelectedRow_Pos",
						"PcrxrefModel_0");
			}
			if (!quickTabValues.containsKey("aprModel_SelectedRow_Pos")) {
				quickTabValues.put("aprModel_SelectedRow_Pos", "AprModel_0");
			}

			// Populate presentation-only fields via context.
			PPlusUserContext pplusUserContext = (PPlusUserContext) getUserContext();
			Producer producer = pplusUserContext.getCurrentProducer();

			// Now get all APRs with the same MSTR_AGENT_ID
			AprModel requestData = (AprModel) getBean("aprModel");
			requestData = (AprModel) getBean("aprModel");
			requestData.setCompanyCode(producer.getCompanyCode());
			requestData.setMstrAgentId(producer.getMstrAgentId());
			try {
				aprModel = ((ProducerQuickTabService) getService("producerQuickTabService"))
						.selectListFromAPR(getUserContext(), requestData);
				if (aprModel != null && aprModel.size() > 0) {
					for(int i=0; i<aprModel.size(); i++){
						if(((AprModel)aprModel.get(i)).getAgentId().equalsIgnoreCase(producer.getProducerId())){
							aprModel.add(0, aprModel.get(i));
							aprModel.remove(i+1);
							break;
						}
					}
					firstRecord = (AprModel) aprModel.get(0);
				}
				getPopulatedAprItem(((PPlusUserContext) getUserContext())
						.getCurrentProducer().getProducerId());
			} catch (DataAccessException e) {
				String sqlState = ((NestedSQLException) e.getCause())
						.getSQLState();
				FacesUtils.addErrorMessage(sqlErrorUtil.getMessage(sqlState));
			}
// SHK 08/31/2011
			getPopulatedAccountList(producer.getProducerId(), producer.getCompanyCode());
// SHK 08/31/2011
		} else {
			/**
			 * Already initialized, just selecting another Agent ID and
			 * displaying the detail information
			 */

			if(getAprModelSelectedObject()!=null){
				getPopulatedAprItem(getAprModelSelectedObject().getAgentId());
				//
				// GET LIST OF ACCOUNTS
				//
// SHK 08/31/2011
				getPopulatedAccountList(getAprModelSelectedObject().getAgentId(), getAprModelSelectedObject().getCompanyCode());
// SHK 08/31/2011
			}
		}
		/**
		 * Setting item selection and retaining previous selected items.
		 */
		setAprModelSelectedRows(quickTabValues.get("aprModel_SelectedRow_Pos"));
		setPcrxrefModelSelectedRows(quickTabValues
				.get("pcrxrefModel_SelectedRow_Pos"));
	}

// SHK 08/31/2011
	private void getPopulatedAccountList(String agtId, String companyCode) {
// SHK 08/31/2011
		PcrxrefModel pcrXrefModelI = (PcrxrefModel) getBean("pcrXrefModel");
		pcrXrefModelI.setAgentID(agtId);
// SHK 08/31/2011
		pcrXrefModelI.setCompanyCode(companyCode);
// SHK 08/31/2011
		try {
			pcrxrefModel = ((ProducerQuickTabService) getService("producerQuickTabService"))
					.selectListFromPcrxref(pcrXrefModelI, getUserContext());
		} catch (DataAccessException e) {
			String sqlState = ((NestedSQLException) e.getCause()).getSQLState();
			FacesUtils.addErrorMessage(sqlErrorUtil.getMessage(sqlState));
		}
	}

	public String accountListLink() {
		AprModel selectedProducer = getAprModelSelectedObject();

		// This should never happen, since the page forces a Producer row to be
		// selected at all times.
		if (selectedProducer == null)
			return null;

		// Use Detailed Search backing bean to establish session context
		// matching the selected producer.
		DetailedSearchCustomBackingBean searchBean = (DetailedSearchCustomBackingBean) FacesUtils
				.getManagedBean("DetailedSearchBackingBean");

		try {
			searchBean.init();
		} catch (BusinessException e) {
			FacesUtils.addErrorMessages(e);
			e.printStackTrace();
		}

		SearchRequest searchRequest = searchBean.getSearchRequest();
		searchRequest.setCompanyCode(getUserContext().getCompanyCode());
		searchRequest.setProducerId(selectedProducer.getAgentId());
		searchRequest.setAccountId("");
		searchRequest.setOfficeId("");
		searchRequest.setSocialSecurityNumber("");
		searchBean.search();

		// Display Producer Policy List page.
		return "POLICYLIST";
	}

	public String viewAccountLink() throws BusinessObjectException,
			BusinessException {

		PcrxrefModel ac = getPcrxrefModelSelectedObject();
		
		InquiryRequest inquiryRequest = (InquiryRequest) getBean("inquiryRequest");

		inquiryRequest.setMasterId(ac.getPolNumber());
		inquiryRequest.setCompanyCode(getUserContext().getCompanyCode());
		ServiceParam param = buildServiceParam();

		PolicyCommission polComm = (PolicyCommission) ((ClassicSearchService) getService("classicSearchService"))
				.findPolicy(param, inquiryRequest);

		// Set MODE info of the application
		PPlusSessionData sessionData = (PPlusSessionData) getSessionData();
		sessionData.initPolicy(polComm);

		// close the tabs for entry to the page
		quickTabBackingBean.setActiveTab("PolicyProducerSlider");

		return "GENERAL";
	}

	public void aprModelSelectedRowChanged(ValueChangeEvent event) {
		UIComponent component = event.getComponent();
		if (component instanceof UIInput) {
			UIInput input = (UIInput) component;
			input.updateModel(FacesContext.getCurrentInstance());
		}

		// Update the detail
		if (getAprModelSelectedRows().trim().equalsIgnoreCase("")) {
			setAprModelSelectedRows(quickTabValues
					.get("aprModel_SelectedRow_Pos"));
		} else {
			quickTabValues.put("aprModel_SelectedRow_Pos",
					getAprModelSelectedRows());
		}
		FacesContext.getCurrentInstance().renderResponse();
	}

	public void getPopulatedAprItem(String agtId) {

		AddrMprAprpfModel model = (AddrMprAprpfModel) getBean("addrMprAprpfModel");
		AgtccModel agtccMod = (AgtccModel) getBean("agtccModel");

		if (getAprModelSelectedObject() != null) {
// SHK
			model.setCompanyCode(getAprModelSelectedObject().getCompanyCode());
// SHK
			model.setAgentId(getAprModelSelectedObject().getAgentId());
			model.setMstrAgentId(getAprModelSelectedObject().getMstrAgentId());

			setOffice(getAprModelSelectedObject().getAgencyNumber());
			setSexCode(getAprModelSelectedObject().getSexCode());
			setTaxID(getAprModelSelectedObject().getTaxNumber());

			agtccMod.setAgentId(getAprModelSelectedObject().getAgentId());

		} else {
// SHK
			model.setCompanyCode(firstRecord.getCompanyCode());
// SHK
			model.setAgentId(firstRecord.getAgentId());
			model.setMstrAgentId(firstRecord.getMstrAgentId());

			setOffice(firstRecord.getAgencyNumber());
			setSexCode(firstRecord.getSexCode());
			setTaxID(firstRecord.getTaxNumber());

			agtccMod.setAgentId(firstRecord.getAgentId());
		}

		setName(getFullName());

		agtccMod.setCompanyCode(getUserContext().getCompanyCode());

		addrMprAprpfModel = ((ProducerQuickTabService) getService("producerQuickTabService"))
				.selectFromAddrMprAprpf(model, getUserContext());

		/*String line5 = addrMprAprpfModel.getAddressLine5();
		if (line5 == null)
			line5 = "";
		else
			line5 = line5.trim();
		if (line5.length() > 30) {
			setCity(line5.substring(0, 30).trim());
			setState(line5.substring(30));
		} else {
			setCity(line5);
		}*/
		
		setCity(addrMprAprpfModel.getCityCode());
		setState(addrMprAprpfModel.getStateCode());
		setHomePhone("");
		setWorkPhone("");
		setEmail("");

		List<AgtccModel> agtCCList = new ArrayList<AgtccModel>();
		agtCCList = ((ProducerQuickTabService) getService("producerQuickTabService"))
				.selectListFromAGTCC(agtccMod, getUserContext());

		for (int i = 0; i < agtCCList.size(); i++) {
			if (agtCCList.get(i).getCommType().equalsIgnoreCase("HP"))
				setHomePhone(agtCCList.get(i).getCommNum());
			else if (agtCCList.get(i).getCommType().equalsIgnoreCase("WP"))
				setWorkPhone(agtCCList.get(i).getCommNum());
			else if (agtCCList.get(i).getCommType().equalsIgnoreCase("EM"))
				setEmail(agtCCList.get(i).getCommNum());
		}
		
		getDisplayName();
	}

	public String getFullName() {
		StringBuffer name = new StringBuffer();
		AprModel selectedRow;
		if (getAprModelSelectedObject() != null) {
			selectedRow = getAprModelSelectedObject();
		} else {
			selectedRow = firstRecord;
		}

		// If corp, just return it.
		if (selectedRow.getCorporateName() != null)
		{
			if(selectedRow.getCorporateName().trim().length()>0)
				return selectedRow.getCorporateName();
		}

		// Build full name for individual
		if (selectedRow.getNamePrefix() != null) {
			name.append(selectedRow.getNamePrefix());
			name.append(" ");
		}
		if (selectedRow.getFirstName() != null) {
			name.append(selectedRow.getFirstName());
			name.append(" ");
		}
		if (selectedRow.getMiddleName() != null) {
			name.append(selectedRow.getMiddleName());
			name.append(" ");
		}
		if (selectedRow.getLastName() != null) {
			name.append(selectedRow.getLastName());
			name.append(" ");
		}
		if (selectedRow.getNameSuffix() != null)
			name.append(selectedRow.getNameSuffix());

		return name.toString();
	}
	
	public void getDisplayName(){
		List<SelectItem> states = getStateOptions();
		List<SelectItem> sexList = getSexCodeOptions();
		List<SelectItem> payFreqList = getAddrMprAprpfModelFrequencyCodeOptions();
		List<SelectItem> payMethodList = getAddrMprAprpfModelPaymentMethodOptions();
		for(int i=0;i<states.size();i++){
			SelectItem selectedEvent = states.get(i);
			if(selectedEvent.getValue().equals(getState())){
				setState(selectedEvent.getLabel());
				break;
			}
		}
		for(int i=0;i<sexList.size();i++){
			SelectItem selectedEvent = sexList.get(i);
			if(selectedEvent.getValue().equals(getSexCode())){
				setSexCode(selectedEvent.getLabel());
				break;
			}
		}
		for(int i=0;i<payFreqList.size();i++){
			SelectItem selectedEvent = payFreqList.get(i);
			if(selectedEvent.getValue().equals(addrMprAprpfModel.getFrequencyCode().trim())){
				addrMprAprpfModel.setFrequencyCode(selectedEvent.getLabel());
				break;
			}
		}
		for(int i=0;i<payMethodList.size();i++){
			SelectItem selectedEvent = payMethodList.get(i);
			if(selectedEvent.getValue().equals(addrMprAprpfModel.getPaymentMethod())){
				addrMprAprpfModel.setPaymentMethod(selectedEvent.getLabel());
				break;
			}
		}
	}
	
	public boolean isNavigationDisabled()
	{
		if(!pcrxrefModelTableModel.isEmpty())
			return getPcrxrefModelSelectedObject() == null;
		else
			return true;
	}
}