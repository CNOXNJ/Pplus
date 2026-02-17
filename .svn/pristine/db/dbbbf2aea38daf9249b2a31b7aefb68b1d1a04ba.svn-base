package com.csc.fsg.life.webapp.pplus.producer;

import static com.csc.fsg.life.webapp.pplus.hierarchy.HierarchyManagementBackingBean.INITIAL_SOURCE_PROFILE;

import java.text.ParseException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

import javax.faces.component.UIComponent;
import javax.faces.component.UIInput;
import javax.faces.context.FacesContext;
import javax.faces.event.PhaseId;
import javax.faces.event.ValueChangeEvent;
import javax.faces.model.SelectItem;

import org.springframework.dao.DataAccessException;

import com.csc.fsg.life.biz.bo.BusinessObjectException;
import com.csc.fsg.life.biz.exception.BusinessException;
import com.csc.fsg.life.common.util.DateHelper;
import com.csc.fsg.life.pplus.arch.bo.AcrHindexModel;
import com.csc.fsg.life.pplus.arch.bo.Acrs1Model;
import com.csc.fsg.life.pplus.arch.bo.Producer;
import com.csc.fsg.life.pplus.arch.service.AgreementInquiryMaintenanceService;
import com.csc.fsg.life.pplus.context.PPlusUserContext;
import com.csc.fsg.life.webapp.sliders.QuickTabBackingBean;
import com.csc.fsg.life.webapp.util.FacesUtils;
import com.ibatis.common.jdbc.exception.NestedSQLException;


public class ProducerAgreementQTCustomBackingBean
	extends ProducerAgreementQTBackingBean
{

	private QuickTabBackingBean quickTabBackingBean;
	List<AcrHindexModel> acrHindexModelTemp = new ArrayList<AcrHindexModel>();
	
	public QuickTabBackingBean getQuickTabBackingBean() { return quickTabBackingBean; }
	public void setQuickTabBackingBean(QuickTabBackingBean qt) { quickTabBackingBean = qt; }
	Map<String, Comparable> quickTabValues=null;
	
	public void init()
		throws BusinessException
	{
		if (!isInitialized()) {		
			super.init();
			
			quickTabBackingBean.setActiveTab("AgreementsSlider");			
			if(FacesUtils.getSessionAttribute("quickTabValues")!=null){
				quickTabValues = (HashMap<String, Comparable>) FacesUtils.getSessionAttribute("quickTabValues");
			}else{
				quickTabValues = new HashMap<String, Comparable>();
				FacesUtils.setSessionAttribute("quickTabValues", quickTabValues);
			}
			if(quickTabValues.containsKey("showActiveAgreements")){
				setShowActiveAgreementInd((Boolean)quickTabValues.get("showActiveAgreements"));
			}else{
				setShowActiveAgreementInd(true);	
			}
			fetchAgreements();			
		}
//		if(getAcrHindexModelSelectedRows().equalsIgnoreCase(""))
//			if(acrHindexModel.size()>0)
//				setAcrHindexModelSelectedRows((String)quickTabValues.get("acrHindexModel_SelectedRow_Pos"));
	}

	public String fetchAgreements() throws BusinessObjectException {
		// delegate to business service for fetch processing
		AcrHindexModel acrHindexMod = (AcrHindexModel) getBean("acrHindexModel");
		acrHindexMod.init(getUserContext());
		PPlusUserContext context = (PPlusUserContext) getUserContext();
		Producer p = context.getCurrentProducer();

		acrHindexMod.setAgentId(p.getProducerId());
		acrHindexMod.setCompanyCode(getUserContext().getCompanyCode());
		acrHindexMod.setRecordType("CX");
 
		try {
			acrHindexModelTemp = ((AgreementInquiryMaintenanceService)getService("agreementInquiryMaintenanceService"))
					.inquireACRHINDEX(acrHindexMod, getUserContext());
		} catch (DataAccessException e) {
			String sqlState = ((NestedSQLException) e.getCause()).getSQLState();
			FacesUtils.addErrorMessage(sqlErrorUtil.getMessage(sqlState));
		}
		acrHindexModel.clear();
		
		if(acrHindexModelTemp.isEmpty())
			return "";
		
		for (Iterator<AcrHindexModel> iterator = acrHindexModelTemp.iterator(); iterator.hasNext();) {
			AcrHindexModel obj = iterator.next();
			if(getShowActiveAgreementInd()){
				try {
					if(obj.getTerminationDte()==null ||
							obj.getTerminationDte().compareTo(DateHelper.parseDate9s("99999999", "yyyyMMdd"))==0){
						acrHindexModel.add(obj);
					}
				} catch (ParseException e) {
					// TODO Auto-generated catch block
					e.printStackTrace();
				}
			}else{
				acrHindexModel.add(obj);
			}
		}
		
		if(!quickTabValues.containsKey("acrHindexModel_SelectedRow_Pos")){
			quickTabValues.put("acrHindexModel_SelectedRow_Pos", "AcrHindexModel_0");
		}
		
		if(!acrHindexModel.isEmpty()){
			setAcrHindexModelSelectedRows((String)quickTabValues.get("acrHindexModel_SelectedRow_Pos"));
			getAcrHindexModelTableModel();
			acrHindexMod = getAcrHindexModelSelectedObject();
			fillDetails(acrHindexMod);
			String rowIndex = parseSelectedTableRowIds(getAcrHindexModelSelectedRows());
			int rowNum = (new Integer(rowIndex).intValue())/5;
			getAcrHindexModelData().setFirst(5*rowNum);
		}

		return "success";
	}

	private void fillDetails(AcrHindexModel model) {
     	setEffectiveDate(model.getEffectiveDte());
		setTerminationDate(model.getTerminationDte());
		setTerminationReason("");
		setAdvanceRule("");
		List<SelectItem> termReason = getTerminationReasonOptions();
		for(int i=0;i<termReason.size();i++){
			SelectItem selectedEvent = termReason.get(i);
			if(selectedEvent.getValue().equals(model.getTerminationReason())){
				setTerminationReason(selectedEvent.getLabel());
				break;
			}
		}
		List<SelectItem> advPlanCode = getAdvanceRuleOptions();
		for(int i=0;i<advPlanCode.size();i++){
			SelectItem selectedEvent = advPlanCode.get(i);
			if(selectedEvent.getValue().equals(model.getAdvancePlanCode())){
				setAdvanceRule(selectedEvent.getLabel());
				break;
			}
		}
		
		Acrs1Model acrs1Model = (Acrs1Model)getBean("acrs1Model");
		try {
			acrs1Model.init(getUserContext());
		} catch (BusinessObjectException e) {
 			e.printStackTrace();
		}
		
		acrs1Model.setCompanyCode(getUserContext().getCompanyCode());
		acrs1Model.setAgentId(model.getAgentId());
		acrs1Model.setAgentProfile(model.getAgentProfile());
		if(model.getTerminationDte()==null)
			try {
				setTerminationDate(DateHelper.parseDate9s("99999999", "yyyy-MM-dd"));
			} catch (ParseException e1) {
				// TODO Auto-generated catch block
				e1.printStackTrace();
			}
			
		acrs1Model.setTerminationDte(getTerminationDate());
		
		List<Acrs1Model> acrs1List = new ArrayList<Acrs1Model>();
		try{
			acrs1List = getProducerAgreementQTService().inquireACRS1(acrs1Model, getUserContext());
		}catch (DataAccessException e) {
			String sqlState = ((NestedSQLException) e.getCause()).getSQLState();
			FacesUtils.addErrorMessage(sqlErrorUtil.getMessage(sqlState));
		}
		
		if(acrs1List.size()>0 )
			setCommissionOverrideInd("Y");
		else
			setCommissionOverrideInd("N");
	}
	
	/**
	 * @param event
	 * @throws BusinessObjectException 
	 */
	public void processActiveAgreements(ValueChangeEvent event) throws BusinessObjectException
	{
		PhaseId phaseId = event.getPhaseId();
		if (phaseId.equals(PhaseId.ANY_PHASE)) {
			event.setPhaseId(PhaseId.UPDATE_MODEL_VALUES);
			event.queue();
		} else if (phaseId.equals(PhaseId.UPDATE_MODEL_VALUES)) {
			UIComponent component = event.getComponent();
	        if (component instanceof UIInput) {
	            UIInput input = (UIInput)component;
	            input.updateModel(FacesContext.getCurrentInstance());
	            quickTabValues.put("acrHindexModel_SelectedRow_Pos", "AcrHindexModel_0");
	            quickTabValues.put("showActiveAgreements", getShowActiveAgreementInd());
	            fetchAgreements();
	        }
	        FacesContext.getCurrentInstance().renderResponse();
		}
   	}
	
	
	public String agreementBtnClick() {
		return "AGREEMENTS";
	}	
	
	public void acrHindexModelSelectedRowChanged(ValueChangeEvent event)
	{
		UIComponent component= event.getComponent();
		if(component instanceof UIInput){
			UIInput input=(UIInput) component;
			input.updateModel(FacesContext.getCurrentInstance());
		}
		
		if(getAcrHindexModelSelectedRows().trim().equalsIgnoreCase("")){
			setAcrHindexModelSelectedRows((String)quickTabValues.get("acrHindexModel_SelectedRow_Pos"));
		}else{
			quickTabValues.put("acrHindexModel_SelectedRow_Pos", getAcrHindexModelSelectedRows());
		}

		AcrHindexModel model = getAcrHindexModelSelectedObject();
		if(model!=null){
			fillDetails(model);	
		}
		
		FacesContext.getCurrentInstance().renderResponse();		
	}

	/**
	 * @return A flag indicating whether <em>Display Hierarchy</em> 
	 *         button should be rendered disabled.
	 */
	public boolean isNavigationDisabled()
	{
		return getAcrHindexModelSelectedObject() == null;
	}
	
	/**
	 * Respond to a click on the <em>Display Hierarchy</em> 
	 * button by navigating to the Hierarchy Management page, 
	 * and passing current Producer Id and Profile selection.
	 * 
	 * @return A String literal used for JSF navigation.
	 */
	public String onDisplayHierarchy()
	{
		AcrHindexModel row = getAcrHindexModelSelectedObject();
		
		Map<String, String> parameters = new HashMap<String, String>();
		parameters.put(INITIAL_SOURCE_PROFILE, row.getAgentProfile());
		bindParametersMap(parameters);
		
		return "HIERARCHY_MANAGEMENT";
	}
}
