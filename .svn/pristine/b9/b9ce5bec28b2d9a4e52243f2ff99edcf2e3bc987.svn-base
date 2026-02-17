package com.csc.fsg.life.pplus.arch.service;

import com.csc.fsg.life.biz.exception.BusinessException;
import com.csc.fsg.life.biz.meta.ServiceMetaData;
import com.csc.fsg.life.biz.service.Service;
import com.csc.fsg.life.biz.service.ServiceManagerException;
import com.csc.fsg.life.biz.service.ServiceParam;
import com.csc.fsg.life.pplus.arch.bo.InquiryRequest;
import com.csc.fsg.life.pplus.policy.bo.PlanInfo;



@ServiceMetaData (functionalId="policy.case.maintenance")
public interface CaseInfoService extends Service
{
	// Overloaded Inquire
	@ServiceMetaData (eventType="INQUIRY")
	public Object inquire(ServiceParam param, InquiryRequest inquiryRequest)
	throws BusinessException, ServiceManagerException;

   // Overloaded Add
	@ServiceMetaData (eventType="ADD")
    public void add(ServiceParam param, PlanInfo planInfo)
    	throws BusinessException, ServiceManagerException;
    
    // Overloaded Update
	@ServiceMetaData (eventType="UPDATE")
    public void update(ServiceParam param, PlanInfo planInfo)
    	throws BusinessException, ServiceManagerException;
   
    // Overloaded Delete
	@ServiceMetaData (eventType="DELETE")
    public void delete(ServiceParam param, PlanInfo planInfo)
    	throws BusinessException, ServiceManagerException;
    
}
