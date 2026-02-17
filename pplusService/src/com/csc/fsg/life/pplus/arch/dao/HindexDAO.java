package com.csc.fsg.life.pplus.arch.dao;

import java.util.List;

import org.springframework.dao.DataAccessException;

import com.csc.fsg.life.pplus.arch.bo.HindexModel;

/**
	Data access interface for table HINDEX.
**/
public interface HindexDAO
{

	/**
	 *	Query HINDEX by using the primary keys in the given model.
	 *  Primary Keys are:
     *    recordType
     *    companyCode
     *    agentId
     *    agentProfile
     *    compEffectiveDte
     *    superiorAgentId
     *    superiorAgtPro
     *    lastChgOperator
     *    lastChangeDte
     *    timeStamp
	 *  @param model The object containing primary key values to query on.
	 *  @return the row object that matched the query.
	 */
	public HindexModel selectByPrimaryKey(HindexModel model) throws DataAccessException;
	
	/**
	 *	Query HINDEX for 1 or many records.  The query will be
	 *	dynamically created based upon the populated attributes in the
	 *	given model.
	 *  @param model The object containing values to query on.
	 *  @return the list of rows that matched the query.
	 */
	public List<HindexModel> selectListFromHINDEX(HindexModel model) throws DataAccessException;
	
	public List<HindexModel> getSuperiorAgentInfo(HindexModel model) throws DataAccessException;
}
