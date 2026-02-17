package com.csc.fsg.life.pplus.arch.dao;

import java.util.List;

import com.csc.fsg.life.pplus.arch.bo.TobroModel;

/**
	Data access interface for table TOBRO.
**/
public interface TobroDAO
{

	/**
	 *	Query TOBRO by using the primary keys in the given model.
	 *  Primary Keys are:
     *    companyCode
     *    errorCode
     *    userArea
     *    severityCode
     *    statusIndicator
     *    errorMessage
	 *  @param model The object containing primary key values to query on.
	 *  @return the row object that matched the query.
	 */
	public TobroModel selectByPrimaryKey(TobroModel model);
	
	/**
	 *	Query TOBRO for 1 or many records.  The query will be
	 *	dynamically created based upon the populated attributes in the
	 *	given model.
	 *  @param model The object containing values to query on.
	 *  @return the list of rows that matched the query.
	 */
	public List selectListFromTOBRO(TobroModel model);
}
