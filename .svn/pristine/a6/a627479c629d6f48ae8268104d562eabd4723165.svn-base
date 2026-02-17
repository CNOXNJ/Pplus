package com.csc.fsg.life.avm.arch.dao;

import java.util.List;

import com.csc.fsg.life.avm.arch.bo.AvenvModel;

/**
	Data access interface for table AVENV.
**/
public interface AvenvDAO
{

	/**
	 *	Query AVENV by using the primary keys in the given model.
	 *  Primary Keys are:
     *    envrnmntKey
     *    envrnmntId
     *    envrnmntDesc
     *    lstChangedBy
     *    lstChangeDate
     *    timeStamp
	 *  @param model The object containing primary key values to query on.
	 *  @return the row object that matched the query.
	 */
	public AvenvModel selectByPrimaryKey(AvenvModel model);
	
	/**
	 *	Query AVENV for 1 or many records.  The query will be
	 *	dynamically created based upon the populated attributes in the
	 *	given model.
	 *  @param model The object containing values to query on.
	 *  @return the list of rows that matched the query.
	 */
	public List selectListFromAVENV(AvenvModel model);
	
	/**
	 * Insert a record into AVENV utilizing the data in the given model.
	 * 
	 * @param model
	 *            The object to insert.
	 */
	public void insertAVENV(AvenvModel model);

	/**
	 * Update a record in AVENV utilizing the data in the given model.
	 * 
	 * @param model
	 *            The object to insert.
	 */
	public void updateAVENV(AvenvModel model);

	/**
	 * Delete a record from AVENV utilizing the data in the given model.
	 * 
	 * @param model
	 *            The object to insert.
	 */
	public void deleteAVENV(AvenvModel model);
}
