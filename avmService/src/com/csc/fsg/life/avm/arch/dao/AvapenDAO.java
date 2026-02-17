package com.csc.fsg.life.avm.arch.dao;

import java.util.*;

import com.csc.fsg.life.avm.arch.bo.*;

/**
 * Data access interface for table AVAPEN.
 */
public interface AvapenDAO
{
	public List selectEnvironmentsForApplication(AvapenModel model);

	/**
	 * Query AVAPEN by using the primary key in the given model.
	 * 
	 * @param model
	 *            The object containing primary key values to query on.
	 * 
	 * @return the row object that matched the query.
	 */
	public AvapenModel selectByPrimaryKey(AvapenModel model);

	/**
	 * Query AVAPEN for 1 or many records. The query will be dynamically created
	 * based upon the populated attributes in the given model.
	 * 
	 * @param model
	 *            The object containing values to query on.
	 * 
	 * @return the list of rows that matched the query.
	 */
	public List selectListFromAVAPEN(AvapenModel model);

	/**
	 * Insert a record into AVAPEN utilizing the data in the given model.
	 * 
	 * @param model
	 *            The object to insert.
	 */
	public void insertAVAPEN(AvapenModel model);

	/**
	 * Update a record in AVAPEN utilizing the data in the given model.
	 * 
	 * @param model
	 *            The object to update.
	 */
	public void updateAVAPEN(AvapenModel model);

	/**
	 * Delete a record from AVAPEN utilizing the data in the given model.
	 * 
	 * @param model
	 *            The object to delete.
	 */
	public void deleteAVAPEN(AvapenModel model);
}
