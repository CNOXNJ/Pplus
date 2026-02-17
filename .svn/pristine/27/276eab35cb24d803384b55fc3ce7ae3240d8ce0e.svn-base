package com.conseco.limraaml;

import java.util.Date;

import com.csc.fsg.life.biz.bo.BaseBusinessObject;
import com.csc.fsg.life.biz.bo.BusinessObjectException;
import com.csc.fsg.life.context.UserContext;

/**
   Data transfer class that represents data in the LIMRAAML table.
**/
public class LimraAmlModelImpl extends BaseBusinessObject implements LimraAmlModel {
	private static final long serialVersionUID = -4215245656368506719L;

	private String taxAgentId;
	private String courseNumber;
	private Date lastChangeDate;


	public LimraAmlModelImpl() {
	}

    public void init(UserContext userContext) throws BusinessObjectException {
        if (isInitialized())
        	return;

        setUserContext(userContext);
	}

	public LimraAmlModelImpl(LimraAmlModel model) {
		this.taxAgentId = model.getTaxAgentId();
		this.courseNumber = model.getCourseNumber();
		this.lastChangeDate = model.getLastChangeDate();
	}

	/**
	   Dumps model class to a string.
    **/
    public String toString() {
        StringBuffer buf = new StringBuffer();
		buf.append("\ntaxAgentId: ");
        buf.append(this.taxAgentId);
		buf.append("\ncourseNumber: ");
        buf.append(this.courseNumber);
		buf.append("\nlastChangeDate: ");
        buf.append(this.lastChangeDate);
        return buf.toString();
    }

	public void setTaxAgentId(String value) {
		this.taxAgentId = value;
	}
	public String getTaxAgentId() {
		return this.taxAgentId;
	}

	public void setCourseNumber(String value) {
		this.courseNumber = value;
	}
	public String getCourseNumber() {
		return this.courseNumber;
	}

	public void setLastChangeDate(Date value) {
		this.lastChangeDate = value;
	}
	public Date getLastChangeDate() {
		return this.lastChangeDate;
	}
}
