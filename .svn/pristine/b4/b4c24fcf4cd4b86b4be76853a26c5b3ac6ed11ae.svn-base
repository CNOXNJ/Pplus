package com.csc.fsg.life.pplus.arch.dao;

import java.util.*;
import java.sql.*;

// Spring Framework
import org.springframework.dao.*;

// Data Models
import com.csc.fsg.life.pplus.arch.bo.*;

/**
	Data access interface for table POLHIES1.
**/
public interface Polhies1DAO
{

	/**
	 *	Query POLHIES1 by using the primary keys in the given model.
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
     *    recordType
     *    cvgOrSeqNumber
     *    validationInd
	 *  @param model The object containing primary key values to query on.
	 *  @return the row object that matched the query.
	 */
	public Polhies1Model selectByPrimaryKey(Polhies1Model model);
	
	/**
	 *	Query POLHIES1 for 1 or many records.  The query will be
	 *	dynamically created based upon the populated attributes in the
	 *	given model.
	 *  @param model The object containing values to query on.
	 *  @return the list of rows that matched the query.
	 */
	public List selectListFromPOLHIES1(Polhies1Model model);
}
