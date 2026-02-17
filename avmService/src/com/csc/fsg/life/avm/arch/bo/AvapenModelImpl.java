package com.csc.fsg.life.avm.arch.bo;

import java.util.*;
import java.sql.Timestamp;


public class AvapenModelImpl implements AvapenModel
{

	private String applKey;
	private String envrnmntKey;
	private String description;
	private String subsystem;
	private String schema;
	private String fromPrmtEnvrm;
	private Date fromPrmtDate;
	private Timestamp fromPrmtTimestamp;
	private String fromPrmtBy;
	private String fromPrmtOption;
	private Date fromPrmtChgDate;
	private String fromPrmtChgProj;
	private String fromExportFile;
	private String toPrmtEnvrm;
	private Date toPrmtDate;
	private Timestamp toPrmtTimestamp;
	private String toPrmtBy;
	private String toPrmtOption;
	private Date toPrmtChgDate;
	private String toPrmtChgProj;
	private String toExportFile;
	private String lstChangedBy;
	private Date lstChangeDate;
	private Timestamp timeStamp;

	public AvapenModelImpl()
	{
	}

	public AvapenModelImpl(AvapenModel model)
	{
		applKey = model.getApplKey();
		envrnmntKey = model.getEnvrnmntKey();
		description = model.getDescription();
		subsystem = model.getSubsystem();
		schema = model.getSchema();
		fromPrmtEnvrm = model.getFromPrmtEnvrm();
		fromPrmtDate = model.getFromPrmtDate();
		fromPrmtTimestamp = model.getFromPrmtTimestamp();
		fromPrmtBy = model.getFromPrmtBy();
		fromPrmtOption = model.getFromPrmtOption();
		fromPrmtChgDate = model.getFromPrmtChgDate();
		fromPrmtChgProj = model.getFromPrmtChgProj();
		fromExportFile = model.getFromExportFile();
		toPrmtEnvrm = model.getToPrmtEnvrm();
		toPrmtDate = model.getToPrmtDate();
		toPrmtTimestamp = model.getToPrmtTimestamp();
		toPrmtBy = model.getToPrmtBy();
		toPrmtOption = model.getToPrmtOption();
		toPrmtChgDate = model.getToPrmtChgDate();
		toPrmtChgProj = model.getToPrmtChgProj();
		toExportFile = model.getToExportFile();
		lstChangedBy = model.getLstChangedBy();
		lstChangeDate = model.getLstChangeDate();
		timeStamp = model.getTimeStamp();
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
	public void setEnvrnmntKey(String value)
	{
		this.envrnmntKey = value;
	}

	/**
	 *	@return String
	 */
	public String getEnvrnmntKey()
	{
		return this.envrnmntKey;
	}	
	
	/**
	 *	@param String
	 */
	public void setDescription(String value)
	{
		this.description = value;
	}

	/**
	 *	@return String
	 */
	public String getDescription()
	{
		return this.description;
	}	
	
	/**
	 *	@param String
	 */
	public void setSubsystem(String value)
	{
		this.subsystem = value;
	}

	/**
	 *	@return String
	 */
	public String getSubsystem()
	{
		return this.subsystem;
	}	
	
	/**
	 *	@param String
	 */
	public void setSchema(String value)
	{
		this.schema = value;
	}

	/**
	 *	@return String
	 */
	public String getSchema()
	{
		return this.schema;
	}	
	
	/**
	 *	@param String
	 */
	public void setFromPrmtEnvrm(String value)
	{
		this.fromPrmtEnvrm = value;
	}

	/**
	 *	@return String
	 */
	public String getFromPrmtEnvrm()
	{
		return this.fromPrmtEnvrm;
	}	
	
	/**
	 *	@param Date
	 */
	public void setFromPrmtDate(Date value)
	{
		this.fromPrmtDate = value;
	}

	/**
	 *	@return Date
	 */
	public Date getFromPrmtDate()
	{
		return this.fromPrmtDate;
	}	
	
	/**
	 *	@param Timestamp
	 */
	public void setFromPrmtTimestamp(Timestamp value)
	{
		this.fromPrmtTimestamp = value;
	}

	/**
	 *	@return Timestamp
	 */
	public Timestamp getFromPrmtTimestamp()
	{
		return this.fromPrmtTimestamp;
	}	
	
	/**
	 *	@param String
	 */
	public void setFromPrmtBy(String value)
	{
		this.fromPrmtBy = value;
	}

	/**
	 *	@return String
	 */
	public String getFromPrmtBy()
	{
		return this.fromPrmtBy;
	}	
	
	/**
	 *	@param String
	 */
	public void setFromPrmtOption(String value)
	{
		this.fromPrmtOption = value;
	}

	/**
	 *	@return String
	 */
	public String getFromPrmtOption()
	{
		return this.fromPrmtOption;
	}	
	
	/**
	 *	@param Date
	 */
	public void setFromPrmtChgDate(Date value)
	{
		this.fromPrmtChgDate = value;
	}

	/**
	 *	@return Date
	 */
	public Date getFromPrmtChgDate()
	{
		return this.fromPrmtChgDate;
	}	
	
	/**
	 *	@param String
	 */
	public void setFromPrmtChgProj(String value)
	{
		this.fromPrmtChgProj = value;
	}

	/**
	 *	@return String
	 */
	public String getFromPrmtChgProj()
	{
		return this.fromPrmtChgProj;
	}	
	
	/**
	 *	@param String
	 */
	public void setFromExportFile(String value)
	{
		this.fromExportFile = value;
	}

	/**
	 *	@return String
	 */
	public String getFromExportFile()
	{
		return this.fromExportFile;
	}	
	
	/**
	 *	@param String
	 */
	public void setToPrmtEnvrm(String value)
	{
		this.toPrmtEnvrm = value;
	}

	/**
	 *	@return String
	 */
	public String getToPrmtEnvrm()
	{
		return this.toPrmtEnvrm;
	}	
	
	/**
	 *	@param Date
	 */
	public void setToPrmtDate(Date value)
	{
		this.toPrmtDate = value;
	}

	/**
	 *	@return Date
	 */
	public Date getToPrmtDate()
	{
		return this.toPrmtDate;
	}	
	
	/**
	 *	@param Timestamp
	 */
	public void setToPrmtTimestamp(Timestamp value)
	{
		this.toPrmtTimestamp = value;
	}

	/**
	 *	@return Timestamp
	 */
	public Timestamp getToPrmtTimestamp()
	{
		return this.toPrmtTimestamp;
	}	
	
	/**
	 *	@param String
	 */
	public void setToPrmtBy(String value)
	{
		this.toPrmtBy = value;
	}

	/**
	 *	@return String
	 */
	public String getToPrmtBy()
	{
		return this.toPrmtBy;
	}	
	
	/**
	 *	@param String
	 */
	public void setToPrmtOption(String value)
	{
		this.toPrmtOption = value;
	}

	/**
	 *	@return String
	 */
	public String getToPrmtOption()
	{
		return this.toPrmtOption;
	}	
	
	/**
	 *	@param Date
	 */
	public void setToPrmtChgDate(Date value)
	{
		this.toPrmtChgDate = value;
	}

	/**
	 *	@return Date
	 */
	public Date getToPrmtChgDate()
	{
		return this.toPrmtChgDate;
	}	
	
	/**
	 *	@param String
	 */
	public void setToPrmtChgProj(String value)
	{
		this.toPrmtChgProj = value;
	}

	/**
	 *	@return String
	 */
	public String getToPrmtChgProj()
	{
		return this.toPrmtChgProj;
	}	
	
	/**
	 *	@param String
	 */
	public void setToExportFile(String value)
	{
		this.toExportFile = value;
	}

	/**
	 *	@return String
	 */
	public String getToExportFile()
	{
		return this.toExportFile;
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
		buf.append("\napplKey: ");
        buf.append(applKey);
		buf.append("\nenvrnmntKey: ");
        buf.append(envrnmntKey);
		buf.append("\ndescription: ");
        buf.append(description);
		buf.append("\nsubsystem: ");
        buf.append(subsystem);
		buf.append("\nschema: ");
        buf.append(schema);
		buf.append("\nfromPrmtEnvrm: ");
        buf.append(fromPrmtEnvrm);
		buf.append("\nfromPrmtDate: ");
        buf.append(fromPrmtDate);
		buf.append("\nfromPrmtTimestamp: ");
        buf.append(fromPrmtTimestamp);
		buf.append("\nfromPrmtBy: ");
        buf.append(fromPrmtBy);
		buf.append("\nfromPrmtOption: ");
        buf.append(fromPrmtOption);
		buf.append("\nfromPrmtChgDate: ");
        buf.append(fromPrmtChgDate);
		buf.append("\nfromPrmtChgProj: ");
        buf.append(fromPrmtChgProj);
		buf.append("\nfromExportFile: ");
        buf.append(fromExportFile);
		buf.append("\ntoPrmtEnvrm: ");
        buf.append(toPrmtEnvrm);
		buf.append("\ntoPrmtDate: ");
        buf.append(toPrmtDate);
		buf.append("\ntoPrmtTimestamp: ");
        buf.append(toPrmtTimestamp);
		buf.append("\ntoPrmtBy: ");
        buf.append(toPrmtBy);
		buf.append("\ntoPrmtOption: ");
        buf.append(toPrmtOption);
		buf.append("\ntoPrmtChgDate: ");
        buf.append(toPrmtChgDate);
		buf.append("\ntoPrmtChgProj: ");
        buf.append(toPrmtChgProj);
		buf.append("\ntoExportFile: ");
        buf.append(toExportFile);
		buf.append("\nlstChangedBy: ");
        buf.append(lstChangedBy);
		buf.append("\nlstChangeDate: ");
        buf.append(lstChangeDate);
		buf.append("\ntimeStamp: ");
        buf.append(timeStamp);
        return buf.toString();
    }
}
