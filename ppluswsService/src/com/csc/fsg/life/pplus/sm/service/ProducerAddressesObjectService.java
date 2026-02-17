package com.csc.fsg.life.pplus.sm.service;

import com.csc.fsg.life.biz.copyobject.CopyObject;
import com.csc.fsg.life.biz.exception.BusinessException;
import com.csc.fsg.life.biz.service.ServiceParam;
import com.csc.fsg.life.pplus.arch.bo.InquiryRequest;
import com.csc.fsg.life.pplus.arch.copyobject.InquiryRequestCopyObject;
import com.csc.fsg.life.pplus.arch.service.OfficeMaintenanceMultiAddressService;
import com.csc.fsg.life.pplus.producer.bo.AddressMain;
import com.csc.fsg.life.pplus.producer.copyobject.AddressMainCopyObject;
import com.csc.fsg.life.xg.copybook.output.CopybookData;
import com.csc.fsg.life.xg.sm.arch.XgObjectService;

public class ProducerAddressesObjectService extends XgObjectService{

protected OfficeMaintenanceMultiAddressService service;
	
	public Object internalService(ServiceParam param) throws BusinessException {
		
		CopybookData cdata = (CopybookData) getCopybookData().get(0);
		CopyObject copyObject = getCopyObject(cdata.getName(), param.getUserContext(), cdata.getByteArray());
		
		InquiryRequest inquiryRequest =(InquiryRequestCopyObject)copyObject;
		inquiryRequest.setAddressRecordType(Long.valueOf(01));
		AddressMain addressMain =(AddressMainCopyObject)service.inquireAddresses(param, inquiryRequest);
			
		return addressMain;
	}

	/**
	 * Gets the service.
	 * 
	 * @return the service
	 */
	public OfficeMaintenanceMultiAddressService getService() {

		return service;
	}

	/**
	 * Sets the service.
	 * 
	 * @param service the new service
	 */
	public void setService(OfficeMaintenanceMultiAddressService service) {

		this.service = service;
	}
}
