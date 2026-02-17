package com.csc.fsg.life.pplus.arch.service;

import com.csc.fsg.life.biz.exception.BusinessException;
import com.csc.fsg.life.biz.meta.ServiceMetaData;
import com.csc.fsg.life.biz.service.Service;
import com.csc.fsg.life.biz.service.ServiceManagerException;
import com.csc.fsg.life.biz.service.ServiceParam;
import com.csc.fsg.life.pplus.arch.bo.InquiryRequest;
import com.csc.fsg.life.pplus.producer.bo.License;
import com.csc.fsg.life.pplus.producer.bo.LicenseNum;

// business objects
@ServiceMetaData (functionalId="producer.maintenance.licenses")
public interface LicenseDetailService extends Service {

	// Inquire
	@ServiceMetaData (eventType="INQUIRY")
	public Object inquireLicenses(ServiceParam param, InquiryRequest inquiryRequest)
			throws BusinessException, ServiceManagerException;

	// Inquire
	@ServiceMetaData (eventType="INQUIRY")
	public Object inquireLicense(ServiceParam param, InquiryRequest inquiryRequest)
			throws BusinessException, ServiceManagerException;

	// Add
	@ServiceMetaData (eventType="ADD")
	public void add(ServiceParam param, License license)
			throws BusinessException, ServiceManagerException;

	// Update
	@ServiceMetaData (eventType="UPDATE")
	public void update(ServiceParam param, License license)
			throws BusinessException, ServiceManagerException;

	// Delete
	@ServiceMetaData (eventType="DELETE")
	public void delete(ServiceParam param, License license)
			throws BusinessException, ServiceManagerException;
	
	//Update License Number
	@ServiceMetaData (eventType="UPDATE")
	public void updateLicNum(ServiceParam param, LicenseNum licenseNum)
			throws BusinessException, ServiceManagerException;
}
