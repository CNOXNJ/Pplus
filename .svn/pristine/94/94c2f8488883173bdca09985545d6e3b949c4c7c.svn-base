package com.csc.fsg.life.pplus.arch.service;

import java.util.List;

import org.springframework.dao.DataAccessException;

import com.csc.fsg.life.biz.exception.BusinessException;
import com.csc.fsg.life.biz.meta.ServiceMetaData;
import com.csc.fsg.life.biz.service.Service;
import com.csc.fsg.life.biz.service.ServiceManagerException;
import com.csc.fsg.life.biz.service.ServiceParam;
import com.csc.fsg.life.context.UserContext;
import com.csc.fsg.life.pplus.arch.bo.CovcommModel;
import com.csc.fsg.life.pplus.arch.bo.PcrModel;
import com.csc.fsg.life.pplus.arch.bo.Pcrs1Model;
import com.csc.fsg.life.pplus.policy.bo.PaymentTransaction;
import com.csc.fsg.life.security.SecurityException;
import com.csc.fsg.life.pplus.arch.bo.RtrxModel;



@ServiceMetaData (functionalId="policy.maintenance.policydeposit")
public interface PolicyDepositsService extends Service
{
	// Add
	@ServiceMetaData (eventType="ADD")
    public void add(ServiceParam param, PaymentTransaction  paymentTransaction)
    	throws BusinessException, ServiceManagerException;
    
    // Update
	@ServiceMetaData (eventType="UPDATE")
    public void update(ServiceParam param, PaymentTransaction paymentTransaction)
    	throws BusinessException, ServiceManagerException;
    
    // Inquire COVCOMM
    @ServiceMetaData (eventType="INQUIRY")
	public List<CovcommModel> inquireCOVCOMM(CovcommModel covcommModel, UserContext context)
	throws DataAccessException;
	
	// Inquire PCRS1
	@ServiceMetaData (eventType="INQUIRY")
	public List<Pcrs1Model> inquirePCRS1(Pcrs1Model pcrs1Model, UserContext context)
	throws DataAccessException;
	
	@ServiceMetaData (eventType="INQUIRY")
	public List <PcrModel> selectListFromPCR(PcrModel model, UserContext context)
	throws DataAccessException;
	
	@ServiceMetaData (eventType="DELETE")
    public void updateTrxFromRtrx(RtrxModel model, UserContext context)
	throws DataAccessException,SecurityException;
	
}
