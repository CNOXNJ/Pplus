package com.csc.fsg.life.pplus.arch.service;

import com.csc.fsg.life.biz.exception.BusinessException;
import com.csc.fsg.life.biz.meta.ServiceMetaData;
import com.csc.fsg.life.biz.service.Service;
import com.csc.fsg.life.biz.service.ServiceManagerException;
import com.csc.fsg.life.biz.service.ServiceParam;
import com.csc.fsg.life.pplus.arch.bo.InquiryRequest;
import com.csc.fsg.life.pplus.producer.bo.AgentTemplate;



@ServiceMetaData (functionalId="templates.maintenance.templatemaintenance")
public interface ProducerTemplateMaintenanceInitService extends Service
{
    
	//Inquire
	@ServiceMetaData (eventType="INQUIRY")
    public Object inquire(ServiceParam param, InquiryRequest inquiryRequest)
    	throws BusinessException, ServiceManagerException;
    
	//Update Template
	@ServiceMetaData (eventType="UPDATE")
	public void updateTemplate(ServiceParam param, AgentTemplate agentTemplate)
		throws BusinessException, ServiceManagerException;
	
	//Delete Template
	@ServiceMetaData (eventType="DELETE")
	public void deleteTemplate(ServiceParam param, AgentTemplate agentTemplate)
		throws BusinessException, ServiceManagerException;
}
