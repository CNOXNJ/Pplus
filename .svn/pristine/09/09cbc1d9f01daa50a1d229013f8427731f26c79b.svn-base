package com.csc.fsg.life.pplus.arch.dao;

import java.sql.*;
import java.util.*;

import org.springframework.orm.ibatis.*;

import com.csc.fsg.life.biz.dao.*;
import com.csc.fsg.life.biz.service.*;
import com.csc.fsg.life.context.*;
import com.csc.fsg.life.pplus.arch.bo.*;
import com.ibatis.sqlmap.client.*;

/**
 * Data access class for table XGBATCH_TEMP.
 */
public class XgbatchTempDAOImpl
	extends BaseSqlMapSupport
	implements XgbatchTempDAO
{
	/**
	 * Creates a new XgbatchTempDAOImpl for the specified user context.
	 * 
	 * @param context
	 *        The user context.
	 */
	public XgbatchTempDAOImpl(UserContext context)
	{
		super(context);
	}

	/**
	 * Query XGBATCH_TEMP by using the primary keys in the given model.
	 * messageKey sequenceNo dataArea
	 * 
	 * @param model
	 *        The object containing key values to query on.
	 * @return the row object that matched the query.
	 */
	public XgbatchTempModel selectByPrimaryKey(XgbatchTempModel model)
	{
		return (XgbatchTempModel) getSqlMapClientTemplate().queryForObject("selectByPrimaryKeyFromXGBATCHTEMP", model);
	}

	/**
	 * Query XGBATCH_TEMP for one or more rows. The query will be dynamically
	 * created based upon the populated attributes in the given model.
	 * 
	 * @param model
	 *        The object containing values to query on.
	 * @return the list of rows that matched the query.
	 */
	public List<XgbatchTempModel> selectListFromXGBATCHTEMP(XgbatchTempModel model)
	{
		@SuppressWarnings("unchecked")
		List<XgbatchTempModel> results = getSqlMapClientTemplate().queryForList("selectListFromXGBATCHTEMP", model);
		return results;
	}

	/**
	 * Insert a collection of rows filled with data supplied in <em>rowList</em>
	 * into XGBATCH_TEMP.
	 * 
	 * @param rowList
	 *        A list of table row model objects containing data to be inserted.
	 */
	public void insertXGBATCHTEMP(final List<XgbatchTempModel> rowList)
	{
		getSqlMapClientTemplate().execute(new SqlMapClientCallback()
		{
			public Object doInSqlMapClient(SqlMapExecutor executor)
				throws SQLException
			{
				executor.startBatch();
				for (XgbatchTempModel model : rowList)
					executor.insert("insertXGBATCHTEMP", model);

				int rowsaffected = executor.executeBatch();
				return new Integer(rowsaffected);
			}
		});
	}

	/**
	 * Delete XGBATCH_TEMP rows representing a specific Batch Event.
	 * 
	 * @param batchId
	 *        Key information used to uniquely identify the invoked Batch Event.
	 */
	public void deleteXGBATCHTEMP(BatchId batchId)
	{
		getSqlMapClientTemplate().delete("deleteBatchEventFromXGBATCHTEMP", batchId);
	}
}
