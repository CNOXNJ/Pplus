package com.csc.fsg.life.webapp.pplus.producer;

import java.util.List;

import org.springframework.dao.DataAccessException;

import com.csc.fsg.life.context.UserContext;
import com.csc.fsg.life.pplus.arch.bo.ContractModel;
import com.csc.fsg.life.pplus.arch.bo.Producer;
import com.csc.fsg.life.pplus.arch.service.DetailedSearchService;
import com.csc.fsg.life.pplus.context.PPlusUserContext;
import com.csc.fsg.life.webapp.common.BaseSessionData;
import com.csc.fsg.life.webapp.event.BaseEventConditionHandler;
import com.csc.fsg.life.webapp.event.PPlusEventConditionHandler;
import com.csc.fsg.life.webapp.event.PPlusEventConditionResult;
import com.csc.fsg.life.webapp.util.FacesUtils;

/**
 *	Event condition handler for Producer Agreement page
 */
public class AgreementInquiryMaintenanceEventConditionHandler extends BaseEventConditionHandler
    implements PPlusEventConditionHandler
{

	/**
     * Method used when rendering navigation items.  If
     * EventConditionResult.enabled = false, then the item will be 
     * disabled.  If disabled, EventConditionHandler.message will
     * be used to display a message to the user indicating why it
     * is disabled.
     * 
     * @param userContext   User context
     * @param sessionData   Session data
     * @see PPlusEventConditionResult
     * @return  result that is used to determine if the navigation
     *          item should be enabled.
     */
    public PPlusEventConditionResult isEventEnabled(UserContext userContext, BaseSessionData sessionData)
    {
        PPlusEventConditionResult result = new PPlusEventConditionResult();
        
        // get current user context
        PPlusUserContext context = (PPlusUserContext)userContext;

		Producer producer = context.getCurrentProducer();
		if (producer == null) 
			return result;

		if(context.isProdAdjFromPending_ErrorEvent()){
            result.setEnabled(false);
            result.setMessage("Pending/Error Events Update Trx: Producer Adjustments");
        }
		
		ContractModel request = (ContractModel) getBean("contractModel");
		request.setCompanyCode(producer.getCompanyCode());
		request.setAgentId(producer.getProducerId());
		try {
			List<ContractModel> contractList = ((DetailedSearchService)getBean("detailedSearchService")).selectListFromCONTRACT(context, request);

			if(contractList.isEmpty()){
	            result.setEnabled(false);
	            result.setMessage("No Contracts for this Producer");
	        }
		} catch (DataAccessException e) {
			e.printStackTrace();
			FacesUtils.addErrorMessage(e.getMessage());
			return null;
		}
        return result;
    }

    /**
     * Interface method used when rendering navigation items.  If
     * EventConditionResult.visible = false, then the item will be 
     * hidden.  
     *  
     * @param userContext   User context
     * @param sessionData   Session data
     * @see PPlusEventConditionResult
     * @return  result that is used to determine if the navigation
     *          item should be visible.
     */
	public PPlusEventConditionResult isEventVisible(UserContext userContext,
			BaseSessionData sessionData) {
        PPlusEventConditionResult result = new PPlusEventConditionResult();
        result.setVisible(true);

        return result;
	}
}