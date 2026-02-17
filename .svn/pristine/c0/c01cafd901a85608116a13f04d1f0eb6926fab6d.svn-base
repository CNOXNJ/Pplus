package com.csc.fsg.life.pplus.arch.service;

import com.csc.fsg.life.biz.exception.BusinessException;
import com.csc.fsg.life.biz.meta.ServiceMetaData;
import com.csc.fsg.life.biz.service.Service;
import com.csc.fsg.life.biz.service.ServiceManagerException;
import com.csc.fsg.life.biz.service.ServiceParam;
import com.csc.fsg.life.context.UserContext;
import com.csc.fsg.life.pplus.arch.bo.InquiryRequest;
import com.csc.fsg.life.pplus.arch.bo.RtrxModel;
import com.csc.fsg.life.pplus.policy.bo.WritingAgentChangeTransaction;
import com.csc.fsg.life.security.SecurityException;
import org.springframework.dao.DataAccessException;


@ServiceMetaData (functionalId="policy.maintenance.policyproducerchange")
public interface PolicyProducerChangeService extends Service
{
    
	// Inquire ProducerGroup
	@ServiceMetaData (eventType="INQUIRY")
    public Object inquireProducerGroup(ServiceParam param, InquiryRequest inquiryRequest)
    	throws BusinessException, ServiceManagerException;
    
 // Inquire Agent Name
	@ServiceMetaData (eventType="INQUIRY")
    public Object inquireAgentName(ServiceParam param, InquiryRequest inquiryRequest)
    	throws BusinessException, ServiceManagerException;
    
    // Add
	@ServiceMetaData (eventType="ADD")
    public void add(ServiceParam param, WritingAgentChangeTransaction writingAgentChangeTransaction)
    	throws BusinessException, ServiceManagerException;
    
    // Update
	@ServiceMetaData (eventType="UPDATE")
    public void update(ServiceParam param, WritingAgentChangeTransaction writingAgentChangeTransaction)
    	throws BusinessException, ServiceManagerException;
	
	@ServiceMetaData (eventType="UPDATE")
    public void updateTrxFromRtrx(RtrxModel model, UserContext context)
	throws DataAccessException,SecurityException;
}
