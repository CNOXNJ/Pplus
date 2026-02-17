package com.csc.fsg.life.pplus.arch.dao;

import java.util.List;

import org.springframework.dao.DataAccessException;

import com.csc.fsg.life.pplus.arch.bo.AgthistModel;

/**
 * Data access interface for table AGTHIST.
 */
public interface AgthistDAO
{

	/**
	 * Query AGTHIST by using the primary keys in the given model.
	 * 
	 * @param model
	 *        The object containing primary key values to query on.
	 * @return the row object that matched the query.
	 */
	public AgthistModel selectByPrimaryKey(AgthistModel model)
	throws DataAccessException;

	/**
	 * Query AGTHIST for 1 or many records. The query will be dynamically
	 * created based upon the populated attributes in the given model.
	 * 
	 * @param model
	 *        The object containing values to query on.
	 * @return the list of rows that matched the query.
	 */
	public List<AgthistModel> selectListFromAGTHIST(AgthistModel model)
	throws DataAccessException;
}
