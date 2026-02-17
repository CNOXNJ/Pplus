package com.csc.fsg.life.pplus.arch.dao;

import java.util.*;
import java.sql.*;

// Spring Framework
import org.springframework.dao.*;

// Data Models
import com.csc.fsg.life.pplus.arch.bo.*;

/**
	Data access interface for table TOB9O.
**/
public interface Tob9oDAO
{

	/**
	 *	Query TOB9O by using the primary keys in the given model.
	 *  Primary Keys are:
     *    companyCode
     *    stateCode
     *    variationCode1
     *    variationCode2
     *    covPlanCode
     *    effectiveDate
     *    userArea
     *    finraCode1
     *    finraCode2
     *    finraCode3
     *    finraCode4
     *    finraCode5
     *    finraCode6
     *    finraCode7
     *    finraCode8
     *    finraCode9
     *    finraCode10
	 *  @param model The object containing primary key values to query on.
	 *  @return the row object that matched the query.
	 */
	public Tob9oModel selectByPrimaryKey(Tob9oModel model);
	
	/**
	 *	Query TOB9O for 1 or many records.  The query will be
	 *	dynamically created based upon the populated attributes in the
	 *	given model.
	 *  @param model The object containing values to query on.
	 *  @return the list of rows that matched the query.
	 */
	public List selectListFromTOB9O(Tob9oModel model);
}
