package com.csc.fsg.life.pplus.arch.dao;

import java.util.List;

import org.springframework.dao.DataAccessException;

import com.csc.fsg.life.pplus.arch.bo.PifModel;

/**
	Data access interface for table PIF.
**/
public interface PifDAO
{

	/**
	 *	Query PIF by using the primary keys in the given model.
	 *  Primary Keys are:
     *    companyCode
     *    planId
     *    terminationDte
	 *  @param model The object containing primary key values to query on.
	 *  @return the row object that matched the query.
	 */
	public PifModel selectByPrimaryKey(PifModel model)throws DataAccessException;
	
	/**
	 *	Query PIF for 1 or many records.  The query will be
	 *	dynamically created based upon the populated attributes in the
	 *	given model.
	 *  @param model The object containing values to query on.
	 *  @return the list of rows that matched the query.
	 */
	public List<PifModel> selectListFromPIF(PifModel model)throws DataAccessException;
}
