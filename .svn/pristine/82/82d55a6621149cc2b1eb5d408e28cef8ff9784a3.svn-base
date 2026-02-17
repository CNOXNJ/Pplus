package com.csc.fsg.life.pplus.arch.service;

import org.springframework.stereotype.Service;

import org.springframework.dao.DataAccessException;

import com.csc.fsg.life.biz.exception.BusinessException;
import com.csc.fsg.life.biz.service.BusinessService;
import com.csc.fsg.life.biz.service.ServiceManagerException;
import com.csc.fsg.life.biz.service.ServiceManagerInput;
import com.csc.fsg.life.biz.service.ServiceManagerResult;
import com.csc.fsg.life.biz.service.ServiceParam;
import com.csc.fsg.life.context.UserContext;
import com.csc.fsg.life.pplus.arch.bo.RtrxModel;
import com.csc.fsg.life.pplus.arch.bo.TobroModel;
import com.csc.fsg.life.pplus.arch.dao.RtrxDAO;
import com.csc.fsg.life.pplus.arch.dao.RtrxDAOImpl;
import com.csc.fsg.life.pplus.arch.dao.TobroDAOImpl;
import com.csc.fsg.life.pplus.producer.bo.CoverageAddTrx;
import com.csc.fsg.life.pplus.producer.bo.PolicyAddTrx;
import com.csc.fsg.life.security.BaseSecurityManager;
import com.csc.fsg.life.security.SecurityException;

import java.util.logging.*;



@Service("producerCorrectionService")
public class ProducerCorrectionServiceImpl extends BusinessService
    implements ProducerCorrectionService
{
	private static final Logger log = Logger.getLogger(ProducerCorrectionServiceImpl.class.getName());

	public ProducerCorrectionServiceImpl() {
		eventId = "E0198";
	}
    
    // Update EA
    public void updatePolicyAddTransaction(ServiceParam param, PolicyAddTrx policyAddTrx)
    	throws BusinessException, ServiceManagerException
    {
    	// build service manager input
       	
        ServiceManagerInput smi = new ServiceManagerInput(param, eventId, this, ServiceManagerInput.EVENT_MODE_UPDATE);
		smi.setEventName("ProducerCorrectionService.updatePolicyAdd");
        smi.addInputObject(policyAddTrx);
        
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
    			log.info("in ProducerCorrectionServiceImpl - serviceImpl Method updateTrxFromRtrx :");
    	    	RtrxDAO rtrxDao = new RtrxDAOImpl(context);
    	    	rtrxDao.updateRtrx(model);
    			
    		}
    
    // Delete EA
    public void deletePolicyAddTransaction(ServiceParam param, PolicyAddTrx policyAddTrx)
    	throws BusinessException, ServiceManagerException
    {
    	// build service manager input
   		
        ServiceManagerInput smi = new ServiceManagerInput(param, eventId, this, ServiceManagerInput.EVENT_MODE_DELETE);
		smi.setEventName("ProducerCorrectionService.deletePolicyAdd");
        smi.addInputObject(policyAddTrx);
		
		// invoke the event using Service Manager
    	invoke(param, smi);
    }
    
    // Update GS
    public void updateCoverageAddTransaction(ServiceParam param, CoverageAddTrx coverageAddTrx)
    	throws BusinessException, ServiceManagerException
    {
    	// build service manager input
       	
        ServiceManagerInput smi = new ServiceManagerInput(param, "E0200", this, ServiceManagerInput.EVENT_MODE_UPDATE);
		smi.setEventName("ProducerCorrectionService.updateCoverageAdd");
        smi.addInputObject(coverageAddTrx);

		// invoke the event using Service Manager
    	invoke(param, smi);
    }
    
    // Delete GS
    public void deleteCoverageAddTransaction(ServiceParam param, CoverageAddTrx coverageAddTrx)
    	throws BusinessException, ServiceManagerException
    {
    	// build service manager input
   		
        ServiceManagerInput smi = new ServiceManagerInput(param, "E0200", this, ServiceManagerInput.EVENT_MODE_DELETE);
		smi.setEventName("ProducerCorrectionService.deleteCoverageAdd");
        smi.addInputObject(coverageAddTrx);
		
		// invoke the event using Service Manager
    	invoke(param, smi);
    }
    
    // Inquire TOBRO
	public TobroModel selectByPrimaryKey(TobroModel model, UserContext context)
	throws DataAccessException
	{
		TobroModel result = null;

		TobroDAOImpl tobroDao = new TobroDAOImpl(context);
		result = tobroDao.selectByPrimaryKey(model);
		
		return result;
	}
	
}
