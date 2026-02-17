package com.csc.fsg.life.pplus.arch.dao;

import java.util.List;

import org.springframework.dao.DataAccessException;

import com.csc.fsg.life.pplus.arch.bo.ProdfaModel;

/**
	Data access interface for table PRODFA.
**/
public interface ProdfaDAO
{

	/**
	 *	Query PRODFA by using the primary keys in the given model.
	 *  Primary Keys are:
     *    companyCode
     *    producerId
     *    agtAcctId
	 *  @param model The object containing primary key values to query on.
	 *  @return the row object that matched the query.
	 */
	public ProdfaModel selectByPrimaryKey(ProdfaModel model) throws DataAccessException;
	
	/**
	 *	Query PRODFA for 1 or many records.  The query will be
	 *	dynamically created based upon the populated attributes in the
	 *	given model.
	 *  @param model The object containing values to query on.
	 *  @return the list of rows that matched the query.
	 */
	public List<ProdfaModel> selectListFromPRODFA(ProdfaModel model)
	throws DataAccessException;
	
	public void updatePRODFA(ProdfaModel model)
	throws DataAccessException;
	
	public void insertPRODFA(ProdfaModel model)
	throws DataAccessException;
	
	public  void deletePRODFA(ProdfaModel model)
	throws DataAccessException;
	
}
