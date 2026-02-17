package com.csc.fsg.life.pplus.arch.dao;

import java.util.List;

import org.springframework.dao.DataAccessException;

import com.csc.fsg.life.dao.dataaccessor.DataAccessorException;
import com.csc.fsg.life.pplus.arch.bo.Acrs1Model;

/**
 * Data access interface for table ACRS1.
 */
public interface Acrs1DAO
{
	/**
	 * Query ACRS1 by using the primary keys in the given model. 
	 * 
	 * @param model
	 *        The object containing primary key values to query on.
	 * @return the row object that matched the query.
	 * @throws DataAccessorException 
	 */
	public Acrs1Model selectByPrimaryKey(Acrs1Model model) throws DataAccessorException;

	/**
	 * Query ACRS1 for 1 or many records. The query will be dynamically created
	 * based upon the populated attributes in the given model.
	 * 
	 * @param model
	 *        The object containing values to query on.
	 * @return the list of rows that matched the query.
	 * @throws DataAccessorException 
	 */
	public List<Acrs1Model> selectListFromACRS1(Acrs1Model model) throws DataAccessException;

	/**
	 * Query ACRS1 for 1 or many records. The query will be dynamically created
	 * based upon the populated attributes in the given model, with
	 * consideration of all valid wildcard values in key fields.
	 * 
	 * @param model
	 *        The object containing values to query on.
	 * @return the list of rows that matched the query.
	 * @throws DataAccessorException 
	 */
	public List<Acrs1Model> selectWildcardListFromACRS1(Acrs1Model model) throws DataAccessException;
}
