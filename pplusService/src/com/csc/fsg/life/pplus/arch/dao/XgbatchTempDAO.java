package com.csc.fsg.life.pplus.arch.dao;

import java.util.*;

import com.csc.fsg.life.biz.service.*;
import com.csc.fsg.life.pplus.arch.bo.*;

/**
 * Data access interface for table XGBATCH_TEMP.
 */
public interface XgbatchTempDAO
{
	/**
	 * Query XGBATCH_TEMP by using the primary key in the given model.
	 * 
	 * @param model
	 *        The object containing primary key values to query on.
	 * @return the row object that matched the query.
	 */
	public XgbatchTempModel selectByPrimaryKey(XgbatchTempModel model);

	/**
	 * Query XGBATCH_TEMP for one or more rows. The query will be dynamically
	 * created based upon the populated attributes in the given model.
	 * 
	 * @param model
	 *        The object containing values to query on.
	 * @return the list of rows that matched the query.
	 */
	public List<XgbatchTempModel> selectListFromXGBATCHTEMP(XgbatchTempModel model);

	/**
	 * Insert a collection of rows filled with data supplied in <em>rowList</em>
	 * into XGBATCH_TEMP.
	 * 
	 * @param rowList
	 *        A list of table row model objects containing data to be inserted.
	 */
	public void insertXGBATCHTEMP(final List<XgbatchTempModel> rowList);

	/**
	 * Delete XGBATCH_TEMP rows representing a specific Batch Event.
	 * 
	 * @param batchId
	 *        Key information used to uniquely identify the invoked Batch Event.
	 */
	public void deleteXGBATCHTEMP(BatchId batchId);
}
