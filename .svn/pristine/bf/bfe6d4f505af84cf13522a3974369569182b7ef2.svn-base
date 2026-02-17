package com.csc.fsg.life.webapp.pplus.producer;

import java.util.*;

import org.springframework.util.*;

import com.csc.fsg.life.biz.exception.*;
import com.csc.fsg.life.pplus.arch.bo.*;
import com.csc.fsg.life.pplus.arch.service.*;
import com.csc.fsg.life.webapp.pplus.common.*;
import com.csc.fsg.life.webapp.pplus.search.*;
import com.csc.fsg.life.webapp.pplus.session.*;
import com.csc.fsg.life.webapp.util.*;

/**
 * Custom backing bean for the Producer History Detail page.
 */
public class ProducerHistoryDetailCustomBackingBean
	extends ProducerHistoryDetailBackingBean
{
	private static final long serialVersionUID = -5958602130213738421L;
	private static final List<String> preCalcCompensationEvents = Arrays.asList("AX", "AU");

	public static final String PRODUCER_DETAIL_KEY = "com.csc.fsg.life.webapp.pplus.producer.ProducerHistoryDetailCustomBackingBean.PRODUCER_DETAIL_KEY";

	private FacesErrorUtil errorUtil = null;

	private Map<String, AgthistModel> parameterMap = null;

	/**
	 * Default constructor.
	 */
	public ProducerHistoryDetailCustomBackingBean()
	{
		super();
		errorUtil = new FacesErrorUtil("com.csc.fsg.life.webapp.pplus.producer.ProducerHistoryDetailCustom");
	}

	/**
	 * Lifecycle method used for initialization.
	 */
	@Override
	public void init()
		throws BusinessException
	{
		if (isInitialized())
			return;

		super.init();

		if (isParameterMapPresent())
			retrieveHistory();
		else
			errorUtil.addBundleMessage("missing_key_data");
	}

	/**
	 * Retrieve the history detail information corresponding to the received
	 * input key data.
	 */
	@SuppressWarnings("unchecked")
	private void retrieveHistory()
	{
		try
		{
			parameterMap = (Map<String, AgthistModel>) getParametersMap();
			AgthistModel model = parameterMap.get(PRODUCER_DETAIL_KEY);

			ProducerHistoryDetailService service = (ProducerHistoryDetailService) getService("producerHistoryDetailService");
			agthistModel = service.retrieveDetail(buildServiceParam(), model);
			
			if (agthistModel == null)
				errorUtil.addBundleMessage("unable_to_retrieve");
		}
		catch (BusinessException e)
		{
			FacesUtils.addErrorMessages(e);
			e.printStackTrace();
		}
	}

	/**
	 * Respond to click on the <em>Policy History</em> button.
	 * 
	 * @return String literal used to indicate navigation to the Policy History
	 *         page.
	 */
	public String showPolicyHistory()
	{
		if (preCalcCompensationEvents.contains(agthistModel.getTransId()))
			return showPreCalcCompensationHistoryIndex();
		else
			return showPolicyHistoryIndex();
	}

	/**
	 * In response to click on the <em>Policy History</em> button, navigate to
	 * Pre-Calculated Compensation History page.
	 * 
	 * @return String literal used to indicate navigation to the Pre-Calculated
	 *         Compensation History page.
	 */
	public String showPreCalcCompensationHistoryIndex()
	{
		PPlusSessionData sessionData = (PPlusSessionData) getSessionData();
		PPlusNavigationHistory navHistory = sessionData.getNavigationHistory();

		// If arrived here directly from Pre-Calculated Compensation History,
		// then state of the Pre-Calculated Compensation History backing bean
		// will be automatically restored, and thus no further action is needed
		// here. Otherwise indicate that this state needs to be established.
		if (!navHistory.hasArrivedFromPreCalcCompHistory())
		{
			DetailedSearchCustomBackingBean searchBean = (DetailedSearchCustomBackingBean) FacesUtils.getManagedBean("DetailedSearchBackingBean");
			try
			{
				searchBean.init();
			}
			catch (BusinessException e)
			{
				FacesUtils.addErrorMessages(e);
				e.printStackTrace();
			}

			AgthistModel model = parameterMap.get(PRODUCER_DETAIL_KEY);
			model.setEffectiveDate(agthistModel.getEffectiveDate());
			SearchRequest searchRequest = prepareSearchRequest(searchBean);
			searchRequest.setCompanyCode(model.getCompanyCode());
			searchRequest.setAccountId(model.getPolicyNumber());

			searchBean.search();
		}
		bindParametersMap(parameterMap);
		return "CAJXHISTORY";
	}

	/**
	 * In response to click on the <em>Policy History</em> button, navigate to
	 * Policy History page.
	 * 
	 * @return String literal used to indicate navigation to the Policy History
	 *         page.
	 */
	public String showPolicyHistoryIndex()
	{
		PPlusSessionData sessionData = (PPlusSessionData) getSessionData();
		PPlusNavigationHistory navHistory = sessionData.getNavigationHistory();

		// If arrived here directly from Policy History, then state of the
		// Policy History backing bean will be automatically restored, and thus
		// no further action is needed here. Otherwise indicate that this state
		// needs to be established.
		if (!navHistory.hasArrivedFromPolicyHistory())
		{
			DetailedSearchCustomBackingBean searchBean = (DetailedSearchCustomBackingBean) FacesUtils.getManagedBean("DetailedSearchBackingBean");

			try
			{
				searchBean.init();
			}
			catch (BusinessException e)
			{
				FacesUtils.addErrorMessages(e);
				e.printStackTrace();
			}

			AgthistModel model = parameterMap.get(PRODUCER_DETAIL_KEY);
			SearchRequest searchRequest = prepareSearchRequest(searchBean);
			searchRequest.setCompanyCode(model.getCompanyCode());
			searchRequest.setAccountId(model.getPolicyNumber());

			searchBean.search();
			bindParametersMap(parameterMap);
		}

		return "POLHISTORY";
	}

	/**
	 * Respond to click on the <em>Producer History</em> button.
	 * 
	 * @return String literal used to indicate navigation to the Producer
	 *         History page.
	 */
	public String showProducerHistoryIndex()
	{
		PPlusSessionData sessionData = (PPlusSessionData) getSessionData();
		PPlusNavigationHistory navHistory = sessionData.getNavigationHistory();

		// If arrived here directly from Producer History, then state of the
		// Producer History backing bean will be automatically restored, and
		// thus no further action is needed here. Otherwise indicate that this
		// state needs to be established.
		if (!navHistory.hasArrivedFromProducerHistory())
		{
			DetailedSearchCustomBackingBean searchBean = (DetailedSearchCustomBackingBean) FacesUtils.getManagedBean("DetailedSearchBackingBean");

			try
			{
				searchBean.init();
			}
			catch (BusinessException e)
			{
				FacesUtils.addErrorMessages(e);
				e.printStackTrace();
			}

			AgthistModel model = parameterMap.get(PRODUCER_DETAIL_KEY);
			SearchRequest searchRequest = prepareSearchRequest(searchBean);
			searchRequest.setCompanyCode(model.getCompanyCode());
			searchRequest.setProducerId(model.getAgentId());

			searchBean.search();
			bindParametersMap(parameterMap);
		}

		return "HISTORY";
	}

	/**
	 * @return An instance of search request bean with key fields initialized to
	 *         empty strings.
	 */
	private SearchRequest prepareSearchRequest(DetailedSearchCustomBackingBean searchBean)
	{
		SearchRequest searchRequest = searchBean.getSearchRequest();
		searchRequest.setCompanyCode("");
		searchRequest.setProducerId("");
		searchRequest.setAccountId("");
		searchRequest.setOfficeId("");
		searchRequest.setSocialSecurityNumber("");
		return searchRequest;
	}

	/**
	 * @return A flag indicating whether
	 *         <em>Show Policy History<em> button should be disabled.
	 */
	public boolean isShowPolicyHistoryDisabled()
	{
		return agthistModel == null || !StringUtils.hasText(agthistModel.getPolicyNumber());
	}
}
