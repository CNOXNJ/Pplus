package com.csc.fsg.life.pplus.arch.bo;

import java.sql.Timestamp;
import java.util.Date;
import java.util.List;

import com.csc.fsg.life.biz.meta.MetaData;
import com.csc.fsg.life.context.UserContextAware;

/* $#(c)
 * This software contains trade secrets and confidential information,
 * which are proprietary to Computer Sciences Corporation. The use,
 * reproduction, distribution, or disclosure of this software, in whole
 * or in part, without the express written permission of Computer
 * Sciences Corporation is prohibited. This software is also an
 * unpublished work protected under the copyright laws of the United
 * States of America and other countries. If this software becomes
 * published, the following notice shall apply:
 * 
 * Copyright (c) 1994 - 2008 Computer Sciences Corporation,
 * all rights reserved.
 * 
 * This software may be modified only in accordance with the terms of the
 * applicable license agreement.  Any modifications may result in the 
 * voiding of applicable warranties and support services.
 */
public interface AppointmentAuthorization extends UserContextAware {
	
	/**
	 *  Set the value of appointmentAuthorization
	 */
	public void setAppointmentAuthorization(List<AppointmentAuthorization> value);
	
	/**
	 *  Get the value of appointmentAuthorization
	 */
	public List<AppointmentAuthorization> getAppointmentAuthorization();
	/**
	 *  Set the value of stateCode
	 */
	public void setStateCode(String value);
	
	/**
	 *  Get the value of stateCode
	 */
    @MetaData (size=2, required=false, avref="LicenseStateCode")
	public String getStateCode();
	/**
	 *  Set the value of statutoryCompanyCode
	 */
	public void setStatutoryCompanyCode(String value);
	
	/**
	 *  Get the value of statutoryCompanyCode
	 */
    @MetaData (size=2, required=false, avref="StatCompanyCode")
	public String getStatutoryCompanyCode();
	/**
	 *  Set the value of appointmentType
	 */
	public void setAppointmentType(String value);
	
	/**
	 *  Get the value of appointmentType
	 */
    @MetaData (size=2, required=false, avref="LicenseType")
	public String getAppointmentType();
	/**
	 *  Set the value of LOA
	 */
	public void setLOA(String value);
	
	/**
	 *  Get the value of LOA
	 */
    @MetaData (size=2, required=false, avref="Lineofbusiness")
	public String getLOA();
	/**
	 *  Set the value of apptStatus
	 */
	public void setApptStatus(String value);
	
	/**
	 *  Get the value of apptStatus
	 */
    @MetaData (size=2, required=false, avref="LicenseStatus")
	public String getApptStatus();
	/**
	 *  Set the value of apptEffectiveDate
	 */
	public void setApptEffectiveDate(Date value);
	
	/**
	 *  Get the value of apptEffectiveDate
	 */
    @MetaData (size=2, required=false)
	public Date getApptEffectiveDate();
	/**
	 *  Set the value of apptTermDate
	 */
	public void setApptTermDate(Date value);
	
	/**
	 *  Get the value of apptTermDate
	 */
    @MetaData (size=2, required=false)
	public Date getApptTermDate();
	/**
	 *  Set the value of CorporateAgentId
	 */
	public void setCorporateAgentId(String value);
	
	/**
	 *  Get the value of CorporateAgentId
	 */
    @MetaData (size=10, required=false)
	public String getCorporateAgentId();
	/**
	 *  Set the value of apptLastChgOper
	 */
	public void setApptLastChgOper(String value);
	
	/**
	 *  Get the value of apptLastChgOper
	 */
    @MetaData (size=8, required=false)
	public String getApptLastChgOper();
	/**
	 *  Set the value of apptLastChgDate
	 */
	public void setApptLastChgDate(Date value);
	
	/**
	 *  Get the value of apptLastChgDate
	 */
    @MetaData (size=8, required=false)
	public Date getApptLastChgDate();
	/**
	 *  Set the value of apptUserArea
	 */
	public void setApptUserArea(String value);
	
	/**
	 *  Get the value of apptUserArea
	 */
    @MetaData (size=60, required=false)
	public String getApptUserArea();
	/**
	 *  Set the value of loaTermReason
	 */
	public void setLoaTermReason(String value);
	
	/**
	 *  Get the value of loaTermReason
	 */
    @MetaData (size=2, required=false)
	public String getLoaTermReason();
	/**
	 *  Set the value of loaLastChgOper
	 */
	public void setLoaLastChgOper(String value);
	
	/**
	 *  Get the value of loaLastChgOper
	 */
    @MetaData (size=8, required=false)
	public String getLoaLastChgOper();
	/**
	 *  Set the value of loaLastChgDate
	 */
	public void setLoaLastChgDate(Date value);
	
	/**
	 *  Get the value of loaLastChgDate
	 */
    @MetaData (size=8, required=false)
	public Date getLoaLastChgDate();
	/**
	 *  Set the value of loaUserArea
	 */
	public void setLoaUserArea(String value);
	
	/**
	 *  Get the value of loaUserArea
	 */
    @MetaData (size=60, required=false)
	public String getLoaUserArea();
	/**
	 *  Set the value of apptTimestamp
	 */
	public void setApptTimestamp(Timestamp value);
	
	/**
	 *  Get the value of apptTimestamp
	 */
    @MetaData (size=26, required=false)
	public Timestamp getApptTimestamp();
	/**
	 *  Set the value of loaTimestamp
	 */
	public void setLoaTimestamp(Timestamp value);
	
	/**
	 *  Get the value of loaTimestamp
	 */
    @MetaData (size=26, required=false)
	public Timestamp getLoaTimestamp();
// SHK
    @MetaData (size=10, required=false)
	public Date getLoaRenewalDate();
	public void setLoaRenewalDate(Date value);
// SHK
}