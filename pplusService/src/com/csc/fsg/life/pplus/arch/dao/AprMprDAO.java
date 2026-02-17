package com.csc.fsg.life.pplus.arch.dao;

import org.springframework.dao.DataAccessException;

import com.csc.fsg.life.pplus.arch.bo.AprMprModel;

/**
	Data access interface for table APR.
**/
public interface AprMprDAO
{

	/**
	 *	Query APR and MPR by using the primary keys in the given model.
	 *  Primary Keys are:
     *    companyCode
     *    agentId
	 *  @param model The object containing primary key values to query on.
	 *  @return the row object that matched the query.
	 */
	public AprMprModel selectAgentFromAprMpr(AprMprModel model)throws DataAccessException;
}
