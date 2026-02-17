package com.csc.fsg.life.pplus.arch.service;

import java.util.List;

import org.springframework.dao.DataAccessException;
import org.springframework.stereotype.Service;

import com.csc.fsg.life.biz.exception.BusinessException;
import com.csc.fsg.life.biz.service.BusinessService;
import com.csc.fsg.life.biz.service.BusinessServiceException;
import com.csc.fsg.life.biz.service.ServiceManagerException;
import com.csc.fsg.life.biz.service.ServiceManagerInput;
import com.csc.fsg.life.biz.service.ServiceManagerResult;
import com.csc.fsg.life.biz.service.ServiceParam;
import com.csc.fsg.life.context.UserContext;
import com.csc.fsg.life.pplus.arch.bo.ApayModel;
import com.csc.fsg.life.pplus.arch.bo.ApayModelImpl;
import com.csc.fsg.life.pplus.arch.bo.AprpfModel;
import com.csc.fsg.life.pplus.arch.bo.AprpfModelImpl;
import com.csc.fsg.life.pplus.arch.bo.InquiryRequest;
import com.csc.fsg.life.pplus.arch.dao.ApayDAO;
import com.csc.fsg.life.pplus.arch.dao.ApayDAOImpl;
import com.csc.fsg.life.pplus.arch.dao.AprpfDAOImpl;



@Service("pendingPayService")
public class PendingPayServiceImpl extends BusinessService
    implements PendingPayService
{

	public PendingPayServiceImpl() {
		eventId = "E0180";
	}
    
    // Inquire
    public Object inquire(ServiceParam param, InquiryRequest inquiryRequest)
    	throws BusinessException, ServiceManagerException
    {
    	// build service manager input
      	
        ServiceManagerInput smi = new ServiceManagerInput(param, eventId, this, ServiceManagerInput.EVENT_MODE_INQUIRY);
		smi.setEventName("PendingPayService.inquire");
        smi.addInputObject(inquiryRequest);

		// invoke the event using Service Manager
    	ServiceManagerResult result = invoke(param, smi);
    	
    	// verify that we have a result
        List returnObjects = result.getReturnObjects();
        if (returnObjects == null || returnObjects.size() == 0)
            throw new BusinessServiceException("No record found");
        
        // return the first return object
    	return returnObjects.get(0);
    }
    
  //Inquire next scheduled date from Aprpf Table
    public AprpfModel getNextPayDate(AprpfModel model,
			UserContext context) throws BusinessException {
    	AprpfModel result = new AprpfModelImpl();

		try {
			AprpfDAOImpl dao = new AprpfDAOImpl(context);
			result = dao.selectByPrimaryKey(model);

		} catch (DataAccessException e) {
			throw new BusinessServiceException(e.getMostSpecificCause()
					.getMessage());
		}

		/*
		 * if (result == null) result = new ApptloaModelImpl();
		 */

		return result;
	}
// SHK
    public ApayModel getNetPayAmount(ApayModel model, UserContext context) throws BusinessException {
		try {
			ApayDAO dao = new ApayDAOImpl(context);
			return dao.selectNetPendingPay(model);
		}
		catch (DataAccessException e) {
			throw new BusinessServiceException(e.getMostSpecificCause().getMessage());
		}
    }
// SHK
}
