package com.csc.fsg.life.pplus.arch.dao;

import java.util.List;

import com.csc.fsg.life.pplus.arch.bo.TobvrModel;

/**
 * Data access interface for table TOBVR.
 */
public interface TobvrDAO
{
	/**
	 * Query TOBVR for 1 or many records. The query will be dynamically created
	 * based upon the populated attributes in the given model, with
	 * consideration of all valid wildcard values in key fields.
	 * 
	 * @param model
	 *        The object containing values to query on.
	 * @return the list of rows that matched the query.
	 */
	public List<TobvrModel> selectWildcardListFromTOBVR(TobvrModel model);
}
