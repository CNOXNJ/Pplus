package com.csc.fsg.life.pplus.arch.service;

import com.csc.fsg.life.biz.exception.BusinessException;
import com.csc.fsg.life.biz.meta.ServiceMetaData;
import com.csc.fsg.life.biz.service.Service;
import com.csc.fsg.life.biz.service.ServiceManagerException;
import com.csc.fsg.life.biz.service.ServiceParam;
import com.csc.fsg.life.pplus.arch.bo.InquiryRequest;
import com.csc.fsg.life.pplus.producer.bo.Notepad;



@ServiceMetaData (functionalId="office.maintenance.officenotepad")
public interface OfficeNotepadService extends Service
{
    
	// InquireNotepads
	@ServiceMetaData (eventType="INQUIRY")
    public Object inquireNotepads(ServiceParam param, InquiryRequest inquiryRequest)
    	throws BusinessException, ServiceManagerException;

	// InquireNotepad
	@ServiceMetaData (eventType="INQUIRY")
    public Object inquireNotepad(ServiceParam param, InquiryRequest inquiryRequest)
    	throws BusinessException, ServiceManagerException;

    // Add
	@ServiceMetaData (eventType="ADD")
    public void add(ServiceParam param, Notepad notepad)
    	throws BusinessException, ServiceManagerException;
    
    // Update
	@ServiceMetaData (eventType="UPDATE")
    public void update(ServiceParam param, Notepad notepad)
    	throws BusinessException, ServiceManagerException;
    
    // Delete
	@ServiceMetaData (eventType="DELETE")
    public void delete(ServiceParam param, Notepad notepad)
    	throws BusinessException, ServiceManagerException;
}
