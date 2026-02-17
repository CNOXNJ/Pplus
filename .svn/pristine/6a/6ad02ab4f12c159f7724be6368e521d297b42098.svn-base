package com.csc.fsg.life.avm.arch.bo;

import java.util.*;
import java.sql.Timestamp;


public class AvprojModelImpl implements AvprojModel
{

	private String projectId;
	private String projectDesc;
	private String applKey;
	private String statusInd;
	private String lstChangedBy;
	private Date lstChangeDate;
	private Timestamp timeStamp;

	public AvprojModelImpl()
	{
	}

	public AvprojModelImpl(AvprojModel model)
	{
		projectId = model.getProjectId();
		projectDesc = model.getProjectDesc();
		applKey = model.getApplKey();
		statusInd = model.getStatusInd();
		lstChangedBy = model.getLstChangedBy();
		lstChangeDate = model.getLstChangeDate();
		timeStamp = model.getTimeStamp();
	}

	/**
	 *	@param String
	 */
	public void setProjectId(String value)
	{
		this.projectId = value;
	}

	/**
	 *	@return String
	 */
	public String getProjectId()
	{
		return this.projectId;
	}	
	
	/**
	 *	@param String
	 */
	public void setProjectDesc(String value)
	{
		this.projectDesc = value;
	}

	/**
	 *	@return String
	 */
	public String getProjectDesc()
	{
		return this.projectDesc;
	}	
	
	/**
	 *	@param String
	 */
	public void setApplKey(String value)
	{
		this.applKey = value;
	}

	/**
	 *	@return String
	 */
	public String getApplKey()
	{
		return this.applKey;
	}	
	
	/**
	 *	@param String
	 */
	public void setStatusInd(String value)
	{
		this.statusInd = value;
	}

	/**
	 *	@return String
	 */
	public String getStatusInd()
	{
		return this.statusInd;
	}	
	
	/**
	 *	@param String
	 */
	public void setLstChangedBy(String value)
	{
		this.lstChangedBy = value;
	}

	/**
	 *	@return String
	 */
	public String getLstChangedBy()
	{
		return this.lstChangedBy;
	}	
	
	/**
	 *	@param Date
	 */
	public void setLstChangeDate(Date value)
	{
		this.lstChangeDate = value;
	}

	/**
	 *	@return Date
	 */
	public Date getLstChangeDate()
	{
		return this.lstChangeDate;
	}	
	
	/**
	 *	@param Timestamp
	 */
	public void setTimeStamp(Timestamp value)
	{
		this.timeStamp = value;
	}

	/**
	 *	@return Timestamp
	 */
	public Timestamp getTimeStamp()
	{
		return this.timeStamp;
	}	
	

	/**
	   Dumps model class to a string.
    **/
    public String toString()
    {
        StringBuffer buf = new StringBuffer();
		buf.append("\nprojectId: ");
        buf.append(projectId);
		buf.append("\nprojectDesc: ");
        buf.append(projectDesc);
		buf.append("\napplKey: ");
        buf.append(applKey);
		buf.append("\nstatusInd: ");
        buf.append(statusInd);
		buf.append("\nlstChangedBy: ");
        buf.append(lstChangedBy);
		buf.append("\nlstChangeDate: ");
        buf.append(lstChangeDate);
		buf.append("\ntimeStamp: ");
        buf.append(timeStamp);
        return buf.toString();
    }
}
