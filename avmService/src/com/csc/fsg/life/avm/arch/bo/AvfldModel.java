package com.csc.fsg.life.avm.arch.bo;

import com.csc.fsg.life.biz.meta.*;
import java.util.*;
import java.sql.Timestamp;
import java.sql.Time;

import com.csc.fsg.life.context.UserContextAware;


/**'
   Data transfer interface that represents data in the AVFLD table.
**/
public interface AvfldModel 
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
	 *  Sets a new value to the fieldName property.  
	 *  @param value New value for fieldName property.
	 *  @see #getFieldName
	 */
	public void setFieldName(String value);
	
	/**
	 *  Returns the current value of the fieldName property.
     *
     *
	 *  @return The value of the fieldName property.
	 *  @see #setFieldName
	 */
	@MetaData (size=80)
	public String getFieldName();
	
	/**
	 *  Sets a new value to the fieldDesc property.  
	 *  @param value New value for fieldDesc property.
	 *  @see #getFieldDesc
	 */
	public void setFieldDesc(String value);
	
	/**
	 *  Returns the current value of the fieldDesc property.
     *
     *
	 *  @return The value of the fieldDesc property.
	 *  @see #setFieldDesc
	 */
	@MetaData (size=60)
	public String getFieldDesc();
	
	/**
	 *  Sets a new value to the fieldType property.  
	 *  @param value New value for fieldType property.
	 *  @see #getFieldType
	 */
	public void setFieldType(String value);
	
	/**
	 *  Returns the current value of the fieldType property.
     *
     *
	 *  @return The value of the fieldType property.
	 *  @see #setFieldType
	 */
	@MetaData (size=1)
	public String getFieldType();
	
	/**
	 *  Sets the encoded value to the listDefault property.  
	 *  @param value New value for listDefault property.
	 *  @see #getListDefault
	 */
	public void setListDefaultEncoded(String value);
	
    /**
     *  Sets a new value to the listDefault property.  
     *  @param value New value for listDefault property.
     *  @see #getListDefault
     */
    public void setListDefault(String value);
    
	/**
	 *  Returns the current value of the listDefault property.
     *
     *
	 *  @return The value of the listDefault property.
	 *  @see #setListDefault
	 */
	@MetaData (size=25)
	public String getListDefault();
	
    /**
     *  Returns the encoded value of the listDefault property.
     *
     *
     *  @return The value of the listDefault property.
     *  @see #setListDefault
     */
	@MetaData (size=25)
    public String getListDefaultEncoded();
    
	/**
	 *  Sets a new value to the rangeDefault property.  
	 *  @param value New value for rangeDefault property.
	 *  @see #getRangeDefault
	 */
	public void setRangeDefault(Double value);
	
	/**
	 *  Returns the current value of the rangeDefault property.
     *
     *
	 *  @return The value of the rangeDefault property.
	 *  @see #setRangeDefault
	 */
	@MetaData (size=27, scale=12)
	public Double getRangeDefault();
	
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
	

}
