package com.csc.fsg.life.pplus.arch.bo;

import java.util.Date;

import com.csc.fsg.life.biz.meta.MetaData;
import com.csc.fsg.life.context.UserContextAware;


/**'
   Data transfer interface that represents data in the REG table.
**/
public interface RegModel 
	extends UserContextAware{

	/**
	 *  Sets a new value to the recordKey property.  
	 *  @param value New value for recordKey property.
	 *  @see #getRecordKey
	 */
	public void setRecordKey(String value);
	
	/**
	 *  Returns the current value of the recordKey property.
	 *  @return The value of the recordKey property.
	 *  @see #setRecordKey
	 */
	@MetaData (size=100)	
	public String getRecordKey();
	
	/**
	 *  Sets a new value to the fileMaintTrxCd property.  
	 *  @param value New value for fileMaintTrxCd property.
	 *  @see #getFileMaintTrxCd
	 */
	public void setFileMaintTrxCd(String value);
	
	/**
	 *  Returns the current value of the fileMaintTrxCd property.
	 *  @return The value of the fileMaintTrxCd property.
	 *  @see #setFileMaintTrxCd
	 */
	@MetaData (size=4)	
	public String getFileMaintTrxCd();
	
	/**
	 *  Sets a new value to the logDtR property.  
	 *  @param value New value for logDtR property.
	 *  @see #getLogDtR
	 */
	public void setLogDtR(Date value);
	
	/**
	 *  Returns the current value of the logDtR property.
	 *  @return The value of the logDtR property.
	 *  @see #setLogDtR
	 */
	@MetaData (size=10)	
	public Date getLogDtR();
	
	/**
	 *  Sets a new value to the logTime property.  
	 *  @param value New value for logTime property.
	 *  @see #getLogTime
	 */
	public void setLogTime(Integer value);
	
	/**
	 *  Returns the current value of the logTime property.
	 *  @return The value of the logTime property.
	 *  @see #setLogTime
	 */
	@MetaData (size=10)	
	public Integer getLogTime();
	
	/**
	 *  Sets a new value to the imageInd property.  
	 *  @param value New value for imageInd property.
	 *  @see #getImageInd
	 */
	public void setImageInd(String value);
	
	/**
	 *  Returns the current value of the imageInd property.
	 *  @return The value of the imageInd property.
	 *  @see #setImageInd
	 */
	@MetaData (size=1)	
	public String getImageInd();
	
	/**
	 *  Sets a new value to the originatorCd property.  
	 *  @param value New value for originatorCd property.
	 *  @see #getOriginatorCd
	 */
	public void setOriginatorCd(String value);
	
	/**
	 *  Returns the current value of the originatorCd property.
	 *  @return The value of the originatorCd property.
	 *  @see #setOriginatorCd
	 */
	@MetaData (size=8)	
	public String getOriginatorCd();
	
	/**
	 *  Sets a new value to the termId property.  
	 *  @param value New value for termId property.
	 *  @see #getTermId
	 */
	public void setTermId(String value);
	
	/**
	 *  Returns the current value of the termId property.
	 *  @return The value of the termId property.
	 *  @see #setTermId
	 */
	@MetaData (size=4)	
	public String getTermId();
	
	/**
	 *  Sets a new value to the operId property.  
	 *  @param value New value for operId property.
	 *  @see #getOperId
	 */
	public void setOperId(String value);
	
	/**
	 *  Returns the current value of the operId property.
	 *  @return The value of the operId property.
	 *  @see #setOperId
	 */
	@MetaData (size=3)	
	public String getOperId();
	
	/**
	 *  Sets a new value to the syncFileInd property.  
	 *  @param value New value for syncFileInd property.
	 *  @see #getSyncFileInd
	 */
	public void setSyncFileInd(String value);
	
	/**
	 *  Returns the current value of the syncFileInd property.
	 *  @return The value of the syncFileInd property.
	 *  @see #setSyncFileInd
	 */
	@MetaData (size=1)	
	public String getSyncFileInd();
	
	/**
	 *  Sets a new value to the recordArea property.  
	 *  @param value New value for recordArea property.
	 *  @see #getRecordArea
	 */
	public void setRecordArea(String value);
	
	/**
	 *  Returns the current value of the recordArea property.
	 *  @return The value of the recordArea property.
	 *  @see #setRecordArea
	 */
	@MetaData (size=5400)	
	public String getRecordArea();
	

}
