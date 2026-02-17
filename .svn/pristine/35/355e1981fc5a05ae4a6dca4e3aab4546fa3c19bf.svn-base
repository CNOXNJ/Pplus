package com.csc.fsg.life.pplus.arch.service;

import org.springframework.stereotype.Service;

import java.util.List;
import java.util.logging.Logger;

import com.csc.fsg.life.biz.exception.BusinessException;
import com.csc.fsg.life.biz.service.BusinessService;
import com.csc.fsg.life.biz.service.BusinessServiceException;
import com.csc.fsg.life.biz.service.ServiceManagerException;
import com.csc.fsg.life.biz.service.ServiceManagerInput;
import com.csc.fsg.life.biz.service.ServiceManagerResult;
import com.csc.fsg.life.biz.service.ServiceParam;
import com.csc.fsg.life.context.UserContext;
import com.csc.fsg.life.pplus.arch.bo.InquiryRequest;
import com.csc.fsg.life.pplus.arch.bo.RtrxModel;
import com.csc.fsg.life.pplus.arch.dao.RtrxDAO;
import com.csc.fsg.life.pplus.arch.dao.RtrxDAOImpl;
import com.csc.fsg.life.pplus.policy.bo.WritingAgentChangeTransaction;
import com.csc.fsg.life.security.BaseSecurityManager;
import com.csc.fsg.life.security.SecurityException;
import org.springframework.dao.DataAccessException;


@Service("policyProducerChangeService")
public class PolicyProducerChangeServiceImpl extends BusinessService
    implements PolicyProducerChangeService
{
	private static final Logger log = Logger.getLogger(PolicyProducerChangeServiceImpl.class.getName());
	public PolicyProducerChangeServiceImpl() {
		eventId = "E0217";
	}
    
    // Inquire ProducerGroup
    public Object inquireProducerGroup(ServiceParam param, InquiryRequest inquiryRequest)
    	throws BusinessException, ServiceManagerException
    {
    	// build service manager input
      	
        ServiceManagerInput smi = new ServiceManagerInput(param, eventId, this, ServiceManagerInput.EVENT_MODE_INQUIRY);
		smi.setEventName("PolicyProducerChangeService.inquireProducerGroup");
        smi.addInputObject(inquiryRequest);

		// invoke the event using Service Manager
    	ServiceManagerResult result = invoke(param, smi);
    	
    	// verify that we have a result
        List returnObjects = result.getReturnObjects();
        if (returnObjects == null || returnObjects.size() == 0)
            throw new BusinessServiceException("No record found");
        
        // return the first return object
    	return returnObjects.get(0);
    }
    
    
 // Inquire Agent Name
    public Object inquireAgentName(ServiceParam param, InquiryRequest inquiryRequest)
    	throws BusinessException, ServiceManagerException
    {
    	// build service manager input
      	
        ServiceManagerInput smi = new ServiceManagerInput(param, "E0224", this, ServiceManagerInput.EVENT_MODE_INQUIRY);
		smi.setEventName("PolicyProducerChangeService.inquireAgentName");
        smi.addInputObject(inquiryRequest);

		// invoke the event using Service Manager
    	ServiceManagerResult result = invoke(param, smi);
    	
    	// verify that we have a result
        List returnObjects = result.getReturnObjects();
        if (returnObjects == null || returnObjects.size() == 0)
            throw new BusinessServiceException("No record found");
        
        // return the first return object
    	return returnObjects.get(0);
    }
    
    // Add
    public void add(ServiceParam param, WritingAgentChangeTransaction writingAgentChangeTransaction)
    	throws BusinessException, ServiceManagerException
    {
    	// build service manager input
       	
        ServiceManagerInput smi = new ServiceManagerInput(param, "E0206", this, ServiceManagerInput.EVENT_MODE_ADD);
		smi.setEventName("PolicyProducerChangeService.add");
        smi.addInputObject(writingAgentChangeTransaction);

		// invoke the event using Service Manager
    	invoke(param, smi);
    }
    
    // Update
    public void update(ServiceParam param, WritingAgentChangeTransaction writingAgentChangeTransaction)
    	throws BusinessException, ServiceManagerException
    {
    	// build service manager input
       	
        ServiceManagerInput smi = new ServiceManagerInput(param, "E0206", this, ServiceManagerInput.EVENT_MODE_UPDATE);
		smi.setEventName("PolicyProducerChangeService.update");
        smi.addInputObject(writingAgentChangeTransaction);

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
    			log.info("in PolicyProducerChangeServiceImpl - serviceImpl Method updateTrxFromRtrx:");
    	    	RtrxDAO rtrxDao = new RtrxDAOImpl(context);
    	    	rtrxDao.updateRtrx(model);
    			
    		}
}
