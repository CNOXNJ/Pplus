package com.csc.fsg.life.pplus.arch.service;

import com.csc.fsg.life.biz.exception.BusinessException;
import com.csc.fsg.life.biz.meta.ServiceMetaData;
import com.csc.fsg.life.biz.service.Service;
import com.csc.fsg.life.biz.service.ServiceManagerException;
import com.csc.fsg.life.biz.service.ServiceParam;
import com.csc.fsg.life.pplus.arch.bo.InquiryRequest;
import com.csc.fsg.life.pplus.producer.bo.ProducerGoalIndex;
import com.csc.fsg.life.pplus.producer.bo.ProducerGoalRecord;



@ServiceMetaData (functionalId="office.maintenance.officegoals")
public interface OfficeGoalsService extends Service
{
	// Inquire Agent
	@ServiceMetaData (eventType="INQUIRY")
    public Object inquireAgent(ServiceParam param, InquiryRequest inquiryRequest)
    	throws BusinessException, ServiceManagerException;
	
	// Inquire Agents
	@ServiceMetaData (eventType="INQUIRY")
    public Object inquireAgents(ServiceParam param, InquiryRequest inquiryRequest)
    	throws BusinessException, ServiceManagerException;   
	
    // Add 
	@ServiceMetaData (eventType="ADD")
    public void add(ServiceParam param, ProducerGoalRecord producerGoalRecord)
    	throws BusinessException, ServiceManagerException;
 
	// Update
	@ServiceMetaData (eventType="UPDATE")
    public void update(ServiceParam param, ProducerGoalRecord producerGoalRecord)
    	throws BusinessException, ServiceManagerException;
    
    // Delete
	@ServiceMetaData (eventType="DELETE")
    public void delete(ServiceParam param, ProducerGoalRecord producerGoalRecord)
    	throws BusinessException, ServiceManagerException;
}
