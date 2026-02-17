package com.csc.fsg.life.biz.bo;

import java.io.*;

import com.csc.fsg.life.biz.copyobject.*;

/* Modifications: ENH988 */

/**
 * Container for data associated with each transaction participating in a Batch
 * Event.
 */
public class BatchInputItem
	implements Serializable
{
	private static final long serialVersionUID = 990847589012391385L;

	private String trxEventId = null;
	private CopyObject copyObject = null;

	/**
	 * Constructor.
	 */
	public BatchInputItem(String trxEventId, CopyObject copyObject)
	{
		this.trxEventId = trxEventId;
		this.copyObject = copyObject;
	}

	/**
	 * @return Current value of the property <em>trxEventId</em>.
	 */
	public String getTrxEventId()
	{
		return trxEventId;
	}

	/**
	 * @return Current value of the property <em>copyObject</em>.
	 */
	public CopyObject getCopyObject()
	{
		return copyObject;
	}
}
