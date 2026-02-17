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
import com.csc.fsg.life.biz.service.ServiceParam;
import com.csc.fsg.life.context.UserContext;
import com.csc.fsg.life.pplus.arch.bo.AprModel;
import com.csc.fsg.life.pplus.arch.bo.AprModelImpl;
import com.csc.fsg.life.pplus.arch.bo.ContedModel;
import com.csc.fsg.life.pplus.arch.bo.ContedModelImpl;
import com.csc.fsg.life.pplus.arch.dao.AprDAOImpl;
import com.csc.fsg.life.pplus.arch.dao.ContedDAOImpl;
import com.csc.fsg.life.pplus.context.PPlusUserContext;
import com.csc.fsg.life.pplus.producer.bo.ProducerContEducationSegment;
import com.csc.fsg.life.security.BaseSecurityManager;
import com.csc.fsg.life.security.SecurityException;


@Service("producerAuthorizationContEducationService")

public class ProducerAuthorizationContEducationServiceImpl extends BusinessService
    implements ProducerAuthorizationContEducationService
{
	public ProducerAuthorizationContEducationServiceImpl() {
		eventId = "E0509";
	}
	
	//Inquires MasterCompanyCode and MasterAgentId from APR Table
	public AprModel getCmpnyCodeAgntId(AprModelImpl model,UserContext context)
	throws BusinessException
	{
		AprModel result = new AprModelImpl();
			
		try
		{
			AprDAOImpl dao = new AprDAOImpl(context);
			result = dao.selectByCompanyCodeAgentId(model);
		}
		catch (DataAccessException e)
		{
			throw new BusinessServiceException(e.getMostSpecificCause().getMessage());
		}
		
		if (result == null)
			result = new AprModelImpl();
		
		return result;
	}
	
	//Inquires Index
	public List<ContedModel> getContedIndex(ContedModelImpl model, UserContext context)
	throws BusinessException
	{
		List<ContedModel> result = null;
	
		try
		{
			ContedDAOImpl dao = new ContedDAOImpl(context);
			result = dao.selectListFromCONTED(model);
		}
		catch (DataAccessException e)
		{
			throw new BusinessServiceException(e.getMostSpecificCause().getMessage());
		}
	
		if (result == null)
			result = new ArrayList<ContedModel>();
	
		return result;
}
	//Inquires Detail Fields
	public ContedModel getContedDetails(ContedModelImpl model,PPlusUserContext context)
	throws BusinessException
	{
		ContedModel result = new ContedModelImpl();
			
		try
		{
			ContedDAOImpl dao = new ContedDAOImpl(context);
			result = dao.selectByPrimaryKey(model);
		}
		catch (DataAccessException e)
		{
			throw new BusinessServiceException(e.getMostSpecificCause().getMessage());
		}
		
		if (result == null)
			result = new ContedModelImpl();
		
		return result;
	}
	
    
    // Add
    public void add(ServiceParam param, ProducerContEducationSegment producerContEducationSegment)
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
		smi.setEventName("ProducerAuthorizationContedService.add");
        smi.addInputObject(producerContEducationSegment);

		// invoke the event using Service Manager
    	invoke(param, smi);
    }
    
    // Update
    public void update(ServiceParam param, ProducerContEducationSegment producerContEducationSegment)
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
        smi.addInputObject(producerContEducationSegment);

		// invoke the event using Service Manager
    	invoke(param, smi);
    }
    
    // Delete
    public void delete(ServiceParam param, ProducerContEducationSegment producerContEducationSegment)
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
        smi.addInputObject(producerContEducationSegment);
		
		// invoke the event using Service Manager
    	invoke(param, smi);
    }
}
