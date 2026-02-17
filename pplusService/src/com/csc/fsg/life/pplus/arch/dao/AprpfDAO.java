package com.csc.fsg.life.pplus.arch.dao;

import java.util.List;

import org.springframework.dao.DataAccessException;

import com.csc.fsg.life.pplus.arch.bo.AprpfModel;

/**
	Data access interface for table APRPF.
**/
public interface AprpfDAO
{

	/**
	 *	Query APRPF by using the primary keys in the given model.
	 *  Primary Keys are:
     *    companyCode
     *    agentId
     *    productType
	 *  @param model The object containing primary key values to query on.
	 *  @return the row object that matched the query.
	 */
	public AprpfModel selectByPrimaryKey(AprpfModel model);
	
	/**
	 *	Query APRPF for 1 or many records.  The query will be
	 *	dynamically created based upon the populated attributes in the
	 *	given model.
	 *  @param model The object containing values to query on.
	 *  @return the list of rows that matched the query.
	 */
	public List <AprpfModel> selectListFromAPRPF(AprpfModel model)
	throws DataAccessException;
}
