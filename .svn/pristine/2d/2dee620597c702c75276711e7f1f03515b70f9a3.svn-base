package com.csc.fsg.life.pplus.arch.dao;

import java.util.List;

import org.springframework.dao.DataAccessException;
import org.springframework.util.StringUtils;

import com.csc.fsg.life.biz.dao.BaseSqlMapSupport;
import com.csc.fsg.life.context.UserContext;
import com.csc.fsg.life.dao.dataaccessor.DAOUtils;
import com.csc.fsg.life.pplus.arch.bo.ContractModel;

/**
	Data access class for table CONTRACT.
**/
public class ContractDAOImpl 
	extends BaseSqlMapSupport
	implements ContractDAO
{
	
	/**
	   Creates a new ContractDAOImpl for the specified user context.
	   @param context The user context.
	 **/
    public ContractDAOImpl(UserContext context)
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
	private void fixupSelectColumns(ContractModel model)
	{
		String companyCode = model.getCompanyCode();
		if (StringUtils.hasText(companyCode))
			model.setCompanyCode(companyCode.trim().toUpperCase());

		String agentId = model.getAgentId();
		if (StringUtils.hasText(agentId))
			model.setAgentId(DAOUtils.getJustifiedString(agentId.trim(), 10).toUpperCase());
	}

	/**
	 *	Query CONTRACT by using the primary keys in the given model.
     *    companyCode
     *    agentId
     *    contractType
     *    terminationDte
     *    lastChgOperator
     *    lastChangeDte
     *    effectiveDte
     *    statusCode
     *    repContractType
     *    commVestingCode
     *    commVestingDur
     *    abcQualifier
     *    abcFactor
     *    prevContrType
     *    servFeeVestCde
     *    servFeeVestDur
     *    expAllowVestCde
     *    expAllowVestDur
     *    abcVestingCode
     *    abcVestingDur
     *    timeStamp
     *    templateInd
     *    templateId
     *    vestingRule
     *    durationCalcRule
	 *  @param model The object containing primary key values to query on.
	 *  @return the row object that matched the query.
	 */
	public ContractModel selectByPrimaryKey(ContractModel model)throws DataAccessException
	{
		fixupSelectColumns(model);
		return (ContractModel)getSqlMapClientTemplate().queryForObject("selectByPrimaryKeyFromCONTRACT", model);
	}
	
	/**
	 *	Query CONTRACT for 1 or many records.  The query will be
	 *	dynamically created based upon the populated attributes in the
	 *	given model.
	 *  @param model The object containing values to query on.
	 *  @return the list of rows that matched the query.
	 */
	public List<ContractModel> selectListFromCONTRACT(ContractModel model)throws DataAccessException
	{
		fixupSelectColumns(model);
		return getSqlMapClientTemplate().queryForList("selectListFromCONTRACT", model);
	}
}
