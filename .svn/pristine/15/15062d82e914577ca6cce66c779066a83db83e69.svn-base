package com.csc.fsg.life.pplus.arch.service;

import java.io.*;
import java.util.*;

import org.springframework.dao.*;
import org.springframework.stereotype.Service;

import com.csc.fsg.life.biz.bo.*;
import com.csc.fsg.life.biz.exception.*;
import com.csc.fsg.life.biz.service.*;
import com.csc.fsg.life.pplus.arch.bo.*;
import com.csc.fsg.life.pplus.arch.dao.*;

@Service("csvImportService")
public class CsvImportServiceImpl
	extends BatchEventServiceImpl
	implements CsvImportService
{
	private static final long serialVersionUID = 948756037189357305L;

	private static final int INITIAL_STREAM_BUFFER_LENGTH = 4096;
	private static final int MAX_PERSISTED_CHUNK_LENGTH = 32000;

	/**
	 * Default constructor.
	 */
	public CsvImportServiceImpl()
	{
		eventId = EVENT_ID;
	}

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
	public BatchId submitImportEvent(ServiceParam param, List<BatchInputItem> importData, Serializable... importInput)
		throws BusinessException
	{
		ServiceManagerInput smi = new ServiceManagerInput(param, eventId, this, ServiceManagerInput.EVENT_MODE_ADD);
		smi.setEventName("CsvImportService.submitImportEvent");

		for (int i = 0, n = importData.size(); i < n; i++)
			smi.addInputObject(importData.get(i));

		BatchId batchId = generateBatchId();
		if (importInput.length > 0)
			persistImportInput(param, batchId, importInput);

		smi.setEventId("BATCH");
		smi.setEventBatchOrigin(EVENT_ID);
		invokeBatchEvent(param, smi, batchId);
		return batchId;
	}

	/**
	 * Persist serialized input data, so that it can be later restored and used
	 * to produce a copy of each import file, augmented with status/error
	 * messages.
	 * 
	 * @param param
	 *        User session-specific run-time information.
	 * 
	 * @param batchId
	 *        Key information used to uniquely identify the invoked Batch Event.
	 * 
	 * @param importInput
	 *        The import data, which needs to be persisted until the user looks
	 *        at import results. Multiple occurrences of <em>importInput</em>
	 *        may be supplied to be persisted by this method.
	 * 
	 * @exception BusinessException
	 */
	private void persistImportInput(ServiceParam param, BatchId batchId, Serializable... importInput)
		throws BusinessException
	{
		byte[] bytes = serializeImportInput(importInput);
		List<XgbatchTempModel> xgbatchTempRows = buildXgbatchTempRows(batchId, bytes);

		try
		{
			XgbatchTempDAO dao = new XgbatchTempDAOImpl(param.getUserContext());
			dao.insertXGBATCHTEMP(xgbatchTempRows);
		}
		catch (DataAccessException e)
		{
			e.printStackTrace();
			throw new BusinessServiceException(e.getMostSpecificCause().getMessage());
		}
	}

	/**
	 * Serialize all objects contained by <em>importInput</em>, and return a
	 * byte array containing the serialized contents.
	 * 
	 * @param importInput
	 *        The import data, which needs to be persisted until the user looks
	 *        at import results. Multiple occurrences of <em>importInput</em>
	 *        may be supplied to be persisted by this method.
	 * 
	 * @return Byte array containing serialized contents of
	 *         <em>importInput.</em>
	 */
	private byte[] serializeImportInput(Serializable... importInput)
		throws BusinessException
	{
		ByteArrayOutputStream bytes = new ByteArrayOutputStream(INITIAL_STREAM_BUFFER_LENGTH);

		try
		{
			ObjectOutputStream output = new ObjectOutputStream(bytes);
			output.writeObject(importInput);
			output.close();
		}
		catch (IOException e)
		{
			e.printStackTrace();
			throw new BusinessServiceException(e.getMessage());
		}

		return bytes.toByteArray();
	}

	/**
	 * Construct a list of model objects, each corresponding to row in the table
	 * XGBATCH_TEMP, and representing serialized input data, which needs to be
	 * temporarily persisted.
	 * 
	 * @param batchId
	 *        Key information used to uniquely identify the invoked Batch Event.
	 * 
	 * @param bytes
	 *        Byte array containing serialized contents of objects, which are
	 *        being temporarily persisted.
	 * 
	 * @return List of XGBATCH_TEMP models containing the serialized data.
	 */
	private List<XgbatchTempModel> buildXgbatchTempRows(BatchId batchId, byte[] bytes)
	{
		List<XgbatchTempModel> xgbatchTempRows = new ArrayList<XgbatchTempModel>();
		ByteArrayInputStream dataBytes = new ByteArrayInputStream(bytes);
		int sequenceNbr = 1;
		int readCount = 0;

		while (readCount >= 0)
		{
			byte[] chunk = new byte[MAX_PERSISTED_CHUNK_LENGTH];
			readCount = dataBytes.read(chunk, 0, MAX_PERSISTED_CHUNK_LENGTH);
			if (readCount > 0)
			{
				XgbatchTempModel model = new XgbatchTempModelImpl();
				model.setMessageKey(batchId.getMessageKey());
				model.setSequenceNo(new Integer(sequenceNbr++));
				model.setDataArea(chunk);
				xgbatchTempRows.add(model);
			}
		}

		return xgbatchTempRows;
	}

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
	public Serializable[] getPersistedImportInput(ServiceParam param, BatchId batchId)
		throws BusinessException
	{
		XgbatchTempModel model = new XgbatchTempModelImpl();
		model.setMessageKey(batchId.getMessageKey());
		List<XgbatchTempModel> xgbatchTempRows = null;

		try
		{
			XgbatchTempDAO dao = new XgbatchTempDAOImpl(param.getUserContext());
			xgbatchTempRows = dao.selectListFromXGBATCHTEMP(model);
		}
		catch (DataAccessException e)
		{
			e.printStackTrace();
			throw new BusinessServiceException(e.getMostSpecificCause().getMessage());
		}

		return reconstitutePersistedObjects(xgbatchTempRows);
	}

	/**
	 * Rebuild the original input objects from serialized data retrieved from
	 * the database.
	 * 
	 * @param xgbatchTempRows
	 *        List of row models retrieved from the database, and used as the
	 *        source of input for the process of deserialization.
	 * 
	 * @return Restored objects.
	 * 
	 * @exception BusinessException
	 */
	private Serializable[] reconstitutePersistedObjects(List<XgbatchTempModel> xgbatchTempRows)
		throws BusinessException
	{
		try
		{
			ByteArrayOutputStream bytes = new ByteArrayOutputStream(INITIAL_STREAM_BUFFER_LENGTH);
			for (int i = 0, n = xgbatchTempRows.size(); i < n; i++)
				bytes.write(xgbatchTempRows.get(i).getDataArea());

			ByteArrayInputStream byteStream = new ByteArrayInputStream(bytes.toByteArray());
			ObjectInputStream input = new ObjectInputStream(byteStream);
			Serializable[] importInput = (Serializable[]) input.readObject();
			return importInput;
		}
		catch (IOException e)
		{
			e.printStackTrace();
			throw new BusinessServiceException(e.getMessage());
		}
		catch (ClassNotFoundException e)
		{
			e.printStackTrace();
			throw new BusinessServiceException(e.getMessage());
		}
	}
}
