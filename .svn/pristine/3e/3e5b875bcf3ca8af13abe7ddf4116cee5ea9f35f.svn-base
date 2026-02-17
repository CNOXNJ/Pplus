package com.csc.fsg.life.pplus.arch.dao;

import java.util.List;

import org.springframework.dao.DataAccessException;

import com.csc.fsg.life.pplus.arch.bo.CompfaModel;

/**
	Data access interface for table COMPFA.
**/
public interface CompfaDAO
{

	/**
	 *	Query COMPFA by using the primary keys in the given model.
	 *  Primary Keys are:
     *    companyCode
     *    agtAcctId
	 *  @param model The object containing primary key values to query on.
	 *  @return the row object that matched the query.
	 */
	public CompfaModel selectByPrimaryKey(CompfaModel model)throws DataAccessException;
	
	/**
	 *	Query COMPFA for 1 or many records.  The query will be
	 *	dynamically created based upon the populated attributes in the
	 *	given model.
	 *  @param model The object containing values to query on.
	 *  @return the list of rows that matched the query.
	 */
	public List<CompfaModel> selectListFromCOMPFA(CompfaModel model) throws DataAccessException;
	
	public CompfaModel insertCOMPFA(CompfaModel model) throws DataAccessException;
	
	public int updateCOMPFA(CompfaModel model) throws DataAccessException;
	
}
