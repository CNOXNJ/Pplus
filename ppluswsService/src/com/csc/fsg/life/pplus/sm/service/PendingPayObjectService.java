package com.csc.fsg.life.pplus.sm.service;

import com.csc.fsg.life.biz.copyobject.CopyObject;
import com.csc.fsg.life.biz.exception.BusinessException;
import com.csc.fsg.life.biz.service.ServiceParam;
import com.csc.fsg.life.pplus.arch.bo.InquiryRequest;
import com.csc.fsg.life.pplus.arch.copyobject.InquiryRequestCopyObject;
import com.csc.fsg.life.pplus.arch.service.PendingPayService;
import com.csc.fsg.life.pplus.producer.copyobject.ProducerPaymentRecordsCopyObject;
import com.csc.fsg.life.xg.copybook.output.CopybookData;
import com.csc.fsg.life.xg.sm.arch.XgObjectService;

public class PendingPayObjectService extends XgObjectService {
	protected PendingPayService service;

	public Object internalService(ServiceParam param) throws BusinessException {

		CopybookData cdata = (CopybookData) getCopybookData().get(0);
		CopyObject copyObject = getCopyObject(cdata.getName(), param.getUserContext(), cdata.getByteArray());
		
		// get the key data to pass as input to the service
		InquiryRequest taxIdKey =(InquiryRequestCopyObject)copyObject; 
		

		
		ProducerPaymentRecordsCopyObject records =(ProducerPaymentRecordsCopyObject)service.inquire(param, taxIdKey);
		
		
		return records;
	}

	/**
	 * Gets the service.
	 * 
	 * @return the service
	 */
	public PendingPayService getService() {

		return service;
	}

	/**
	 * Sets the service.
	 * 
	 * @param service the new service
	 */
	public void setService(PendingPayService service) {

		this.service = service;
	}
}

