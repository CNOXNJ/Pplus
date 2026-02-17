package com.csc.fsg.life.pplus.arch.dao;

import java.util.List;

import org.springframework.dao.DataAccessException;
import org.springframework.util.StringUtils;

import com.csc.fsg.life.biz.dao.BaseSqlMapSupport;
import com.csc.fsg.life.context.UserContext;
import com.csc.fsg.life.dao.dataaccessor.DAOUtils;
import com.csc.fsg.life.pplus.arch.bo.Dists1Model;

/**
	Data access class for table DISTS1.
**/
public class Dists1DAOImpl 
	extends BaseSqlMapSupport
	implements Dists1DAO
{
	
	/**
	   Creates a new Dists1DAOImpl for the specified user context.
	   @param context The user context.
	 **/
    public Dists1DAOImpl(UserContext context)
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
	private void fixupSelectColumns(Dists1Model model)
	{
		String companyCode = model.getCompanyCode();
		if (StringUtils.hasText(companyCode))
			model.setCompanyCode(companyCode.trim().toUpperCase());

		String agentId = model.getAgentId();
		if (StringUtils.hasText(agentId))
			model.setAgentId(DAOUtils.getJustifiedString(agentId.trim(), 10).toUpperCase());
		
		String credtAgtAcctId = model.getCredtAgtAcctId();
		if(StringUtils.hasText(credtAgtAcctId))
			model.setCredtAgtAcctId(DAOUtils.getJustifiedString(credtAgtAcctId.trim(), 6).toUpperCase());

		String debitAgtAcctId = model.getDebitAgtAcctId();
		if(StringUtils.hasText(debitAgtAcctId))
			model.setDebitAgtAcctId(DAOUtils.getJustifiedString(debitAgtAcctId.trim(), 6).toUpperCase());

		String credtPyeeAgtId = model.getCredtPyeeAgtId();
		if(StringUtils.hasText(credtPyeeAgtId))
			model.setCredtPyeeAgtId(DAOUtils.getJustifiedString(credtPyeeAgtId.trim(), 10).toUpperCase());

		String debitPyeeAgtId = model.getDebitPyeeAgtId();
		if(StringUtils.hasText(debitPyeeAgtId))
			model.setDebitPyeeAgtId(DAOUtils.getJustifiedString(debitPyeeAgtId.trim(), 6).toUpperCase());
	}

	/**
	 *	Query DISTS1 by using the primary keys in the given model.
     *    companyCode
     *    agentId
     *    distTableId
     *    serialKeyNo
     *    serialKeyNoChld
	 *  @param model The object containing primary key values to query on.
	 *  @return the row object that matched the query.
	 */
	public Dists1Model selectByPrimaryKey(Dists1Model model)throws DataAccessException
	{
		fixupSelectColumns(model);
		return (Dists1Model)getSqlMapClientTemplate().queryForObject("selectByPrimaryKeyFromDISTS1", model);
	}
	
	/**
	 *	Query DISTS1 for 1 or many records.  The query will be
	 *	dynamically created based upon the populated attributes in the
	 *	given model.
	 *  @param model The object containing values to query on.
	 *  @return the list of rows that matched the query.
	 */
	public List<Dists1Model> selectListFromDISTS1(Dists1Model model)throws DataAccessException
	{
		fixupSelectColumns(model);
		return getSqlMapClientTemplate().queryForList("selectListFromDISTS1", model);
	}


	public int deleteDISTS1(Dists1Model model)throws DataAccessException 
	{
		fixupSelectColumns(model);
		return getSqlMapClientTemplate().delete("deleteDISTS1", model);
	}


	public Dists1Model insertDISTS1(Dists1Model model)throws DataAccessException 
	{
		fixupSelectColumns(model);
		return (Dists1Model) getSqlMapClientTemplate().insert("insertDISTS1", model);
	}


	public int updateTermDISTS1(Dists1Model model)throws DataAccessException 
	{
		fixupSelectColumns(model);
		return getSqlMapClientTemplate().update("updateTermDISTS1", model);
	}
	
	public int delete2DISTS1(Dists1Model model)throws DataAccessException 
	{
		fixupSelectColumns(model);
		return getSqlMapClientTemplate().delete("delete2DISTS1", model);
	}
	
	public int updateDISTS1(Dists1Model model) throws DataAccessException
	{
		fixupSelectColumns(model);
		return getSqlMapClientTemplate().update("updateDISTS1", model);
	}
	
	public Dists1Model insert1DISTS1(Dists1Model model)throws DataAccessException 
	{
		fixupSelectColumns(model);
		return (Dists1Model) getSqlMapClientTemplate().insert("insert1DISTS1", model);
	}

	public int selectSerialKeyNoChildFromDISTS1(Dists1Model model)throws DataAccessException {
		fixupSelectColumns(model);
		return (Integer)getSqlMapClientTemplate().queryForObject("selectSerialKeyNoChildFromDISTS1", model);
	}
	
}

