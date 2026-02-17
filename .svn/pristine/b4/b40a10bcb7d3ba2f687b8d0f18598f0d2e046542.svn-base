package com.csc.fsg.life.pplus.arch.service;

import org.springframework.stereotype.Service;

import java.util.List;

import com.csc.fsg.life.biz.exception.BusinessException;
import com.csc.fsg.life.biz.service.BusinessService;
import com.csc.fsg.life.biz.service.ServiceManagerInput;
import com.csc.fsg.life.biz.service.ServiceParam;
import com.csc.fsg.life.pplus.policy.bo.PolicyAdvanceCommissionTransaction;
import com.csc.fsg.life.pplus.producer.bo.CoverageAddTrx;
import com.csc.fsg.life.pplus.producer.bo.PolicyAddTrx;

/**
 * This service has been developed for XML Gateway.
 */
@Service("agentAdvancesService")
public class AgentAdvancesServiceImpl
	extends BusinessService
	implements AgentAdvancesService
{

	public AgentAdvancesServiceImpl() {
		eventId = "103";
	}
	private static final long serialVersionUID = -686478029513973978L;

	/**
	 * Add a policy with optional coverages and advances information.
	 * 
	 * @param param
	 *        User-session specific run-time information.
	 * 
	 * @param policy
	 *        Container for data used to generate the Account Submit (NEA)
	 *        transaction.
	 * 
	 * @param coverages
	 *        A list of objects, each used to generate a Coverage Submit (NGS)
	 *        transaction. If coverage information is not to be submitted,
	 *        <em>coverages</em> can either be <code>null</code>, or an empty
	 *        list.
	 * 
	 * @param advances
	 *        A list of objects, each used to generate an Advance Submit (NAA)
	 *        transaction. If coverage information is not to be submitted,
	 *        <em>advances</em> can either be <code>null</code>, or an empty
	 *        list.
	 * 
	 * @exception BusinessException
	 */
	public void add(ServiceParam param, PolicyAddTrx policy, List<CoverageAddTrx> coverages, List<PolicyAdvanceCommissionTransaction> advances)
		throws BusinessException
	{
		// Build service manager input.
		ServiceManagerInput smi = new ServiceManagerInput(param, eventId, this, ServiceManagerInput.EVENT_MODE_ADD);
		smi.setEventName("AgentAdvances.add");
		smi.addInputObject(policy);

		// If coverages info is available, than add it to service manager input.
		if (coverages != null)
			for (CoverageAddTrx coverage : coverages)
				smi.addInputObject(coverage);

		// If advances info is available, than add it to service manager input.
		if (advances != null)
			for (PolicyAdvanceCommissionTransaction advance : advances)
				smi.addInputObject(advance);

		// Invoke the event using Service Manager.
		invoke(param, smi);
	}
}
