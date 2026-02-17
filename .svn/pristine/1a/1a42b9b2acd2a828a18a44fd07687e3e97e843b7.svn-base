package com.csc.fsg.life.pplus.arch.service;

import com.csc.fsg.life.biz.exception.BusinessException;
import com.csc.fsg.life.biz.meta.ServiceMetaData;


// business objects
import com.csc.fsg.life.biz.service.Service;
import com.csc.fsg.life.biz.service.ServiceManagerException;
import com.csc.fsg.life.biz.service.ServiceParam;
import com.csc.fsg.life.pplus.arch.bo.InquiryRequest;
import com.csc.fsg.life.pplus.policy.bo.AdvanceBalanceAdjustmentTrx;
import com.csc.fsg.life.security.SecurityException;
import com.csc.fsg.life.pplus.arch.bo.RtrxModel;
import com.csc.fsg.life.context.UserContext;
import org.springframework.dao.DataAccessException;



@ServiceMetaData (functionalId="policy.maintenance.policyadvances")
public interface PolicyAdvancesService extends Service
{
    
	// Inquire
	@ServiceMetaData (eventType="INQUIRY")
    public Object inquire(ServiceParam param, InquiryRequest inquiryRequest)
    	throws BusinessException, ServiceManagerException;
    
    // Update
	@ServiceMetaData (eventType="UPDATE")
    public void update(ServiceParam param, AdvanceBalanceAdjustmentTrx advanceBalanceAdjustmentTrx)
    	throws BusinessException, ServiceManagerException;
    
    // Add
	@ServiceMetaData (eventType="ADD")
    public void add(ServiceParam param, AdvanceBalanceAdjustmentTrx advanceBalanceAdjustmentTrx)
    	throws BusinessException, ServiceManagerException;
    
    // Delete
	@ServiceMetaData (eventType="DELETE")
    public void delete(ServiceParam param, AdvanceBalanceAdjustmentTrx advanceBalanceAdjustmentTrx)
    	throws BusinessException, ServiceManagerException;
	
	@ServiceMetaData (eventType="UPDATE")
    public void updateTrxFromRtrx(RtrxModel model, UserContext context)
	throws DataAccessException,SecurityException;
}
