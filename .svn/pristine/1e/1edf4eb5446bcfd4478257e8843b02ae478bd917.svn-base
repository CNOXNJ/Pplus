package com.csc.fsg.life.pplus.arch.service;

import org.springframework.dao.DataAccessException;

import com.csc.fsg.life.biz.exception.BusinessException;
import com.csc.fsg.life.biz.meta.ServiceMetaData;
import com.csc.fsg.life.biz.service.Service;
import com.csc.fsg.life.biz.service.ServiceManagerException;
import com.csc.fsg.life.biz.service.ServiceParam;
import com.csc.fsg.life.context.UserContext;
import com.csc.fsg.life.pplus.arch.bo.RtrxModel;
import com.csc.fsg.life.pplus.arch.bo.TobroModel;
import com.csc.fsg.life.pplus.producer.bo.CoverageAddTrx;
import com.csc.fsg.life.pplus.producer.bo.PolicyAddTrx;
import com.csc.fsg.life.security.SecurityException;



@ServiceMetaData (functionalId="producer.correction.producercorrection")
public interface ProducerCorrectionService extends Service
{
    
    // Update EA
	@ServiceMetaData (eventType="UPDATE")
    public void updatePolicyAddTransaction(ServiceParam param, PolicyAddTrx policyAddTrx)
    	throws BusinessException, ServiceManagerException;
    
    // Delete EA
	@ServiceMetaData (eventType="DELETE")
    public void deletePolicyAddTransaction(ServiceParam param, PolicyAddTrx policyAddTrx)
    	throws BusinessException, ServiceManagerException;
    
    // Update GS
	@ServiceMetaData (eventType="UPDATE")
    public void updateCoverageAddTransaction(ServiceParam param, CoverageAddTrx coverageAddTrx)
    	throws BusinessException, ServiceManagerException;
    
    // Delete GS
	@ServiceMetaData (eventType="DELETE")
    public void deleteCoverageAddTransaction(ServiceParam param, CoverageAddTrx coverageAddTrx)
    	throws BusinessException, ServiceManagerException;
    
    // Inquire PAYEE
    @ServiceMetaData (eventType="INQUIRY")
	public TobroModel selectByPrimaryKey(TobroModel model, UserContext context)
	throws DataAccessException;
    
    @ServiceMetaData (eventType="UPDATE")
    public void updateTrxFromRtrx(RtrxModel model, UserContext context)
	throws DataAccessException,SecurityException;
    
}
