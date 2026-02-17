package com.csc.fsg.life.pplus.arch.dao;

import java.util.List;

import org.springframework.dao.DataAccessException;

import com.csc.fsg.life.pplus.arch.bo.Dists1Model;

/**
	Data access interface for table DISTS1.
**/
public interface Dists1DAO
{

	/**
	 *	Query DISTS1 by using the primary keys in the given model.
	 *  Primary Keys are:
     *    companyCode
     *    agentId
     *    distTableId
     *    serialKeyNo
     *    serialKeyNoChld
	 *  @param model The object containing primary key values to query on.
	 *  @return the row object that matched the query.
	 */
	public Dists1Model selectByPrimaryKey(Dists1Model model)throws DataAccessException;
	
	/**
	 *	Query DISTS1 for 1 or many records.  The query will be
	 *	dynamically created based upon the populated attributes in the
	 *	given model.
	 *  @param model The object containing values to query on.
	 *  @return the list of rows that matched the query.
	 */
	public List<Dists1Model> selectListFromDISTS1(Dists1Model model)throws DataAccessException;

	public Dists1Model insertDISTS1(Dists1Model model)throws DataAccessException;
	
	public int deleteDISTS1(Dists1Model model)throws DataAccessException;

	public int updateTermDISTS1(Dists1Model model)throws DataAccessException; 
	
	public Dists1Model insert1DISTS1(Dists1Model model)throws DataAccessException;
	
	public int delete2DISTS1(Dists1Model model)throws DataAccessException;
	
	public int updateDISTS1(Dists1Model model)throws DataAccessException;
		
	public int selectSerialKeyNoChildFromDISTS1(Dists1Model model)throws DataAccessException;
}

