package com.csc.fsg.life.pplus.arch.dao;

import java.util.*;
import java.sql.*;

// Spring Framework
import org.springframework.dao.*;

// Data Models
import com.csc.fsg.life.pplus.arch.bo.*;

/**
	Data access interface for table POLHIER.
**/
public interface PolhierDAO
{

	/**
	 *	Query POLHIER by using the primary keys in the given model.
	 *  Primary Keys are:
     *    companyCode
     *    policyNumber
     *    producerGrpCode
     *    lvl1AgentRoleCd
     *    level1AgentId
     *    level1AgentPro
     *    terminationDte
     *    hierarchyLevel
     *    agentId
     *    agentProfile
	 *  @param model The object containing primary key values to query on.
	 *  @return the row object that matched the query.
	 */
	public PolhierModel selectByPrimaryKey(PolhierModel model);
	
	/**
	 *	Query POLHIER for 1 or many records.  The query will be
	 *	dynamically created based upon the populated attributes in the
	 *	given model.
	 *  @param model The object containing values to query on.
	 *  @return the list of rows that matched the query.
	 */
	public List selectListFromPOLHIER(PolhierModel model);
}
