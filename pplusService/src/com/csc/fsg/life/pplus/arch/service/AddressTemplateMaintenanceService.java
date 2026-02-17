package com.csc.fsg.life.pplus.arch.service;

import com.csc.fsg.life.biz.exception.BusinessException;
import com.csc.fsg.life.biz.meta.ServiceMetaData;
import com.csc.fsg.life.biz.service.Service;
import com.csc.fsg.life.biz.service.ServiceManagerException;
import com.csc.fsg.life.biz.service.ServiceParam;
import com.csc.fsg.life.pplus.arch.bo.InquiryRequest;
import com.csc.fsg.life.pplus.producer.bo.AddressDetail;



@ServiceMetaData (functionalId="general.maintenance.address")
public interface AddressTemplateMaintenanceService extends Service
{
    
	// Inquire
	@ServiceMetaData (eventType="INQUIRY")
    public Object inquire(ServiceParam param, InquiryRequest inquiryRequest)
    	throws BusinessException, ServiceManagerException;
    
    // Add
	@ServiceMetaData (eventType="ADD")
    public void add(ServiceParam param, AddressDetail addressDetail)
    	throws BusinessException, ServiceManagerException;
    
    // Update
	@ServiceMetaData (eventType="UPDATE")
    public void update(ServiceParam param, AddressDetail addressDetail)
    	throws BusinessException, ServiceManagerException;
    
    // Delete
	@ServiceMetaData (eventType="DELETE")
    public void delete(ServiceParam param, AddressDetail addressDetail)
    	throws BusinessException, ServiceManagerException;
}
