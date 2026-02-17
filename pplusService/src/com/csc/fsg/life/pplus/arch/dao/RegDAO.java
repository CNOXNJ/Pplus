package com.csc.fsg.life.pplus.arch.dao;

import java.util.List;

import org.springframework.dao.DataAccessException;

import com.csc.fsg.life.pplus.arch.bo.RegModel;

/**
	Data access interface for table REG.
**/
public interface RegDAO
{

	/**
	 *	Query REG by using the primary keys in the given model.
	 *  Primary Keys are:
     *    recordKey
     *    fileMaintTrxCd
     *    logDtR
     *    logTime
     *    imageInd
     *    originatorCd
     *    termId
     *    operId
     *    syncFileInd
     *    recordArea
	 *  @param model The object containing primary key values to query on.
	 *  @return the row object that matched the query.
	 */
	public RegModel selectByPrimaryKey(RegModel model) throws DataAccessException;
	
	/**
	 *	Query REG for 1 or many records.  The query will be
	 *	dynamically created based upon the populated attributes in the
	 *	given model.
	 *  @param model The object containing values to query on.
	 *  @return the list of rows that matched the query.
	 */
	public List<RegModel> selectListFromREG(RegModel model) throws DataAccessException;

	public RegModel insert(RegModel auditModel) throws DataAccessException;
}
