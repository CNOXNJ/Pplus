package com.csc.fsg.life.pplus.arch.service;

import com.csc.fsg.life.biz.exception.BusinessException;
import com.csc.fsg.life.biz.meta.ServiceMetaData;
import com.csc.fsg.life.biz.service.Service;
import com.csc.fsg.life.biz.service.ServiceManagerException;
import com.csc.fsg.life.biz.service.ServiceParam;
import com.csc.fsg.life.pplus.arch.bo.InquiryRequest;



@ServiceMetaData (functionalId="producer.performance.earnings")
public interface ProducerEarningsService extends Service
{
    
	// Inquire
	@ServiceMetaData (eventType="INQUIRY")
    public Object inquire(ServiceParam param, InquiryRequest inquiryRequest )
    	throws BusinessException, ServiceManagerException;
    
	@ServiceMetaData (eventType="INQUIRY")
    public Object inquireEarningsIndexEarns(ServiceParam param, InquiryRequest inquiryRequest )
		throws BusinessException, ServiceManagerException;

}
