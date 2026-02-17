package com.csc.fsg.life.pplus.arch.dao;

import java.util.List;

import org.springframework.dao.DataAccessException;

import com.csc.fsg.life.pplus.arch.bo.NpadModel;

/**
	Data access interface for table NPAD.
**/
public interface NpadDAO
{

	/**
	 *	Query NPAD by using the primary keys in the given model.
	 *  Primary Keys are:
     *    companyCd
     *    agencyNum
     *    agentId
     *    noteType
     *    pageNum
     *    originalOperid
     *    originalDtR
     *    changedOperid
     *    changedDtR
     *    notepadData
     *    notepadLastPage
     *    timeStamp
	 *  @param model The object containing primary key values to query on.
	 *  @return the row object that matched the query.
	 */
	public NpadModel selectByPrimaryKey(NpadModel model) throws DataAccessException;
	
	/**
	 *	Query NPAD for 1 or many records.  The query will be
	 *	dynamically created based upon the populated attributes in the
	 *	given model.
	 *  @param model The object containing values to query on.
	 *  @return the list of rows that matched the query.
	 */
	public List<NpadModel> selectListFromNPAD(NpadModel model) throws DataAccessException;
}
