package com.csc.fsg.life.pplus.arch.dao;

import java.util.List;

import com.csc.fsg.life.pplus.arch.bo.Tob3oModel;

/**
 * Data access interface for table TOB3O.
 */
public interface Tob3oDAO
{
	/**
	 * Query TOB3O for 1 or many records. The query will be dynamically created
	 * based upon the populated attributes in the given model, with
	 * consideration of all valid wildcard values in key fields.
	 * 
	 * @param model
	 *        The object containing values to query on.
	 * @return the list of rows that matched the query.
	 */
	public List<Tob3oModel> selectListByTableSubsetFromTOB3O(Tob3oModel model);
}
