package com.csc.fsg.life.avm.arch.dao;

import java.util.*;

import org.springframework.orm.ibatis.support.*;

import com.csc.fsg.life.avm.arch.bo.*;


/**
 * Data access class for table AVAPPL.
 */
public class AvapplDAOImpl
	extends SqlMapClientDaoSupport
	implements AvapplDAO
{
	/**
	 * Fixes select columns. Handles performing upper-case, right justification,
	 * etc.
	 * 
	 * @param model
	 *            The object to fixup values in.
	 */
	private void fixupSelectColumns(AvapplModel model)
	{
		if (model.getApplKey() != null)
		{
			String f = model.getApplKey();
			f = f.trim().toUpperCase();
			model.setApplKey(f);
		}

		if (model.getApplId() != null)
		{
			String f = model.getApplId();
			f = f.trim().toUpperCase();
			model.setApplId(f);
		}
	}

	/**
	 * Query AVAPPL by using the primary key in the given model.
	 * 
	 * @param model
	 *            The object containing primary key values to query on.
	 * 
	 * @return the row object that matched the query.
	 */
	public AvapplModel selectByPrimaryKey(AvapplModel model)
	{
		fixupSelectColumns(model);
		return (AvapplModel) getSqlMapClientTemplate().queryForObject("selectByPrimaryKeyFromAVAPPL", model);
	}

	/**
	 * Query AVAPPL for 1 or many records. The query will be dynamically created
	 * based upon the populated attributes in the given model.
	 * 
	 * @param model
	 *            The object containing values to query on.
	 * 
	 * @return the list of rows that matched the query.
	 */
	public List selectListFromAVAPPL(AvapplModel model)
	{
		fixupSelectColumns(model);
		return getSqlMapClientTemplate().queryForList("selectListFromAVAPPL", model);
	}

	/**
	 * Insert a record into AVAPPL utilizing the data in the given model.
	 * 
	 * @param model
	 *            The object to insert.
	 */
	public void insertAVAPPL(AvapplModel model)
	{
		fixupSelectColumns(model);
		getSqlMapClientTemplate().insert("insertAVAPPL", model);
	}

	/**
	 * Update a record in AVAPPL utilizing the data in the given model.
	 * 
	 * @param model
	 *            The object to insert.
	 */
	public void updateAVAPPL(AvapplModel model)
	{
		fixupSelectColumns(model);
		getSqlMapClientTemplate().update("updateAVAPPL", model);
	}
}
