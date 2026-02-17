package com.csc.fsg.life.pplus.arch.service;

import java.io.*;
import java.util.*;

import com.csc.fsg.life.biz.bo.*;
import com.csc.fsg.life.biz.exception.*;
import com.csc.fsg.life.biz.meta.*;
import com.csc.fsg.life.biz.service.*;

/**
 * This interface is implemented by any service used to trigger the import
 * process in the csv import facility.
 */
//TODO: Uncomment and complete metadata specification.
@ServiceMetaData(functionalId = "reports.import.csvimport")
public interface CsvImportService
	extends BatchEventService
{
	/**
	 * This constant is used to:
	 * <ul>
	 * <li>populate the field EVENT-ID in copybook CXGCOMM1</li>
	 * <li>populate the column BATCH_ORIGIN in XGREPOS</li>
	 * <li>logging</li>
	 * <li>Session History</li>
	 * </ul>
	 * This string is not used to populate the column EVENT_ID in XGREPOS; those
	 * values are set individually for each transaction in the Batch Event,
	 * based on the type of the imported copybook.
	 */
	public static final String EVENT_ID = "B.CSV";

	/**
	 * Initiate the import process. Three distinct steps need to be successfully
	 * completed in order to accomplish this:
	 * <ol>
	 * <li>The serialized import data is temporarily saved, so that it can be
	 * later restored and used to produce a copy of each import file, augmented
	 * with status/error messages.</li>
	 * <li>The import data formated as series of copy objects is written into
	 * XGREPOS table</li>
	 * <li>Instructions are issued to ServiceManager to start the import process
	 * </li>
	 * </ol>
	 * 
	 * @param param
	 *        User session-specific run-time information.
	 * 
	 * @param importData
	 *        The list of copy objects containing all of the imported data.
	 * 
	 * @param importInput
	 *        Parsed csv data in serialized format. This data needs to be
	 *        persisted until the user looks at import results. Multiple
	 *        occurrences of <em>importInput</em> may be supplied to this
	 *        method. This paramter is optional; if omitted, no data will be
	 *        persisted.
	 * 
	 * @return Key information used to uniquely identify the invoked Batch
	 *         Event.
	 * 
	 * @exception BusinessException
	 */
	@ServiceMetaData(eventType = "UPDATE")
	public BatchId submitImportEvent(ServiceParam param, List<BatchInputItem> importData, Serializable... importInput)
		throws BusinessException;

	/**
	 * Retrieve and return persisted serialized input data.
	 * 
	 * @param param
	 *        User session-specific run-time information.
	 * 
	 * @param batchId
	 *        Key information used to uniquely identify the invoked Batch Event.
	 * 
	 * @return The import data, which needed to be persisted. The data is
	 *         returned as an array, with each element corresponding to an
	 *         occurrence of the vararg parameter <em>importInput</em> in the
	 *         method
	 *         <em>persistImportInput(ServiceParam param, Serializable... importInput).</em>
	 * 
	 * @exception BusinessException
	 */
	@ServiceMetaData(eventType = "INQUIRY")
	public Serializable[] getPersistedImportInput(ServiceParam param, BatchId batchId)
		throws BusinessException;
}
