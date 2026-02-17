package com.csc.fsg.life.pplus.arch.service;

import com.csc.fsg.life.biz.exception.BusinessException;
import com.csc.fsg.life.biz.meta.ServiceMetaData;
import com.csc.fsg.life.biz.service.Service;
import com.csc.fsg.life.biz.service.ServiceManagerException;
import com.csc.fsg.life.biz.service.ServiceParam;
import com.csc.fsg.life.pplus.arch.bo.Contracts;
import com.csc.fsg.life.pplus.arch.bo.InquiryRequest;



@ServiceMetaData (functionalId="producer.maintenance.contracts")
public interface ContractsMaintenanceService extends Service
{
    
	// Inquire Contracts
	@ServiceMetaData (eventType="INQUIRY")
    public Object inquireContracts(ServiceParam param, InquiryRequest inquiryRequest)
    	throws BusinessException, ServiceManagerException;

	// Inquire Contract
	@ServiceMetaData (eventType="INQUIRY")
    public Object inquireContract(ServiceParam param, InquiryRequest inquiryRequest)
    	throws BusinessException, ServiceManagerException;
    
    // Add
	@ServiceMetaData (eventType="ADD")
    public void add(ServiceParam param, Contracts contracts)
    	throws BusinessException, ServiceManagerException;
    
    // Update
	@ServiceMetaData (eventType="UPDATE")
    public void update(ServiceParam param, Contracts contracts)
    	throws BusinessException, ServiceManagerException;
    
    // Delete
	@ServiceMetaData (eventType="DELETE")
    public void delete(ServiceParam param, Contracts contracts)
    	throws BusinessException, ServiceManagerException;
}
