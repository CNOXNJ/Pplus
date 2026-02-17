package com.csc.fsg.life.pplus.arch.bo;

import com.csc.fsg.life.biz.bo.*;
import com.csc.fsg.life.context.*;

/**
 * Data transfer class that represents data in the XGBATCH_TEMP table.
 */
public class XgbatchTempModelImpl
	extends BaseBusinessObject
	implements XgbatchTempModel
{
	private static final long serialVersionUID = 995857382439542094L;

	private String messageKey;
	private Integer sequenceNo;
	private byte[] dataArea;

	/**
	 * Creates a new XgbatchTempModelImpl object.
	 */
	public XgbatchTempModelImpl()
	{
	}

	/**
	 * Creates this object and initializes all fields and sub-objects with
	 * default values. In addition, initializes the user context.
	 * 
	 * @param userContext
	 *        the user context.
	 * @throws BusinessObjectException
	 *         If there is an initialization problem.
	 */
	@Override
	public void init(UserContext userContext)
		throws BusinessObjectException
	{
		if (isInitialized())
			return;

		setUserContext(userContext);

		// Initialize all fields to their default values from AVM.
	}

	/**
	 * Creates a new XgbatchTempModelImpl object as a clone of the specified
	 * model.
	 * 
	 * @param model
	 *        the model object to copy.
	 */
	public XgbatchTempModelImpl(XgbatchTempModel model)
	{
		messageKey = model.getMessageKey();
		sequenceNo = model.getSequenceNo();
		dataArea = model.getDataArea();
	}

	/**
	 * Sets a new value to the messageKey property.
	 * 
	 * @param value
	 *        New value for messageKey property.
	 * @see #getMessageKey
	 */
	public void setMessageKey(String value)
	{
		this.messageKey = value;
	}

	/**
	 * Returns the current value of the messageKey property.
	 * 
	 * @return The value of the messageKey property.
	 * @see #setMessageKey
	 */
	public String getMessageKey()
	{
		return this.messageKey;
	}

	/**
	 * Sets a new value to the sequenceNo property.
	 * 
	 * @param value
	 *        New value for sequenceNo property.
	 * @see #getSequenceNo
	 */
	public void setSequenceNo(Integer value)
	{
		this.sequenceNo = value;
	}

	/**
	 * Returns the current value of the sequenceNo property.
	 * 
	 * @return The value of the sequenceNo property.
	 * @see #setSequenceNo
	 */
	public Integer getSequenceNo()
	{
		return this.sequenceNo;
	}

	/**
	 * Sets a new value to the dataArea property.
	 * 
	 * @param value
	 *        New value for dataArea property.
	 * @see #getDataArea
	 */
	public void setDataArea(byte[] value)
	{
		this.dataArea = value;
	}

	/**
	 * Returns the current value of the dataArea property.
	 * 
	 * @return The value of the dataArea property.
	 * @see #setDataArea
	 */
	public byte[] getDataArea()
	{
		return this.dataArea;
	}

	/**
	 * Dumps model class to a string.
	 */
	@Override
	public String toString()
	{
		StringBuffer buf = new StringBuffer();
		buf.append("\nmessageKey: ");
		buf.append(messageKey);
		buf.append("\nsequenceNo: ");
		buf.append(sequenceNo);
		buf.append("\ndataArea: ");
		buf.append(dataArea);
		return buf.toString();
	}
}
