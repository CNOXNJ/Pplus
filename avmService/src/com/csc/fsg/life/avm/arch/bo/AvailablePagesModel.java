package com.csc.fsg.life.avm.arch.bo;

import com.csc.fsg.life.biz.meta.*;
import java.sql.Timestamp;
import java.util.Date;

public interface AvailablePagesModel {

	/**
	 * Sets a new value to the pageKey property.
	 * 
	 * @param value
	 *            New value for pageKey property.
	 * @see #getPageKey
	 */
	public abstract void setPageKey(String value);

	/**
	 * Returns the current value of the pageKey property.
	 * 
	 * 
	 * @return The value of the pageKey property.
	 * @see #setPageKey
	 */
	@MetaData (size=25)
	public abstract String getPageKey();

	/**
	 * Sets a new value to the pageId property.
	 * 
	 * @param value
	 *            New value for pageId property.
	 * @see #getPageId
	 */
	public abstract void setPageId(String value);

	/**
	 * Returns the current value of the pageId property.
	 * 
	 * 
	 * @return The value of the pageId property.
	 * @see #setPageId
	 */
	@MetaData (size=100)
	public abstract String getPageId();

	/**
	 * Sets a new value to the pageDesc property.
	 * 
	 * @param value
	 *            New value for pageDesc property.
	 * @see #getPageDesc
	 */
	public abstract void setPageDesc(String value);

	/**
	 * Returns the current value of the pageDesc property.
	 * 
	 * 
	 * @return The value of the pageDesc property.
	 * @see #setPageDesc
	 */
	@MetaData (size=70)
	public abstract String getPageDesc();

	/**
	 * Sets a new value to the applKey property.
	 * 
	 * @param value
	 *            New value for applKey property.
	 * @see #getApplKey
	 */
	public abstract void setApplKey(String value);

	/**
	 * Returns the current value of the applKey property.
	 * 
	 * 
	 * @return The value of the applKey property.
	 * @see #setApplKey
	 */
	@MetaData (size=25)
	public abstract String getApplKey();

	/**
	 * Sets a new value to the lstChangedBy property.
	 * 
	 * @param value
	 *            New value for lstChangedBy property.
	 * @see #getLstChangedBy
	 */
	public abstract void setLstChangedBy(String value);

	/**
	 * Returns the current value of the lstChangedBy property.
	 * 
	 * 
	 * @return The value of the lstChangedBy property.
	 * @see #setLstChangedBy
	 */
	@MetaData (size=10)
	public abstract String getLstChangedBy();

	/**
	 * Sets a new value to the lstChangeDate property.
	 * 
	 * @param value
	 *            New value for lstChangeDate property.
	 * @see #getLstChangeDate
	 */
	public abstract void setLstChangeDate(Date value);

	/**
	 * Returns the current value of the lstChangeDate property.
	 * 
	 * @return The value of the lstChangeDate property.
	 * @see #setLstChangeDate
	 */
	public abstract Date getLstChangeDate();

	/**
	 * Sets a new value to the timeStamp property.
	 * 
	 * @param value
	 *            New value for timeStamp property.
	 * @see #getTimeStamp
	 */
	public abstract void setTimeStamp(Timestamp value);

	/**
	 * Returns the current value of the timeStamp property.
	 * 
	 * 
	 * @return The value of the timeStamp property.
	 * @see #setTimeStamp
	 */
	@MetaData (size=26)
	public abstract Timestamp getTimeStamp();

	public abstract String getApplDesc();

	public abstract void setApplDesc(String applDesc);

	public abstract String getApplId();

	public abstract void setApplId(String applId);

}
