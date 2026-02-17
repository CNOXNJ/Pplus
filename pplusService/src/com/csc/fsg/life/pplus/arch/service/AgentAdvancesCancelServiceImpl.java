package com.csc.fsg.life.pplus.arch.service;

import org.springframework.stereotype.Service;

import com.csc.fsg.life.biz.exception.BusinessException;
import com.csc.fsg.life.biz.service.BusinessService;
import com.csc.fsg.life.biz.service.ServiceManagerInput;
import com.csc.fsg.life.biz.service.ServiceParam;
import com.csc.fsg.life.pplus.policy.bo.AgentAdvancesCancel;

/**
 * This service has been developed for XML Gateway.
 */
@Service("agentAdvancesCancelService")
public class AgentAdvancesCancelServiceImpl
	extends BusinessService
	implements AgentAdvancesCancelService
{

	public AgentAdvancesCancelServiceImpl() {
		eventId = "505";
	}
	private static final long serialVersionUID = 8492504987515430457L;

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
	public void cancelAgentAdvances(ServiceParam param, AgentAdvancesCancel cancelInfo)
		throws BusinessException
	{
		// Build service manager input.
		ServiceManagerInput smi = new ServiceManagerInput(param, eventId, this, ServiceManagerInput.EVENT_MODE_UPDATE);
		smi.setEventName("AgentAdvancesCancelService.cancelAgentAdvances");
		smi.addInputObject(cancelInfo);

		// Invoke the event using Service Manager.
		invoke(param, smi);
	}
}
