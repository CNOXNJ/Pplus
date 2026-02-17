package com.csc.fsg.life.avm.arch.dao;

import java.util.List;

import org.springframework.orm.ibatis.support.SqlMapClientDaoSupport;

import com.csc.fsg.life.avm.arch.bo.AvenvModel;
import com.csc.fsg.life.avm.arch.bo.AvprojModel;

/**
	Data access class for table AVENV.
**/
public class AvenvDAOImpl 
	extends SqlMapClientDaoSupport
	implements AvenvDAO
{   
	/**
	 * Fixes select columns. Handles performing upper-case, right justification,
	 * etc.
	 * 
	 * @param model	The object to fixup values in.
	 */
	private void fixupSelectColumns(AvenvModel model)
	{
		if (model.getEnvrnmntKey() != null)
		{
			String f = model.getEnvrnmntKey();
			f = f.trim().toUpperCase();
			model.setEnvrnmntKey(f);
		}

		if (model.getEnvrnmntId() != null)
		{
			String f = model.getEnvrnmntId();
			f = f.trim().toUpperCase();
			model.setEnvrnmntId(f);
		}

		if (model.getEnvrnmntDesc() != null)
		{
			String f = model.getEnvrnmntDesc();
			f = f.trim();
			model.setEnvrnmntDesc(f);
		}
	}
	
	/**
	 *	Query AVENV by using the primary keys in the given model.
     *    envrnmntKey
     *    envrnmntId
     *    envrnmntDesc
     *    lstChangedBy
     *    lstChangeDate
     *    timeStamp
	 *  @param model The object containing primary key values to query on.
	 *  @return the row object that matched the query.
	 */
	public AvenvModel selectByPrimaryKey(AvenvModel model)
	{
		return (AvenvModel)getSqlMapClientTemplate().queryForObject("selectByPrimaryKeyFromAVENV", model);
	}
	
	/**
	 *	Query AVENV for 1 or many records.  The query will be
	 *	dynamically created based upon the populated attributes in the
	 *	given model.
	 *  @param model The object containing values to query on.
	 *  @return the list of rows that matched the query.
	 */
	public List selectListFromAVENV(AvenvModel model)
	{
		return getSqlMapClientTemplate().queryForList("selectListFromAVENV", model);
	}
	
	/**
	 * Insert a record into AVENV utilizing the data in the given model.
	 * 
	 * @param model
	 *            The object to insert.
	 */
	public void insertAVENV(AvenvModel model)
	{
		fixupSelectColumns(model);
		getSqlMapClientTemplate().insert("insertAVENV", model);
	}

	/**
	 * Update a record in AVENV utilizing the data in the given model.
	 * 
	 * @param model
	 *            The object to insert.
	 */
	public void updateAVENV(AvenvModel model)
	{
		fixupSelectColumns(model);
		getSqlMapClientTemplate().update("updateAVENV", model);
	}

	/**
	 * Delete a record from AVENV utilizing the data in the given model.
	 * 
	 * @param model
	 *            The object to insert.
	 */
	public void deleteAVENV(AvenvModel model)
	{
		fixupSelectColumns(model);
		getSqlMapClientTemplate().delete("deleteAVENV", model);
	}
}
