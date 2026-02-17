package com.csc.fsg.life.webapp.pplus.batchevent;

import java.sql.*;

import com.csc.fsg.life.biz.bo.*;
import com.csc.fsg.life.biz.service.*;

/**
 * This class provides a presentation wrapper around an instance of XgreposModel
 * along with associated information.
 */
public class BatchEventsIndexPresentation
{
	private XgreposModel model = null;
	private Double percentComplete = null;

	/**
	 * Constructor.
	 */
	BatchEventsIndexPresentation(XgreposModel model, Double percentComplete)
	{
		this.model = model;
		this.percentComplete = percentComplete;
	}

	/**
	 * @return Current value of the property <em>batchId</em>, constructed based
	 *         on contents of the wrapped model.
	 */
	public BatchId getBatchId()
	{
		return new BatchId(model.getMessageKey());
	}

	/**
	 * @return Current value of the property <em>batchOrigin</em>, constructed
	 *         based on contents of the wrapped model.
	 */
	public String getBatchOrigin()
	{
		return model.getBatchOrigin();
	}

	/**
	 * @return Current value of the property <em>percentComplete</em> of the
	 *         wrapped model.
	 */
	public Double getPercentComplete()
	{
		return percentComplete;
	}

	/**
	 * @return Current value of the property <em>timeStamp</em> of the wrapped
	 *         model.
	 */
	public Timestamp getTimeStamp()
	{
		return model.getTimeStamp();
	}
}