package com.csc.fsg.life.pplus.arch.dao;

import java.util.List;

import com.csc.fsg.life.pplus.arch.bo.Aprs2Model;

/**
	Data access interface for table APRS2.
**/
public interface Aprs2DAO
{

	/**
	 *	Query APRS2 by using the primary keys in the given model.
	 *  Primary Keys are:
     *    companyCode
     *    agentId
     *    sequenceNumber
     *    achievementCode
     *    achievementYears
     *    achievementDte
	 *  @param model The object containing primary key values to query on.
	 *  @return the row object that matched the query.
	 */
	public Aprs2Model selectByPrimaryKey(Aprs2Model model);
	
	/**
	 *	Query APRS2 for 1 or many records.  The query will be
	 *	dynamically created based upon the populated attributes in the
	 *	given model.
	 *  @param model The object containing values to query on.
	 *  @return the list of rows that matched the query.
	 */
	public List selectListFromAPRS2(Aprs2Model model);
}
