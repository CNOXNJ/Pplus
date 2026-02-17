package com.csc.fsg.life.biz.service.mq;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

import com.csc.fsg.life.biz.bo.CommArea;
import com.csc.fsg.life.biz.bo.XgErrorArea;
import com.csc.fsg.life.biz.bo.XgErrorAreaErrorArray;
import com.csc.fsg.life.biz.copyobject.CopyObject;
import com.csc.fsg.life.biz.copyobject.CopyObjectException;
import com.csc.fsg.life.biz.copyobject.XgCommAreaCopyObject;
import com.csc.fsg.life.biz.copyobject.XgErrorAreaCopyObject;
import com.csc.fsg.life.biz.exception.BusinessMessage;
import com.csc.fsg.life.biz.meta.MetaDataHelper;
import com.csc.fsg.life.biz.service.BasicErrorMessageManager;
import com.csc.fsg.life.biz.service.BusinessServiceException;
import com.csc.fsg.life.biz.service.ErrorMessageManager;
import com.csc.fsg.life.biz.service.ServiceHistoryItem;
import com.csc.fsg.life.biz.service.ServiceManager;
import com.csc.fsg.life.biz.service.ServiceManagerException;
import com.csc.fsg.life.biz.service.ServiceManagerInput;
import com.csc.fsg.life.biz.service.ServiceManagerResult;
import com.csc.fsg.life.biz.service.ServiceParam;
import com.csc.fsg.life.common.Constants;
import com.csc.fsg.life.common.util.NetworkUtils;
import com.csc.fsg.life.context.UserContext;
import com.csc.fsg.life.dbutils.UniqueNumberGenerator;

/**
 * The Class MQServiceManager.
 */
public class MQServiceManager extends ServiceManager {

	/*
	 * (non-Javadoc)
	 * 
	 * @see
	 * com.csc.fsg.life.biz.service.ServiceManager#invoke(com.csc.fsg.life.biz
	 * .service.ServiceManagerInput)
	 */
	public ServiceManagerResult invoke(ServiceManagerInput input)
			throws ServiceManagerException, BusinessServiceException {

		// generated key must not exceed 20chars, IP can be up to
		// 12 digits, so random number can not exceed 8 digits (99999999 is the
		// max number)
		String messageKey = UniqueNumberGenerator.getUniqueNumber(NetworkUtils
				.getIpAddressNoDots(), 99999999);

		// verify the input objects
		List<Object> inputObjects = input.getInputObjects();
		if (inputObjects == null || inputObjects.size() == 0) {
			log.error("No input objects specified");
			throw new ServiceManagerException("No input objects specified");
		}

		// build the XGREPOS records based on the given inputs
		List<MQDataModel> inputRecords = buildInputRecords(messageKey, input);

		// write input records to XGREPOS and send the message to host system
		return processEvent(messageKey, input, inputRecords);
	}

	/*
	 * (non-Javadoc)
	 * 
	 * @see
	 * com.csc.fsg.life.biz.service.ServiceManager#processEvent(java.lang.String
	 * , com.csc.fsg.life.biz.service.ServiceManagerInput, java.util.List)
	 */
	@Override
	public ServiceManagerResult processEvent(String messageKey,
			ServiceManagerInput input, List inputRecords)
			throws ServiceManagerException, BusinessServiceException {

		ServiceParam param = input.getServiceParam();
		UserContext userContext = param.getUserContext();

		log.info("Invoking event: " + input.getEventId() + " (Message Key: "
				+ messageKey + ", Error Override: "
				+ param.getErrorOverrideInd() + ", Realtime: "
				+ param.getRealtimeInd() + ")");
		// verify the input objects
		System.out.println(" MessageKey: " + messageKey);

		int highestSequence = 0;

		Iterator inputItt = inputRecords.iterator();
		while (inputItt.hasNext()) {
			MQDataModel model = (MQDataModel) inputItt.next();
			int seq = model.getSequenceNo().intValue();
			if (seq > highestSequence)
				highestSequence = seq;
		}

		byte[] recordArea = MQModelHelper.getByteStream(inputRecords);

		// build the input communication area
		XgCommAreaCopyObject commAreaInput = (XgCommAreaCopyObject) buildCommArea(
				messageKey, input, param, highestSequence);

		// create history item
		ServiceHistoryItem historyItem = new ServiceHistoryItem();
		historyItem.setRealtimeInd(param.getRealtimeInd());
		historyItem.setErrorOverrideInd(param.getErrorOverrideInd());
		historyItem.setMessageKey(messageKey);
		historyItem.setEventId(input.getEventId());
		historyItem.setEventName(input.getEventName());
		historyItem.setTrxCode(param.getTrxCode());
		if (inputRecords != null)
			historyItem.setNumberOfInputObjects(inputRecords.size());
		userContext.addHistoryItem(historyItem);

		long startT = System.currentTimeMillis();

		CommArea commArea = null;
		long eventDuration = -1;
		List<MQDataModel> resultObjects = null;

		try {
			byte[] toSend = joinByteArrays(commAreaInput.toBytes(), recordArea);
			byte[] responseStream = null;

			try {
				//String jmsQKey = param.getJmsQueueKey();
				// TODO add jmsQKey field and getters/setter to ServiceParam class
				String jmsQKey = Constants.EMPTY_STRING;
				MQReposMessageHandler mh = new MQReposMessageHandler(jmsQKey);
				responseStream = mh.handle(toSend);

			} catch (Exception e) {
				e.printStackTrace();
				throw new ServiceManagerException(e.getMessage());
			}

			long endT = System.currentTimeMillis();
			eventDuration = endT - startT;

			byte[] commAreaBytes = new byte[400];
			System.arraycopy(responseStream, 0, commAreaBytes, 0,
					commAreaBytes.length);
			commArea = new XgCommAreaCopyObject(userContext, commAreaBytes);

			byte[] recordBytes = new byte[responseStream.length - 400];
			System.arraycopy(responseStream, 400, recordBytes, 0,
					recordBytes.length);
			resultObjects = MQModelHelper.getRecords(recordBytes);

		} catch (CopyObjectException e1) {
			throw new ServiceManagerException(e1.getMessage());
		} catch (Exception e1) {
			e1.printStackTrace();
			throw new ServiceManagerException(e1.getMessage());
		}

		// prepare the result object and evaluate status
		ServiceManagerResult result = new ServiceManagerResult();
		String status = commArea.getReturnstatus();

		historyItem.setStatus(status);

		System.out.println("CICS XML return status:" + status);
		boolean warnings = checkWarnings(resultObjects);
		System.out.println("CICS returned results with errors ? " + warnings);
		// if status is ok, get the returned objects if available
		if (status.equals(CommArea.COMM_SUCCESS)) {

			log.debug("Event processed successfully");

			// build the return objects
			List<Object> returnObjects = buildReturnObjects(resultObjects,
					userContext);
			if (returnObjects != null)
				historyItem.setNumberOfOutputObjects(returnObjects.size());
			result.setReturnObjects(returnObjects);

		} else if (status.equals(CommArea.COMM_ERRORS) && warnings) {
			// Success with errors
			// build the return objects
			List<Object> returnObjects = buildReturnObjects(resultObjects,
					userContext);
			if (returnObjects != null)
				historyItem.setNumberOfOutputObjects(returnObjects.size());
			result.setReturnObjects(returnObjects);

			// build the return messages
			setReturnMessages(result, messageKey,
					input, userContext, historyItem, resultObjects);
			
		} else if (status.equals(CommArea.COMM_ERRORS)) {
			// hard errors
			List<MQDataModel> errorModels = resultObjects;
			boolean isMultiTrxRequest = (inputRecords.size() > 1);
			handleErrors(result, messageKey, input, userContext, historyItem, param
					.getTrxCode4(), isMultiTrxRequest, errorModels);

		} else if (status.equals(CommArea.COMM_FAILURE)) {
			handleFailure(historyItem, commArea);
		} else {
			// Service Manager returned invalid status
			String errorMsg = "Service Manager returned an invalid status of: "
					+ status;
			log.error(errorMsg);
			historyItem.addError("", errorMsg);
			throw new ServiceManagerException(errorMsg);
		}

		return result;
	}

	/**
	 * Check warnings.
	 * 
	 * @param results the results
	 * 
	 * @return true, if check warnings
	 */
	private boolean checkWarnings(List<MQDataModel> results) {
		Iterator<MQDataModel> resultsItt = results.iterator();
		boolean warnings = false;
		while (resultsItt.hasNext()) {
			MQDataModel nextResult = resultsItt.next();

			String statusCode = nextResult.getStatusCode().trim();
			String copybookName = nextResult.getCopybookName().trim();
			if (statusCode.equals("YE") && copybookName.equals("CXGERREC")) {
				warnings = true;
				break;
			}
		}
		return warnings;
	}

	/**
	 * Builds the return messages.
	 * 
	 * @param messageKey the message key
	 * @param input the input
	 * @param userContext the user context
	 * @param historyItem the history item
	 * @param errorModels the error models
	 * 
	 * @return the list< business message>
	 * 
	 * @throws ServiceManagerException the service manager exception
	 */
	private void setReturnMessages(ServiceManagerResult smResult, String messageKey,
			ServiceManagerInput input, UserContext userContext,
			ServiceHistoryItem historyItem, List<MQDataModel> errorModels)
			throws ServiceManagerException {
		// fetch the message records and build return messages in the result
		// object
		List<BusinessMessage> messages = new ArrayList<BusinessMessage>();
		// List errorModels = fetchErrorRecords(input, messageKey);
		Iterator<MQDataModel> errorModelsItt = errorModels.iterator();
		while (errorModelsItt.hasNext()) {
			MQDataModel errorModel = errorModelsItt.next();

			try {
				XgErrorArea errorArea = new XgErrorAreaCopyObject(userContext,
						errorModel.getEventImage());
				smResult.addStatusRecord(errorArea);

				log.debug("Transaction "
						+ errorArea.getTrxIdentification().trim()
						+ " returned " + errorArea.getNumberOfErrorsReturned()
						+ " message(s)");

				// build the error message manager
				ErrorMessageManager errorMessageManager = userContext
						.getErrorMessageManager();
				if (errorMessageManager == null)
					errorMessageManager = new BasicErrorMessageManager();
				errorMessageManager.initErrors(errorArea, userContext);

				// loop over errors ...
				Iterator<CopyObject> errorAreaItt = errorArea
						.getXgErrorAreaErrorArray().iterator();
				while (errorAreaItt.hasNext()) {
					XgErrorAreaErrorArray error = (XgErrorAreaErrorArray) errorAreaItt
							.next();
					String longMsg = errorMessageManager
							.buildErrorMessage(error.getErrorCode());
					String msg = error.getErrorCode() + " - " + longMsg;
					log.debug(" Message: " + msg);

					// add error to service history
					historyItem.addError(error.getErrorCode(), longMsg);

					// add a message to the exception for this error
					messages.add(new BusinessMessage(error.getErrorCode(),
							longMsg, null));
				}

			} catch (CopyObjectException e) {
				log.error("Could not instantiate message area", e);
				throw new ServiceManagerException(e);
			}
		}
		smResult.setReturnMessages(messages);
	}

	/**
	 * Handle a Service Manager status of "ERR" by getting error records from
	 * XGREPOS and building an exception.
	 * 
	 * @param messageKey the message key
	 * @param input the input
	 * @param userContext the user context
	 * @param historyItem the history item
	 * @param initialTrxCode the initial trx code
	 * @param isMultiTrxRequest the is multi trx request
	 * @param errorModels the error models
	 * 
	 * @throws ServiceManagerException the service manager exception
	 * @throws BusinessServiceException the business service exception
	 */
	protected void handleErrors(ServiceManagerResult smResult, String messageKey, ServiceManagerInput input,
			UserContext userContext, ServiceHistoryItem historyItem,
			String initialTrxCode, boolean isMultiTrxRequest,
			List<MQDataModel> errorModels) throws ServiceManagerException,
			BusinessServiceException {

		// Service Manager returned errors
		BusinessServiceException bsException = new BusinessServiceException();

		Iterator<MQDataModel> errorModelsItt = errorModels.iterator();
		while (errorModelsItt.hasNext()) {
			MQDataModel errorModel = errorModelsItt.next();

			try {
				XgErrorArea errorArea = new XgErrorAreaCopyObject(userContext,
						errorModel.getEventImage());
				smResult.addStatusRecord(errorArea);

				log.error("Transaction "
						+ errorArea.getTrxIdentification().trim()
						+ " returned " + errorArea.getNumberOfErrorsReturned()
						+ " error(s)");

				// build the error message manager
				ErrorMessageManager errorMessageManager = userContext
						.getErrorMessageManager();
				if (errorMessageManager == null)
					errorMessageManager = new BasicErrorMessageManager();
				errorMessageManager.initErrors(errorArea, userContext);

				// build trx code information
				String errorTrxCode = null;
				boolean isFromInitialTrx = true;
				if (errorArea.getTrxIdentification().length() > 0) {
					errorTrxCode = errorArea.getTrxIdentification();
					if (isMultiTrxRequest && initialTrxCode != null)
						isFromInitialTrx = errorTrxCode.equals(initialTrxCode
								.trim());
				}

				// loop over errors ...
				Iterator<CopyObject> errorAreaItt = errorArea
						.getXgErrorAreaErrorArray().iterator();
				while (errorAreaItt.hasNext()) {
					XgErrorAreaErrorArray error = (XgErrorAreaErrorArray) errorAreaItt
							.next();
					String errorCode = error.getErrorCode();
					String longErrorMsg = errorMessageManager
							.buildErrorMessage(errorCode);

					StringBuffer buf = new StringBuffer();
					if (errorTrxCode != null) {
						buf.append(errorTrxCode);
						buf.append(":");
					}

					buf.append(errorCode);
					buf.append(" - ");
					buf.append(longErrorMsg);
					String errorMsg = buf.toString();
					log.error(" Error: " + errorMsg);

					// add error to service history
					historyItem.addError(errorCode, longErrorMsg);

					// map error to field by looking for field at the given
					// displacement
					int errorSeqNo = errorModel.getSequenceNo().intValue();
					List<Object> inputObjects = input.getInputObjects();
					CopyObject objectInError = (CopyObject) inputObjects
							.get(errorSeqNo - 1);
					String errorFieldId = MetaDataHelper.getAttributeForOffset(
							objectInError.getClass(), error
									.getErrorFieldDisplacement().intValue(), 0);
					log.debug("Field in error: " + errorFieldId);

					// add a message to the exception for this error
					BusinessMessage message = new BusinessMessage(errorTrxCode,
							isFromInitialTrx, errorCode, longErrorMsg,
							errorFieldId);
					bsException.addMessage(message);
				}
			} catch (CopyObjectException e) {
				log.error("Could not instantiate error area", e);
				throw new ServiceManagerException(e);
			}
		}

		bsException.setServiceManagerResult(smResult);
		// throw the exception back to caller
		throw bsException;
	}

	/*
	 * (non-Javadoc)
	 * 
	 * @see
	 * com.csc.fsg.life.biz.service.ServiceManager#buildInputRecords(java.lang
	 * .String, com.csc.fsg.life.biz.service.ServiceManagerInput)
	 */
	protected List buildInputRecords(String messageKey,
			ServiceManagerInput input) throws ServiceManagerException {

		ServiceParam param = input.getServiceParam();
		UserContext userContext = param.getUserContext();
		List<MQDataModel> inputRecords = new ArrayList<MQDataModel>();

		try {
			int sequence = 0;

			Iterator<Object> inputItt = input.getInputObjects().iterator();

			while (inputItt.hasNext()) {
				CopyObject obj = (CopyObject) inputItt.next();
				byte[] eventImage = obj.toBytes();

				int imageLength = eventImage.length;
				sequence++;

				// check to see if we need to break up(wrap) the event image
				if (imageLength > maxImageSize) {
					int byteIndex = 0;
					int subsequence = 0;
					String status = "";

					// loop until there are no more bytes
					while (imageLength > 0) {

						// build new byte array
						byte[] tempBytes;

						// if we are wrapping, set second position of status to
						// "W"
						if (imageLength > maxImageSize) {
							status = " W";
							tempBytes = new byte[maxImageSize];
						} else {
							status = "";
							tempBytes = new byte[imageLength];
						}

						// copy the appropriate bytes into new byte array
						System.arraycopy(eventImage, byteIndex, tempBytes, 0,
								tempBytes.length);
						byteIndex += tempBytes.length;

						// create XGREPOS model
						MQDataModel model = new MQDataModel();
						model.setMessageKey(messageKey);
						model.setSystemId(getSystemId());
						model.setEventId(input.getEventId());
						model.setOperation(OPERATION_ADD);
						model.setSequenceNo(sequence + "");
						model.setCopybookName(obj.getCopybookName());
						model.setEventImage(tempBytes);
						model.setSubSeqNo((subsequence++) + "");
						model.setMapId(0 + "");
						model.setStatusCode(status);
						model
								.setUserId(userContext.getUserId12()
										.toUpperCase());
						model.setTrxCode(param.getTrxCode4());
						inputRecords.add(model);
						imageLength -= tempBytes.length;
					}
				} else {
					// no wrapping needed, just build one record
					MQDataModel model = new MQDataModel();
					model.setMessageKey(messageKey);
					model.setSystemId(getSystemId());
					model.setEventId(input.getEventId());
					model.setOperation(OPERATION_ADD);
					model.setSequenceNo(sequence + "");
					model.setCopybookName(obj.getCopybookName());
					model.setEventImage(eventImage);
					model.setSubSeqNo(0 + "");
					model.setMapId(0 + "");
					model.setStatusCode("");
					model.setUserId(userContext.getUserId12().toUpperCase());
					model.setTrxCode(param.getTrxCode4());
					inputRecords.add(model);
				}

			}
		} catch (CopyObjectException e) {
			log.error("Error populating XGREPOS model", e);
			throw new ServiceManagerException(e);
		}

		return inputRecords;
	}

	/*
	 * (non-Javadoc)
	 * 
	 * @see
	 * com.csc.fsg.life.biz.service.ServiceManager#buildReturnObjects(java.util
	 * .List, com.csc.fsg.life.context.UserContext)
	 */
	public List<Object> buildReturnObjects(List results, UserContext userContext)
			throws ServiceManagerException {
		List<Object> returnObjects = new ArrayList<Object>();

		byte temp[] = new byte[0];

		Iterator resultsItt = results.iterator();
		while (resultsItt.hasNext()) {
			MQDataModel nextResult = (MQDataModel) resultsItt.next();

			// if (nextResult.getStatusCode().trim().equals("Y") ||
			// nextResult.getStatusCode().trim().equals("YE"))
			if (nextResult.getStatusCode().trim().equals("Y")) {
				continue;
			}

			// check for any wrapped records that need to be merged
			String statusCode = nextResult.getStatusCode();
			String secondByte = statusCode.length() <= 1 ? "" : statusCode
					.substring(1, 2);
			boolean wrappedCopybook = secondByte.equalsIgnoreCase("W");

			byte[] thisArray = nextResult.getEventImage();

			if (temp.length == 0)
				temp = thisArray;
			else
				temp = joinByteArrays(temp, thisArray);

			if (!wrappedCopybook) {

				// use the copybook name to lookup the corresponding CopyObject
				// to instantiate
				String copybookName = nextResult.getCopybookName();
				CopyObject copyObj = getCopyObject(copybookName, userContext,
						temp);

				// make sure we have a copy object
				if (copyObj == null) {
					log.error("Copy object for copybook " + copybookName
							+ " is null");
					throw new ServiceManagerException(
							"Could not instantiate copy object for copybook "
									+ copybookName);
				}

				// add newly instantiated CopyObject to result
				log.debug("Adding return object for copybook " + copybookName);
				returnObjects.add(copyObj);

				// initialize byte array
				temp = new byte[0];
			}
		}
		return returnObjects;
	}
}