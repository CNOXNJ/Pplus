package com.csc.fsg.life.pplus.arch.service;

import com.csc.fsg.life.biz.exception.BusinessException;
import com.csc.fsg.life.biz.meta.ServiceMetaData;
import com.csc.fsg.life.biz.service.Service;
import com.csc.fsg.life.biz.service.ServiceManagerException;
import com.csc.fsg.life.biz.service.ServiceParam;
import com.csc.fsg.life.pplus.policy.bo.RepositionTrx;

import com.csc.fsg.life.security.SecurityException;
import com.csc.fsg.life.pplus.arch.bo.RtrxModel;
import com.csc.fsg.life.context.UserContext;
import org.springframework.dao.DataAccessException;


@ServiceMetaData (functionalId="policy.maintenance.policyreposition")
public interface PolicyRepositionService extends Service
{
    
    // Add
	@ServiceMetaData (eventType="ADD")
    public void add(ServiceParam param, RepositionTrx repositionTrx)
    	throws BusinessException, ServiceManagerException;
    
    // Delete
	@ServiceMetaData (eventType="DELETE")
    public void update(ServiceParam param, RepositionTrx repositionTrx)
    	throws BusinessException, ServiceManagerException;
    
	@ServiceMetaData (eventType="UPDATE")
    public void updateTrxFromRtrx(RtrxModel model, UserContext context)
	throws DataAccessException,SecurityException;
}
