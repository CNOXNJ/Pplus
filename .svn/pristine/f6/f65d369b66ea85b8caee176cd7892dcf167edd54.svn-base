package com.csc.fsg.life.pplus.arch.service;

import org.springframework.stereotype.Service;

import java.util.List;

import com.csc.fsg.life.biz.exception.BusinessException;
import com.csc.fsg.life.biz.service.BusinessService;
import com.csc.fsg.life.biz.service.BusinessServiceException;
import com.csc.fsg.life.biz.service.ServiceManagerInput;
import com.csc.fsg.life.biz.service.ServiceManagerResult;
import com.csc.fsg.life.biz.service.ServiceParam;
import com.csc.fsg.life.pplus.producer.bo.AgentValidation;

/**
 * This service has been developed for XML Gateway.
 */
@Service("agentValidationService")
public class AgentValidationServiceImpl
	extends BusinessService
	implements AgentValidationService
{

	public AgentValidationServiceImpl() {
		eventId = "22812";
	}
	private static final long serialVersionUID = 5940958809581734435L;

	/**
	 * Validate Agent data in <em>agent</em>.
	 * 
	 * @param param
	 *        User-session specific run-time information.
	 * 
	 * @param agent
	 *        Container for the data to be validated.
	 * 
	 * @return Validation response encapsulated in an instance of
	 *         <code>WsAgentValidation</code> copy object.
	 * 
	 * @exception BusinessException
	 */
	public AgentValidation validateAgent(ServiceParam param, AgentValidation agent)
		throws BusinessException
	{
		// Build service manager input.
		ServiceManagerInput smi = new ServiceManagerInput(param, eventId, this, ServiceManagerInput.EVENT_MODE_INQUIRY);
		smi.setEventName("AgentValidationService.validate");
		smi.addInputObject(agent);

		// Invoke the event using Service Manager.
		ServiceManagerResult result = invoke(param, smi);

		// Verify that we have a result.
		List<?> returnObjects = result.getReturnObjects();
		if (returnObjects == null || returnObjects.size() == 0)
			throw new BusinessServiceException("No record found");

		// Return the first returned object.
		return (AgentValidation) returnObjects.get(0);
	}
}
