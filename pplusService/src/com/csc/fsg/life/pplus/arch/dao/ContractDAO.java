package com.csc.fsg.life.pplus.arch.dao;

import java.util.List;

import org.springframework.dao.DataAccessException;

import com.csc.fsg.life.pplus.arch.bo.ContractModel;

/**
	Data access interface for table CONTRACT.
**/
public interface ContractDAO
{

	/**
	 *	Query CONTRACT by using the primary keys in the given model.
	 *  Primary Keys are:
     *    companyCode
     *    agentId
     *    contractType
     *    terminationDte
     *    lastChgOperator
     *    lastChangeDte
     *    effectiveDte
     *    statusCode
     *    repContractType
     *    commVestingCode
     *    commVestingDur
     *    abcQualifier
     *    abcFactor
     *    prevContrType
     *    servFeeVestCde
     *    servFeeVestDur
     *    expAllowVestCde
     *    expAllowVestDur
     *    abcVestingCode
     *    abcVestingDur
     *    timeStamp
     *    templateInd
     *    templateId
     *    vestingRule
     *    durationCalcRule
	 *  @param model The object containing primary key values to query on.
	 *  @return the row object that matched the query.
	 */
	public ContractModel selectByPrimaryKey(ContractModel model) throws DataAccessException;
	
	/**
	 *	Query CONTRACT for 1 or many records.  The query will be
	 *	dynamically created based upon the populated attributes in the
	 *	given model.
	 *  @param model The object containing values to query on.
	 *  @return the list of rows that matched the query.
	 */
	public List<ContractModel> selectListFromCONTRACT(ContractModel model) throws DataAccessException;
}
