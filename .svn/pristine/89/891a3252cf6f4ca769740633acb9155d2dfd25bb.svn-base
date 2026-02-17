package com.csc.fsg.life.pplus.arch.dao;

import java.util.List;

import com.csc.fsg.life.pplus.arch.bo.Tob2oModel;

/**
 * Data access interface for table TOB2O.
 */
public interface Tob2oDAO
{
	/**
	 * Query TOB2O for 1 or many records. The query will be dynamically created
	 * based upon the populated attributes in the given model, with
	 * consideration of all valid wildcard values in key fields.
	 * 
	 * @param model
	 *        The object containing values to query on.
	 * @return the list of rows that matched the query.
	 */
	public List<Tob2oModel> selectWildcardListFromTOB2O(Tob2oModel model);

	/**
	 * Query TO2AO for one record. The query will be dynamically created based
	 * upon the populated attributes in the given model, with consideration of
	 * all valid wildcard values in key fields.
	 * 
	 * @param model
	 *        The object containing values to query on.
	 * @return the row that matched the query.
	 */
	public Tob2oModel selectWildcardFromTOB2O(Tob2oModel model);
}
