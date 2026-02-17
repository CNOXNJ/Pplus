package com.csc.fsg.life.pplus.arch.service;

import com.csc.fsg.life.biz.exception.BusinessException;
import com.csc.fsg.life.biz.meta.ServiceMetaData;
import com.csc.fsg.life.biz.service.Service;
import com.csc.fsg.life.biz.service.ServiceManagerException;
import com.csc.fsg.life.biz.service.ServiceParam;
import com.csc.fsg.life.pplus.producer.bo.AgentPersonal;



@ServiceMetaData (functionalId="producer.maintenance.producermaintenance")
public interface ProducerInqChgDelService extends Service
{
    
	// Update
	@ServiceMetaData (eventType="UPDATE")
    public void update(ServiceParam param, AgentPersonal agentPersonal)
    	throws BusinessException, ServiceManagerException;
    
    // Delete
	@ServiceMetaData (eventType="DELETE")
    public void delete(ServiceParam param, AgentPersonal agentPersonal)
    	throws BusinessException, ServiceManagerException;
	
	// Update
	@ServiceMetaData (eventType="UPDATE")
    public void updateComm(ServiceParam param, AgentPersonal agentPersonal)
    	throws BusinessException, ServiceManagerException;
    
}
