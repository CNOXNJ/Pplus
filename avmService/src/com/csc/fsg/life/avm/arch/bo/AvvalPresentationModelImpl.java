package com.csc.fsg.life.avm.arch.bo;

import java.sql.Timestamp;
import java.util.Date;

import com.csc.fsg.life.biz.bo.BaseBusinessObject;

public class AvvalPresentationModelImpl extends BaseBusinessObject implements AvvalPresentationModel {
	
    private AvvalModel avvalModel = null;
	private boolean defaultInd = false;

	/* (non-Javadoc)
	 * @see com.csc.fsg.life.avm.arch.bo.AvvalPresentationModel#isDefaultInd()
	 */
	public boolean isDefaultInd() {
		return defaultInd;
	}

	/* (non-Javadoc)
	 * @see com.csc.fsg.life.avm.arch.bo.AvvalPresentationModel#setDefaultInd(boolean)
	 */
	public void setDefaultInd(boolean defaultInd) {
		this.defaultInd = defaultInd;
	}

    public String getAllvalKey()
    {
        return avvalModel.getAllvalKey();
    }

    public String getAllvalProject()
    {
        return avvalModel.getAllvalProject();
    }

    public String getAllvalStatus()
    {
        return avvalModel.getAllvalStatus();
    }

    public Integer getCacheind()
    {
        return avvalModel.getCacheind();
    }

    public String getCoreValue()
    {
        return avvalModel.getCoreValue();
    }

    public String getDisplayValue()
    {
        return avvalModel.getDisplayValue();
    }

    public String getFieldKey()
    {
        return avvalModel.getFieldKey();
    }

    public Date getLstChangeDate()
    {
        return avvalModel.getLstChangeDate();
    }

    public String getLstChangedBy()
    {
        return avvalModel.getLstChangedBy();
    }

    public Timestamp getTimeStamp()
    {
        return avvalModel.getTimeStamp();
    }

    public void setAllvalKey(String value)
    {
        avvalModel.setAllvalKey(value);
    }

    public void setAllvalProject(String value)
    {
        avvalModel.setAllvalProject(value);
    }

    public void setAllvalStatus(String value)
    {
        avvalModel.setAllvalStatus(value);
    }

    public void setCacheind(Integer value)
    {
        avvalModel.setCacheind(value);
    }

    public void setCoreValue(String value)
    {
        avvalModel.setCoreValue(value);
    }

    public void setDisplayValue(String value)
    {
        avvalModel.setDisplayValue(value);
    }

    public void setFieldKey(String value)
    {
        avvalModel.setFieldKey(value);
    }

    public void setLstChangeDate(Date value)
    {
        avvalModel.setLstChangeDate(value);
    }

    public void setLstChangedBy(String value)
    {
        avvalModel.setLstChangedBy(value);
    }

    public void setTimeStamp(Timestamp value)
    {
        avvalModel.setTimeStamp(value);
    }

    public AvvalModel getAvvalModel()
    {
        return avvalModel;
    }

    public void setAvvalModel(AvvalModel avvalModel)
    {
        this.avvalModel = avvalModel;
    }
}