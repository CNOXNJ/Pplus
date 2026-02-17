package com.csc.fsg.life.avm.arch.dao;

import java.util.*;

import com.csc.fsg.life.avm.arch.bo.*;


/**
 * Data access interface for table AVPFLD.
 */
public interface AvpfldDAO
{
	/**
	 * Query AVPFLD by using the application key, environment key and field name.
	 * 
	 * @param model
	 *            The object containing application, environment key and field
	 *            values name to query on.
	 * 
	 * @return a list of all pages that field is attached to.
	 */
	public List selectPagesForField(FieldPageIndexModel model);

	/**
	 * Query AVPAGE and AVPFLD by using the application key, environment key
	 * and field name.
	 * 
	 * @param model
	 *            The object containing application, environment key and field
	 *            values name to query on.
	 * 
	 * @return a list of all pages that the field is NOT attached to.
	 */
	public List selectAvailablePagesForField(FieldPageIndexModel model);

	/**
	 * Query AVPFLD by using the primary keys in the given model.
	 * 
	 * @param model
	 *            The object containing primary key values to query on.
	 * 
	 * @return AvpfldModel The row object that matched the query.
	 */
	public AvpfldModel selectByPrimaryKey(AvpfldModel model);

	/**
	 * Query AVPFLD for 1 or many records. The query will be dynamically created
	 * based upon the populated attributes in the given model.
	 * 
	 * @param model
	 *            The object containing values to query on.
	 * 
	 * @return List The list of rows that matched the query.
	 */
	public List selectListFromAVPFLD(AvpfldModel model);

	/**
	 * Retrieve one or more rows matching the given model data.
	 * 
	 * @param model
	 *            The object containing values to query on.
	 * 
	 * @return List The list of rows that matched the query.
	 */
	public List selectListForImportPageExistance(AvpfldModel model);

    /**
     * Retrieve a list of Fields for the given Page.
     * 
     * @param model
     *            The object containing values to query on.
     * 
     * @return List The list of Fields that matched the query.
     */
    public List selectAllFieldsForPage(AvpfldModel model);
    
	/**
	 * Delete all AVPFLD rows for a given Environment, in any Page of the
	 * Application.
	 * 
	 * @param model
	 *            The object containing values to identify the rows to be
	 *            deleted.
	 */
	public void deleteAllAvpfldForApplicationPages(AvaepModel model);

    /**
     * Delete AVPFLD row with the given criteria.
     * 
     * @param model
     *            The object containing values to identify the rows to be
     *            deleted.
     */
    public void deleteAVPFLD(AvpfldModel model);
    
	/**
	 * Insert a record into AVPFLD utilizing the data in the given model.
	 * 
	 * @param model
	 *            The object to insert.
	 */
	public void insertAVPFLD(AvpfldModel model);
}
