package com.csc.fsg.life.pplus.arch.dao;

import java.util.List;

import org.springframework.dao.DataAccessException;

import com.csc.fsg.life.pplus.arch.bo.AgencyModel;

/**
	Data access interface for table AGENCY.
**/
public interface AgencyDAO
{

	/**
	 *	Query AGENCY by using the primary keys in the given model.
	 *  Primary Keys are:
     *    companyCode
     *    agencyNumber
     *    effectiveDte
     *    terminationDte
     *    lastChgOperator
     *    agencyType
     *    agencyState
     *    managementAgent
     *    advIntRateCode
     *    secIntRateCode
     *    agencyName
     *    userArea1
     *    userArea2
     *    lastChangeDte
     *    aprCounter
     *    dartTranslate
     *    dartEffectiveDte
     *    dartTerminDte
     *    timeStamp
	 *  @param model The object containing primary key values to query on.
	 *  @return the row object that matched the query.
	 */
	public AgencyModel selectByPrimaryKey(AgencyModel model) throws DataAccessException;
	
	/**
	 *	Query AGENCY for 1 or many records.  The query will be
	 *	dynamically created based upon the populated attributes in the
	 *	given model.
	 *  @param model The object containing values to query on.
	 *  @return the list of rows that matched the query.
	 */
	public List<AgencyModel> selectListFromAGENCY(AgencyModel model)throws DataAccessException;
}
