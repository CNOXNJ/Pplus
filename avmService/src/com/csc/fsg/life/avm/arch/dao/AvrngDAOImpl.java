package com.csc.fsg.life.avm.arch.dao;

import java.util.List;

import com.csc.fsg.life.avm.arch.bo.AvrngModel;
import com.csc.fsg.life.biz.dao.BaseSqlMapClientDaoSupport;


/**
 * Data access class for table AVRNG.
 */
public class AvrngDAOImpl
	extends BaseSqlMapClientDaoSupport
	implements AvrngDAO
{
	/**
	 * Query AVRNG by using the primary keys in the given model.
	 * 
	 * @param model
	 *            The object containing primary key values to query on.
	 * 
	 * @return AvrngModel The row object that matched the query.
	 */
	public AvrngModel selectByPrimaryKey(AvrngModel model)
	{
		return (AvrngModel)queryForObject("selectByPrimaryKeyFromAVRNG", model);
	}

	/**
	 * Query AVRNG for 1 or many records. The query will be dynamically created
	 * based upon the populated attributes in the given model.
	 * 
	 * @param model
	 *            The object containing values to query on.
	 * 
	 * @return List The list of rows that matched the query.
	 */
	public List selectListFromAVRNG(AvrngModel model)
	{
		return queryForList("selectListFromAVRNG", model);
	}
    
    /**
     * Insert a record into AVRNG utilizing the data in the given model.
     * 
     * @param model
     *            The object to insert.
     */
    public void insertAVRNG(AvrngModel model)
    {
        insert("insertAVRNG", model);
    }

    /**
     * Update a record in AVRNG utilizing the data in the given model.
     * 
     * @param model
     *            The object to insert.
     */
    public void updateAVRNG(AvrngModel model)
    {
        update("updateAVRNG", model);
    }

    /**
	 * Delete AVRNG rows utilizing the data in the given model.
	 * 
	 * @param model
	 *            The object to delete.
	 */
	public void deleteAVRNG(AvrngModel model)
	{
		delete("AVRNG.delete", model);
	}
}
