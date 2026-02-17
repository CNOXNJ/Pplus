package com.csc.fsg.life.pplus.arch.dao;

import java.util.List;

import org.springframework.dao.DataAccessException;

import com.csc.fsg.life.pplus.arch.bo.PprModel;

/**
	Data access interface for table PPR.
**/
public interface PprDAO
{

	/**
	 *	Query PPR by using the primary keys in the given model.
	 *  Primary Keys are:
     *    companyCode
     *    policyNumber
     *    producerGrpCode
     *    terminationDte
     *    lvl1AgentRoleCd
     *    level1AgentId
     *    level1AgtPro
     *    lastChgOperator
     *    lastChangeDte
     *    effectiveDte
     *    commPctSplit1st
     *    commPctSplitRnl
     *    prodPctSplit1st
     *    prodPctSplitRnl
     *    hierOrideInd
     *    regionNumber
	 *  @param model The object containing primary key values to query on.
	 *  @return the row object that matched the query.
	 */
	public PprModel selectByPrimaryKey(PprModel model) throws DataAccessException;
	
	/**
	 *	Query PPR for 1 or many records.  The query will be
	 *	dynamically created based upon the populated attributes in the
	 *	given model.
	 *  @param model The object containing values to query on.
	 *  @return the list of rows that matched the query.
	 */
	public List<PprModel> selectListFromPPR(PprModel model) throws DataAccessException;
}
