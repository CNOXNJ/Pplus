package com.csc.fsg.life.pplus.arch.service;

import java.util.List;

import org.springframework.dao.DataAccessException;

import com.csc.fsg.life.biz.exception.BusinessException;
import com.csc.fsg.life.biz.meta.ServiceMetaData;
import com.csc.fsg.life.biz.service.Service;
import com.csc.fsg.life.biz.service.ServiceManagerException;
import com.csc.fsg.life.biz.service.ServiceParam;
import com.csc.fsg.life.context.UserContext;
import com.csc.fsg.life.pplus.arch.bo.PayeeModel;
import com.csc.fsg.life.pplus.producer.bo.BalanceAdjustment;
import com.csc.fsg.life.pplus.producer.bo.FinancialMaintenance;
import com.csc.fsg.life.pplus.producer.bo.PreCalculatedAdjustment;

@ServiceMetaData (functionalId="producer.financial.adjustment")
public interface ProdAdjustmentsService extends Service
{
    // Add PreCalc
	@ServiceMetaData (eventType="ADD")
	public void addPreCalc(ServiceParam param,PreCalculatedAdjustment preCalculatedAdjustment)
	throws BusinessException, ServiceManagerException;

    // Update PreCalc
	@ServiceMetaData (eventType="UPDATE")
	public void updatePreCalc(ServiceParam param,PreCalculatedAdjustment preCalculatedAdjustment)
	throws BusinessException, ServiceManagerException;
    
    // Delete PreCalc
	@ServiceMetaData (eventType="DELETE")
 	public void deletePreCalc(ServiceParam param,PreCalculatedAdjustment preCalculatedAdjustment)
		throws BusinessException, ServiceManagerException;

    // Add Fin Main
	@ServiceMetaData (eventType="ADD")
	public void addFinMain(ServiceParam param,FinancialMaintenance financialMaintenance)
	throws BusinessException, ServiceManagerException;

    // Update Fin Main
	@ServiceMetaData (eventType="UPDATE")
	public void updateFinMain(ServiceParam param,FinancialMaintenance financialMaintenance)
	throws BusinessException, ServiceManagerException;

	// Delete Fin Main
	@ServiceMetaData (eventType="DELETE")
	public void deleteFinMain(ServiceParam param,FinancialMaintenance financialMaintenance)
		throws BusinessException, ServiceManagerException;

	// Add Bal Adj
	@ServiceMetaData (eventType="ADD")
	public void addBalAdj(ServiceParam param,BalanceAdjustment balanceAdjustment)
	throws BusinessException, ServiceManagerException;

    // Update Bal Adj
	@ServiceMetaData (eventType="UPDATE")
	public void updateBalAdj(ServiceParam param,BalanceAdjustment balanceAdjustment)
	throws BusinessException, ServiceManagerException;

	// Delete Bal Adj
	@ServiceMetaData (eventType="DELETE")
	public void deleteBalAdj(ServiceParam param,BalanceAdjustment balanceAdjustment)
		throws BusinessException, ServiceManagerException;
	
	// Inquire PAYEE
	@ServiceMetaData (eventType="INQUIRY")
	public List<PayeeModel> inquirePAYEE(PayeeModel model, UserContext context)
	throws DataAccessException;
}
