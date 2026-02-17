package com.csc.fsg.life.pplus.arch.service;

import com.csc.fsg.life.biz.exception.BusinessException;
import com.csc.fsg.life.biz.meta.ServiceMetaData;
import com.csc.fsg.life.biz.service.Service;
import com.csc.fsg.life.biz.service.ServiceManagerException;
import com.csc.fsg.life.biz.service.ServiceParam;
import com.csc.fsg.life.pplus.producer.bo.AgentPersonal;



@ServiceMetaData (functionalId="producer.add.produceradd")
public interface ProducerInitialService extends Service
{
    
    // Add
	@ServiceMetaData (eventType="ADD")
    public void add(ServiceParam param, AgentPersonal agentPersonal)
    	throws BusinessException, ServiceManagerException;    
}
