package com.csc.fsg.life.pplus.arch.dao;

import java.util.*;
import java.sql.*;

// Spring Framework
import org.springframework.dao.*;

// Data Models
import com.csc.fsg.life.pplus.arch.bo.*;

/**
	Data access interface for table TOBDO.
**/
public interface TobdoDAO
{

	/**
	 *	Query TOBDO by using the primary keys in the given model.
	 *  Primary Keys are:
     *    companyCode
     *    stateCode
     *    payNameCode
     *    effectiveDate
     *    userArea
     *    plmaInd
     *    apptReqmtsInd
     *    licWindowsDays
     *    valSeverity
	 *  @param model The object containing primary key values to query on.
	 *  @return the row object that matched the query.
	 */
	public TobdoModel selectByPrimaryKey(TobdoModel model);
	
	/**
	 *	Query TOBDO for 1 or many records.  The query will be
	 *	dynamically created based upon the populated attributes in the
	 *	given model.
	 *  @param model The object containing values to query on.
	 *  @return the list of rows that matched the query.
	 */
	public List selectListFromTOBDO(TobdoModel model);
}
