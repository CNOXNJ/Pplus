package com.csc.fsg.life.pplus.arch.service;

import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.dao.DataAccessException;

import com.csc.fsg.life.biz.exception.BusinessException;
import com.csc.fsg.life.biz.service.BusinessService;
import com.csc.fsg.life.biz.service.ServiceManagerException;
import com.csc.fsg.life.biz.service.ServiceManagerInput;
import com.csc.fsg.life.biz.service.ServiceManagerResult;
import com.csc.fsg.life.biz.service.ServiceParam;
import com.csc.fsg.life.context.UserContext;
import com.csc.fsg.life.pplus.arch.bo.PayeeModel;
import com.csc.fsg.life.pplus.arch.dao.PayeeDAO;
import com.csc.fsg.life.pplus.arch.dao.PayeeDAOImpl;
import com.csc.fsg.life.pplus.producer.bo.BalanceAdjustment;
import com.csc.fsg.life.pplus.producer.bo.FinancialMaintenance;
import com.csc.fsg.life.pplus.producer.bo.PreCalculatedAdjustment;



@Service("prodAdjustmentsService")
public class ProdAdjustmentsServiceImpl extends BusinessService
    implements ProdAdjustmentsService
{

	public ProdAdjustmentsServiceImpl() {
		eventId = "E0191";
	}

    // Add
    public void addPreCalc(ServiceParam param, PreCalculatedAdjustment preCalculatedAdjustment)
    	throws BusinessException, ServiceManagerException
    {
    	// build service manager input
       	
        ServiceManagerInput smi = new ServiceManagerInput(param, "E0216", this, ServiceManagerInput.EVENT_MODE_ADD);
		smi.setEventName("PreCalcAdjustmentsService.add");
        smi.addInputObject(preCalculatedAdjustment);

		// invoke the event using Service Manager
    	invoke(param, smi);
    }
    
    // Update
    public void updatePreCalc(ServiceParam param, PreCalculatedAdjustment preCalculatedAdjustment)
    	throws BusinessException, ServiceManagerException
    {
    	// build service manager input
       	
        ServiceManagerInput smi = new ServiceManagerInput(param, "E0216", this, ServiceManagerInput.EVENT_MODE_UPDATE);
		smi.setEventName("PreCalcAdjustmentsService.update");
        smi.addInputObject(preCalculatedAdjustment);

		// invoke the event using Service Manager
    	invoke(param, smi);
    }
    
    // Delete
    public void deletePreCalc(ServiceParam param, PreCalculatedAdjustment preCalculatedAdjustment)
    	throws BusinessException, ServiceManagerException
    {
    	// build service manager input
   		
        ServiceManagerInput smi = new ServiceManagerInput(param, "E0216", this, ServiceManagerInput.EVENT_MODE_DELETE);
		smi.setEventName("PreCalcAdjustmentsService.delete");
        smi.addInputObject(preCalculatedAdjustment);
		
		// invoke the event using Service Manager
    	invoke(param, smi);
    }
    
    // Add
    public void addFinMain(ServiceParam param, FinancialMaintenance financialMaintenance)
    	throws BusinessException, ServiceManagerException
    {
    	// build service manager input
       	
        ServiceManagerInput smi = new ServiceManagerInput(param, "E0192", this, ServiceManagerInput.EVENT_MODE_ADD);
		smi.setEventName("ProdFinMaintenanceService.add");
        smi.addInputObject(financialMaintenance);

		// invoke the event using Service Manager
    	invoke(param, smi);
    }
    
    // Update
    public void updateFinMain(ServiceParam param, FinancialMaintenance financialMaintenance)
    	throws BusinessException, ServiceManagerException
    {
    	// build service manager input
       	
        ServiceManagerInput smi = new ServiceManagerInput(param, "E0192", this, ServiceManagerInput.EVENT_MODE_UPDATE);
		smi.setEventName("ProdFinMaintenanceService.update");
        smi.addInputObject(financialMaintenance);

		// invoke the event using Service Manager
    	invoke(param, smi);
    }
    
    // Delete
    public void deleteFinMain(ServiceParam param, FinancialMaintenance financialMaintenance)
    	throws BusinessException, ServiceManagerException
    {
    	// build service manager input
   		
        ServiceManagerInput smi = new ServiceManagerInput(param, "E0192", this, ServiceManagerInput.EVENT_MODE_DELETE);
		smi.setEventName("ProdFinMaintenanceService.delete");
        smi.addInputObject(financialMaintenance);
		
		// invoke the event using Service Manager
    	invoke(param, smi);
    }

    //Add
    public void addBalAdj(ServiceParam param, BalanceAdjustment balanceAdjustment)
    	throws BusinessException, ServiceManagerException
    {
    	// build service manager input
       	
        ServiceManagerInput smi = new ServiceManagerInput(param, eventId, this, ServiceManagerInput.EVENT_MODE_ADD);
		smi.setEventName("FinBalAdjService.add");
        smi.addInputObject(balanceAdjustment);

		// invoke the event using Service Manager
    	invoke(param, smi);
    }
    
    //Update
    public void updateBalAdj(ServiceParam param, BalanceAdjustment balanceAdjustment)
    	throws BusinessException, ServiceManagerException
    {
    	// build service manager input
       	
        ServiceManagerInput smi = new ServiceManagerInput(param, eventId, this, ServiceManagerInput.EVENT_MODE_UPDATE);
		smi.setEventName("FinBalAdjService.update");
        smi.addInputObject(balanceAdjustment);

		// invoke the event using Service Manager
    	invoke(param, smi);
    }
    
    //Delete
    public void deleteBalAdj(ServiceParam param, BalanceAdjustment balanceAdjustment)
    	throws BusinessException, ServiceManagerException
    {
    	// build service manager input
   		
        ServiceManagerInput smi = new ServiceManagerInput(param, eventId, this, ServiceManagerInput.EVENT_MODE_DELETE);
		smi.setEventName("FinBalAdjService.delete");
        smi.addInputObject(balanceAdjustment);
		
		// invoke the event using Service Manager
    	invoke(param, smi);
    }
    
    // Inquire PAYEE
	public List<PayeeModel> inquirePAYEE(PayeeModel model, UserContext context)
	throws DataAccessException
	{
		List<PayeeModel> result = null;

		PayeeDAO payeeDAO = getPayeeDAO(context);
		result = payeeDAO.selectListFromPAYEE(model);
		
		if (result == null)
			result = new ArrayList<PayeeModel>();

		return result;
	}
	private PayeeDAO getPayeeDAO(UserContext context) {
		return (new PayeeDAOImpl(context));
	}
}
