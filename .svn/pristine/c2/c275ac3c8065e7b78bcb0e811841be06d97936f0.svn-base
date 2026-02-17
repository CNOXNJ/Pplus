package com.csc.fsg.life.pplus.arch.service;

import com.csc.fsg.life.biz.exception.BusinessException;
import com.csc.fsg.life.biz.meta.ServiceMetaData;
import com.csc.fsg.life.biz.service.Service;
import com.csc.fsg.life.biz.service.ServiceManagerException;
import com.csc.fsg.life.biz.service.ServiceParam;
import com.csc.fsg.life.pplus.arch.bo.InquiryRequest;
import com.csc.fsg.life.pplus.producer.bo.AppointmentRecord;



// business objects
@ServiceMetaData (functionalId="producer.maintenance.appointments")
public interface AppointmentMaintenanceService extends Service
{

	// Inquire
	@ServiceMetaData (eventType="INQUIRY")
    public Object inquire(ServiceParam param, InquiryRequest inquiryRequest)
    	throws BusinessException, ServiceManagerException;
    
    
    //Inquire for a single record
	@ServiceMetaData (eventType="INQUIRY")
    public Object findAppointment(ServiceParam param, InquiryRequest inquiryRequest)
    	throws BusinessException, ServiceManagerException;
        
    
    // Add
	@ServiceMetaData (eventType="ADD")
    public void add(ServiceParam param, AppointmentRecord appointmentRecord)
    	throws BusinessException, ServiceManagerException;
    
    
    // Update
	@ServiceMetaData (eventType="UPDATE")
    public void update(ServiceParam param, AppointmentRecord appointmentRecord)
    	throws BusinessException, ServiceManagerException;
    
    
    // Delete
	@ServiceMetaData (eventType="DELETE")
    public void delete(ServiceParam param, AppointmentRecord appointmentRecord)
    	throws BusinessException, ServiceManagerException;

}
