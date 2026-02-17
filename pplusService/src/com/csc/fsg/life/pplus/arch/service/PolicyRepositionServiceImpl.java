package com.csc.fsg.life.pplus.arch.service;

import org.springframework.stereotype.Service;
import java.util.logging.Logger;

import com.csc.fsg.life.biz.exception.BusinessException;
import com.csc.fsg.life.biz.service.BusinessService;
import com.csc.fsg.life.biz.service.ServiceManagerException;
import com.csc.fsg.life.biz.service.ServiceManagerInput;
import com.csc.fsg.life.biz.service.ServiceManagerResult;
import com.csc.fsg.life.biz.service.ServiceParam;
import com.csc.fsg.life.pplus.policy.bo.RepositionTrx;

import com.csc.fsg.life.security.SecurityException;
import org.springframework.dao.DataAccessException;
import com.csc.fsg.life.pplus.arch.bo.RtrxModel;
import com.csc.fsg.life.pplus.arch.dao.RtrxDAO;
import com.csc.fsg.life.pplus.arch.dao.RtrxDAOImpl;
import com.csc.fsg.life.security.BaseSecurityManager;
import com.csc.fsg.life.context.UserContext;


@Service("policyRepositionService")
public class PolicyRepositionServiceImpl extends BusinessService
    implements PolicyRepositionService
{
	private static final Logger log = Logger.getLogger(PolicyRepositionServiceImpl.class.getName());
	public PolicyRepositionServiceImpl() {
		eventId = "E0209";
	}
    
    // Add
    public void add(ServiceParam param, RepositionTrx repositionTrx)
    	throws BusinessException, ServiceManagerException
    {
    	// build service manager input
       	
        ServiceManagerInput smi = new ServiceManagerInput(param, eventId, this, ServiceManagerInput.EVENT_MODE_ADD);
		smi.setEventName("PolicyRepositionService.add");
        smi.addInputObject(repositionTrx);

		// invoke the event using Service Manager
    	invoke(param, smi);
    }
   
    // Delete
    public void update(ServiceParam param, RepositionTrx repositionTrx)
    	throws BusinessException, ServiceManagerException
    {
    	// build service manager input
   		
        ServiceManagerInput smi = new ServiceManagerInput(param, eventId, this, ServiceManagerInput.EVENT_MODE_UPDATE);
		smi.setEventName("PolicyRepositionService.delete");
        smi.addInputObject(repositionTrx);
		
		// invoke the event using Service Manager
    	invoke(param, smi);
    }
    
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
    			log.info("in PolicyAdvancesServiceImpl - serviceImpl Method updateTrxFromRtrx:");
    	    	RtrxDAO rtrxDao = new RtrxDAOImpl(context);
    	    	rtrxDao.updateRtrx(model);
    			
    		}
 
}
