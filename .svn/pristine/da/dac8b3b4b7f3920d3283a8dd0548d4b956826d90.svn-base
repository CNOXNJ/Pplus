package com.csc.fsg.life.avm.arch.dao;

import java.util.List;

import org.springframework.orm.ibatis.support.SqlMapClientDaoSupport;

import com.csc.fsg.life.avm.arch.bo.AvpageModel;

/* Modifications: CCCV-E897 */

/**
	Data access class for table AVPAGE.
**/
public class AvpageDAOImpl 
	extends SqlMapClientDaoSupport
	implements AvpageDAO
{
	
	/**
	 *	Query AVPAGE by using the primary keys in the given model.
     *    pageKey
     *    pageId
     *    pageDesc
     *    applKey
     *    lstChangedBy
     *    lstChangeDate
     *    timeStamp
	 *  @param model The object containing primary key values to query on.
	 *  @return the row object that matched the query.
	 */
	public AvpageModel selectByPrimaryKey(AvpageModel model)
	{
		return (AvpageModel)getSqlMapClientTemplate().queryForObject("selectByPrimaryKeyFromAVPAGE", model);
	}
	
	/**
	 *	Query AVPAGE for 1 or many records.  The query will be
	 *	dynamically created based upon the populated attributes in the
	 *	given model.
	 *  @param model The object containing values to query on.
	 *  @return the list of rows that matched the query.
	 */
	public List selectListFromAVPAGE(AvpageModel model)
	{
		return getSqlMapClientTemplate().queryForList("selectListFromAVPAGE", model);
	}
	
	/**
	 *	Query AVPAGE/AVAPPL for 1 or many records.  The query will be
	 *	dynamically created based upon the populated attributes in the
	 *	given model.
	 *  @param model The object containing values to query on.
	 *  @return the list of rows that matched the query.
	 */
	public List fetchAvailablePages(AvpageModel model)
	{
		fixupSelectColumns(model);
		return getSqlMapClientTemplate().queryForList("fetchAvailablePages", model);
	}
	
	/**
	 * Fixes select columns.  Handles performing upper-case,
	 * right justification, etc.
	 * @param model The object to fixup values in.
	 */
    public void fixupSelectColumns(AvpageModel model)
	{
	    if (model.getPageId() != null && model.getPageId().trim().length() > 0 )
            model.setPageId(model.getPageId().toUpperCase());
	    if (model.getPageDesc() != null && model.getPageDesc().trim().length() > 0)
            model.setPageDesc(model.getPageDesc().toUpperCase());
	}
    
	/**
	 * Insert a record into AVPAGE utilizing the data in the given model.
	 * 
	 * @param model
	 *            The object to insert.
	 */
	public void insertAVPAGE(AvpageModel model)
	{
		fixupSelectColumns(model);
		getSqlMapClientTemplate().insert("insertAVPAGE", model);
	}

	/**
	 * Update a record in AVPAGE utilizing the data in the given model.
	 * 
	 * @param model
	 *            The object to insert.
	 */
	public void updateAVPAGE(AvpageModel model)
	{
		fixupSelectColumns(model);
		getSqlMapClientTemplate().update("updateAVPAGE", model);
	}

	/**
	 * Delete a record from AVPAGE utilizing the data in the given model.
	 * 
	 * @param model
	 *            The object to insert.
	 */
	public void deleteAVPAGE(AvpageModel model)
	{
		fixupSelectColumns(model);
		getSqlMapClientTemplate().delete("deleteAVPAGE", model);
	}
}
