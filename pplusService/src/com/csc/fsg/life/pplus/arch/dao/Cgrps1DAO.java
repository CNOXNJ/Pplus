package com.csc.fsg.life.pplus.arch.dao;

import java.util.List;

import org.springframework.dao.DataAccessException;

import com.csc.fsg.life.pplus.arch.bo.Cgrps1Model;

/**
	Data access interface for table CGRPS1.
**/
public interface Cgrps1DAO
{

	/**
	 *	Query CGRPS1 by using the primary keys in the given model.
	 *  Primary Keys are:
     *    companyCode
     *    compElement
     *    groupPriority
	 *  @param model The object containing primary key values to query on.
	 *  @return the row object that matched the query.
	 */
	public Cgrps1Model selectByPrimaryKey(Cgrps1Model model)
	throws DataAccessException;
	
	/**
	 *	Query CGRPS1 for 1 or many records.  The query will be
	 *	dynamically created based upon the populated attributes in the
	 *	given model.
	 *  @param model The object containing values to query on.
	 *  @return the list of rows that matched the query.
	 */
	public List<Cgrps1Model> selectListFromCGRPS1(Cgrps1Model model)
	throws DataAccessException;
	
	public int updateCGRPS1(Cgrps1Model cgrps1Model)
	throws DataAccessException;

	public Cgrps1Model insertCGRPS1(Cgrps1Model cgrps1Model)
	throws DataAccessException;
	
	public int deleteCGRPS1(Cgrps1Model model)
	throws DataAccessException;
}
