package com.csc.fsg.life.pplus.arch.dao;

import java.util.List;

import org.springframework.dao.DataAccessException;

import com.csc.fsg.life.pplus.arch.bo.CgrpModel;

/**
	Data access interface for table CGRP.
**/
public interface CgrpDAO
{

	/**
	 *	Query CGRP by using the primary keys in the given model.
	 *  Primary Keys are:
     *    companyCode
     *    compElement
	 *  @param model The object containing primary key values to query on.
	 *  @return the row object that matched the query.
	 */
	public CgrpModel selectByPrimaryKey(CgrpModel model) throws DataAccessException;
	
	/**
	 *	Query CGRP for 1 or many records.  The query will be
	 *	dynamically created based upon the populated attributes in the
	 *	given model.
	 *  @param model The object containing values to query on.
	 *  @return the list of rows that matched the query.
	 */
	public List<CgrpModel> selectListFromCGRP(CgrpModel model) throws DataAccessException;
	
	public int updateCGRP(CgrpModel cgrpModel) throws DataAccessException; 

	public CgrpModel insertCGRP(CgrpModel cgrpModel) throws DataAccessException;
	
	public int deleteCGRP(CgrpModel model) throws DataAccessException;
}
