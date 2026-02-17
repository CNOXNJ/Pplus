package com.csc.fsg.life.pplus.arch.service;

import com.csc.fsg.life.biz.exception.BusinessException;
import com.csc.fsg.life.biz.meta.ServiceMetaData;
import com.csc.fsg.life.biz.service.Service;
import com.csc.fsg.life.biz.service.ServiceManagerException;
import com.csc.fsg.life.biz.service.ServiceParam;
import com.csc.fsg.life.pplus.arch.bo.InquiryRequest;
import com.csc.fsg.life.pplus.policy.bo.PolicyCommission;
import com.csc.fsg.life.pplus.policy.bo.PolicyCoverageInqCoverageIoArea;



@ServiceMetaData (functionalId="policy.maintenance.policycoverage")
public interface PolicyCoverageService extends Service
{
    
	// Inquire
	@ServiceMetaData (eventType="INQUIRY")
    public Object inquire(ServiceParam param, InquiryRequest inquiryRequest )
    	throws BusinessException, ServiceManagerException;
// SHK 10/29/2014 146056
	public void update(ServiceParam param, PolicyCoverageInqCoverageIoArea policyCoverageInqCoverageIoArea)
        	throws BusinessException, ServiceManagerException;
// SHK 10/29/2014 146056
}
