package com.csc.fsg.life.pplus.arch.dao;

import java.util.List;

import org.springframework.dao.DataAccessException;

import com.csc.fsg.life.pplus.arch.bo.PrcgxModel;

/**
	Data access interface for table PRCGX.
**/
public interface PrcgxDAO
{

	/**
	 *	Query PRCGX by using the primary keys in the given model.
	 *  Primary Keys are:
     *    companyCode
     *    productOrGroup
     *    compElemntOrGrp
	 *  @param model The object containing primary key values to query on.
	 *  @return the row object that matched the query.
	 */
	public PrcgxModel selectByPrimaryKey(PrcgxModel model)
	throws DataAccessException;
	
	/**
	 *	Query PRCGX for 1 or many records.  The query will be
	 *	dynamically created based upon the populated attributes in the
	 *	given model.
	 *  @param model The object containing values to query on.
	 *  @return the list of rows that matched the query.
	 */
	public List<PrcgxModel> selectListFromPRCGX(PrcgxModel model)throws DataAccessException;
	
	/**
	 *	Query PRCGX for 1 or many records.  The query will be
	 *	dynamically created based upon the populated attributes in the
	 *	given model.
	 *  @param model The object containing values to query on.
	 *  @return the list of rows that matched the query.
	 */
	public List<PrcgxModel> selectDistinctCompElementFromPRCGX(PrcgxModel model)throws DataAccessException;
	
	/**
	 *	Update PRCGX for 1 record.  The query will be
	 *	dynamically created based upon the populated attributes in the
	 *	given model.
	 *  @param model The object containing values to query on.
	 */
	public void updatePRCGX(PrcgxModel model)throws DataAccessException;
	
	/**
	 *	Insert into PRCGX for 1 record.  The query will be
	 *	dynamically created based upon the populated attributes in the
	 *	given model.
	 *  @param model The object containing values to query on.
	 */
	public  void insertPRCGX(PrcgxModel model)throws DataAccessException;	
	
	/**
	 *	delete PRCGX for 1 record.  The query will be
	 *	dynamically created based upon the populated attributes in the
	 *	given model.
	 *  @param model The object containing values to query on.
	 *  @return the list of rows that matched the query.
	 */
	public void deletePRCGX(PrcgxModel model)throws DataAccessException;
	
}
