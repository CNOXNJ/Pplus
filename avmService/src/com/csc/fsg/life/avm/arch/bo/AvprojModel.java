package com.csc.fsg.life.avm.arch.bo;

import com.csc.fsg.life.biz.meta.*;
import java.sql.*;
import java.util.Date;


public interface AvprojModel
{

	/**
	 * @param String
	 */
	public void setProjectId(String value);

	/**
	 * @return String
	 */
	public String getProjectId();

	/**
	 * @param String
	 */
	public void setProjectDesc(String value);

	/**
	 * @return String
	 */
	public String getProjectDesc();

	/**
	 * @param String
	 */
	public void setApplKey(String value);

	/**
	 * @return String
	 */
	public String getApplKey();

	/**
	 * @param String
	 */
	public void setStatusInd(String value);

	/**
	 * Get the value of statusInd
	 * 
	 */
	@MetaData (size=1, required=true, avref="ProjectStatus")
	public String getStatusInd();

	/**
	 * @param String
	 */
	public void setLstChangedBy(String value);

	/**
	 * @return String
	 */
	public String getLstChangedBy();

	/**
	 * @param Date
	 */
	public void setLstChangeDate(Date value);

	/**
	 * @return Date
	 */
	public Date getLstChangeDate();

	/**
	 * @param Timestamp
	 */
	public void setTimeStamp(Timestamp value);

	/**
	 * @return Timestamp
	 */
	public Timestamp getTimeStamp();

}
