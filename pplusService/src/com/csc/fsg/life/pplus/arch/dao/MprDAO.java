package com.csc.fsg.life.pplus.arch.dao;

import java.util.List;

import org.springframework.dao.DataAccessException;

import com.csc.fsg.life.pplus.arch.bo.MprModel;

/**
	Data access interface for table MPR.
**/
public interface MprDAO
{

	/**
	 *	Query MPR by using the primary keys in the given model.
	 *  Primary Keys are:
     *    mstrAgentId
     *    mstrCompanyCode
	 *  @param model The object containing primary key values to query on.
	 *  @return the row object that matched the query.
	 */
	public MprModel selectByPrimaryKey(MprModel model) throws DataAccessException;
	
	/**
	 *	Query MPR for 1 or many records.  The query will be
	 *	dynamically created based upon the populated attributes in the
	 *	given model.
	 *  @param model The object containing values to query on.
	 *  @return the list of rows that matched the query.
	 */
	public List<MprModel> selectListFromMPR(MprModel model) throws DataAccessException;
}
