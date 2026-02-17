package com.csc.fsg.life.pplus.arch.service;

import com.csc.fsg.life.biz.exception.BusinessException;
import com.csc.fsg.life.biz.meta.ServiceMetaData;
import com.csc.fsg.life.biz.service.Service;
import com.csc.fsg.life.biz.service.ServiceManagerException;
import com.csc.fsg.life.biz.service.ServiceParam;
import com.csc.fsg.life.pplus.policy.bo.PolicyCommission;



@ServiceMetaData (functionalId="policy.maintenance.policysummary")
public interface PolicyGeneralService extends Service
{
	// Update
	@ServiceMetaData (eventType="UPDATE")
    public void update(ServiceParam param, PolicyCommission policyCommission)
    	throws BusinessException, ServiceManagerException;
}
