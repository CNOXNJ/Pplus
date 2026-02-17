package com.csc.fsg.life.pplus.arch.service;

import java.util.*;

import com.csc.fsg.life.context.UserContext;

import com.csc.fsg.life.biz.exception.BusinessException;
import com.csc.fsg.life.biz.meta.ServiceMetaData;


// business objects
import com.csc.fsg.life.biz.service.Service;
import com.csc.fsg.life.biz.service.ServiceManagerException;
import com.csc.fsg.life.biz.service.ServiceParam;
import com.csc.fsg.life.pplus.arch.bo.InquiryRequest;
import com.csc.fsg.life.pplus.producer.bo.MasterRecordChange;



@ServiceMetaData (functionalId="producer.maintenance.demographics")
public interface ProducerDemographicsService extends Service
{
	// Inquire
	@ServiceMetaData (eventType="INQUIRY")
    public Object inquire(ServiceParam param, InquiryRequest masterRecordChange)
    	throws BusinessException, ServiceManagerException;
    
    // Update
	@ServiceMetaData (eventType="UPDATE")
    public void update(ServiceParam param, MasterRecordChange masterRecordChange)
    	throws BusinessException, ServiceManagerException;
}
