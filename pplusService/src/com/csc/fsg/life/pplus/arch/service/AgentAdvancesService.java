package com.csc.fsg.life.pplus.arch.service;

import java.util.List;

import com.csc.fsg.life.biz.exception.BusinessException;
import com.csc.fsg.life.biz.service.Service;
import com.csc.fsg.life.biz.service.ServiceParam;
import com.csc.fsg.life.pplus.policy.bo.PolicyAdvanceCommissionTransaction;
import com.csc.fsg.life.pplus.producer.bo.CoverageAddTrx;
import com.csc.fsg.life.pplus.producer.bo.PolicyAddTrx;

//TODO: Uncomment and complete all metadata specifications.

/**
 * This interface must be implemented by a service used to add a policy, with
 * optional coverage andadvances information.
 * <p>
 * This service has been developed for XML Gateway.
 */
// @ServiceMetaData(functionalId = "???")
public interface AgentAdvancesService
	extends Service
{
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
	// @ServiceMetaData(eventType = "ADD")
	public void add(ServiceParam param, PolicyAddTrx policy, List<CoverageAddTrx> coverages, List<PolicyAdvanceCommissionTransaction> advances)
		throws BusinessException;
}
