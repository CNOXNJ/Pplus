package com.csc.fsg.life.biz.service.mq;

/**
 * The Class MQDataModel.
 */
public class MQDataModel {

	/** The Constant SYSTEMID_LEN. */
	private static final int SYSTEMID_LEN = 5;
	
	/** The Constant EVENTID_LEN. */
	private static final int EVENTID_LEN = 5;
	
	/** The Constant MESSAGEKEY_LEN. */
	private static final int MESSAGEKEY_LEN = 20;
	
	/** The Constant OPERATION_LEN. */
	private static final int OPERATION_LEN = 1;
	
	/** The Constant SEQNO_LEN. */
	private static final int SEQNO_LEN = 2;
	
	/** The Constant SUB_SEQNO_LEN. */
	private static final int SUB_SEQNO_LEN = 2;
	
	/** The Constant MAPID_LEN. */
	private static final int MAPID_LEN = 4;
	
	/** The Constant COPYBOOK_NAME_LEN. */
	private static final int COPYBOOK_NAME_LEN = 8;
	
	/** The Constant STATUS_CODE_LEN. */
	private static final int STATUS_CODE_LEN = 2;
	
	/** The Constant USER_ID_LEN. */
	private static final int USER_ID_LEN = 12;
	
	/** The Constant TRXCODE_LEN. */
	private static final int TRXCODE_LEN = 4;
	
	/** The Constant TIMESTAMP_LEN. */
	private static final int TIMESTAMP_LEN = 12;
	
	/** The Constant EVENT_IMAGE_LEN. */
	private static final int EVENT_IMAGE_LEN = 32000;

	/** The Constant RECORD_LENGTH. */
	public static final int RECORD_LENGTH = SYSTEMID_LEN + EVENTID_LEN
			+ MESSAGEKEY_LEN + OPERATION_LEN + SEQNO_LEN + SUB_SEQNO_LEN
			+ MAPID_LEN + COPYBOOK_NAME_LEN + STATUS_CODE_LEN + USER_ID_LEN
			+ TRXCODE_LEN + TIMESTAMP_LEN + EVENT_IMAGE_LEN;

	/** The Constant SYSTEMID_POS. */
	private static final int SYSTEMID_POS = 0;
	
	/** The Constant EVENTID_POS. */
	private static final int EVENTID_POS = SYSTEMID_LEN + SYSTEMID_POS;
	
	/** The Constant MESSAGEKEY_POS. */
	private static final int MESSAGEKEY_POS = EVENTID_LEN + EVENTID_POS;
	
	/** The Constant OPERATION_POS. */
	private static final int OPERATION_POS = MESSAGEKEY_LEN + MESSAGEKEY_POS;
	
	/** The Constant SEQNO_POS. */
	private static final int SEQNO_POS = OPERATION_LEN + OPERATION_POS;
	
	/** The Constant SUB_SEQNO_POS. */
	private static final int SUB_SEQNO_POS = SEQNO_LEN + SEQNO_POS;
	
	/** The Constant MAPID_POS. */
	private static final int MAPID_POS = SUB_SEQNO_LEN + SUB_SEQNO_POS;
	
	/** The Constant COPYBOOK_NAME_POS. */
	private static final int COPYBOOK_NAME_POS = MAPID_LEN + MAPID_POS;
	
	/** The Constant STATUS_CODE_POS. */
	private static final int STATUS_CODE_POS = COPYBOOK_NAME_LEN
			+ COPYBOOK_NAME_POS;
	
	/** The Constant USER_ID_POS. */
	private static final int USER_ID_POS = STATUS_CODE_LEN + STATUS_CODE_POS;
	
	/** The Constant TRXCODE_POS. */
	private static final int TRXCODE_POS = USER_ID_LEN + USER_ID_POS;
	
	/** The Constant TIMESTAMP_POS. */
	private static final int TIMESTAMP_POS = TRXCODE_LEN + TRXCODE_POS;
	
	/** The Constant EVENT_IMAGE_POS. */
	private static final int EVENT_IMAGE_POS = TIMESTAMP_LEN + TIMESTAMP_POS;

	private String systemId;
	private String eventId;
	private String messageKey;
	private String operation;
	private String sequenceNo;
	private String subSeqNo;
	private String mapId;
	private String copybookName;
	private String statusCode;
	private String userId;
	private String trxCode;
	private String timeStamp;
	private byte[] eventImage;
	
	/**
	 * Sets the system id.
	 * 
	 * @param value the new system id
	 */
	public void setSystemId(String value) {
		this.systemId = padSpaces(value, SYSTEMID_LEN);
	}

	/**
	 * Sets the event id.
	 * 
	 * @param value the new event id
	 */
	public void setEventId(String value) {
		this.eventId = padSpaces(value, EVENTID_LEN);
	}

	/**
	 * Sets the message key.
	 * 
	 * @param value the new message key
	 */
	public void setMessageKey(String value) {
		this.messageKey = padSpaces(value, MESSAGEKEY_LEN);
	}

	/**
	 * Sets the operation.
	 * 
	 * @param value the new operation
	 */
	public void setOperation(String value) {
		this.operation = padSpaces(value, OPERATION_LEN);
	}

	/**
	 * Sets the sequence no.
	 * 
	 * @param value the new sequence no
	 */
	public void setSequenceNo(String value) {
		this.sequenceNo = padSpaces(value, SEQNO_LEN);
	}

	/**
	 * Sets the sub seq no.
	 * 
	 * @param value the new sub seq no
	 */
	public void setSubSeqNo(String value) {
		this.subSeqNo = padSpaces(value, SUB_SEQNO_LEN);
	}

	/**
	 * Sets the map id.
	 * 
	 * @param value the new map id
	 */
	public void setMapId(String value) {
		this.mapId = padSpaces(value, MAPID_LEN);
	}

	/**
	 * Sets the copybook name.
	 * 
	 * @param value the new copybook name
	 */
	public void setCopybookName(String value) {
		this.copybookName = padSpaces(value, COPYBOOK_NAME_LEN);
	}

	/**
	 * Sets the status code.
	 * 
	 * @param value the new status code
	 */
	public void setStatusCode(String value) {
		this.statusCode = padSpaces(value, STATUS_CODE_LEN);
	}

	/**
	 * Sets the user id.
	 * 
	 * @param value the new user id
	 */
	public void setUserId(String value) {
		this.userId = padSpaces(value, USER_ID_LEN);
	}

	/**
	 * Sets the trx code.
	 * 
	 * @param value the new trx code
	 */
	public void setTrxCode(String value) {
		this.trxCode = padSpaces(value, TRXCODE_LEN);
	}

	/**
	 * Sets the time stamp.
	 * 
	 * @param value the new time stamp
	 */
	public void setTimeStamp(String value) {
		this.timeStamp = padSpaces(value, TIMESTAMP_LEN);
	}

	/**
	 * Sets the event image.
	 * 
	 * @param value the new event image
	 */
	public void setEventImage(byte[] value) {
		this.eventImage = value;
	}

	/**
	 * Gets the system id.
	 * 
	 * @return the system id
	 */
	public String getSystemId() {
		return this.systemId;
	}

	/**
	 * Gets the event id.
	 * 
	 * @return the event id
	 */
	public String getEventId() {
		return this.eventId;
	}

	/**
	 * Gets the message key.
	 * 
	 * @return the message key
	 */
	public String getMessageKey() {
		return this.messageKey;
	}

	/**
	 * Gets the operation.
	 * 
	 * @return the operation
	 */
	public String getOperation() {
		return this.operation;
	}

	/**
	 * Gets the sequence no.
	 * 
	 * @return the sequence no
	 */
	public Integer getSequenceNo() {
		return Integer.valueOf(this.sequenceNo.trim());
	}

	/**
	 * Gets the sub seq no.
	 * 
	 * @return the sub seq no
	 */
	public Integer getSubSeqNo() {
		return Integer.valueOf(this.subSeqNo);
	}

	/**
	 * Gets the map id.
	 * 
	 * @return the map id
	 */
	public Integer getMapId() {
		return Integer.valueOf(this.mapId);
	}

	/**
	 * Gets the sequence no string.
	 * 
	 * @return the sequence no string
	 */
	public String getSequenceNoString() {
		return this.sequenceNo;
	}

	/**
	 * Gets the sub seq no string.
	 * 
	 * @return the sub seq no string
	 */
	public String getSubSeqNoString() {
		return this.subSeqNo;
	}

	/**
	 * Gets the map id string.
	 * 
	 * @return the map id string
	 */
	public String getMapIdString() {
		return this.mapId;
	}

	/**
	 * Gets the copybook name.
	 * 
	 * @return the copybook name
	 */
	public String getCopybookName() {
		return this.copybookName;
	}

	/**
	 * Gets the status code.
	 * 
	 * @return the status code
	 */
	public String getStatusCode() {
		return this.statusCode;
	}

	/**
	 * Gets the event image.
	 * 
	 * @return the event image
	 */
	public byte[] getEventImage() {
		return this.eventImage;
	}

	/**
	 * Gets the trx code.
	 * 
	 * @return the trx code
	 */
	public String getTrxCode() {
		return trxCode;
	}

	/**
	 * Gets the time stamp.
	 * 
	 * @return the time stamp
	 */
	public String getTimeStamp() {
		return timeStamp;
	}

	/**
	 * Gets the user id.
	 * 
	 * @return the user id
	 */
	public String getUserId() {
		return userId;
	}

	/**
	 * To bytes.
	 * 
	 * @return the byte[]
	 */
	public byte[] toBytes() {

		StringBuffer toSend = new StringBuffer();
		toSend.append(systemId + eventId + messageKey + operation + sequenceNo
				+ subSeqNo + mapId + copybookName + statusCode + userId
				+ trxCode + timeStamp);
		byte[] b1 = toSend.toString().getBytes();

		byte[] temp = new byte[b1.length + getEventImage().length];
		int i = 0;
		for (; i < b1.length; i++) {
			temp[i] = b1[i];
		}
		for (int j = 0; j < getEventImage().length; i++, j++) {
			temp[i] = getEventImage()[j];
		}

		return temp;
	}

	/**
	 * Pad spaces.
	 * 
	 * @param string the string
	 * @param length the length
	 * 
	 * @return the string
	 */
	public String padSpaces(String string, int length) {
		if (string == null)
			string = "";

		StringBuffer sb = new StringBuffer(string);
		for (int i = 0; i < length - string.length(); i++)
			sb.append(" ");

		return sb.toString();
	}

	/**
	 * Instantiates a new mQ data model.
	 */
	public MQDataModel() {
	}

	/**
	 * Instantiates a new mQ data model.
	 * 
	 * @param stream the stream
	 */
	public MQDataModel(byte[] stream) {
		setSystemId(stream);
		setEventId(stream);
		setMessageKey(stream);
		setOperation(stream);
		setSequenceNo(stream);
		setSubSeqNo(stream);
		setMapId(stream);
		setCopybookName(stream);
		setStatusCode(stream);
		setUserId(stream);
		setTrxCode(stream);
		setTimeStamp(stream);
		
		byte[] image = new byte[EVENT_IMAGE_LEN];
		System.arraycopy(stream, EVENT_IMAGE_POS, image, 0, image.length);
		setEventImage(image);
	}

	/**
	 * Sets the system id.
	 * 
	 * @param bytes the new system id
	 */
	private void setSystemId(byte[] bytes) {
		byte[] value = new byte[SYSTEMID_LEN];
		System.arraycopy(bytes, SYSTEMID_POS, value, 0, value.length);
		setSystemId(new String(value));
	}

	/**
	 * Sets the event id.
	 * 
	 * @param bytes the new event id
	 */
	private void setEventId(byte[] bytes) {
		byte[] value = new byte[EVENTID_LEN];
		System.arraycopy(bytes, EVENTID_POS, value, 0, value.length);
		setEventId(new String(value));
	}

	/**
	 * Sets the message key.
	 * 
	 * @param bytes the new message key
	 */
	private void setMessageKey(byte[] bytes) {
		byte[] value = new byte[MESSAGEKEY_LEN];
		System.arraycopy(bytes, MESSAGEKEY_POS, value, 0, value.length);
		setMessageKey(new String(value));
	}

	/**
	 * Sets the operation.
	 * 
	 * @param bytes the new operation
	 */
	private void setOperation(byte[] bytes) {
		byte[] value = new byte[OPERATION_LEN];
		System.arraycopy(bytes, OPERATION_POS, value, 0, value.length);
		setOperation(new String(value));
	}

	/**
	 * Sets the sequence no.
	 * 
	 * @param bytes the new sequence no
	 */
	private void setSequenceNo(byte[] bytes) {
		byte[] value = new byte[SEQNO_LEN];
		System.arraycopy(bytes, SEQNO_POS, value, 0, value.length);
		setSequenceNo(new String(value));
	}

	/**
	 * Sets the sub seq no.
	 * 
	 * @param bytes the new sub seq no
	 */
	private void setSubSeqNo(byte[] bytes) {
		byte[] value = new byte[SUB_SEQNO_LEN];
		System.arraycopy(bytes, SUB_SEQNO_POS, value, 0, value.length);
		setSubSeqNo(new String(value));
	}

	/**
	 * Sets the map id.
	 * 
	 * @param bytes the new map id
	 */
	private void setMapId(byte[] bytes) {
		byte[] value = new byte[MAPID_LEN];
		System.arraycopy(bytes, MAPID_POS, value, 0, value.length);
		setMapId(new String(value));
	}

	/**
	 * Sets the copybook name.
	 * 
	 * @param bytes the new copybook name
	 */
	private void setCopybookName(byte[] bytes) {
		byte[] value = new byte[COPYBOOK_NAME_LEN];
		System.arraycopy(bytes, COPYBOOK_NAME_POS, value, 0, value.length);
		setCopybookName(new String(value));
	}

	/**
	 * Sets the status code.
	 * 
	 * @param bytes the new status code
	 */
	private void setStatusCode(byte[] bytes) {
		byte[] value = new byte[STATUS_CODE_LEN];
		System.arraycopy(bytes, STATUS_CODE_POS, value, 0, value.length);
		setStatusCode(new String(value));
	}

	/**
	 * Sets the user id.
	 * 
	 * @param bytes the new user id
	 */
	private void setUserId(byte[] bytes) {
		byte[] value = new byte[USER_ID_LEN];
		System.arraycopy(bytes, USER_ID_POS, value, 0, value.length);
		setUserId(new String(value));
	}

	/**
	 * Sets the trx code.
	 * 
	 * @param bytes the new trx code
	 */
	private void setTrxCode(byte[] bytes) {
		byte[] value = new byte[TRXCODE_LEN];
		System.arraycopy(bytes, TRXCODE_POS, value, 0, value.length);
		setTrxCode(new String(value));
	}
	
	/**
	 * Sets the time stamp.
	 * 
	 * @param bytes the new time stamp
	 */
	private void setTimeStamp(byte[] bytes) {
		byte[] value = new byte[TIMESTAMP_LEN];
		System.arraycopy(bytes, TIMESTAMP_POS, value, 0, value.length);
		setTrxCode(new String(value));
	}
}