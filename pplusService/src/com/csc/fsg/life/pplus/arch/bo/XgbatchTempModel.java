package com.csc.fsg.life.pplus.arch.bo;

import com.csc.fsg.life.biz.meta.*;
import com.csc.fsg.life.context.*;

/**
 * Data transfer interface that represents data in the XGBATCH_TEMP table.
 */
public interface XgbatchTempModel
	extends UserContextAware
{
	/**
	 * Sets a new value to the messageKey property.
	 * 
	 * @param value
	 *        New value for messageKey property.
	 * @see #getMessageKey
	 */
	public void setMessageKey(String value);

	/**
	 * Returns the current value of the messageKey property.
	 * 
	 * @return The value of the messageKey property.
	 * @see #setMessageKey
	 */
	@MetaData(size = 20)
	public String getMessageKey();

	/**
	 * Sets a new value to the sequenceNo property.
	 * 
	 * @param value
	 *        New value for sequenceNo property.
	 * @see #getSequenceNo
	 */
	public void setSequenceNo(Integer value);

	/**
	 * Returns the current value of the sequenceNo property.
	 * 
	 * @return The value of the sequenceNo property.
	 * @see #setSequenceNo
	 */
	@MetaData(size = 6)
	public Integer getSequenceNo();

	/**
	 * Sets a new value to the dataArea property.
	 * 
	 * @param value
	 *        New value for dataArea property.
	 * @see #getDataArea
	 */
	public void setDataArea(byte[] value);

	/**
	 * Returns the current value of the dataArea property.
	 * 
	 * @return The value of the dataArea property.
	 * @see #setDataArea
	 */
	@MetaData(size = 32000)
	public byte[] getDataArea();
}
