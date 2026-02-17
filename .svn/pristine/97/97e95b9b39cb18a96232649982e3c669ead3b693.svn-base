package com.csc.fsg.life.pplus.arch.service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.dao.DataAccessException;
import org.springframework.stereotype.Service;

import com.csc.fsg.life.biz.exception.BusinessException;
import com.csc.fsg.life.biz.meta.MetaDataHelper;
import com.csc.fsg.life.biz.meta.ServiceMetaData;
import com.csc.fsg.life.biz.service.BusinessService;
import com.csc.fsg.life.biz.service.BusinessServiceException;
import com.csc.fsg.life.biz.service.ServiceInterceptor;
import com.csc.fsg.life.biz.service.ServiceManagerException;
import com.csc.fsg.life.biz.service.ServiceManagerInput;
import com.csc.fsg.life.biz.service.ServiceManagerResult;
import com.csc.fsg.life.biz.service.ServiceParam;
import com.csc.fsg.life.context.UserContext;
import com.csc.fsg.life.pplus.arch.bo.AprModel;
import com.csc.fsg.life.pplus.arch.bo.AprModelImpl;
import com.csc.fsg.life.pplus.arch.bo.FinraModel;
import com.csc.fsg.life.pplus.arch.bo.FinraModelImpl;
import com.csc.fsg.life.pplus.arch.bo.ProducerFinra;
import com.csc.fsg.life.pplus.arch.dao.AprDAOImpl;
import com.csc.fsg.life.pplus.arch.dao.FinraDAOImpl;
import com.csc.fsg.life.pplus.context.PPlusUserContext;
import com.csc.fsg.life.pplus.policy.bo.AgentCommission;
import com.csc.fsg.life.pplus.producer.bo.ProducerFinraLicenseSegment;
import com.csc.fsg.life.security.BaseSecurityManager;
import com.csc.fsg.life.security.SecurityException;

/**
 *  Modification ENH905B
 */

@Service("producerAuthorizationFinraService")
public class ProducerAuthorizationFinraServiceImpl extends BusinessService
    implements ProducerAuthorizationFinraService
{
	public ProducerAuthorizationFinraServiceImpl() {
		eventId = "E0510";
	}

	//Inquires Index
	public List<FinraModel> getFinraIndex(FinraModel model, UserContext context)
	throws BusinessException
	{
		List<FinraModel> result = null;
	
		try
		{
			FinraDAOImpl dao = new FinraDAOImpl(context);
			result = dao.selectListFromFINRA(model);
		}
		catch (DataAccessException e)
		{
			throw new BusinessServiceException(e.getMostSpecificCause().getMessage());
		}
	
		if (result == null)
			result = new ArrayList<FinraModel>();
	
		return result;
}
	//Inquires Detail Fields
	public FinraModel getFinraDetails(FinraModel model,PPlusUserContext context)
	throws BusinessException
	{
		FinraModel result = new FinraModelImpl();
			
		try
		{
			FinraDAOImpl dao = new FinraDAOImpl(context);
			result = dao.selectByPrimaryKey(model);
		}
		catch (DataAccessException e)
		{
			throw new BusinessServiceException(e.getMostSpecificCause().getMessage());
		}
		
		return result;
	}
	
    // Add
    public void add(ServiceParam param, ProducerFinraLicenseSegment producerFinraLicenseSegment)
    	throws BusinessException, ServiceManagerException
    {
// SHK
		try {
			UserContext user = param.getUserContext();
			BaseSecurityManager sm = user.getSecurityManager();
			boolean hasAuthority = sm.hasAddInquiryUpdateAuthority(user, "producer.maintenance.Authorization", "ADD");
			if (!hasAuthority) {
				throw new SecurityException("User not authorized to perform this transaction");
			}
		}
		catch (Throwable t) {
			throw new SecurityException("User not authorized to perform this transaction");
		}
// SHK
    	// build service manager input
    	ServiceManagerInput smi = new ServiceManagerInput(param, eventId, this, ServiceManagerInput.EVENT_MODE_ADD);
		smi.setEventName("ProducerAuthorizationFinraService.add");
        smi.addInputObject(producerFinraLicenseSegment);

		// invoke the event using Service Manager
    	invoke(param, smi);
    }
    
    // Update
    public void update(ServiceParam param, ProducerFinraLicenseSegment producerFinraLicenseSegment)
    	throws BusinessException, ServiceManagerException
    {
// SHK
		try {
			UserContext user = param.getUserContext();
			BaseSecurityManager sm = user.getSecurityManager();
			boolean hasAuthority = sm.hasAddInquiryUpdateAuthority(user, "producer.maintenance.Authorization", "UPDATE");
			if (!hasAuthority) {
				throw new SecurityException("User not authorized to perform this transaction");
			}
		}
		catch (Throwable t) {
			throw new SecurityException("User not authorized to perform this transaction");
		}
// SHK
    	// build service manager input
       	
        ServiceManagerInput smi = new ServiceManagerInput(param, eventId, this, ServiceManagerInput.EVENT_MODE_UPDATE);
		smi.setEventName("AgreementInquiryMaintenanceService.update");
        smi.addInputObject(producerFinraLicenseSegment);

		// invoke the event using Service Manager
    	invoke(param, smi);
    }
    
    // Delete
    public void delete(ServiceParam param, ProducerFinraLicenseSegment producerFinraLicenseSegment)
    	throws BusinessException, ServiceManagerException
    {
// SHK
		try {
			UserContext user = param.getUserContext();
			BaseSecurityManager sm = user.getSecurityManager();
			boolean hasAuthority = sm.hasAddInquiryUpdateAuthority(user, "producer.maintenance.Authorization", "DELETE");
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
		smi.setEventName("AgreementInquiryMaintenanceService.delete");
        smi.addInputObject(producerFinraLicenseSegment);
		
		// invoke the event using Service Manager
    	invoke(param, smi);
    }
}
