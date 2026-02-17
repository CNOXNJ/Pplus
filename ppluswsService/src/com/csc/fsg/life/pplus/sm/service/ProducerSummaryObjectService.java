package com.csc.fsg.life.pplus.sm.service;

import com.csc.fsg.life.biz.copyobject.CopyObject;
import com.csc.fsg.life.biz.exception.BusinessException;
import com.csc.fsg.life.biz.service.ServiceParam;
import com.csc.fsg.life.pplus.arch.bo.InquiryRequest;
import com.csc.fsg.life.pplus.arch.copyobject.InquiryRequestCopyObject;
import com.csc.fsg.life.pplus.arch.service.ProducerSummaryService;
import com.csc.fsg.life.pplus.producer.bo.ProducerSummaryRecord;
import com.csc.fsg.life.pplus.producer.copyobject.ProducerSummaryRecordCopyObject;
import com.csc.fsg.life.xg.copybook.output.CopybookData;
import com.csc.fsg.life.xg.sm.arch.XgObjectService;

/**
 * The Class ProducerSummaryObjectService.
 */
public class ProducerSummaryObjectService extends XgObjectService {

	protected ProducerSummaryService service;
	
	public Object internalService(ServiceParam param) throws BusinessException {
		
		CopybookData cdata = (CopybookData) getCopybookData().get(0);
		CopyObject copyObject = getCopyObject(cdata.getName(), param.getUserContext(), cdata.getByteArray());
		
		InquiryRequest inquiryRequest =(InquiryRequestCopyObject)copyObject;
		ProducerSummaryRecord producerSummaryRecord =(ProducerSummaryRecordCopyObject)service.inquireProducerSummaryRecord(param, inquiryRequest);
			
		return producerSummaryRecord;
	}

	/**
	 * Gets the service.
	 * 
	 * @return the service
	 */
	public ProducerSummaryService getService() {

		return service;
	}

	/**
	 * Sets the service.
	 * 
	 * @param service the new service
	 */
	public void setService(ProducerSummaryService service) {

		this.service = service;
	}
}
