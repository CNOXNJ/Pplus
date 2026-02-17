package com.csc.fsg.life.pplus.arch.service;

import java.util.*;

import org.springframework.dao.*;

import com.csc.fsg.life.biz.bo.*;
import com.csc.fsg.life.biz.exception.*;
import com.csc.fsg.life.biz.meta.*;
import com.csc.fsg.life.biz.service.*;
import com.csc.fsg.life.pplus.arch.dao.*;

public class BatchEventsIndexServiceImpl
	extends BatchEventServiceImpl
	implements BatchEventsIndexService
{
	private static final long serialVersionUID = -8849238476578417640L;

	/**
	 * Setting this flag to <em>true</em> will prevent deletion of transient
	 * rows in XGREPOS and XGBATCH_TEMP, when a Batch Event is marked as
	 * received. Instead, value of RESPONSE_STATUS in all corresponding XGREPOS
	 * rows will be set to "R".
	 */
	private boolean isDebugMode = false;

	/**
	 * @return Current value of the property <em>debugMode</em>.
	 */
	public boolean isDebugMode()
	{
		return isDebugMode;
	}

	/**
	 * @param isDebugMode
	 *        New value of the property <em>debugMode</em>.
	 */
	public void setDebugMode(boolean isDebugMode)
	{
		this.isDebugMode = isDebugMode;
	}

	/**
	 * Return a list of Batch Events for the current user, which have not yet
	 * been marked as received. The return List includes only enough information
	 * to to identify each Batch Event: the first row of the first transaction.
	 * 
	 * @param param
	 *        User session-specific run-time information.
	 * 
	 * @return List of rows with key information for each applicable Batch
	 *         Event.
	 * 
	 * @exception BusinessException
	 */
	public List<XgreposModel> getCurrentUsersBatchEvents(ServiceParam param)
		throws BusinessException
	{
		String userId = param.getUserContext().getUserId12();
		return getBatchEventsForUser(param, userId);
	}

	/**
	 * Clear any temporary data accumulated in the course of the import process,
	 * and used for purposes such as persisting of the input csv files, or
	 * communicating input data to Service Manager.
	 * 
	 * @param param
	 *        User session-specific run-time information.
	 * 
	 * @param batchId
	 *        Unique identifier of the Batch Event used to wrap all submitted
	 *        transaction into one unit of work.
	 * 
	 * @exception BusinessException
	 */
	@Override
	@ServiceMetaData(transaction = true)
	public void indicateBatchEventResponseReceived(ServiceParam param, BatchId batchId)
		throws BusinessException
	{
		if (isDebugMode)
		{
			super.indicateBatchEventResponseReceived(param, batchId);
		}
		else
		{
			clearTransientArtifacts(param, batchId);

			try
			{
				XgbatchTempDAO dao = new XgbatchTempDAOImpl(param.getUserContext());
				dao.deleteXGBATCHTEMP(batchId);
			}
			catch (DataAccessException e)
			{
				e.printStackTrace();
				throw new BusinessServiceException(e.getMostSpecificCause().getMessage());
			}
		}
	}
}
