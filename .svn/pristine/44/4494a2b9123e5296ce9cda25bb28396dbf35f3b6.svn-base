package com.csc.fsg.life.pplus.arch.service;

import com.csc.fsg.life.biz.exception.BusinessException;
import com.csc.fsg.life.biz.meta.ServiceMetaData;
import com.csc.fsg.life.biz.service.Service;
import com.csc.fsg.life.biz.service.ServiceManagerException;
import com.csc.fsg.life.biz.service.ServiceParam;
import com.csc.fsg.life.context.UserContext;
import com.csc.fsg.life.pplus.arch.bo.RtrxModel;
import com.csc.fsg.life.pplus.producer.bo.AgentMassChange;
import com.csc.fsg.life.security.SecurityException;
import org.springframework.dao.DataAccessException;

@ServiceMetaData (functionalId="masschanges.idchanges.producerofficechange")
public interface MassProducerOfficeChangeService extends Service
{
    // Add
	@ServiceMetaData (eventType="ADD")
    public void add(ServiceParam param, AgentMassChange agentMassChange)
    	throws BusinessException, ServiceManagerException;

  // Update
	@ServiceMetaData (eventType="UPDATE")
    public void update(ServiceParam param, AgentMassChange agentMassChange)
    	throws BusinessException, ServiceManagerException;
	
	@ServiceMetaData (eventType="UPDATE")
    public void updateTrxFromRtrx(RtrxModel model, UserContext context)
	throws DataAccessException,SecurityException;
  
}
