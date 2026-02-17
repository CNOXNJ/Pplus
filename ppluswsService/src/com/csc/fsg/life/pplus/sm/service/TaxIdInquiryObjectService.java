package com.csc.fsg.life.pplus.sm.service;
import java.util.List;

import com.csc.fsg.life.biz.copyobject.CopyObject;
import com.csc.fsg.life.biz.exception.BusinessException;
import com.csc.fsg.life.biz.service.ServiceParam;
import com.csc.fsg.life.pplus.arch.bo.InquiryRequest;
import com.csc.fsg.life.pplus.arch.copyobject.InquiryRequestCopyObject;
import com.csc.fsg.life.pplus.arch.service.AgentProfileService;
import com.csc.fsg.life.pplus.arch.service.TaxIdSearchService;
import com.csc.fsg.life.pplus.context.PPlusUserContext;
import com.csc.fsg.life.pplus.producer.bo.AgentProfileProducerInfo;
import com.csc.fsg.life.pplus.producer.copyobject.AgentProfileProducerInfoCopyObject;
import com.csc.fsg.life.pplus.producer.copyobject.ProducerListCopyObject;
import com.csc.fsg.life.xg.copybook.output.CopybookData;
import com.csc.fsg.life.xg.sm.arch.XgObjectService;

/**
 * The Class TaxIdInquiryObjectService.
 */
public class TaxIdInquiryObjectService extends XgObjectService {

	protected TaxIdSearchService service;

	public Object internalService(ServiceParam param) throws BusinessException {

		CopybookData cdata = (CopybookData) getCopybookData().get(0);
		CopyObject copyObject = getCopyObject(cdata.getName(), param.getUserContext(), cdata.getByteArray());
		
		// get the key data to pass as input to the service
		InquiryRequest taxIdKey =(InquiryRequestCopyObject)copyObject; 
		

		
		ProducerListCopyObject agents =(ProducerListCopyObject)service.getAgentByTaxId(param, taxIdKey);
		

		return agents;
	}

	/**
	 * Gets the service.
	 * 
	 * @return the service
	 */
	public TaxIdSearchService getService() {

		return service;
	}

	/**
	 * Sets the service.
	 * 
	 * @param service the new service
	 */
	public void setService(TaxIdSearchService service) {

		this.service = service;
	}
}
