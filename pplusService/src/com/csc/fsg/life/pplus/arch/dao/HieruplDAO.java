package com.csc.fsg.life.pplus.arch.dao;

import java.util.List;

import org.springframework.dao.DataAccessException;

import com.csc.fsg.life.pplus.arch.bo.HieruplModel;

/**
 * Data access interface for table HIERUPL.
 */
public interface HieruplDAO
{
	/**
	 * Query HIERUPL by using the primary keys in the given model. Primary Key
	 * columns are: taskKey, companyCode, hierarchyLevel, agentId, agentProfile.
	 * 
	 * @param model
	 *        The object containing primary key values to query on.
	 * @return the row object that matched the query.
	 */
	public HieruplModel selectByPrimaryKey(HieruplModel model) throws DataAccessException;

	/**
	 * Query HIERUPL for 1 or many records. The query will be dynamically
	 * created based upon the populated attributes in the given model.
	 * 
	 * @param model
	 *        The object containing values to query on.
	 * @return the list of rows that matched the query.
	 */
	public List<HieruplModel> selectListFromHIERUPL(HieruplModel model) throws DataAccessException;

	/**
	 * Query HIERUPL for rows comprising outcome of a Hierarchy Management task.
	 * 
	 * @param model
	 *        The object containing values to query on.
	 * @return the list of rows that matched the query.
	 */
	public List<HieruplModel> selectTaskOutcomeFromHIERUPL(HieruplModel model) throws DataAccessException;

	/**
	 * Delete from HIERUPL rows comprising outcome of hierarchy upline search.
	 * 
	 * @param model
	 *        The object containing values indicating what to delete.
	 */
	public void deleteFromHIERUPL(HieruplModel model);
}
