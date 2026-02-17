package com.csc.fsg.life.avm.arch.dao;

import java.util.List;

import com.csc.fsg.life.avm.arch.bo.AvapenModel;
import com.csc.fsg.life.biz.dao.BaseSqlMapClientDaoSupport;


public class AvapenDAOImpl
	extends BaseSqlMapClientDaoSupport
	implements AvapenDAO
{
	/**
	 * Fixes select columns. Handles performing upper-case, right justification,
	 * etc.
	 * 
	 * @param model
	 *            The object to fixup values in.
	 */
	private void fixupSelectColumns(AvapenModel model)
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

	public List selectEnvironmentsForApplication(AvapenModel model)
	{
		fixupSelectColumns(model);
		return queryForList("selectEnvironmentsForApplication", model);
	}

	/**
	 * Query AVAPEN by using the primary key in the given model.
	 * 
	 * @param model
	 *            The object containing primary key values to query on.
	 * 
	 * @return the row object that matched the query.
	 */
	public AvapenModel selectByPrimaryKey(AvapenModel model)
	{
		fixupSelectColumns(model);
		return (AvapenModel)queryForObject("selectByPrimaryKeyFromAVAPEN", model);
	}

	/**
	 * Query AVAPEN for 1 or many records. The query will be dynamically created
	 * based upon the populated attributes in the given model.
	 * 
	 * @param model
	 *            The object containing values to query on.
	 * 
	 * @return the list of rows that matched the query.
	 */
	public List selectListFromAVAPEN(AvapenModel model)
	{
		fixupSelectColumns(model);
		return queryForList("selectListFromAVAPEN", model);
	}

	/**
	 * Insert a record into AVAPEN utilizing the data in the given model.
	 * 
	 * @param model
	 *            The object to insert.
	 */
	public void insertAVAPEN(AvapenModel model)
	{
		fixupSelectColumns(model);
		insert("insertAVAPEN", model);
	}

	/**
	 * Update a record in AVAPEN utilizing the data in the given model.
	 * 
	 * @param model
	 *            The object to update.
	 */
	public void updateAVAPEN(AvapenModel model)
	{
		fixupSelectColumns(model);
		update("updateAVAPEN", model);
	}

	/**
	 * Delete a record from AVAPEN utilizing the data in the given model.
	 * 
	 * @param model
	 *            The object to delete.
	 */
	public void deleteAVAPEN(AvapenModel model)
	{
		fixupSelectColumns(model);
		update("deleteAVAPEN", model);
	}
}