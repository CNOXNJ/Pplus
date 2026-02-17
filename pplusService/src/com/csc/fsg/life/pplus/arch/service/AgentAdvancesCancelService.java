package com.csc.fsg.life.pplus.arch.service;

import com.csc.fsg.life.biz.exception.BusinessException;
import com.csc.fsg.life.biz.service.Service;
import com.csc.fsg.life.biz.service.ServiceParam;
import com.csc.fsg.life.pplus.policy.bo.AgentAdvancesCancel;

//TODO: Uncomment and complete all metadata specifications.

/**
 * This interface must be implemented by a service used to cancel a submitted
 * policy with optional coverage andadvances information.
 * <p>
 * This service has been developed for XML Gateway.
 */
// @ServiceMetaData(functionalId = "???")
public interface AgentAdvancesCancelService
	extends Service
{
	/**
	 * Cancel a submitted policy with optional coverages and advances
	 * information.
	 * 
	 * @param param
	 *        User-session specific run-time information.
	 * 
	 * @param cancelInfo
	 *        Information required to identify the policy to be canceled, and to
	 *        cancel it.
	 * 
	 * @exception BusinessException
	 */
	// @ServiceMetaData(eventType = "UPDATE")
	public void cancelAgentAdvances(ServiceParam param, AgentAdvancesCancel cancelInfo)
		throws BusinessException;
}
