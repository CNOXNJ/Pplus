package com.csc.fsg.life.pplus.arch.service;

import java.util.List;

import org.springframework.dao.DataAccessException;

import com.csc.fsg.life.biz.exception.BusinessException;
import com.csc.fsg.life.biz.service.Service;
import com.csc.fsg.life.biz.service.ServiceManagerException;
import com.csc.fsg.life.biz.service.ServiceParam;
import com.csc.fsg.life.context.UserContext;
import com.csc.fsg.life.pplus.arch.bo.ApptModel;
import com.csc.fsg.life.pplus.arch.bo.ApptModelImpl;
import com.csc.fsg.life.pplus.arch.bo.ApptctyModel;
import com.csc.fsg.life.pplus.arch.bo.ApptctyModelImpl;
import com.csc.fsg.life.pplus.producer.bo.ProducerCountyAppointmentSegment;

/**
 *  Modification ENH905B
 */

public interface ProducerAuthorizationCountyService extends Service
{
    // Add
    public void add(ServiceParam param, ProducerCountyAppointmentSegment producerCountyAppointmentSegment)
    	throws BusinessException, ServiceManagerException;
    
    // Update
    public void update(ServiceParam param, ProducerCountyAppointmentSegment producerCountyAppointmentSegment)
    	throws BusinessException, ServiceManagerException;
    
    // Delete
    public void delete(ServiceParam param, ProducerCountyAppointmentSegment producerCountyAppointmentSegment)
    	throws BusinessException, ServiceManagerException;
    
    // inquire county List
    public List<ApptctyModel> inquireSelectListFromAPPTCTY(ApptctyModel model, UserContext context)
	throws DataAccessException;
    
    //Inquires a unique County Record
    public ApptctyModel getApptctyPrimaryDetails(ApptctyModel model,UserContext context)
	throws BusinessException;
    
 // inquire Apptlist
    public List<ApptModel> inquireAPPT(ApptModel model, UserContext context)
	throws DataAccessException;
}
