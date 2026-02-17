package com.csc.fsg.life.pplus.arch.service;

import com.csc.fsg.life.biz.exception.BusinessException;
import com.csc.fsg.life.biz.meta.ServiceMetaData;
import com.csc.fsg.life.biz.service.Service;
import com.csc.fsg.life.biz.service.ServiceManagerException;
import com.csc.fsg.life.biz.service.ServiceParam;
import com.csc.fsg.life.pplus.arch.bo.InquiryRequest;
import com.csc.fsg.life.pplus.producer.bo.PayFrequencyTrx;



@ServiceMetaData (functionalId="rules.company.companypayrules")
public interface CompanyPayRuleService extends Service
{
    
	// Inquire PayFrequencies
	@ServiceMetaData (eventType="INQUIRY")
    public Object inquirePayFrequencies(ServiceParam param, InquiryRequest inquiryRequest)
    	throws BusinessException, ServiceManagerException;
    
    // Inquire PayFrequeny
	@ServiceMetaData (eventType="INQUIRY")
    public Object inquirePayFrequency(ServiceParam param, InquiryRequest inquiryRequest)
    	throws BusinessException, ServiceManagerException;
    
    // Add
	@ServiceMetaData (eventType="ADD")
    public void add(ServiceParam param, PayFrequencyTrx payFrequencyTrx)
    	throws BusinessException, ServiceManagerException;
    
    // Update
	@ServiceMetaData (eventType="UPDATE")
    public void update(ServiceParam param, PayFrequencyTrx payFrequencyTrx)
    	throws BusinessException, ServiceManagerException;
    
    // Delete
	@ServiceMetaData (eventType="DELETE")
    public void delete(ServiceParam param, PayFrequencyTrx payFrequencyTrx)
    	throws BusinessException, ServiceManagerException;
}
