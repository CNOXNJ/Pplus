package com.csc.fsg.life.pplus.arch.dao;

import java.util.List;

import org.springframework.dao.DataAccessException;

import com.csc.fsg.life.pplus.arch.bo.AgthistAhfs1Model;

/**
 * Data access interface for table AHFS1 and AGTHIST.
 */
public interface AgthistAhfs1DAO
{
	/**
	 * Query AHFS1 and AGTHIST for 1 or many records. The query will be
	 * dynamically created based upon the populated attributes in the given
	 * model.
	 * 
	 * @param model
	 *        The object containing values to query on.
	 * @return the list of rows that matched the query.
	 */
	public List<AgthistAhfs1Model> selectListFromOneHistory(AgthistAhfs1Model model)
	throws DataAccessException;

	/**
	 * Query AGTHIST for 1 or many records. The query will be dynamically
	 * created based upon the populated attributes in the given model.
	 * 
	 * @param model
	 *        The object containing values to query on.
	 * @return the list of rows that matched the query.
	 */
	public List<AgthistAhfs1Model> selectProducerHistoryRecords(AgthistAhfs1Model model)
	throws DataAccessException;

	/**
	 * Query AHFS1 for 1 or many records. The query will be dynamically created
	 * based upon the populated attributes in the given model.
	 * 
	 * @param model
	 *        The object containing values to query on.
	 * @return the list of rows that matched the query.
	 */
	public List<AgthistAhfs1Model> selectDistributionHistoryRecords(AgthistAhfs1Model model)
	throws DataAccessException;
}
