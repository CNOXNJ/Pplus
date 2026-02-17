package com.csc.fsg.life.webapp.pplus.policy;

import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

import javax.faces.application.NavigationHandler;
import javax.faces.component.UIComponent;
import javax.faces.component.UIInput;
import javax.faces.context.FacesContext;
import javax.faces.event.ValueChangeEvent;

import org.springframework.dao.DataAccessException;

import com.csc.fsg.life.biz.bo.BusinessObjectException;
import com.csc.fsg.life.biz.exception.BusinessException;
import com.csc.fsg.life.biz.service.ServiceManagerException;
import com.csc.fsg.life.pplus.arch.bo.AgthistModel;
import com.csc.fsg.life.pplus.arch.service.DetailedSearchService;
import com.csc.fsg.life.pplus.context.PPlusUserContext;
import com.csc.fsg.life.webapp.pplus.producer.ProducerHistoryDetailCustomBackingBean;
import com.csc.fsg.life.webapp.util.FacesErrorUtil;
import com.csc.fsg.life.webapp.util.FacesUtils;
import com.ibatis.common.jdbc.exception.NestedSQLException;

/**
 * Basic backing bean for the PerCalcCompensationHistory event.
 */
public class PreCalcCompensationHistoryCustomBackingBean 
    extends PreCalcCompensationHistoryBackingBean 
{
	
	private static final String AGENT_HISTORY_INDEX_BOOKMARK = "CAJXHistoryIndex";
	private boolean isFromProducerDetail = false ;
	private AgthistModel detailKey = null;
	private FacesErrorUtil errorUtil = null;
	/**
	 * Default constructor.
	 */
	public PreCalcCompensationHistoryCustomBackingBean()
	{
		errorUtil = new FacesErrorUtil("com.csc.fsg.life.webapp.pplus.policy.PreCalcCompensationHistoryCustom");
	}
	/**
	 * Lifecycle method used to initialize any beans prior to page load.
	 * @throws BusinessException If there is an exception during initialization.
	 */
	@Override
	public void init() throws BusinessException
	{
		// detailKey will be initialized with value only when 
		// this page is navigated from ProducerHistoryDetailPage.
		// otherwise it will be set to a NULL value
		if(getParametersMap() != null)
			detailKey = buildSearchInputFromDetailDisplay();
		else 
			detailKey = null ;
		
		if(isInitialized())
			return ;
		
		super.init();
		
		if(detailKey != null)
		{
			isFromProducerDetail = true ;
			setSearchTypeOption("B");
			setDateSearchType("E");
			setStartDate(detailKey.getEffectiveDate());
			setEndDate(detailKey.getEffectiveDate());
		}
		else
		{
			isFromProducerDetail = false ;
			setDateSearchType(null);
		}
		populateCAJXIndex();
		
		// If isFromProducerDetail is true, the user is navigating 
		// from Producer History Detail page, which in turn had been 
		// displayed from the Policy History page or Producer History Index Page.
		if (isFromProducerDetail)
			highlightEvent(detailKey);
		
	}
	
	/**
	 * Make any necessary adjustments to the input key data, to ensure, 
	 * that when the event index list is displayed, it includes 
	 * the row corresponding to the detail event display, which this page 
	 * is navigating from. 
	 */
	private AgthistModel buildSearchInputFromDetailDisplay()
		throws BusinessException
	{
		Map<String, AgthistModel> parameters = (Map<String, AgthistModel>) getParametersMap();
		AgthistModel model = parameters.get(ProducerHistoryDetailCustomBackingBean.PRODUCER_DETAIL_KEY);
		return model;
	}
	
	
	/**
	 * Search AGTHIST for records that have the same policy number and company code 
	 * as specified in the search criteria on Main Search/Quick Search/Simple Search. 
	 * or 
	 * Search AGTHIST for records that have the same policy number ,company code 
	 * and effective date 
	 * as that of the detail user viewed on Producer History Detail Page. 
	 */
	private void populateCAJXIndex()
	{
		PPlusUserContext pplusContext = (PPlusUserContext)getUserContext();
		AgthistModel requestData= (AgthistModel)getBean("agthistModel");
		
		// if the policy context data is available, Process a search in AGTHIST 
		// to populate CAJX Index.
		if(pplusContext.getCurrentPolicy() != null){
			
			requestData.setCompanyCode(getUserContext().getCompanyCode());
			requestData.setPolicyNumber(pplusContext.getCurrentPolicy().getPolicyNumber());

			try{
				List<AgthistModel> agthistRecords = ((DetailedSearchService)getService("detailedSearchService")).selectListFromAGTHIST(getUserContext(), requestData);
				
				// Before populating TableModel with new records 
				// clear the TableModel
				// clear any current row selection
				agthistModel.clear();
				agthistModelClearSelectedRows(null);
				
				// iterate through all records and eliminate those which do not match
				// search criteria.
				for (Iterator<AgthistModel> iterator = agthistRecords.iterator(); iterator.hasNext();) {
					AgthistModel agthistObject = (AgthistModel) iterator.next();
					
					if(agthistObject.getOriginalTrxCode().equalsIgnoreCase("CAJX")){
						// if search type is 'B'(Search By) i.e. a custom search needs to be done.
						if(searchTypeOption.equalsIgnoreCase("B")){
							if(getDateSearchType() != null)
							{
								if(getDateSearchType().equalsIgnoreCase("E"))
								{
									if(agthistObject.getEffectiveDate() == null)
										continue ;
									if( agthistObject.getEffectiveDate().before(getStartDate())
											||  agthistObject.getEffectiveDate().after(getEndDate()))
										continue ;
								}
								else if(getDateSearchType().equalsIgnoreCase("P"))
								{
									if(agthistObject.getProcessDate() == null)
										continue ;
									if( agthistObject.getProcessDate().before(getStartDate())
											||  agthistObject.getProcessDate().after(getEndDate()))
										continue ;
								}
							}
						}
						agthistModel.add(agthistObject);
					}
					else
						FacesUtils.addErrorMessage(errorUtil.getMessage("pol_not_found"));
			   }
			}
			catch (DataAccessException e) {
				String sqlState = ((NestedSQLException)e.getCause()).getSQLState();
				FacesUtils.addErrorMessage(sqlErrorUtil.getMessage(sqlState));
			}
			
		}
	}
	
	public void agthistModelSelectedRowChanged(ValueChangeEvent event)throws BusinessObjectException, ServiceManagerException, BusinessException
	{
		UIComponent component = event.getComponent();
		
		if(component instanceof UIInput) {
			UIInput input = (UIInput)component;
			input.updateModel(FacesContext.getCurrentInstance());
		}
	
		AgthistModel selectedRecord = getAgthistModelSelectedObject();
		if (selectedRecord != null)
		{
				buildHistoryDetailKey(selectedRecord);
				
				setDateSearchType(null);
				setInitialized(false);
				FacesContext facesContext = FacesContext.getCurrentInstance();
				NavigationHandler navigator = facesContext.getApplication().getNavigationHandler();
				navigator.handleNavigation(facesContext, null, "PRODUCER_HISTORY_DETAIL");
		}
		
		// renderResponse() should not be called here, as it is preventing propagation 
		// of model values to visual components (for example row selections persist, even 
		// though they become meaningless and cause errors). 
	}
	
	public String processSearch()
	{
		if(validateSearchCriteria().equalsIgnoreCase("pass")){
			agthistModelDataClearSelectedPage();
			populateCAJXIndex();
		}
		return "CAJXHISTORY" ;
		
	}
	
	private void buildHistoryDetailKey(AgthistModel model)
	{
		Map<String, AgthistModel> param = new HashMap<String, AgthistModel>();
		param.put(ProducerHistoryDetailCustomBackingBean.PRODUCER_DETAIL_KEY, model);
		bindParametersMap(param);
	}
	
	private String validateSearchCriteria()
	{
		String result = "pass" ;
		
		if(getSearchTypeOption().equalsIgnoreCase("B"))
		{
			if(getDateSearchType() != null)
			{
				if(getStartDate() == null)
				{
					FacesUtils.addErrorMessage("startDate", errorUtil.getMessage("invalid_strt_dte"));
					result = "fail" ;
				}
				
				if(getEndDate() == null)
				{
					FacesUtils.addErrorMessage("endDate", errorUtil.getMessage("invalid_end_dte"));
					result = "fail" ;
					return result ;
				}
				if(getStartDate()!=null)
				{
					if(getStartDate().after(getEndDate()))
					{
						FacesUtils.addErrorMessage("endDate", errorUtil.getMessage("end_dte_lt_strt_dte"));
						result = "fail" ;
					}
				}
			}
		}
		
		return result ;
	}
	
	/**
	 * Highlight the row corresponding to the event identified 
	 * by <em>detailKey</em>.
	 */
	private void highlightEvent(AgthistModel detailKey)
	{
		@SuppressWarnings("unchecked")
		List<AgthistModel> events = getAgthistModelTableModel();
		
		// Find the row corresponding to the event identified by detailKey.
		int idx = -1;
		for (int i = 0, n = events.size(); i < n; i++)
		{
			AgthistModel event = events.get(i);
			if (isEqual(event.getCompanyCode(), detailKey.getCompanyCode())
			 && isEqual(event.getPolicyNumber(), detailKey.getPolicyNumber())
			 && isEqual(event.getPolicyFileCode().toString(), detailKey.getPolicyFileCode().toString())
			 && isEqual(event.getAgentId(), detailKey.getAgentId())
			 && isEqual(event.getAgentFileCode().toString(), detailKey.getAgentFileCode().toString()))
			{
				idx = i;
				break;
			}
		}
		
		// Set data scroller to display the applicable table page, 
		// and highlight the row corresponding to the identified event.
		if (idx >= 0)
		{
			int pageSize = getAgthistModelData().getRows();
			getAgthistModelData().setFirst((idx / pageSize) * pageSize);
			setAgthistModelSelectedRows("AgthistModel_" + idx);
		}
	}
	
	/**
	 * @return A flag indicating whether the <em>History Detail</em> 
	 *         button should be rendered.
	 */
	public boolean isProducerHistoryDetailButtonVisible()
	{
		return isFromProducerDetail
		    && getAgthistModelSelectedObject() != null;
	}
	
	/**
	 * Respond to a click on the <em>History Detail</em> button.
	 * 
	 * @return A string literal used for JSF navigation.
	 */
	public String showProducerHistoryDetail()
	{
		AgthistModel selectedRecord = getAgthistModelSelectedObject();

		if (selectedRecord == null)
		{
			return null;
		}
		else
		{
			buildHistoryDetailKey(selectedRecord);
			setInitialized(false);
			scrollInstruction = AGENT_HISTORY_INDEX_BOOKMARK;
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
}