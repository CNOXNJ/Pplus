package com.csc.fsg.life.avm.arch.dao;

import java.util.*;

import org.springframework.orm.ibatis.support.*;

import com.csc.fsg.life.avm.arch.bo.*;


public class AvprojDAOImpl
	extends SqlMapClientDaoSupport
	implements AvprojDAO
{
	/**
	 * Fixes select columns. Handles performing upper-case, right justification,
	 * etc.
	 * 
	 * @param model
	 *            The object to fixup values in.
	 */
	private void fixupSelectColumns(ProjectIndexModel model)
	{
		if (model.getApplKey() != null)
		{
			String f = model.getApplKey();
			f = f.trim().toUpperCase();
			model.setApplKey(f);
		}

		if (model.getProjectId() != null)
		{
			String f = model.getProjectId();
			f = f.trim().toUpperCase();
			model.setProjectId(f);
		}

		if (model.getProjectDesc() != null)
		{
			String f = model.getProjectDesc();
			f = f.trim();
			model.setProjectDesc(f);
		}
	}

	/**
	 * Fixes select columns. Handles performing upper-case, right justification,
	 * etc.
	 * 
	 * @param model
	 *            The object to fixup values in.
	 */
	private void fixupSelectColumns(AvprojModel model)
	{
		if (model.getApplKey() != null)
		{
			String f = model.getApplKey();
			f = f.trim().toUpperCase();
			model.setApplKey(f);
		}

		if (model.getProjectDesc() != null)
		{
			String f = model.getProjectDesc();
			f = f.trim();
			model.setProjectDesc(f);
		}
	}

	/**
	 * Query AVPROJ by using the primary keys in the given model. projectId
	 * projectDesc applKey statusInd lstChangedBy lstChangeDate timeStamp
	 */
	public AvprojModel selectByPrimaryKey(AvprojModel model)
	{
		fixupSelectColumns(model);
		return (AvprojModel) getSqlMapClientTemplate().queryForObject("selectByPrimaryKeyFromAVPROJ", model);
	}

	/**
	 * Query AVPROJ for 1 or many records. The query will be dynamically created
	 * based upon the populated attributes in the given model.
	 */
	public List selectListFromAVPROJ(AvprojModel model)
	{
		fixupSelectColumns(model);
		return getSqlMapClientTemplate().queryForList("selectListFromAVPROJ", model);
	}

	/**
	 * Query joined AVPROJ and AVAPPL for 1 or many records. The query will be
	 * dynamically created based upon the populated attributes in the given
	 * model.
	 */
	public List selectListFromAvProjAppl(ProjectIndexModel model)
	{
		fixupSelectColumns(model);
		return getSqlMapClientTemplate().queryForList("selectListFrom_AV_PROJ_APPL", model);
	}

	/**
	 * Insert a record into AVPROJ utilizing the data in the given model.
	 * 
	 * @param model
	 *            The object to insert.
	 */
	public void insertAVPROJ(AvprojModel model)
	{
		fixupSelectColumns(model);
		getSqlMapClientTemplate().insert("insertAVPROJ", model);
	}

	/**
	 * Update a record in AVPROJ utilizing the data in the given model.
	 * 
	 * @param model
	 *            The object to insert.
	 */
	public void updateAVPROJ(AvprojModel model)
	{
		fixupSelectColumns(model);
		getSqlMapClientTemplate().update("updateAVPROJ", model);
	}

	/**
	 * Delete a record from AVPROJ utilizing the data in the given model.
	 * 
	 * @param model
	 *            The object to insert.
	 */
	public void deleteAVPROJ(AvprojModel model)
	{
		fixupSelectColumns(model);
		getSqlMapClientTemplate().delete("deleteAVPROJ", model);
	}
}
