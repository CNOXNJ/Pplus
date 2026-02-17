package com.csc.fsg.life.avm.arch.dao;

import java.util.List;

import com.csc.fsg.life.avm.arch.bo.AvpageModel;

/**
	Data access interface for table AVPAGE.
**/
public interface AvpageDAO
{

	/**
	 *	Query AVPAGE by using the primary keys in the given model.
	 *  Primary Keys are:
     *    pageKey
     *    pageId
     *    pageDesc
     *    applKey
     *    lstChangedBy
     *    lstChangeDate
     *    timeStamp
	 *  @param model The object containing primary key values to query on.
	 *  @return the row object that matched the query.
	 */
	public AvpageModel selectByPrimaryKey(AvpageModel model);
	
	/**
	 *	Query AVPAGE for 1 or many records.  The query will be
	 *	dynamically created based upon the populated attributes in the
	 *	given model.
	 *  @param model The object containing values to query on.
	 *  @return the list of rows that matched the query.
	 */
	public List selectListFromAVPAGE(AvpageModel model);
	
	/**
	 *	Query AVPAGE/AVAPPL for 1 or many records.  The query will be
	 *	dynamically created based upon the populated attributes in the
	 *	given model.
	 *  @param model The object containing values to query on.
	 *  @return the list of rows that matched the query.
	 */
	public List fetchAvailablePages(AvpageModel model);
	
	/**
	 * Insert a record into AVPAGE utilizing the data in the given model.
	 * 
	 * @param model
	 *            The object to insert.
	 */
	public void insertAVPAGE(AvpageModel model);

	/**
	 * Update a record in AVPAGE utilizing the data in the given model.
	 * 
	 * @param model
	 *            The object to insert.
	 */
	public void updateAVPAGE(AvpageModel model);

	/**
	 * Delete a record from AVPAGE utilizing the data in the given model.
	 * 
	 * @param model
	 *            The object to insert.
	 */
	public void deleteAVPAGE(AvpageModel model);
}
