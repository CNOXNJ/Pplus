package com.csc.fsg.life.pplus.arch.dao;

import java.util.List;

import org.springframework.dao.DataAccessException;

import com.csc.fsg.life.pplus.arch.bo.AgtccModel;

/**
	Data access interface for table AGTCC.
**/
public interface AgtccDAO
{

	/**
	 *	Query AGTCC by using the primary keys in the given model.
	 *  Primary Keys are:
     *    companyCode
     *    agentId
     *    commType
	 *  @param model The object containing primary key values to query on.
	 *  @return the row object that matched the query.
	 */
	public AgtccModel selectByPrimaryKey(AgtccModel model)throws DataAccessException;
	
	/**
	 *	Query AGTCC for 1 or many records.  The query will be
	 *	dynamically created based upon the populated attributes in the
	 *	given model.
	 *  @param model The object containing values to query on.
	 *  @return the list of rows that matched the query.
	 */
	public List<AgtccModel> selectListFromAGTCC(AgtccModel model)throws DataAccessException;
}
