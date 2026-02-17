package com.csc.fsg.life.avm.arch.dao;

import org.springframework.orm.ibatis.support.*;
import com.csc.fsg.life.avm.arch.bo.*;


/**
 * Data access class for table AVCACHE.
 */
public class AvcacheDAOImpl
	extends SqlMapClientDaoSupport
	implements AvcacheDAO
{
	/**
	 * Fixes select columns. Handles performing upper-case, right justification,
	 * etc.
	 * 
	 * @param model
	 *            The object to fixup values in.
	 */
	private void fixupSelectColumns(AvcacheModel model)
	{
		if (model.getApplKey() != null) {
			String f = model.getApplKey();
			f = f.trim().toUpperCase();
			model.setApplKey(f);
		}
	}

	/**
	 * Query AVCACHE by using the primary key in the given model.
	 * 
	 * @param model
	 *            The object containing primary key values to query on.
	 * 
	 * @return the row object that matched the query.
	 */
	public AvcacheModel selectByApplKey(AvcacheModel model)
	{
		fixupSelectColumns(model);
		return (AvcacheModel) getSqlMapClientTemplate().queryForObject("selectByApplKeyFromAVCACHE", model);
	}

	/**
	 * Insert a record into AVCACHE utilizing the data in the given model.
	 * 
	 * @param model
	 *            The object to insert.
	 */
	public void insertAVCACHE(AvcacheModel model)
	{
		fixupSelectColumns(model);
		getSqlMapClientTemplate().insert("insertAVCACHE", model);
	}

	/**
	 * Update a record in AVCACHE utilizing the data in the given model.
	 * 
	 * @param model
	 *            The object to insert.
	 */
	public void updateAVCACHE(AvcacheModel model)
	{
		fixupSelectColumns(model);
		getSqlMapClientTemplate().update("updateAVCACHE", model);
	}
}
