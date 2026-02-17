package com.csc.fsg.life.pplus.arch.dao;

import java.util.List;

import org.springframework.dao.DataAccessException;

import com.csc.fsg.life.pplus.arch.bo.AdvanceModel;

/**
	Data access interface for table ADVANCE.
**/
public interface AdvanceDAO
{

	/**
	 *	Query ADVANCE by using the primary keys in the given model.
	 *  Primary Keys are:
     *    companyCode
     *    policyNumber
     *    producerGrpCode
     *    lvl1AgentRoleCd
     *    level1AgentId
     *    level1AgentPro
     *    agentId
     *    agentProfile
     *    coverageSeqNo
     *    advEffectiveDte
     *    initialAdvAmt
     *    offsetRecoupTot
     *    schedRecoupDte
     *    advanceToDte
     *    userArea1
	 *  @param model The object containing primary key values to query on.
	 *  @return the row object that matched the query.
	 */
	public AdvanceModel selectByPrimaryKey(AdvanceModel model);
	
	/**
	 *	Query ADVANCE for 1 or many records.  The query will be
	 *	dynamically created based upon the populated attributes in the
	 *	given model.
	 *  @param model The object containing values to query on.
	 *  @return the list of rows that matched the query.
	 */
	public List<AdvanceModel> selectListFromADVANCE(AdvanceModel model)throws DataAccessException;
}
