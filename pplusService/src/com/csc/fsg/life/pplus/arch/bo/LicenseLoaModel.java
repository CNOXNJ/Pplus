package com.csc.fsg.life.pplus.arch.bo;

import java.sql.Timestamp;
import java.util.Date;

import com.csc.fsg.life.biz.meta.MetaData;
import com.csc.fsg.life.context.UserContextAware;

public interface LicenseLoaModel extends UserContextAware {
	
	/**
	 *  Sets a new value to the mstrCompanyCode property.  
	 *  @param value New value for mstrCompanyCode property.
	 *  @see #getMstrCompanyCode
	 */
	public void setMstrCompanyCode(String value);
	
	/**
	 *  Returns the current value of the mstrCompanyCode property.
	 *  @return The value of the mstrCompanyCode property.
	 *  @see #setMstrCompanyCode
	 */
	@MetaData (size=3)	
	public String getMstrCompanyCode();
	
	/**
	 *  Sets a new value to the mstrAgentId property.  
	 *  @param value New value for mstrAgentId property.
	 *  @see #getMstrAgentId
	 */
	public void setMstrAgentId(String value);
	
	/**
	 *  Returns the current value of the mstrAgentId property.
	 *  @return The value of the mstrAgentId property.
	 *  @see #setMstrAgentId
	 */
	@MetaData (size=10)	
	public String getMstrAgentId();
	
	/**
	 *  Sets a new value to the stateCode property.  
	 *  @param value New value for stateCode property.
	 *  @see #getStateCode
	 */
	public void setStateCode(String value);
	
	/**
	 *  Returns the current value of the stateCode property.
	 *  @return The value of the stateCode property.
	 *  @see #setStateCode
	 */
	@MetaData (size=3)	
	public String getStateCode();
	
	/**
	 *  Sets a new value to the licenseType property.  
	 *  @param value New value for licenseType property.
	 *  @see #getLicenseType
	 */
	public void setLicenseType(String value);
	
	/**
	 *  Returns the current value of the licenseType property.
	 *  @return The value of the licenseType property.
	 *  @see #setLicenseType
	 */
	@MetaData (size=1)	
	public String getLicenseType();
	
	/**
	 *  Sets a new value to the licenseNumber property.  
	 *  @param value New value for licenseNumber property.
	 *  @see #getLicenseNumber
	 */
	public void setLicenseNumber(String value);
	
	/**
	 *  Returns the current value of the licenseNumber property.
	 *  @return The value of the licenseNumber property.
	 *  @see #setLicenseNumber
	 */
	@MetaData (size=20)	
	public String getLicenseNumber();
	
	/**
	 *  Sets a new value to the corporateAgentId property.  
	 *  @param value New value for corporateAgentId property.
	 *  @see #getCorporateAgentId
	 */
	public void setCorporateAgentId(String value);
	
	/**
	 *  Returns the current value of the corporateAgentId property.
	 *  @return The value of the corporateAgentId property.
	 *  @see #setCorporateAgentId
	 */
	@MetaData (size=10)	
	public String getCorporateAgentId();
	
	/**
	 *  Sets a new value to the countryCode property.  
	 *  @param value New value for countryCode property.
	 *  @see #getCountryCode
	 */
	public void setCountryCode(String value);
	
	/**
	 *  Returns the current value of the countryCode property.
	 *  @return The value of the countryCode property.
	 *  @see #setCountryCode
	 */
	@MetaData (size=2)	
	public String getCountryCode();
	
	/**
	 *  Sets a new value to the residentInd property.  
	 *  @param value New value for residentInd property.
	 *  @see #getResidentInd
	 */
	public void setResidentInd(String value);
	
	/**
	 *  Returns the current value of the residentInd property.
	 *  @return The value of the residentInd property.
	 *  @see #setResidentInd
	 */
	@MetaData (size=1)	
	public String getResidentInd();
	
	/**
	 *  Sets a new value to the licExpirationDte property.  
	 *  @param value New value for licExpirationDte property.
	 *  @see #getLicExpirationDte
	 */
	public void setLicExpirationDte(Date value);
	
	/**
	 *  Returns the current value of the licExpirationDte property.
	 *  @return The value of the licExpirationDte property.
	 *  @see #setLicExpirationDte
	 */
	public Date getLicExpirationDte();
	
	/**
	 *  Sets a new value to the lastChgOperator property.  
	 *  @param value New value for lastChgOperator property.
	 *  @see #getLastChgOperator
	 */
	public void setLastChgOperator(String value);
	
	/**
	 *  Returns the current value of the lastChgOperator property.
	 *  @return The value of the lastChgOperator property.
	 *  @see #setLastChgOperator
	 */
	@MetaData (size=8)	
	public String getLastChgOperator();
	
	/**
	 *  Sets a new value to the lastChangeDte property.  
	 *  @param value New value for lastChangeDte property.
	 *  @see #getLastChangeDte
	 */
	public void setLastChangeDte(Date value);
	
	/**
	 *  Returns the current value of the lastChangeDte property.
	 *  @return The value of the lastChangeDte property.
	 *  @see #setLastChangeDte
	 */
	public Date getLastChangeDte();
	
	/**
	 *  Sets a new value to the userArea property.  
	 *  @param value New value for userArea property.
	 *  @see #getUserArea
	 */
	public void setUserArea(String value);
	
	/**
	 *  Returns the current value of the userArea property.
	 *  @return The value of the userArea property.
	 *  @see #setUserArea
	 */
	@MetaData (size=60)	
	public String getUserArea();
	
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
	
	/**
	 *  Sets a new value to the licLoaEffDt property.  
	 *  @param value New value for licLoaEffDt property.
	 *  @see #getLicLoaEffDt
	 */
	public void setLicLoaEffDt(Date value);
	
	/**
	 *  Returns the current value of the licLoaEffDt property.
	 *  @return The value of the licLoaEffDt property.
	 *  @see #setLicLoaEffDt
	 */
	public Date getLicLoaEffDt();
	
	/**
	 *  Sets a new value to the licenseLoa property.  
	 *  @param value New value for licenseLoa property.
	 *  @see #getLicenseLoa
	 */
	public void setLicenseLoa(String value);
	
	/**
	 *  Returns the current value of the licenseLoa property.
	 *  @return The value of the licenseLoa property.
	 *  @see #setLicenseLoa
	 */
	@MetaData (size=3)	
	public String getLicenseLoa();
	
	/**
	 *  Sets a new value to the licLoaTermDt property.  
	 *  @param value New value for licLoaTermDt property.
	 *  @see #getLicLoaTermDt
	 */
	public void setLicLoaTermDt(Date value);
	
	/**
	 *  Returns the current value of the licLoaTermDt property.
	 *  @return The value of the licLoaTermDt property.
	 *  @see #setLicLoaTermDt
	 */
	public Date getLicLoaTermDt();
	
	/**
	 *  Sets a new value to the lastChangeOper property.  
	 *  @param value New value for lastChangeOper property.
	 *  @see #getLastChangeOper
	 */
	public void setLastChangeOper(String value);
	
	/**
	 *  Returns the current value of the lastChangeOper property.
	 *  @return The value of the lastChangeOper property.
	 *  @see #setLastChangeOper
	 */
	@MetaData (size=8)	
	public String getLastChangeOper();
	
	/**
	 *  Sets a new value to the lastChangeDte property.  
	 *  @param value New value for lastChangeDte property.
	 *  @see #getLastChangeDte
	 */
	public void setLoaLastChangeDte(Date value);
	
	/**
	 *  Returns the current value of the lastChangeDte property.
	 *  @return The value of the lastChangeDte property.
	 *  @see #setLastChangeDte
	 */
	public Date getLoaLastChangeDte();
	
	/**
	 *  Sets a new value to the licenseLoaStatus property.  
	 *  @param value New value for licenseLoaStatus property.
	 *  @see #getLicenseLoaStatus
	 */
	public void setLicenseLoaStatus(String value);
	
	/**
	 *  Returns the current value of the licenseLoaStatus property.
	 *  @return The value of the licenseLoaStatus property.
	 *  @see #setLicenseLoaStatus
	 */
	@MetaData (size=1)	
	public String getLicenseLoaStatus();
	
	/**
	 *  Sets a new value to the termLoaReason property.  
	 *  @param value New value for termLoaReason property.
	 *  @see #getTermLoaReason
	 */
	public void setTermLoaReason(String value);
	
	/**
	 *  Returns the current value of the termLoaReason property.
	 *  @return The value of the termLoaReason property.
	 *  @see #setTermLoaReason
	 */
	@MetaData (size=2)	
	public String getTermLoaReason();
	
	/**
	 *  Sets a new value to the userArea property.  
	 *  @param value New value for userArea property.
	 *  @see #getUserArea
	 */
	public void setLoaUserArea(String value);
	
	/**
	 *  Returns the current value of the userArea property.
	 *  @return The value of the userArea property.
	 *  @see #setUserArea
	 */
	@MetaData (size=60)	
	public String getLoaUserArea();
	
	/**
	 *  Sets a new value to the timeStamp property.  
	 *  @param value New value for timeStamp property.
	 *  @see #getTimeStamp
	 */
	public void setLoaTimeStamp(Timestamp value);
	
	/**
	 *  Returns the current value of the timeStamp property.
	 *  @return The value of the timeStamp property.
	 *  @see #setTimeStamp
	 */
	@MetaData (size=26)	
	public Timestamp getLoaTimeStamp();
	

}
