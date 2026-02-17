package com.csc.fsg.life.pplus.arch.service;

import java.util.*;

import com.csc.fsg.life.biz.bo.*;
import com.csc.fsg.life.biz.exception.*;
import com.csc.fsg.life.biz.meta.*;
import com.csc.fsg.life.biz.service.*;

/**
 * This interface is implemented by the service used to support the Batch Events
 * Index page.
 */
// TODO: Uncomment and complete metadata specification.
@ServiceMetaData(functionalId = "reports.import.index")
public interface BatchEventsIndexService
	extends BatchEventService
{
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
	@ServiceMetaData(eventType = "INQUIRY")
	public List<XgreposModel> getCurrentUsersBatchEvents(ServiceParam param)
		throws BusinessException;
}
