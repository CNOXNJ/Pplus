package com.csc.fsg.life.avm.arch.dao;

import java.util.*;

import org.springframework.orm.ibatis.support.*;

import com.csc.fsg.life.avm.arch.bo.*;

/**
	Data access class for table AVAEP.
**/
public class AvaepDAOImpl 
	extends SqlMapClientDaoSupport
	implements AvaepDAO
{
	/**
	 * Fixes select columns. Handles performing upper-case, right justification,
	 * etc.
	 * 
	 * @param model
	 *            The object to fixup values in.
	 */
	private void fixupSelectColumns(AvaepModel model)
	{
		if (model.getApplKey() != null) {
			String f = model.getApplKey();
			f = f.trim().toUpperCase();
			model.setApplKey(f);
		}

		if (model.getEnvrnmntKey() != null) {
			String f = model.getEnvrnmntKey();
			f = f.trim().toUpperCase();
			model.setEnvrnmntKey(f);
		}
	}

	/**
	 * Query AVAEP by using the application key and environment key.
	 * 
	 * @param model
	 *            The object containing application and environment key values 
	 *            to query on.
	 * 
	 * @return the row object that matched the query.
	 */
	public List selectPagesForApplicationEnvironment(ApplicationEnvironmentPageIndexModel model)
	{
		fixupSelectColumns(model);
		return getSqlMapClientTemplate().queryForList("selectPagesForApplicationEnvironment", model);
	}

	/**
	 * Query AVAEP by using the application key and environment key.
	 * 
	 * @param model
	 *            The object containing application and environment key values 
	 *            to query on.
	 * 
	 * @return the row object that matched the query.
	 */
	public List selectAvailablePagesForApplicationEnvironment(ApplicationEnvironmentPageIndexModel model)
	{
		fixupSelectColumns(model);
		return getSqlMapClientTemplate().queryForList("selectAvailablePagesForApplicationEnvironment", model);
	}

	/**
	 *	Query AVAEP for 1 or many records.  The query will be
	 *	dynamically created based upon the populated attributes in the
	 *	given model.
	 *  @param model The object containing values to query on.
	 *  @return the list of rows that matched the query.
	 */
	public List selectList(AvaepModel model)
	{
		fixupSelectColumns(model);
		return getSqlMapClientTemplate().queryForList("selectListfromAVAEP", model);
	}

	/**
	 * Query AVAEP for 1 or many rows matching the given model data either in
	 * the specified Environment, or in Base Environment.
	 * 
	 * @param model
	 *            The object containing values to query on.
	 * 
	 * @return List The list of rows that matched the query.
	 */
	public List selectListForImportPageExistence(AvaepModel model)
	{
		fixupSelectColumns(model);
		return getSqlMapClientTemplate().queryForList("AVAEP.selectListForImportPageExistence", model);
	}

	/**
	 * Insert a record into AVAEP utilizing the data in the given model.
	 * 
	 * @param model
	 *            The object to insert.
	 */
	public void insert(AvaepModel model)
	{
		fixupSelectColumns(model);
		getSqlMapClientTemplate().insert("insertintoAVAEP", model);
	}

	/**
	 * Delete a record from AVAEP utilizing the data in the given model.
	 * 
	 * @param model
	 *            The object to delete.
	 */
	public void delete(AvaepModel model)
	{
		fixupSelectColumns(model);
		getSqlMapClientTemplate().update("deletefromAVAEP", model);
	}
}
