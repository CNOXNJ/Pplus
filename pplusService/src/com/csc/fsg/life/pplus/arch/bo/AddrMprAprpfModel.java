package com.csc.fsg.life.pplus.arch.bo;

import java.util.Date;

import com.csc.fsg.life.biz.meta.MetaData;
import com.csc.fsg.life.context.UserContextAware;

public interface AddrMprAprpfModel extends UserContextAware{

	public String getAddressLine1(); 
	
	public void setAddressLine1(String addressLine1); 
	
	public String getAddressLine2(); 
	
	public void setAddressLine2(String addressLine2); 
	
	public String getAddressLine3(); 
	
	public void setAddressLine3(String addressLine3); 
	
	public String getAddressLine4(); 
	
	public void setAddressLine4(String addressLine4); 
	
	/*public String getAddressLine5(); 
	
	public void setAddressLine5(String addressLine5); */
	
	public String getCityCode(); 
	
	public void setCityCode(String cityCode); 

	public String getStateCode(); 
	
	public void setStateCode(String stateCode); 
	
	public String getZipPostalCode(); 
	
	public void setZipPostalCode(String zipPostalCode); 
	
	public String getCountryCode(); 
	
	public void setCountryCode(String countryCode); 
	
	public Date getBirthDte(); 
	
	public void setBirthDte(Date birthDte); 
	
	@MetaData (avref="FrequencyCode", required=false)
	public String getFrequencyCode(); 
	
	public void setFrequencyCode(String frequencyCode); 
	
	@MetaData (avref="PaymentMethod", required=false)
	public String getPaymentMethod(); 
	
	public void setPaymentMethod(String paymentMethod); 
	
	public Date getNextPayDate(); 
	
	public void setNextPayDate(Date nextPayDate); 
	
	public Date getLastPaymentDate(); 
	
	public void setLastPaymentDate(Date lastPaymentDate); 
	
	public String getAddressId(); 
	
	public void setAddressId(String addressId); 
	
	public String getAgentId(); 
	
	public void setAgentId(String agentId); 
	
	public String getMstrAgentId(); 
	
	public void setMstrAgentId(String mstrAgentId);
// SHK
	public String getCompanyCode();
	public void setCompanyCode(String companyCode);
// SHK
}
