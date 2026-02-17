package com.csc.fsg.life.pplus.arch.service;

import java.util.ArrayList;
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
import com.csc.fsg.life.pplus.arch.bo.InquiryRequest;
import com.csc.fsg.life.pplus.arch.bo.NpadModel;
import com.csc.fsg.life.pplus.arch.dao.NpadDAO;
import com.csc.fsg.life.pplus.arch.dao.NpadDAOImpl;



// business objects



@Service("producerSummaryService")
public class ProducerSummaryServiceImpl extends BusinessService
    implements ProducerSummaryService
{
	public List<NpadModel> inquireNPAD(NpadModel model, UserContext context)
		throws DataAccessException
	{
		List<NpadModel> result = null;

		NpadDAO  npadDAO = new NpadDAOImpl(context);
		result = npadDAO.selectListFromNPAD(model);
	
		if (result == null)
			result = new ArrayList<NpadModel>();
	
		return result;
	}
	
	public Object inquireProducerSummaryRecord(ServiceParam param, InquiryRequest inquiryRequest)
	throws BusinessException, ServiceManagerException{
		
		ServiceManagerInput smi = new ServiceManagerInput(param, "E0033", this, ServiceManagerInput.EVENT_MODE_INQUIRY);
		smi.setEventName("ProducerSummaryService.inquire");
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

}
