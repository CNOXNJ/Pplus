package com.csc.fsg.life.avm.arch.bo;

import com.csc.fsg.life.biz.meta.*;
import java.sql.*;
import java.util.Date;


public interface AvapenModel
{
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
	public void setEnvrnmntKey(String value);

	/**
	 * @return String
	 */
	public String getEnvrnmntKey();

	/**
	 * @param String
	 */
	public void setDescription(String value);

	/**
	 * @return String
	 */
	public String getDescription();

	/**
	 * @param String
	 */
	public void setSubsystem(String value);

	/**
	 * @return String
	 */
	public String getSubsystem();

	/**
	 * @param String
	 */
	public void setSchema(String value);

	/**
	 * @return String
	 */
	public String getSchema();

	/**
	 * @param String
	 */
	public void setFromPrmtEnvrm(String value);

	/**
	 * @return String
	 */
	public String getFromPrmtEnvrm();

	/**
	 * @param Date
	 */
	public void setFromPrmtDate(Date value);

	/**
	 * @return Date
	 */
	public Date getFromPrmtDate();

	/**
	 * @param Timestamp
	 */
	public void setFromPrmtTimestamp(Timestamp value);

	/**
	 * @return Timestamp
	 */
	public Timestamp getFromPrmtTimestamp();

	/**
	 * @param String
	 */
	public void setFromPrmtBy(String value);

	/**
	 * @return String
	 */
	public String getFromPrmtBy();

	/**
	 * @param String
	 */
	public void setFromPrmtOption(String value);

	/**
	 * @return String
	 * 
	 */
	@MetaData (size=1, scale=0, avref="PromoteOption", forceAvmBase=true)
	public String getFromPrmtOption();

	/**
	 * @param Date
	 */
	public void setFromPrmtChgDate(Date value);

	/**
	 * @return Date
	 */
	public Date getFromPrmtChgDate();

	/**
	 * @param String
	 */
	public void setFromPrmtChgProj(String value);

	/**
	 * @return String
	 */
	public String getFromPrmtChgProj();

	/**
	 * @param String
	 */
	public void setFromExportFile(String value);

	/**
	 * @return String
	 */
	public String getFromExportFile();

	/**
	 * @param String
	 */
	public void setToPrmtEnvrm(String value);

	/**
	 * @return String
	 */
	public String getToPrmtEnvrm();

	/**
	 * @param Date
	 */
	public void setToPrmtDate(Date value);

	/**
	 * @return Date
	 */
	public Date getToPrmtDate();

	/**
	 * @param Timestamp
	 */
	public void setToPrmtTimestamp(Timestamp value);

	/**
	 * @return Timestamp
	 */
	public Timestamp getToPrmtTimestamp();

	/**
	 * @param String
	 */
	public void setToPrmtBy(String value);

	/**
	 * @return String
	 */
	public String getToPrmtBy();

	/**
	 * @param String
	 */
	public void setToPrmtOption(String value);

	/**
	 * @return String
	 * 
	 */
	@MetaData (size=1, scale=0, avref="PromoteOption", forceAvmBase=true)
	public String getToPrmtOption();

	/**
	 * @param Date
	 */
	public void setToPrmtChgDate(Date value);

	/**
	 * @return Date
	 */
	public Date getToPrmtChgDate();

	/**
	 * @param String
	 */
	public void setToPrmtChgProj(String value);

	/**
	 * @return String
	 */
	public String getToPrmtChgProj();

	/**
	 * @param String
	 */
	public void setToExportFile(String value);

	/**
	 * @return String
	 */
	public String getToExportFile();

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
