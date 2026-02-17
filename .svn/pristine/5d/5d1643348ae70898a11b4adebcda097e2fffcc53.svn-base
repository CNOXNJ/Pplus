package com.csc.fsg.life.biz.dao;

import java.sql.SQLException;
import java.util.Iterator;
import java.util.List;

import org.springframework.orm.ibatis.SqlMapClientCallback;

import com.csc.fsg.life.biz.bo.BatchEventStatusModel;
import com.csc.fsg.life.biz.bo.XgreposModel;
import com.csc.fsg.life.biz.service.BatchId;
import com.csc.fsg.life.context.UserContext;
import com.ibatis.sqlmap.client.SqlMapExecutor;

/* Modifications: ENH863, ENH988 */

/**
 * Class used for data access to the XGREPOS table.
 */
public class XgreposDAOImpl extends BaseSqlMapSupport implements XgreposDAO
{

	/**
	 * Build an XgreposDAOImpl class from a UserContext.
	 * 
	 * @param context The User Context.
	 */
    public XgreposDAOImpl(UserContext context)
    {
        super(context);
    }
    
	/**
	 *	Insert a record into XGREPOS utilizing the data in the given model.
	 */
	public void insertXGREPOS(XgreposModel model)
	{
		getSqlMapClientTemplate().insert("insertXGREPOS", model);
	}
	
    /**
     *  Batch insert of records into XGREPOS utilizing the given list of models.
     */
    public void insertXGREPOS(final List list)
    {
        getSqlMapClientTemplate().execute(new SqlMapClientCallback() {
            public Object doInSqlMapClient(SqlMapExecutor executor)
                    throws SQLException
            {
                Iterator itr = list.iterator();

                executor.startBatch();
                while (itr.hasNext()) {
                    XgreposModel model = (XgreposModel) itr.next();
                    executor.insert("insertXGREPOS", model);
                }

                int rowsaffected = executor.executeBatch();
                return new Integer(rowsaffected);
            }
        });
    }
    
	/**
	 *	Update the XGREPOS record represented by the given model.
	 */
	public void updateXGREPOS(XgreposModel model)
	{
		getSqlMapClientTemplate().update("updateXGREPOS", model);
	}
	
	/**
	 *	Update the responseStatus on the XGREPOS records represented by the given model.
	 */
	public void updateXGREPOSResponse(XgreposModel model)
	{
		getSqlMapClientTemplate().update("updateXGREPOSResponse", model);
	}
	
	/**
	 *	Delete the XGREPOS record represented by the given model.
	 */
	public void deleteXGREPOS(XgreposModel model)
	{
		getSqlMapClientTemplate().delete("deleteXGREPOS", model);
	}
    
    /**
     *  Delete the XGREPOS records related to a particular event.
     */
    public void deleteEventFromXGREPOS(XgreposModel model)
    {
        getSqlMapClientTemplate().delete("deleteEventFromXGREPOS", model);
    }

    /**
     *  Delete the XGREPOS records related to a particular user.
     */
    public void deleteUserFromXGREPOS(XgreposModel model)
    {
        getSqlMapClientTemplate().delete("deleteUserFromXGREPOS", model);
    }
	
    /**
     *  Count the XGREPOS records related to a particular user.
     */
    public Integer countUserFromXGREPOS(XgreposModel model)
    {
        return (Integer)getSqlMapClientTemplate().queryForObject("countUserFromXGREPOS", model);
    }
	
	/**
	 *	Query XGREPOS for all records.
	 */
	public List selectAllFromXGREPOS()
	{
		return getSqlMapClientTemplate().queryForList("selectAllFromXGREPOS", null);
	}
	
	/**
	 *	Query XGREPOS for 1 or many records.  The query will be
	 *	dynamically created based upon the populated attributes in the
	 *	given model.
	 */
	public List selectListFromXGREPOS(XgreposModel model)
	{
		return getSqlMapClientTemplate().queryForList("selectListFromXGREPOS", model);
	}
    
    /**
     * Query XGREPOS for any result records excluding the error record.
     */
    public List selectResultsFromXGREPOS(XgreposModel model)
    {
        return getSqlMapClientTemplate().queryForList("selectResultsFromXGREPOS", model);
    }
    
    /**
     * Query XGREPOS for any "response" records that are pending.  This means
     * that the RESPONSE_STATUS has not yet been set to 'R', which signifies that
     * the response has been received.
     */
    public List selectPendingResponsesFromXGREPOS(XgreposModel model)
    {
        return getSqlMapClientTemplate().queryForList("selectPendingResponsesFromXGREPOS", model);
    }
    
    /**
     * Query XGREPOS for "request" records that have not yet received a response.  
     * This means that there is not a corresponding "response" row in the table.
     */
    public List selectInProgressRecordsFromXGREPOS(XgreposModel model)
    {
        return getSqlMapClientTemplate().queryForList("selectInProgressRecordsFromXGREPOS", model);
    }

	/**
	 * Query XGEREPOS for list of Batch Events initiated by the user identified
	 * by <em>userId</em>, and not yet marked as received. The return List
	 * includes only enough information to to identify each Batch Event: the
	 * first row of the first transaction.
	 * 
	 * @param userId
	 *        Id of the user, whose Batch Events are to be returned.
	 * 
	 * @return List of rows with key information for each applicable Batch
	 *         Event.
	 */
	public List<XgreposModel> selectBatchEventsForUser(String userId)
	{
		String userIdNormalized = userId.toUpperCase();

		@SuppressWarnings("unchecked")
		List<XgreposModel> result = (List<XgreposModel>) getSqlMapClientTemplate().queryForList("selectBatchEventsForUserFromXGREPOS", userIdNormalized);
		return result;
	}

	/**
	 * Query XGREPOS for total count of transactions participating in a Batch
	 * Event indicated by the property <em>messageKey</em> of the given
	 * <em>model</em>, and count of the transactions, which aready have
	 * associated responses from the host system.
	 * 
	 * @param batchId
	 *        Container for key information used to identify a Batch Event.
	 * 
	 * @return A list of two instances of BatchEventStatusModel, one containing
	 *         total count of transactions (OPERATION = "A"), and one with count
	 *         of transactions, which have been responded to (OPERATION = "R").
	 */
	public List<BatchEventStatusModel> selectBatchEventStatus(BatchId batchId)
	{
		@SuppressWarnings("unchecked")
		List<BatchEventStatusModel> result = (List<BatchEventStatusModel>) getSqlMapClientTemplate().queryForList("selectBatchEventStatusFromXGREPOS", batchId);
		return result;
	}

	/**
	 * Query XGREPOS for rows representing cancelled transactions in a Batch Event.  
	 * This inquiry will return only rows with SUB_SEQ_NO of 0.
	 * 
	 * @param batchId
	 *        Container for key information used to identify a Batch Event.
	 * 
	 * @return List of rows, corresponding to cancelled transactions.
	 */
	public List<XgreposModel> selectBatchEventCancelledItems(BatchId batchId)
	{
		@SuppressWarnings("unchecked")
		List<XgreposModel> result = (List<XgreposModel>) getSqlMapClientTemplate().queryForList("selectBatchEventCancelledItemsFromXGREPOS", batchId);
		return result;
	}
	
	/**
	 * Identify all unprocessed XGREPOS rows corresponding to the Batch Event
	 * indicated by <em>batchId</em>, and mark them as cancelled, by setting the
	 * value of STATUS to <code>X</code>.
	 * 
	 * @param batchId
	 *        Key information used to uniquely identify the invoked Batch Event.
	 * 
	 * @return The number of XGREPOS rows actually cancelled.
	 */
	public int cancelRemainingBatchEvent(BatchId batchId)
	{
		int rowCount = getSqlMapClientTemplate().update("cancelRemainingBatchEvent", batchId);
		return rowCount;
	}

	/**
	 * Change RESPONSE_STATUS to "R" in every XGREPOS row corresponding to the
	 * Batch Event indicated by <em>batchId</em>, thus indicating that the
	 * response has been received and processed.
	 * 
	 * @param batchId
	 *        Key information used to uniquely identify the invoked Batch Event.
	 */
	public void indicateBatchEventResponseReceived(BatchId batchId)
	{
		getSqlMapClientTemplate().update("indicateBatchEventResponseReceived", batchId);
	}

	/**
	 * Delete from XGREPOS all rows corresponding to the Batch Event indicated
	 * by <em>batchId</em>.
	 * 
	 * @param batchId
	 *        Key information used to uniquely identify the invoked Batch Event.
	 */
	public void deleteBatchEventFromXGREPOS(BatchId batchId)
	{
		getSqlMapClientTemplate().delete("deleteBatchEventFromXGREPOS", batchId);
	}
}
