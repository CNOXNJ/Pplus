package com.csc.fsg.life.avm.arch.bo;

import com.csc.fsg.life.biz.meta.*;
import java.util.*;
import java.sql.Timestamp;
import java.sql.Time;

import com.csc.fsg.life.context.UserContextAware;


/**'
   Data transfer interface that represents data in the AVRNG table.
**/
public interface AvrngModel 
	extends UserContextAware{

	/**
	 *  Sets a new value to the fieldKey property.  
	 *  @param value New value for fieldKey property.
	 *  @see #getFieldKey
	 */
	public void setFieldKey(String value);
	
	/**
	 *  Returns the current value of the fieldKey property.
     *
     *
	 *  @return The value of the fieldKey property.
	 *  @see #setFieldKey
	 */
	@MetaData (size=25)
	public String getFieldKey();
	
	/**
	 *  Sets a new value to the allrngKey property.  
	 *  @param value New value for allrngKey property.
	 *  @see #getAllrngKey
	 */
	public void setAllrngKey(String value);
	
	/**
	 *  Returns the current value of the allrngKey property.
     *
     *
	 *  @return The value of the allrngKey property.
	 *  @see #setAllrngKey
	 */
	@MetaData (size=25)
	public String getAllrngKey();
	
	/**
	 *  Sets a new value to the minValue property.  
	 *  @param value New value for minValue property.
	 *  @see #getMinValue
	 */
	public void setMinValue(Double value);
	
	/**
	 *  Returns the current value of the minValue property.
     *
     *
	 *  @return The value of the minValue property.
	 *  @see #setMinValue
	 */
	@MetaData (size=27, scale=12)
	public Double getMinValue();
	
	/**
	 *  Sets a new value to the maxValue property.  
	 *  @param value New value for maxValue property.
	 *  @see #getMaxValue
	 */
	public void setMaxValue(Double value);
	
	/**
	 *  Returns the current value of the maxValue property.
     *
     *
	 *  @return The value of the maxValue property.
	 *  @see #setMaxValue
	 */
	@MetaData (size=27, scale=12)
	public Double getMaxValue();
	
	/**
	 *  Sets a new value to the allrngProject property.  
	 *  @param value New value for allrngProject property.
	 *  @see #getAllrngProject
	 */
	public void setAllrngProject(String value);
	
	/**
	 *  Returns the current value of the allrngProject property.
     *
     *
	 *  @return The value of the allrngProject property.
	 *  @see #setAllrngProject
	 */
	@MetaData (size=15)
	public String getAllrngProject();
	
	/**
	 *  Sets a new value to the allrngStatus property.  
	 *  @param value New value for allrngStatus property.
	 *  @see #getAllrngStatus
	 */
	public void setAllrngStatus(String value);
	
	/**
	 *  Returns the current value of the allrngStatus property.
     *
     *
	 *  @return The value of the allrngStatus property.
	 *  @see #setAllrngStatus
	 */
	@MetaData (size=1)
	public String getAllrngStatus();
	
	/**
	 *  Sets a new value to the lstChangedBy property.  
	 *  @param value New value for lstChangedBy property.
	 *  @see #getLstChangedBy
	 */
	public void setLstChangedBy(String value);
	
	/**
	 *  Returns the current value of the lstChangedBy property.
     *
     *
	 *  @return The value of the lstChangedBy property.
	 *  @see #setLstChangedBy
	 */
	@MetaData (size=10)
	public String getLstChangedBy();
	
	/**
	 *  Sets a new value to the lstChangeDate property.  
	 *  @param value New value for lstChangeDate property.
	 *  @see #getLstChangeDate
	 */
	public void setLstChangeDate(Date value);
	
	/**
	 *  Returns the current value of the lstChangeDate property.
	 *  @return The value of the lstChangeDate property.
	 *  @see #setLstChangeDate
	 */
	public Date getLstChangeDate();
	
	/**
	 *  Sets a new value to the timeStamp property.  
	 *  @param value New value for timeStamp property.
	 *  @see #getTimeStamp
	 */
	public void setTimeStamp(Timestamp value);
	
	/**
	 *  Returns the current value of the timeStamp property.
     *
     *
	 *  @return The value of the timeStamp property.
	 *  @see #setTimeStamp
	 */
	@MetaData (size=26)
	public Timestamp getTimeStamp();
	
	/**
	 *  Sets a new value to the cacheind property.  
	 *  @param value New value for cacheind property.
	 *  @see #getCacheind
	 */
	public void setCacheind(Integer value);
	
	/**
	 *  Returns the current value of the cacheind property.
     *
     *
	 *  @return The value of the cacheind property.
	 *  @see #setCacheind
	 */
	@MetaData (size=20)
	public Integer getCacheind();
	
    /**
     * If this object has an initialState, then it was retrieved from
     * a datasource, as opposed to instantiated as a new object.
     */
    public boolean isReadFromDB();
    
    /**
     * Returns true if the state of the object has been changed since
     * its original state was created.
     */
    public boolean hasChanged();
}
