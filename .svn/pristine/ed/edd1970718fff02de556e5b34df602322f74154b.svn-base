package com.csc.fsg.life.pplus.arch.service;

import java.util.logging.Logger;

import com.csc.fsg.life.biz.exception.BusinessException;
import com.csc.fsg.life.biz.service.BusinessService;

import com.csc.fsg.life.biz.service.ServiceManagerException;
import com.csc.fsg.life.biz.service.ServiceManagerInput;
import com.csc.fsg.life.biz.service.ServiceParam;
import com.csc.fsg.life.context.UserContext;
import com.csc.fsg.life.pplus.arch.bo.IdChange;
import com.csc.fsg.life.pplus.arch.bo.RtrxModel;
import com.csc.fsg.life.pplus.arch.dao.RtrxDAO;
import com.csc.fsg.life.pplus.arch.dao.RtrxDAOImpl;
import com.csc.fsg.life.security.BaseSecurityManager;
import com.csc.fsg.life.security.SecurityException;
import org.springframework.dao.DataAccessException;

import org.springframework.stereotype.Service;

@Service("idChangeService")
public class IdChangeServiceImpl extends BusinessService
    implements IdChangeService
{
	private static final Logger log = Logger.getLogger(IdChangeServiceImpl.class.getName());
	public IdChangeServiceImpl() {
		eventId = "E0201";
	}
    
    // Add
    public void add(ServiceParam param, IdChange idChange)
    	throws BusinessException, ServiceManagerException
    {
    	// build service manager input
        ServiceManagerInput smi = new ServiceManagerInput(param, eventId, this,ServiceManagerInput.EVENT_MODE_ADD);
		smi.setEventName("IdChangeService.add");
        smi.addInputObject(idChange);

		// invoke the event using Service Manager
    	invoke(param, smi);
    }
    
    // Update
    public void update(ServiceParam param, IdChange idChange)
    	throws BusinessException, ServiceManagerException
    {
    	// build service manager input
        ServiceManagerInput smi = new ServiceManagerInput(param, eventId, this,ServiceManagerInput.EVENT_MODE_UPDATE);
		smi.setEventName("IdChangeService.update");
        smi.addInputObject(idChange);

		// invoke the event using Service Manager
    	invoke(param, smi);
    }
    
    // Delete
    public void delete(ServiceParam param, IdChange idChange)
    	throws BusinessException, ServiceManagerException
    {
    	// build service manager input
        ServiceManagerInput smi = new ServiceManagerInput(param, eventId, this, ServiceManagerInput.EVENT_MODE_DELETE);
		smi.setEventName("IdChangeService.delete");
        smi.addInputObject(idChange);
		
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
    			log.info("in IdChangeServiceImpl - serviceImpl Method updateTrxFromRtrx:");
    	    	RtrxDAO rtrxDao = new RtrxDAOImpl(context);
    	    	rtrxDao.updateRtrx(model);
    			
    		}
}
