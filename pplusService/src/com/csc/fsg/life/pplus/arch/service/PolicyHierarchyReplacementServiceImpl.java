package com.csc.fsg.life.pplus.arch.service;

import java.util.List;
import java.util.logging.Logger;

import org.springframework.dao.DataAccessException;
import org.springframework.stereotype.Service;

import com.csc.fsg.life.biz.exception.BusinessException;
import com.csc.fsg.life.biz.service.BusinessService;
import com.csc.fsg.life.biz.service.BusinessServiceException;
import com.csc.fsg.life.biz.service.ServiceManagerException;
import com.csc.fsg.life.biz.service.ServiceManagerInput;
import com.csc.fsg.life.biz.service.ServiceManagerResult;
import com.csc.fsg.life.biz.service.ServiceParam;
import com.csc.fsg.life.context.UserContext;
import com.csc.fsg.life.pplus.arch.bo.DtrxModel;
import com.csc.fsg.life.pplus.arch.bo.InquiryRequest;
import com.csc.fsg.life.pplus.arch.bo.Polhies1Model;
import com.csc.fsg.life.pplus.arch.bo.RtrxModel;
import com.csc.fsg.life.pplus.arch.dao.DtrxDAO;
import com.csc.fsg.life.pplus.arch.dao.DtrxDAOImpl;
import com.csc.fsg.life.pplus.arch.dao.Polhies1DAO;
import com.csc.fsg.life.pplus.arch.dao.Polhies1DAOImpl;
import com.csc.fsg.life.pplus.arch.dao.RtrxDAO;
import com.csc.fsg.life.pplus.arch.dao.RtrxDAOImpl;
import com.csc.fsg.life.pplus.producer.bo.AgentHierarchyChangeTrx;
import com.csc.fsg.life.security.BaseSecurityManager;
import com.csc.fsg.life.security.SecurityException;



@Service("policyHierarchyReplacementService")
public class PolicyHierarchyReplacementServiceImpl extends BusinessService
    implements PolicyHierarchyReplacementService
{
	private static final Logger log = Logger.getLogger(PolicyHierarchyReplacementServiceImpl.class.getName());
	public PolicyHierarchyReplacementServiceImpl() {
		eventId = "E0190";
	}
  
    // Inquire ProducerGroup
    public Object inquireProducerHierarchy(ServiceParam param, InquiryRequest inquiryRequest)
    	throws BusinessException, ServiceManagerException
    {
    	// build service manager input
      	
        ServiceManagerInput smi = new ServiceManagerInput(param, "E0223", this, ServiceManagerInput.EVENT_MODE_INQUIRY);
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
    
 // Inquire Agent Hierarchy Change
    public Object inquireChangeAgent(ServiceParam param, InquiryRequest inquiryRequest)
    	throws BusinessException, ServiceManagerException
    {
    	// build service manager input
      	
        ServiceManagerInput smi = new ServiceManagerInput(param, "E0225", this, ServiceManagerInput.EVENT_MODE_INQUIRY);
		smi.setEventName("PolicyProducerChangeService.inquireChangeAgent");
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
    
    
    
    // Update
    public void update(ServiceParam param, AgentHierarchyChangeTrx agentHierarchyChangeTrx)
    	throws BusinessException, ServiceManagerException
    {
    	// build service manager input
       	
        ServiceManagerInput smi = new ServiceManagerInput(param, "E0190", this, ServiceManagerInput.EVENT_MODE_UPDATE);
		smi.setEventName("PolicyHierarchyReplacementService.update");
        smi.addInputObject(agentHierarchyChangeTrx);
        
		// invoke the event using Service Manager
    	invoke(param, smi);
    }
    
    // Add
    public void add(ServiceParam param, AgentHierarchyChangeTrx agentHierarchyChangeTrx)
    	throws BusinessException, ServiceManagerException
    {
    	// build service manager input
       	
        ServiceManagerInput smi = new ServiceManagerInput(param, "E0190", this, ServiceManagerInput.EVENT_MODE_ADD);
		smi.setEventName("PolicyHierarchyReplacementService.add");
        smi.addInputObject(agentHierarchyChangeTrx);

		// invoke the event using Service Manager
    	invoke(param, smi);
    }
    
    public List<Polhies1Model> inquireSelectListFromPOLHIES1(Polhies1Model model, UserContext context)
    throws DataAccessException
    {
    	return getPolhies1DAO(context).selectListFromPOLHIES1(model);
    }

    private Polhies1DAO getPolhies1DAO(UserContext userContext) {
		return (new Polhies1DAOImpl(userContext));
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
    			log.info("in PolicyHierarchyReplacementServiceImpl - serviceImpl Method updateTrxFromRtrx:");
    	    	RtrxDAO rtrxDao = new RtrxDAOImpl(context);
    	    	rtrxDao.updateRtrx(model);
    			
    		}

	@Override
	public List<DtrxModel> inquireTrxFromDtrx(DtrxModel model, UserContext context)
			throws DataAccessException, SecurityException {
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
		log.info("in PolicyHierarchyReplacementServiceImpl - serviceImpl Method inquireTrxFromDtrx:");
    	DtrxDAO dtrxDao = (DtrxDAO) new DtrxDAOImpl(context);
    	List returnObjs=dtrxDao.selectListFromDTRX(model);
    	return returnObjs;
		
	}
}
