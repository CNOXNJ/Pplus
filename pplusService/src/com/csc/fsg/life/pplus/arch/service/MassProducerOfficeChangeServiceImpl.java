package com.csc.fsg.life.pplus.arch.service;

import java.util.logging.Logger;

import org.springframework.stereotype.Service;

import com.csc.fsg.life.biz.exception.BusinessException;
import com.csc.fsg.life.biz.service.BusinessService;
import com.csc.fsg.life.biz.service.ServiceManagerException;
import com.csc.fsg.life.biz.service.ServiceManagerInput;
import com.csc.fsg.life.biz.service.ServiceManagerResult;
import com.csc.fsg.life.biz.service.ServiceParam;
import com.csc.fsg.life.context.UserContext;
import com.csc.fsg.life.pplus.arch.bo.RtrxModel;
import com.csc.fsg.life.pplus.arch.dao.RtrxDAO;
import com.csc.fsg.life.pplus.arch.dao.RtrxDAOImpl;
import com.csc.fsg.life.pplus.producer.bo.AgentMassChange;
import com.csc.fsg.life.security.BaseSecurityManager;
import com.csc.fsg.life.security.SecurityException;
import org.springframework.dao.DataAccessException;



@Service("massProducerOfficeChangeService")
public class MassProducerOfficeChangeServiceImpl extends BusinessService
    implements MassProducerOfficeChangeService
{
	private static final Logger log = Logger.getLogger(MassProducerOfficeChangeServiceImpl.class.getName());
	public MassProducerOfficeChangeServiceImpl() {
		eventId = "E0196";
	}
    // Add
    public void add(ServiceParam param, AgentMassChange agentMassChange)
    	throws BusinessException, ServiceManagerException
    {
    	// build service manager input
       	
        ServiceManagerInput smi = new ServiceManagerInput(param, eventId, this, ServiceManagerInput.EVENT_MODE_ADD);
		smi.setEventName("MassProducerOfficeChangeService.add");
        smi.addInputObject(agentMassChange);

		// invoke the event using Service Manager
    	invoke(param, smi);
    }
    
  //Begin ** SPR 102 ** VA ** 7/28/2008 ** Rel 8.02
    // Update
    public void update(ServiceParam param, AgentMassChange agentMassChange)
    	throws BusinessException, ServiceManagerException
    {
    	// build service manager input
       	
        ServiceManagerInput smi = new ServiceManagerInput(param, eventId, this, ServiceManagerInput.EVENT_MODE_UPDATE);
		smi.setEventName("MassProducerOfficeChangeService.update");
        smi.addInputObject(agentMassChange);

		// invoke the event using Service Manager
    	invoke(param, smi);
    }
  //End ** SPR 102 ** VA ** 7/28/2008 ** Rel 8.02
    
    public void updateTrxFromRtrx(RtrxModel model, UserContext context)
    		throws DataAccessException,SecurityException
    		{
    			try {
    				BaseSecurityManager sm = context.getSecurityManager();
    				boolean hasAuthority = sm.hasAddInquiryUpdateAuthority(context, "reports.error.errorevents", "UPDATE");
    				if (!hasAuthority) {
    					throw new SecurityException("User not authorized to perform this transaction");
    				}
    			}
    			catch (Throwable t) {
    				throw new SecurityException("User not authorized to perform this transaction");
    			}
    			log.info("in MassProducerOfficeChangeServiceImpl - serviceImpl Method updateTrxFromRtrx:");
    	    	RtrxDAO rtrxDao = new RtrxDAOImpl(context);
    	    	rtrxDao.updateRtrx(model);
    			
    		}
}   
