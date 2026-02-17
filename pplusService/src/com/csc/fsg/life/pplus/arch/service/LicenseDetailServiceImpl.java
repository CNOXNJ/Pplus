package com.csc.fsg.life.pplus.arch.service;

import org.springframework.stereotype.Service;

import java.util.List;

import com.csc.fsg.life.biz.exception.BusinessException;
import com.csc.fsg.life.biz.service.BusinessService;
import com.csc.fsg.life.biz.service.BusinessServiceException;
import com.csc.fsg.life.biz.service.ServiceManagerException;
import com.csc.fsg.life.biz.service.ServiceManagerInput;
import com.csc.fsg.life.biz.service.ServiceManagerResult;
import com.csc.fsg.life.biz.service.ServiceParam;
import com.csc.fsg.life.pplus.arch.bo.InquiryRequest;
import com.csc.fsg.life.pplus.producer.bo.License;
import com.csc.fsg.life.pplus.producer.bo.LicenseNum;



// business objects



@Service("licenseDetailService")
public class LicenseDetailServiceImpl extends BusinessService
    implements LicenseDetailService
{

	public LicenseDetailServiceImpl() {
		eventId = "E0037";
	}
    
    // Inquire
    public Object inquireLicenses(ServiceParam param,  InquiryRequest inquiryRequest)
    	throws BusinessException, ServiceManagerException
    {
    	// build service manager input
      	
        ServiceManagerInput smi = new ServiceManagerInput(param, "E0038", this, ServiceManagerInput.EVENT_MODE_INQUIRY);
		smi.setEventName("LicenseDetailService.inquire");
        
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
    public Object inquireLicense(ServiceParam param, InquiryRequest inquiryRequest)
    	throws BusinessException, ServiceManagerException
    {
    	// build service manager input
      	
        ServiceManagerInput smi = new ServiceManagerInput(param, eventId, this, ServiceManagerInput.EVENT_MODE_INQUIRY);
		smi.setEventName("LicenseDetailService.inquire");
        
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
    public void add(ServiceParam param,  License license)
    	throws BusinessException, ServiceManagerException
    {
    	// build service manager input
       	
        ServiceManagerInput smi = new ServiceManagerInput(param, eventId, this, ServiceManagerInput.EVENT_MODE_ADD);
		smi.setEventName("LicenseDetailService.add");
        
        smi.addInputObject(license);

		// invoke the event using Service Manager
    	invoke(param, smi);
    }
    
    // Update
    public void update(ServiceParam param,  License license)
    	throws BusinessException, ServiceManagerException
    {
    	// build service manager input
       	
        ServiceManagerInput smi = new ServiceManagerInput(param, eventId, this, ServiceManagerInput.EVENT_MODE_UPDATE);
		smi.setEventName("LicenseDetailService.update");
        
        smi.addInputObject(license);

		// invoke the event using Service Manager
    	invoke(param, smi);
    }
    
    // Update
    public void updateLicNum(ServiceParam param,  LicenseNum licenseNum)
    	throws BusinessException, ServiceManagerException
    {
    	// build service manager input
       	
        ServiceManagerInput smi = new ServiceManagerInput(param, "E0503", this, ServiceManagerInput.EVENT_MODE_UPDATE);
		smi.setEventName("LicenseDetailService.update");
        
        smi.addInputObject(licenseNum);

		// invoke the event using Service Manager
    	invoke(param, smi);
    }

    public void delete(ServiceParam param,  License license)
    	throws BusinessException, ServiceManagerException
    {
    	// build service manager input
   		
        ServiceManagerInput smi = new ServiceManagerInput(param, eventId, this, ServiceManagerInput.EVENT_MODE_DELETE);
		smi.setEventName("LicenseDetailService.delete");
        
        smi.addInputObject(license);
		
		// invoke the event using Service Manager
    	invoke(param, smi);
    }
}
