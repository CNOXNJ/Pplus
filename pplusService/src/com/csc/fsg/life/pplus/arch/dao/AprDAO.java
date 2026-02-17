package com.csc.fsg.life.pplus.arch.dao;

import java.util.List;

import org.springframework.dao.DataAccessException;

import com.csc.fsg.life.pplus.arch.bo.AprModel;

/**
	Data access interface for table APR.
**/
public interface AprDAO
{

	/**
	 *	Query APR by using the primary keys in the given model.
	 *  Primary Keys are:
     *    companyCode
     *    agentId
	 *  @param model The object containing primary key values to query on.
	 *  @return the row object that matched the query.
	 */
	public AprModel selectByCompanyCodeAgentId(AprModel model)throws DataAccessException;
	
	/**
	 *	Query APR for 1 or many records.  The query will be
	 *	dynamically created based upon the populated attributes in the
	 *	given model.
	 *  @param model The object containing values to query on.
	 *  @return the list of rows that matched the query.
	 */
	public List<AprModel> selectListFromAPR(AprModel model)throws DataAccessException;
	
	/**
	 *	Query APR for 1 or many records.  The query will be
	 *	dynamically created based upon the populated attributes in the
	 *	given model.
	 *  @param model The object containing values to query on.
	 *  @return the list of rows that matched the query.
	 */
	public List<AprModel> selectAgentFromAPR(AprModel model)throws DataAccessException;
	
	public AprModel selectAgentNameFromAPR(AprModel model)throws DataAccessException;

	public List<AprModel> selectListFromAPR1(AprModel aprModel)throws DataAccessException;
	
	public List<AprModel> selectByMstrAgtIdFromAPR(AprModel aprModel)
	throws DataAccessException;

	public AprModel selectTemplateNameFromAPR(AprModel model)
	throws DataAccessException;
// SHK 09/13/2011 122540
	public List<AprModel> selectByTaxIdFromAPR(AprModel aprModel) throws DataAccessException;
// SHK 09/13/2011 122540
}
