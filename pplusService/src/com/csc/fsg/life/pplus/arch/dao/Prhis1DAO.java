package com.csc.fsg.life.pplus.arch.dao;

import java.util.List;

import org.springframework.dao.DataAccessException;

import com.csc.fsg.life.pplus.arch.bo.Prhis1Model;

/**
	Data access interface for table PRHIS1.
**/
public interface Prhis1DAO
{

	/**
	 *	Query PRHIS1 by using the primary keys in the given model.
	 *  Primary Keys are:
     *    companyCode
     *    productOrGroup
     *    planCode
     *    prodGroup
	 *  @param model The object containing primary key values to query on.
	 *  @return the row object that matched the query.
	 */
	public Prhis1Model selectByPrimaryKey(Prhis1Model model)
	throws DataAccessException;
	
	/**
	 *	Query PRHIS1 for 1 or many records.  The query will be
	 *	dynamically created based upon the populated attributes in the
	 *	given model.
	 *  @param model The object containing values to query on.
	 *  @return the list of rows that matched the query.
	 */
	public List<Prhis1Model> selectListFromPRHIS1(Prhis1Model model)
	throws DataAccessException;
	
	public  void insertPRHIS1(Prhis1Model model)
	throws DataAccessException;
	
	public void updatePRHIS1(Prhis1Model model)
	throws DataAccessException;

	public void deletePRHIS1(Prhis1Model model)
	throws DataAccessException;
}
