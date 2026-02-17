package com.csc.fsg.life.pplus.arch.dao;

import java.util.List;

import org.springframework.dao.DataAccessException;

import com.csc.fsg.life.pplus.arch.bo.PfcfModel;

/**
	Data access interface for table PFCF.
**/
public interface PfcfDAO
{

	/**
	 *	Query PFCF by using the primary keys in the given model.
	 *  Primary Keys are:
     *    companyCd
     *    freqCd
	 *  @param model The object containing primary key values to query on.
	 *  @return the row object that matched the query.
	 */
	public PfcfModel selectByPrimaryKey(PfcfModel model) throws DataAccessException;
	
	/**
	 *	Query PFCF for 1 or many records.  The query will be
	 *	dynamically created based upon the populated attributes in the
	 *	given model.
	 *  @param model The object containing values to query on.
	 *  @return the list of rows that matched the query.
	 */
	public List<PfcfModel> selectListFromPFCF(PfcfModel model)
	throws DataAccessException;
}
