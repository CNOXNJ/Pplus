package com.csc.fsg.life.pplus.arch.service;

import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.dao.DataAccessException;

import com.csc.fsg.life.biz.exception.BusinessException;
import com.csc.fsg.life.biz.meta.ServiceMetaData;
import com.csc.fsg.life.biz.service.BusinessService;
import com.csc.fsg.life.biz.service.BusinessServiceException;
import com.csc.fsg.life.biz.service.ServiceManagerException;
import com.csc.fsg.life.biz.service.ServiceManagerInput;
import com.csc.fsg.life.biz.service.ServiceManagerResult;
import com.csc.fsg.life.biz.service.ServiceParam;
import com.csc.fsg.life.context.UserContext;
import com.csc.fsg.life.pplus.arch.bo.AcrHindexModel;
import com.csc.fsg.life.pplus.arch.bo.AprModel;
import com.csc.fsg.life.pplus.arch.bo.InquiryRequest;
import com.csc.fsg.life.pplus.arch.dao.AcrHindexDAO;
import com.csc.fsg.life.pplus.arch.dao.AcrHindexDAOImpl;
import com.csc.fsg.life.pplus.arch.dao.AprDAO;
import com.csc.fsg.life.pplus.arch.dao.AprDAOImpl;
import com.csc.fsg.life.pplus.policy.bo.AgentCommission;



@Service("agreementInquiryMaintenanceService")
public class AgreementInquiryMaintenanceServiceImpl extends BusinessService
    implements AgreementInquiryMaintenanceService
{

	public AgreementInquiryMaintenanceServiceImpl() {
		eventId = "E0029";
	}
    
    // Inquire
    public Object inquire(ServiceParam param, InquiryRequest inquiryRequest)
    	throws BusinessException, ServiceManagerException
    {
    	// build service manager input
      	
        ServiceManagerInput smi = new ServiceManagerInput(param, "E0036", this, ServiceManagerInput.EVENT_MODE_INQUIRY);
		smi.setEventName("AgreementInquiryMaintenanceService.inquire");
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
    
    // Inquire
    public Object inquireAgentCommission(ServiceParam param, InquiryRequest inquiryRequest)
    	throws BusinessException, ServiceManagerException
    {
    	// build service manager input
      	
        ServiceManagerInput smi = new ServiceManagerInput(param, eventId, this, ServiceManagerInput.EVENT_MODE_INQUIRY);
		smi.setEventName("AgreementInquiryMaintenanceService.inquire");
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
    public void add(ServiceParam param, AgentCommission agentCommission)
    	throws BusinessException, ServiceManagerException
    {
    	// build service manager input
       	
        ServiceManagerInput smi = new ServiceManagerInput(param, eventId, this, ServiceManagerInput.EVENT_MODE_ADD);
		smi.setEventName("AgreementInquiryMaintenanceService.add");
        smi.addInputObject(agentCommission);

		// invoke the event using Service Manager
    	invoke(param, smi);
    }
    
    // Update
    public void update(ServiceParam param, AgentCommission agentCommission)
    	throws BusinessException, ServiceManagerException
    {
    	// build service manager input
       	
        ServiceManagerInput smi = new ServiceManagerInput(param, eventId, this, ServiceManagerInput.EVENT_MODE_UPDATE);
		smi.setEventName("AgreementInquiryMaintenanceService.update");
        smi.addInputObject(agentCommission);

		// invoke the event using Service Manager
    	invoke(param, smi);
    }
    
    // Delete
    public void delete(ServiceParam param, AgentCommission agentCommission)
    	throws BusinessException, ServiceManagerException
    {
    	// build service manager input
   		
        ServiceManagerInput smi = new ServiceManagerInput(param, eventId, this, ServiceManagerInput.EVENT_MODE_DELETE);
		smi.setEventName("AgreementInquiryMaintenanceService.delete");
        smi.addInputObject(agentCommission);
		
		// invoke the event using Service Manager
    	invoke(param, smi);
    }
    
    public Object findActiveAcr(ServiceParam param, InquiryRequest inquiryRequest)
	throws BusinessException, ServiceManagerException
	{
		// build service manager input
	  	
	    ServiceManagerInput smi = new ServiceManagerInput(param, "E0186", this, ServiceManagerInput.EVENT_MODE_INQUIRY);
		smi.setEventName("AgreementInquiryMaintenanceService.findActiveAcr");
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
    
    //inquire 
    public List<AcrHindexModel> inquireACRHINDEX(AcrHindexModel model, UserContext context)
	throws DataAccessException
	{
    	List<AcrHindexModel> result = null;

		AcrHindexDAO acrHindexDao = getAcrHindexDAO(context);
		result = acrHindexDao.selectListFromAcrHindex(model);
	

		if (result == null)
			result = new ArrayList<AcrHindexModel>();

		return result;
	}
    
    public AprModel inquireTemplateNameFromAPR(AprModel model, UserContext context)
	throws DataAccessException
	{
    	AprModel result = null;

		AprDAO aprDao = getAprDAO(context);
		result = aprDao.selectTemplateNameFromAPR(model);

		return result;
    }
    
    private AprDAO getAprDAO(UserContext context) {
		return (new AprDAOImpl(context));
	}
    private AcrHindexDAO getAcrHindexDAO(UserContext context) {
		return (new AcrHindexDAOImpl(context));
	}

    @ServiceMetaData (eventType="INQUIRY")
	public Object uplineValidation(ServiceParam param, InquiryRequest inquiryRequest)
	throws BusinessException, ServiceManagerException
	{
// build service manager input
      	
        ServiceManagerInput smi = new ServiceManagerInput(param, "E0270", this, ServiceManagerInput.EVENT_MODE_INQUIRY);
		smi.setEventName("AgreementInquiryMaintenanceService.uplineValidation");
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
// SHK
	public List<AcrHindexModel> inquireHierarchy(AcrHindexModel model, UserContext context) throws DataAccessException {
		List<AcrHindexModel> result = getAcrHindexDAO(context).heierarchyListFromAcrHindex(model);
		if (result == null) {
			result = new ArrayList<AcrHindexModel>();
		}
		return result;
	}
// SHK
}
