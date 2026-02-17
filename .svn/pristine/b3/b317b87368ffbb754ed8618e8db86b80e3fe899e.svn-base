package com.csc.fsg.life.webapp.pplus.producer;

import java.util.ArrayList;
import java.util.Calendar;
import java.util.GregorianCalendar;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

import javax.faces.application.NavigationHandler;
import javax.faces.component.UIComponent;
import javax.faces.component.UIInput;
import javax.faces.context.FacesContext;
import javax.faces.event.PhaseId;
import javax.faces.event.ValueChangeEvent;

import com.csc.fsg.life.biz.exception.BusinessException;
import com.csc.fsg.life.context.UserContext;
import com.csc.fsg.life.pplus.arch.bo.AgthistAhfs1Model;
import com.csc.fsg.life.pplus.arch.bo.AgthistAhfs1ModelImpl;
import com.csc.fsg.life.pplus.arch.bo.AgthistModel;
import com.csc.fsg.life.pplus.arch.bo.AgthistModelImpl;
import com.csc.fsg.life.pplus.arch.bo.Ahfs1Model;
import com.csc.fsg.life.pplus.arch.bo.Producer;
import com.csc.fsg.life.pplus.arch.service.ProducerHistoryService;
import com.csc.fsg.life.pplus.context.PPlusUserContext;
import com.csc.fsg.life.webapp.sliders.QuickTabBackingBean;
import com.csc.fsg.life.webapp.util.FacesUtils;

public class ProducerHistoryCustomBackingBean
	extends ProducerHistoryBackingBean
{
	private String oneHistory_SelectedRow_Pos;
	
	private QuickTabBackingBean quickTabBackingBean;
	
	private boolean isFromProducerDetail = false;

	public QuickTabBackingBean getQuickTabBackingBean() { return quickTabBackingBean; }
	
	public void setQuickTabBackingBean(QuickTabBackingBean qt) { quickTabBackingBean = qt; }
	
	@Override
	public void init()
		throws BusinessException
	{
		boolean isInitialized = isInitialized();
		super.init();
		
		if (getAgthistAhfs1ModelSelectedRows().equals("") && !isInitialized)
		{
			//
			// first time into the page
			//
			PPlusUserContext context = (PPlusUserContext) getUserContext();
			context.setMode(PPlusUserContext.MODE_PRODUCER);
			Producer producer = context.getCurrentProducer();

			AgthistAhfs1ModelImpl requestData = new AgthistAhfs1ModelImpl();
			requestData.setCompanyCode(producer.getCompanyCode());
			requestData.setAgentId(producer.getProducerId());

			// get the last 30 days worth of history
	        GregorianCalendar gc = new GregorianCalendar();
	        gc.add(Calendar.MONTH, -1);
	        requestData.setProcessDateBegin(gc.getTime());

			// If isFromProducerDetail is true, the user is navigating 
			// from Producer History Detail page, which in turn had been 
			// displayed from the Policy History page.
			isFromProducerDetail = isParameterMapPresent();
			AgthistModel detailKey = null;
			if (isFromProducerDetail)
				detailKey = buildSearchInputFromDetailDisplay(requestData);
			
			if(detailKey == null)
				detailKey = new AgthistModelImpl();
			try 
			{
				ProducerHistoryService service = (ProducerHistoryService) getService("producerHistoryService");
				agthistAhfs1Model = service.getProducerHistoryAndDistributionHistoryRecords(requestData, context);
// SHK 09/06/2011 121589
				if ((agthistAhfs1Model != null) && (agthistAhfs1Model.size() > 999)) {
					FacesUtils.addErrorMessage("Display limit of 100 pages reached.  Please refine your search criteria to display additional records.");
				}
// SHK 09/06/2011 121589
			} 
			catch (BusinessException e) 
			{
				FacesUtils.addErrorMessages(e);
				e.printStackTrace();
			}
			
			if (agthistAhfs1Model == null)
				agthistAhfs1Model = new ArrayList<AgthistAhfs1Model>();
			
			if (isFromProducerDetail)
				highlightEvent(detailKey);
		}
	}
	
	/**
	 * Make any necessary adjustments to the input key data, to ensure, 
	 * that when the event index list is displayed, it includes 
	 * the row corresponding to the detail event display, which this page 
	 * is navigating from. 
	 */
	private AgthistModel buildSearchInputFromDetailDisplay(AgthistAhfs1ModelImpl requestData)
		throws BusinessException
	{
		@SuppressWarnings("unchecked")
		Map<String, AgthistModel> parameters = (Map<String, AgthistModel>) getParametersMap();
		AgthistModel model = parameters.get(ProducerHistoryDetailCustomBackingBean.PRODUCER_DETAIL_KEY);
		requestData.setProcessDateBegin(null);
		return model;
	}

	/**
	 * Highlight the row corresponding to the event identified 
	 * by <em>detailKey</em>.
	 */
	private void highlightEvent(AgthistModel detailKey)
	{
		@SuppressWarnings("unchecked")
		List<AgthistAhfs1Model> events = getAgthistAhfs1ModelTableModel();
		
		// Find the row corresponding to the event identified by detailKey.
		int idx = -1;
		for (int i = 0, n = events.size(); i < n; i++)
		{
			AgthistAhfs1Model event = events.get(i);
			if (isEqual(event.getType(), "PROD")
			 && isEqual(event.getCompanyCode(), detailKey.getCompanyCode())
			 && isEqual(event.getPolicyNumber(), detailKey.getPolicyNumber())
			 && isEqual(event.getPolicyFileCode(), detailKey.getPolicyFileCode())
			 && isEqual(event.getAgentId(), detailKey.getAgentId())
			 && isEqual(event.getAgentFileCode(), detailKey.getAgentFileCode()))
			{
				idx = i;
				break;
			}
		}
		
		// Set data scroller to display the applicable table page, 
		// and highlight the row corresponding to the identified event.
		if (idx >= 0)
		{
			int pageSize = getAgthistAhfs1ModelData().getRows();
			getAgthistAhfs1ModelData().setFirst((idx / pageSize) * pageSize);
			setAgthistAhfs1ModelSelectedRows("AgthistAhfs1Model_" + idx);
		}
	}
	
	public void agthistAhfs1ModelSelectedRowChanged(ValueChangeEvent event)
	{
		/**
		 * User selected a record from the main index... show them the detail 
		 */
		AgthistAhfs1Model record = null;
		UIComponent component = event.getComponent();
		if(component instanceof UIInput) {
			UIInput input = (UIInput)component;
			input.updateModel(FacesContext.getCurrentInstance());
		}
		
		oneHistory_SelectedRow_Pos = getAgthistAhfs1ModelSelectedRows();
		
		if(!oneHistory_SelectedRow_Pos.trim().equalsIgnoreCase(""))
			record = (AgthistAhfs1Model)getAgthistAhfs1ModelSelectedObject();
		
		if(record != null)
		{
			if(record.getType().equals("PROD"))
			{
				/*
				 * AGTHIST Record detail
				 */
				buildHistoryDetailKey(record);

				FacesContext facesContext = FacesContext.getCurrentInstance();
				NavigationHandler navigator = facesContext.getApplication().getNavigationHandler();
				navigator.handleNavigation(facesContext, null, "PRODUCER_HISTORY_DETAIL");
				facesContext.renderResponse();
			}
			else
			{
				/*
				 * AHFS1 Record detail
				 */
				Ahfs1Model ahfs1ModelImpl = (Ahfs1Model)getBean("ahfs1Model");
				ahfs1ModelImpl.setCompanyCode(record.getCompanyCode());
				ahfs1ModelImpl.setPolicyNumber(record.getPolicyNumber());
				ahfs1ModelImpl.setPolicyFileCode(record.getPolicyFileCode());
				ahfs1ModelImpl.setAgentId(record.getAgentId());
				ahfs1ModelImpl.setAgentFileCode(record.getAgentFileCode());
				ahfs1ModelImpl.setDistribAgentId(record.getDistribAgentId());
				ahfs1ModelImpl.setDistribFileCode(record.getDistribFileCode());
				ahfs1ModelImpl.setDistribAcctId(record.getDistribAcctId());
				
				ahfs1Model = ((ProducerHistoryService)getService("producerHistoryService")).selectByPrimaryKeyAhfs1Model(ahfs1ModelImpl, getUserContext());
				
				/** Render The Page */
				FacesContext.getCurrentInstance().getApplication()
						.getNavigationHandler().handleNavigation(
								FacesContext.getCurrentInstance(), null,
								"AgthistAhfs1ModelDistributionDetails");
				FacesContext.getCurrentInstance().renderResponse();
			}
		}
	}
	
	/**
	 * Build key information for navigation to Producer History Detail page.
	 */
	private void buildHistoryDetailKey(AgthistAhfs1Model record)
	{
		AgthistModel keyModel = (AgthistModel) getBean("agthistModel");
		keyModel.setCompanyCode(record.getCompanyCode());
		keyModel.setPolicyNumber(record.getPolicyNumber());
		keyModel.setPolicyFileCode(record.getPolicyFileCode());
		keyModel.setProcessDate(record.getProcessDate());
		keyModel.setAgentId(record.getAgentId());
		keyModel.setAgentFileCode(record.getAgentFileCode());
		keyModel.setReversalCode(record.getReversalCode());
		
		Map<String, AgthistModel> param = new HashMap<String, AgthistModel>();
		param.put(ProducerHistoryDetailCustomBackingBean.PRODUCER_DETAIL_KEY, keyModel);
		bindParametersMap(param);
		isFromProducerDetail = true;
	}
	
	/**
	 * Executed when the user clicks "Search" button
	 */
	public void search() 
	{
		PPlusUserContext puc= (PPlusUserContext)getUserContext();
		((PPlusUserContext)getUserContext()).setMode(PPlusUserContext.MODE_PRODUCER);
		Producer p = puc.getCurrentProducer();
	
		UserContext context = getUserContext();

		AgthistAhfs1ModelImpl requestData = new AgthistAhfs1ModelImpl();
		requestData.setCompanyCode(p.getCompanyCode());
		requestData.setAgentId(p.getProducerId());
		
		//
		// determine items used in the search
		//
		if (trxCode!=null && !trxCode.trim().equals(""))
		{
			requestData.setPayEvent(trxCode);
		}
		
		if (historyPolicyNumber!=null && !historyPolicyNumber.equals(""))
		{
			requestData.setPolicyNumber(historyPolicyNumber);
		}
		
		if (profile!=null && !profile.equals(""))
		{
			requestData.setProfile(profile);
		}
		
		if (distAcct!=null && !distAcct.equals(""))
		{
			requestData.setDistribAcctId(distAcct);
			requestData.setIsDistributionDriven("T"); // make producer records subject to distribution related fields
		}
		
		if (payorProdId!=null && !payorProdId.equals(""))
		{
			// TODO: Implement payorProdId
			//requestData.setPolicyNumber(payorProdId);
		}
		
		if (distrProdId!=null && !distrProdId.equals(""))
		{
			requestData.setDistribAgentId(distrProdId);
			requestData.setIsDistributionDriven("T"); // make producer records subject to distribution related fields
		}
		
		if (payorProdId!=null && !payorProdId.equals(""))
		{
			requestData.setPayorAgentId(payorProdId);
			requestData.setIsDistributionDriven("T"); // make producer records subject to distribution related fields
		}
		
		if (dateType!=null && dateType.equals("ED"))
		{
			// Search based on Effective Date on the AGTHIST records
			requestData.setEffectiveDateBegin(startDate);
			requestData.setEffectiveDateEnd(endDate);
		} 
		else if (dateType!=null && dateType.equals("PD"))
		{
			// Search based on the Process/Posting Date on the AGTHIST/AHFS1
			requestData.setProcessDateBegin(startDate);
			requestData.setProcessDateEnd(endDate);
		}
			
		try 
		{
			agthistAhfs1Model = ((ProducerHistoryService) getService("producerHistoryService")).getProducerHistoryAndDistributionHistoryRecords(requestData, context);				
// SHK 09/06/2011 121589
			if ((agthistAhfs1Model != null) && (agthistAhfs1Model.size() > 999)) {
				FacesUtils.addErrorMessage("Display limit of 100 pages reached.  Please refine your search criteria to display additional records.");
			}
// SHK 09/06/2011 121589
		} 
		catch (BusinessException e) 
		{
			FacesUtils.addErrorMessages(e);
			e.printStackTrace();
		}
		
		if (agthistAhfs1Model == null)
			agthistAhfs1Model = new ArrayList<AgthistAhfs1Model>();

		if (searchType.equals("PO"))
		{		
			// filter out the Distribution records so the user doesn't see them
			for (Iterator modelIter = agthistAhfs1Model.iterator(); modelIter.hasNext();) 
			{
			    AgthistAhfs1Model a = (AgthistAhfs1Model) modelIter.next();
			    if (a.getType().equals("DIST"))
			    	modelIter.remove();
			}
		}
		else if (searchType.equals("DO"))
		{		
			// filter out the Producer records so the user doesn't see them
			for ( Iterator modelIter = agthistAhfs1Model.iterator(); modelIter.hasNext(); ) 
			{
			    AgthistAhfs1Model a = (AgthistAhfs1Model)modelIter.next();
			    if(a.getType().equals("PROD"))
			    	modelIter.remove();
			}
		}
		
		// reset the page index since we want to go to the first page, since we are displaying a new set of records
		agthistAhfs1ModelDataClearSelectedPage();
	}	

	public void backToIndex() {
		
		if(!oneHistory_SelectedRow_Pos.equals(""))
			setAgthistAhfs1ModelSelectedRows(oneHistory_SelectedRow_Pos);
		
		/** Render The Page */
		FacesContext.getCurrentInstance().getApplication()
				.getNavigationHandler().handleNavigation(
						FacesContext.getCurrentInstance(), null,
						"HISTORY");
		FacesContext.getCurrentInstance().renderResponse();

	}
/**	
	public String licenseBtnClick() {
		showPage = "LISC" ;
		if(getLicenseModelSelectedObject() != null)
			return "LICENSES";
		else
		{
			FacesUtils.addErrorMessage("Please Select atleast one license before processing UPDATE");
			return "" ;
		}
	}	
**/

	public String processCancel() {
		if (super.isInitialized()) {
			FacesUtils.resetManagedBean("ProducerHistoryBackingBean");
		}

		return "HISTORY";
	}

	public void searchOptionChanged(ValueChangeEvent event)
	{
		PhaseId phaseId = event.getPhaseId();
		if (phaseId.equals(PhaseId.ANY_PHASE)) {
			event.setPhaseId(PhaseId.UPDATE_MODEL_VALUES);
			event.queue();
		} else if (phaseId.equals(PhaseId.UPDATE_MODEL_VALUES)){
			
			UIComponent component = event.getComponent();
		    if(component instanceof UIInput) {
			   UIInput input = (UIInput)component;
			   input.updateModel(FacesContext.getCurrentInstance());
		}
		
		if(getSearchTypeOption().equalsIgnoreCase("A"))
// SHK
		{
			Calendar cal = Calendar.getInstance(); // Jan 1, 2004 is far back enough for all history
        	cal.set(Calendar.YEAR, 2004);
        	cal.set(Calendar.MONTH, 0);
        	cal.set(Calendar.DAY_OF_MONTH, 1);

        	PPlusUserContext context = (PPlusUserContext) getUserContext();
			Producer producer = context.getCurrentProducer();

			AgthistAhfs1ModelImpl requestData = new AgthistAhfs1ModelImpl();
			requestData.setCompanyCode(producer.getCompanyCode());
			requestData.setAgentId(producer.getProducerId());
	        requestData.setProcessDateBegin(cal.getTime());

	        try {
				ProducerHistoryService service = (ProducerHistoryService) getService("producerHistoryService");
				agthistAhfs1Model = service.getProducerHistoryAndDistributionHistoryRecords(requestData, context);				
// SHK 09/06/2011 121589
				if ((agthistAhfs1Model != null) && (agthistAhfs1Model.size() > 999)) {
					FacesUtils.addErrorMessage("Display limit of 100 pages reached.  Please refine your search criteria to display additional records.");
				}
// SHK 09/06/2011 121589
			} 
			catch (BusinessException e) {
				FacesUtils.addErrorMessages(e);
				e.printStackTrace();
			}
		}
// SHK
		else
// SHK
			FacesUtils.resetManagedBean("ProducerHistoryBackingBean");
// SHK
			
		resetSearchCriteria();
		
		FacesUtils.redirectPage(FacesUtils.getCurrentViewId());
		FacesContext.getCurrentInstance().renderResponse();
		 }
	}
	
	private void resetSearchCriteria()
	{
		setTrxCode("");
		setHistoryPolicyNumber("");
		setProfile("");
		setDistAcct("");
		setDistrProdId("");
		setPayorProdId("");
		setDateType(null);
		setStartDate(null);
		setEndDate(null);
	}
	
	/**
	 * @return A flag indicating whether the <em>History Detail</em> 
	 *         button should be rendered.
	 */
	public boolean isProducerHistoryDetailButtonVisible()
	{
		return isFromProducerDetail
		    && !agthistAhfs1Model.isEmpty()
		    && getAgthistAhfs1ModelSelectedObject() != null;
	}
	
	/**
	 * Respond to a click on the <em>History Detail</em> button.
	 * 
	 * @return A string literal used for JSF navigation.
	 */
	public String showProducerHistoryDetail()
	{
		AgthistAhfs1Model row = getAgthistAhfs1ModelSelectedObject();
		
		if (row == null)
		{
			return null;
		}
		else
		{
			buildHistoryDetailKey(row);
			return "PRODUCER_HISTORY_DETAIL";
		}
	}
	
	/**
	 * A utility method used to determine if two Strings
	 * are equal, taking into account the possibility that one
	 * or both of them may be null.
	 */
	private boolean isEqual(String s1, String s2)
	{
		if (s1 == null && s2 == null)
			return true;
		
		if (s1 == null || s2 == null)
			return false;
		
		return s1.trim().equalsIgnoreCase(s2.trim());
	}
	
	/**
	 * A utility method used to determine if two integers
	 * are equal, taking into account the possibility that one
	 * or both of them may be null.
	 */
	private boolean isEqual(Integer i1, Integer i2)
	{
		if (i1 == null && i2 == null)
			return true;
		
		if (i1 == null || i2 == null)
			return false;
		
		return i1.equals(i2);
	}
}
