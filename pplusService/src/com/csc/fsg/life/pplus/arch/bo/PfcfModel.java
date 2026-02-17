package com.csc.fsg.life.pplus.arch.bo;

import java.sql.Timestamp;
import java.util.Date;

import com.csc.fsg.life.biz.meta.MetaData;
import com.csc.fsg.life.context.UserContextAware;


/**'
   Data transfer interface that represents data in the PFCF table.
**/
public interface PfcfModel 
	extends UserContextAware{

	/**
	 *  Sets a new value to the companyCd property.  
	 *  @param value New value for companyCd property.
	 *  @see #getCompanyCd
	 */
	public void setCompanyCd(String value);
	
	/**
	 *  Returns the current value of the companyCd property.
	 *  @return The value of the companyCd property.
	 *  @see #setCompanyCd
	 */
	@MetaData (size=3)	
	public String getCompanyCd();
	
	/**
	 *  Sets a new value to the freqCd property.  
	 *  @param value New value for freqCd property.
	 *  @see #getFreqCd
	 */
	public void setFreqCd(String value);
	
	/**
	 *  Returns the current value of the freqCd property.
	 *  @return The value of the freqCd property.
	 *  @see #setFreqCd
	 */
	@MetaData (size=2)	
	public String getFreqCd();
	
	/**
	 *  Sets a new value to the freqCategory property.  
	 *  @param value New value for freqCategory property.
	 *  @see #getFreqCategory
	 */
	public void setFreqCategory(String value);
	
	/**
	 *  Returns the current value of the freqCategory property.
	 *  @return The value of the freqCategory property.
	 *  @see #setFreqCategory
	 */
	@MetaData (size=1)	
	public String getFreqCategory();
	
	/**
	 *  Sets a new value to the freqValue property.  
	 *  @param value New value for freqValue property.
	 *  @see #getFreqValue
	 */
	public void setFreqValue(String value);
	
	/**
	 *  Returns the current value of the freqValue property.
	 *  @return The value of the freqValue property.
	 *  @see #setFreqValue
	 */
	@MetaData (size=2)	
	public String getFreqValue();
	
	/**
	 *  Sets a new value to the freqDayRange property.  
	 *  @param value New value for freqDayRange property.
	 *  @see #getFreqDayRange
	 */
	public void setFreqDayRange(Integer value);
	
	/**
	 *  Returns the current value of the freqDayRange property.
	 *  @return The value of the freqDayRange property.
	 *  @see #setFreqDayRange
	 */
	@MetaData (size=4)	
	public Integer getFreqDayRange();
	
	/**
	 *  Sets a new value to the electedDt1 property.  
	 *  @param value New value for electedDt1 property.
	 *  @see #getElectedDt1
	 */
	public void setElectedDt1(Integer value);
	
	/**
	 *  Returns the current value of the electedDt1 property.
	 *  @return The value of the electedDt1 property.
	 *  @see #setElectedDt1
	 */
	@MetaData (size=4)	
	public Integer getElectedDt1();
	
	/**
	 *  Sets a new value to the electedDt2 property.  
	 *  @param value New value for electedDt2 property.
	 *  @see #getElectedDt2
	 */
	public void setElectedDt2(Integer value);
	
	/**
	 *  Returns the current value of the electedDt2 property.
	 *  @return The value of the electedDt2 property.
	 *  @see #setElectedDt2
	 */
	@MetaData (size=4)	
	public Integer getElectedDt2();
	
	/**
	 *  Sets a new value to the electedDt3 property.  
	 *  @param value New value for electedDt3 property.
	 *  @see #getElectedDt3
	 */
	public void setElectedDt3(Integer value);
	
	/**
	 *  Returns the current value of the electedDt3 property.
	 *  @return The value of the electedDt3 property.
	 *  @see #setElectedDt3
	 */
	@MetaData (size=4)	
	public Integer getElectedDt3();
	
	/**
	 *  Sets a new value to the electedDt4 property.  
	 *  @param value New value for electedDt4 property.
	 *  @see #getElectedDt4
	 */
	public void setElectedDt4(Integer value);
	
	/**
	 *  Returns the current value of the electedDt4 property.
	 *  @return The value of the electedDt4 property.
	 *  @see #setElectedDt4
	 */
	@MetaData (size=4)	
	public Integer getElectedDt4();
	
	/**
	 *  Sets a new value to the electedDt5 property.  
	 *  @param value New value for electedDt5 property.
	 *  @see #getElectedDt5
	 */
	public void setElectedDt5(Integer value);
	
	/**
	 *  Returns the current value of the electedDt5 property.
	 *  @return The value of the electedDt5 property.
	 *  @see #setElectedDt5
	 */
	@MetaData (size=4)	
	public Integer getElectedDt5();
	
	/**
	 *  Sets a new value to the nextPayDtR property.  
	 *  @param value New value for nextPayDtR property.
	 *  @see #getNextPayDtR
	 */
	public void setNextPayDtR(Date value);
	
	/**
	 *  Returns the current value of the nextPayDtR property.
	 *  @return The value of the nextPayDtR property.
	 *  @see #setNextPayDtR
	 */
	public Date getNextPayDtR();
	
	/**
	 *  Sets a new value to the useCounter property.  
	 *  @param value New value for useCounter property.
	 *  @see #getUseCounter
	 */
	public void setUseCounter(Integer value);
	
	/**
	 *  Returns the current value of the useCounter property.
	 *  @return The value of the useCounter property.
	 *  @see #setUseCounter
	 */
	@MetaData (size=6)	
	public Integer getUseCounter();
	
	/**
	 *  Sets a new value to the thisMakes50Byte property.  
	 *  @param value New value for thisMakes50Byte property.
	 *  @see #getThisMakes50Byte
	 */
	public void setThisMakes50Byte(String value);
	
	/**
	 *  Returns the current value of the thisMakes50Byte property.
	 *  @return The value of the thisMakes50Byte property.
	 *  @see #setThisMakes50Byte
	 */
	@MetaData (size=20)	
	public String getThisMakes50Byte();
	
	/**
	 *  Sets a new value to the timeStamp property.  
	 *  @param value New value for timeStamp property.
	 *  @see #getTimeStamp
	 */
	public void setTimeStamp(Timestamp value);
	
	/**
	 *  Returns the current value of the timeStamp property.
	 *  @return The value of the timeStamp property.
	 *  @see #setTimeStamp
	 */
	@MetaData (size=26)	
	public Timestamp getTimeStamp();
	

}
