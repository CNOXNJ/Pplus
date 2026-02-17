package com.csc.fsg.life.pplus.arch.dao;

import java.util.List;

import org.springframework.dao.DataAccessException;
import org.springframework.util.StringUtils;

import com.csc.fsg.life.biz.dao.BaseSqlMapSupport;
import com.csc.fsg.life.context.UserContext;
import com.csc.fsg.life.dao.dataaccessor.DAOUtils;
import com.csc.fsg.life.pplus.arch.bo.AgencyModel;

/**
	Data access class for table AGENCY.
**/
public class AgencyDAOImpl 
	extends BaseSqlMapSupport
	implements AgencyDAO
{
	
	/**
	   Creates a new AgencyDAOImpl for the specified user context.
	   @param context The user context.
	 **/
    public AgencyDAOImpl(UserContext context)
    {
        super(context);
    }
    
	/**
	 * Fixes select columns. Handles performing upper-case, right justification,
	 * etc.
	 * 
	 * @param model
	 *        The object to fixup values in.
	 */
	private void fixupSelectColumns(AgencyModel model)
	{
		String companyCode = model.getCompanyCode();
		if (StringUtils.hasText(companyCode))
			model.setCompanyCode(companyCode.trim().toUpperCase());

		String agencyNumber = model.getAgencyNumber();
		if (StringUtils.hasText(agencyNumber))
			model.setAgencyNumber(DAOUtils.getJustifiedString(agencyNumber.trim(), 6).toUpperCase());
	}

	/**
	 *	Query AGENCY by using the primary keys in the given model.
     *    companyCode
     *    agencyNumber
     *    effectiveDte
     *    terminationDte
     *    lastChgOperator
     *    agencyType
     *    agencyState
     *    managementAgent
     *    advIntRateCode
     *    secIntRateCode
     *    agencyName
     *    userArea1
     *    userArea2
     *    lastChangeDte
     *    aprCounter
     *    dartTranslate
     *    dartEffectiveDte
     *    dartTerminDte
     *    timeStamp
	 *  @param model The object containing primary key values to query on.
	 *  @return the row object that matched the query.
	 */
	public AgencyModel selectByPrimaryKey(AgencyModel model)throws DataAccessException
	{
		fixupSelectColumns(model);
		return (AgencyModel)getSqlMapClientTemplate().queryForObject("selectByPrimaryKeyFromAGENCY", model);
	}
	
	/**
	 *	Query AGENCY for 1 or many records.  The query will be
	 *	dynamically created based upon the populated attributes in the
	 *	given model.
	 *  @param model The object containing values to query on.
	 *  @return the list of rows that matched the query.
	 */
	public List<AgencyModel> selectListFromAGENCY(AgencyModel model)throws DataAccessException
	{
		fixupSelectColumns(model);
		return getSqlMapClientTemplate().queryForList("selectListFromAGENCY", model);
	}
}
