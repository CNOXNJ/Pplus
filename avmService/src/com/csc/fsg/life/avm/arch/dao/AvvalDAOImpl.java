package com.csc.fsg.life.avm.arch.dao;

import java.util.List;

import com.csc.fsg.life.avm.arch.bo.AvpageModel;
import com.csc.fsg.life.avm.arch.bo.AvvalModel;
import com.csc.fsg.life.biz.dao.BaseSqlMapClientDaoSupport;

/**
	Data access class for table AVVAL.
**/
public class AvvalDAOImpl 
	extends BaseSqlMapClientDaoSupport
	implements AvvalDAO
{
    /**
     * Fixes select columns.  Handles performing upper-case,
     * right justification, etc.
     * @param model The object to fixup values in.
     */
    public void fixupSelectColumns(AvvalModel model)
    {
        if (model.getCoreValue() != null && model.getCoreValue().trim().length() > 0 )
            model.setCoreValue(model.getCoreValue().toUpperCase());
    }
    
	/**
	 *	Query AVVAL for 1 or many records.  The query will be
	 *	dynamically created based upon the populated attributes in the
	 *	given model.
	 *  @param model The object containing values to query on.
	 *  @return the list of rows that matched the query.
	 */
	public List selectListFromAVVAL(AvvalModel model)
	{
		return queryForList("selectListFromAVVAL", model);
	}
    
    /**
     * Insert a record into AVVAL utilizing the data in the given model.
     * 
     * @param model
     *            The object to insert.
     */
    public void insertAVVAL(AvvalModel model)
    {
        fixupSelectColumns(model);
        insert("insertAVVAL", model);
    }

    /**
     * Update a record in AVVAL utilizing the data in the given model.
     * 
     * @param model
     *            The object to update.
     */
    public void updateAVVAL(AvvalModel model)
    {
        update("updateAVVAL", model);
    }

    /**
     * Delete AVVAL rows utilizing the data in the given model.
     * 
     * @param model
     *            The object to delete.
     */
    public void deleteAVVAL(AvvalModel model)
    {
        delete("deleteAVVAL", model);
    }
}