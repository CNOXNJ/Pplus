package com.csc.fsg.life.pplus.arch.service;

import org.springframework.stereotype.Service;

import java.util.List;

import org.springframework.dao.DataAccessException;

import com.csc.fsg.life.biz.exception.BusinessException;
import com.csc.fsg.life.biz.service.BusinessService;
import com.csc.fsg.life.biz.service.BusinessServiceException;
import com.csc.fsg.life.biz.service.ServiceManagerException;
import com.csc.fsg.life.biz.service.ServiceManagerInput;
import com.csc.fsg.life.biz.service.ServiceManagerResult;
import com.csc.fsg.life.biz.service.ServiceParam;
import com.csc.fsg.life.context.UserContext;
import com.csc.fsg.life.pplus.arch.bo.ErrorEvent;
import com.csc.fsg.life.pplus.arch.bo.InquiryRequest;
import com.csc.fsg.life.pplus.arch.bo.RtrxModel;
import com.csc.fsg.life.pplus.arch.dao.RtrxDAO;
import com.csc.fsg.life.pplus.arch.dao.RtrxDAOImpl;
import com.csc.fsg.life.security.BaseSecurityManager;
import com.csc.fsg.life.security.SecurityException;



@Service("errorEventsService")
public class ErrorEventsServiceImpl extends BusinessService
    implements ErrorEventsService
{

	public ErrorEventsServiceImpl() {
		eventId = "E0220";
	}
    
    // Inquire
    public Object inquire(ServiceParam param, InquiryRequest inquiryRequest)
    	throws BusinessException, ServiceManagerException
    {
    	// build service manager input
      	
        ServiceManagerInput smi = new ServiceManagerInput(param, eventId, this, ServiceManagerInput.EVENT_MODE_INQUIRY);
		smi.setEventName("ErrorEventsService.inquire");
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
    
    // Delete
    public void delete(ServiceParam param, ErrorEvent errorEvent)
    	throws BusinessException, ServiceManagerException
    {
// SHK
		try {
			UserContext user = param.getUserContext();
			BaseSecurityManager sm = user.getSecurityManager();
			boolean hasAuthority = sm.hasAddInquiryUpdateAuthority(user, "reports.error.errorevents", "DELETE");
			if (!hasAuthority) {
				throw new SecurityException("User not authorized to perform this transaction");
			}
		}
		catch (Throwable t) {
			throw new SecurityException("User not authorized to perform this transaction");
		}
// SHK
    	// build service manager input
   		
        ServiceManagerInput smi = new ServiceManagerInput(param, eventId, this, ServiceManagerInput.EVENT_MODE_DELETE);
		smi.setEventName("ErrorEventsService.delete");
        smi.addInputObject(errorEvent);
		
		// invoke the event using Service Manager
    	invoke(param, smi);
    }
    
    public void deleteTrxFromRtrx(RtrxModel model, UserContext context)
	throws DataAccessException
// SHK
	,SecurityException
// SHK
	{
// SHK
		try {
			BaseSecurityManager sm = context.getSecurityManager();
			boolean hasAuthority = sm.hasAddInquiryUpdateAuthority(context, "reports.error.errorevents", "DELETE");
			if (!hasAuthority) {
				throw new SecurityException("User not authorized to perform this transaction");
			}
		}
		catch (Throwable t) {
			throw new SecurityException("User not authorized to perform this transaction");
		}
// SHK
    	RtrxDAO rtrxDao = new RtrxDAOImpl(context);
    	rtrxDao.deleteRtrx(model);
		
	}
}
