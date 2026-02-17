package com.csc.fsg.life.pplus.arch.service;

import java.util.List;

import org.springframework.dao.DataAccessException;

import com.csc.fsg.life.biz.exception.BusinessException;
import com.csc.fsg.life.biz.meta.ServiceMetaData;
import com.csc.fsg.life.biz.service.Service;
import com.csc.fsg.life.biz.service.ServiceManagerException;
import com.csc.fsg.life.biz.service.ServiceParam;
import com.csc.fsg.life.context.UserContext;
import com.csc.fsg.life.pplus.arch.bo.AppointmentLoaModel;
import com.csc.fsg.life.pplus.arch.bo.ApptModel;
import com.csc.fsg.life.pplus.arch.bo.ApptModelImpl;
import com.csc.fsg.life.pplus.arch.bo.ApptloaModel;
import com.csc.fsg.life.pplus.arch.bo.ApptloaModelImpl;
import com.csc.fsg.life.pplus.arch.bo.AprModel;
import com.csc.fsg.life.pplus.arch.bo.AprModelImpl;
import com.csc.fsg.life.pplus.arch.bo.LicenseModel;
import com.csc.fsg.life.pplus.arch.bo.LicenseModelImpl;
import com.csc.fsg.life.pplus.arch.bo.LicloaModel;
import com.csc.fsg.life.pplus.arch.bo.LicloaModelImpl;
import com.csc.fsg.life.pplus.arch.bo.TobdoModel;
import com.csc.fsg.life.pplus.arch.bo.TobdoModelImpl;
import com.csc.fsg.life.pplus.arch.dao.ApptDAO;
import com.csc.fsg.life.pplus.arch.dao.ApptDAOImpl;
import com.csc.fsg.life.pplus.producer.bo.AppointmentRecord;
import com.csc.fsg.life.pplus.producer.bo.ProducerAppointmentLoaSegment;

/**
 *  Modification ENH905B
 */

public interface AuthorizationAppointmentService extends Service
{ 
  
  //Inquires Index 
    @ServiceMetaData (eventType="INQUIRY")
	 public List<ApptloaModel> getAppointmentIndex(ApptloaModel model, UserContext context)
	throws DataAccessException;
  
    //Inquires Detail fields from Apptloa Table
    @ServiceMetaData (eventType="INQUIRY")
    public ApptloaModel getApptloaDetails(ApptloaModel model,UserContext context)
	throws BusinessException;
    
    //Inquires Detail fields from Appt Table
    @ServiceMetaData (eventType="INQUIRY")
    public ApptModel getApptDetails(ApptModel model,UserContext context)
	throws BusinessException;
    
  //Inquires the requirement of appointment
    @ServiceMetaData (eventType="INQUIRY")
    public List<TobdoModel> getTobdoDetails(TobdoModel model,UserContext context)
	throws BusinessException;
 
    //Inquires the termination date of license
    @ServiceMetaData (eventType="INQUIRY")
    public LicenseModel getPrimaryLicense(LicenseModel model,UserContext context)
	throws BusinessException;
   
    //inquires a list of record from appt table
	
	public List<ApptModel> getAppointmentList(ApptModel model,
			UserContext context) throws DataAccessException ;
	
	//inquires AppointmentLoa 
	public List<AppointmentLoaModel> selectListFromAppointmentLoa(AppointmentLoaModel model, UserContext context)
	throws DataAccessException;
	
    
    //AddAppointment
    public void addAppointments(ServiceParam param, AppointmentRecord appointmentAuthorizationRecord,List<ProducerAppointmentLoaSegment> appointmentLoaList)
	throws BusinessException, ServiceManagerException;
   
    //Add Loa
    public void addLoas(ServiceParam param, ProducerAppointmentLoaSegment appointmentLOARecord)
	throws BusinessException, ServiceManagerException;
   
    //Delete Appointment
    public void deleteAppointments(ServiceParam param, AppointmentRecord appointmentAuthorizationRecord)
	throws BusinessException, ServiceManagerException;
    
    //Delete Loa
    public void  deleteLoas(ProducerAppointmentLoaSegment appointmentLOARecord,ServiceParam param)
	throws BusinessException, ServiceManagerException;
   
    // Updates Appointment
    public void updateAppointments(ServiceParam param, AppointmentRecord appointmentAuthorizationRecord,List<ProducerAppointmentLoaSegment> appointmentLoaList)
    	throws BusinessException, ServiceManagerException;
   
    public void updateAppointments(ServiceParam param,List<ProducerAppointmentLoaSegment> appointmentLoaList)
	throws BusinessException, ServiceManagerException;
    //Updates Loas
    public void updateLoas(ServiceParam param, ProducerAppointmentLoaSegment appointmentLOARecord)
	throws BusinessException, ServiceManagerException;
    
   
   
    //fetches Appt loa Drop down
    public List<LicloaModel> getApptLoaList(LicloaModel model, UserContext context)
	throws DataAccessException;
   
}
