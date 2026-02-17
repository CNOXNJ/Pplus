package com.csc.fsg.life.avm.arch.dao;

import java.util.*;

import com.csc.fsg.life.avm.arch.bo.*;

/**
	Data access interface for table AVAEP.
**/
public interface AvaepDAO
{
	/**
	 * Query AVAEP by using the application key and environment key.
	 * 
	 * @param model
	 *            The object containing application and environment key values 
	 *            to query on.
	 * 
	 * @return the row object that matched the query.
	 */
	public List selectPagesForApplicationEnvironment(ApplicationEnvironmentPageIndexModel model);

	/**
	 * Query AVAEP by using the application key and environment key.
	 * 
	 * @param model
	 *            The object containing application and environment key values 
	 *            to query on.
	 * 
	 * @return the row object that matched the query.
	 */
	public List selectAvailablePagesForApplicationEnvironment(ApplicationEnvironmentPageIndexModel model);

	/**
	 * Query AVAEP for 1 or many records. The query will be dynamically created
	 * based upon the populated attributes in the given model.
	 * 
	 * @param model
	 *            The object containing values to query on.
	 * 
	 * @return the list of rows that matched the query.
	 */
	public List selectList(AvaepModel model);

	/**
	 * Query AVAEP for 1 or many rows matching the given model data either in
	 * the specified Environment, or in Base Environment.
	 * 
	 * @param model
	 *            The object containing values to query on.
	 * 
	 * @return List The list of rows that matched the query.
	 */
	public List selectListForImportPageExistence(AvaepModel model);

	/**
	 * Insert a record into AVAEP utilizing the data in the given model.
	 * 
	 * @param model
	 *            The object to insert.
	 */
	public void insert(AvaepModel model);

	/**
	 * Delete a record from AVAEP utilizing the data in the given model.
	 * 
	 * @param model
	 *            The object to delete.
	 */
	public void delete(AvaepModel model);
}
