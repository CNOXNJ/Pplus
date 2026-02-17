package com.csc.fsg.life.pplus.arch.dao;

import java.util.List;

import com.csc.fsg.life.biz.dao.BaseSqlMapSupport;
import com.csc.fsg.life.context.UserContext;
import com.csc.fsg.life.pplus.arch.bo.Aprs1Model;

/**
	Data access class for table APRS1.
**/
public class Aprs1DAOImpl 
	extends BaseSqlMapSupport
	implements Aprs1DAO
{
	
	/**
	   Creates a new Aprs1DAOImpl for the specified user context.
	   @param context The user context.
	 **/
    public Aprs1DAOImpl(UserContext context)
    {
        super(context);
    }
    

	/**
	 *	Query APRS1 by using the primary keys in the given model.
     *    companyCode
     *    agentId
     *    sequenceNum
     *    deductionType
     *    deductDescript
     *    frequencyCode
     *    deductionAmount
     *    beginDeductDte
     *    endDeductionDte
     *    nextDeductDte
	 *  @param model The object containing primary key values to query on.
	 *  @return the row object that matched the query.
	 */
	public Aprs1Model selectByPrimaryKey(Aprs1Model model)
	{
		return (Aprs1Model)getSqlMapClientTemplate().queryForObject("selectByPrimaryKeyFromAPRS1", model);
	}
	
	/**
	 *	Query APRS1 for 1 or many records.  The query will be
	 *	dynamically created based upon the populated attributes in the
	 *	given model.
	 *  @param model The object containing values to query on.
	 *  @return the list of rows that matched the query.
	 */
	public List selectListFromAPRS1(Aprs1Model model)
	{
		return getSqlMapClientTemplate().queryForList("selectListFromAPRS1", model);
	}
}
