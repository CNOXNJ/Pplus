package com.csc.fsg.life.pplus.arch.dao;

import java.util.List;

// Spring Framework
import org.springframework.dao.DataAccessException;

// Data Models
import com.csc.fsg.life.pplus.arch.bo.PcrModel;

/**
	Data access interface for table PCR.
**/
public interface PcrDAO
{

	/**
	 *	Query PCR by using the primary keys in the given model.
	 *  Primary Keys are:
     *    companyCode
     *    policyNumber
	 *  @param model The object containing primary key values to query on.
	 *  @return the row object that matched the query.
	 */
	public PcrModel selectByPrimaryKey(PcrModel model) throws DataAccessException;
	
	/**
	 *	Query PCR for 1 or many records.  The query will be
	 *	dynamically created based upon the populated attributes in the
	 *	given model.
	 *  @param model The object containing values to query on.
	 *  @return the list of rows that matched the query.
	 */
	public List<PcrModel> selectListFromPCR(PcrModel model) throws DataAccessException;
}
