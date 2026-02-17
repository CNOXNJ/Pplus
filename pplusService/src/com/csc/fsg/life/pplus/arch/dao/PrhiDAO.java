package com.csc.fsg.life.pplus.arch.dao;

import java.util.List;

import org.springframework.dao.DataAccessException;

import com.csc.fsg.life.pplus.arch.bo.PrhiModel;

/**
	Data access interface for table PRHI.
**/
public interface PrhiDAO
{

	/**
	 *	Query PRHI by using the primary keys in the given model.
	 *  Primary Keys are:
     *    companyCode
     *    productOrGroup
     *    planCode
	 *  @param model The object containing primary key values to query on.
	 *  @return the row object that matched the query.
	 */
	public PrhiModel selectByPrimaryKey(PrhiModel model)
	throws DataAccessException;
	
	/**
	 *	Query PRHI for 1 or many records.  The query will be
	 *	dynamically created based upon the populated attributes in the
	 *	given model.
	 *  @param model The object containing values to query on.
	 *  @return the list of rows that matched the query.
	 */
	public List<PrhiModel> selectListFromPRHI(PrhiModel model)
	throws DataAccessException;
	
	public void updatePRHI(PrhiModel model)throws DataAccessException;
	
	public  void insertPRHI(PrhiModel model)throws DataAccessException;

	public void deletePRHI(PrhiModel model)throws DataAccessException;
	
}
