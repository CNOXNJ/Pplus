package com.csc.fsg.life.pplus.arch.service;

import com.csc.fsg.life.biz.exception.BusinessException;
import com.csc.fsg.life.biz.meta.ServiceMetaData;
import com.csc.fsg.life.biz.service.Service;
import com.csc.fsg.life.biz.service.ServiceManagerException;
import com.csc.fsg.life.biz.service.ServiceParam;
import com.csc.fsg.life.context.UserContext;
import com.csc.fsg.life.pplus.arch.bo.ApayModel;
import com.csc.fsg.life.pplus.arch.bo.AprpfModel;
import com.csc.fsg.life.pplus.arch.bo.InquiryRequest;



@ServiceMetaData (functionalId="producer.financial.pendingpay")
public interface PendingPayService extends Service
{
    
	// Inquire
	@ServiceMetaData (eventType="INQUIRY")
    public Object inquire(ServiceParam param, InquiryRequest inquiryRequest)
    	throws BusinessException, ServiceManagerException;
	
	//Inquire next scheduled date from Aprpf Table
	public AprpfModel getNextPayDate(AprpfModel model,
			UserContext context) throws BusinessException;
// SHK
	public ApayModel getNetPayAmount(ApayModel model, UserContext context) throws BusinessException;
// SHK
}
