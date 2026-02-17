package com.csc.fsg.life.avm.arch.dao;

import java.util.*;

import com.csc.fsg.life.avm.arch.bo.*;
import com.csc.fsg.life.biz.dao.*;


/**
 * Data access class for table AVALFLD.
 */
public class AvalfldDAOImpl
	extends BaseSqlMapClientDaoSupport
	implements AvalfldDAO
{
	/**
	 * Query AVALFLD by using the primary key fields in the given model.
	 * 
	 * @param model
	 *            The object containing primary key values to query on.
	 * 
	 * @return AvalfldModel The row object that matched the query.
	 */
	public AvalfldModel selectByPrimaryKey(AvalfldModel model)
	{
		return (AvalfldModel) queryForObject("selectByPrimaryKeyFromAVALFLD", model);
	}

	/**
	 * Query AVALFLD for 1 or many records. The query will be dynamically
	 * created based upon the populated attributes in the given model.
	 * 
	 * @param model
	 *            The object containing values to query on.
	 * 
	 * @return List The list of rows that matched the query.
	 */
	public List selectListFromAVALFLD(AvalfldModel model)
	{
		return queryForList("selectListFromAVALFLD", model);
	}

	/**
	 * Query AVALFLD for 1 or many records. The query will be dynamically
	 * created based upon the populated attributes in the given model.
	 * 
	 * @param model
	 *            The object containing values to query on.
	 * 
	 * @return List The list of rows that matched the query.
	 */
	public List fetchAvailableFields(AvFieldIndexModel model)
	{
		return queryForList("fetchAvailableFields", model);
	}

	/**
	 * Retrieve rows with data suitable for display of fields selected for
	 * promotion/export review.
	 * 
	 * @param model
	 *            The object containing values to query on.
	 * 
	 * @return List The list of rows that matched the query.
	 */
	public List fetchPromotionFields(AvalfldModel model)
	{
		return queryForList("fetchPromotionFields", model);
	}

	/**
	 * Retrieve a row with data corresponding to the that in the given model.
	 * 
	 * @param model
	 *            The object containing values to query on.
	 * 
	 * @return FieldImportModel The model containing information related to the
	 *         identified field.
	 */
	public FieldImportModel fetchImportedField(FieldImportModel model)
	{
		return (FieldImportModel) queryForObject("fetchImportedField", model);
	}

	/**
	 * Retrieve one or more rows matching the given model data.
	 * 
	 * @param model
	 *            The object containing values to query on.
	 * 
	 * @return List The list of rows that matched the query.
	 */
	public List selectListForImportFieldExistence(FieldImportModel model)
	{
		return getSqlMapClientTemplate().queryForList("selectListForImportFieldExistence", model);
	}

	/**
	 * Retrieve one or more rows matching the given model data.
	 * 
	 * @param model
	 *            The object containing values to query on.
	 * 
	 * @return List The list of rows that matched the query.
	 */
	public List selectListForFieldValidation(AvalfldValidationModel model)
	{
		return getSqlMapClientTemplate().queryForList("selectListForFieldValidation", model);
	}
	
	/**
	 * Insert a record into AVALFLD utilizing the data in the given model.
	 * 
	 * @param model
	 *            The object to insert.
	 */
	public void insertAVALFLD(AvalfldModel model)
	{
		insert("insertAVALFLD", model);
	}

	/**
	 * Updates a record in AVALFLD utilizing the data in the given model.
	 * 
	 * @param model
	 *            The object to update.
	 */
	public void updateAVALFLD(AvalfldModel model)
	{
		update("updateAVALFLD", model);
	}

	/**
	 * Delete AVALFLD rows utilizing the data in the given model.
	 * 
	 * @param model
	 *            The object to delete.
	 */
	public void deleteAVALFLD(AvalfldModel model)
	{
		delete("AVALFLD.delete", model);
	}
}
