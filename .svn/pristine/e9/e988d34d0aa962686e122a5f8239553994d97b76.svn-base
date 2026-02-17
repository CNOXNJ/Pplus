package com.csc.fsg.life.pplus.arch.service;

import com.csc.fsg.life.biz.exception.BusinessException;
import com.csc.fsg.life.biz.meta.ServiceMetaData;
import com.csc.fsg.life.biz.service.Service;
import com.csc.fsg.life.biz.service.ServiceManagerException;
import com.csc.fsg.life.biz.service.ServiceParam;
import com.csc.fsg.life.pplus.arch.bo.InquiryRequest;



@ServiceMetaData (functionalId="producer.taxid.producerlist")
public interface TaxIdSearchService extends Service
{	
	@ServiceMetaData (eventType="INQUIRY")
	public Object getAgentByTaxId(ServiceParam param, InquiryRequest inquiryRequest)
	throws BusinessException, ServiceManagerException;
}
