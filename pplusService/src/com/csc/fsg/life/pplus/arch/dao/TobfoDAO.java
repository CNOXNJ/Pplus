package com.csc.fsg.life.pplus.arch.dao;

import java.util.*;
import java.sql.*;

// Spring Framework
import org.springframework.dao.*;

// Data Models
import com.csc.fsg.life.pplus.arch.bo.*;

/**
	Data access interface for table TOBFO.
**/
public interface TobfoDAO
{

	/**
	 *	Query TOBFO by using the primary keys in the given model.
	 *  Primary Keys are:
     *    companyCode
     *    stateCode
     *    tableSubset
     *    effectiveDate
     *    licenseLoa
	 *  @param model The object containing primary key values to query on.
	 *  @return the row object that matched the query.
	 */
	public TobfoModel selectByPrimaryKey(TobfoModel model);
	
	/**
	 *	Query TOBFO for 1 or many records.  The query will be
	 *	dynamically created based upon the populated attributes in the
	 *	given model.
	 *  @param model The object containing values to query on.
	 *  @return the list of rows that matched the query.
	 */
	public List<TobfoModel> selectListFromTOBFO(TobfoModel model);
	
	
	public List<TobfoModel> selectDefaultLicLoaValueFromTOBFO(TobfoModel model);
}
