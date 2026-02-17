package com.csc.fsg.life.pplus.arch.dao;

import java.util.*;
import java.sql.*;

// Spring Framework
import org.springframework.dao.*;

// Data Models
import com.csc.fsg.life.pplus.arch.bo.*;

/**
	Data access interface for table TOB8O.
**/
public interface Tob8oDAO
{

	/**
	 *	Query TOB8O by using the primary keys in the given model.
	 *  Primary Keys are:
     *    companyCode
     *    stateCode
     *    variationCode1
     *    variationCode2
     *    planCode
     *    effectiveDate
     *    userArea
     *    licenseLloa1Code
     *    licenseLloa2Code
     *    licenseLloa3Code
     *    licenseLloa4Code
     *    licenseLloa5Code
     *    businessCode
	 *  @param model The object containing primary key values to query on.
	 *  @return the row object that matched the query.
	 */
	public Tob8oModel selectByPrimaryKey(Tob8oModel model);
	
	/**
	 *	Query TOB8O for 1 or many records.  The query will be
	 *	dynamically created based upon the populated attributes in the
	 *	given model.
	 *  @param model The object containing values to query on.
	 *  @return the list of rows that matched the query.
	 */
	public List selectListFromTOB8O(Tob8oModel model);
}
