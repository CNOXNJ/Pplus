package com.csc.fsg.life.pplus.arch.dao;

import java.util.*;
import java.sql.*;

// Spring Framework
import org.springframework.dao.*;

// Data Models
import com.csc.fsg.life.pplus.arch.bo.*;

/**
	Data access interface for table POLHIST_ASSET_BASED_COMM.
**/
public interface Polhist_asset_based_commDAO
{

	/**
	 *	Query POLHIST_ASSET_BASED_COMM by using the primary keys in the given model.
	 *  Primary Keys are:
     *    companyCode
     *    policyNumber
     *    fileCode
	 *  @param model The object containing primary key values to query on.
	 *  @return the row object that matched the query.
	 */
	public Polhist_asset_based_commModel selectByPrimaryKey(Polhist_asset_based_commModel model);
	
	/**
	 *	Query POLHIST_ASSET_BASED_COMM for 1 or many records.  The query will be
	 *	dynamically created based upon the populated attributes in the
	 *	given model.
	 *  @param model The object containing values to query on.
	 *  @return the list of rows that matched the query.
	 */
	public List selectListFromPOLHIST_ASSET_BASED_COMM(Polhist_asset_based_commModel model);
}
