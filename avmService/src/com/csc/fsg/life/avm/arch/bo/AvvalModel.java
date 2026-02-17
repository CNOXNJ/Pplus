package com.csc.fsg.life.avm.arch.bo;

import com.csc.fsg.life.biz.meta.*;
import java.util.*;
import java.sql.Timestamp;
import java.sql.Time;

import com.csc.fsg.life.context.UserContextAware;


/**'
   Data transfer interface that represents data in the AVVAL table.
**/
public interface AvvalModel extends UserContextAware {

    public static String SPACE_VALUE = "_____SpaceValue";
    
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
	 *  Sets a new value to the allvalKey property.  
	 *  @param value New value for allvalKey property.
	 *  @see #getAllvalKey
	 */
	public void setAllvalKey(String value);
	
	/**
	 *  Returns the current value of the allvalKey property.
     *
     *
	 *  @return The value of the allvalKey property.
	 *  @see #setAllvalKey
	 */
	@MetaData (size=25)
	public String getAllvalKey();
	
	/**
	 *  Sets a new value to the coreValue property.  
	 *  @param value New value for coreValue property.
	 *  @see #getCoreValue
	 */
	public void setCoreValue(String value);
	
	/**
	 *  Returns the current value of the coreValue property.
     *
     *
	 *  @return The value of the coreValue property.
	 *  @see #setCoreValue
	 */
	@MetaData (size=25)
	public String getCoreValue();
	
	/**
	 *  Sets a new value to the displayValue property.  
	 *  @param value New value for displayValue property.
	 *  @see #getDisplayValue
	 */
	public void setDisplayValue(String value);
	
	/**
	 *  Returns the current value of the displayValue property.
     *
     *
	 *  @return The value of the displayValue property.
	 *  @see #setDisplayValue
	 */
	@MetaData (size=128)
	public String getDisplayValue();
	
	/**
	 *  Sets a new value to the allvalProject property.  
	 *  @param value New value for allvalProject property.
	 *  @see #getAllvalProject
	 */
	public void setAllvalProject(String value);
	
	/**
	 *  Returns the current value of the allvalProject property.
     *
     *
	 *  @return The value of the allvalProject property.
	 *  @see #setAllvalProject
	 */
	@MetaData (size=15)
	public String getAllvalProject();
	
	/**
	 *  Sets a new value to the allvalStatus property.  
	 *  @param value New value for allvalStatus property.
	 *  @see #getAllvalStatus
	 */
	public void setAllvalStatus(String value);
	
	/**
	 *  Returns the current value of the allvalStatus property.
     *
     *
	 *  @return The value of the allvalStatus property.
	 *  @see #setAllvalStatus
	 */
	@MetaData (size=1, required=true, avref="FieldStatus")
	public String getAllvalStatus();
	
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
