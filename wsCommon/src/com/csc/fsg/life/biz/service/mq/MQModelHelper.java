package com.csc.fsg.life.biz.service.mq;

import java.util.ArrayList;
import java.util.List;

/**
 * The Class MQModelHelper.
 */
public class MQModelHelper {

	/** The Constant RECORD_LENGTH. */
	static final int RECORD_LENGTH = MQDataModel.RECORD_LENGTH;

	/**
	 * Gets the byte stream.
	 * 
	 * @param records the records
	 * 
	 * @return the byte stream
	 */
	public static byte[] getByteStream(List<MQDataModel> records) {

		byte[] stream = null;

		for (MQDataModel model : records) {

			stream = joinByteArrays(stream, model.toBytes());
		}
		return stream;
	}

	/**
	 * Gets the records.
	 * 
	 * @param byteStream the byte stream
	 * 
	 * @return the records
	 * 
	 * @throws Exception the exception
	 */
	public static List<MQDataModel> getRecords(byte[] byteStream)
			throws Exception {

		int streamLen = byteStream.length;
		if ((streamLen % RECORD_LENGTH) != 0)
			throw new Exception("The byte length is inconsisent");

		List<MQDataModel> list = new ArrayList<MQDataModel>();
		int noOfRecords = (streamLen / RECORD_LENGTH);
		for (int i = 0; i < noOfRecords; i++) {

			byte[] recordBytes = getBytesRange(byteStream, i);
			MQDataModel model = new MQDataModel(recordBytes);
			if ((model.getCopybookName() != null)
					&& (model.getCopybookName().trim().length() > 0))
				list.add(model);
		}
		return list;
	}

	/**
	 * Gets the bytes range.
	 * 
	 * @param byteStream the byte stream
	 * @param recordNumber the record number
	 * 
	 * @return the bytes range
	 */
	private static byte[] getBytesRange(byte[] byteStream, int recordNumber) {

		byte[] toSend = new byte[RECORD_LENGTH];

		int startByte = (recordNumber * RECORD_LENGTH);
		int endByte = startByte + RECORD_LENGTH;

		int b = 0;
		for (int i = startByte; i < endByte; i++)
			toSend[b++] = byteStream[i];

		return toSend;
	}

	/**
	 * Join byte arrays.
	 * 
	 * @param first the first
	 * @param second the second
	 * 
	 * @return the byte[]
	 */
	public static byte[] joinByteArrays(byte[] first, byte[] second) {
		if (first == null && second != null)
			return second;

		byte[] temp = new byte[first.length + second.length];
		int i = 0;
		for (; i < first.length; i++) {
			temp[i] = first[i];
		}
		for (int j = 0; j < second.length; i++, j++) {
			temp[i] = second[j];
		}
		return temp;
	}
}
