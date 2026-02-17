package com.csc.fsg.life.avm.arch.bo;

import com.csc.fsg.life.biz.meta.*;
import java.sql.Timestamp;
import java.util.Date;

import com.csc.fsg.life.biz.bo.BaseBusinessObject;

/**
 *  Data transfer class that represents data in the AVVAL table.
 */
public class AvvalModelImpl extends BaseBusinessObject implements AvvalModel
{   
    private String fieldKey;
    private String allvalKey;
    private String coreValue;
    private String displayValue;
    private String allvalProject = "";
    private String allvalStatus;
    private String lstChangedBy;
    private Date lstChangeDate;
    private Timestamp timeStamp;
    private Integer cacheind;

    /**
     * Creates a new AvvalModelImpl object.
     */
    public AvvalModelImpl()
    {
    }

    /**
     * Creates a new AvvalModelImpl object as a clone of the specified model.
     * 
     * @param model the model object to copy.
     */
    public AvvalModelImpl(AvvalModel model)
    {
        fieldKey = model.getFieldKey();
        allvalKey = model.getAllvalKey();
        coreValue = model.getCoreValue();
        displayValue = model.getDisplayValue();
        allvalProject = model.getAllvalProject();
        allvalStatus = model.getAllvalStatus();
        lstChangedBy = model.getLstChangedBy();
        lstChangeDate = model.getLstChangeDate();
        timeStamp = model.getTimeStamp();
        cacheind = model.getCacheind();
    }

    /**
     * Sets a new value to the fieldKey property.
     * 
     * @param value New value for fieldKey property.
     * @see #getFieldKey
     */
    public void setFieldKey(String value)
    {
        this.fieldKey = value;
    }

    /**
     * Returns the current value of the fieldKey property.
     * 
     * 
     * @return The value of the fieldKey property.
     * @see #setFieldKey
     */
@MetaData (size=25)
    public String getFieldKey()
    {
        return this.fieldKey;
    }

    /**
     * Sets a new value to the allvalKey property.
     * 
     * @param value New value for allvalKey property.
     * @see #getAllvalKey
     */
    public void setAllvalKey(String value)
    {
        this.allvalKey = value;
    }

    /**
     * Returns the current value of the allvalKey property.
     * 
     * 
     * @return The value of the allvalKey property.
     * @see #setAllvalKey
     */
@MetaData (size=25)
    public String getAllvalKey()
    {
        return this.allvalKey;
    }

    /**
     * Sets a new value to the coreValue property.
     * 
     * @param value New value for coreValue property.
     * @see #getCoreValue
     */
    public void setCoreValueEncoded(String value)
    {
        if (value != null && value.equals(SPACE_VALUE))
            this.coreValue = " ";
        else
            this.coreValue = value;
    }

    /**
     * Returns the current value of the coreValue property.
     * 
     * 
     * @return The value of the coreValue property.
     * @see #setCoreValue
     */
@MetaData (size=25)
    public String getCoreValueEncoded()
    {
        if (coreValue != null && coreValue.trim().length() == 0)
            return SPACE_VALUE;
        
        return this.coreValue;
    }
    
    /**
     * Sets a new value to the coreValue property.
     * 
     * @param value New value for coreValue property.
     * @see #getCoreValue
     */
    public void setCoreValue(String value)
    {
        this.coreValue = value;
    }

    /**
     * Returns the current value of the coreValue property.
     * 
     * 
     * @return The value of the coreValue property.
     * @see #setCoreValue
     */
@MetaData (size=25)
    public String getCoreValue()
    {      
        return this.coreValue;
    }
    
    /**
     * Sets a new value to the displayValue property.
     * 
     * @param value New value for displayValue property.
     * @see #getDisplayValue
     */
    public void setDisplayValue(String value)
    {
        this.displayValue = value;
    }

    /**
     * Returns the current value of the displayValue property.
     * 
     * 
     * @return The value of the displayValue property.
     * @see #setDisplayValue
     */
@MetaData (size=128)
    public String getDisplayValue()
    {
        return this.displayValue;
    }

    /**
     * Sets a new value to the displayValue property.
     * 
     * @param value New value for displayValue property.
     * @see #getDisplayValue
     */
    public void setDisplayValueEncoded(String value)
    {
        if (value != null && value.equals(SPACE_VALUE))
            this.displayValue = " ";
        else
            this.displayValue = value;
    }

    /**
     * Returns the current value of the displayValue property.
     * 
     * 
     * @return The value of the displayValue property.
     * @see #setDisplayValue
     */
@MetaData (size=128)
    public String getDisplayValueEncoded()
    {
        if (displayValue != null && displayValue.trim().length() == 0)
            return SPACE_VALUE;
        
        return this.displayValue;
    }
    
    /**
     * Sets a new value to the allvalProject property.
     * 
     * @param value New value for allvalProject property.
     * @see #getAllvalProject
     */
    public void setAllvalProject(String value)
    {
        this.allvalProject = value;
    }

    /**
     * Returns the current value of the allvalProject property.
     * 
     * 
     * @return The value of the allvalProject property.
     * @see #setAllvalProject
     */
@MetaData (size=15)
    public String getAllvalProject()
    {
        return this.allvalProject;
    }

    /**
     * Sets a new value to the allvalStatus property.
     * 
     * @param value New value for allvalStatus property.
     * @see #getAllvalStatus
     */
    public void setAllvalStatus(String value)
    {
        this.allvalStatus = value;
    }

    /**
     * Returns the current value of the allvalStatus property.
     * 
     * 
     * @return The value of the allvalStatus property.
     * @see #setAllvalStatus
     */
@MetaData (size=1)
    public String getAllvalStatus()
    {
        return this.allvalStatus;
    }

    /**
     * Sets a new value to the lstChangedBy property.
     * 
     * @param value New value for lstChangedBy property.
     * @see #getLstChangedBy
     */
    public void setLstChangedBy(String value)
    {
        this.lstChangedBy = value;
    }

    /**
     * Returns the current value of the lstChangedBy property.
     * 
     * 
     * @return The value of the lstChangedBy property.
     * @see #setLstChangedBy
     */
@MetaData (size=10)
    public String getLstChangedBy()
    {
        return this.lstChangedBy;
    }

    /**
     * Sets a new value to the lstChangeDate property.
     * 
     * @param value New value for lstChangeDate property.
     * @see #getLstChangeDate
     */
    public void setLstChangeDate(Date value)
    {
        this.lstChangeDate = value;
    }

    /**
     * Returns the current value of the lstChangeDate property.
     * 
     * @return The value of the lstChangeDate property.
     * @see #setLstChangeDate
     */
    public Date getLstChangeDate()
    {
        return this.lstChangeDate;
    }

    /**
     * Sets a new value to the timeStamp property.
     * 
     * @param value New value for timeStamp property.
     * @see #getTimeStamp
     */
    public void setTimeStamp(Timestamp value)
    {
        this.timeStamp = value;
    }

    /**
     * Returns the current value of the timeStamp property.
     * 
     * 
     * @return The value of the timeStamp property.
     * @see #setTimeStamp
     */
@MetaData (size=26)
    public Timestamp getTimeStamp()
    {
        return this.timeStamp;
    }

    /**
     * Sets a new value to the cacheind property.
     * 
     * @param value New value for cacheind property.
     * @see #getCacheind
     */
    public void setCacheind(Integer value)
    {
        this.cacheind = value;
    }

    /**
     * Returns the current value of the cacheind property.
     * 
     * 
     * @return The value of the cacheind property.
     * @see #setCacheind
     */
@MetaData (size=20)
    public Integer getCacheind()
    {
        return this.cacheind;
    }

    /**
     * Dumps model class to a string.
     */
    public String toString()
    {
        StringBuffer buf = new StringBuffer();
        buf.append("\nfieldKey: ");
        buf.append(fieldKey);
        buf.append("\nallvalKey: ");
        buf.append(allvalKey);
        buf.append("\ncoreValue: ");
        buf.append(coreValue);
        buf.append("\ndisplayValue: ");
        buf.append(displayValue);
        buf.append("\nallvalProject: ");
        buf.append(allvalProject);
        buf.append("\nallvalStatus: ");
        buf.append(allvalStatus);
        buf.append("\nlstChangedBy: ");
        buf.append(lstChangedBy);
        buf.append("\nlstChangeDate: ");
        buf.append(lstChangeDate);
        buf.append("\ntimeStamp: ");
        buf.append(timeStamp);
        buf.append("\ncacheind: ");
        buf.append(cacheind);
        return buf.toString();
    }
}
