/*
 * Modifications: Technical Enhancement #T0106
 */
package com.csc.fsg.life.xg.ws;

import java.util.*;

import com.csc.fsg.life.biz.bo.*;
import com.csc.fsg.life.biz.service.*;
import com.csc.fsg.life.context.*;
import com.csc.fsg.life.xg.copybook.output.*;
import com.csc.fsg.life.xg.treemodels.copybook.*;

public class CICSServiceManager extends ServiceManager {

	protected List<XgreposModel> buildInputRecords(String messageKey,
			ServiceManagerInput input) throws ServiceManagerException {

		ServiceParam param = input.getServiceParam();
		UserContext userContext = param.getUserContext();

		List<XgreposModel> inputRecords = new ArrayList<XgreposModel>();

		try {
			int sequence = 0;

			Iterator<Object> inputItt = input.getInputObjects().iterator();
			while (inputItt.hasNext()) {
				CopybookData obj = (CopybookData) inputItt.next();
				byte[] eventImage = obj.getByteArray();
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
						System.arraycopy(eventImage, byteIndex, tempBytes, 0, tempBytes.length);
						byteIndex += tempBytes.length;

						// create XGREPOS model
						XgreposModel model = new XgreposModelImpl();
						model.setMessageKey(messageKey);
						model.setSystemId(getSystemId());
						model.setEventId(input.getEventId());
						model.setOperation(OPERATION_ADD);
						model.setSequenceNo(Integer.valueOf(sequence));
						model.setCopybookName(obj.getName());
						model.setEventImage(tempBytes);
						model.setSubSeqNo(Integer.valueOf(subsequence++));
						model.setMapId(Integer.valueOf(0));
						model.setStatusCode(status);
						model.setUserId(userContext.getUserId().toUpperCase());
						model.setTrxCode(param.getTrxCode4());
						inputRecords.add(model);

						// decrement image length
						imageLength -= tempBytes.length;
					}
				} else {
					// no wrapping needed, just build one record
					XgreposModel model = new XgreposModelImpl();
					model.setMessageKey(messageKey);
					model.setSystemId(getSystemId());
					model.setEventId(input.getEventId());
					model.setOperation(OPERATION_ADD);
					model.setSequenceNo(Integer.valueOf(sequence));
					model.setCopybookName(obj.getName());
					model.setEventImage(obj.getByteArray());
					model.setSubSeqNo(Integer.valueOf(0));
					model.setMapId(Integer.valueOf(0));
					model.setStatusCode("");
					model.setUserId(userContext.getUserId().toUpperCase());
					model.setTrxCode(param.getTrxCode4());

					inputRecords.add(model);
				}
			}
		} catch (Exception e) {
			log.error("Error populating XGREPOS model", e);
			throw new ServiceManagerException(e);
		}

		return inputRecords;
	}

	public List<Object> buildReturnObjects(List results, UserContext userContext)
			throws ServiceManagerException {

		List<Object> returnObjects = new ArrayList<Object>();

		byte[] temp = new byte[0];

		Iterator resultsItt = results.iterator();
		int i = 0;
		while (resultsItt.hasNext()) {
			XgreposModel nextResult = (XgreposModel) resultsItt.next();

			// check for any wrapped records that need to be merged
			String statusCode = nextResult.getStatusCode();
			String secondByte = statusCode.length() <= 1 ? "" : statusCode.substring(1, 2);
			boolean wrappedCopybook = secondByte.equalsIgnoreCase("W");

			byte[] thisArray = nextResult.getEventImage();

			if (temp.length == 0)
				temp = thisArray;
			else
				temp = joinByteArrays(temp, thisArray);

			if (!wrappedCopybook) {

				String copybookName = nextResult.getCopybookName();
				CopybookData returnedData = new CopybookData();
				returnedData.setByteArray(temp);
				returnedData.setName(copybookName);
				returnedData.setSequenceNumber(i);

				CopyBook cpBook = new CopyBook();
				cpBook.setName(returnedData.getName());

				log.debug("Adding return object for copybook " + copybookName);
				returnObjects.add(returnedData);

				// initialize byte array
				temp = new byte[0];
				i++;
			}
		}

		return returnObjects;
	}
}
