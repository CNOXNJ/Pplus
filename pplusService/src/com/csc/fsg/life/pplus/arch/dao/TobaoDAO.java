package com.csc.fsg.life.pplus.arch.dao;

import com.csc.fsg.life.pplus.arch.bo.TobaoModel;

/**
 * Data access interface for table TOBAO.
 */
public interface TobaoDAO
{
	/**
	 * Query TOBAO for one record. The query will be dynamically created based
	 * upon the populated attributes in the given model, with consideration of
	 * all valid wildcard values in key fields.
	 * 
	 * @param model
	 *        The object containing values to query on.
	 * @return the row that matched the query.
	 */
	public TobaoModel selectWildcardFromTOBAO(TobaoModel model);
}
