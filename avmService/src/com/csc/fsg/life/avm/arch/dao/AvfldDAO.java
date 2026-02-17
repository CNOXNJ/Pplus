package com.csc.fsg.life.avm.arch.dao;

import java.util.List;

import com.csc.fsg.life.avm.arch.bo.AvFieldIndexModel;
import com.csc.fsg.life.avm.arch.bo.AvfldModel;

/**
	Data access interface for table AVFLD.
**/
public interface AvfldDAO
{

	/**
	 *	Query AVFLD by using the primary keys in the given model.
	 *  Primary Keys are:
     *    fieldKey
     *    fieldName
     *    fieldDesc
     *    fieldType
     *    listDefault
     *    rangeDefault
     *    lstChangedBy
     *    lstChangeDate
     *    timeStamp
	 *  @param model The object containing primary key values to query on.
	 *  @return the row object that matched the query.
	 */
	public AvfldModel selectByPrimaryKey(AvfldModel model);
	
	/**
	 *	Query AVFLD for 1 or many records.  The query will be
	 *	dynamically created based upon the populated attributes in the
	 *	given model.
	 *  @param model The object containing values to query on.
	 *  @return the list of rows that matched the query.
	 */
	public List selectListFromAVFLD(AvfldModel model);
    
    /**
     * Insert a record into AVFLD utilizing the data in the given model.
     * 
     * @param model
     *            The object to insert.
     */
    public void insertAVFLD(AvFieldIndexModel model);

    /**
     * Update a record in AVFLD utilizing the data in the given model.
     * 
     * @param model
     *            The object to insert.
     */
    public void updateAVFLD(AvFieldIndexModel model);

    /**
     * Delete a record from AVFLD utilizing the data in the given model.
     * 
     * @param model
     *            The object to insert.
     */
    public void deleteAVFLD(AvFieldIndexModel model);
}
