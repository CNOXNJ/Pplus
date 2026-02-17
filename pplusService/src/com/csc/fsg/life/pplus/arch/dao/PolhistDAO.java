package com.csc.fsg.life.pplus.arch.dao;

import java.util.*;
import java.sql.*;

// Spring Framework
import org.springframework.dao.*;

// Data Models
import com.csc.fsg.life.pplus.arch.bo.*;

/**
	Data access interface for table POLHIST.
**/
public interface PolhistDAO
{

	/**
	 *	Query POLHIST by using the primary keys in the given model.
	 *  Primary Keys are:
     *    companyCode
     *    policyNumber
     *    fileCode
	 *  @param model The object containing primary key values to query on.
	 *  @return the row object that matched the query.
	 */
	public PolhistModel selectByPrimaryKey(PolhistModel model);
	
	/**
	 *	Query POLHIST for 1 or many records.  The query will be
	 *	dynamically created based upon the populated attributes in the
	 *	given model.
	 *  @param model The object containing values to query on.
	 *  @return the list of rows that matched the query.
	 */
	public List<PolhistModel> selectListFromPOLHIST(PolhistModel model);
}
