package com.csc.fsg.life.pplus.arch.dao;

import java.util.List;

import org.springframework.dao.DataAccessException;

import com.csc.fsg.life.pplus.arch.bo.HiermngModel;

/**
 * Data access interface for table HIERMNG.
 */
public interface HiermngDAO
{
	/**
	 * Query HIERMNG by using the primary keys in the given model. Primary Key
	 * columns are: taskKey, taskOrder.
	 * 
	 * @param model
	 *        The object containing primary key values to query on.
	 * @return the row object that matched the query.
	 */
	public HiermngModel selectByPrimaryKey(HiermngModel model) throws DataAccessException;

	/**
	 * Query HIERMNG for 1 or many records. The query will be dynamically
	 * created based upon the populated attributes in the given model.
	 * 
	 * @param model
	 *        The object containing values to query on.
	 * @return the list of rows that matched the query.
	 */
	public List<HiermngModel> selectListFromHIERMNG(HiermngModel model) throws DataAccessException;

	/**
	 * Insert a record into HIERMNG utilizing the data in the given model.
	 * 
	 * @param model
	 *        The object containing values to insert.
	 */
	public void insertHIERMNG(HiermngModel model) throws DataAccessException;

	/**
	 * Batch insert a list of rows into HIERMNG.
	 * 
	 * @param models
	 *        A list of object containing values to insert.
	 */
	public void batchInsertHIERMNG(final List<HiermngModel> models) throws DataAccessException;

	/**
	 * Delete from HIERMNG rows indicated by contents of <em>model</em>.
	 * 
	 * @param model
	 *        The object containing values indicating what to delete.
	 */
	public void deleteFromHIERMNG(HiermngModel model) throws DataAccessException;
}
