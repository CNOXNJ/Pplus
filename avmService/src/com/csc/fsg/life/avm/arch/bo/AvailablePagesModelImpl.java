package com.csc.fsg.life.avm.arch.bo;

import java.sql.Timestamp;
import java.util.Date;

import com.csc.fsg.life.biz.bo.BaseBusinessObject;

/**
 * Wrapper model object used for the join between AVPAGE and AVAPPL.
 */
public class AvailablePagesModelImpl extends BaseBusinessObject implements AvailablePagesModel {

	private String pageKey;
	private String pageId;
	private String pageDesc;
	private String applKey;
	private String lstChangedBy;
	private Date lstChangeDate;
	private Timestamp timeStamp;
	private String applId;
	private String applDesc;

	/* (non-Javadoc)
	 * @see com.csc.fsg.life.avm.arch.bo.AvailablePagesModel#setPageKey(java.lang.String)
	 */
	public void setPageKey(String value) {
		this.pageKey = value;
	}

	/* (non-Javadoc)
	 * @see com.csc.fsg.life.avm.arch.bo.AvailablePagesModel#getPageKey()
	 */
	public String getPageKey() {
		return this.pageKey;
	}

	/* (non-Javadoc)
	 * @see com.csc.fsg.life.avm.arch.bo.AvailablePagesModel#setPageId(java.lang.String)
	 */
	public void setPageId(String value) {
		this.pageId = value;
	}

	/* (non-Javadoc)
	 * @see com.csc.fsg.life.avm.arch.bo.AvailablePagesModel#getPageId()
	 */
	public String getPageId() {
		return this.pageId;
	}

	/* (non-Javadoc)
	 * @see com.csc.fsg.life.avm.arch.bo.AvailablePagesModel#setPageDesc(java.lang.String)
	 */
	public void setPageDesc(String value) {
		this.pageDesc = value;
	}

	/* (non-Javadoc)
	 * @see com.csc.fsg.life.avm.arch.bo.AvailablePagesModel#getPageDesc()
	 */
	public String getPageDesc() {
		return this.pageDesc;
	}

	/* (non-Javadoc)
	 * @see com.csc.fsg.life.avm.arch.bo.AvailablePagesModel#setApplKey(java.lang.String)
	 */
	public void setApplKey(String value) {
		this.applKey = value;
	}

	/* (non-Javadoc)
	 * @see com.csc.fsg.life.avm.arch.bo.AvailablePagesModel#getApplKey()
	 */
	public String getApplKey() {
		return this.applKey;
	}

	/* (non-Javadoc)
	 * @see com.csc.fsg.life.avm.arch.bo.AvailablePagesModel#setLstChangedBy(java.lang.String)
	 */
	public void setLstChangedBy(String value) {
		this.lstChangedBy = value;
	}

	/* (non-Javadoc)
	 * @see com.csc.fsg.life.avm.arch.bo.AvailablePagesModel#getLstChangedBy()
	 */
	public String getLstChangedBy() {
		return this.lstChangedBy;
	}

	/* (non-Javadoc)
	 * @see com.csc.fsg.life.avm.arch.bo.AvailablePagesModel#setLstChangeDate(java.util.Date)
	 */
	public void setLstChangeDate(Date value) {
		this.lstChangeDate = value;
	}

	/* (non-Javadoc)
	 * @see com.csc.fsg.life.avm.arch.bo.AvailablePagesModel#getLstChangeDate()
	 */
	public Date getLstChangeDate() {
		return this.lstChangeDate;
	}

	/* (non-Javadoc)
	 * @see com.csc.fsg.life.avm.arch.bo.AvailablePagesModel#setTimeStamp(java.sql.Timestamp)
	 */
	public void setTimeStamp(Timestamp value) {
		this.timeStamp = value;
	}

	/* (non-Javadoc)
	 * @see com.csc.fsg.life.avm.arch.bo.AvailablePagesModel#getTimeStamp()
	 */
	public Timestamp getTimeStamp() {
		return this.timeStamp;
	}

	/**
	 * Dumps model class to a string.
	 */
	public String toString() {
		StringBuffer buf = new StringBuffer();
		buf.append("\npageKey: ");
		buf.append(pageKey);
		buf.append("\npageId: ");
		buf.append(pageId);
		buf.append("\npageDesc: ");
		buf.append(pageDesc);
		buf.append("\napplKey: ");
		buf.append(applKey);
		buf.append("\napplId: ");
		buf.append(applId);
		buf.append("\napplDesc: ");
		buf.append(applDesc);
		buf.append("\nlstChangedBy: ");
		buf.append(lstChangedBy);
		buf.append("\nlstChangeDate: ");
		buf.append(lstChangeDate);
		buf.append("\ntimeStamp: ");
		buf.append(timeStamp);
		return buf.toString();
	}

	/* (non-Javadoc)
	 * @see com.csc.fsg.life.avm.arch.bo.AvailablePagesModel#getApplDesc()
	 */
	public String getApplDesc() {
		return applDesc;
	}

	/* (non-Javadoc)
	 * @see com.csc.fsg.life.avm.arch.bo.AvailablePagesModel#setApplDesc(java.lang.String)
	 */
	public void setApplDesc(String applDesc) {
		this.applDesc = applDesc;
	}

	/* (non-Javadoc)
	 * @see com.csc.fsg.life.avm.arch.bo.AvailablePagesModel#getApplId()
	 */
	public String getApplId() {
		return applId;
	}

	/* (non-Javadoc)
	 * @see com.csc.fsg.life.avm.arch.bo.AvailablePagesModel#setApplId(java.lang.String)
	 */
	public void setApplId(String applId) {
		this.applId = applId;
	}
}