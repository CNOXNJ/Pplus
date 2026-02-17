package com.csc.fsg.life.pplus.arch.dao;

import java.util.List;

import org.springframework.dao.DataAccessException;

import com.csc.fsg.life.pplus.arch.bo.ApptsModel;

/**
	Data access interface for table APPTS.
**/
public interface ApptsDAO
{

	/**
	 *	Query APPTS by using the primary keys in the given model.
	 *  Primary Keys are:
     *    companyCode
     *    agentId
     *    stateCode
     *    statCompanyCode
     *    apptType
     *    entryNumber
     *    lobCode
     *    lobEffectiveDate
     *    lobTermDate
     *    lobApptStatus
     *    lobPriorStatus
     *    lobTermReason
	 *  @param model The object containing primary key values to query on.
	 *  @return the row object that matched the query.
	 */
	public ApptsModel selectByPrimaryKey(ApptsModel model);
	
	/**
	 *	Query APPTS for 1 or many records.  The query will be
	 *	dynamically created based upon the populated attributes in the
	 *	given model.
	 *  @param model The object containing values to query on.
	 *  @return the list of rows that matched the query.
	 */
	public List<ApptsModel> selectListFromAPPTS(ApptsModel model)throws DataAccessException;
}
