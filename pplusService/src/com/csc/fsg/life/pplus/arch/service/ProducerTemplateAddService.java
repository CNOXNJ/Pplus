package com.csc.fsg.life.pplus.arch.service;

import com.csc.fsg.life.biz.exception.BusinessException;
import com.csc.fsg.life.biz.service.Service;
import com.csc.fsg.life.biz.service.ServiceManagerException;
import com.csc.fsg.life.biz.service.ServiceParam;
import com.csc.fsg.life.pplus.producer.bo.AgentTemplate;




public interface ProducerTemplateAddService extends Service
{
    
    // Add
    public void add(ServiceParam param, AgentTemplate agentTemplate)
    	throws BusinessException, ServiceManagerException;
}
